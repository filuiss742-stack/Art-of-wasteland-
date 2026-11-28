import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.util.*;
import java.util.List;

/**
 * WRECKLINE: FIELD ASSEMBLY
 * Real-time tactics built around component-level combat and battlefield salvage.
 * Java 17+, no external game libraries or downloaded art.
 */
public final class Wreckline extends JPanel implements ActionListener, KeyListener, MouseListener {
    private static final long serialVersionUID=1L;
    static final int C=24,R=16,T=40,TOP=104,MAP_W=C*T,MAP_H=R*T,SIDE=270;
    static final Color BG=new Color(13,18,22),PANEL=new Color(25,34,40),GRID=new Color(43,56,61);
    final javax.swing.Timer timer=new javax.swing.Timer(33,this);
    final Random random=new Random(8128);
    final BufferedImage hqTexture=loadAsset("/assets/original/wasteland/graphics_file.dat.embedded-1.png");
    final BufferedImage towerTexture=loadAsset("/assets/original/wasteland/graphics_file.dat.embedded-2.png");
    final BufferedImage vehicleStrip=loadAsset("/assets/original/wasteland/graphics_file.dat.embedded-3.png");
    final BufferedImage damagedVehicleStrip=loadAsset("/assets/original/wasteland/graphics_file.dat.embedded-5.png");
    final BufferedImage terrainAtlas=loadAsset("/assets/original/aow2/i0.embedded-2.png");
    final BufferedImage grassTile=terrainAtlas==null?null:terrainAtlas.getSubimage(0,0,56,42);
    final BufferedImage dirtTile=terrainAtlas==null?null:terrainAtlas.getSubimage(56,0,56,42);
    final BufferedImage scrubTile=terrainAtlas==null?null:terrainAtlas.getSubimage(112,0,58,42);
    final BufferedImage[] vehicleFrames=splitFrames(vehicleStrip,8);
    final BufferedImage[] enemyFrames=splitFrames(damagedVehicleStrip,8);
    final int[][] terrain=new int[R][C];
    final ArrayList<Unit> units=new ArrayList<>();
    final ArrayList<Structure> structures=new ArrayList<>();
    final ArrayList<Wreck> wrecks=new ArrayList<>();
    final ArrayList<Deposit> deposits=new ArrayList<>();
    final ArrayList<Shot> shots=new ArrayList<>();
    final int[] chassisStock={3,2},weaponStock={2,2,1},armorStock={3,2};
    final boolean[] keys=new boolean[512];
    int scrap=115,tick=0,selectedChassis=0,selectedWeapon=0,selectedArmor=0,mouseX,mouseY;
    boolean won=false,lost=false,paused=false,placingCradle=false;
    String message="Recover wreck modules. Rebuild your force from what survives.";
    int messageTicks=300;
    Unit selected;
    Structure hq,factory,enemyCore;

    enum Side { PLAYER, ENEMY }
    enum Chassis { TRACKS, HOVER }
    enum Weapon { MACHINE_GUN, CANNON, ROCKET }
    enum Armor { LIGHT, HEAVY }
    static final class Unit {
        Side side; String role; double x,y,frameHp,weaponHp,armorHp,frameMax,weaponMax,armorMax;
        Chassis chassis; Weapon weapon; Armor armor;
        double speed,range,damage,cooldown,cd,tx,ty; boolean moving;
        Unit(Side s,String role,double x,double y,Chassis c,Weapon w,Armor a){
            side=s;this.role=role;this.x=x;this.y=y;chassis=c;weapon=w;armor=a;
            frameMax=frameHp=c==Chassis.TRACKS?150:105;
            weaponMax=weaponHp=w==Weapon.MACHINE_GUN?65:w==Weapon.CANNON?95:75;
            armorMax=armorHp=a==Armor.HEAVY?150:65;
            speed=c==Chassis.TRACKS?1.25:1.9;
            range=w==Weapon.MACHINE_GUN?145:w==Weapon.CANNON?190:225;
            damage=w==Weapon.MACHINE_GUN?8:w==Weapon.CANNON?27:20;
            cooldown=w==Weapon.MACHINE_GUN?19:w==Weapon.CANNON?54:42;
            tx=x;ty=y;
        }
        boolean alive(){return frameHp>frameMax*.08;}
        double health(){return frameHp+weaponHp+armorHp;}
    }
    static final class Structure {
        String name;Side side;int x,y,w,h;double hp,maxHp;
        Structure(String n,Side s,int x,int y,int w,int h,double hp){name=n;side=s;this.x=x;this.y=y;this.w=w;this.h=h;this.hp=this.maxHp=hp;}
        double cx(){return (x+w/2.0)*T;}double cy(){return (y+h/2.0)*T;}
    }
    static final class Wreck {
        double x,y;Chassis chassis;Weapon weapon;Armor armor;boolean hasFrame,hasWeapon,hasArmor;int salvageClock=0;
        Wreck(Unit u){x=u.x;y=u.y;chassis=u.chassis;weapon=u.weapon;armor=u.armor;hasFrame=u.frameHp>0;hasWeapon=u.weaponHp>u.weaponMax*.22;hasArmor=u.armorHp>u.armorMax*.18;}
        boolean empty(){return !hasFrame&&!hasWeapon&&!hasArmor;}
    }
    static final class Deposit {double x,y;int metal;Deposit(double x,double y,int m){this.x=x;this.y=y;metal=m;}}
    static final class Shot {double x,y,tx,ty,speed,damage;Side side;Shot(double x,double y,double tx,double ty,double sp,double d,Side s){this.x=x;this.y=y;this.tx=tx;this.ty=ty;speed=sp;damage=d;side=s;}}

