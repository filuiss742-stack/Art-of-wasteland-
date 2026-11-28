import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.util.*;
import java.util.List;

/** WRECKLINE RTS — large-map real-time strategy. Java 17, no external libraries. */
public final class WrecklineRTS extends JPanel implements ActionListener, KeyListener, MouseListener, MouseMotionListener {
    private static final long serialVersionUID=1L;

    static final class Balance {
        static final int MAP_W=56, MAP_H=40, TILE=24, VIEW_W=34, VIEW_H=25, HUD=70, SIDE=260;
        static final int PLAYER_START_CREDITS=260, PLAYER_START_MATERIALS=35;
        static final int FACTORY_CREDITS_PER_SEC=5, FACTORY_MATERIALS_PER_SEC=2;
        static final int TANK_CREDITS=95, TANK_MATERIALS=12, TANK_BUILD_TICKS=210;
        static final int SCAV_CREDITS=75, SCAV_MATERIALS=8, SCAV_BUILD_TICKS=170;
        static final int ARMY_CAP=14, CAPTURE_TICKS=909, BASE_CAPTURE_TICKS=1818, HQ_CAPTURE_TICKS=2727;
        static final int RESEARCH_CREDITS=110, RESEARCH_MATERIALS=28, RESEARCH_TICKS=300;
        static final int ADV_RESEARCH_CREDITS=170, ADV_RESEARCH_MATERIALS=55;
        static final int RUIN_CREDITS=45, RUIN_MATERIALS=8, RUIN_CLEAR_TICKS=160;
        static final int BUILD_FACTORY_CREDITS=280, BUILD_FACTORY_MATERIALS=95;
        static final int LAB_REPAIR_CREDITS=220, LAB_REPAIR_MATERIALS=55;
        static final int TANK_HP=180, SCAV_HP=95, TANK_DAMAGE=16, ADV_DAMAGE=27;
        static final int TANK_RANGE=5, FIRE_COOLDOWN=52, PROJECTILE_SPEED=7;
        static final int PLAYER_VISION=8, SCAV_VISION=6, FACTORY_VISION=3;
        static final int AI_THINK_TICKS=30, TICK_MS=33;
        private Balance(){}
    }
    enum Faction { PLAYER, AI, NEUTRAL }
    enum Kind { HQ, BASE, FACTORY, LAB, BUILDER, TANK, SCAVENGER }
    enum Weapon { AUTOCANNON, HEAVY_CANNON }
    static final Color PLAYER=new Color(76,174,210), ENEMY=new Color(205,86,67), NEUTRAL=new Color(157,145,115);
    static final Color DARK=new Color(15,21,25), PANEL=new Color(27,37,43), TEXT=new Color(218,229,232);

    static final class Building {
        final int id,x,y,w,h,laneX,laneY;
        final Kind kind;
        Faction owner;
        int hp,maxHp,captureProgress,captureBy=-1,captureUnitId=-1,credits,materials,queue,queueTicks;
        boolean destroyed;
        Building(int id,Kind kind,Faction owner,int x,int y,int w,int h,int hp,int laneX,int laneY){
            this.id=id;this.kind=kind;this.owner=owner;this.x=x;this.y=y;this.w=w;this.h=h;this.hp=this.maxHp=hp;this.laneX=laneX;this.laneY=laneY;
        }
        boolean main(){return kind==Kind.HQ;}
        boolean base(){return kind==Kind.HQ||kind==Kind.BASE;}
        boolean active(){return !destroyed&&hp>0;}
    }
    static final class Unit {
        final int id; final Faction owner; final Kind kind;
        double x,y; int hp,maxHp,cooldown,buildProgress; Weapon weapon; boolean selected,moving;
        int tx,ty,clearTarget=-1,targetBuildingId=-1;
        Unit(int id,Faction owner,Kind kind,int x,int y){
            this.id=id;this.owner=owner;this.kind=kind;this.x=x+.5;this.y=y+.5;
            maxHp=hp=kind==Kind.SCAVENGER?Balance.SCAV_HP:Balance.TANK_HP;
            weapon=Weapon.AUTOCANNON;
        }
        boolean alive(){return hp>0;}
        boolean combat(){return kind==Kind.TANK;}
    }
    static final class Ruin {
        final int id,x,y; int clearProgress; boolean cleared;
        Ruin(int id,int x,int y){this.id=id;this.x=x;this.y=y;}
    }
    static final class Projectile {
        double x,y,tx,ty; int damage; Faction owner; int targetId;
        Projectile(double x,double y,double tx,double ty,int damage,Faction owner,int targetId){this.x=x;this.y=y;this.tx=tx;this.ty=ty;this.damage=damage;this.owner=owner;this.targetId=targetId;}
    }
    static final class SideState {
        Faction faction; int credits,materials; boolean scavengerUnlocked,advancedUnlocked,labDamaged;
        int research=0,researchTicks=0,repairTicks=0; boolean researchingAdvanced;
        SideState(Faction f,int c,int m){faction=f;credits=c;materials=m;}
    }

    final javax.swing.Timer timer=new javax.swing.Timer(Balance.TICK_MS,this);
    final Random random=new Random(4021);
    final int[][] terrain=new int[Balance.MAP_H][Balance.MAP_W];
    final boolean[][] exploredPlayer=new boolean[Balance.MAP_H][Balance.MAP_W], visiblePlayer=new boolean[Balance.MAP_H][Balance.MAP_W];
    final boolean[][] exploredAI=new boolean[Balance.MAP_H][Balance.MAP_W], visibleAI=new boolean[Balance.MAP_H][Balance.MAP_W];
    final ArrayList<Building> buildings=new ArrayList<>();
    final ArrayList<Unit> units=new ArrayList<>();
    final ArrayList<Ruin> ruins=new ArrayList<>();
    final ArrayList<Projectile> projectiles=new ArrayList<>();
    final EnumMap<Faction,SideState> sides=new EnumMap<>(Faction.class);
    final int[] roadsFuture=new int[0]; // Reserved extension seam; roads/bridges are later-phase entities.
    final BufferedImage terrainAtlas=load("/assets/original/aow2/i0.embedded-2.png");
    final BufferedImage[] wastelandFrames=split(load("/assets/original/wasteland/graphics_file.dat.embedded-3.png"),8);
    int nextId=1,tick=0,cameraX=0,cameraY=0,mouseX,mouseY,selectedId=-1;
    boolean paused=false,won=false,lost=false,buildMode=false;
    String status="Explore the battlefield. Capture abandoned industry to grow your war machine.";
    int statusTicks=260,aiClock=0;
    int playerHQ=-1,aiHQ=-1,playerLab=-1,aiLab=-1;
    boolean intro=true;
    Unit selected;
    final int[] keyState=new int[512];

    static BufferedImage load(String p){try(java.io.InputStream in=WrecklineRTS.class.getResourceAsStream(p)){return in==null?null:ImageIO.read(in);}catch(Exception e){return null;}}
    static BufferedImage[] split(BufferedImage sheet,int n){
        if(sheet==null)return new BufferedImage[0];BufferedImage[] out=new BufferedImage[n];int cw=sheet.getWidth()/n;
        for(int i=0;i<n;i++)out[i]=sheet.getSubimage(i*cw,0,i==n-1?sheet.getWidth()-i*cw:cw,sheet.getHeight());return out;
    }

