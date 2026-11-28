package com.rift.wreckline;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.graphics.*;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.media.MediaPlayer;
import java.io.*;
import java.util.*;

/** Native touch-first Android adaptation of Wreckline RTS. */
public final class MainActivity extends Activity {
    private MediaPlayer musicPlayer;
    private String currentMusic="";
    private boolean musicEnabled=true;
    private float musicVolume=.58f;
    void playMusic(String asset){
        if(!musicEnabled){stopMusic();return;}
        if(asset.equals(currentMusic)&&musicPlayer!=null&&musicPlayer.isPlaying())return;
        stopMusic();
        try(InputStream in=getAssets().open(asset)){
            File target=new File(getCacheDir(),asset.substring(asset.lastIndexOf('/')+1));
            try(FileOutputStream out=new FileOutputStream(target)){byte[] buf=new byte[16384];int n;while((n=in.read(buf))!=-1)out.write(buf,0,n);}
            musicPlayer=new MediaPlayer();musicPlayer.setDataSource(target.getAbsolutePath());musicPlayer.setLooping(true);musicPlayer.setVolume(musicVolume,musicVolume);musicPlayer.prepare();musicPlayer.start();currentMusic=asset;
        }catch(Exception e){stopMusic();}
    }
    void stopMusic(){if(musicPlayer!=null){try{musicPlayer.stop();}catch(Exception ignored){}musicPlayer.release();musicPlayer=null;}currentMusic="";}
    @Override protected void onDestroy(){stopMusic();super.onDestroy();}
    @Override public void onCreate(Bundle state){super.onCreate(state);setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512|4096);setContentView(new Battlefield(this));}

    static final int MW=56,MH=40,MAX_ARMY=14;
    enum Side { HUMAN, ALIEN, NONE }
    enum Type { HQ, BASE, FACTORY, LAB, TANK, SCAV }
    static final class Building {
        int id,x,y,w,h,lx,ly,hp,max,progress,capSide=-1,queue,queueTime; Type type; Side owner;
        Building(int i,Type t,Side s,int x,int y,int w,int h,int hp,int lx,int ly){id=i;type=t;owner=s;this.x=x;this.y=y;this.w=w;this.h=h;this.hp=max=hp;this.lx=lx;this.ly=ly;}
        boolean base(){return type==Type.HQ||type==Type.BASE;}
    }
    static final class Unit {
        int id,hp,max,cool=0,targetX,targetY,clear=0,targetBuilding=-1;double x,y;Side owner;Type type;boolean moving;
        Unit(int id,Side s,Type t,int x,int y){this.id=id;owner=s;type=t;this.x=x+.5;this.y=y+.5;max=hp=t==Type.SCAV?90:180;targetX=x;targetY=y;}
    }
    static final class Rubble {int x,y,progress;boolean gone;Rubble(int x,int y){this.x=x;this.y=y;}}
    static final class Shell {double x,y,tx,ty;int target,damage;Side owner;Shell(Unit a,Unit b,int dmg){x=a.x;y=a.y;tx=b.x;ty=b.y;target=b.id;owner=a.owner;damage=dmg;}}
    static final class State {int credits=260,metal=35,research=0;boolean scavTech=false,heavy=false,labBroken=false,advancedResearch=false;}
    final class Battlefield extends View {
        boolean russian=true;
        String tr(String s){
            if(!russian)return s;
            if(s==null)return "";
            if(s.endsWith(" research complete."))return (s.startsWith("HUMAN")?"Исследование завершено.":"Исследование противника завершено.");
            if(s.endsWith(" selected."))return (s.startsWith("TANK")?"Танк выбран.":"Сборщик выбран.");
            switch(s){
                case "Secure abandoned industry and keep at least one base.":return "Захватите заброшенные объекты и удерживайте хотя бы одну базу.";
                case "Rift command online. Capture bases and factories.":return "Штаб Рифта на связи. Захватывайте базы и заводы.";
                case "Alien laboratory destroyed. Research suspended.":return "Лаборатория пришельцев уничтожена. Исследования остановлены.";
                case "Ruin cleared: resources recovered, cover removed.":return "Руины расчищены: ресурсы собраны, укрытие устранено.";
                case "Base network captured.":return "База захвачена.";
                case "Factory captured.":return "Завод захвачен.";
                case "Last command base lost. Alien signal transmitted.":return "Последняя база потеряна. Сигнал пришельцев передан.";
                case "Alien network destroyed. No signal was sent.":return "Сеть пришельцев уничтожена. Сигнал не отправлен.";
                case "Cannot queue tank: need a free base, credits and materials.":return "Нельзя заказать танк: нужна свободная база, кредиты и металл.";
                case "Tank production queued.":return "Танк добавлен в очередь производства.";
                case "Scavenger technology or resources unavailable.":return "Технология сборщиков или ресурсы недоступны.";
                case "Scavenger production queued.":return "Сборщик добавлен в очередь производства.";
                case "Laboratory offline or busy.":return "Лаборатория недоступна или занята.";
                case "Insufficient research resources.":return "Недостаточно ресурсов для исследования.";
                case "Research started.":return "Исследование началось.";
                case "Lab repair unavailable.":return "Ремонт лаборатории недоступен.";
                case "Laboratory repaired.":return "Лаборатория отремонтирована.";
                case "WRECKLINE":return "WRECKLINE";
                case "ALIEN NETWORK DESTROYED":return "СЕТЬ ПРИШЕЛЬЦЕВ УНИЧТОЖЕНА";
                case "LAST COMMAND BASE LOST":return "ПОСЛЕДНЯЯ БАЗА ПОТЕРЯНА";
                case "PAUSED":return "ПАУЗА";
                case "CAMPAIGN I  /  ASHEN CORRIDOR":return "КАМПАНИЯ I  /  ПЕПЕЛЬНЫЙ КОРИДОР";
                case "MISSION 01 — THE BROKEN FRONT":return "МИССИЯ 01 — СЛОМАННЫЙ ФРОНТ";
                case "The alien command network has gone dark. Two abandoned bases":return "Командная сеть пришельцев отключилась. Между вашим штабом";
                case "and two factories stand between your HQ and the enemy signal.":return "и вражеским сигналом — две базы и два завода.";
                case "Capture the industry, secure both command bases and stop the signal.":return "Захватите промышленные объекты, удержите обе базы и остановите сигнал.";
                case "START CAMPAIGN":return "НАЧАТЬ КАМПАНИЮ";
                case "Touch the button to deploy":return "Нажмите, чтобы начать операцию";
                case "The alien network is offline. Earth is no longer exposed.":return "Сеть пришельцев уничтожена. Земле больше ничего не угрожает.";
                case "The last command base fell. The signal escaped.":return "Последняя база пала. Сигнал успел уйти.";
                case "Tap RESUME to continue.":return "Нажмите «ПРОДОЛЖИТЬ», чтобы вернуться в игру.";
                case tr("Tap RESTART to play again."):return "Нажмите «ЗАНОВО», чтобы начать новую игру.";
                case "RESUME":return "ПРОДОЛЖИТЬ";
                case "RESTART":return "ЗАНОВО";
                case "SETTINGS":return "НАСТРОЙКИ";
                case "COMMAND SETTINGS":return "НАСТРОЙКИ КОМАНДОВАНИЯ";
                case "MUSIC: ":return "МУЗЫКА: ";
                case "ON":return "ВКЛ";
                case "OFF":return "ВЫКЛ";
                case "JOYSTICK: ":return "ДЖОЙСТИК: ";
                case "RIGHT":return "СПРАВА";
                case "LEFT":return "СЛЕВА";
                case "HUD SIZE: ":return "ИНТЕРФЕЙС: ";
                case "COMPACT":return "КОМПАКТНЫЙ";
                case "LARGE":return "КРУПНЫЙ";
                case "MUSIC VOLUME":return "ГРОМКОСТЬ МУЗЫКИ";
                case "LANGUAGE: ":return "ЯЗЫК: ";
                case "RUSSIAN":return "РУССКИЙ";
                case "ENGLISH":return "АНГЛИЙСКИЙ";
                case "BACK":return "НАЗАД";
                case "Tap a row to change it • volume slider is adjustable":return "Нажмите на строку, чтобы изменить параметр";
                case "BASE":return "БАЗА";
                case "LAB":return "ЛАБ";
                case "FACT":return "ЗАВОД";
                case "     METAL ":return "     МЕТАЛЛ ";
                case "     ARMY ":return "     АРМИЯ ";
                case "ONLINE":return "В СЕТИ";
                case "CAPTURED":return "ЗАХВАЧЕН";
                case "   LAB ":return "   ЛАБ ";
                case "DAMAGED":return "ПОВРЕЖДЕНА";
                case "LOCKED":return "ЗАКРЫТА";
                case "Select a unit • tap ground to move • drag to pan":return "Выберите отряд • нажмите на землю для движения • тяните для обзора";
                case "TANK":return "ТАНК";
                case "SCAV":return "СБОРЩИК";
                case "TECH":return "ТЕХНОЛОГИИ";
                case "HEAVY":return "ТЯЖЁЛОЕ ОРУЖИЕ";
                case "FIX":return "РЕМОНТ";
                case "MENU":return "МЕНЮ";
                case "RESET":return "СБРОС";
                case "MISSION 01: Secure both factories and abandoned bases. Protect your HQ.":return "МИССИЯ 01: Захватите оба завода и заброшенные базы. Защитите штаб.";
                default:return s;
            }
        }
        final Paint p=new Paint(3);final Random rng=new Random(4021);
        final ArrayList<Building> buildings=new ArrayList<>();final ArrayList<Unit> units=new ArrayList<>();final ArrayList<Rubble> rubble=new ArrayList<>();final ArrayList<Shell> shells=new ArrayList<>();
        final State human=new State(),alien=new State();final int[][] terrain=new int[MH][MW];final boolean[][] seen=new boolean[MH][MW],visible=new boolean[MH][MW],seenAlien=new boolean[MH][MW],visibleAlien=new boolean[MH][MW];
        Bitmap wastelandSheet,terrainAtlas,hqSprite,factorySprite,labSprite,baseSprite,aow2UiFrame,aow2UiIcons; Drawable coverArt; Rect[] unitFrames=new Rect[8];
        int next=1,tick=0,camX=0,camY=0,selected=-1,musicCheck=0;boolean intro=true,paused=false,settings=false,won=false,lost=false,musicOn=true,joystickRight=false,compactHud=true;int viewCols=28,viewRows=12;String message="Secure abandoned industry and keep at least one base.";int messageTicks=300;
        float tile=24,originX=0,originY=0,mapW=0,mapH=0,hudY=0,joyX=0,joyY=0,joyDX=0,joyDY=0;boolean joystick=false;int touchMode=0;float downX,downY,lastX,lastY;long downAt;int aiClock=0;
        Building humanHQ,alienHQ,humanLab,alienLab;
        Battlefield(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);setFocusable(true);android.content.SharedPreferences prefs=c.getSharedPreferences("wreckline_settings",0);musicOn=prefs.getBoolean("music",true);musicVolume=prefs.getFloat("music_volume",.58f);joystickRight=prefs.getBoolean("joystick_right",false);compactHud=prefs.getBoolean("compact_hud",true);russian=prefs.getString("language","ru").equals("ru");((MainActivity)c).musicEnabled=musicOn;try{wastelandSheet=BitmapFactory.decodeStream(getContext().getAssets().open("wasteland-graphics.png"));terrainAtlas=BitmapFactory.decodeStream(getContext().getAssets().open("aow2-terrain.png"));hqSprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/graphics_file.dat.embedded-1.png"));factorySprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/graphics_file.dat.embedded-18.png"));labSprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/graphics_file.dat.embedded-17.png"));baseSprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/graphics_file.dat.embedded-16.png"));aow2UiFrame=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-35.png"));aow2UiIcons=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-37.png"));coverArt=getContext().getDrawable(R.drawable.cover);if(wastelandSheet!=null){int cw=wastelandSheet.getWidth()/8;for(int i=0;i<8;i++)unitFrames[i]=new Rect(i*cw,0,(i+1)*cw,wastelandSheet.getHeight());}}catch(Exception ignored){}newGame();post(new Runnable(){public void run(){if(!won&&!lost&&!paused&&!intro)step();postDelayed(this,50);}});}
        void newGame(){
            ((MainActivity)getContext()).stopMusic();buildings.clear();units.clear();rubble.clear();shells.clear();human.credits=260;human.metal=35;human.research=0;human.scavTech=false;human.heavy=false;human.labBroken=false;alien.credits=240;alien.metal=35;alien.research=0;alien.scavTech=false;alien.heavy=false;alien.labBroken=false;tick=0;next=1;won=lost=paused=settings=false;selected=-1;
            for(int y=0;y<MH;y++)for(int x=0;x<MW;x++)terrain[y][x]=rng.nextFloat()<.06?1:0;
            for(int x=0;x<MW;x++)for(int y=18;y<22;y++)terrain[y][x]=0;
            humanHQ=addBuilding(Type.HQ,Side.HUMAN,2,31,4,4,1500,6,30);alienHQ=addBuilding(Type.HQ,Side.ALIEN,50,4,4,4,1500,51,8);
            humanLab=addBuilding(Type.LAB,Side.HUMAN,6,31,2,2,500,7,33);alienLab=addBuilding(Type.LAB,Side.ALIEN,48,4,2,2,500,49,6);
            addBuilding(Type.BASE,Side.NONE,16,11,4,4,1100,17,15);addBuilding(Type.BASE,Side.NONE,36,24,4,4,1100,37,28);
            addBuilding(Type.FACTORY,Side.NONE,10,17,3,3,440,11,20);addBuilding(Type.FACTORY,Side.NONE,43,17,3,3,440,44,20);
            for(int i=0;i<44;i++){int x=7+rng.nextInt(42),y=6+rng.nextInt(28);if(free(x,y))rubble.add(new Rubble(x,y));}
            addUnit(Side.HUMAN,Type.TANK,8,31);addUnit(Side.HUMAN,Type.TANK,9,34);addUnit(Side.HUMAN,Type.TANK,10,30);
            addUnit(Side.ALIEN,Type.TANK,47,7);addUnit(Side.ALIEN,Type.TANK,46,10);addUnit(Side.ALIEN,Type.TANK,45,6);
            camX=0;camY=MH-viewRows*2;reveal();message=tr("Rift command online. Capture bases and factories.");messageTicks=300;intro=true;
        }
        Building addBuilding(Type t,Side s,int x,int y,int w,int h,int hp,int lx,int ly){Building b=new Building(next++,t,s,x,y,w,h,hp,lx,ly);buildings.add(b);return b;}
        Unit addUnit(Side s,Type t,int x,int y){Unit u=new Unit(next++,s,t,x,y);units.add(u);return u;}
        State state(Side s){return s==Side.HUMAN?human:alien;}
        int army(Side s){int n=0;for(Unit u:units)if(u.owner==s)n++;return n;}
        int bases(Side s){int n=0;for(Building b:buildings)if(b.base()&&b.owner==s&&b.hp>0)n++;return n;}
        boolean labOnline(Side s){Building h=s==Side.HUMAN?humanHQ:alienHQ,l=s==Side.HUMAN?humanLab:alienLab;return h.owner==s&&h.hp>0&&l.owner==s&&l.hp>0&&!state(s).labBroken;}
        void reveal(){for(int y=0;y<MH;y++){Arrays.fill(visible[y],false);Arrays.fill(visibleAlien[y],false);}for(Unit u:units)if(u.owner==Side.HUMAN)revealAt(u.x,u.y,u.type==Type.SCAV?6:8,visible,seen);else if(u.owner==Side.ALIEN)revealAt(u.x,u.y,u.type==Type.SCAV?6:8,visibleAlien,seenAlien);for(Building b:buildings)if(b.owner==Side.HUMAN&&b.hp>0)revealAt(b.x+b.w/2f,b.y+b.h/2f,3,visible,seen);else if(b.owner==Side.ALIEN&&b.hp>0)revealAt(b.x+b.w/2f,b.y+b.h/2f,3,visibleAlien,seenAlien);}
        void revealAt(double x,double y,int r,boolean[][] vis,boolean[][] exp){for(int yy=Math.max(0,(int)y-r);yy<=Math.min(MH-1,(int)y+r);yy++)for(int xx=Math.max(0,(int)x-r);xx<=Math.min(MW-1,(int)x+r);xx++)if(Math.hypot(xx-x,yy-y)<=r){vis[yy][xx]=true;exp[yy][xx]=true;}}
        boolean isVisible(double x,double y){return x>=0&&y>=0&&x<MW&&y<MH&&visible[(int)y][(int)x];}
        boolean free(int x,int y){if(x<1||y<1||x>=MW-1||y>=MH-1||terrain[y][x]!=0)return false;for(Building b:buildings)if(x>=b.x-1&&x<=b.x+b.w&&y>=b.y-1&&y<=b.y+b.h)return false;for(Rubble r:rubble)if(!r.gone&&r.x==x&&r.y==y)return false;return true;}
        boolean blocked(int x,int y){if(x<0||y<0||x>=MW||y>=MH||terrain[y][x]==1)return true;for(Rubble r:rubble)if(!r.gone&&r.x==x&&r.y==y)return true;for(Building b:buildings)if(b.hp>0&&x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h)return true;return false;}
        Unit unit(int id){for(Unit u:units)if(u.id==id)return u;return null;}
        Building buildingAt(int x,int y){for(Building b:buildings)if(x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h)return b;return null;}
        void say(String s){message=tr(s);messageTicks=220;}
        void step(){
            tick++;if(messageTicks>0)messageTicks--;reveal();
            if(++musicCheck>=20){musicCheck=0;boolean combat=!shells.isEmpty();for(Unit a:units)if(a.owner==Side.HUMAN&&a.type==Type.TANK)for(Unit b:units)if(b.owner==Side.ALIEN&&Math.hypot(a.x-b.x,a.y-b.y)<7)combat=true;((MainActivity)getContext()).playMusic(combat?"music/06_siege_protocol_assault.mp3":"music/05_ashen_corridor_strategy.mp3");}
            if(tick%20==0)for(Building b:buildings)if(b.type==Type.FACTORY&&b.owner!=Side.NONE&&b.hp>0){State s=state(b.owner);s.credits+=5;s.metal+=2;}
            for(Building b:buildings)if(b.base()&&b.owner!=Side.NONE&&b.hp>0&&b.queue>0){if(++b.queueTime>200){if(army(b.owner)<MAX_ARMY){Unit u=addUnit(b.owner,b.queue==1?Type.TANK:Type.SCAV,b.owner==Side.HUMAN?b.x+b.w+1:b.x-2,b.y+b.h/2);if(b.owner==Side.HUMAN&&human.heavy&&u.type==Type.TANK)u.hp=u.max;}b.queue=b.queueTime=0;}}
            for(Side s:new Side[]{Side.HUMAN,Side.ALIEN}){State st=state(s);if(labOnline(s)&&st.research>0&&--st.research==0){if(st.advancedResearch)st.heavy=true;else st.scavTech=true;say(s+" research complete.");}}
            for(Unit u:new ArrayList<>(units)){
                if(u.cool>0)u.cool--;
                if(u.moving){double dx=u.targetX+.5-u.x,dy=u.targetY+.5-u.y,d=Math.hypot(dx,dy);if(d<.12)u.moving=false;else{double speed=u.type==Type.SCAV?.045:.065;double nx=u.x+dx/d*speed,ny=u.y+dy/d*speed;if(!blocked((int)nx,(int)ny)){u.x=nx;u.y=ny;}}}
                if(u.type==Type.TANK){Unit enemy=nearest(u);if(enemy!=null&&Math.hypot(enemy.x-u.x,enemy.y-u.y)<5&&u.cool==0){shells.add(new Shell(u,enemy,state(u.owner).heavy?27:16));u.cool=48;}else if(u.targetBuilding>0){Building target=null;for(Building b:buildings)if(b.id==u.targetBuilding)target=b;if(target==null||target.hp<=0||target.owner==u.owner||target.type==Type.HQ){u.targetBuilding=-1;}else{double bx=target.x+target.w/2.0,by=target.y+target.h/2.0;if(Math.hypot(bx-u.x,by-u.y)<5){if(u.cool==0){target.hp-=16;u.cool=48;if(target.hp<=0&&target.type==Type.LAB){state(target.owner).labBroken=true;say("Alien laboratory destroyed. Research suspended.");}}}else{u.targetX=(int)bx;u.targetY=(int)by;u.moving=true;}}}}
                if(u.type==Type.SCAV){for(Rubble r:rubble)if(!r.gone&&Math.hypot(r.x+.5-u.x,r.y+.5-u.y)<1.1){if(++r.progress>140){r.gone=true;State st=state(u.owner);st.credits+=45;st.metal+=8;say("Ruin cleared: resources recovered, cover removed.");}}}
            }
            for(Shell sh:new ArrayList<>(shells)){double dx=sh.tx-sh.x,dy=sh.ty-sh.y,d=Math.hypot(dx,dy);if(d<.25){Unit target=unit(sh.target);if(target!=null){int dmg=sh.damage;for(Rubble r:rubble)if(!r.gone&&Math.abs(target.x-r.x)<1.4&&Math.abs(target.y-r.y)<1.4)dmg=(int)(dmg*.65f);target.hp-=dmg;}shells.remove(sh);}else{sh.x+=dx/d*.24;sh.y+=dy/d*.24;}}
            units.removeIf(u->u.hp<=0);
            for(Building b:buildings)if(b.hp>0&&b.type!=Type.LAB){Unit captor=null;boolean contest=false;for(Unit u:units)if(u.type==Type.TANK&&Math.abs(u.x-(b.lx+.5))<.9&&Math.abs(u.y-(b.ly+.5))<.9){if(captor==null)captor=u;else if(captor.owner!=u.owner)contest=true;}if(captor==null||contest||captor.owner==b.owner){b.progress=0;b.capSide=-1;}else{if(b.capSide!=-1&&b.capSide!=captor.owner.ordinal())b.progress=0;b.capSide=captor.owner.ordinal();int need=b.base()?420:150;if(++b.progress>=need){Side old=b.owner;b.owner=captor.owner;b.progress=0;b.capSide=-1;say(b.base()?"Base network captured.":"Factory captured.");}}}
            aiThink();
            if(bases(Side.HUMAN)==0){lost=true;say("Last command base lost. Alien signal transmitted.");}else if(bases(Side.ALIEN)==0){won=true;say("Alien network destroyed. No signal was sent.");}
            invalidate();
        }
        Unit nearest(Unit u){Unit best=null;double d=5;for(Unit v:units)if(v.owner!=u.owner&&v.owner!=Side.NONE&&isVisibleFor(u.owner,v.x,v.y)){double q=Math.hypot(v.x-u.x,v.y-u.y);if(q<d){d=q;best=v;}}return best;}
        boolean isVisibleFor(Side s,double x,double y){return s==Side.HUMAN?isVisible(x,y):(x>=0&&y>=0&&x<MW&&y<MH&&visibleAlien[(int)y][(int)x]);}
        void aiThink(){if(++aiClock<28)return;aiClock=0;Building prod=null;for(Building b:buildings)if(b.base()&&b.owner==Side.ALIEN&&b.hp>0&&(prod==null||b.queue==0))prod=b;if(prod==null){for(Building b:buildings)if(b.base()&&b.owner==Side.NONE&&isVisibleFor(Side.ALIEN,b.x,b.y)){sendCapture(Side.ALIEN,b);break;}return;}if(alien.labBroken&&alienHQ.owner==Side.ALIEN&&alien.credits>=220&&alien.metal>=55){alien.credits-=220;alien.metal-=55;alien.labBroken=false;alienLab.hp=alienLab.max;return;}if(labOnline(Side.ALIEN)&&alien.research==0){if(!alien.scavTech&&alien.credits>=110&&alien.metal>=28){alien.credits-=110;alien.metal-=28;alien.research=300;alien.advancedResearch=false;}else if(alien.scavTech&&!alien.heavy&&alien.credits>=170&&alien.metal>=55){alien.credits-=170;alien.metal-=55;alien.research=300;alien.advancedResearch=true;}}if(prod.queue==0&&army(Side.ALIEN)<MAX_ARMY){State s=alien;boolean hasScav=false;for(Unit q:units)if(q.owner==Side.ALIEN&&q.type==Type.SCAV)hasScav=true;if(s.scavTech&&!hasScav&&s.credits>=75&&s.metal>=8){s.credits-=75;s.metal-=8;prod.queue=2;}else if(s.credits>=95&&s.metal>=12){s.credits-=95;s.metal-=12;prod.queue=1;}}for(Unit u:units)if(u.owner==Side.ALIEN&&u.type==Type.TANK){Unit e=nearest(u);if(e!=null){u.targetX=(int)e.x;u.targetY=(int)e.y;u.moving=true;}else{Building objective=null;for(Building q:buildings)if(q.owner==Side.NONE&&q.type!=Type.LAB&&isVisibleFor(Side.ALIEN,q.x,q.y)&&(objective==null||(q.base()&&!objective.base()))){objective=q;}if(objective==null)for(Building q:buildings)if(q.owner==Side.HUMAN&&q.base()&&isVisibleFor(Side.ALIEN,q.x,q.y)){objective=q;break;}if(objective!=null){u.targetX=objective.lx;u.targetY=objective.ly;u.moving=true;}}}}
        void sendCapture(Side s,Building b){Unit best=null;for(Unit u:units)if(u.owner==s&&u.type==Type.TANK&&(best==null||Math.hypot(u.x-b.lx,u.y-b.ly)<Math.hypot(best.x-b.lx,best.y-b.ly)))best=u;if(best!=null){best.targetX=b.lx;best.targetY=b.ly;best.moving=true;}}
        void queueTank(){Building b=production(Side.HUMAN);if(b==null||b.queue!=0||army(Side.HUMAN)>=MAX_ARMY||human.credits<95||human.metal<12){say("Cannot queue tank: need a free base, credits and materials.");return;}human.credits-=95;human.metal-=12;b.queue=1;b.queueTime=0;say("Tank production queued.");}
        Building production(Side s){for(Building b:buildings)if(b.base()&&b.owner==s&&b.hp>0&&b.queue==0)return b;return null;}
        void queueScav(){Building b=production(Side.HUMAN);if(!human.scavTech||b==null||human.credits<75||human.metal<8){say("Scavenger technology or resources unavailable.");return;}human.credits-=75;human.metal-=8;b.queue=2;b.queueTime=0;say("Scavenger production queued.");}
        void research(boolean advanced){if(!labOnline(Side.HUMAN)||human.research>0){say("Laboratory offline or busy.");return;}int c=advanced?170:110,m=advanced?55:28;if(human.credits<c||human.metal<m){say("Insufficient research resources.");return;}human.credits-=c;human.metal-=m;human.research=300;human.advancedResearch=advanced;say("Research started.");}
        void repair(){if(!human.labBroken||humanHQ.owner!=Side.HUMAN||human.credits<220||human.metal<55){say("Lab repair unavailable.");return;}human.credits-=220;human.metal-=55;human.labBroken=false;humanLab.hp=humanLab.max;humanLab.owner=Side.HUMAN;say("Laboratory repaired.");}
        void select(int x,int y){for(Unit u:units)if(u.owner==Side.HUMAN&&Math.hypot(u.x-(x+.5),u.y-(y+.5))<.85){selected=u.id;say(u.type+" selected.");return;}selected=-1;}
        void moveSelected(int x,int y){Unit u=unit(selected);if(u==null)return;Building b=buildingAt(x,y);if(b!=null&&b.owner==Side.ALIEN&&b.type!=Type.HQ){u.targetBuilding=b.id;u.targetX=b.x;u.targetY=b.y;}else if(b!=null&&b.owner!=Side.HUMAN){u.targetBuilding=-1;u.targetX=b.lx;u.targetY=b.ly;}else{u.targetBuilding=-1;u.targetX=Math.max(0,Math.min(MW-1,x));u.targetY=Math.max(0,Math.min(MH-1,y));}u.moving=true;}
        void joystickOrder(float dx,float dy){Unit u=unit(selected);if(u==null||Math.hypot(dx,dy)<.22)return;u.targetX=Math.max(0,Math.min(MW-1,(int)u.x+Math.round(dx*4)));u.targetY=Math.max(0,Math.min(MH-1,(int)u.y+Math.round(dy*4)));u.moving=true;}
        @Override protected void onDraw(Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight();hudY=h-(compactHud?78:94);tile=Math.max(10,Math.min(w/28f,(hudY-8)/12f));viewCols=Math.max(1,(int)Math.ceil(w/tile));viewRows=Math.max(1,(int)Math.ceil((hudY-8)/tile));mapW=tile*viewCols;mapH=tile*viewRows;originX=(w-mapW)/2;originY=4;camX=Math.max(0,Math.min(Math.max(0,MW-viewCols*2),camX));camY=Math.max(0,Math.min(Math.max(0,MH-viewRows*2),camY));
            c.drawColor(Color.rgb(12,18,21));drawMap(c);drawHud(c);drawControls(c);
            if(intro||paused||settings||won||lost){if(intro&&coverArt!=null){coverArt.setBounds(0,0,(int)w,(int)h);coverArt.draw(c);}p.setColor(intro?0xb8071015:0xdd071015);c.drawRect(0,0,w,h,p);p.setColor(Color.rgb(153,205,222));p.setTextSize(Math.min(34,w*.055f));p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));c.drawText(tr(intro?"WRECKLINE":won?"ALIEN NETWORK DESTROYED":lost?"LAST COMMAND BASE LOST":"PAUSED"),w*.10f,h*.25f,p);p.setColor(Color.WHITE);p.setTextSize(Math.min(19,w*.027f));p.setTypeface(Typeface.DEFAULT);if(intro){c.drawText(tr("CAMPAIGN I  /  ASHEN CORRIDOR"),w*.10f,h*.34f,p);c.drawText(tr("MISSION 01 — THE BROKEN FRONT"),w*.10f,h*.40f,p);c.drawText(tr("The alien command network has gone dark. Two abandoned bases"),w*.10f,h*.47f,p);c.drawText(tr("and two factories stand between your HQ and the enemy signal."),w*.10f,h*.52f,p);c.drawText(tr("Capture the industry, secure both command bases and stop the signal."),w*.10f,h*.57f,p);p.setColor(0xff315d6d);c.drawRoundRect(w*.10f,h*.66f,w*.43f,h*.79f,12,12,p);p.setColor(Color.WHITE);p.setTextSize(Math.min(21,w*.03f));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));c.drawText(tr("START CAMPAIGN"),w*.14f,h*.745f,p);p.setTypeface(Typeface.DEFAULT);c.drawText(tr("Touch the button to deploy"),w*.10f,h*.85f,p);}else{String[] lines=new String[]{tr(won?"The alien network is offline. Earth is no longer exposed.":lost?"The last command base fell. The signal escaped.":"Tap RESUME to continue."),"Tap RESTART to play again."};for(int i=0;i<lines.length;i++)c.drawText(lines[i],w*.12f,h*.43f+i*27,p);if(paused){p.setColor(0xff315d6d);c.drawRoundRect(w*.35f,h*.53f,w*.65f,h*.66f,10,10,p);p.setColor(Color.WHITE);p.setTextSize(Math.min(20,w*.026f));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));c.drawText(tr("RESUME"),w*.445f,h*.615f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.35f,h*.69f,w*.65f,h*.82f,10,10,p);p.setColor(Color.WHITE);c.drawText(tr("RESTART"),w*.435f,h*.775f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.35f,h*.36f,w*.65f,h*.49f,10,10,p);p.setColor(Color.WHITE);c.drawText(tr("SETTINGS"),w*.425f,h*.445f,p);p.setTypeface(Typeface.DEFAULT);}}if(settings){p.setColor(0xe9081117);c.drawRect(0,0,w,h,p);p.setColor(Color.rgb(153,205,222));p.setTextSize(Math.min(30,w*.045f));p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));c.drawText(tr("COMMAND SETTINGS"),w*.08f,h*.22f,p);p.setTypeface(Typeface.DEFAULT);p.setTextSize(Math.min(18,w*.025f));String[] opts={tr("MUSIC: ")+(musicOn?tr("ON"):tr("OFF")),tr("JOYSTICK: ")+(joystickRight?tr("RIGHT"):tr("LEFT")),tr("HUD SIZE: ")+(compactHud?tr("COMPACT"):tr("LARGE")),tr("LANGUAGE: ")+(russian?tr("RUSSIAN"):tr("ENGLISH"))};p.setTextSize(Math.min(18,w*.025f));p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.40f,w*.60f,h*.49f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[0],w*.11f,h*.46f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.50f,w*.60f,h*.59f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[1],w*.11f,h*.56f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.62f,w*.60f,h*.71f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[2],w*.11f,h*.68f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.72f,w*.60f,h*.81f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[3],w*.11f,h*.78f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.29f,w*.60f,h*.39f,8,8,p);p.setColor(Color.WHITE);c.drawText(tr("MUSIC VOLUME"),w*.11f,h*.355f,p);p.setColor(0xff111c22);c.drawRoundRect(w*.34f,h*.33f,w*.57f,h*.35f,4,4,p);p.setColor(0xff73c9df);c.drawRoundRect(w*.34f,h*.33f,w*(.34f+.23f*musicVolume),h*.35f,4,4,p);p.setColor(Color.WHITE);c.drawCircle(w*(.34f+.23f*musicVolume),h*.34f,7,p);p.setColor(0xff315d6d);c.drawRoundRect(w*.68f,h*.82f,w*.92f,h*.94f,8,8,p);p.setColor(Color.WHITE);c.drawText(tr("BACK"),w*.755f,h*.90f,p);p.setColor(0xffa8bdc5);p.setTextSize(Math.min(13,w*.018f));c.drawText(tr("Tap a row to change it • volume slider is adjustable"),w*.08f,h*.86f,p);}}}
        void drawMap(Canvas c){for(int sy=0;sy<viewRows;sy++)for(int sx=0;sx<viewCols;sx++){int x=camX+sx*2,y=camY+sy*2;float px=originX+sx*tile,py=originY+sy*tile;if(!seen[y][x]){p.setColor(Color.BLACK);c.drawRect(px,py,px+tile,py+tile,p);continue;}if(terrainAtlas!=null){int variant=Math.floorMod(x*7+y*13,4);Rect src;if(terrain[y][x]==1)src=new Rect(60,63,119,125);else if(variant==0)src=new Rect(0,0,59,62);else if(variant==1)src=new Rect(60,0,119,62);else if(variant==2)src=new Rect(0,63,59,125);else src=new Rect(120,0,179,62);c.drawBitmap(terrainAtlas,src,new RectF(px,py,px+tile,py+tile),p);}else{p.setColor(terrain[y][x]==1?Color.rgb(51,55,49):Color.rgb(43,68,52));c.drawRect(px,py,px+tile,py+tile,p);}if(!visible[y][x]){p.setColor(0x99000000);c.drawRect(px,py,px+tile,py+tile,p);}}
            for(Rubble r:rubble)if(!r.gone&&isVisible(r.x,r.y)){float x=screenX(r.x),y=screenY(r.y);p.setColor(Color.rgb(132,111,83));c.drawRect(x+tile*.25f,y+tile*.25f,x+tile*.75f,y+tile*.75f,p);}
            for(Building b:buildings){if(!isVisible(b.x,b.y)&&!seen[b.y][b.x])continue;float x=screenX(b.x),y=screenY(b.y);p.setColor(b.owner==Side.HUMAN?0xff4daecb:b.owner==Side.ALIEN?0xffce5949:0xff9d9279);c.drawRoundRect(x-2,y-2,x+b.w*tile/2f+2,y+b.h*tile/2f+2,5,5,p);Bitmap buildingArt=b.type==Type.HQ?hqSprite:b.type==Type.FACTORY?factorySprite:b.type==Type.LAB?labSprite:baseSprite;if(buildingArt!=null){float bw=b.w*tile*.72f,bh=b.h*tile*.72f;RectF dst=new RectF(x+b.w*tile/4f,y+b.h*tile/4f-bh*.08f,x+b.w*tile/4f+bw,y+b.h*tile/4f+bh*.92f);c.drawBitmap(buildingArt,null,dst,p);}else{p.setColor(0xff59656a);c.drawRoundRect(x,y,x+b.w*tile/2f,y+b.h*tile/2f,5,5,p);}p.setColor(Color.WHITE);p.setTextSize(10);c.drawText(b.type==Type.HQ?"HQ":b.type==Type.BASE?tr("BASE"):b.type==Type.LAB?tr("LAB"):tr("FACT"),x+2,y+tile*.48f,p);float lx=screenX(b.lx),ly=screenY(b.ly);p.setColor(0xffffd66b);p.setStyle(Paint.Style.STROKE);c.drawRect(lx+2,ly+2,lx+tile/2f-2,ly+tile/2f-2,p);p.setStyle(Paint.Style.FILL);if(b.progress>0){p.setColor(Color.WHITE);c.drawRect(lx,ly-3,lx+tile*.5f*b.progress/(b.base()?420:150),ly,p);}}
            for(Unit u:units){if(u.owner==Side.ALIEN&&!isVisible(u.x,u.y))continue;float x=screenX((int)u.x),y=screenY((int)u.y);if(wastelandSheet!=null&&unitFrames[u.type==Type.SCAV?5:1]!=null){c.drawBitmap(wastelandSheet,unitFrames[u.type==Type.SCAV?5:1],new Rect((int)x,(int)y,(int)(x+tile*.5f),(int)(y+tile*.5f)),p);}else{p.setColor(u.owner==Side.HUMAN?0xff6fc5e0:0xffef7967);c.drawCircle(x+tile*.25f,y+tile*.25f,tile*.20f,p);}p.setColor(Color.BLACK);c.drawRect(x+tile*.05f,y+tile*.02f,x+tile*.45f,y+tile*.08f,p);p.setColor(0xff8bdf99);c.drawRect(x+tile*.05f,y+tile*.02f,x+tile*.05f+tile*.4f*u.hp/u.max,y+tile*.08f,p);if(u.id==selected){p.setColor(Color.YELLOW);p.setStyle(Paint.Style.STROKE);c.drawCircle(x+tile*.25f,y+tile*.25f,tile*.28f,p);p.setStyle(Paint.Style.FILL);}}
        }
        float screenX(int x){return originX+(x-camX)*tile/2f;}float screenY(int y){return originY+(y-camY)*tile/2f;}
        void drawHud(Canvas c){float h=getHeight(),w=getWidth(),hh=h-hudY;if(aow2UiFrame!=null){p.setAlpha(225);c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(0,h-hh,w,h),p);p.setAlpha(255);}else{p.setColor(0xee17252b);c.drawRect(0,h-hh,w,h,p);}p.setColor(0xff30444b);c.drawRect(0,h-hh,w,h-hh+2,p);p.setColor(Color.WHITE);p.setTextSize(Math.max(11,Math.min(15,hh*.19f)));c.drawText("¢ "+human.credits+tr("     METAL ")+human.metal+tr("     ARMY ")+army(Side.HUMAN)+"/"+MAX_ARMY,12,h-hh*.72f,p);p.setTextSize(Math.max(9,Math.min(12,hh*.15f)));c.drawText("HQ "+(humanHQ.owner==Side.HUMAN?tr("ONLINE"):tr("CAPTURED"))+tr("   LAB ")+(labOnline(Side.HUMAN)?tr("ONLINE"):human.labBroken?tr("DAMAGED"):tr("LOCKED")),12,h-hh*.43f,p);p.setColor(0xffffd58a);c.drawText(messageTicks>0?message:tr("Select a unit • tap ground to move • drag to pan"),12,h-hh*.14f,p);}
        void button(Canvas c,float x,float y,float w,float h,String text,boolean active){if(aow2UiFrame!=null){p.setAlpha(active?255:185);c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(x,y,x+w,y+h),p);p.setAlpha(255);}else{p.setColor(active?0xff315565:0xff263b43);c.drawRoundRect(x,y,x+w,y+h,9,9,p);}p.setColor(Color.WHITE);p.setTextSize(13);p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));if(aow2UiIcons!=null){int idx=Math.max(0,Math.min(6,java.util.Arrays.asList("TANK","SCAV","TECH","HEAVY","FIX","MENU","RESET").indexOf(text)));c.drawBitmap(aow2UiIcons,new Rect(idx*16,0,idx*16+15,16),new RectF(x+4,y+h*.22f,x+4+h*.52f,y+h*.78f),p);}c.drawText(tr(text),x+Math.min(25,w*.32f),y+h*.62f,p);p.setTypeface(Typeface.DEFAULT);}
        void drawControls(Canvas c){float w=getWidth(),h=getHeight(),bw=Math.min(68,w*.095f),bh=compactHud?34:42,gap=4,by=h-(compactHud?70:84);String[] labels={"TANK","SCAV","TECH","HEAVY","FIX","MENU","RESET"};for(int i=0;i<labels.length;i++)button(c,joystickRight?18+i*(bw+gap):w-(labels.length-i)*(bw+gap),by,bw,bh,labels[i],i==1?human.scavTech:i==2?human.research>0:i==3?human.heavy:i==4?human.labBroken:true);
            float r=compactHud?31:39,cx=joystickRight?w-r-18:r+18,cy=h-r-8;p.setColor(0x663c5964);c.drawCircle(cx,cy,r,p);p.setColor(0xffa9c9d3);p.setStyle(Paint.Style.STROKE);c.drawCircle(cx,cy,r,p);p.setStyle(Paint.Style.FILL);c.drawCircle(cx+joyDX*r*.55f,cy+joyDY*r*.55f,r*.36f,p);}
        int buttonAt(float x,float y){float w=getWidth(),h=getHeight(),bw=Math.min(68,w*.095f),bh=compactHud?34:42,gap=4,by=h-(compactHud?70:84);if(y<by-5||y>by+bh+5)return -1;for(int i=0;i<7;i++){float bx=joystickRight?18+i*(bw+gap):w-(7-i)*(bw+gap);if(x>=bx&&x<=bx+bw)return i;}return -1;}
        void doButton(int i){switch(i){case 0:queueTank();break;case 1:queueScav();break;case 2:research(false);break;case 3:research(true);break;case 4:repair();break;case 5:paused=true;settings=false;break;case 6:newGame();break;}}
        @Override public boolean onTouchEvent(android.view.MotionEvent e){float x=e.getX(),y=e.getY();int a=e.getActionMasked();if(a==MotionEvent.ACTION_DOWN){downX=lastX=x;downY=lastY=y;downAt=System.currentTimeMillis();if(settings){handleSettingsTouch(x,y);invalidate();return true;}if(paused){if(isResumeHit(x,y)){paused=false;invalidate();return true;}if(isSettingsHit(x,y)){settings=true;invalidate();return true;}if(isRestartHit(x,y)){newGame();invalidate();return true;}return true;}int b=buttonAt(x,y);if(intro){if(isCampaignStartHit(x,y)){intro=false;((MainActivity)getContext()).playMusic("music/05_ashen_corridor_strategy.mp3");say("MISSION 01: Secure both factories and abandoned bases. Protect your HQ.");}invalidate();return true;}if(won||lost){newGame();invalidate();return true;}if(b>=0){touchMode=10+b;return true;}if((!joystickRight&&x<100)||(joystickRight&&x>getWidth()-100)){if(y>getHeight()-110){joystick=true;joyX=x;joyY=y;updateJoy(x,y);return true;}}touchMode=1;return true;}
            if(a==MotionEvent.ACTION_POINTER_DOWN){if((!joystickRight&&x<100)||(joystickRight&&x>getWidth()-100)){if(y>getHeight()-110){joystick=true;updateJoy(x,y);}}return true;}
            if(a==MotionEvent.ACTION_MOVE){if(joystick){updateJoy(x,y);if(!paused)joystickOrder(joyDX,joyDY);}else if(touchMode==1&&Math.hypot(x-downX,y-downY)>18){float dx=x-lastX,dy=y-lastY;camX=Math.max(0,Math.min(MW-viewCols*2,camX-(int)(dx/(tile/2))));camY=Math.max(0,Math.min(MH-viewRows*2,camY-(int)(dy/(tile/2))));}lastX=x;lastY=y;invalidate();return true;}
            if(a==MotionEvent.ACTION_UP||a==MotionEvent.ACTION_POINTER_UP){if(touchMode>=10){doButton(touchMode-10);}else if(!joystick&&touchMode==1&&Math.hypot(x-downX,y-downY)<18&&!paused){int gx=camX+(int)((x-originX)/(tile/2)),gy=camY+(int)((y-originY)/(tile/2));if(gx>=0&&gy>=0&&gx<MW&&gy<MH){boolean own=false;for(Unit u:units)if(u.owner==Side.HUMAN&&Math.hypot(u.x-(gx+.5),u.y-(gy+.5))<.85){select(gx,gy);own=true;break;}if(!own){if(selected>=0)moveSelected(gx,gy);else select(gx,gy);}}}joystick=false;joyDX=joyDY=0;touchMode=0;invalidate();return true;}return true;}
        boolean isResumeHit(float x,float y){return x>=getWidth()*.36f&&x<=getWidth()*.64f&&y>=getHeight()*.55f&&y<=getHeight()*.72f;}
        boolean isCampaignStartHit(float x,float y){return x>=getWidth()*.08f&&x<=getWidth()*.48f&&y>=getHeight()*.63f&&y<=getHeight()*.82f;}
        void updateJoy(float x,float y){float r=compactHud?31:39,cx=joystickRight?getWidth()-r-18:r+18,cy=getHeight()-r-8,dx=x-cx,dy=y-cy,d=(float)Math.hypot(dx,dy);if(d>r){dx*=r/d;dy*=r/d;}joyDX=dx/r;joyDY=dy/r;}
        boolean isSettingsHit(float x,float y){return x>=getWidth()*.35f&&x<=getWidth()*.65f&&y>=getHeight()*.36f&&y<=getHeight()*.49f;}
        boolean isRestartHit(float x,float y){return x>=getWidth()*.35f&&x<=getWidth()*.65f&&y>=getHeight()*.69f&&y<=getHeight()*.82f;}
        void handleSettingsTouch(float x,float y){float h=getHeight(),w=getWidth();if(y>h*.32f&&y<h*.39f){musicVolume=Math.max(0,Math.min(1,(x-w*.10f)/(w*.48f)));getContext().getSharedPreferences("wreckline_settings",0).edit().putFloat("music_volume",musicVolume).apply();if(((MainActivity)getContext()).musicPlayer!=null)((MainActivity)getContext()).musicPlayer.setVolume(musicVolume,musicVolume);}else if(y>h*.40f&&y<h*.49f){musicOn=!musicOn;((MainActivity)getContext()).musicEnabled=musicOn;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("music",musicOn).apply();if(!musicOn)((MainActivity)getContext()).stopMusic();else ((MainActivity)getContext()).playMusic("music/05_ashen_corridor_strategy.mp3");}else if(y>h*.50f&&y<h*.61f){joystickRight=!joystickRight;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("joystick_right",joystickRight).apply();}else if(y>h*.62f&&y<h*.71f){compactHud=!compactHud;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("compact_hud",compactHud).apply();}else if(y>h*.72f&&y<h*.82f){russian=!russian;getContext().getSharedPreferences("wreckline_settings",0).edit().putString("language",russian?"ru":"en").apply();}else if(y>h*.84f){settings=false;paused=true;}}
    }
}