    static BufferedImage loadAsset(String path){
        try(java.io.InputStream in=Wreckline.class.getResourceAsStream(path)){return in==null?null:ImageIO.read(in);}
        catch(Exception ignored){return null;}
    }
    static BufferedImage[] splitFrames(BufferedImage sheet,int count){
        if(sheet==null)return new BufferedImage[0];
        BufferedImage[] frames=new BufferedImage[count];int cell=sheet.getWidth()/count;
        for(int i=0;i<count;i++)frames[i]=sheet.getSubimage(i*cell,0,i==count-1?sheet.getWidth()-i*cell:cell,sheet.getHeight());
        return frames;
    }

    public Wreckline(){
        setPreferredSize(new Dimension(MAP_W+SIDE,MAP_H+TOP));setFocusable(true);
        addKeyListener(this);addMouseListener(this);
        for(int y=0;y<R;y++)for(int x=0;x<C;x++)terrain[y][x]=random.nextDouble()<.10?1:0;
        for(int x=0;x<C;x++)terrain[8][x]=0;
        hq=new Structure("COMMAND",Side.PLAYER,1,11,2,2,850);
        factory=new Structure("ASSEMBLY",Side.PLAYER,4,11,2,2,560);
        enemyCore=new Structure("ENEMY FOUNDRY",Side.ENEMY,20,2,3,2,760);
        structures.add(hq);structures.add(factory);structures.add(enemyCore);
        deposits.add(new Deposit(6.5*T,9.5*T,260));deposits.add(new Deposit(11.5*T,6.5*T,240));deposits.add(new Deposit(15.5*T,11.5*T,260));deposits.add(new Deposit(18.5*T,7.5*T,200));
        units.add(new Unit(Side.PLAYER,"RECOVERY",6.2*T,13.2*T,Chassis.TRACKS,Weapon.MACHINE_GUN,Armor.LIGHT));
        units.add(new Unit(Side.PLAYER,"ESCORT",8.5*T,12.5*T,Chassis.TRACKS,Weapon.CANNON,Armor.HEAVY));
        units.add(new Unit(Side.PLAYER,"ESCORT",9.4*T,13.6*T,Chassis.HOVER,Weapon.MACHINE_GUN,Armor.LIGHT));
        units.add(new Unit(Side.ENEMY,"GUARD",17.5*T,4.8*T,Chassis.TRACKS,Weapon.CANNON,Armor.HEAVY));
        units.add(new Unit(Side.ENEMY,"GUARD",18.8*T,8.4*T,Chassis.HOVER,Weapon.ROCKET,Armor.LIGHT));
        selected=units.get(0);
        timer.start();
    }

    public static void main(String[] args){
        if(args.length>0&&args[0].equals("--test")){runTests();System.out.println("WRECKLINE_ALL_TESTS_PASSED");return;}
        SwingUtilities.invokeLater(()->{
            JFrame frame=new JFrame("WRECKLINE: FIELD ASSEMBLY");
            Wreckline game=new Wreckline();frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(game);frame.pack();frame.setResizable(false);frame.setLocationRelativeTo(null);frame.setVisible(true);game.requestFocusInWindow();
            if(args.length>1&&args[0].equals("--capture"))new javax.swing.Timer(1800,e->{try{Rectangle b=frame.getBounds();BufferedImage image=new Robot().createScreenCapture(b);ImageIO.write(image,"png",new File(args[1]));((javax.swing.Timer)e.getSource()).stop();frame.dispose();System.exit(0);}catch(Exception ex){ex.printStackTrace();System.exit(2);}}){{setRepeats(false);start();}};
        });
    }