    public WrecklineRTS(){setPreferredSize(new Dimension(Balance.VIEW_W*Balance.TILE+Balance.SIDE,Balance.VIEW_H*Balance.TILE+Balance.HUD));setFocusable(true);addKeyListener(this);addMouseListener(this);addMouseMotionListener(this);newGame();timer.start();}
    void newGame(){
        buildings.clear();units.clear();ruins.clear();projectiles.clear();sides.clear();nextId=1;tick=0;won=lost=paused=buildMode=false;selected=null;selectedId=-1;
        sides.put(Faction.PLAYER,new SideState(Faction.PLAYER,Balance.PLAYER_START_CREDITS,Balance.PLAYER_START_MATERIALS));
        sides.put(Faction.AI,new SideState(Faction.AI,240,35));
        for(int y=0;y<Balance.MAP_H;y++)for(int x=0;x<Balance.MAP_W;x++)terrain[y][x]=random.nextDouble()<.075?1:0;
        // A broad, connected central corridor; cover and resource clearings are distributed away from HQs.
        for(int x=0;x<Balance.MAP_W;x++)for(int y=18;y<=21;y++)terrain[y][x]=0;
        Building p=new Building(nextId++,Kind.HQ,Faction.PLAYER,2,31,4,4,1500,6,30);
        Building e=new Building(nextId++,Kind.HQ,Faction.AI,50,4,4,4,1500,51,8);
        Building pl=new Building(nextId++,Kind.LAB,Faction.PLAYER,6,31,2,2,500,7,33);
        Building el=new Building(nextId++,Kind.LAB,Faction.AI,48,4,2,2,500,49,6);
        buildings.add(p);buildings.add(e);buildings.add(pl);buildings.add(el);playerHQ=p.id;aiHQ=e.id;playerLab=pl.id;aiLab=el.id;
        buildings.add(new Building(nextId++,Kind.BASE,Faction.NEUTRAL,16,11,4,4,1100,17,15));
        buildings.add(new Building(nextId++,Kind.BASE,Faction.NEUTRAL,36,24,4,4,1100,37,28));
        buildings.add(new Building(nextId++,Kind.FACTORY,Faction.NEUTRAL,10,17,3,3,440,11,20));
        buildings.add(new Building(nextId++,Kind.FACTORY,Faction.NEUTRAL,43,17,3,3,440,44,20));
        for(int i=0;i<42;i++){int x=8+random.nextInt(40),y=7+random.nextInt(27);if(clearForRuin(x,y))ruins.add(new Ruin(nextId++,x,y));}
        addUnit(Faction.PLAYER,Kind.TANK,8,31);addUnit(Faction.PLAYER,Kind.TANK,9,34);addUnit(Faction.PLAYER,Kind.BUILDER,7,29);
        addUnit(Faction.AI,Kind.TANK,47,7);addUnit(Faction.AI,Kind.TANK,46,10);addUnit(Faction.AI,Kind.BUILDER,48,9);
        reveal(Faction.PLAYER);reveal(Faction.AI);cameraX=0;cameraY=Balance.MAP_H-Balance.VIEW_H;selected=units.get(0);selected.selected=true;centerOn(units.get(0));
        setStatus("Command online. Secure the two abandoned factories and establish material flow.");
    }
    boolean clearForRuin(int x,int y){if(x<3||y<3||x>Balance.MAP_W-4||y>Balance.MAP_H-4)return false;for(Building b:buildings)if(x>=b.x-2&&x<=b.x+b.w+2&&y>=b.y-2&&y<=b.y+b.h+2)return false;for(Ruin r:ruins)if(Math.abs(r.x-x)+Math.abs(r.y-y)<3)return false;return true;}
    Unit addUnit(Faction f,Kind k,int x,int y){Unit u=new Unit(nextId++,f,k,x,y);units.add(u);return u;}
    Building building(int id){for(Building b:buildings)if(b.id==id)return b;return null;}
    Unit unit(int id){for(Unit u:units)if(u.id==id)return u;return null;}
    SideState side(Faction f){return sides.get(f);}
    void setStatus(String s){status=s;statusTicks=210;}
    void centerOn(Unit u){cameraX=Math.max(0,Math.min(Balance.MAP_W-Balance.VIEW_W,(int)u.x-Balance.VIEW_W/2));cameraY=Math.max(0,Math.min(Balance.MAP_H-Balance.VIEW_H,(int)u.y-Balance.VIEW_H/2));}

