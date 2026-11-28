package javax.microedition.lcdui.keyboard;

import android.graphics.RectF;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.graphics.CanvasWrapper;

import ru.playsoftware.j2meloader.config.ProfileModel;

/**
 * Wasteland-specific touch controls. The original MIDlet still receives
 * ordinary MIDP key down/up events; its gameplay code is not rewritten.
 */
public final class WastelandControls extends VirtualKeyboard {
    private Canvas game;
    private final RectF screen = new RectF();
    private final RectF stick = new RectF();
    private final RectF knob = new RectF();
    private final RectF lift = new RectF();
    private final RectF confirm = new RectF();
    private int stickPointer = -1;
    private int liftPointer = -1;
    private int confirmPointer = -1;
    private float centerX, centerY, radius;
    private boolean up, down, left, right, rising, confirming;

    public WastelandControls(ProfileModel settings) {
        super(settings);
    }

    @Override public void setTarget(Canvas canvas) {
        super.setTarget(canvas);
        game = canvas;
    }

    @Override public void resize(RectF device, float l, float t, float r, float b) {
        screen.set(l, t, r, b);
        float w = r - l, h = b - t;
        radius = Math.min(w * 0.105f, h * 0.205f);
        centerX = l + radius * 1.45f;
        centerY = b - radius * 1.38f;
        stick.set(centerX - radius, centerY - radius, centerX + radius, centerY + radius);
        knob.set(centerX - radius * 0.36f, centerY - radius * 0.36f,
                centerX + radius * 0.36f, centerY + radius * 0.36f);
        float br = Math.min(radius * 0.78f, h * 0.17f);
        float bx = r - br * 1.45f, by = b - br * 1.42f;
        lift.set(bx - br, by - br, bx + br, by + br);
        float cy = by - br * 2.25f;
        confirm.set(bx - br, cy - br, bx + br, cy + br);
    }

    @Override public void paint(CanvasWrapper g) {
        g.setFillColor(0x77202B32);
        g.fillRoundRect(stick, (int) radius, (int) radius);
        g.setDrawColor(0xCCCFD9DD);
        g.drawRoundRect(stick, (int) radius, (int) radius);
        g.setFillColor(0xCC536A76);
        g.fillRoundRect(knob, (int) (radius * .36f), (int) (radius * .36f));
        g.setDrawColor(0xFFE5EDF0);
        g.drawRoundRect(knob, (int) (radius * .36f), (int) (radius * .36f));
        g.setFillColor(rising ? 0xDD397FA2 : 0xAA202B32);
        g.fillRoundRect(lift, (int) (lift.width() / 2), (int) (lift.height() / 2));
        g.setDrawColor(0xFFE5EDF0);
        g.drawRoundRect(lift, (int) (lift.width() / 2), (int) (lift.height() / 2));
        g.setTextColor(0xFFFFFFFF);
        g.drawString("ВВЕРХ", lift.centerX(), lift.centerY());
        g.setFillColor(confirming ? 0xDD397FA2 : 0xAA202B32);
        g.fillRoundRect(confirm, (int) (confirm.width() / 2), (int) (confirm.height() / 2));
        g.setDrawColor(0xFFE5EDF0);
        g.drawRoundRect(confirm, (int) (confirm.width() / 2), (int) (confirm.height() / 2));
        g.drawString("ENTER", confirm.centerX(), confirm.centerY());
    }

    @Override public boolean pointerPressed(int pointer, float x, float y) {
        if (stickPointer < 0 && stick.contains(x, y) ||
                stickPointer < 0 && x < screen.centerX() && y > screen.centerY()
                        && Math.hypot(x - centerX, y - centerY) < radius * 1.8f) {
            stickPointer = pointer;
            updateStick(x, y);
            return true;
        }
        if (confirmPointer < 0 && confirm.contains(x, y)) {
            confirmPointer = pointer;
            setConfirming(true);
            return true;
        }
        if (liftPointer < 0 && lift.contains(x, y)) {
            liftPointer = pointer;
            setRising(true);
            return true;
        }
        return false;
    }

    @Override public boolean pointerDragged(int pointer, float x, float y) {
        if (pointer == stickPointer) {
            updateStick(x, y);
            return true;
        }
        if (pointer == liftPointer || pointer == confirmPointer) return true;
        return false;
    }

    @Override public boolean pointerReleased(int pointer, float x, float y) {
        if (pointer == stickPointer) {
            stickPointer = -1;
            setDirections(false, false, false, false);
            return true;
        }
        if (pointer == confirmPointer) {
            confirmPointer = -1;
            setConfirming(false);
            return true;
        }
        if (pointer == liftPointer) {
            liftPointer = -1;
            setRising(false);
            return true;
        }
        return false;
    }

    private void updateStick(float x, float y) {
        float dx = x - centerX, dy = y - centerY;
        float distance = (float) Math.hypot(dx, dy);
        float limit = radius * 1.45f;
        if (distance > limit) {
            dx *= limit / distance;
            dy *= limit / distance;
        }
        float dead = radius * .22f;
        setDirections(dy < -dead, dy > dead, dx < -dead, dx > dead);
        float nx = centerX + dx * .42f, ny = centerY + dy * .42f;
        float kr = radius * .36f;
        knob.set(nx - kr, ny - kr, nx + kr, ny + kr);
    }

    private void setDirections(boolean nUp, boolean nDown, boolean nLeft, boolean nRight) {
        key(Canvas.KEY_UP, up, nUp); up = nUp;
        key(Canvas.KEY_DOWN, down, nDown); down = nDown;
        key(Canvas.KEY_LEFT, left, nLeft); left = nLeft;
        key(Canvas.KEY_RIGHT, right, nRight); right = nRight;
    }

    private void setRising(boolean value) {
        if (rising == value) return;
        rising = value;
        key(Canvas.KEY_NUM5, !value, value);
    }

    private void setConfirming(boolean value) {
        if (confirming == value) return;
        confirming = value;
        key(Canvas.KEY_FIRE, !value, value);
    }

    private void key(int code, boolean wasDown, boolean nowDown) {
        if (game == null || wasDown == nowDown) return;
        if (nowDown) game.postKeyPressed(code);
        else game.postKeyReleased(code);
    }

    private void releaseAll() {
        setDirections(false, false, false, false);
        setRising(false);
        setConfirming(false);
        stickPointer = liftPointer = confirmPointer = -1;
        knob.set(centerX - radius * .36f, centerY - radius * .36f,
                centerX + radius * .36f, centerY + radius * .36f);
    }

    @Override public void cancel() { releaseAll(); }
    @Override public void show() { }
    @Override public void hide() { }
    @Override public boolean keyPressed(int keyCode) { return false; }
    @Override public boolean keyRepeated(int keyCode) { return false; }
    @Override public boolean keyReleased(int keyCode) { return false; }
}