    static void runTests(){
        Wreckline g=new Wreckline();g.timer.stop();
        require(g.units.size()==5&&g.deposits.size()==4&&g.hq.hp>0,"start state");
        Unit mover=g.units.get(0);double x=mover.x;g.issueMove(mover, x+100,mover.y);for(int i=0;i<80;i++)g.updateUnit(mover);require(mover.x>x,"unit movement");
        g.terrain[(int)(mover.y/T)][(int)(mover.x/T)+1]=1;int[] path=g.nextPathTile(mover,(int)(mover.x/T)+3,(int)(mover.y/T));require(path!=null,"pathfinding around blocked tile");
        Unit worker=g.units.get(0);worker.x=g.deposits.get(0).x;worker.y=g.deposits.get(0).y;int before=g.scrap;for(int i=0;i<140;i++)g.updateWorker(worker);require(g.scrap>before,"metal extraction");
        int stock=g.weaponStock[1];g.scrap=200;g.assemble(Chassis.TRACKS,Weapon.CANNON,Armor.HEAVY);require(g.weaponStock[1]==stock-1,"modular construction");
        g.terrain[12][9]=g.terrain[12][10]=0;int structureCount=g.structures.size();require(g.placeRepairCradle(9,12),"repair cradle construction");require(g.structures.size()==structureCount+1,"building placed");Unit repairTarget=g.units.get(1);repairTarget.armorHp=1;int scrapBeforeRepair=g.scrap;g.repairCradles();require(repairTarget.armorHp>1&&g.scrap<scrapBeforeRepair,"built structure repairs module");
        Unit enemy=g.units.stream().filter(u->u.side==Side.ENEMY).findFirst().orElseThrow();Unit shooter=g.units.stream().filter(u->u.side==Side.PLAYER&&!u.role.startsWith("RECOVERY")).findFirst().orElseThrow();enemy.x=shooter.x+55;enemy.y=shooter.y;double hpBeforeShot=enemy.armorHp;shooter.cd=0;g.updateUnit(shooter);require(!g.shots.isEmpty(),"weapon fires");for(int i=0;i<12;i++)g.updateShots();require(enemy.armorHp<hpBeforeShot,"projectile damages target");double oldArmor=enemy.armorHp;g.applyDamage(enemy,50);require(enemy.armorHp<oldArmor,"armor absorbs damage");double oldFrame=enemy.frameHp;enemy.armorHp=0;g.applyDamage(enemy,50);require(enemy.frameHp<oldFrame,"frame takes damage after armor");
        enemy.frameHp=10;enemy.armorHp=100;enemy.weaponHp=40;g.destroyUnit(enemy);require(!g.wrecks.isEmpty(),"combat creates wreck");
        Wreck wreck=g.wrecks.get(0);worker.x=wreck.x-100;worker.y=wreck.y;for(int xx=(int)(worker.x/T);xx<=(int)(wreck.x/T);xx++)g.terrain[(int)(worker.y/T)][xx]=0;double workerBefore=worker.x;g.updateWorker(worker);require(worker.x>workerBefore,"recovery unit travels to wreck");worker.x=wreck.x;worker.y=wreck.y;wreck.salvageClock=99;int oldModules=g.chassisStock[0]+g.weaponStock[1]+g.armorStock[1];g.salvageWreck(worker,wreck);require(g.chassisStock[0]+g.weaponStock[1]+g.armorStock[1]>oldModules,"wreck recovers components");
        g.enemyCore.hp=1;g.damageStructure(g.enemyCore,5);require(g.won,"full match victory condition");
        Wreckline defeat=new Wreckline();defeat.timer.stop();defeat.hq.hp=1;defeat.damageStructure(defeat.hq,5);require(defeat.lost,"full match defeat condition");
        g.restartState();require(!g.won&&!g.lost&&g.units.size()==5&&g.wrecks.isEmpty()&&g.scrap==115,"full match restart state");
        g.timer.stop();defeat.timer.stop();
    }
    static void require(boolean ok,String what){if(!ok)throw new IllegalStateException("TEST FAILED: "+what);}