    static void require(boolean ok,String msg){if(!ok)throw new IllegalStateException("TEST FAILED: "+msg);}
    static void runTests(){
        WrecklineRTS g=new WrecklineRTS();g.timer.stop();
        SideState ps=g.side(Faction.PLAYER);ps.credits=5000;ps.materials=1000;
        Building neutralBase=g.buildings.stream().filter(b->b.kind==Kind.BASE&&b.owner==Faction.NEUTRAL).findFirst().orElseThrow();
        Unit captor=g.units.stream().filter(u->u.owner==Faction.PLAYER&&u.combat()).findFirst().orElseThrow();
        require(g.captureDuration(neutralBase)==Balance.BASE_CAPTURE_TICKS,"neutral base capture is 60 seconds");
        neutralBase.owner=Faction.AI;require(g.captureDuration(neutralBase)==Balance.HQ_CAPTURE_TICKS,"enemy base capture is 90 seconds");neutralBase.owner=Faction.NEUTRAL;
        require(Balance.CAPTURE_TICKS*Balance.TICK_MS>=29900&&Balance.CAPTURE_TICKS*Balance.TICK_MS<=30000,"factory capture is 30 seconds");
        captor.x=neutralBase.laneX+.5;captor.y=neutralBase.laneY+.5;
        for(int i=0;i<Balance.BASE_CAPTURE_TICKS+1;i++)g.captureTick(neutralBase);
        require(neutralBase.owner==Faction.PLAYER,"abandoned base capture");
        Building neutralFactory=g.buildings.stream().filter(b->b.kind==Kind.FACTORY&&b.owner==Faction.NEUTRAL).findFirst().orElseThrow();
        captor.x=neutralFactory.laneX+.5;captor.y=neutralFactory.laneY+.5;
        for(int i=0;i<Balance.CAPTURE_TICKS+1;i++)g.captureTick(neutralFactory);
        require(neutralFactory.owner==Faction.PLAYER,"factory capture");
        require(g.queueUnit(Faction.PLAYER,Kind.TANK),"tank production queue");
        int armyBefore=g.countArmy(Faction.PLAYER);for(int i=0;i<Balance.TANK_BUILD_TICKS+2;i++)g.productionTick(g.productionBase(Faction.PLAYER));
        require(g.countArmy(Faction.PLAYER)==armyBefore+1,"production completion");
        Building contested=g.buildings.stream().filter(b->b.kind==Kind.FACTORY&&b.owner==Faction.NEUTRAL).findFirst().orElseThrow();
        captor.x=contested.laneX+.5;captor.y=contested.laneY+.5;for(int i=0;i<40;i++)g.captureTick(contested);
        captor.x+=5;g.captureTick(contested);require(contested.owner==Faction.NEUTRAL&&contested.captureProgress==0,"capture interruption when captor leaves");
        Unit replacement=g.addUnit(Faction.PLAYER,Kind.TANK,contested.laneX,contested.laneY);g.captureTick(contested);require(contested.captureProgress==1,"new captor restarts capture");
        replacement.hp=0;g.captureTick(contested);require(contested.captureProgress==0,"capture interruption when captor is destroyed");
        int credits=ps.credits;for(int i=0;i<8;i++)g.factoryIncomeTick(neutralFactory);require(ps.credits>credits,"factory income");
        require(g.labAccessible(Faction.PLAYER),"player lab initially accessible");
        ps.credits=5000;ps.materials=1000;g.startResearch(Faction.PLAYER,false);int progress=ps.researchTicks;
        Building playerMain=g.building(g.playerHQ);playerMain.owner=Faction.AI;g.researchTick(Faction.PLAYER);
        require(ps.researchTicks==progress,"research pauses while main base lost");
        require(!g.labAccessible(Faction.PLAYER),"lab unavailable while main base enemy controlled");
        g.startResearch(Faction.PLAYER,true);require(ps.researchTicks==progress,"cannot start research without main base");
        g.checkEnd();require(!g.lost,"main base loss with backup does not end match");
        playerMain.owner=Faction.PLAYER;require(g.labAccessible(Faction.PLAYER),"lab access restored with main base");
        g.researchTick(Faction.PLAYER);require(ps.researchTicks==progress-1,"research resumes after main base return");
        g.damageBuilding(g.building(g.playerLab),99999);require(!g.labAccessible(Faction.PLAYER),"destroyed lab inaccessible");
        int pausedProgress=ps.researchTicks;g.researchTick(Faction.PLAYER);require(ps.researchTicks==pausedProgress,"destroyed lab pauses research");
        ps.credits=5000;ps.materials=1000;g.repairLab(Faction.PLAYER);require(g.labAccessible(Faction.PLAYER),"repaired lab accessible");
        int remainingResearch=ps.researchTicks;for(int i=0;i<remainingResearch+2;i++)g.researchTick(Faction.PLAYER);require(ps.scavengerUnlocked,"paused research resumes and completes after repair");
        g.startResearch(Faction.PLAYER,true);for(int i=0;i<Balance.RESEARCH_TICKS+2;i++)g.researchTick(Faction.PLAYER);
        require(ps.advancedUnlocked,"advanced research completes");
        Unit upgraded=g.units.stream().filter(u->u.owner==Faction.PLAYER&&u.combat()).findFirst().orElseThrow();
        require(g.installAdvancedWeapon(upgraded)&&upgraded.weapon==Weapon.HEAVY_CANNON,"component installation");
        ps.scavengerUnlocked=true;Ruin ruin=g.ruins.get(0);Unit scav=g.addUnit(Faction.PLAYER,Kind.SCAVENGER,ruin.x,ruin.y);credits=ps.credits;
        for(int i=0;i<Balance.RUIN_CLEAR_TICKS+2;i++)g.clearRuinTick(scav,ruin);
        require(ruin.cleared&&ps.credits>credits,"scavenger clears ruins and recovers resources");
        for(Faction f:List.of(Faction.PLAYER,Faction.AI)){
            Faction enemy=f==Faction.PLAYER?Faction.AI:Faction.PLAYER;
            WrecklineRTS scenario=new WrecklineRTS();scenario.timer.stop();SideState side=scenario.side(f);
            Building main=scenario.building(f==Faction.PLAYER?scenario.playerHQ:scenario.aiHQ);
            Building reserve=scenario.buildings.stream().filter(b->b.kind==Kind.BASE&&b.owner==Faction.NEUTRAL).findFirst().orElseThrow();reserve.owner=f;
            side.credits=5000;side.materials=1000;scenario.startResearch(f,false);int heldProgress=side.researchTicks;
            main.owner=enemy;scenario.researchTick(f);scenario.checkEnd();require(!scenario.won&&!scenario.lost,"main base loss with reserve survives for "+f);
            require(side.researchTicks==heldProgress,"research pauses without losing progress for "+f);
            require(!scenario.labAccessible(f),"lab locked after main base loss for "+f);
            int armyBeforeReserveProduction=scenario.countArmy(f);require(scenario.queueUnit(f,Kind.TANK),"reserve base can queue units for "+f);
            for(int i=0;i<Balance.TANK_BUILD_TICKS+2;i++)scenario.productionTick(reserve);
            require(scenario.countArmy(f)==armyBeforeReserveProduction+1,"reserve base production continues for "+f);
            main.owner=f;require(scenario.labAccessible(f),"lab returns after main base recovery for "+f);
            scenario.researchTick(f);require(side.researchTicks==heldProgress-1,"research resumes after main base recovery for "+f);
            scenario.damageBuilding(scenario.building(f==Faction.PLAYER?scenario.playerLab:scenario.aiLab),9999);
            require(!scenario.labAccessible(f),"destroyed lab remains unavailable for "+f);
            side.credits=5000;side.materials=1000;scenario.repairLab(f);require(scenario.labAccessible(f),"repair restores lab for "+f);
            reserve.owner=enemy;main.owner=f;scenario.checkEnd();require(!scenario.won&&!scenario.lost,"one base remains so match continues for "+f);
            main.owner=enemy;scenario.checkEnd();require(f==Faction.PLAYER?scenario.lost:scenario.won,"last base loss ends match for "+f);
            scenario.timer.stop();
        }
        WrecklineRTS victory=new WrecklineRTS();victory.timer.stop();
        for(Building b:victory.buildings)if(b.base()&&b.owner==Faction.AI)b.owner=Faction.PLAYER;
        victory.checkEnd();require(victory.won,"victory when all alien bases are controlled");
        WrecklineRTS defeat=new WrecklineRTS();defeat.timer.stop();
        for(Building b:defeat.buildings)if(b.base()&&b.owner==Faction.PLAYER)b.owner=Faction.AI;
        defeat.checkEnd();require(defeat.lost,"defeat when all player bases are controlled by enemy");
        victory.newGame();require(!victory.won&&!victory.lost&&victory.units.size()==6&&victory.controlledBases(Faction.PLAYER)==1,"restart");
        g.timer.stop();victory.timer.stop();defeat.timer.stop();System.out.println("WRECKLINE_RTS_ALL_TESTS_PASSED");
    }

