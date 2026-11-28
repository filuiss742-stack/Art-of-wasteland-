package com.wasteland.mobile;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.graphics.*;
import java.util.*;
import java.io.IOException;

public final class MainActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setSystemUiVisibility(5894 | 1024 | 512 | 4096);
        setContentView(new Battlefield(this));
    }

    static final class Battlefield extends View {
        final Paint p = new Paint(3);
        final Map<String, Bitmap> textures = new HashMap<>();
        final ArrayList<Unit> units = new ArrayList<>();
        final ArrayList<Building> buildings = new ArrayList<>();
        final HashSet<Integer> selected = new HashSet<>();
        final float density;
        float camX=0, camY=0, zoom=1f, downX, downY, lastX, lastY, pinchDist;
        long frameAt=System.currentTimeMillis();
        boolean dragging=false, marquee=false, moved=false;
        float boxX, boxY, boxW, boxH;
        int metal=180, energy=120, chemicals=90;
        long lastTick=System.currentTimeMillis();
        String status="Выберите робота";
        String mode="SELECT";
        int nextUnit=4;
        final RectF[] buttons=new RectF[5];
        final String[] labels={"МАРШ","ЗАХВАТ","ДЕРЖАТЬ","СТОП","БАЗА"};

        Battlefield(Activity a) {
            super(a); density=getResources().getDisplayMetrics().density;
            // drawHud() calls set()/contains() on each button during the very first frame.
            // Allocate every RectF before the View can be drawn or receive touch events.
            for (int i=0; i<buttons.length; i++) buttons[i]=new RectF();
            setLayerType(View.LAYER_TYPE_SOFTWARE,null);
            loadTextures();
            units.add(new Unit(0,180,220)); units.add(new Unit(1,225,250)); units.add(new Unit(2,165,285));
            buildings.add(new Building("БАЗА",560,300,0,0));
            buildings.add(new Building("МЕТАЛЛ",820,190,-1,1));
            buildings.add(new Building("ЭНЕРГИЯ",930,440,-1,2));
            buildings.add(new Building("ХИМИЯ",620,590,-1,3));
            buildings.add(new Building("БАЗА ВРАГА",1230,430,1,0));
        }

        float dp(float v){return v*density;}
        protected void onDraw(Canvas c) {
            super.onDraw(c); long now=System.currentTimeMillis(); updateSimulation(now);
            if(now-lastTick>=1000){lastTick=now; for(Building b:buildings) if(b.owner==0){if(b.type==1)metal++;if(b.type==2)energy++;if(b.type==3)chemicals++;} invalidate();}
            c.save(); c.scale(zoom,zoom); c.translate(-camX,-camY);
            drawMap(c); for(Building b:buildings) drawBuilding(c,b); for(Unit u:units) drawUnit(c,u);
            if(marquee){p.setColor(0x5539B9FF);p.setStyle(Paint.Style.FILL);c.drawRect(boxX,boxY,boxX+boxW,boxY+boxH,p);p.setColor(0xff55caff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2);c.drawRect(boxX,boxY,boxX+boxW,boxY+boxH,p);p.setStyle(Paint.Style.FILL);}
            c.restore(); drawHud(c); postInvalidateDelayed(33);
        }
        void updateSimulation(long now){
            float dt=Math.min(.08f,(now-frameAt)/1000f); frameAt=now;
            for(Unit u:units){
                float dx=u.tx-u.x,dy=u.ty-u.y,dist=(float)Math.hypot(dx,dy);
                if(dist>3){float step=Math.min(dist,95f*dt);u.x+=dx/dist*step;u.y+=dy/dist*step;}
                else if("ЗАХВАТ".equals(u.order)){
                    Building target=buildingAt(u.tx,u.ty);
                    if(target!=null && target.owner!=0){target.capture=Math.min(1f,target.capture+dt/30f);if(target.capture>=1f){target.owner=0;target.capture=0;u.order=null;status="Объект захвачен: "+target.name;}}
                }
            }
        }

        void loadTextures(){
            try { String[] files=getContext().getAssets().list("wasteland"); if(files!=null) loadTextureDirectory("wasteland"); }
            catch(IOException ignored) {}
        }
        void loadTextureDirectory(String path) throws IOException {
            String[] entries=getContext().getAssets().list(path);
            if(entries==null)return;
            for(String entry:entries){
                String child=path+"/"+entry;
                String[] nested=getContext().getAssets().list(child);
                if(nested!=null && nested.length>0){loadTextureDirectory(child);continue;}
                if(!entry.toLowerCase(Locale.ROOT).matches(".*\\.(png|jpe?g|webp|bmp)$"))continue;
                try(java.io.InputStream in=getContext().getAssets().open(child)){
                    Bitmap bitmap=BitmapFactory.decodeStream(in);
                    if(bitmap!=null)textures.put(entry.toLowerCase(Locale.ROOT),bitmap);
                }catch(Exception ignored){}
            }
        }
        Bitmap texture(String... hints){
            for(String hint:hints)for(Map.Entry<String,Bitmap> e:textures.entrySet())
                if(e.getKey().contains(hint))return e.getValue();
            return null;
        }
        void drawTexture(Canvas c,Bitmap bitmap,float left,float top,float right,float bottom){
            if(bitmap==null)return;
            p.setAlpha(255);p.setFilterBitmap(false);p.setDither(false);
            c.drawBitmap(bitmap,null,new RectF(left,top,right,bottom),p);
        }

        void drawMap(Canvas c){
            c.drawColor(0xff151c1b);
            Bitmap terrain=texture("desert.png","desert");
            if(terrain!=null){
                for(int y=0;y<1800;y+=128)for(int x=0;x<2200;x+=128)drawTexture(c,terrain,x,y,x+128,y+128);
            } else {
            p.setColor(0xff252f2b); for(int y=0;y<1800;y+=64)for(int x=0;x<2200;x+=64)c.drawRect(x,y,x+62,y+62,p);
            p.setColor(0xff303b34);p.setStrokeWidth(2);for(int x=0;x<2200;x+=64)c.drawLine(x,0,x,1800,p);for(int y=0;y<1800;y+=64)c.drawLine(0,y,2200,y,p);
            Random r=new Random(41);p.setColor(0xff3d463b);for(int i=0;i<90;i++){float x=r.nextInt(2100),y=r.nextInt(1700);c.drawCircle(x,y,5+r.nextInt(10),p);}
            }
        }
        void drawBuilding(Canvas c,Building b){
            float x=b.x,y=b.y;
            Bitmap sprite=b.name.contains("БАЗА")?texture("base_inside","base_left","base"):
                b.type==1?texture("factory_m","factory"):b.type==2?texture("energy","power"):
                b.type==3?texture("chemical","chem"):texture("factory_m","base_inside");
            if(sprite!=null){
                p.setColor(0x66000000);c.drawOval(x-43,y+28,x+43,y+44,p);
                drawTexture(c,sprite,x-48,y-43,x+48,y+39);
                p.setColor(0xffe4e9df);p.setTextSize(13);p.setTextAlign(Paint.Align.CENTER);c.drawText(b.name,x,y-48,p);
                if(b.capture>0){p.setColor(0xff101514);c.drawRect(x-34,y+42,x+34,y+48,p);p.setColor(0xff58d89a);c.drawRect(x-34,y+42,x-34+68*b.capture,y+48,p);}
                return;
            } p.setColor(0x66000000);c.drawOval(x-42,y+25,x+42,y+43,p);
            p.setColor(b.owner==0?0xff496b76:b.owner==1?0xff794b45:0xff62645d);
            c.drawRoundRect(x-39,y-30,x+39,y+28,7,7,p);
            p.setColor(0xffaeb7ad);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);c.drawRect(x-30,y-21,x+30,y+19,p);p.setStyle(Paint.Style.FILL);
            p.setColor(0xffd9e0d7);p.setTextSize(13);p.setTextAlign(Paint.Align.CENTER);c.drawText(b.name,x,y-39,p);
            p.setColor(b.owner==0?0xff5be09b:b.owner==1?0xffff695d:0xffd5bd6c);c.drawCircle(x+31,y-23,5,p);
            if(b.capture>0){p.setColor(0xff101514);c.drawRect(x-34,y+32,x+34,y+38,p);p.setColor(0xff58d89a);c.drawRect(x-34,y+32,x-34+68*b.capture,y+38,p);}
        }
        void drawUnit(Canvas c,Unit u){
            Bitmap sprite=u.team==0?texture("chassis_green_1","body1","chassis_green"):texture("chassis_red","body2");
            if(sprite!=null){
                p.setColor(0x77000000);c.drawOval(u.x-18,u.y+13,u.x+18,u.y+22,p);
                drawTexture(c,sprite,u.x-23,u.y-23,u.x+23,u.y+23);
                if(selected.contains(u.id)){p.setColor(0xff71e6ff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2);c.drawCircle(u.x,u.y,27,p);p.setStyle(Paint.Style.FILL);}
                if(u.order!=null){p.setColor(0xffd6e5a0);p.setTextSize(10);c.drawText(u.order,u.x,u.y-28,p);}
                return;
            }
            p.setColor(0x77000000);c.drawOval(u.x-13,u.y+12,u.x+13,u.y+20,p);
            p.setColor(u.team==0?0xff66c9df:0xffe36b5e);c.drawCircle(u.x,u.y,13,p);
            p.setColor(0xff202927);c.drawCircle(u.x,u.y,6,p);
            if(selected.contains(u.id)){p.setColor(0xff71e6ff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2);c.drawCircle(u.x,u.y,19,p);p.setStyle(Paint.Style.FILL);}
            if(u.order!=null){p.setColor(0xffd6e5a0);p.setTextSize(10);c.drawText(u.order,u.x,u.y-22,p);}
        }
        void drawHud(Canvas c){
            float h=getHeight(),w=getWidth(),top=dp(48),bottom=dp(76);
            p.setColor(0xee111918);c.drawRect(0,0,w,top,p);
            p.setColor(0xffe5ece6);p.setTextSize(dp(15));p.setTextAlign(Paint.Align.LEFT);
            c.drawText("WASTELAND  /  PHASE ONE",dp(16),dp(29),p);
            p.setTextAlign(Paint.Align.RIGHT);c.drawText("МЕТАЛЛ  "+metal+"     ЭНЕРГИЯ  "+energy+"     ХИМИКАТЫ  "+chemicals,w-dp(18),dp(29),p);
            p.setColor(0xdd111918);c.drawRect(0,h-bottom,w,h,p);
            float gap=dp(7),bw=(w-dp(24)-gap*4)/5;
            for(int i=0;i<5;i++){buttons[i].set(dp(12)+i*(bw+gap),h-bottom+dp(10),dp(12)+i*(bw+gap)+bw,h-dp(9));p.setColor(mode.equals(labels[i])?0xff3c6871:0xff293632);c.drawRoundRect(buttons[i],dp(8),dp(8),p);p.setColor(0xffedf3ed);p.setTextSize(dp(12));p.setTextAlign(Paint.Align.CENTER);c.drawText(labels[i],buttons[i].centerX(),buttons[i].centerY()+dp(4),p);}
            p.setColor(0xffd8e1da);p.setTextSize(dp(12));p.setTextAlign(Paint.Align.LEFT);c.drawText(status,dp(14),h-bottom-dp(8),p);
        }
        float wx(float x){return x/zoom+camX;} float wy(float y){return y/zoom+camY;}
        public boolean onTouchEvent(android.view.MotionEvent e){
            float x=e.getX(),y=e.getY();int action=e.getActionMasked();
            if(e.getPointerCount()==2){float dx=e.getX(0)-e.getX(1),dy=e.getY(0)-e.getY(1),d=(float)Math.hypot(dx,dy);if(action==MotionEvent.ACTION_POINTER_DOWN)pinchDist=d;else if(action==MotionEvent.ACTION_MOVE&&pinchDist>0){zoom=Math.max(.55f,Math.min(1.8f,zoom*d/pinchDist));pinchDist=d;invalidate();}return true;}
            if(action==MotionEvent.ACTION_DOWN){downX=lastX=x;downY=lastY=y;moved=false;dragging=false;marquee=false;
                if(y>getHeight()-dp(76)){for(int i=0;i<5;i++)if(buttons[i].contains(x,y)){pressButton(i);return true;}}
                return true;
            }
            if(action==MotionEvent.ACTION_MOVE){if(y<getHeight()-dp(76)&&downY<getHeight()-dp(76)){if(Math.hypot(x-downX,y-downY)>dp(10)){moved=true;marquee=true;boxX=wx(Math.min(downX,x));boxY=wy(Math.min(downY,y));boxW=Math.abs(x-downX)/zoom;boxH=Math.abs(y-downY)/zoom;}}lastX=x;lastY=y;invalidate();return true;}
            if(action==MotionEvent.ACTION_UP){
                if(y<getHeight()-dp(76)){
                    if(marquee&&moved){selected.clear();for(Unit u:units)if(u.team==0&&u.x>=boxX&&u.x<=boxX+boxW&&u.y>=boxY&&u.y<=boxY+boxH)selected.add(u.id);status="Выбрано роботов: "+selected.size();}
                    else if(!moved){float tx=wx(x),ty=wy(y);Unit hit=null;for(Unit u:units)if(Math.hypot(u.x-tx,u.y-ty)<25)hit=u;
                        if(hit!=null){selected.clear();if(hit.team==0)selected.add(hit.id);status=hit.team==0?"Робот выбран":"Вражеский робот";}
                        else {Building b=buildingAt(tx,ty);if(b!=null){status=b.name+" · "+(b.owner==0?"наш":b.owner==1?"вражеский":"нейтральный");}else if(!selected.isEmpty()){for(Unit u:units)if(selected.contains(u.id)){u.tx=tx;u.ty=ty;u.order="МАРШ";}status="Приказ: марш";}}
                    }
                }marquee=false;invalidate();return true;
            }return true;
        }
        Building buildingAt(float x,float y){for(Building b:buildings)if(Math.abs(b.x-x)<48&&Math.abs(b.y-y)<42)return b;return null;}
        void pressButton(int i){
            String m=labels[i];mode=m;
            if(i==0){status="Коснитесь карты, чтобы отдать приказ марша";}
            if(i==1){if(selected.isEmpty()){status="Сначала выберите роботов";}else{for(Unit u:units)if(selected.contains(u.id)){Building b=nearestNeutral(u.x,u.y);if(b!=null){u.tx=b.x;u.ty=b.y;u.order="ЗАХВАТ";}}status="Роботы направлены к ближайшему объекту";}}
            if(i==2){for(Unit u:units)if(selected.contains(u.id)){u.tx=u.x;u.ty=u.y;u.order="ДЕРЖАТЬ";}status="Позиция удерживается";}
            if(i==3){for(Unit u:units)if(selected.contains(u.id)){u.tx=u.x;u.ty=u.y;u.order=null;}status="Приказы отменены";}
            if(i==4){status="Терминал базы: сборка из трёх компонентов — шасси, оружие, электроника";if(metal>=30&&energy>=20&&chemicals>=15){metal-=30;energy-=20;chemicals-=15;Unit u=new Unit(nextUnit++,600,350);units.add(u);status="Робот собран: стандартное шасси / пулемёт / базовая электроника";}else status="Недостаточно ресурсов для сборки";}
            invalidate();
        }
        Building nearestNeutral(float x,float y){Building best=null;float d=Float.MAX_VALUE;for(Building b:buildings)if(b.owner==-1){float n=(b.x-x)*(b.x-x)+(b.y-y)*(b.y-y);if(n<d){d=n;best=b;}}return best;}
        static final class Unit{int id,team=0;float x,y,tx,ty;String order;Unit(int i,float x,float y){id=i;this.x=x;this.y=y;tx=x;ty=y;}}
        static final class Building{String name;float x,y,capture=0;int owner,type;Building(String n,float x,float y,int o,int t){name=n;this.x=x;this.y=y;owner=o;type=t;}}
    }
}
