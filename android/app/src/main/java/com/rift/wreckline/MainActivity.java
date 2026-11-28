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

    static final int MW=140,MH=100,MAX_ARMY=30;
    enum Side { HUMAN, ALIEN, NONE }
    enum Type { HQ, BASE, METAL_FACTORY, POWER_PLANT, CHEMICAL_PLANT, TANK, SCAV }
    static final class Building {
        int id,x,y,w,h,lx,ly,hp,max,progress,capSide=-1,capUnitId=-1,queue,queueTime,queueChassis=1,queueWeapon=0,queueElectronics=0; Type type; Side owner;
        Building(int i,Type t,Side s,int x,int y,int w,int h,int hp,int lx,int ly){id=i;type=t;owner=s;this.x=x;this.y=y;this.w=w;this.h=h;this.hp=max=hp;this.lx=lx;this.ly=ly;}
        boolean base(){return type==Type.HQ||type==Type.BASE;}
    }
    static final class Unit {
        int id,hp,max,cool=0,targetX,targetY,clear=0,targetBuilding=-1,chassis=1,weapon=0,electronics=0,damage=16,range=5,cooldownMax=48,armor=2;double x,y,moveSpeed=.078;Side owner;Type type;boolean moving;final ArrayDeque<Integer> route=new ArrayDeque<>();
        Unit(int id,Side s,Type t,int x,int y){this.id=id;owner=s;type=t;this.x=x+.5;this.y=y+.5;max=hp=t==Type.SCAV?90:180;targetX=x;targetY=y;}
    }
    static final class Rubble {int x,y,progress;boolean gone;Rubble(int x,int y){this.x=x;this.y=y;}}
    static final class Shell {double x,y,tx,ty;int target,damage;Side owner;Shell(Unit a,Unit b,int dmg){x=a.x;y=a.y;tx=b.x;ty=b.y;target=b.id;owner=a.owner;damage=dmg;}}
    static final class State {int metal=50,energy=50,chemicals=30;}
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
                case "Metallurgical factory captured.":return "Металлургический завод захвачен.";
                case "Electric power plant captured.":return "Электростанция захвачена.";
                case "Chemical factory captured.":return "Химический завод захвачен.";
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
                case "Tap RESTART to play again.":return "Нажмите «ЗАНОВО», чтобы начать новую игру.";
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
                case "FACTORY":return "ЗАВОД";
                case "CHASSIS: ":return "ШАССИ: ";
                case "WEAPON: ":return "ОРУЖИЕ: ";
                case "ELECTRONICS: ":return "ЭЛЕКТРОНИКА: ";
                case "LIGHT":return "ЛЁГКОЕ";
                case "STANDARD":return "СТАНДАРТНОЕ";
                case "HEAVY":return "ТЯЖЁЛОЕ";
                case "AUTOCANNON":return "АВТОПУШКА";
                case "HEAVY CANNON":return "ТЯЖЁЛАЯ ПУШКА";
                case "ROCKET":return "РАКЕТЫ";
                case "BASIC AI":return "БАЗОВЫЙ ИИ";
                case "TARGETING AI":return "НАВЕДЕНИЕ";
                case "ADVANCED AI":return "ПРОДВИНУТЫЙ ИИ";
                case "ASSEMBLE ROBOT":return "СОБРАТЬ РОБОТА";
                case "Robot assembly started at base.":return "Сборка робота началась на базе.";
                case "METAL":return "МЕТАЛЛ";
                case "POWER":return "ЭНЕРГИЯ";
                case "CHEM":return "ХИМИЯ";
                case "ENERGY":return "ЭНЕРГИЯ";
                case "CHEMICALS":return "ХИМИКАТЫ";
                case "ROBOT BASE":return "РОБОТОСБОРOЧНАЯ БАЗА";
                case "INDUSTRY":return "ПРОМЫШЛЕННОСТЬ";
                case "BASE ASSEMBLY SHOP":return "СБОРОЧНЫЙ ЦЕХ БАЗЫ";
                case "ASSEMBLE ROBOT  •  12 METAL / 10 ENERGY / 3 CHEM":return "СОБРАТЬ РОБОТА • 12 МЕТАЛЛА / 10 ЭНЕРГИИ / 3 ХИМИКАТА";
                case "RECON ROBOT  •  8 METAL / 8 ENERGY / 2 CHEM":return "РАЗВЕДЧИК • 8 МЕТАЛЛА / 8 ЭНЕРГИИ / 2 ХИМИКАТА";
                case "Robot assembly unavailable: need a base and all three Wasteland resources.":return "Не хватает ресурсов или нет свободной базы для сборки робота.";
                case "Robot assembled from chassis, weapon and electronics parts.":return "Робот собран из шасси, оружия и электроники.";
                case "Robot types are assembled at a base from chassis, weapon and electronics components.":return "Роботы собираются на базе из шасси, оружия и электроники.";
                case "Wasteland Phase One has no separate laboratory building; robot designs are assembled at a base.":return "В Wasteland нет отдельной лаборатории: роботы собираются на базе.";
                case "VEHICLE PRODUCTION":return "ПРОИЗВОДСТВО ТЕХНИКИ";
                case "LABORATORY":return "ЛАБОРАТОРИЯ";
                case "SALVAGE ROBOT  •  110¢ / 28 METAL":return "РОБОТ-СБОРЩИК • 110¢ / 28 МЕТАЛЛА";
                case "HEAVY ARMOR  •  170¢ / 55 METAL":return "ТЯЖЁЛАЯ БРОНЯ • 170¢ / 55 МЕТАЛЛА";
                case "REPAIR LAB  •  220¢ / 55 METAL":return "РЕМОНТ ЛАБОРАТОРИИ • 220¢ / 55 МЕТАЛЛА";
                case "TANK  •  95¢ / 12 METAL":return "ТАНК • 95¢ / 12 МЕТАЛЛА";
                case "SCAVENGER  •  75¢ / 8 METAL":return "СБОРЩИК • 75¢ / 8 МЕТАЛЛА";
                case "CLOSE":return "ЗАКРЫТЬ";
                case "METAL":return "МЕТАЛЛ";
                case "ARMY":return "АРМИЯ";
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
                case "SCAV":return "СБОР";
                case "TECH":return "ТЕХН.";
                case "HEAVY":return "ТЯЖ.";
                case "FIX":return "РЕМ.";
                case "MENU":return "МЕНЮ";
                case "RESET":return "СБРОС";
                case "MISSION 01: Secure both factories and abandoned bases. Protect your HQ.":return "МИССИЯ 01: Захватите оба завода и заброшенные базы. Защитите штаб.";
                default:return s;
            }
        }
        final Paint p=new Paint(3);final Random rng=new Random(4021);
        final ArrayList<Building> buildings=new ArrayList<>();final ArrayList<Unit> units=new ArrayList<>();final ArrayList<Rubble> rubble=new ArrayList<>();final ArrayList<Shell> shells=new ArrayList<>();
        final State human=new State(),alien=new State();final int[][] terrain=new int[MH][MW];final boolean[][] seen=new boolean[MH][MW],visible=new boolean[MH][MW],seenAlien=new boolean[MH][MW],visibleAlien=new boolean[MH][MW];
        Bitmap wastelandSheet,terrainAtlas,hqSprite,factorySprite,metalFactorySprite,powerPlantSprite,chemicalFactorySprite,baseSprite,aow2UiFrame,aow2UiIcons,rockAtlas,vegetationAtlas; Rect hqAlphaBounds,metalFactoryAlphaBounds,powerPlantAlphaBounds,chemicalFactoryAlphaBounds; Rect[] rockFrames={new Rect(0,0,40,40),new Rect(40,0,80,40),new Rect(80,0,120,40),new Rect(120,0,160,40),new Rect(0,40,40,80),new Rect(40,40,80,80),new Rect(80,40,120,80),new Rect(120,40,160,80)}; Rect[] vegetationFrames={new Rect(0,0,45,45),new Rect(45,0,90,45),new Rect(90,0,135,45),new Rect(135,0,180,45),new Rect(0,45,45,90),new Rect(45,45,90,90),new Rect(90,45,135,90),new Rect(135,45,180,90)}; Drawable coverArt; Rect[] unitFrames=new Rect[8];
        int next=1,tick=0,camX=0,camY=0,selected=-1,musicCheck=0,assemblyChassis=1,assemblyWeapon=0,assemblyElectronics=0;final ArrayList<Integer> selectedGroup=new ArrayList<>();boolean intro=true,paused=false,settings=false,won=false,lost=false,musicOn=true,joystickRight=false,compactHud=true;boolean mapTouch=false;int viewCols=26,viewRows=14;boolean factoryMenu=false;String message="Secure abandoned industry and keep at least one base.";int messageTicks=300;
        float tile=24,originX=0,originY=0,mapW=0,mapH=0,hudY=0,joyX=0,joyY=0,joyDX=0,joyDY=0;boolean joystick=false;int touchMode=0;float downX,downY,lastX,lastY;long downAt;int aiClock=0;
        Building humanHQ,alienHQ;
        Battlefield(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);setFocusable(true);android.content.SharedPreferences prefs=c.getSharedPreferences("wreckline_settings",0);musicOn=prefs.getBoolean("music",true);musicVolume=prefs.getFloat("music_volume",.58f);joystickRight=prefs.getBoolean("joystick_right",false);compactHud=prefs.getBoolean("compact_hud_v2",false);russian=prefs.getString("language","ru").equals("ru");((MainActivity)c).musicEnabled=musicOn;try{wastelandSheet=BitmapFactory.decodeStream(getContext().getAssets().open("wasteland-graphics.png"));terrainAtlas=BitmapFactory.decodeStream(getContext().getAssets().open("aow2-terrain.png"));hqSprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/base.png"));baseSprite=hqSprite;metalFactorySprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/factory_m.png"));powerPlantSprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/factory_e.png"));chemicalFactorySprite=BitmapFactory.decodeStream(getContext().getAssets().open("original/wasteland/factory_h.png"));factorySprite=metalFactorySprite;hqAlphaBounds=alphaBounds(hqSprite);metalFactoryAlphaBounds=alphaBounds(metalFactorySprite);powerPlantAlphaBounds=alphaBounds(powerPlantSprite);chemicalFactoryAlphaBounds=alphaBounds(chemicalFactorySprite);aow2UiFrame=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-35.png"));aow2UiIcons=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-37.png"));rockAtlas=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-3.png"));vegetationAtlas=BitmapFactory.decodeStream(getContext().getAssets().open("original/aow2/i0.embedded-4.png"));coverArt=getContext().getDrawable(R.drawable.cover);if(wastelandSheet!=null){int cw=wastelandSheet.getWidth()/8;for(int i=0;i<8;i++)unitFrames[i]=new Rect(i*cw,0,(i+1)*cw,wastelandSheet.getHeight());}}catch(Exception ignored){}newGame();post(new Runnable(){public void run(){if(!won&&!lost&&!paused&&!intro)step();postDelayed(this,50);}});}
        void newGame(){
            ((MainActivity)getContext()).stopMusic();buildings.clear();units.clear();rubble.clear();shells.clear();human.metal=50;human.energy=50;human.chemicals=30;alien.metal=50;alien.energy=50;alien.chemicals=30;tick=0;next=1;won=lost=paused=settings=factoryMenu=false;selected=-1;selectedGroup.clear();
            // Authored Ashen Corridor map: fixed terrain layout, roads, ridges and POIs.
            // No per-session terrain or decoration randomization.
            for(int y=0;y<MH;y++)Arrays.fill(terrain[y],0);
            for(int x=0;x<MW;x++)for(int y=47;y<=52;y++)terrain[y][x]=(y==49||y==50)?4:2;
            for(int y=7;y<93;y++)for(int x=65;x<=70;x++)terrain[y][x]=4;
            for(int y=10;y<90;y++)for(int x=100;x<=103;x++)if(y%11<8)terrain[y][x]=4;
            for(int y=9;y<25;y++)for(int x=17;x<37;x++)if((x+y)%7<3)terrain[y][x]=1;for(int y=18;y<38;y++)for(int x=112;x<132;x++)if((x+y)%7<3)terrain[y][x]=1;
            for(int y=73;y<94;y++)for(int x=70;x<96;x++)if((x*3+y)%9<4)terrain[y][x]=1;
            for(int y=36;y<45;y++)for(int x=7;x<26;x++)if((x+y)%6<2)terrain[y][x]=3;
            for(int y=66;y<78;y++)for(int x=92;x<116;x++)if((x+y)%5<2)terrain[y][x]=3;
            // Secondary tracks connect the fixed industrial districts.
            for(int x=8;x<60;x++)for(int y=35;y<=37;y++)terrain[y][x]=4;
            for(int x=70;x<136;x++)for(int y=79;y<=81;y++)terrain[y][x]=4;
            for(int y=12;y<90;y++)for(int x=42;x<=44;x++)if(y%8<6)terrain[y][x]=4;
            humanHQ=addBuilding(Type.HQ,Side.HUMAN,4,62,8,8,1500,12,60);alienHQ=addBuilding(Type.HQ,Side.ALIEN,100,8,8,8,1500,102,16);
            
            // Fixed Wasteland-style industrial layout: robot bases plus three distinct resource-factory classes.
            addBuilding(Type.BASE,Side.NONE,30,22,8,8,1100,34,30);addBuilding(Type.BASE,Side.NONE,72,48,8,8,1100,76,56);
            addBuilding(Type.BASE,Side.NONE,52,12,6,6,1000,54,18);addBuilding(Type.BASE,Side.NONE,54,64,6,6,1000,56,70);
            addBuilding(Type.BASE,Side.NONE,84,28,6,6,1000,86,34);addBuilding(Type.BASE,Side.NONE,24,48,6,6,1000,26,54);
            addBuilding(Type.METAL_FACTORY,Side.NONE,18,34,6,6,440,20,40);addBuilding(Type.METAL_FACTORY,Side.NONE,86,42,6,6,440,88,48);
            addBuilding(Type.POWER_PLANT,Side.NONE,42,8,6,6,440,44,14);addBuilding(Type.POWER_PLANT,Side.NONE,66,66,6,6,440,68,72);
            addBuilding(Type.CHEMICAL_PLANT,Side.NONE,90,14,6,6,440,92,20);addBuilding(Type.CHEMICAL_PLANT,Side.NONE,14,48,6,6,440,16,54);
            addBuilding(Type.BASE,Side.NONE,8,34,6,6,900,10,40);addBuilding(Type.BASE,Side.NONE,96,60,6,6,900,98,66);
            addBuilding(Type.BASE,Side.NONE,118,28,6,6,1000,120,34);addBuilding(Type.METAL_FACTORY,Side.NONE,122,44,6,6,440,124,50);
            addBuilding(Type.BASE,Side.NONE,118,76,6,6,1000,120,82);addBuilding(Type.POWER_PLANT,Side.NONE,126,88,6,6,440,128,94);
            addBuilding(Type.BASE,Side.NONE,8,8,6,6,1000,10,14);addBuilding(Type.CHEMICAL_PLANT,Side.NONE,24,10,6,6,440,26,16);
            addBuilding(Type.BASE,Side.NONE,38,82,6,6,1000,40,88);addBuilding(Type.METAL_FACTORY,Side.NONE,76,88,6,6,440,78,94);
            for(Building b:buildings)terrain[b.ly][b.lx]=4;
            int[][] wrecks={{15,15},{21,19},{39,17},{46,27},{62,22},{69,31},{94,34},{104,39},{12,45},{34,57},{48,63},{62,51},{79,69},{91,54},{101,72},{27,68},{37,39},{57,8},{73,8},{83,24},{7,20},{108,53},{58,75},{18,73},{43,31},{68,43},{88,7},{99,26},{30,10},{6,53},{109,67},{51,34},{74,37},{23,30},{41,70},{95,46},{63,15},{14,28},{81,58},{105,18}};
            for(int[] q:wrecks)if(free(q[0],q[1]))rubble.add(new Rubble(q[0],q[1]));
            addUnit(Side.HUMAN,Type.TANK,16,62);addUnit(Side.HUMAN,Type.TANK,18,68);addUnit(Side.HUMAN,Type.TANK,20,60);addUnit(Side.HUMAN,Type.TANK,14,66);
            addUnit(Side.ALIEN,Type.TANK,94,16);addUnit(Side.ALIEN,Type.TANK,92,20);addUnit(Side.ALIEN,Type.TANK,90,12);addUnit(Side.ALIEN,Type.TANK,98,22);
            camX=0;camY=MH-viewRows*2;reveal();message=tr("Rift command online. Capture bases and factories.");messageTicks=300;intro=true;
        }
        Building addBuilding(Type t,Side s,int x,int y,int w,int h,int hp,int lx,int ly){Building b=new Building(next++,t,s,x,y,w,h,hp,lx,ly);buildings.add(b);return b;}
        Unit addUnit(Side s,Type t,int x,int y){Unit u=new Unit(next++,s,t,x,y);units.add(u);return u;}
        State state(Side s){return s==Side.HUMAN?human:alien;}
        int army(Side s){int n=0;for(Unit u:units)if(u.owner==s)n++;return n;}
        int bases(Side s){int n=0;for(Building b:buildings)if(b.base()&&b.owner==s&&b.hp>0)n++;return n;}
        void reveal(){for(int y=0;y<MH;y++){Arrays.fill(visible[y],false);Arrays.fill(visibleAlien[y],false);}for(Unit u:units)if(u.owner==Side.HUMAN)revealAt(u.x,u.y,u.type==Type.SCAV?6:8,visible,seen);else if(u.owner==Side.ALIEN)revealAt(u.x,u.y,u.type==Type.SCAV?6:8,visibleAlien,seenAlien);for(Building b:buildings)if(b.owner==Side.HUMAN&&b.hp>0)revealAt(b.x+b.w/2f,b.y+b.h/2f,3,visible,seen);else if(b.owner==Side.ALIEN&&b.hp>0)revealAt(b.x+b.w/2f,b.y+b.h/2f,3,visibleAlien,seenAlien);}
        void revealAt(double x,double y,int r,boolean[][] vis,boolean[][] exp){for(int yy=Math.max(0,(int)y-r);yy<=Math.min(MH-1,(int)y+r);yy++)for(int xx=Math.max(0,(int)x-r);xx<=Math.min(MW-1,(int)x+r);xx++)if(Math.hypot(xx-x,yy-y)<=r){vis[yy][xx]=true;exp[yy][xx]=true;}}
        boolean isVisible(double x,double y){return x>=0&&y>=0&&x<MW&&y<MH&&visible[(int)y][(int)x];}
        boolean free(int x,int y){if(x<1||y<1||x>=MW-1||y>=MH-1||(terrain[y][x]==1||terrain[y][x]==3))return false;for(Building b:buildings)if(x>=b.x-1&&x<=b.x+b.w&&y>=b.y-1&&y<=b.y+b.h)return false;for(Rubble r:rubble)if(!r.gone&&r.x==x&&r.y==y)return false;return true;}
        boolean blocked(int x,int y){if(x<0||y<0||x>=MW||y>=MH||(terrain[y][x]==1||terrain[y][x]==3))return true;for(Rubble r:rubble)if(!r.gone&&r.x==x&&r.y==y)return true;for(Building b:buildings)if(b.hp>0&&x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h)return true;return false;}
        Unit unit(int id){for(Unit u:units)if(u.id==id)return u;return null;}
        Building buildingAt(int x,int y){for(Building b:buildings)if(x>=b.x&&x<b.x+b.w&&y>=b.y&&y<b.y+b.h)return b;return null;}
        void say(String s){message=tr(s);messageTicks=220;}
        void step(){
            tick++;if(messageTicks>0)messageTicks--;reveal();
            if(++musicCheck>=20){musicCheck=0;boolean combat=!shells.isEmpty();for(Unit a:units)if(a.owner==Side.HUMAN&&a.type==Type.TANK)for(Unit b:units)if(b.owner==Side.ALIEN&&Math.hypot(a.x-b.x,a.y-b.y)<7)combat=true;((MainActivity)getContext()).playMusic(combat?"music/06_siege_protocol_assault.mp3":"music/05_ashen_corridor_strategy.mp3");}
            if(tick%3600==0)for(Building b:buildings)if(b.owner!=Side.NONE&&b.hp>0){State s=state(b.owner);if(b.type==Type.METAL_FACTORY)s.metal++;else if(b.type==Type.POWER_PLANT)s.energy++;else if(b.type==Type.CHEMICAL_PLANT)s.chemicals++;}
            for(Building b:buildings)if(b.base()&&b.owner!=Side.NONE&&b.hp>0&&b.queue>0){if(++b.queueTime>200){if(army(b.owner)<MAX_ARMY){Unit u=addUnit(b.owner,Type.TANK,b.owner==Side.HUMAN?b.x+b.w+1:b.x-2,b.y+b.h/2);u.chassis=b.queueChassis;u.weapon=b.queueWeapon;u.electronics=b.queueElectronics;applyRobotParts(u);}b.queue=b.queueTime=0;}}
            for(Unit u:new ArrayList<>(units)){
                if(u.cool>0)u.cool--;
                if(u.moving){if(u.route.isEmpty())u.moving=false;else{int cell=u.route.peekFirst(),px=cell%MW,py=cell/MW;double dx=px+.5-u.x,dy=py+.5-u.y,d=Math.hypot(dx,dy);if(d<.16){u.x=px+.5;u.y=py+.5;u.route.removeFirst();if(u.route.isEmpty())u.moving=false;}else{double speed=u.moveSpeed;double nx=u.x+dx/d*speed,ny=u.y+dy/d*speed;if(!blocked((int)nx,(int)ny)){u.x=nx;u.y=ny;}else{u.route.clear();u.moving=false;}}}}
                if(u.type==Type.TANK){Unit enemy=nearest(u);if(enemy!=null&&Math.hypot(enemy.x-u.x,enemy.y-u.y)<u.range&&u.cool==0){shells.add(new Shell(u,enemy,u.damage));u.cool=u.cooldownMax;}else if(u.targetBuilding>0){Building target=null;for(Building b:buildings)if(b.id==u.targetBuilding)target=b;if(target==null||target.hp<=0||target.owner==u.owner||target.type==Type.HQ){u.targetBuilding=-1;}else{double bx=target.x+target.w/2.0,by=target.y+target.h/2.0;if(Math.hypot(bx-u.x,by-u.y)<u.range){if(u.cool==0){target.hp-=u.damage;u.cool=u.cooldownMax;}}else{orderUnit(u,target.lx,target.ly,null);}}}}
                if(u.type==Type.SCAV){for(Rubble r:rubble)if(!r.gone&&Math.hypot(r.x+.5-u.x,r.y+.5-u.y)<1.1){if(++r.progress>140){r.gone=true;State st=state(u.owner);st.metal+=8;st.energy+=4;say("Ruin cleared: recovered metal and energy.");}}}
            }
            for(Shell sh:new ArrayList<>(shells)){double dx=sh.tx-sh.x,dy=sh.ty-sh.y,d=Math.hypot(dx,dy);if(d<.25){Unit target=unit(sh.target);if(target!=null){int dmg=sh.damage;for(Rubble r:rubble)if(!r.gone&&Math.abs(target.x-r.x)<1.4&&Math.abs(target.y-r.y)<1.4)dmg=(int)(dmg*.65f);target.hp-=Math.max(1,dmg-target.armor);}shells.remove(sh);}else{sh.x+=dx/d*.24;sh.y+=dy/d*.24;}}
            units.removeIf(u->u.hp<=0);
            for(Building b:buildings)if(b.hp>0){Unit captor=null;boolean contest=false;for(Unit u:units)if(u.type==Type.TANK&&!u.moving&&Math.abs(u.x-(b.lx+.5))<.9&&Math.abs(u.y-(b.ly+.5))<.9){if(captor==null)captor=u;else if(captor.owner!=u.owner)contest=true;else if(u.id<captor.id)captor=u;}if(captor==null||contest||captor.owner==b.owner){b.progress=0;b.capSide=-1;b.capUnitId=-1;}else{if(b.capSide!=captor.owner.ordinal()||b.capUnitId!=captor.id)b.progress=0;b.capSide=captor.owner.ordinal();b.capUnitId=captor.id;if(++b.progress>=captureDurationTicks(b)){b.owner=captor.owner;b.progress=0;b.capSide=-1;b.capUnitId=-1;say(b.base()?"Base network captured.":b.type==Type.METAL_FACTORY?"Metallurgical factory captured.":b.type==Type.POWER_PLANT?"Electric power plant captured.":"Chemical factory captured.");}}}
            aiThink();
            if(bases(Side.HUMAN)==0){lost=true;say("Last command base lost. Alien signal transmitted.");}else if(bases(Side.ALIEN)==0){won=true;say("Alien network destroyed. No signal was sent.");}
            invalidate();
        }
        int captureDurationTicks(Building b){return !b.base()?600:b.owner==Side.NONE?1200:1800;}
        Unit nearest(Unit u){Unit best=null;double d=5;for(Unit v:units)if(v.owner!=u.owner&&v.owner!=Side.NONE&&isVisibleFor(u.owner,v.x,v.y)){double q=Math.hypot(v.x-u.x,v.y-u.y);if(q<d){d=q;best=v;}}return best;}
        boolean isVisibleFor(Side s,double x,double y){return s==Side.HUMAN?isVisible(x,y):(x>=0&&y>=0&&x<MW&&y<MH&&visibleAlien[(int)y][(int)x]);}
        void aiThink(){if(++aiClock<28)return;aiClock=0;Building prod=null;for(Building b:buildings)if(b.base()&&b.owner==Side.ALIEN&&b.hp>0&&(prod==null||b.queue==0))prod=b;if(prod==null){for(Building b:buildings)if(b.base()&&b.owner==Side.NONE&&isVisibleFor(Side.ALIEN,b.x,b.y)){sendCapture(Side.ALIEN,b);break;}return;}if(prod.queue==0&&army(Side.ALIEN)<MAX_ARMY&&alien.metal>=12&&alien.energy>=10&&alien.chemicals>=3){alien.metal-=12;alien.energy-=10;alien.chemicals-=3;prod.queue=1;prod.queueTime=0;}for(Unit u:units)if(u.owner==Side.ALIEN&&u.type==Type.TANK){Unit e=nearest(u);if(e!=null){orderUnit(u,(int)e.x,(int)e.y,null);}else{Building objective=null;for(Building q:buildings)if(q.owner==Side.NONE&&isVisibleFor(Side.ALIEN,q.x,q.y)&&(objective==null||(q.base()&&!objective.base()))){objective=q;}if(objective==null)for(Building q:buildings)if(q.owner==Side.HUMAN&&q.base()&&isVisibleFor(Side.ALIEN,q.x,q.y)){objective=q;break;}if(objective!=null){orderUnit(u,objective.lx,objective.ly,null);}}}}
        void sendCapture(Side s,Building b){Unit best=null;for(Unit u:units)if(u.owner==s&&u.type==Type.TANK&&(best==null||Math.hypot(u.x-b.lx,u.y-b.ly)<Math.hypot(best.x-b.lx,best.y-b.ly)))best=u;if(best!=null){orderUnit(best,b.lx,b.ly,null);}}
        void queueTank(){Building b=production(Side.HUMAN);int mc=new int[]{8,12,18}[assemblyChassis]+new int[]{5,10,14}[assemblyWeapon]+new int[]{3,5,8}[assemblyElectronics],ec=new int[]{5,8,12}[assemblyChassis]+new int[]{3,6,9}[assemblyWeapon]+new int[]{2,5,8}[assemblyElectronics],cc=new int[]{1,2,3}[assemblyChassis]+new int[]{1,2,3}[assemblyWeapon]+new int[]{1,1,2}[assemblyElectronics];if(b==null||b.queue!=0||army(Side.HUMAN)>=MAX_ARMY||human.metal<mc||human.energy<ec||human.chemicals<cc){say("Robot assembly unavailable: need a base and all three Wasteland resources.");return;}human.metal-=mc;human.energy-=ec;human.chemicals-=cc;b.queue=1;b.queueTime=0;b.queueChassis=assemblyChassis;b.queueWeapon=assemblyWeapon;b.queueElectronics=assemblyElectronics;say("Robot assembly started at base.");}
        Building production(Side s){for(Building b:buildings)if(b.base()&&b.owner==s&&b.hp>0&&b.queue==0)return b;return null;}
        void queueScav(){say("Wasteland robot assembly uses chassis, weapon and electronics components.");}
        void applyRobotParts(Unit u){int[] hp={120,180,280};int[] metalArmor={1,3,6};double[] speed={.095,.078,.055};int[] dmg={16,25,34};int[] fireDelay={38,52,66};int[] rng={5,6,7};u.max=hp[u.chassis];u.hp=u.max;u.armor=metalArmor[u.chassis];u.moveSpeed=Math.max(.045,speed[u.chassis]-u.weapon*.006);u.damage=dmg[u.weapon];u.range=rng[u.weapon]+(u.electronics==0?0:u.electronics==1?1:2);u.cooldownMax=fireDelay[u.weapon];}
        void select(int x,int y){selectedGroup.clear();for(Unit u:units)if(u.owner==Side.HUMAN&&Math.hypot(u.x-(x+.5),u.y-(y+.5))<1.25){selected=u.id;selectedGroup.add(u.id);say(u.type+" selected.");return;}selected=-1;}
        void selectBox(float x1,float y1,float x2,float y2){selectedGroup.clear();selected=-1;int minX=camX+(int)((Math.min(x1,x2)-originX)/(tile/2)),maxX=camX+(int)((Math.max(x1,x2)-originX)/(tile/2));int minY=camY+(int)((Math.min(y1,y2)-originY)/(tile/2)),maxY=camY+(int)((Math.max(y1,y2)-originY)/(tile/2));for(Unit u:units)if(u.owner==Side.HUMAN&&u.x>=minX&&u.x<=maxX+1&&u.y>=minY&&u.y<=maxY+1){selectedGroup.add(u.id);if(selected<0)selected=u.id;}say(selectedGroup.size()+" units selected.");}
        ArrayDeque<Integer> findPath(Unit u,int gx,int gy){gx=Math.max(1,Math.min(MW-2,gx));gy=Math.max(1,Math.min(MH-2,gy));int sx=Math.max(1,Math.min(MW-2,(int)u.x)),sy=Math.max(1,Math.min(MH-2,(int)u.y));int[][] prev=new int[MH][MW];for(int[] row:prev)Arrays.fill(row,-1);int[] q=new int[MW*MH];int head=0,tail=0,start=sy*MW+sx;q[tail++]=start;prev[sy][sx]=start;int[] dx={1,-1,0,0,1,1,-1,-1},dy={0,0,1,-1,1,-1,1,-1};while(head<tail){int v=q[head++],cx=v%MW,cy=v/MW;if(cx==gx&&cy==gy)break;for(int k=0;k<8;k++){int xx=cx+dx[k],yy=cy+dy[k];if(xx<1||yy<1||xx>=MW-1||yy>=MH-1||prev[yy][xx]!=-1||(blocked(xx,yy)&&!(xx==gx&&yy==gy)))continue;if(k>=4&&(blocked(cx+dx[k],cy)||blocked(cx,cy+dy[k])))continue;prev[yy][xx]=v;q[tail++]=yy*MW+xx;}}if(prev[gy][gx]<0)return new ArrayDeque<>();ArrayDeque<Integer> path=new ArrayDeque<>();int v=gy*MW+gx;while(v!=start){path.addFirst(v);v=prev[v/MW][v%MW];}return path;}
        void orderUnit(Unit u,int x,int y,Building target){if(u==null)return;u.targetBuilding=target==null?-1:target.id;u.targetX=x;u.targetY=y;u.route.clear();u.route.addAll(findPath(u,x,y));u.moving=!u.route.isEmpty();}
        void moveSelected(int x,int y){Building b=buildingAt(x,y);int gx=b!=null&&b.owner!=Side.HUMAN?b.lx:Math.max(1,Math.min(MW-2,x));int gy=b!=null&&b.owner!=Side.HUMAN?b.ly:Math.max(1,Math.min(MH-2,y));if(selectedGroup.isEmpty()&&selected>=0)selectedGroup.add(selected);int n=0;for(int id:new ArrayList<>(selectedGroup)){Unit u=unit(id);if(u==null)continue;int ox=(n%3)-1,oy=(n/3);Building target=b!=null&&b.owner==Side.ALIEN&&b.type!=Type.HQ?b:null;orderUnit(u,Math.max(1,Math.min(MW-2,gx+ox)),Math.max(1,Math.min(MH-2,gy+oy)),target);n++;}}
        void joystickOrder(float dx,float dy){Unit u=unit(selected);if(u==null||Math.hypot(dx,dy)<.35)return;orderUnit(u,Math.max(1,Math.min(MW-2,(int)u.x+Math.round(dx*7))),Math.max(1,Math.min(MH-2,(int)u.y+Math.round(dy*7))),null);}
        @Override protected void onDraw(Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight();hudY=62;tile=Math.max(18,Math.min(w/28f,(h-154)/10f));viewCols=Math.min(28,Math.max(1,(int)Math.ceil(w/tile)));viewRows=Math.min(20,Math.max(1,(int)Math.floor((h-154)/tile)));mapW=tile*viewCols;mapH=tile*viewRows;originX=(w-mapW)/2;originY=64;camX=Math.max(0,Math.min(Math.max(0,MW-viewCols*2),camX));camY=Math.max(0,Math.min(Math.max(0,MH-viewRows*2),camY));
            c.drawColor(Color.rgb(12,18,21));drawMap(c);drawHud(c);drawControls(c);drawMinimap(c);if(factoryMenu)drawCommandPanel(c);
            if(intro||paused||settings||won||lost){if(intro&&coverArt!=null){coverArt.setBounds(0,0,(int)w,(int)h);coverArt.draw(c);}p.setColor(intro?0xb8071015:0xdd071015);c.drawRect(0,0,w,h,p);if(aow2UiFrame!=null){c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(w*.07f,h*.17f,w*.72f,h*.92f),p);p.setAlpha(255);}p.setColor(Color.rgb(153,205,222));p.setTextSize(Math.min(34,w*.055f));p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));c.drawText(tr(intro?"WRECKLINE":won?"ALIEN NETWORK DESTROYED":lost?"LAST COMMAND BASE LOST":"PAUSED"),w*.10f,h*.25f,p);p.setColor(Color.WHITE);p.setTextSize(Math.min(19,w*.027f));p.setTypeface(Typeface.DEFAULT);if(intro){c.drawText(tr("CAMPAIGN I  /  ASHEN CORRIDOR"),w*.10f,h*.34f,p);c.drawText(tr("MISSION 01 — THE BROKEN FRONT"),w*.10f,h*.40f,p);c.drawText(tr("The alien command network has gone dark. Two abandoned bases"),w*.10f,h*.47f,p);c.drawText(tr("and two factories stand between your HQ and the enemy signal."),w*.10f,h*.52f,p);c.drawText(tr("Capture the industry, secure both command bases and stop the signal."),w*.10f,h*.57f,p);if(aow2UiFrame!=null)c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(w*.10f,h*.66f,w*.43f,h*.79f),p);else{p.setColor(0xff315d6d);c.drawRoundRect(w*.10f,h*.66f,w*.43f,h*.79f,12,12,p);}p.setColor(Color.WHITE);p.setTextSize(Math.min(21,w*.03f));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));c.drawText(tr("START CAMPAIGN"),w*.14f,h*.745f,p);p.setTypeface(Typeface.DEFAULT);c.drawText(tr("Touch the button to deploy"),w*.10f,h*.85f,p);}else{String[] lines=new String[]{tr(won?"The alien network is offline. Earth is no longer exposed.":lost?"The last command base fell. The signal escaped.":"Tap RESUME to continue."),tr("Tap RESTART to play again.")};for(int i=0;i<lines.length;i++)c.drawText(lines[i],w*.12f,h*.43f+i*27,p);if(paused){p.setColor(0xff315d6d);c.drawRoundRect(w*.35f,h*.53f,w*.65f,h*.66f,10,10,p);p.setColor(Color.WHITE);p.setTextSize(Math.min(20,w*.026f));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));c.drawText(tr("RESUME"),w*.445f,h*.615f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.35f,h*.69f,w*.65f,h*.82f,10,10,p);p.setColor(Color.WHITE);c.drawText(tr("RESTART"),w*.435f,h*.775f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.35f,h*.36f,w*.65f,h*.49f,10,10,p);p.setColor(Color.WHITE);c.drawText(tr("SETTINGS"),w*.425f,h*.445f,p);p.setTypeface(Typeface.DEFAULT);}}if(settings){p.setColor(0xe9081117);c.drawRect(0,0,w,h,p);p.setColor(Color.rgb(153,205,222));p.setTextSize(Math.min(30,w*.045f));p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));c.drawText(tr("COMMAND SETTINGS"),w*.08f,h*.22f,p);p.setTypeface(Typeface.DEFAULT);p.setTextSize(Math.min(18,w*.025f));String[] opts={tr("MUSIC: ")+(musicOn?tr("ON"):tr("OFF")),tr("JOYSTICK: ")+(joystickRight?tr("RIGHT"):tr("LEFT")),tr("HUD SIZE: ")+(compactHud?tr("COMPACT"):tr("LARGE")),tr("LANGUAGE: ")+(russian?tr("RUSSIAN"):tr("ENGLISH"))};p.setTextSize(Math.min(18,w*.025f));p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.40f,w*.60f,h*.49f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[0],w*.11f,h*.46f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.50f,w*.60f,h*.59f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[1],w*.11f,h*.56f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.62f,w*.60f,h*.71f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[2],w*.11f,h*.68f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.72f,w*.60f,h*.81f,8,8,p);p.setColor(Color.WHITE);c.drawText(opts[3],w*.11f,h*.78f,p);p.setColor(0xff263b43);c.drawRoundRect(w*.08f,h*.29f,w*.60f,h*.39f,8,8,p);p.setColor(Color.WHITE);c.drawText(tr("MUSIC VOLUME"),w*.11f,h*.355f,p);p.setColor(0xff111c22);c.drawRoundRect(w*.34f,h*.33f,w*.57f,h*.35f,4,4,p);p.setColor(0xff73c9df);c.drawRoundRect(w*.34f,h*.33f,w*(.34f+.23f*musicVolume),h*.35f,4,4,p);p.setColor(Color.WHITE);c.drawCircle(w*(.34f+.23f*musicVolume),h*.34f,7,p);p.setColor(0xff315d6d);c.drawRoundRect(w*.68f,h*.82f,w*.92f,h*.94f,8,8,p);p.setColor(Color.WHITE);c.drawText(tr("BACK"),w*.755f,h*.90f,p);p.setColor(0xffa8bdc5);p.setTextSize(Math.min(13,w*.018f));}}}
        // Crop only transparent padding; keep the source artwork's native aspect ratio.
        Rect alphaBounds(Bitmap bitmap){
            if(bitmap==null)return null;
            int w=bitmap.getWidth(),h=bitmap.getHeight(),left=w,top=h,right=-1,bottom=-1;
            for(int y=0;y<h;y++)for(int x=0;x<w;x++)if((bitmap.getPixel(x,y)>>>24)>8){
                if(x<left)left=x;if(x>right)right=x;if(y<top)top=y;if(y>bottom)bottom=y;
            }
            return right<left||bottom<top?new Rect(0,0,w,h):new Rect(left,top,right+1,bottom+1);
        }
        RectF buildingSpriteRect(Building b,Bitmap art,Rect alpha,float x,float y,float bw,float bh){
            if(art==null||alpha==null)return null;
            // The collision/placement footprint remains the ground footprint. Artwork is
            // independently fitted above it, so tall silhouettes are never squashed into a tile.
            float maxW=bw*.92f;
            float maxH=bh*(b.base()?1.32f:1.24f);
            float sourceW=Math.max(1,alpha.width()),sourceH=Math.max(1,alpha.height());
            float scale=Math.min(maxW/sourceW,maxH/sourceH);
            float drawW=sourceW*scale,drawH=sourceH*scale;
            float centerX=x+bw*.5f;
            float groundY=y+bh*.91f;
            return new RectF(centerX-drawW*.5f,groundY-drawH,centerX+drawW*.5f,groundY);
        }
        void drawMap(Canvas c){
            for(int sy=0;sy<viewRows;sy++)for(int sx=0;sx<viewCols;sx++){
                int x=camX+sx*2,y=camY+sy*2;if(x>=MW||y>=MH)continue;
                float px=originX+sx*tile,py=originY+sy*tile;
                if(!seen[y][x]){p.setColor(0xff070b0d);c.drawRect(px,py,px+tile,py+tile,p);continue;}
                int t=terrain[y][x];Rect src;
                if(t==1)src=new Rect(0,63,59,125); // broken rock ground
                else if(t==2)src=new Rect(60,0,119,62); // bare dirt
                else if(t==3)src=new Rect(0,63,59,125); // cratered debris
                else if(t==4)src=new Rect(60,0,119,62); // worn road
                else {int v=Math.floorMod(x*7+y*13,3);src=v==0?new Rect(0,0,59,62):v==1?new Rect(120,0,179,62):new Rect(60,63,119,125);}
                if(terrainAtlas!=null){c.save();c.rotate(-30f,px+tile*.5f,py+tile*.5f);c.drawBitmap(terrainAtlas,src,new RectF(px-tile*.12f,py-tile*.12f,px+tile*1.12f,py+tile*1.12f),p);c.restore();}
                else{p.setColor(t==1?0xff55534b:t==2?0xff8b795c:t==3?0xff514b45:t==4?0xff77705d:0xff59694f);c.drawRect(px,py,px+tile,py+tile,p);}
                // Surface breakup: deterministic grit, cracks and road shoulders.
                int seed=x*92821+y*68917;
                for(int k=0;k<4;k++){float gx=px+((seed>>(k*3)&15)/16f)*tile,gy=py+((seed>>(k*4+2)&15)/16f)*tile;p.setColor(t==4?0x447f7661:0x33504a3d);c.drawCircle(gx,gy,Math.max(1,tile*.025f),p);}
                if(t==1){p.setColor(0x66504c43);Path ridge=new Path();ridge.moveTo(px+tile*.08f,py+tile*.78f);ridge.lineTo(px+tile*.28f,py+tile*.18f);ridge.lineTo(px+tile*.63f,py+tile*.08f);ridge.lineTo(px+tile*.92f,py+tile*.62f);ridge.close();c.drawPath(ridge,p);p.setColor(0x887c7769);c.drawLine(px+tile*.28f,py+tile*.18f,px+tile*.63f,py+tile*.08f,p);}
                if(t==3){p.setColor(0x77403932);c.drawCircle(px+tile*.5f,py+tile*.5f,tile*.28f,p);p.setColor(0x557d7668);c.drawCircle(px+tile*.44f,py+tile*.42f,tile*.12f,p);}
                // Reuse Art of War 2's original rock and vegetation atlases as map props.
                if(rockAtlas!=null&&(t==1||t==3)){Rect rf=rockFrames[Math.floorMod(seed>>>3,rockFrames.length)];float pad=t==1?tile*.04f:tile*.18f;c.drawBitmap(rockAtlas,rf,new RectF(px+pad,py+pad,px+tile-pad,py+tile-pad),p);}
                else if(vegetationAtlas!=null&&t==0&&Math.floorMod(seed,13)==0){Rect vf=vegetationFrames[Math.floorMod(seed>>>4,vegetationFrames.length)];c.drawBitmap(vegetationAtlas,vf,new RectF(px+tile*.06f,py+tile*.02f,px+tile*.94f,py+tile*.94f),p);}
                if(!visible[y][x]){p.setColor(0x99000000);c.drawRect(px,py,px+tile,py+tile,p);}
            }
            for(Rubble r:rubble)if(!r.gone&&isVisible(r.x,r.y)){
                float x=screenX(r.x),y=screenY(r.y);
                if(rockAtlas!=null){Rect rf=rockFrames[Math.floorMod(r.x*31+r.y*17,rockFrames.length)];c.drawBitmap(rockAtlas,rf,new RectF(x+tile*.03f,y+tile*.03f,x+tile*.47f,y+tile*.47f),p);}
            }
            for(Building b:buildings){
                if(!isVisible(b.x,b.y)&&!seen[b.y][b.x])continue;
                float x=screenX(b.x),y=screenY(b.y),bw=b.w*tile/2f,bh=b.h*tile/2f;
                // Ground shadow follows the actual footprint, not the transparent sprite canvas.
                p.setColor(0x99000000);c.drawOval(x+bw*.08f,y+bh*.76f,x+bw*.92f,y+bh*1.02f,p);
                Bitmap art=b.type==Type.HQ||b.type==Type.BASE?hqSprite:b.type==Type.METAL_FACTORY?metalFactorySprite:b.type==Type.POWER_PLANT?powerPlantSprite:b.type==Type.CHEMICAL_PLANT?chemicalFactorySprite:baseSprite;
                Rect alpha=b.type==Type.HQ||b.type==Type.BASE?hqAlphaBounds:b.type==Type.METAL_FACTORY?metalFactoryAlphaBounds:b.type==Type.POWER_PLANT?powerPlantAlphaBounds:b.type==Type.CHEMICAL_PLANT?chemicalFactoryAlphaBounds:null;
                c.save();c.rotate(-30f,x+bw*.5f,y+bh*.5f);
                if(art!=null){
                    RectF dst=buildingSpriteRect(b,art,alpha,x,y,bw,bh);
                    if(dst!=null){p.setColor(Color.WHITE);p.setAlpha(255);c.drawBitmap(art,alpha,dst,p);}
                }else{p.setColor(0xff59656a);c.drawRoundRect(x+bw*.1f,y+bh*.1f,x+bw*.9f,y+bh*.85f,5,5,p);}
                c.restore();
                // Ownership pennant: green player, red enemy, no pennant for neutral sites.
                if(b.owner!=Side.NONE){float mx=x+bw*.5f,my=y+tile*.02f;p.setColor(b.owner==Side.HUMAN?0xff36df78:0xffef5148);c.drawRoundRect(mx-tile*.20f,my,mx+tile*.20f,my+tile*.15f,3,3,p);p.setColor(0xff15191a);p.setStyle(Paint.Style.STROKE);c.drawRoundRect(mx-tile*.20f,my,mx+tile*.20f,my+tile*.15f,3,3,p);p.setStyle(Paint.Style.FILL);}
                p.setColor(Color.WHITE);p.setTextSize(Math.max(12,tile*.22f));p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));
                c.drawText(b.type==Type.HQ||b.type==Type.BASE?tr("BASE"):b.type==Type.METAL_FACTORY?tr("METAL"):b.type==Type.POWER_PLANT?tr("POWER"):b.type==Type.CHEMICAL_PLANT?tr("CHEM"):tr("SITE"),x+tile*.08f,y+bh*.98f,p);p.setTypeface(Typeface.DEFAULT);
                float lx=screenX(b.lx),ly=screenY(b.ly);p.setColor(b.owner==Side.HUMAN?0xff36df78:b.owner==Side.ALIEN?0xffef5148:0xffffd66b);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2.5f);c.drawRoundRect(lx+2,ly+2,lx+tile/2f-2,ly+tile/2f-2,4,4,p);p.setStyle(Paint.Style.FILL);p.setStrokeWidth(1);
                if(b.progress>0){p.setColor(0xff111111);c.drawRect(lx,ly-7,lx+tile*.5f,ly-2,p);p.setColor(b.capSide==Side.HUMAN.ordinal()?0xff36df78:0xffef5148);c.drawRect(lx,ly-7,lx+tile*.5f*b.progress/(float)captureDurationTicks(b),ly-2,p);}
            }
            for(Unit u:units){
                if(u.owner==Side.ALIEN&&!isVisible(u.x,u.y))continue;
                float x=screenX((int)u.x),y=screenY((int)u.y);
                if(wastelandSheet!=null&&unitFrames[u.type==Type.SCAV?5:1]!=null)c.drawBitmap(wastelandSheet,unitFrames[u.type==Type.SCAV?5:1],new Rect((int)x,(int)y,(int)(x+tile*.5f),(int)(y+tile*.5f)),p);
                else{p.setColor(u.owner==Side.HUMAN?0xff6fc5e0:0xffef7967);c.drawCircle(x+tile*.25f,y+tile*.25f,tile*.20f,p);}
                p.setColor(Color.BLACK);c.drawRect(x+tile*.04f,y+tile*.02f,x+tile*.46f,y+tile*.10f,p);p.setColor(0xff8bdf99);c.drawRect(x+tile*.04f,y+tile*.02f,x+tile*.04f+tile*.42f*u.hp/u.max,y+tile*.10f,p);
                if(selectedGroup.contains(u.id)||u.id==selected){p.setColor(0xffffdf62);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2);Path cell=new Path();cell.moveTo(x+tile*.25f,y+tile*.02f);cell.lineTo(x+tile*.49f,y+tile*.25f);cell.lineTo(x+tile*.25f,y+tile*.49f);cell.lineTo(x+tile*.01f,y+tile*.25f);cell.close();c.drawPath(cell,p);p.setColor(0x88ffe36b);p.setStrokeWidth(1);c.drawLine(x+tile*.25f,y+tile*.02f,x+tile*.25f,y+tile*.49f,p);c.drawLine(x+tile*.01f,y+tile*.25f,x+tile*.49f,y+tile*.25f,p);p.setStyle(Paint.Style.FILL);p.setStrokeWidth(1);}
            }
        }
        float screenX(int x){return originX+(x-camX)*tile/2f;}float screenY(int y){return originY+(y-camY)*tile/2f;}
        void drawMinimap(Canvas c){float w=getWidth(),x=w-142,y=66,mw=132,mh=94;p.setColor(0xdd071015);c.drawRoundRect(x-4,y-4,x+mw+4,y+mh+4,7,7,p);for(int yy=0;yy<mh;yy+=2)for(int xx=0;xx<mw;xx+=2){int gx=Math.min(MW-1,(int)(xx*MW/mw)),gy=Math.min(MH-1,(int)(yy*MH/mh));int col=terrain[gy][gx]==1?0xff625f54:terrain[gy][gx]==3?0xff514a43:terrain[gy][gx]==4?0xff9b8b6c:0xff777b63;p.setColor(col);c.drawRect(x+xx,y+yy,x+xx+2,y+yy+2,p);}for(Building b:buildings){p.setColor(b.owner==Side.HUMAN?0xff36df78:b.owner==Side.ALIEN?0xffef5148:0xffffd36a);float bx=x+b.x*mw/MW,by=y+b.y*mh/MH;c.drawRect(bx,by,bx+Math.max(2,b.w*mw/MW),by+Math.max(2,b.h*mh/MH),p);}for(Unit u:units){if(u.owner==Side.ALIEN&&!seen[(int)u.y][(int)u.x])continue;p.setColor(u.owner==Side.HUMAN?0xff75dfff:0xffff756c);c.drawCircle(x+(float)u.x*mw/MW,y+(float)u.y*mh/MH,2.2f,p);}p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.5f);p.setColor(Color.WHITE);c.drawRect(x+camX*mw/MW,y+camY*mh/MH,x+(camX+viewCols*2)*mw/MW,y+(camY+viewRows*2)*mh/MH,p);p.setStyle(Paint.Style.FILL);p.setColor(0xffdce8e9);p.setTextSize(10);c.drawText("TACTICAL MAP",x+4,y+mh+12,p);}
        void moveCameraToMinimap(float x,float y){float mx=getWidth()-142,my=66;float nx=Math.max(0,Math.min(1,(x-mx)/132f)),ny=Math.max(0,Math.min(1,(y-my)/94f));camX=Math.max(0,Math.min(MW-viewCols*2,(int)(nx*MW-viewCols)));camY=Math.max(0,Math.min(MH-viewRows*2,(int)(ny*MH-viewRows)));}
        void drawHud(Canvas c){
            float w=getWidth();if(aow2UiFrame!=null){p.setAlpha(245);c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(0,0,w,58),p);p.setAlpha(255);}else{p.setColor(0xee17252b);c.drawRect(0,0,w,58,p);}
            p.setColor(0xff30444b);c.drawRect(0,57,w,60,p);p.setColor(Color.WHITE);p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));p.setTextSize(19);
            c.drawText(tr("METAL")+": "+human.metal+"   "+tr("ENERGY")+": "+human.energy+"   "+tr("CHEMICALS")+": "+human.chemicals+"   "+tr("ARMY")+": "+army(Side.HUMAN)+"/"+MAX_ARMY,14,24,p);
            p.setTextSize(15);c.drawText(tr("ROBOT BASE")+": "+(humanHQ.owner==Side.HUMAN?tr("ONLINE"):tr("CAPTURED"))+"   "+tr("INDUSTRY")+": "+(int)buildings.stream().filter(b->b.owner==Side.HUMAN&&(b.type==Type.METAL_FACTORY||b.type==Type.POWER_PLANT||b.type==Type.CHEMICAL_PLANT)).count(),14,47,p);
            p.setColor(0xffffd58a);p.setTextSize(14);c.drawText(messageTicks>0?message:tr("Select a unit • tap ground to move • drag to pan"),w*.52f,24,p);p.setTypeface(Typeface.DEFAULT);
        }
        void button(Canvas c,float x,float y,float w,float h,String text,boolean active){
            if(aow2UiFrame!=null){p.setAlpha(active?255:205);c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(x,y,x+w,y+h),p);p.setAlpha(255);}else{p.setColor(active?0xff315565:0xff263b43);c.drawRoundRect(x,y,x+w,y+h,10,10,p);}
            p.setColor(Color.WHITE);p.setTextSize(Math.max(15,h*.30f));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));
            int idx=Math.max(0,Math.min(6,Arrays.asList("BASE","INFO","MENU","RESET").indexOf(text)));
            if(aow2UiIcons!=null)c.drawBitmap(aow2UiIcons,new Rect(idx*16,0,idx*16+15,16),new RectF(x+7,y+h*.22f,x+h*.66f,y+h*.78f),p);
            c.drawText(tr(text),x+Math.min(38,w*.34f),y+h*.62f,p);p.setTypeface(Typeface.DEFAULT);
        }
        void drawControls(Canvas c){
            float w=getWidth(),h=getHeight(),bw=Math.min(compactHud?122:140,w*.13f),bh=compactHud?52:60,gap=8,by=h-bh-14;String[] labels={"BASE","INFO","MENU","RESET"};
            for(int i=0;i<labels.length;i++){float bx=joystickRight?18+i*(bw+gap):w-(labels.length-i)*(bw+gap);button(c,bx,by,bw,bh,labels[i],i==0?factoryMenu:true);}
            float r=compactHud?48:56,cx=joystickRight?w-r-14:r+14,cy=h-r-14;p.setColor(0x88506d78);c.drawCircle(cx,cy,r,p);p.setColor(0xffd2e3e8);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);c.drawCircle(cx,cy,r,p);p.setStyle(Paint.Style.FILL);p.setStrokeWidth(1);p.setColor(0xff8eb8c6);c.drawCircle(cx+joyDX*r*.55f,cy+joyDY*r*.55f,r*.38f,p);
        }
        int buttonAt(float x,float y){
            float w=getWidth(),h=getHeight(),bw=Math.min(compactHud?122:140,w*.13f),bh=compactHud?52:60,gap=8,by=h-bh-14;if(y<by-8||y>by+bh+8)return -1;
            for(int i=0;i<4;i++){float bx=joystickRight?18+i*(bw+gap):w-(4-i)*(bw+gap);if(x>=bx&&x<=bx+bw)return i;}return -1;
        }
        void doButton(int i){switch(i){case 0:factoryMenu=true;break;case 1:factoryMenu=false;say("Wasteland industry: capture metal, power and chemical plants.");break;case 2:paused=true;settings=false;factoryMenu=false;break;case 3:newGame();break;}}
        void drawCommandPanel(Canvas c){
            float w=getWidth(),h=getHeight(),l=w*.29f,r=w*.71f,t=h*.20f,b=h*.78f;
            p.setColor(0xc900080d);c.drawRect(0,64,w,h-76,p);
            if(aow2UiFrame!=null){p.setAlpha(255);c.drawBitmap(aow2UiFrame,new Rect(0,0,132,30),new RectF(l,t,r,b),p);}else{p.setColor(0xff263b43);c.drawRoundRect(l,t,r,b,14,14,p);}
            p.setColor(0xff9bd5e4);p.setTypeface(Typeface.create("sans-serif-condensed",Typeface.BOLD));p.setTextSize(24);c.drawText(factoryMenu?tr("BASE ASSEMBLY SHOP"):tr("INDUSTRY"),l+24,t+38,p);
            String[] rows=factoryMenu?new String[]{tr("CHASSIS: ")+tr(new String[]{"LIGHT","STANDARD","HEAVY"}[assemblyChassis]),tr("WEAPON: ")+tr(new String[]{"AUTOCANNON","HEAVY CANNON","ROCKET"}[assemblyWeapon]),tr("ELECTRONICS: ")+tr(new String[]{"BASIC AI","TARGETING AI","ADVANCED AI"}[assemblyElectronics]),tr("ASSEMBLE ROBOT"),tr("CLOSE")}:new String[]{tr("CLOSE")};
            p.setTextSize(18);for(int i=0;i<rows.length;i++){float yy=t+62+i*48;p.setColor(0xff29434d);c.drawRoundRect(l+16,yy,r-16,yy+40,8,8,p);p.setColor(Color.WHITE);c.drawText(rows[i],l+30,yy+27,p);}
            p.setTypeface(Typeface.DEFAULT);
        }
        void handleCommandPanelTouch(float x,float y){
            float w=getWidth(),h=getHeight(),l=w*.29f,r=w*.71f,t=h*.20f;
            if(x<l||x>r||y<t+52){factoryMenu=false;return;}
            int row=(int)((y-(t+62))/48f);if(factoryMenu){if(row==0)assemblyChassis=(assemblyChassis+1)%3;else if(row==1)assemblyWeapon=(assemblyWeapon+1)%3;else if(row==2)assemblyElectronics=(assemblyElectronics+1)%3;else if(row==3)queueTank();else if(row==4)factoryMenu=false;invalidate();}else factoryMenu=false;
        }
        @Override public boolean onTouchEvent(android.view.MotionEvent e){float x=e.getX(),y=e.getY();int a=e.getActionMasked();if(a==MotionEvent.ACTION_DOWN){downX=lastX=x;downY=lastY=y;downAt=System.currentTimeMillis();mapTouch=x>getWidth()-154&&x<getWidth()-4&&y>58&&y<174;if(settings){handleSettingsTouch(x,y);invalidate();return true;}if(factoryMenu){handleCommandPanelTouch(x,y);invalidate();return true;}if(paused){if(isResumeHit(x,y)){paused=false;invalidate();return true;}if(isSettingsHit(x,y)){settings=true;invalidate();return true;}if(isRestartHit(x,y)){newGame();invalidate();return true;}return true;}int b=buttonAt(x,y);if(intro){if(isCampaignStartHit(x,y)){intro=false;((MainActivity)getContext()).playMusic("music/05_ashen_corridor_strategy.mp3");say("MISSION 01: Secure both factories and abandoned bases. Protect your HQ.");}invalidate();return true;}if(won||lost){newGame();invalidate();return true;}if(b>=0){touchMode=10+b;return true;}if((!joystickRight&&x<150)||(joystickRight&&x>getWidth()-150)){if(y>getHeight()-145){joystick=true;joyX=x;joyY=y;updateJoy(x,y);return true;}}touchMode=1;return true;}
            if(a==MotionEvent.ACTION_POINTER_DOWN){if((!joystickRight&&x<150)||(joystickRight&&x>getWidth()-150)){if(y>getHeight()-145){joystick=true;updateJoy(x,y);}}return true;}
            if(a==MotionEvent.ACTION_MOVE){if(joystick){updateJoy(x,y);if(!paused)joystickOrder(joyDX,joyDY);}else if(touchMode==1&&mapTouch){moveCameraToMinimap(x,y);}else if(touchMode==1&&Math.hypot(x-downX,y-downY)>8){float dx=lastX-x,dy=lastY-y;camX=Math.max(0,Math.min(MW-viewCols*2,camX+Math.round(dx/(tile/2f))));camY=Math.max(0,Math.min(MH-viewRows*2,camY+Math.round(dy/(tile/2f))));}lastX=x;lastY=y;invalidate();return true;}
            if(a==MotionEvent.ACTION_UP||a==MotionEvent.ACTION_POINTER_UP){if(touchMode>=10){doButton(touchMode-10);}else if(!joystick&&touchMode==1&&!paused){if(mapTouch){moveCameraToMinimap(x,y);}else if(Math.hypot(x-downX,y-downY)<=8){int gx=camX+(int)((x-originX)/(tile/2)),gy=camY+(int)((y-originY)/(tile/2));if(gx>=0&&gy>=0&&gx<MW&&gy<MH&&y>=originY&&y<getHeight()-100){boolean own=false;for(Unit u:units)if(u.owner==Side.HUMAN&&Math.hypot(u.x-(gx+.5),u.y-(gy+.5))<1.25){select(gx,gy);own=true;break;}if(!own){if(selected>=0)moveSelected(gx,gy);else select(gx,gy);}}}}joystick=false;joyDX=joyDY=0;touchMode=0;mapTouch=false;invalidate();return true;}return true;}
        boolean isResumeHit(float x,float y){return x>=getWidth()*.36f&&x<=getWidth()*.64f&&y>=getHeight()*.55f&&y<=getHeight()*.72f;}
        boolean isCampaignStartHit(float x,float y){return x>=getWidth()*.08f&&x<=getWidth()*.48f&&y>=getHeight()*.63f&&y<=getHeight()*.82f;}
        void updateJoy(float x,float y){float r=compactHud?48:56,cx=joystickRight?getWidth()-r-14:r+14,cy=getHeight()-r-14,dx=x-cx,dy=y-cy,d=(float)Math.hypot(dx,dy);if(d>r){dx*=r/d;dy*=r/d;}joyDX=dx/r;joyDY=dy/r;}
        boolean isSettingsHit(float x,float y){return x>=getWidth()*.35f&&x<=getWidth()*.65f&&y>=getHeight()*.36f&&y<=getHeight()*.49f;}
        boolean isRestartHit(float x,float y){return x>=getWidth()*.35f&&x<=getWidth()*.65f&&y>=getHeight()*.69f&&y<=getHeight()*.82f;}
        void handleSettingsTouch(float x,float y){float h=getHeight(),w=getWidth();if(y>h*.32f&&y<h*.39f){musicVolume=Math.max(0,Math.min(1,(x-w*.10f)/(w*.48f)));getContext().getSharedPreferences("wreckline_settings",0).edit().putFloat("music_volume",musicVolume).apply();if(((MainActivity)getContext()).musicPlayer!=null)((MainActivity)getContext()).musicPlayer.setVolume(musicVolume,musicVolume);}else if(y>h*.40f&&y<h*.49f){musicOn=!musicOn;((MainActivity)getContext()).musicEnabled=musicOn;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("music",musicOn).apply();if(!musicOn)((MainActivity)getContext()).stopMusic();else ((MainActivity)getContext()).playMusic("music/05_ashen_corridor_strategy.mp3");}else if(y>h*.50f&&y<h*.61f){joystickRight=!joystickRight;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("joystick_right",joystickRight).apply();}else if(y>h*.62f&&y<h*.71f){compactHud=!compactHud;getContext().getSharedPreferences("wreckline_settings",0).edit().putBoolean("compact_hud_v2",compactHud).apply();}else if(y>h*.72f&&y<h*.82f){russian=!russian;getContext().getSharedPreferences("wreckline_settings",0).edit().putString("language",russian?"ru":"en").apply();}else if(y>h*.84f){settings=false;paused=true;}}
    }
}