    boolean labAccessible(Faction f){Building h=building(f==Faction.PLAYER?playerHQ:aiHQ),lab=building(f==Faction.PLAYER?playerLab:aiLab);return h!=null&&h.active()&&h.owner==f&&lab!=null&&lab.active()&&lab.owner==f&&!side(f).labDamaged;}
    void startResearch(Faction f,boolean advanced){
        SideState s=side(f);Building lab=building(f==Faction.PLAYER?playerLab:aiLab);
        if(!labAccessible(f)||lab==null||s.researchTicks>0)return;
        int c=advanced?Balance.ADV_RESEARCH_CREDITS:Balance.RESEARCH_CREDITS,m=advanced?Balance.ADV_RESEARCH_MATERIALS:Balance.RESEARCH_MATERIALS;
        if(s.credits<c||s.materials<m)return;s.credits-=c;s.materials-=m;s.researchTicks=Balance.RESEARCH_TICKS;s.researchingAdvanced=advanced;
    }
    void researchTick(Faction f){
        SideState s=side(f);Building lab=building(f==Faction.PLAYER?playerLab:aiLab);
        if(!labAccessible(f)||lab==null)return;
        if(s.researchTicks>0&&--s.researchTicks==0){if(s.researchingAdvanced)s.advancedUnlocked=true;else s.scavengerUnlocked=true;setStatus(f+" research completed.");}
    }
    void factoryIncomeTick(Building b){if(b.owner==Faction.NEUTRAL||!b.active())return;SideState s=side(b.owner);s.credits+=Balance.FACTORY_CREDITS_PER_SEC;s.materials+=Balance.FACTORY_MATERIALS_PER_SEC;}
    void captureTick(Building b){
        if(!b.active()||b.kind==Kind.LAB)return;Unit captor=null;boolean contested=false;
        for(Unit u:units)if(u.alive()&&u.combat()&&!u.moving&&Math.abs(u.x-(b.laneX+.5))<1.0&&Math.abs(u.y-(b.laneY+.5))<1.0){if(captor==null)captor=u;else if(captor.owner!=u.owner)contested=true;else if(u.id<captor.id)captor=u;}
        if(captor==null||contested||captor.owner==b.owner){b.captureProgress=0;b.captureBy=-1;b.captureUnitId=-1;return;}
        if(b.captureBy!=captor.owner.ordinal()||b.captureUnitId!=captor.id)b.captureProgress=0;
        b.captureBy=captor.owner.ordinal();b.captureUnitId=captor.id;b.captureProgress++;
        int need=captureDuration(b);
        if(b.captureProgress>=need){Faction old=b.owner;b.owner=captor.owner;b.captureProgress=0;b.captureBy=-1;b.captureUnitId=-1;
            if(b.kind==Kind.LAB){SideState prev=side(old);prev.labDamaged=true;prev.researchTicks=0;side(captor.owner).labDamaged=false;}
            if(b.base()){if(b.kind==Kind.HQ&&controlledBases(old)>0)setStatus(old+" main base lost. Command transferred to a reserve base.");else setStatus(captor.owner+" captured a base. Network control transferred.");}
            else setStatus(captor.owner+" captured "+b.kind+" from "+old+".");
        }
    }
    void clearRuinTick(Unit u,Ruin r){
        if(r.cleared||u.kind!=Kind.SCAVENGER||u.owner==Faction.NEUTRAL)return;
        if(Math.abs(u.x-(r.x+.5))>1||Math.abs(u.y-(r.y+.5))>1)return;
        r.clearProgress++;if(r.clearProgress>=Balance.RUIN_CLEAR_TICKS){r.cleared=true;SideState s=side(u.owner);s.credits+=Balance.RUIN_CREDITS;s.materials+=Balance.RUIN_MATERIALS;setStatus("Ruin cleared. Cover removed; resources recovered.");}
    }
    void productionTick(Building b){
        if(!b.active()||!b.base()||b.queue==0)return;
        b.queueTicks++;if(b.queueTicks<queueBuildTime(b))return;
        SideState s=side(b.owner);Kind k=b.queue==1?Kind.TANK:Kind.SCAVENGER;
        int x=b.owner==Faction.PLAYER?b.x+b.w+1:b.x-2,y=b.y+b.h/2;
        if(countArmy(b.owner)<Balance.ARMY_CAP){Unit made=addUnit(b.owner,k,Math.max(1,Math.min(Balance.MAP_W-2,x)),Math.max(1,Math.min(Balance.MAP_H-2,y)));if(k==Kind.TANK&&s.advancedUnlocked)made.weapon=Weapon.HEAVY_CANNON;setStatus(b.owner+" production complete: "+k);}
        b.queue=0;b.queueTicks=0;
    }
    int queueBuildTime(Building b){return b.queue==1?Balance.TANK_BUILD_TICKS:Balance.SCAV_BUILD_TICKS;}
    int countArmy(Faction f){int n=0;for(Unit u:units)if(u.owner==f)n++;return n;}
    Building productionBase(Faction f){return buildings.stream().filter(b->b.base()&&b.owner==f&&b.active()).min(Comparator.comparingInt(b->b.queue==0?1:0)).orElse(null);}
    boolean queueUnit(Faction f,Kind kind){
        Building hq=productionBase(f);SideState s=side(f);
        if(hq==null||hq.queue!=0||countArmy(f)>=Balance.ARMY_CAP)return false;
        if(kind==Kind.SCAVENGER&&!s.scavengerUnlocked)return false;
        int c=kind==Kind.SCAVENGER?Balance.SCAV_CREDITS:Balance.TANK_CREDITS,m=kind==Kind.SCAVENGER?Balance.SCAV_MATERIALS:Balance.TANK_MATERIALS;
        if(s.credits<c||s.materials<m)return false;s.credits-=c;s.materials-=m;hq.queue=kind==Kind.TANK?1:2;hq.queueTicks=0;return true;
    }
    boolean buildFactory(Faction f,int x,int y){
        SideState s=side(f);if(s.credits<Balance.BUILD_FACTORY_CREDITS||s.materials<Balance.BUILD_FACTORY_MATERIALS)return false;
        for(Building b:buildings)if(x<b.x+b.w&&x+3>b.x&&y<b.y+b.h&&y+3>b.y)return false;
        s.credits-=Balance.BUILD_FACTORY_CREDITS;s.materials-=Balance.BUILD_FACTORY_MATERIALS;
        buildings.add(new Building(nextId++,Kind.FACTORY,f,x,y,3,3,350,x+1,y+3));return true;
    }
    boolean installAdvancedWeapon(Unit u){
        if(u==null||u.owner!=Faction.PLAYER||!u.combat()||!side(u.owner).advancedUnlocked)return false;
        SideState s=side(u.owner);if(s.credits<35||s.materials<14)return false;
        s.credits-=35;s.materials-=14;u.weapon=Weapon.HEAVY_CANNON;setStatus("Heavy cannon module installed.");return true;
    }
    void damageBuilding(Building b,int amount){
        if(b==null||!b.active())return;b.hp=Math.max(0,b.hp-amount);
        if(b.hp==0&&b.kind==Kind.LAB){SideState s=side(b.owner);s.labDamaged=true;setStatus(b.owner+" laboratory destroyed. Research paused; progress retained.");}
    }
    void repairLab(Faction f){
        SideState s=side(f);Building hq=building(f==Faction.PLAYER?playerHQ:aiHQ);if(hq==null||hq.owner!=f||!hq.active()||!s.labDamaged||s.credits<Balance.LAB_REPAIR_CREDITS||s.materials<Balance.LAB_REPAIR_MATERIALS)return;
        s.credits-=Balance.LAB_REPAIR_CREDITS;s.materials-=Balance.LAB_REPAIR_MATERIALS;s.labDamaged=false;
        Building lab=building(f==Faction.PLAYER?playerLab:aiLab);if(lab!=null){lab.hp=lab.maxHp;lab.owner=f;}setStatus("Laboratory restored. Research can resume.");
    }

