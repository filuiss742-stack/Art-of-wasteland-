extends Node2D

const MAP_SIZE := Vector2(1800, 1000)
const PLAYER := 0
const ENEMY := 1
const NEUTRAL := 2
const UNIT_STATS := {
	"Ranger": {"hp": 80.0, "damage": 10.0, "range": 105.0, "speed": 125.0, "cooldown": 0.8, "cost": 80},
	"Bulwark": {"hp": 190.0, "damage": 23.0, "range": 125.0, "speed": 78.0, "cooldown": 1.25, "cost": 180}
}

var units: Array[Dictionary] = []
var structures: Array[Dictionary] = []
var selected: Array[int] = []
var next_unit_id := 1
var player_resources := 320
var enemy_resources := 320
var income_timer := 0.0
var ai_timer := 2.0
var ended := false
var result_text := ""
var camera: Camera2D
var status_label: Label

func _ready() -> void:
	_build_map()
	camera = Camera2D.new()
	camera.position = MAP_SIZE * 0.5
	camera.position_smoothing_enabled = true
	camera.position_smoothing_speed = 7.0
	add_child(camera)
	camera.make_current()
	var layer := CanvasLayer.new()
	add_child(layer)
	status_label = Label.new()
	status_label.position = Vector2(16, 14)
	status_label.add_theme_font_size_override("font_size", 18)
	status_label.add_theme_color_override("font_color", Color("#e8f4ff"))
	layer.add_child(status_label)
	_refresh_hud()
	queue_redraw()

func _build_map() -> void:
	_add_structure(PLAYER, "Relay HQ", Vector2(150, 500))
	_add_structure(PLAYER, "Fabricator", Vector2(330, 650))
	_add_structure(PLAYER, "Extractor", Vector2(330, 350))
	_add_structure(NEUTRAL, "Extractor", Vector2(760, 250))
	_add_structure(NEUTRAL, "Fabricator", Vector2(900, 500))
	_add_structure(NEUTRAL, "Extractor", Vector2(760, 750))
	_add_structure(ENEMY, "Extractor", Vector2(1470, 350))
	_add_structure(ENEMY, "Fabricator", Vector2(1470, 650))
	_add_structure(ENEMY, "Relay HQ", Vector2(1650, 500))
	for i in range(4):
		_add_unit(PLAYER, "Ranger", Vector2(250, 450 + i * 28))
		_add_unit(ENEMY, "Ranger", Vector2(1550, 450 + i * 28))
	_add_unit(PLAYER, "Bulwark", Vector2(280, 570))
	_add_unit(ENEMY, "Bulwark", Vector2(1520, 400))

func _add_structure(team: int, kind: String, at: Vector2) -> void:
	structures.append({"team": team, "kind": kind, "pos": at, "progress": 0.0, "capturer": -1, "hp": 500.0})

func _add_unit(team: int, kind: String, at: Vector2) -> void:
	var stats: Dictionary = UNIT_STATS[kind]
	units.append({
		"id": next_unit_id, "team": team, "kind": kind, "pos": at,
		"hp": stats.hp, "max_hp": stats.hp, "cooldown": 0.0,
		"order": at, "target": -1, "alive": true
	})
	next_unit_id += 1

