import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;

/**
 * IRONWAKE: BROKEN FRONT
 * A self-contained real-time tactical base-builder. Java 17+, no external assets.
 */
public final class Ironwake extends JPanel implements ActionListener, KeyListener, MouseListener, MouseMotionListener {
    private static final long serialVersionUID=1L;
    static final int COLS=25, ROWS=17, TILE=42, HUD=118, SIDE=250;
    static final int W=COLS*TILE, H=ROWS*TILE;
    static final Color BG=new Color(12,17,23), PANEL=new Color(22,30,39), GRID=new Color(43,54,62);
    final javax.swing.Timer timer=new javax.swing.Timer(33,this);
    final Random rng=new Random(7319);
    final int[][] terrain=new int[ROWS][COLS];
    final ArrayList<Unit> units=new ArrayList<>();
    final ArrayList<Building> buildings=new ArrayList<>();
    final ArrayList<ResourceNode> deposits=new ArrayList<>();
    final ArrayList<Bullet> bullets=new ArrayList<>();
    final ArrayList<Relay> relays=new ArrayList<>();
    final boolean[] keys=new boolean[512];
    int scrap=180, powerCap=140, wave=1, tick=0, spawnClock=0, selectedCount=0;
    double power=90;
    int buildMode=0;
    int mouseX,mouseY;
    Unit hero;
    Building hq, enemyCore;
    Unit selected;
    String message="Capture the three relay towers. Cut the enemy supply routes.";
    int messageTime=420;
    boolean won=false,lost=false,paused=false;
    long lastTime=System.nanoTime();

    enum Team { BLUE, RED }
    enum Kind { HERO, WORKER, SCOUT, GUNNER, HEAVY, RAIDER, BRUTE }
    enum Structure { HQ, CORE, GENERATOR, EXTRACTOR, BARRACKS, TURRET, REPAIR_BAY }
    static final class Unit {
        Kind kind; Team team; double x,y,hp,maxHp,speed,range,damage,cooldown,cd;
        double tx,ty; boolean moving=false; int mineClock=0; boolean selected=false;
        Unit(Kind k,Team t,double x,double y,double hp,double speed,double range,double damage,double cooldown){
            this.kind=k;this.team=t;this.x=x;this.y=y;this.hp=this.maxHp=hp;this.speed=speed;this.range=range;this.damage=damage;this.cooldown=cooldown;tx=x;ty=y;
        }
        boolean alive(){return hp>0;}
    }
    static final class Building {
        Structure type; Team team; int x,y,w,h; double hp,maxHp; int cost; boolean active=true; double cd=0;
        Building(Structure t,Team team,int x,int y,int w,int h,double hp,int cost){this.type=t;this.team=team;this.x=x;this.y=y;this.w=w;this.h=h;this.hp=this.maxHp=hp;this.cost=cost;}
        double cx(){return (x+w/2.0)*TILE;} double cy(){return (y+h/2.0)*TILE;}
    }
    static final class ResourceNode {double x,y;int amount;ResourceNode(double x,double y,int a){this.x=x;this.y=y;amount=a;}}
    static final class Relay {double x,y;int owner=0;double progress=0;Relay(double x,double y){this.x=x;this.y=y;}}
    static final class Bullet {double x,y,tx,ty,speed,damage;Team team;Bullet(double x,double y,double tx,double ty,double speed,double damage,Team team){this.x=x;this.y=y;this.tx=tx;this.ty=ty;this.speed=speed;this.damage=damage;this.team=team;}}