    boolean blocked(int x,int y){
        if(x<0||y<0||x>=Balance.MAP_W||y>=Balance.MAP_H||terrain[y][x]==1)return true;
        for(Ruin r:ruins)if(!r.cleared&&r.x==x&&r.y==y)return true;
        for(Building b:buildings)if(b.active()&&x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h)return true;
        return false;
    }
    int[] nextStep(Unit u,int gx,int gy){
        gx=Math.max(0,Math.min(Balance.MAP_W-1,gx));gy=Math.max(0,Math.min(Balance.MAP_H-1,gy));
        int sx=(int)u.x,sy=(int)u.y;if(sx==gx&&sy==gy)return new int[]{gx,gy};
        int[][] prev=new int[Balance.MAP_H][Balance.MAP_W];for(int[] row:prev)Arrays.fill(row,-1);
        int[] qx=new int[Balance.MAP_W*Balance.MAP_H],qy=new int[qx.length];int head=0,tail=0;qx[tail]=sx;qy[tail++]=sy;prev[sy][sx]=sy*Balance.MAP_W+sx;
        int[] dx={1,-1,0,0},dy={0,0,1,-1};
        while(head<tail){int x=qx[head],y=qy[head++];if(x==gx&&y==gy)break;for(int i=0;i<4;i++){int xx=x+dx[i],yy=y+dy[i];if(xx<0||yy<0||xx>=Balance.MAP_W||yy>=Balance.MAP_H||prev[yy][xx]!=-1||(blocked(xx,yy)&&!(xx==gx&&yy==gy)))continue;prev[yy][xx]=y*Balance.MAP_W+x;qx[tail]=xx;qy[tail++]=yy;}}
        if(prev[gy][gx]==-1)return null;int x=gx,y=gy;while(prev[y][x]!=y*Balance.MAP_W+x){int p=prev[y][x],px=p%Balance.MAP_W,py=p/Balance.MAP_W;if(px==sx&&py==sy)break;x=px;y=py;}return new int[]{x,y};
    }
    void orderMove(Unit u,int x,int y){if(u==null||u.owner!=Faction.PLAYER)return;u.tx=Math.max(0,Math.min(Balance.MAP_W-1,x));u.ty=Math.max(0,Math.min(Balance.MAP_H-1,y));u.moving=true;u.clearTarget=-1;}
    void moveTick(Unit u){
        if(!u.moving)return;double dx=u.tx+.5-u.x,dy=u.ty+.5-u.y,d=Math.hypot(dx,dy);if(d<.12){u.moving=false;return;}
        double speed=u.kind==Kind.SCAVENGER?.055:.075;int nx=(int)(u.x+dx/d*speed),ny=(int)(u.y+dy/d*speed);
        if(blocked(nx,ny)){int[] step=nextStep(u,u.tx,u.ty);if(step==null)return;dx=step[0]+.5-u.x;dy=step[1]+.5-u.y;d=Math.hypot(dx,dy);if(d==0)return;nx=(int)(u.x+dx/d*speed);ny=(int)(u.y+dy/d*speed);}
        if(!blocked(nx,ny)){u.x+=dx/d*speed;u.y+=dy/d*speed;}
    }
    void reveal(Faction f){
        boolean[][] vis=f==Faction.PLAYER?visiblePlayer:visibleAI,exp=f==Faction.PLAYER?exploredPlayer:exploredAI;
        for(boolean[] row:vis)Arrays.fill(row,false);
        for(Unit u:units)if(u.owner==f&&u.alive()){int rad=u.kind==Kind.SCAVENGER?Balance.SCAV_VISION:Balance.PLAYER_VISION;revealAt(u.x,u.y,rad,vis,exp);}
        for(Building b:buildings)if(b.owner==f&&b.active())revealAt(b.x+b.w/2.0,b.y+b.h/2.0,Balance.FACTORY_VISION,vis,exp);
    }
    void revealAt(double cx,double cy,int rad,boolean[][] vis,boolean[][] exp){for(int y=Math.max(0,(int)cy-rad);y<=Math.min(Balance.MAP_H-1,(int)cy+rad);y++)for(int x=Math.max(0,(int)cx-rad);x<=Math.min(Balance.MAP_W-1,(int)cx+rad);x++)if(Math.hypot(x-cx,y-cy)<=rad){vis[y][x]=true;exp[y][x]=true;}}
    boolean visibleTo(Faction f,double x,double y){return (f==Faction.PLAYER?visiblePlayer:visibleAI)[Math.max(0,Math.min(Balance.MAP_H-1,(int)y))][Math.max(0,Math.min(Balance.MAP_W-1,(int)x))];}
    Unit nearestEnemy(Unit u){Unit best=null;double d=Double.MAX_VALUE;for(Unit v:units)if(v.owner!=u.owner&&v.owner!=Faction.NEUTRAL&&v.alive()&&visibleTo(u.owner,v.x,v.y)){double q=Math.hypot(v.x-u.x,v.y-u.y);if(q<d){d=q;best=v;}}return best;}
    void combatTick(Unit u){
        if(!u.combat())return;if(u.cooldown>0)u.cooldown--;
        Unit target=nearestEnemy(u);
        if(target==null&&u.targetBuildingId>0){
            Building b=building(u.targetBuildingId);
            if(b==null||!b.active()||b.owner==u.owner||b.base()){u.targetBuildingId=-1;}
            else{double bx=b.x+b.w/2.0,by=b.y+b.h/2.0,d=Math.hypot(bx-u.x,by-u.y);
                if(d<=Balance.TANK_RANGE){if(u.cooldown==0){damageBuilding(b,u.weapon==Weapon.HEAVY_CANNON?Balance.ADV_DAMAGE:Balance.TANK_DAMAGE);u.cooldown=Balance.FIRE_COOLDOWN;}}
                else orderMove(u,(int)bx,(int)by);
                return;
            }
        }
        if(target!=null){double d=Math.hypot(target.x-u.x,target.y-u.y);if(d<=Balance.TANK_RANGE){if(u.cooldown==0){projectiles.add(new Projectile(u.x,u.y,target.x,target.y,u.weapon==Weapon.HEAVY_CANNON?Balance.ADV_DAMAGE:Balance.TANK_DAMAGE,u.owner,target.id));u.cooldown=Balance.FIRE_COOLDOWN;}}else if(u.owner==Faction.AI)orderAIMove(u,(int)target.x,(int)target.y);return;}
        if(u.owner==Faction.AI){Building h=buildings.stream().filter(b->b.base()&&b.owner==Faction.PLAYER&&visibleTo(Faction.AI,b.x,b.y)).min(Comparator.comparingDouble(b->Math.hypot(b.x-u.x,b.y-u.y))).orElse(null);if(h!=null)orderAIMove(u,h.laneX,h.laneY);}
    }
    void orderAIMove(Unit u,int x,int y){if(!u.moving||Math.abs(u.tx-x)+Math.abs(u.ty-y)>2){u.tx=x;u.ty=y;u.moving=true;}}
    void projectileTick(){
        for(Projectile p:new ArrayList<>(projectiles)){double dx=p.tx-p.x,dy=p.ty-p.y,d=Math.hypot(dx,dy);if(d<.18){Unit hit=unit(p.targetId);if(hit!=null&&hit.alive()){int damage=p.damage;for(Ruin r:ruins)if(!r.cleared&&Math.abs(hit.x-(r.x+.5))<=1.35&&Math.abs(hit.y-(r.y+.5))<=1.35){damage=(int)Math.ceil(damage*.65);break;}hit.hp-=damage;}projectiles.remove(p);}else{p.x+=dx/d*.18;p.y+=dy/d*.18;}}
        units.removeIf(u->!u.alive());
    }
    void aiThink(){
        aiClock++;if(aiClock<Balance.AI_THINK_TICKS)return;aiClock=0;SideState s=side(Faction.AI);Building h=productionBase(Faction.AI);
        if(h==null){Building neutral=buildings.stream().filter(b->b.base()&&b.owner==Faction.NEUTRAL&&visibleTo(Faction.AI,b.x,b.y)).min(Comparator.comparingDouble(b->Math.hypot(b.x-45,b.y-8))).orElse(null);if(neutral!=null)assignCapture(Faction.AI,neutral);return;}
        if(s.labDamaged&&building(aiHQ).owner==Faction.AI){if(s.credits>=Balance.LAB_REPAIR_CREDITS&&s.materials>=Balance.LAB_REPAIR_MATERIALS)repairLab(Faction.AI);return;}
        if(labAccessible(Faction.AI)&&!s.scavengerUnlocked&&s.credits>=Balance.RESEARCH_CREDITS&&s.materials>=Balance.RESEARCH_MATERIALS)startResearch(Faction.AI,false);
        long owned=buildings.stream().filter(b->b.kind==Kind.FACTORY&&b.owner==Faction.AI&&b.active()).count();
        if(owned<1){Building n=buildings.stream().filter(b->b.kind==Kind.FACTORY&&b.owner==Faction.NEUTRAL).min(Comparator.comparingDouble(b->Math.hypot(b.x-h.x,b.y-h.y))).orElse(null);if(n!=null)assignCapture(Faction.AI,n);else if(countArmy(Faction.AI)<Balance.ARMY_CAP)queueUnit(Faction.AI,Kind.TANK);}
        else if(countArmy(Faction.AI)<Balance.ARMY_CAP&&h.queue==0){if(s.scavengerUnlocked&&units.stream().noneMatch(u->u.owner==Faction.AI&&u.kind==Kind.SCAVENGER))queueUnit(Faction.AI,Kind.SCAVENGER);else queueUnit(Faction.AI,Kind.TANK);}
        for(Unit u:units)if(u.owner==Faction.AI&&u.kind==Kind.TANK){Unit enemy=nearestEnemy(u);if(enemy!=null)orderAIMove(u,(int)enemy.x,(int)enemy.y);else{Building n=buildings.stream().filter(b->b.owner!=Faction.AI&&b.base()&&visibleTo(Faction.AI,b.x,b.y)).min(Comparator.comparingDouble(b->Math.hypot(b.x-u.x,b.y-u.y))).orElse(null);if(n!=null)assignCapture(Faction.AI,n);}}
        Unit scav=units.stream().filter(u->u.owner==Faction.AI&&u.kind==Kind.SCAVENGER).findFirst().orElse(null);if(scav!=null){Ruin r=ruins.stream().filter(q->!q.cleared&&visibleTo(Faction.AI,q.x,q.y)).min(Comparator.comparingDouble(q->Math.hypot(q.x-scav.x,q.y-scav.y))).orElse(null);if(r!=null)orderAIMove(scav,r.x,r.y);}
    }
    void assignCapture(Faction f,Building b){Unit u=units.stream().filter(q->q.owner==f&&q.combat()).min(Comparator.comparingDouble(q->Math.hypot(q.x-b.laneX,q.y-b.laneY))).orElse(null);if(u!=null){u.tx=b.laneX;u.ty=b.laneY;u.moving=true;}}
    void tickWorld(){
        tick++;if(statusTicks>0)statusTicks--;
        reveal(Faction.PLAYER);reveal(Faction.AI);
        if(tick%30==0)for(Building b:buildings)if(b.kind==Kind.FACTORY)factoryIncomeTick(b);
        for(Building b:buildings){productionTick(b);if(b.kind==Kind.HQ){}if(b.kind==Kind.FACTORY&&b.owner!=Faction.NEUTRAL&&b.hp<b.maxHp)b.hp=Math.min(b.maxHp,b.hp+1);}
        for(Faction f:List.of(Faction.PLAYER,Faction.AI))researchTick(f);
        for(Unit u:new ArrayList<>(units)){moveTick(u);combatTick(u);if(u.kind==Kind.SCAVENGER){for(Ruin r:ruins)if(!r.cleared&&Math.abs(u.x-r.x)<1&&Math.abs(u.y-r.y)<1)clearRuinTick(u,r);}}
        for(Building b:buildings)captureTick(b);
        projectileTick();aiThink();checkEnd();
    }
    int captureDuration(Building b){return !b.base()?Balance.CAPTURE_TICKS:b.owner==Faction.NEUTRAL?Balance.BASE_CAPTURE_TICKS:Balance.HQ_CAPTURE_TICKS;}
    int controlledBases(Faction f){int n=0;for(Building b:buildings)if(b.base()&&b.active()&&b.owner==f)n++;return n;}
    void checkEnd(){if(controlledBases(Faction.PLAYER)==0){lost=true;setStatus("All command bases lost. The alien signal has been transmitted.");}else if(controlledBases(Faction.AI)==0){won=true;setStatus("All alien bases neutralized. The signal will never be sent.");}}