func _process(delta: float) -> void:
	if ended:
		return
	if Input.is_key_pressed(KEY_W) or Input.is_key_pressed(KEY_UP):
		camera.position.y -= 520.0 * delta
	if Input.is_key_pressed(KEY_S) or Input.is_key_pressed(KEY_DOWN):
		camera.position.y += 520.0 * delta
	if Input.is_key_pressed(KEY_A) or Input.is_key_pressed(KEY_LEFT):
		camera.position.x -= 520.0 * delta
	if Input.is_key_pressed(KEY_D) or Input.is_key_pressed(KEY_RIGHT):
		camera.position.x += 520.0 * delta
	camera.position.x = clampf(camera.position.x, 400.0, MAP_SIZE.x - 400.0)
	camera.position.y = clampf(camera.position.y, 250.0, MAP_SIZE.y - 250.0)

	income_timer += delta
	if income_timer >= 1.0:
		income_timer -= 1.0
		player_resources += _income(PLAYER)
		enemy_resources += _income(ENEMY)
		_refresh_hud()

	ai_timer -= delta
	if ai_timer <= 0.0:
		ai_timer = 3.0
		_ai_order()

	for i in range(units.size()):
		var u: Dictionary = units[i]
		if not u.alive:
			continue
		u.cooldown = maxf(0.0, float(u.cooldown) - delta)
		var target_index := int(u.target)
		if target_index >= 0 and target_index < units.size():
			var target: Dictionary = units[target_index]
			if target.alive and target.team != u.team:
				var distance: float = u.pos.distance_to(target.pos)
				var stats: Dictionary = UNIT_STATS[u.kind]
				if distance <= stats.range:
					if u.cooldown <= 0.0:
						target.hp = float(target.hp) - float(stats.damage)
						u.cooldown = float(stats.cooldown)
						if target.hp <= 0.0:
							target.alive = false
							if target.team == ENEMY:
								player_resources += 15
							else:
								enemy_resources += 15
				else:
					u.pos = u.pos.move_toward(target.pos, float(stats.speed) * delta)
				units[i] = u
				continue
			u.target = -1
		var nearest := _nearest_enemy(u.pos, u.team, 155.0)
		if nearest >= 0:
			u.target = nearest
			units[i] = u
			continue
		var stats2: Dictionary = UNIT_STATS[u.kind]
		u.pos = u.pos.move_toward(u.order, float(stats2.speed) * delta)
		u.pos.x = clampf(u.pos.x, 20.0, MAP_SIZE.x - 20.0)
		u.pos.y = clampf(u.pos.y, 20.0, MAP_SIZE.y - 20.0)
		units[i] = u

	_update_captures(delta)
	queue_redraw()

func _nearest_enemy(from: Vector2, team: int, radius: float) -> int:
	var best := -1
	var best_distance := radius
	for i in range(units.size()):
		var u: Dictionary = units[i]
		if not u.alive or u.team == team:
			continue
		var d: float = from.distance_to(u.pos)
		if d < best_distance:
			best_distance = d
			best = i
	return best

func _update_captures(delta: float) -> void:
	for s in range(structures.size()):
		var base: Dictionary = structures[s]
		var present := -1
		var count := 0
		for u in units:
			if u.alive and u.pos.distance_to(base.pos) < 58.0:
				if present == -1:
					present = u.team
				elif present != u.team:
					present = -2
					break
				count += 1
		if present >= 0 and present != base.team:
			if base.capturer != present:
				base.capturer = present
				base.progress = 0.0
			base.progress += delta * (12.0 + count * 5.0)
			if base.progress >= 100.0:
				var old_team: int = base.team
				base.team = present
				base.progress = 0.0
				base.capturer = -1
				if base.kind == "Relay HQ" and old_team != NEUTRAL:
					_finish(present == PLAYER, "Relay HQ captured")
		else:
			base.progress = maxf(0.0, float(base.progress) - delta * 8.0)
		structures[s] = base

func _income(team: int) -> int:
	var amount := 0
	for base in structures:
		if base.team != team:
			continue
		match base.kind:
			"Relay HQ": amount += 8
			"Fabricator": amount += 5
			"Extractor": amount += 18
	return amount

func _ai_order() -> void:
	var target := Vector2(900, 500)
	var best := 999999.0
	for base in structures:
		if base.team == ENEMY:
			continue
		var d: float = Vector2(1500, 500).distance_to(base.pos)
		if d < best:
			best = d
			target = base.pos
	for u in range(units.size()):
		var unit: Dictionary = units[u]
		if unit.alive and unit.team == ENEMY:
			unit.order = target
			units[u] = unit
	if enemy_resources >= 80 and _count_units(ENEMY) < 12:
		_add_unit(ENEMY, "Ranger", Vector2(1580, 500))

func _count_units(team: int) -> int:
	var amount := 0
	for u in units:
		if u.alive and u.team == team:
			amount += 1
	return amount

func _unhandled_input(event: InputEvent) -> void:
	if ended:
		if event is InputEventKey and event.pressed and event.keycode == KEY_R:
			get_tree().reload_current_scene()
		return
	if event is InputEventMouseButton and event.pressed:
		var world_pos := get_global_mouse_position()
		if event.button_index == MOUSE_BUTTON_LEFT:
			_select_at(world_pos)
		elif event.button_index == MOUSE_BUTTON_RIGHT:
			_issue_order(world_pos)
	elif event is InputEventKey and event.pressed:
		if event.keycode == KEY_1:
			_produce("Ranger")
		elif event.keycode == KEY_2:
			_produce("Bulwark")
		elif event.keycode == KEY_ESCAPE:
			selected.clear()
			_refresh_hud()