    void restartState(){Wreckline n=new Wreckline();n.timer.stop();units.clear();units.addAll(n.units);structures.clear();structures.addAll(n.structures);wrecks.clear();deposits.clear();deposits.addAll(n.deposits);shots.clear();for(int y=0;y<R;y++)System.arraycopy(n.terrain[y],0,terrain[y],0,C);scrap=n.scrap;tick=0;won=lost=paused=false;selected=n.units.get(0);hq=n.hq;factory=n.factory;enemyCore=n.enemyCore;selectedChassis=selectedWeapon=selectedArmor=0;uWorkerClock[0]=0;message="Recover wreck modules. Rebuild your force from what survives.";messageTicks=300;System.arraycopy(n.chassisStock,0,chassisStock,0,2);System.arraycopy(n.weaponStock,0,weaponStock,0,3);System.arraycopy(n.armorStock,0,armorStock,0,2);n.timer.stop();}
    void issueMove(Unit u,double x,double y){if(u==null||u.side!=Side.PLAYER)return;u.tx=clamp(x,12,MAP_W-12);u.ty=clamp(y,12,MAP_H-12);u.moving=true;}
    void assemble(Chassis c,Weapon w,Armor a){
        int ci=c.ordinal(),wi=w.ordinal(),ai=a.ordinal();
        if(chassisStock[ci]<=0||weaponStock[wi]<=0||armorStock[ai]<=0||scrap<28){message="Missing module stock or scrap.";messageTicks=100;return;}
        chassisStock[ci]--;weaponStock[wi]--;armorStock[ai]--;scrap-=28;
        Unit u=new Unit(Side.PLAYER,"ASSEMBLED",factory.cx()+45,factory.cy()+30,c,w,a);units.add(u);select(u);
        message="Unit assembled: "+c+" / "+w+" / "+a;messageTicks=120;
    }
    void select(Unit u){if(selected!=null&&selected.side==Side.PLAYER)selected.role=selected.role.replace(" [SELECTED]","");selected=u;if(u!=null&&u.side==Side.PLAYER&&!u.role.contains("[SELECTED]"))u.role+=" [SELECTED]";}
    void applyDamage(Unit u,double amount){
        double armorDamage=Math.min(u.armorHp,amount);u.armorHp-=armorDamage;amount-=armorDamage;
        if(amount>0){double frameDamage=Math.min(u.frameHp,amount*.72);u.frameHp-=frameDamage;amount-=frameDamage;}
        if(amount>0)u.weaponHp=Math.max(0,u.weaponHp-amount);
        if(!u.alive())destroyUnit(u);
    }
    void destroyUnit(Unit u){if(units.remove(u)){wrecks.add(new Wreck(u));if(selected==u)select(null);message="Wreck created. Recover surviving modules.";messageTicks=150;}}
    void salvageWreck(Unit worker,Wreck w){
        if(distance(worker.x,worker.y,w.x,w.y)>48)return;
        w.salvageClock++;if(w.salvageClock<100)return;w.salvageClock=0;
        if(w.hasFrame){chassisStock[w.chassis.ordinal()]++;w.hasFrame=false;message="Recovered chassis: "+w.chassis;}
        else if(w.hasWeapon){weaponStock[w.weapon.ordinal()]++;w.hasWeapon=false;message="Recovered weapon: "+w.weapon;}
        else if(w.hasArmor){armorStock[w.armor.ordinal()]++;w.hasArmor=false;message="Recovered armor: "+w.armor;}
        else return;
        scrap+=6;messageTicks=100;
        if(w.empty())wrecks.remove(w);
    }
    void updateWorker(Unit u){
        Wreck wreck=nearestWreck(u.x,u.y);
        if(wreck!=null){if(distance(u.x,u.y,wreck.x,wreck.y)<48)salvageWreck(u,wreck);else moveToward(u,wreck.x,wreck.y);return;}
        Deposit d=nearestDeposit(u.x,u.y);
        if(d==null)return;
        if(distance(u.x,u.y,d.x,d.y)<32){if(++uWorkerClock[0]>=85){int amount=Math.min(10,d.metal);d.metal-=amount;scrap+=amount;uWorkerClock[0]=0;message="Metal recovered +"+amount;messageTicks=50;}}
        else moveToward(u,d.x,d.y);
    }
    final int[] uWorkerClock={0};
    Wreck nearestWreck(double x,double y){Wreck best=null;double d=Double.MAX_VALUE;for(Wreck w:wrecks)if(!w.empty()&&distance(x,y,w.x,w.y)<d){d=distance(x,y,w.x,w.y);best=w;}return best;}
    Deposit nearestDeposit(double x,double y){Deposit best=null;double d=Double.MAX_VALUE;for(Deposit n:deposits)if(n.metal>0&&distance(x,y,n.x,n.y)<d){d=distance(x,y,n.x,n.y);best=n;}return best;}
    void moveToward(Unit u,double x,double y){
        double dx=x-u.x,dy=y-u.y,d=Math.hypot(dx,dy);if(d<=3)return;
        double nx=u.x+dx/d*u.speed,ny=u.y+dy/d*u.speed;
        if(terrain[(int)(ny/T)][(int)(nx/T)]==1){int[] step=nextPathTile(u,(int)(x/T),(int)(y/T));if(step==null)return;double tx=(step[0]+.5)*T,ty=(step[1]+.5)*T;dx=tx-u.x;dy=ty-u.y;d=Math.hypot(dx,dy);if(d>0)move(u,dx/d*u.speed,dy/d*u.speed);}
        else move(u,dx/d*u.speed,dy/d*u.speed);
    }
    int[] nextPathTile(Unit u,int goalX,int goalY){
        int sx=Math.max(0,Math.min(C-1,(int)(u.x/T))),sy=Math.max(0,Math.min(R-1,(int)(u.y/T)));
        goalX=Math.max(0,Math.min(C-1,goalX));goalY=Math.max(0,Math.min(R-1,goalY));
        if(terrain[goalY][goalX]==1){int bx=-1,by=-1,bd=Integer.MAX_VALUE;for(int yy=0;yy<R;yy++)for(int xx=0;xx<C;xx++)if(terrain[yy][xx]==0){int d=Math.abs(xx-goalX)+Math.abs(yy-goalY);if(d<bd){bd=d;bx=xx;by=yy;}}goalX=bx;goalY=by;}
        int[][] prev=new int[R][C];for(int[] row:prev)Arrays.fill(row,-1);
        int[] qx=new int[C*R],qy=new int[C*R];int head=0,tail=0;qx[tail]=sx;qy[tail++]=sy;prev[sy][sx]=sy*C+sx;
        int[] ox={1,-1,0,0},oy={0,0,1,-1};
        while(head<tail){int x0=qx[head],y0=qy[head++];if(x0==goalX&&y0==goalY)break;for(int i=0;i<4;i++){int xx=x0+ox[i],yy=y0+oy[i];if(xx<0||yy<0||xx>=C||yy>=R||terrain[yy][xx]==1||prev[yy][xx]!=-1)continue;prev[yy][xx]=y0*C+x0;qx[tail]=xx;qy[tail++]=yy;}}
        if(prev[goalY][goalX]==-1)return null;int x=goalX,y=goalY;while(prev[y][x]!=y*C+x){int p=prev[y][x],px=p%C,py=p/C;if(px==sx&&py==sy)break;x=px;y=py;}return new int[]{x,y};
    }
    void move(Unit u,double dx,double dy){double nx=clamp(u.x+dx,10,MAP_W-10),ny=clamp(u.y+dy,10,MAP_H-10);if(terrain[(int)(ny/T)][(int)(nx/T)]==0){u.x=nx;u.y=ny;}}
    Unit nearestEnemy(Unit u){Unit best=null;double d=Double.MAX_VALUE;for(Unit v:units)if(v.side!=u.side&&distance(u.x,u.y,v.x,v.y)<d){d=distance(u.x,u.y,v.x,v.y);best=v;}return best;}
    void updateUnit(Unit u){
        if(u==selected){double kx=(keys[KeyEvent.VK_D]?1:0)-(keys[KeyEvent.VK_A]?1:0),ky=(keys[KeyEvent.VK_S]?1:0)-(keys[KeyEvent.VK_W]?1:0);if(kx!=0||ky!=0){double len=Math.hypot(kx,ky);move(u,kx/len*u.speed,ky/len*u.speed);}}
        if(u.moving){double dx=u.tx-u.x,dy=u.ty-u.y,d=Math.hypot(dx,dy);if(d<3)u.moving=false;else move(u,dx/d*Math.min(u.speed*(u.chassis==Chassis.HOVER?1.0:1.0)*(u.frameHp<u.frameMax*.45?.55:1),d),dy/d*Math.min(u.speed*(u.frameHp<u.frameMax*.45?.55:1),d));}
        if(u.weaponHp<=0||u.cd>0){if(u.cd>0)u.cd--;return;}
        Unit target=nearestEnemy(u);
        if(target!=null){double d=distance(u.x,u.y,target.x,target.y);if(d<u.range){shots.add(new Shot(u.x,u.y,target.x,target.y,7,u.damage,u.side));u.cd=u.cooldown;}else if(u.side==Side.ENEMY||u.role.startsWith("ESCORT")||u.role.startsWith("ASSEMBLED"))moveToward(u,target.x,target.y);}
        else if(u.side==Side.ENEMY){double d=distance(u.x,u.y,hq.cx(),hq.cy());if(d<u.range){shots.add(new Shot(u.x,u.y,hq.cx(),hq.cy(),7,17,u.side));u.cd=u.cooldown;}else moveToward(u,hq.cx(),hq.cy());}
        else if(u.side==Side.PLAYER&&distance(u.x,u.y,enemyCore.cx(),enemyCore.cy())<u.range){shots.add(new Shot(u.x,u.y,enemyCore.cx(),enemyCore.cy(),7,u.damage,u.side));u.cd=u.cooldown;}
    }
    void updateShots(){
        for(Shot s:new ArrayList<>(shots)){double dx=s.tx-s.x,dy=s.ty-s.y,d=Math.hypot(dx,dy);if(d<8){if(s.side==Side.PLAYER){Unit hit=null;for(Unit u:units)if(u.side==Side.ENEMY&&distance(s.x,s.y,u.x,u.y)<26){hit=u;break;}if(hit!=null)applyDamage(hit,s.damage);else if(distance(s.x,s.y,enemyCore.cx(),enemyCore.cy())<50)damageStructure(enemyCore,s.damage);}else{Unit hit=null;for(Unit u:units)if(u.side==Side.PLAYER&&distance(s.x,s.y,u.x,u.y)<26){hit=u;break;}if(hit!=null)applyDamage(hit,s.damage);else if(distance(s.x,s.y,hq.cx(),hq.cy())<55)damageStructure(hq,s.damage);}shots.remove(s);}else{s.x+=dx/d*s.speed;s.y+=dy/d*s.speed;}}
    }
    void damageStructure(Structure b,double damage){b.hp-=damage;if(b.hp<=0){if(b==enemyCore)won=true;if(b==hq)lost=true;}}
    void updateWorld(){
        tick++;if(messageTicks>0)messageTicks--;if(tick%12==0)repairCradles();
        for(Unit u:new ArrayList<>(units)){if(u.role.startsWith("RECOVERY"))updateWorker(u);else updateUnit(u);}
        updateShots();checkEnd();
    }
    void checkEnd(){if(hq.hp<=0)lost=true;if(enemyCore.hp<=0)won=true;}
    boolean placeRepairCradle(int gx,int gy){
        int w=2,h=1;if(scrap<45||gx<0||gy<0||gx+w>C||gy+h>R)return false;
        for(int y=gy;y<gy+h;y++)for(int x=gx;x<gx+w;x++)if(terrain[y][x]==1)return false;
        for(Structure b:structures)if(gx<b.x+b.w&&gx+w>b.x&&gy<b.y+b.h&&gy+h>b.y)return false;
        scrap-=45;structures.add(new Structure("REPAIR CRADLE",Side.PLAYER,gx,gy,w,h,180));message="Repair cradle constructed. Damaged modules can be restored nearby.";messageTicks=150;placingCradle=false;return true;
    }
    void repairCradles(){
        for(Structure b:structures)if(b.name.equals("REPAIR CRADLE")&&b.hp>0)for(Unit u:units)if(u.side==Side.PLAYER&&distance(b.cx(),b.cy(),u.x,u.y)<105&&scrap>=2){
            if(u.armorHp<u.armorMax){u.armorHp=Math.min(u.armorMax,u.armorHp+3);scrap-=2;}
            else if(u.frameHp<u.frameMax){u.frameHp=Math.min(u.frameMax,u.frameHp+2);scrap-=2;}
            else if(u.weaponHp<u.weaponMax){u.weaponHp=Math.min(u.weaponMax,u.weaponHp+2);scrap-=2;}
        }
    }
    static double distance(double x,double y,double a,double b){return Math.hypot(x-a,y-b);}
    static double clamp(double v,double a,double b){return Math.max(a,Math.min(b,v));}
    @Override public void actionPerformed(ActionEvent e){if(!paused&&!won&&!lost)updateWorld();repaint();}