    int worldX(int sx){return cameraX+sx/Balance.TILE;}
    int worldY(int sy){return cameraY+(sy-Balance.HUD)/Balance.TILE;}
    void selectAt(int x,int y){selected=null;for(Unit u:units)if(u.owner==Faction.PLAYER&&Math.abs(u.x-(x+.5))<.8&&Math.abs(u.y-(y+.5))<.8){selected=u;selected.selected=true;selectedId=u.id;return;}selectedId=-1;}
    void cameraPan(){int dx=(keyState[KeyEvent.VK_RIGHT]>0?1:0)-(keyState[KeyEvent.VK_LEFT]>0?1:0),dy=(keyState[KeyEvent.VK_DOWN]>0?1:0)-(keyState[KeyEvent.VK_UP]>0?1:0);cameraX=Math.max(0,Math.min(Balance.MAP_W-Balance.VIEW_W,cameraX+dx));cameraY=Math.max(0,Math.min(Balance.MAP_H-Balance.VIEW_H,cameraY+dy));}
    @Override public void actionPerformed(ActionEvent e){if(!intro&&!paused&&!won&&!lost)tickWorld();cameraPan();repaint();}

    @Override protected void paintComponent(Graphics gg){
        super.paintComponent(gg);Graphics2D g=(Graphics2D)gg.create();g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(DARK);g.fillRect(0,0,getWidth(),getHeight());drawMap(g);drawHud(g);if(intro){g.setColor(new Color(0,0,0,235));g.fillRect(35,135,Balance.VIEW_W*Balance.TILE-70,390);g.setColor(new Color(125,210,235));g.setFont(new Font("Dialog",Font.BOLD,24));g.drawString("RIFT // EMERGENCY NETWORK",75,185);g.setColor(Color.WHITE);g.setFont(new Font("Dialog",Font.PLAIN,15));g.drawString("The alien fleet has nearly erased humanity.",75,230);g.drawString("Rift's new AI breached the command network,",75,260);g.drawString("Rift’s AI seized their command and turned their machines against them.",75,285);g.drawString("The invaders severed the network while retaking one base.",75,325);g.drawString("Reconnect abandoned facilities. Keep at least one base alive.",75,355);g.drawString("The aliens need every Earth base to signal their home system.",75,385);g.setColor(new Color(255,220,130));g.drawString("Press any key or click to begin — briefing can be skipped.",75,455);}if(paused||won||lost){g.setColor(new Color(0,0,0,190));g.fillRect(0,Balance.HUD,getWidth(),getHeight()-Balance.HUD);g.setFont(new Font("Dialog",Font.BOLD,32));g.setColor(won?new Color(130,235,170):lost?new Color(255,130,110):Color.WHITE);g.drawString(won?"ALIEN NETWORK DESTROYED":lost?"LAST COMMAND BASE LOST":"PAUSED",150,330);g.setFont(new Font("Dialog",Font.PLAIN,15));g.setColor(Color.WHITE);g.drawString(won?"The alien network is broken. No signal was sent.":lost?"The last base fell. The aliens control Rift's AI and send their signal.":"Press R to restart",95,360);g.drawString("Press R to restart",280,395);}g.dispose();
    }
    void drawMap(Graphics2D g){
        for(int sy=0;sy<Balance.VIEW_H;sy++)for(int sx=0;sx<Balance.VIEW_W;sx++){int x=cameraX+sx,y=cameraY+sy,px=sx*Balance.TILE,py=Balance.HUD+sy*Balance.TILE;if(!exploredPlayer[y][x]){g.setColor(Color.BLACK);g.fillRect(px,py,Balance.TILE,Balance.TILE);continue;}
            BufferedImage tile=terrainAtlas==null?null:terrainAtlas.getSubimage(0,0,56,42);if(tile!=null)g.drawImage(tile,px,py,Balance.TILE,Balance.TILE,null);else{g.setColor(terrain[y][x]==1?new Color(57,62,56):new Color(49,70,57));g.fillRect(px,py,Balance.TILE,Balance.TILE);}
            if(terrain[y][x]==1){g.setColor(new Color(18,25,20));g.fillRect(px+3,py+3,Balance.TILE-6,Balance.TILE-6);}
            for(Ruin r:ruins)if(!r.cleared&&r.x==x&&r.y==y){g.setColor(new Color(120,106,87));g.fillRect(px+2,py+2,Balance.TILE-4,Balance.TILE-4);g.setColor(new Color(195,174,132));g.drawRect(px+4,py+4,Balance.TILE-8,Balance.TILE-8);}
            if(!visiblePlayer[y][x]){g.setColor(new Color(0,0,0,155));g.fillRect(px,py,Balance.TILE,Balance.TILE);}
        }
        for(Building b:buildings){if(!visiblePlayer[Math.max(0,Math.min(Balance.MAP_H-1,b.y))][Math.max(0,Math.min(Balance.MAP_W-1,b.x))]&&!exploredPlayer[b.y][b.x])continue;int x=(b.x-cameraX)*Balance.TILE,y=Balance.HUD+(b.y-cameraY)*Balance.TILE,w=b.w*Balance.TILE,h=b.h*Balance.TILE;g.setColor(b.owner==Faction.PLAYER?PLAYER:b.owner==Faction.AI?ENEMY:NEUTRAL);g.fillRoundRect(x,y,w,h,6,6);g.setColor(Color.WHITE);g.drawRoundRect(x,y,w,h,6,6);g.setColor(Color.BLACK);g.fillRect(x,y-5,w,3);g.setColor(new Color(100,220,140));g.fillRect(x,y-5,(int)(w*(double)b.hp/b.maxHp),3);
            int lx=(b.laneX-cameraX)*Balance.TILE,ly=Balance.HUD+(b.laneY-cameraY)*Balance.TILE;g.setColor(new Color(250,220,120));g.drawRect(lx+3,ly+3,Balance.TILE-6,Balance.TILE-6);if(b.captureProgress>0){g.setColor(Color.WHITE);g.fillRect(lx,ly-4,(int)(Balance.TILE*(double)b.captureProgress/captureDuration(b)),3);}
        }
        for(Unit u:units){if(u.owner==Faction.AI&&!visiblePlayer[(int)u.y][(int)u.x])continue;int x=(int)((u.x-cameraX)*Balance.TILE),y=Balance.HUD+(int)((u.y-cameraY)*Balance.TILE);if(x<0||y<Balance.HUD||x>Balance.VIEW_W*Balance.TILE||y>Balance.HUD+Balance.VIEW_H*Balance.TILE)continue;
            if(wastelandFrames.length>0){BufferedImage sprite=wastelandFrames[(u.kind==Kind.SCAVENGER?5:1)];g.drawImage(sprite,x-10,y-10,20,20,null);}else{g.setColor(u.owner==Faction.PLAYER?PLAYER:ENEMY);g.fillOval(x-8,y-8,16,16);}
            if(u==selected){g.setColor(Color.YELLOW);g.drawOval(x-12,y-12,24,24);}
            g.setColor(Color.BLACK);g.fillRect(x-8,y-14,16,3);g.setColor(new Color(100,230,140));g.fillRect(x-8,y-14,16*u.hp/u.maxHp,3);
        }
        for(Projectile p:projectiles){int x=(int)((p.x-cameraX)*Balance.TILE),y=Balance.HUD+(int)((p.y-cameraY)*Balance.TILE);g.setColor(p.owner==Faction.PLAYER?Color.CYAN:Color.ORANGE);g.fillOval(x-2,y-2,4,4);}
        g.setColor(new Color(230,230,230,70));g.drawRect(0,Balance.HUD,Balance.VIEW_W*Balance.TILE,Balance.VIEW_H*Balance.TILE);
    }
    void drawHud(Graphics2D g){
        g.setColor(PANEL);g.fillRect(0,0,getWidth(),Balance.HUD);SideState p=side(Faction.PLAYER);g.setColor(TEXT);g.setFont(new Font("Dialog",Font.BOLD,18));g.drawString("WRECKLINE RTS",12,23);g.setFont(new Font("Dialog",Font.BOLD,13));g.setColor(new Color(255,210,130));g.drawString("CREDITS "+p.credits,190,22);g.drawString("MATERIALS "+p.materials,320,22);g.setColor(TEXT);g.drawString("ARMY "+countArmy(Faction.PLAYER)+"/"+Balance.ARMY_CAP,460,22);
        g.setFont(new Font("Dialog",Font.PLAIN,11));g.setColor(new Color(165,185,192));g.drawString("LMB select • RMB move / capture lane • arrows pan • 1 tank • 2 scavenger • 3 research • 4 advanced research • 5 repair lab • 6 upgrade tank • B build factory • P pause • R restart",12,45);
        g.setColor(new Color(230,205,145));g.drawString(statusTicks>0?status:"Capture industry. HQ capture lanes decide the match.",12,62);
        int sx=Balance.VIEW_W*Balance.TILE+14;g.setColor(PANEL);g.fillRect(Balance.VIEW_W*Balance.TILE,0,Balance.SIDE,getHeight());g.setColor(TEXT);g.setFont(new Font("Dialog",Font.BOLD,16));g.drawString("COMMAND",sx,24);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.drawString("Laboratory: "+(!labAccessible(Faction.PLAYER)?"OFFLINE":p.labDamaged?"DAMAGED":"ONLINE"),sx,50);g.drawString("Scavenger tech: "+(p.scavengerUnlocked?"READY":"LOCKED"),sx,70);g.drawString("Advanced weapon: "+(p.advancedUnlocked?"READY":"LOCKED"),sx,90);
        g.drawString("Production:",sx,128);Building h=productionBase(Faction.PLAYER);g.drawString(h==null?"NO BASE":h.queue==0?"Queue empty":(h.queue==1?"Tank":"Scavenger")+" "+h.queueTicks+"/"+(h.queue==1?Balance.TANK_BUILD_TICKS:Balance.SCAV_BUILD_TICKS),sx,148);
        g.drawString("Selected: "+(selected==null?"none":selected.kind+" #"+selected.id),sx,185);if(selected!=null)g.drawString("HP "+selected.hp+"/"+selected.maxHp,sx,205);
        g.setColor(new Color(180,200,208));g.drawString("Keys:",sx,245);g.drawString("1  Queue tank",sx,265);g.drawString("2  Queue scavenger",sx,285);g.drawString("3  Research scavenger",sx,305);g.drawString("4  Research cannon",sx,325);g.drawString("5  Repair lab",sx,345);g.drawString("6  Upgrade selected tank",sx,365);g.drawString("B  Build factory (expensive)",sx,385);
        g.drawString("Factories: "+buildings.stream().filter(b->b.kind==Kind.FACTORY&&b.owner==Faction.PLAYER).count(),sx,410);g.drawString("Ruins: cover until cleared",sx,430);
        g.setColor(new Color(110,145,160));g.drawString("Large battlefield 56 x 40",sx,480);g.drawString("AI uses local vision only",sx,500);
    }