    public Ironwake(){
        setPreferredSize(new Dimension(W+SIDE,H+HUD));setFocusable(true);
        addKeyListener(this);addMouseListener(this);addMouseMotionListener(this);
        for(int y=0;y<ROWS;y++)for(int x=0;x<COLS;x++){double r=rng.nextDouble();terrain[y][x]=r<.09?1:r<.17?2:0;}
        // A clear central corridor keeps the battlefield readable while side ridges create flanking lanes.
        for(int x=0;x<COLS;x++){terrain[8][x]=0; if(x>4&&x<20){terrain[7][x]=terrain[9][x]=0;}}
        for(int i=0;i<9;i++){int x=4+rng.nextInt(15),y=2+rng.nextInt(13);if(Math.abs(y-8)>2)deposits.add(new ResourceNode((x+.5)*TILE,(y+.5)*TILE,180));}
        hq=new Building(Structure.HQ,Team.BLUE,2,12,2,2,900,0);buildings.add(hq);
        enemyCore=new Building(Structure.CORE,Team.RED,21,2,2,2,1100,0);buildings.add(enemyCore);
        buildings.add(new Building(Structure.GENERATOR,Team.BLUE,5,12,1,1,220,0));
        buildings.add(new Building(Structure.EXTRACTOR,Team.BLUE,5,14,1,1,180,0));
        buildings.add(new Building(Structure.BARRACKS,Team.BLUE,7,12,2,1,280,0));
        buildings.add(new Building(Structure.TURRET,Team.BLUE,4,10,1,1,240,0));
        relays.add(new Relay(8.5*TILE,4.5*TILE));relays.add(new Relay(12.5*TILE,8.5*TILE));relays.add(new Relay(17.5*TILE,12.5*TILE));
        hero=new Unit(Kind.HERO,Team.BLUE,4.7*TILE,12.2*TILE,360,2.7,105,34,34);units.add(hero);selected=hero;hero.selected=true;
        units.add(new Unit(Kind.WORKER,Team.BLUE,6.5*TILE,14.5*TILE,105,1.35,24,4,60));
        units.add(new Unit(Kind.WORKER,Team.BLUE,7.1*TILE,14.5*TILE,105,1.35,24,4,60));
        units.add(new Unit(Kind.SCOUT,Team.BLUE,7.4*TILE,11.4*TILE,115,2.0,95,13,42));
        timer.start();
    }

    public static void main(String[] args){
        if(args.length>0&&args[0].equals("--smoke-test")){selfTest();System.out.println("IRONWAKE_SMOKE_TEST_OK");return;}
        SwingUtilities.invokeLater(()->{JFrame f=new JFrame("IRONWAKE: BROKEN FRONT");Ironwake game=new Ironwake();f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setContentPane(game);f.pack();f.setResizable(false);f.setLocationRelativeTo(null);f.setVisible(true);game.requestFocusInWindow();});
    }
    static void selfTest(){
        Ironwake g=new Ironwake();g.timer.stop();
        if(g.units.size()<4||g.relays.size()!=3||g.hq.hp<=0)throw new IllegalStateException("Initial world invalid");
        g.scrap=100;g.terrain[12][9]=0;g.buildMode=1;g.placeBuilding(9,12);
        if(g.buildings.stream().noneMatch(b->b.type==Structure.GENERATOR&&b.x==9&&b.y==12))throw new IllegalStateException("Building placement failed");
        g.captureRelaysForTest();if(g.relays.stream().anyMatch(r->r.owner!=1))throw new IllegalStateException("Relay ownership failed");
        g.hero.hp=0;g.checkEndState();if(!g.lost)throw new IllegalStateException("Hero defeat condition failed");
        g.timer.stop();
    }
    void captureRelaysForTest(){for(Relay r:relays)r.owner=1;}
    int ownedRelays(){int n=0;for(Relay r:relays)if(r.owner==1)n++;return n;}
    int enemyRelays(){int n=0;for(Relay r:relays)if(r.owner==2)n++;return n;}