    @Override protected void paintComponent(Graphics gg){
        super.paintComponent(gg);Graphics2D g=(Graphics2D)gg.create();g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(BG);g.fillRect(0,0,getWidth(),getHeight());
        for(int y=0;y<R;y++)for(int x=0;x<C;x++){
            int px=x*T,py=TOP+y*T;
            BufferedImage tile=terrain[y][x]==1?scrubTile:grassTile;
            if(tile!=null)g.drawImage(tile,px,py,T,T,null);
            else{g.setColor(terrain[y][x]==1?new Color(54,62,62):new Color(31,43,43));g.fillRect(px,py,T,T);}
            g.setColor(new Color(15,25,24,85));g.drawRect(px,py,T,T);
        }
        for(Deposit d:deposits)if(d.metal>0){g.setColor(new Color(120,190,172));g.fillOval((int)d.x-7,(int)d.y+TOP-7,14,14);}
        for(Structure b:structures)drawStructure(g,b,b.side==Side.ENEMY?new Color(160,66,54):b.name.equals("COMMAND")?new Color(53,125,157):b.name.equals("ASSEMBLY")?new Color(70,145,160):new Color(142,120,76));
        for(Wreck w:wrecks){g.setColor(new Color(181,143,83));g.fillRoundRect((int)w.x-12,(int)w.y+TOP-8,24,16,5,5);g.setColor(Color.WHITE);g.drawString("W",(int)w.x-4,(int)w.y+TOP+4);}
        for(Unit u:units)drawUnit(g,u);
        for(Shot s:shots){g.setColor(s.side==Side.PLAYER?new Color(130,220,255):new Color(255,132,96));g.drawLine((int)s.x,(int)s.y+TOP,(int)s.tx,(int)s.ty+TOP);}
        drawHud(g);
        if(paused||won||lost){g.setColor(new Color(0,0,0,190));g.fillRect(0,0,MAP_W+SIDE,MAP_H+TOP);g.setFont(new Font("Dialog",Font.BOLD,34));g.setColor(won?new Color(130,235,170):lost?new Color(255,130,110):Color.WHITE);g.drawString(won?"FOUNDRY DISABLED":lost?"COMMAND LOST":"PAUSED",240,340);g.setFont(new Font("Dialog",Font.PLAIN,15));g.setColor(Color.WHITE);g.drawString("Press R to restart",310,375);}
        g.dispose();
    }
    void drawStructure(Graphics2D g,Structure b,Color c){
        int x=b.x*T,y=b.y*T+TOP,w=b.w*T,h=b.h*T;
        BufferedImage texture=b.name.equals("COMMAND")||b.name.equals("ENEMY FOUNDRY")?hqTexture:towerTexture;
        if(texture!=null){
            if(b.side==Side.ENEMY){Graphics2D q=(Graphics2D)g.create();q.translate(x+w,y);q.scale(-1,1);q.drawImage(texture,0,0,w,h,null);q.dispose();}
            else g.drawImage(texture,x,y,w,h,null);
            g.setColor(new Color(c.getRed(),c.getGreen(),c.getBlue(),55));g.fillRoundRect(x,y,w,h,8,8);
        }else{g.setColor(c);g.fillRoundRect(x,y,w,h,10,10);g.setColor(c.brighter());g.drawRoundRect(x,y,w,h,10,10);}
        g.setColor(Color.WHITE);g.setFont(new Font("Dialog",Font.BOLD,10));g.drawString(b.name,x+4,y+h-5);
        g.setColor(Color.DARK_GRAY);g.fillRect(x,y-7,w,4);g.setColor(new Color(94,215,139));g.fillRect(x,y-7,(int)(w*Math.max(0,b.hp/b.maxHp)),4);
    }