    @Override public void keyPressed(KeyEvent e){if(intro){intro=false;repaint();return;}int k=e.getKeyCode();if(k>=0&&k<keyState.length)keyState[k]=1;if(k==KeyEvent.VK_P)paused=!paused;if(k==KeyEvent.VK_R&&(won||lost))newGame();if(k==KeyEvent.VK_1)queueUnit(Faction.PLAYER,Kind.TANK);if(k==KeyEvent.VK_2)queueUnit(Faction.PLAYER,Kind.SCAVENGER);if(k==KeyEvent.VK_3)startResearch(Faction.PLAYER,false);if(k==KeyEvent.VK_4)startResearch(Faction.PLAYER,true);if(k==KeyEvent.VK_5)repairLab(Faction.PLAYER);if(k==KeyEvent.VK_6&&selected!=null)installAdvancedWeapon(selected);if(k==KeyEvent.VK_B)buildMode=!buildMode;}
    @Override public void keyReleased(KeyEvent e){int k=e.getKeyCode();if(k>=0&&k<keyState.length)keyState[k]=0;}
    @Override public void keyTyped(KeyEvent e){}
    @Override public void mousePressed(MouseEvent e){requestFocusInWindow();if(intro){intro=false;repaint();return;}if(e.getX()>=Balance.VIEW_W*Balance.TILE||e.getY()<Balance.HUD)return;int x=worldX(e.getX()),y=worldY(e.getY());if(x<0||y<0||x>=Balance.MAP_W||y>=Balance.MAP_H)return;if(e.getButton()==MouseEvent.BUTTON1){if(buildMode){if(buildFactory(Faction.PLAYER,x,y))setStatus("Factory foundation placed.");else setStatus("Cannot build here or insufficient resources.");buildMode=false;}else selectAt(x,y);}else if(e.getButton()==MouseEvent.BUTTON3){if(selected!=null){Building target=buildings.stream().filter(b->b.owner==Faction.AI&&b.kind!=Kind.HQ&&visibleTo(Faction.PLAYER,b.x,b.y)&&x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h).findFirst().orElse(null);if(target!=null&&selected.combat()){selected.targetBuildingId=target.id;orderMove(selected,target.x,target.y);}else orderMove(selected,x,y);}else{Building b=buildings.stream().filter(q->q.kind==Kind.FACTORY&&q.owner==Faction.NEUTRAL).min(Comparator.comparingDouble(q->Math.hypot(q.laneX-x,q.laneY-y))).orElse(null);if(b!=null)assignCapture(Faction.PLAYER,b);}}}
    @Override public void mouseMoved(MouseEvent e){mouseX=e.getX();mouseY=e.getY();}
    @Override public void mouseDragged(MouseEvent e){mouseMoved(e);}
    @Override public void mouseClicked(MouseEvent e){}
    @Override public void mouseReleased(MouseEvent e){}
    @Override public void mouseEntered(MouseEvent e){}
    @Override public void mouseExited(MouseEvent e){}

    public static void main(String[] args){
        if(args.length>0&&args[0].equals("--test")){runTests();return;}
        SwingUtilities.invokeLater(()->{JFrame f=new JFrame("WRECKLINE RTS");WrecklineRTS g=new WrecklineRTS();if(args.length>1&&args[0].equals("--capture"))g.intro=false;f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setContentPane(g);f.pack();f.setResizable(false);f.setLocationRelativeTo(null);f.setVisible(true);g.requestFocusInWindow();
            if(args.length>1&&args[0].equals("--capture"))new javax.swing.Timer(2200,e->{try{g.intro=false;ImageIO.write(new Robot().createScreenCapture(f.getBounds()),"png",new File(args[1]));((javax.swing.Timer)e.getSource()).stop();f.dispose();System.exit(0);}catch(Exception ex){ex.printStackTrace();System.exit(2);}}){{setRepeats(false);start();}};
        });
    }
}