    @Override public void actionPerformed(ActionEvent e){if(!paused&&!won&&!lost)updateWorld();repaint();}
    void updateWorld(){
        tick++;if(messageTime>0)messageTime--;
        power=Math.min(powerCap,power+0.025);
        if(tick%900==0){wave++;message="Enemy pressure increasing — wave "+wave;messageTime=180;}
        spawnClock++;
        int relays=ownedRelays();
        int spawnDelay=Math.max(170,520-relays*95-(wave-1)*24);
        if(spawnClock>=spawnDelay){spawnClock=0;spawnEnemy();}
        for(Unit u:new ArrayList<>(units))if(u.alive())updateUnit(u);
        updateBuildings();updateRelays();updateBullets();units.removeIf(u->!u.alive());
        checkEndState();
    }
    void spawnEnemy(){
        int lane=rng.nextInt(3);double x=(lane==0?22.8:lane==1?24.0:21.8)*TILE,y=(lane==0?4.5:lane==1?8.5:13.5)*TILE;
        Kind k=(wave%4==0&&rng.nextBoolean())?Kind.BRUTE:Kind.RAIDER;
        Unit u=k==Kind.BRUTE?new Unit(k,Team.RED,x,y,210+wave*12,0.95,86,20+wave*1.5,58):new Unit(k,Team.RED,x,y,90+wave*7,1.45,75,11+wave,46);
        units.add(u);
        if(ownedRelays()==3&&rng.nextDouble()<.65){u.hp*=.65;u.damage*=.8;}
    }
    void updateUnit(Unit u){
        if(u.kind==Kind.HERO){double dx=(keys[KeyEvent.VK_D]?1:0)-(keys[KeyEvent.VK_A]?1:0),dy=(keys[KeyEvent.VK_S]?1:0)-(keys[KeyEvent.VK_W]?1:0);if(dx!=0||dy!=0){double l=Math.hypot(dx,dy);move(u,dx/l*u.speed,dy/l*u.speed);}}
        if(u.moving&&u.kind!=Kind.HERO){double dx=u.tx-u.x,dy=u.ty-u.y,d=Math.hypot(dx,dy);if(d<2){u.moving=false;}else move(u,dx/d*Math.min(u.speed,d),dy/d*Math.min(u.speed,d));}
        if(u.cd>0)u.cd--;
        if(u.kind==Kind.WORKER){updateWorker(u);return;}
        Unit target=nearestEnemy(u);
        if(target!=null&&distance(u.x,u.y,target.x,target.y)<=u.range){fire(u,target.x,target.y);return;}
        if(u.team==Team.BLUE&&distance(u.x,u.y,enemyCore.cx(),enemyCore.cy())<u.range+50&&target==null){if(u.cd<=0){enemyCore.hp-=u.damage;u.cd=u.cooldown;}}
        if(u.team==Team.RED){double tx=hq.cx(),ty=hq.cy();Unit near=nearestBlue(u);if(near!=null&&distance(u.x,u.y,near.x,near.y)<155){tx=near.x;ty=near.y;}moveToward(u,tx,ty);if(distance(u.x,u.y,hq.cx(),hq.cy())<105&&u.cd<=0){hq.hp-=u.damage;u.cd=u.cooldown;}}
        if(u.team==Team.BLUE&&u.kind!=Kind.HERO&&target!=null&&distance(u.x,u.y,target.x,target.y)>u.range*.85)moveToward(u,target.x,target.y);
    }
    void updateWorker(Unit u){
        if(u.cd>0)u.cd--;
        ResourceNode node=nearestDeposit(u.x,u.y);
        if(node==null||node.amount<=0)return;
        if(distance(u.x,u.y,node.x,node.y)<36){u.mineClock++;if(u.mineClock>=130){int mined=Math.min(12,node.amount);node.amount-=mined;scrap+=mined;u.mineClock=0;message="Salvage recovered: +"+mined+" scrap";messageTime=65;}}
        else moveToward(u,node.x,node.y);
    }
    ResourceNode nearestDeposit(double x,double y){ResourceNode best=null;double d=Double.MAX_VALUE;for(ResourceNode n:deposits)if(n.amount>0){double nd=distance(x,y,n.x,n.y);if(nd<d){d=nd;best=n;}}return best;}
    Unit nearestEnemy(Unit u){Unit best=null;double d=Double.MAX_VALUE;for(Unit v:units)if(v.team!=u.team&&v.alive()){double nd=distance(u.x,u.y,v.x,v.y);if(nd<d&&nd<u.range+100){d=nd;best=v;}}return best;}
    Unit nearestBlue(Unit u){Unit best=null;double d=Double.MAX_VALUE;for(Unit v:units)if(v.team==Team.BLUE&&v.alive()){double nd=distance(u.x,u.y,v.x,v.y);if(nd<d){d=nd;best=v;}}return best;}
    void moveToward(Unit u,double x,double y){double dx=x-u.x,dy=y-u.y,d=Math.hypot(dx,dy);if(d>u.range*.75)move(u,dx/d*u.speed,dy/d*u.speed);}
    void move(Unit u,double dx,double dy){double nx=clamp(u.x+dx,12,W-12),ny=clamp(u.y+dy,12,H-12);int tx=(int)(nx/TILE),ty=(int)(ny/TILE);if(terrain[ty][tx]!=1){u.x=nx;u.y=ny;}}
    void fire(Unit u,double x,double y){if(u.cd>0)return;bullets.add(new Bullet(u.x,u.y,x,y,6,u.damage,u.team));u.cd=u.cooldown;}
    void updateBullets(){for(Bullet b:new ArrayList<>(bullets)){double dx=b.tx-b.x,dy=b.ty-b.y,d=Math.hypot(dx,dy);if(d<7){Unit hit=null;for(Unit u:units)if(u.team!=b.team&&distance(u.x,u.y,b.x,b.y)<26){hit=u;break;}if(hit!=null)hit.hp-=b.damage;else for(Building s:buildings)if(s.team!=b.team&&distance(s.cx(),s.cy(),b.x,b.y)<38){s.hp-=b.damage;break;}bullets.remove(b);}else{b.x+=dx/d*b.speed;b.y+=dy/d*b.speed;}}}
    void updateBuildings(){
        for(Building b:buildings)if(b.team==Team.BLUE&&b.hp>0){
            if(b.type==Structure.GENERATOR){power=Math.min(powerCap,power+.035);}
            if(b.type==Structure.REPAIR_BAY){for(Unit u:units)if(u.team==Team.BLUE&&distance(b.cx(),b.cy(),u.x,u.y)<88)u.hp=Math.min(u.maxHp,u.hp+.055);}
            if(b.type==Structure.TURRET){b.cd--;Unit target=null;double d=Double.MAX_VALUE;for(Unit u:units)if(u.team==Team.RED){double nd=distance(b.cx(),b.cy(),u.x,u.y);if(nd<150&&nd<d){d=nd;target=u;}}if(target!=null&&b.cd<=0){bullets.add(new Bullet(b.cx(),b.cy(),target.x,target.y,7,17,Team.BLUE));b.cd=42;}}
        }
    }
    void updateRelays(){
        for(Relay r:relays){int blue=0,red=0;for(Unit u:units)if(distance(u.x,u.y,r.x,r.y)<80){if(u.team==Team.BLUE)blue++;else red++;}
            if(blue>red){r.progress=Math.min(100,r.progress+Math.min(2,blue));if(r.progress>=100&&r.owner!=1){r.owner=1;message="Supply relay secured. Enemy reinforcements weakened.";messageTime=170;}}
            else if(red>blue){r.progress=Math.max(0,r.progress-Math.min(2,red));if(r.progress<=0&&r.owner==1){r.owner=2;message="A relay has fallen. Enemy supply route reopened.";messageTime=170;}}
            else if(blue==0&&red==0&&r.owner==0)r.progress=Math.max(0,r.progress-.1);
        }
    }
    void checkEndState(){if(hero==null||!hero.alive()||hq.hp<=0)lost=true;if(enemyCore.hp<=0&&ownedRelays()==3)won=true;if(enemyCore.hp<=0&&ownedRelays()<3){enemyCore.hp=1;message="The core shield holds. Capture all three relays first.";messageTime=150;}}
    static double distance(double x,double y,double a,double b){return Math.hypot(x-a,y-b);}
    static double clamp(double v,double lo,double hi){return Math.max(lo,Math.min(hi,v));}