    void drawUnit(Graphics2D g,Unit u){
        int x=(int)u.x,y=(int)u.y+TOP;int r=u.chassis==Chassis.TRACKS?13:10;
        if(u==selected){g.setColor(new Color(130,220,255,70));g.fillOval(x-r-7,y-r-7,(r+7)*2,(r+7)*2);}
        BufferedImage[] frames=u.side==Side.PLAYER?vehicleFrames:enemyFrames;
        int frame=(u.chassis==Chassis.HOVER?4:0)+(u.weapon.ordinal()%4);
        if(frames.length>0){
            BufferedImage sprite=frames[Math.min(frame,frames.length-1)];
            g.drawImage(sprite,x-18,y-15,36,30,null);
            if(u.side==Side.ENEMY){g.setColor(new Color(210,48,38,65));g.fillOval(x-15,y-11,30,22);}
            if(u.weaponHp<=0){g.setColor(new Color(20,20,20,150));g.fillOval(x-5,y-5,10,10);}
        }else{
            g.setColor(u.side==Side.PLAYER?new Color(65,171,215):new Color(220,88,67));
            if(u.chassis==Chassis.TRACKS)g.fillRoundRect(x-r,y-r,r*2,r*2,5,5);else{int[] xs={x,x+r,x,x-r},ys={y-r,y,y+r,y};g.fillPolygon(xs,ys,4);}
        }
        g.setColor(Color.BLACK);g.fillRect(x-r,y-r-7,r*2,3);g.setColor(new Color(91,215,139));g.fillRect(x-r,y-r-7,(int)(r*2*Math.max(0,u.frameHp/u.frameMax)),3);
        g.setColor(new Color(240,190,110));g.fillRect(x-r,y-r-3,(int)(r*2*Math.max(0,u.weaponHp/u.weaponMax)),2);
    }