func _select_at(point: Vector2) -> void:
	selected.clear()
	var nearest := -1
	var distance := 38.0
	for i in range(units.size()):
		var u: Dictionary = units[i]
		if not u.alive or u.team != PLAYER:
			continue
		var d: float = point.distance_to(u.pos)
		if d < distance:
			distance = d
			nearest = i
	if nearest >= 0:
		selected.append(int(units[nearest].id))
	_refresh_hud()

func _issue_order(point: Vector2) -> void:
	for i in range(units.size()):
		var u: Dictionary = units[i]
		if u.alive and u.team == PLAYER and int(u.id) in selected:
			u.order = point
			u.target = _nearest_enemy(point, PLAYER, 75.0)
			units[i] = u

func _produce(kind: String) -> void:
	var cost: int = int(UNIT_STATS[kind].cost)
	if player_resources < cost:
		return
	player_resources -= cost
	var spawn := Vector2(220, 500)
	for base in structures:
		if base.team == PLAYER and base.kind == "Fabricator":
			spawn = base.pos + Vector2(55, 0)
			break
	_add_unit(PLAYER, kind, spawn)
	_refresh_hud()

func _finish(won: bool, reason: String) -> void:
	ended = true
	result_text = ("VICTORY — " if won else "DEFEAT — ") + reason + " | Press R to restart"
	_refresh_hud()

func _refresh_hud() -> void:
	if status_label == null:
		return
	status_label.text = "FRONTIER RELAY RTS   |   Energy: %d   |   Units: %d   |   1 Ranger (80)   2 Bulwark (180)   |   WASD camera   |   LMB select / RMB order" % [player_resources, _count_units(PLAYER)]
	if ended:
		status_label.text = result_text + "   |   R restart"

func _draw() -> void:
	draw_rect(Rect2(Vector2.ZERO, MAP_SIZE), Color("#101a28"), true)
	for x in range(0, int(MAP_SIZE.x), 64):
		draw_line(Vector2(x, 0), Vector2(x, MAP_SIZE.y), Color(0.22, 0.32, 0.42, 0.25), 1.0)
	for y in range(0, int(MAP_SIZE.y), 64):
		draw_line(Vector2(0, y), Vector2(MAP_SIZE.x, y), Color(0.22, 0.32, 0.42, 0.25), 1.0)
	for base in structures:
		var color := Color("#42bff5") if base.team == PLAYER else Color("#ff6b62") if base.team == ENEMY else Color("#9aa6b2")
		draw_circle(base.pos, 38.0, Color(color, 0.12))
		draw_arc(base.pos, 34.0, 0.0, TAU, 48, color, 3.0)
		draw_rect(Rect2(base.pos + Vector2(-24, -7), Vector2(48, 14)), color, true)
		if base.progress > 0.0:
			draw_arc(base.pos, 45.0, -PI / 2.0, -PI / 2.0 + TAU * float(base.progress) / 100.0, 48, Color("#ffe58a"), 5.0)
	for u in units:
		if not u.alive:
			continue
		var color := Color("#42bff5") if u.team == PLAYER else Color("#ff6b62")
		if int(u.id) in selected:
			draw_arc(u.pos, 22.0, 0.0, TAU, 32, Color("#fff18a"), 3.0)
		if u.kind == "Bulwark":
			draw_rect(Rect2(u.pos - Vector2(13, 13), Vector2(26, 26)), color, true)
		else:
			draw_circle(u.pos, 11.0, color)
		draw_rect(Rect2(u.pos + Vector2(-15, -21), Vector2(30, 4)), Color("#28313d"), true)
		draw_rect(Rect2(u.pos + Vector2(-15, -21), Vector2(30.0 * maxf(0.0, float(u.hp) / float(u.max_hp)), 4)), Color("#5fe281"), true)
	draw_rect(Rect2(Vector2.ZERO, MAP_SIZE), Color(0.23, 0.55, 0.72, 0.5), false, 4.0)