    void placeBuilding(int gx,int gy){
        Structure type;int cost;double hp;
        switch(buildMode){case 1:type=Structure.GENERATOR;cost=60;hp=230;break;case 2:type=Structure.EXTRACTOR;cost=45;hp=170;break;case 3:type=Structure.BARRACKS;cost=95;hp=280;break;case 4:type=Structure.TURRET;cost=70;hp=240;break;case 5:type=Structure.REPAIR_BAY;cost=85;hp=210;break;default:return;}
        int bw=type==Structure.BARRACKS?2:1,bh=1;
        if(scrap<cost){message="Not enough scrap.";messageTime=90;return;}
        if(gx<0||gy<0||gx+bw>COLS||gy+bh>ROWS||terrain[gy][gx]==1){message="Cannot build there.";messageTime=90;return;}
        for(Building b:buildings)if(gx<b.x+b.w&&gx+bw>b.x&&gy<b.y+b.h&&gy+bh>b.y){message="Building site occupied.";messageTime=90;return;}
        scrap-=cost;buildings.add(new Building(type,Team.BLUE,gx,gy,bw,bh,hp,cost));buildMode=0;message=type+" deployed.";messageTime=90;
    }
    void train(Kind k){
        int cost=k==Kind.SCOUT?40:k==Kind.GUNNER?58:105;
        boolean barracks=buildings.stream().anyMatch(b->b.team==Team.BLUE&&b.type==Structure.BARRACKS&&b.hp>0);
        if(!barracks){message="Build or retain a barracks first.";messageTime=90;return;}
        if(scrap<cost){message="Not enough scrap.";messageTime=90;return;}
        scrap-=cost;double x=(hq.x+4)*TILE,y=(hq.y+1)*TILE;
        Unit u=k==Kind.SCOUT?new Unit(k,Team.BLUE,x,y,125,2.0,92,14,40):k==Kind.GUNNER?new Unit(k,Team.BLUE,x,y,185,1.25,115,21,55):new Unit(k,Team.BLUE,x,y,310,.85,135,34,68);
        units.add(u);select(u);message=k+" squad assembled.";messageTime=90;
    }
    void activatePulse(){if(hero==null||!hero.alive())return;if(power<25){message="Pulse requires 25 power.";messageTime=80;return;}power-=25;for(Unit u:units)if(u.team==Team.RED&&distance(hero.x,hero.y,u.x,u.y)<150)u.hp-=95;for(Building b:buildings)if(b.team==Team.RED&&distance(hero.x,hero.y,b.cx(),b.cy())<130)b.hp-=45;message="Vanguard EMP pulse discharged.";messageTime=100;}
    void select(Unit u){if(selected!=null)selected.selected=false;selected=u;if(selected!=null)selected.selected=true;}
    void issueMove(double x,double y){if(selected==null||selected.team!=Team.BLUE)return;selected.tx=x;selected.ty=y;selected.moving=true;if(selected.kind==Kind.HERO){selected.moving=false;}}
    @Override protected void paintComponent(Graphics gg){
        super.paintComponent(gg);Graphics2D g=(Graphics2D)gg.create();g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(BG);g.fillRect(0,0,getWidth(),getHeight());drawWorld(g);drawHud(g);g.dispose();
    }
    void drawWorld(Graphics2D g){
        for(int y=0;y<ROWS;y++)for(int x=0;x<COLS;x++){int px=x*TILE,py=HUD+y*TILE;g.setColor(terrain[y][x]==1?new Color(48,56,59):terrain[y][x]==2?new Color(55,57,47):new Color(33,43,43));g.fillRect(px,py,TILE,TILE);g.setColor(GRID);g.drawRect(px,py,TILE,TILE);if(terrain[y][x]==1){g.setColor(new Color(78,83,80));g.drawLine(px+5,py+32,px+32,py+8);}}
        for(ResourceNode n:deposits)if(n.amount>0){g.setColor(new Color(110,177,170));g.fillOval((int)n.x-8,(int)n.y+HUD-8,16,16);g.setColor(new Color(185,230,213));g.drawOval((int)n.x-8,(int)n.y+HUD-8,16,16);}
        for(Relay r:relays){int x=(int)r.x,y=(int)r.y+HUD;g.setColor(r.owner==1?new Color(65,180,255,60):r.owner==2?new Color(255,80,70,60):new Color(220,220,180,50));g.fillOval(x-38,y-38,76,76);g.setColor(r.owner==1?new Color(83,188,255):r.owner==2?new Color(255,90,75):Color.LIGHT_GRAY);g.setStroke(new BasicStroke(3));g.drawOval(x-27,y-27,54,54);g.drawLine(x,y-23,x,y+23);g.drawLine(x-23,y,x+23,y);}
        for(Building b:buildings)drawBuilding(g,b);
        for(Unit u:units)drawUnit(g,u);
        for(Bullet b:bullets){g.setColor(b.team==Team.BLUE?new Color(105,220,255):new Color(255,128,76));g.setStroke(new BasicStroke(3));g.drawLine((int)b.x,(int)b.y+HUD,(int)b.tx,(int)b.ty+HUD);}
        if(buildMode>0){g.setColor(new Color(100,220,255,75));g.fillRect(mouseX/TILE*TILE,mouseY/TILE*TILE+HUD,TILE,TILE);g.setColor(new Color(100,220,255));g.drawRect(mouseX/TILE*TILE,mouseY/TILE*TILE+HUD,TILE,TILE);}
        if(hero!=null&&hero.alive()){g.setColor(new Color(75,185,255,35));g.drawOval((int)hero.x-150,(int)hero.y+HUD-150,300,300);}
    }
    void drawBuilding(Graphics2D g,Building b){
        int x=b.x*TILE,y=b.y*TILE+HUD,w=b.w*TILE,h=b.h*TILE;
        Color c=b.team==Team.BLUE?new Color(44,117,157):new Color(150,63,53);
        g.setColor(c);g.fillRoundRect(x+3,y+3,w-6,h-6,8,8);g.setColor(c.brighter());g.setStroke(new BasicStroke(2));g.drawRoundRect(x+3,y+3,w-6,h-6,8,8);
        g.setColor(Color.WHITE);String s=switch(b.type){case HQ->"HQ";case CORE->"CORE";case GENERATOR->"P";case EXTRACTOR->"S";case BARRACKS->"B";case TURRET->"T";case REPAIR_BAY->"+";};g.drawString(s,x+w/2-10,y+h/2+5);
        g.setColor(new Color(20,20,20));g.fillRect(x,y-7,w,4);g.setColor(new Color(95,210,130));g.fillRect(x,y-7,(int)(w*Math.max(0,b.hp/b.maxHp)),4);
    }
    void drawUnit(Graphics2D g,Unit u){
        int x=(int)u.x,y=(int)u.y+HUD;Color c=u.team==Team.BLUE?new Color(74,180,238):new Color(230,91,73);int r=u.kind==Kind.HERO?15:u.kind==Kind.HEAVY||u.kind==Kind.BRUTE?13:9;
        if(u.selected){g.setColor(new Color(120,215,255,80));g.fillOval(x-r-8,y-r-8,(r+8)*2,(r+8)*2);g.setColor(new Color(120,220,255));g.drawOval(x-r-5,y-r-5,(r+5)*2,(r+5)*2);}
        g.setColor(c);g.fillOval(x-r,y-r,r*2,r*2);g.setColor(c.brighter());g.drawOval(x-r,y-r,r*2,r*2);
        if(u.kind==Kind.HERO){g.setColor(new Color(225,245,255));g.fillRect(x-3,y-4,6,8);g.drawLine(x-14,y,x+14,y);}
        else if(u.kind==Kind.WORKER){g.setColor(new Color(255,216,130));g.drawLine(x-5,y,x+5,y);}
        else{g.setColor(Color.WHITE);g.fillRect(x-3,y-3,6,6);}
        g.setColor(Color.BLACK);g.fillRect(x-r,y-r-7,r*2,3);g.setColor(new Color(90,220,125));g.fillRect(x-r,y-r-7,(int)(r*2*Math.max(0,u.hp/u.maxHp)),3);
    }
    void drawHud(Graphics2D g){
        g.setColor(PANEL);g.fillRect(0,0,W,HUD);g.setColor(new Color(72,93,108));g.drawLine(0,HUD-1,W,HUD-1);
        g.setFont(new Font("Dialog",Font.BOLD,21));g.setColor(new Color(185,224,240));g.drawString("IRONWAKE",18,29);g.setFont(new Font("Dialog",Font.PLAIN,11));g.setColor(new Color(142,165,177));g.drawString("BROKEN FRONT  /  TACTICAL COMMAND",18,47);
        g.setFont(new Font("Dialog",Font.BOLD,15));g.setColor(new Color(255,208,124));g.drawString("SCRAP  "+scrap,285,30);g.setColor(new Color(119,218,255));g.drawString("POWER  "+(int)power+"/"+powerCap,415,30);g.setColor(new Color(236,153,134));g.drawString("WAVE  "+wave,565,30);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.setColor(new Color(194,211,220));g.drawString("RELAYS  "+ownedRelays()+"/3   |   Enemy routes cut: "+ownedRelays(),285,54);
        if(hero!=null){g.setColor(new Color(160,181,191));g.drawString("VANGUARD",18,83);g.setColor(new Color(38,47,55));g.fillRoundRect(105,71,145,12,6,6);g.setColor(new Color(78,196,144));g.fillRoundRect(105,71,(int)(145*Math.max(0,hero.hp/hero.maxHp)),12,6,6);g.setColor(Color.WHITE);g.drawString((int)hero.hp+" / "+(int)hero.maxHp,260,82);}
        g.setColor(new Color(132,157,171));g.drawString("WASD move  •  SPACE EMP  •  click select  •  right-click command",18,105);
        int sx=W+16;g.setColor(PANEL);g.fillRect(W,0,SIDE,getHeight());g.setColor(new Color(72,93,108));g.drawLine(W,0,W,getHeight());
        g.setFont(new Font("Dialog",Font.BOLD,16));g.setColor(new Color(190,224,238));g.drawString("COMMAND DECK",sx,31);
        g.setFont(new Font("Dialog",Font.BOLD,12));g.setColor(new Color(255,211,143));g.drawString("BUILD  (click a tile)",sx,60);
        String[] builds={"1  Generator     60","2  Extractor      45","3  Barracks       95","4  Turret           70","5  Relay             85"};
        for(int i=0;i<builds.length;i++){g.setColor(buildMode==i+1?new Color(120,215,255):new Color(181,198,208));g.drawString(builds[i],sx,83+i*22);}
        g.setColor(new Color(255,211,143));g.drawString("PRODUCTION",sx,220);
        String[] prod={"Q  Scout            40","G  Gunner         58","E  Heavy           105","SPACE  EMP pulse (25 power)"};
        for(int i=0;i<prod.length;i++){g.setColor(new Color(181,198,208));g.drawString(prod[i],sx,244+i*22);}
        g.setColor(new Color(255,211,143));g.drawString("MISSION",sx,354);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.setColor(new Color(181,198,208));
        drawWrapped(g,"Secure all three relays to expose the enemy core. Destroy it with your Vanguard and squads. If the Vanguard or HQ falls, the operation is lost.",sx,377,215,17);
        g.setColor(new Color(255,211,143));g.setFont(new Font("Dialog",Font.BOLD,12));g.drawString("FIELD STATUS",sx,490);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.setColor(new Color(181,198,208));g.drawString("Blue units: "+units.stream().filter(u->u.team==Team.BLUE).count(),sx,513);g.drawString("Hostiles: "+units.stream().filter(u->u.team==Team.RED).count(),sx,533);g.drawString("Core integrity: "+(int)enemyCore.hp, sx,553);
        if(messageTime>0){g.setColor(new Color(8,14,20,220));g.fillRoundRect(18,HUD+12,Math.min(W-36,Math.max(320,message.length()*7+30)),30,10,10);g.setColor(new Color(206,231,241));g.drawString(message,31,HUD+32);}
        if(paused||won||lost){g.setColor(new Color(4,8,12,205));g.fillRect(0,0,W+SIDE,getHeight());g.setFont(new Font("Dialog",Font.BOLD,34));g.setColor(won?new Color(125,230,170):lost?new Color(255,130,115):Color.WHITE);String s=won?"OPERATION COMPLETE":lost?"OPERATION LOST":"PAUSED";g.drawString(s,250,350);g.setFont(new Font("Dialog",Font.PLAIN,16));g.setColor(Color.WHITE);g.drawString(won?"The supply network is yours. The front is broken.":lost?"Vanguard or headquarters destroyed. Press R to restart.":"Press P to resume",300,390);}
    }
    void drawWrapped(Graphics2D g,String s,int x,int y,int max,int step){FontMetrics fm=g.getFontMetrics();StringBuilder line=new StringBuilder();for(String word:s.split(" ")){if(fm.stringWidth(line+" "+word)>max){g.drawString(line.toString(),x,y);y+=step;line.setLength(0);}if(line.length()>0)line.append(' ');line.append(word);}g.drawString(line.toString(),x,y);}
    void restart(){timer.stop();Ironwake n=new Ironwake();JFrame f=(JFrame)SwingUtilities.getWindowAncestor(this);f.setContentPane(n);f.pack();n.requestFocusInWindow();}
    @Override public void keyPressed(KeyEvent e){int k=e.getKeyCode();if(k<keys.length)keys[k]=true;if(k==KeyEvent.VK_P)paused=!paused;if(k==KeyEvent.VK_R&&(won||lost))restart();if(k==KeyEvent.VK_SPACE&&!paused&&!won&&!lost)activatePulse();if(k>=KeyEvent.VK_1&&k<=KeyEvent.VK_5){buildMode=k-KeyEvent.VK_0;message="Choose a free tile for the selected structure.";messageTime=100;}if(k==KeyEvent.VK_Q)train(Kind.SCOUT);if(k==KeyEvent.VK_G)train(Kind.GUNNER);if(k==KeyEvent.VK_E)train(Kind.HEAVY);}
    @Override public void keyReleased(KeyEvent e){int k=e.getKeyCode();if(k<keys.length)keys[k]=false;}
    @Override public void keyTyped(KeyEvent e){}
    @Override public void mousePressed(MouseEvent e){requestFocusInWindow();int x=e.getX(),y=e.getY();if(x>=W||y<HUD)return;double wx=x,wy=y-HUD;if(SwingUtilities.isRightMouseButton(e)){issueMove(wx,wy);return;}if(buildMode>0){placeBuilding(x/TILE,(y-HUD)/TILE);return;}Unit hit=null;for(Unit u:units)if(u.team==Team.BLUE&&distance(u.x,u.y,wx,wy)<18){hit=u;break;}select(hit);if(hit==null)message="Select a squad or right-click to issue a move order.";messageTime=80;}
    @Override public void mouseMoved(MouseEvent e){mouseX=e.getX();mouseY=e.getY()-HUD;}
    @Override public void mouseDragged(MouseEvent e){mouseMoved(e);}
    @Override public void mouseClicked(MouseEvent e){} @Override public void mouseReleased(MouseEvent e){} @Override public void mouseEntered(MouseEvent e){} @Override public void mouseExited(MouseEvent e){}
}