    void drawHud(Graphics2D g){
        g.setColor(PANEL);g.fillRect(0,0,MAP_W+SIDE,TOP);g.setColor(new Color(185,220,232));g.setFont(new Font("Dialog",Font.BOLD,20));g.drawString("WRECKLINE",16,27);
        g.setFont(new Font("Dialog",Font.PLAIN,11));g.setColor(new Color(145,170,181));g.drawString("FIELD ASSEMBLY / COMPONENT WARFARE",16,45);
        g.setFont(new Font("Dialog",Font.BOLD,14));g.setColor(new Color(255,207,130));g.drawString("SCRAP  "+scrap,300,30);
        g.setColor(new Color(150,220,240));g.drawString("FRAME "+chassisStock[0]+"T / "+chassisStock[1]+"H",410,30);g.drawString("WEAPONS "+weaponStock[0]+"MG / "+weaponStock[1]+"CN / "+weaponStock[2]+"RK",550,30);g.drawString("ARMOR "+armorStock[0]+"L / "+armorStock[1]+"H",770,30);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.setColor(new Color(200,215,220));g.drawString("WASD / right-click move • left-click select • workers recover metal and surviving wreck modules",16,72);
        g.drawString("Assembly: 1/2 chassis  |  3/4/5 weapon  |  6/7 armor  |  B build unit  |  C build cradle  |  R restart  |  P pause",16,91);
        int sx=MAP_W+16;g.setColor(PANEL);g.fillRect(MAP_W,TOP,SIDE,MAP_H);g.setColor(new Color(185,220,232));g.setFont(new Font("Dialog",Font.BOLD,16));g.drawString("ASSEMBLY BAY",sx,TOP+27);
        g.setFont(new Font("Dialog",Font.PLAIN,12));g.setColor(Color.WHITE);g.drawString("Chassis: "+Chassis.values()[selectedChassis],sx,TOP+58);g.drawString("Weapon: "+Weapon.values()[selectedWeapon],sx,TOP+80);g.drawString("Armor: "+Armor.values()[selectedArmor],sx,TOP+102);
        g.setColor(new Color(255,207,130));g.drawString("BUILD COST: 28 SCRAP",sx,TOP+138);g.setColor(new Color(170,198,208));drawWrapped(g,"Every vehicle is three physical modules. Armor absorbs hits; a wreck may retain its frame, weapon or armor. Recover those parts and rebuild. A destroyed weapon cannot fire; a damaged chassis moves slower.",sx,TOP+165,230,17);
        if(selected!=null){g.setColor(new Color(130,220,255));g.drawString("SELECTED UNIT",sx,TOP+290);g.setColor(Color.WHITE);g.drawString(selected.chassis+" / "+selected.weapon,sx,TOP+311);g.drawString("Frame "+(int)selected.frameHp+"  Weapon "+(int)selected.weaponHp,sx,TOP+332);g.drawString("Armor "+(int)selected.armorHp,sx,TOP+352);}
        if(messageTicks>0){g.setColor(new Color(5,10,14,220));g.fillRoundRect(14,TOP+12,Math.min(MAP_W-28,message.length()*7+24),27,8,8);g.setColor(new Color(220,235,240));g.drawString(message,25,TOP+30);}
    }
    void drawWrapped(Graphics2D g,String s,int x,int y,int max,int step){FontMetrics fm=g.getFontMetrics();StringBuilder line=new StringBuilder();for(String word:s.split(" ")){if(fm.stringWidth(line+" "+word)>max){g.drawString(line.toString(),x,y);y+=step;line.setLength(0);}if(line.length()>0)line.append(' ');line.append(word);}g.drawString(line.toString(),x,y);}
    @Override public void keyPressed(KeyEvent e){int k=e.getKeyCode();if(k<keys.length)keys[k]=true;if(k==KeyEvent.VK_P)paused=!paused;if(k==KeyEvent.VK_R&&(won||lost))restartState();if(k==KeyEvent.VK_1)selectedChassis=0;if(k==KeyEvent.VK_2)selectedChassis=1;if(k==KeyEvent.VK_3)selectedWeapon=0;if(k==KeyEvent.VK_4)selectedWeapon=1;if(k==KeyEvent.VK_5)selectedWeapon=2;if(k==KeyEvent.VK_6)selectedArmor=0;if(k==KeyEvent.VK_7)selectedArmor=1;if(k==KeyEvent.VK_B)assemble(Chassis.values()[selectedChassis],Weapon.values()[selectedWeapon],Armor.values()[selectedArmor]);if(k==KeyEvent.VK_C){placingCradle=true;message="Click a free tile to construct a repair cradle (45 scrap).";messageTicks=120;}}
    @Override public void keyReleased(KeyEvent e){int k=e.getKeyCode();if(k<keys.length)keys[k]=false;}
    @Override public void keyTyped(KeyEvent e){}
    @Override public void mousePressed(MouseEvent e){requestFocusInWindow();int x=e.getX(),y=e.getY()-TOP;if(x>=MAP_W||y<0)return;double wx=x,wy=y;if(SwingUtilities.isRightMouseButton(e)){issueMove(selected,wx,wy);return;}if(placingCradle){placeRepairCradle(x/T,y/T);return;}Unit hit=null;for(Unit u:units)if(u.side==Side.PLAYER&&distance(wx,wy,u.x,u.y)<20){hit=u;break;}select(hit);}
    @Override public void mouseClicked(MouseEvent e){}@Override public void mouseReleased(MouseEvent e){}@Override public void mouseEntered(MouseEvent e){}@Override public void mouseExited(MouseEvent e){}
}
