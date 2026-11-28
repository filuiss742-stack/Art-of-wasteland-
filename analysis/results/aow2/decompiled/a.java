/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class a
extends Canvas
implements Runnable {
    boolean a;
    int b = 23154512;
    byte c;
    byte d;
    byte e;
    boolean f = false;
    boolean g = false;
    long h;
    long i;
    aow2 j;
    g k;
    d l;
    e m;
    f n;
    h o;
    int p = -6;
    int q = -7;
    int r = 0;
    int s = 0;
    Image[] t = new Image[3];
    Graphics[] u = new Graphics[3];
    byte v = (byte)2;
    byte w = 0;
    static byte x;
    c y;
    boolean z = true;
    boolean A = true;
    boolean B = true;
    boolean C = true;
    boolean D = true;
    boolean E = true;
    byte F = 0;
    byte[] G = new byte[2];
    byte[] H;
    short[] I;
    short[] J;
    short[] K;
    byte[][] L = new byte[128][128];
    short[][] M = new short[128][128];
    int[][][] N;
    int[][] O;
    byte[][] P = new byte[5][51];
    byte[][] Q;
    byte[] R;
    byte[][] S;
    byte T;
    byte U;
    byte[] V = new byte[7272];
    byte[][] W = new byte[7][50];
    byte[][] X = new byte[18][11];
    byte Y;
    short[][] Z = new short[2][11];
    byte aa = 0;
    byte[][] ab = new byte[5][19];
    byte[][] ac = new byte[3][25];
    byte[] ad = new byte[20000];
    int ae;
    byte af = 0;
    int ag = this.af ^ 1;
    int ah;
    String ai;
    int aj;
    int[] ak = new int[]{0, 5251341, 16704820, 16033043, 12010496};
    byte[] al = new byte[]{0, 1, 1, 1, 1};
    byte[] am = new byte[]{0, 1, 1, 2, 3};
    byte[] an = new byte[]{100, 98, 0, 0, 0};
    byte[] ao = new byte[]{5, 3, 1, 1, 1};
    InputStream ap;
    byte aq;
    byte ar;
    String[] as;
    String[][] at = new String[4][5];
    byte[] au = new byte[5];
    byte[] av = new byte[]{71, 107, 115, 50, 56, 114, 116, 55};
    int aw;
    byte[] ax = new byte[]{71, 107, 115, 50, 56, 114, 116, 55};
    boolean ay;
    byte az = (byte)-1;
    boolean aA = true;
    int aB = 0;
    byte aC = 0;
    Image[][] aD;
    byte[] aE = new byte[]{46, 46, 46};
    static String aF;
    byte[][] aG = new byte[26][];
    short[][] aH = new short[18][];
    short[][] aI;
    short[][] aJ;
    boolean aK = false;
    boolean aL = false;
    boolean aM = false;
    boolean aN;

    public a(aow2 aow22) {
        this.setFullScreenMode(true);
        this.j = aow22;
    }

    public final void a() {
        Thread thread = new Thread(this);
        thread.start();
    }

    public final void b() {
        this.a = false;
        this.j.notifyDestroyed();
    }

    private void h() {
        for (int n = 0; n < 3; n = (int)((byte)(n + 1))) {
            boolean bl = true;
            try {
                this.u[1].setColor(n != 1 ? 0xFFFFFF : 4156);
                this.u[1].fillRect(0, 0, 270, 340);
                this.u[1].drawImage(Image.createImage((String)("/l" + n)), 135, 170, 3);
            }
            catch (IOException iOException) {
                bl = false;
            }
            if (n == 0) {
                this.j.b.setCurrent((Displayable)this);
            } else if (bl) {
                this.repaint();
            }
            if (!bl) continue;
            a.a(n == 0 ? 2000L : (long)(n == 1 ? 2000 : 50));
        }
    }

    private void b(int n) {
        if (n > 98) {
            n = 98;
        }
        this.an[3] = this.an[4] = (byte)n;
        this.an[2] = this.an[4];
        for (int j = 0; j < 5; ++j) {
            this.u[1].setColor(this.ak[j]);
            this.u[1].fillRect(85 + this.al[j], 312 + this.am[j], (int)this.an[j], this.ao[j] + 0);
        }
        this.n();
    }

    private void i() {
        System.gc();
        Thread.yield();
        this.H = new byte[5500];
        this.I = new short[142];
        this.J = new short[1000];
        this.K = new short[9];
        this.ap = null;
        try {
            int n;
            int n2;
            this.ap = this.getClass().getResourceAsStream("/a");
            if (this.ap != null) {
                int n3;
                int n4;
                this.I[0] = 0;
                for (n2 = 0; n2 < 139; ++n2) {
                    n4 = this.ap.read() & 0xFF;
                    n3 = this.ap.read() & 0xFF;
                    n = (n3 << 8) + n4;
                    this.I[n2 + 1] = (short)(this.I[n2] + n);
                    if (n <= 0) continue;
                    this.ap.read(this.H, this.I[n2], n);
                }
                for (n2 = 0; n2 < 9; ++n2) {
                    n4 = this.ap.read() & 0xFF;
                    n3 = this.ap.read() & 0xFF;
                    n = (n3 << 8) + n4;
                    if (n2 < 8) {
                        this.K[n2 + 1] = (short)(this.K[n2] + n);
                    }
                    for (n4 = 0; n4 < n; ++n4) {
                        n3 = this.ap.read() & 0xFF;
                        this.J[this.K[n2] + n4] = (short)(((this.ap.read() & 0xFF) << 8) + n3);
                    }
                }
            }
            this.ap.close();
            this.ap = null;
            this.ap = this.getClass().getResourceAsStream("/d");
            if (this.ap != null) {
                for (n2 = 0; n2 < 4; ++n2) {
                    this.ap.read();
                }
                for (n2 = 139; n2 < 142; ++n2) {
                    n = 33;
                    switch (n2) {
                        case 140: {
                            n = 32;
                            break;
                        }
                        case 141: {
                            n = 95;
                        }
                    }
                    if (n2 < 141) {
                        this.I[n2 + 1] = (short)(this.I[n2] + n + 10);
                    }
                    if (n <= 0) continue;
                    this.ap.read(this.H, this.I[n2], n);
                }
            }
            this.ap.close();
            this.ap = null;
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    final void a(String string) {
        System.gc();
        Thread.yield();
        this.ap = null;
        try {
            this.ap = this.getClass().getResourceAsStream(string);
            if (this.ap != null) {
                try {
                    int n;
                    this.ae = 0;
                    while ((n = this.ap.read()) != -1) {
                        this.ad[this.ae] = (byte)n;
                        ++this.ae;
                    }
                }
                catch (Exception exception) {}
            }
            this.ap.close();
            this.ap = null;
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    final void a(int n) {
        System.gc();
        Thread.yield();
        this.ap = null;
        this.aw = 0;
        try {
            block21: {
                this.ap = this.getClass().getResourceAsStream("n");
                if (this.ap != null) {
                    try {
                        int n2;
                        int n3;
                        int n4;
                        int n5;
                        this.ar = (byte)this.j();
                        int n6 = this.j();
                        if (n == 0) {
                            this.as = new String[n6];
                        }
                        for (n5 = 0; n5 < n6; ++n5) {
                            if (n == 0) {
                                this.as[n5] = "";
                            }
                            n4 = this.j();
                            for (n3 = 0; n3 < n4; ++n3) {
                                if (n == 0) {
                                    int n7 = n5;
                                    this.as[n7] = this.as[n7] + (char)this.j();
                                    continue;
                                }
                                this.j();
                            }
                            n4 = this.j();
                            for (n3 = 0; n3 < n4; ++n3) {
                                n2 = this.j();
                                boolean bl = n == 1 && n5 == this.aq;
                                for (int j = 0; j < 4; ++j) {
                                    if (bl) {
                                        this.at[j][n2] = "";
                                    }
                                    int n8 = this.j();
                                    for (int k = 0; k < n8; ++k) {
                                        if (bl) {
                                            String[] stringArray = this.at[j];
                                            int n9 = n2;
                                            stringArray[n9] = stringArray[n9] + (char)this.j();
                                            continue;
                                        }
                                        this.j();
                                    }
                                }
                                if (bl) {
                                    this.au[n2] = (byte)this.j();
                                    continue;
                                }
                                this.j();
                            }
                        }
                        if (n != 2) break block21;
                        for (n5 = 0; n5 < n6; ++n5) {
                            n4 = n5 == this.aq ? 1 : 0;
                            n3 = (this.j() << 8) + this.j();
                            for (n2 = 0; n2 < n3; ++n2) {
                                if (n4 != 0) {
                                    int n10 = this.j();
                                    this.l.r[1][n2 + this.l.t[1][126]] = this.H[this.I[133] + n10];
                                    this.l.s[1][n2 + this.l.t[1][126]] = this.H[this.I[134] + n10];
                                    continue;
                                }
                                this.j();
                            }
                            if (n4 == 0) continue;
                            short[] sArray = this.l.t[1];
                            sArray[126] = (short)(sArray[126] + n3);
                            break;
                        }
                    }
                    catch (Exception exception) {
                        this.j.platformRequest(this.n.e());
                        this.b();
                    }
                }
            }
            this.ap.close();
            this.ap = null;
            return;
        }
        catch (Exception exception) {
            try {
                this.j.platformRequest(this.n.e());
            }
            catch (Exception exception2) {}
            this.b();
            return;
        }
    }

    private int j() {
        int n = 0;
        try {
            int n2 = this.ap.read();
            n = n2 ^ this.av[this.aw];
            this.aw = (this.aw + 1) % this.av.length;
        }
        catch (IOException iOException) {}
        return n;
    }

    private void k() {
        System.gc();
        Thread.yield();
        this.ap = null;
        this.aw = 0;
        try {
            this.ap = this.getClass().getResourceAsStream("u");
            if (this.ap != null) {
                try {
                    int n = this.l();
                    this.n.h = new String[n];
                    for (int j = 0; j < this.n.h.length; ++j) {
                        int n2 = this.l();
                        this.n.h[j] = "";
                        for (int k = 0; k < n2; ++k) {
                            int n3 = j;
                            this.n.h[n3] = this.n.h[n3] + (char)this.l();
                        }
                    }
                }
                catch (Exception exception) {}
            }
            this.ap.close();
            this.ap = null;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private int l() {
        int n = 0;
        try {
            int n2 = this.ap.read();
            n = n2 ^ this.ax[this.aw];
            this.aw = (this.aw + 1) % this.ax.length;
        }
        catch (IOException iOException) {}
        return n;
    }

    private void m() {
        this.m.b = this.k;
        this.m.c = this.l;
        this.k.b = this.m;
        this.m.d = this.o;
        this.k();
        this.n.a();
        this.o.a = this.m;
        this.aj = this.n.h();
        this.ai = this.n.l;
        if (f.g()) {
            int n = this.I[90] + 0;
            this.H[n] = (byte)(this.H[n] | 8);
        }
        for (int j = 0; j < 3; ++j) {
            this.l.a(j);
        }
    }

    public final void run() {
        try {
            for (int j = 0; j < this.av.length; ++j) {
                int n = j;
                this.av[n] = (byte)(this.av[n] ^ (byte)"6131".charAt(j % "6131".length()));
            }
            this.t[1] = Image.createImage((int)270, (int)340);
            this.u[1] = this.t[1].getGraphics();
            this.h();
            this.b(5);
            this.o();
            this.t[0] = Image.createImage((int)270, (int)340);
            this.u[0] = this.t[0].getGraphics();
            this.Q = new byte[128][128];
            this.R = new byte[90];
            this.S = new byte[7][90];
            if (this.F < 2) {
                this.N = new int[2][4][128];
            }
            this.i();
            this.b(50);
            this.m = new e(this);
            this.b(60);
            this.k = new g(this);
            this.b(70);
            this.l = new d(this);
            this.b(80);
            this.o = new h();
            this.b(90);
            this.n = new f(this.j);
            this.b(95);
            this.w = 0;
            this.s();
            this.m();
            this.m.i();
            this.b(100);
            this.aM = true;
            this.a = true;
            this.b = 0;
            while (this.a) {
                this.h = System.currentTimeMillis();
                this.u();
                this.T = this.k.e;
                this.U = this.k.f;
                this.m.a();
                switch (this.aa) {
                    case 0: {
                        this.m.f();
                        break;
                    }
                    case 1: {
                        try {
                            this.k.b();
                            this.m.a(true);
                        }
                        catch (Exception exception) {}
                        break;
                    }
                    case 2: {
                        this.m.e();
                    }
                }
                this.n();
                this.i = System.currentTimeMillis();
                if (!this.z || this.aa != 1) {
                    a.a(100L - (this.i - this.h));
                    continue;
                }
                a.a(50L - (this.i - this.h));
                this.h = System.currentTimeMillis();
                this.k.a(false);
                this.k.c();
                this.m.a(true);
                this.n();
                this.i = System.currentTimeMillis();
                a.a(50L - (this.i - this.h));
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void n() {
        this.ay = true;
        this.repaint();
        while (this.ay) {
            Thread.yield();
        }
    }

    protected final void paint(Graphics graphics) {
        if (this.z) {
            graphics.drawImage(this.t[1], -15 + this.r * 1, -10 + this.s * 1, 0);
        } else {
            graphics.drawImage(this.t[1], -15, -10, 0);
        }
        this.s = 0;
        this.r = 0;
        this.ay = false;
    }

    protected final void keyPressed(int n) {
        byte by = this.az;
        this.az = this.c(n);
        if (this.aa == 1) {
            this.m.h();
        }
        if ((this.az == 5 || this.az == 1 || this.az == 3 || this.az == 7 || this.az == 9) && this.aa == 1) {
            this.aC = this.aC == 0 ? (byte)3 : (byte)4;
        }
        if (this.az != -1) {
            this.aA = false;
            this.aB = 0;
            return;
        }
        this.az = by;
    }

    final String c() {
        this.c = (byte)(this.c + this.H[this.I[0] + 35]);
        return this.m.cb;
    }

    protected final void keyReleased(int n) {
        if (this.az != this.c(n)) {
            return;
        }
        this.aA = true;
        if (this.aB > 0 && this.az != -1 && (0xEAA & 1 << this.az) == 0) {
            this.az = (byte)-1;
        }
    }

    private byte c(int n) {
        int n2 = -1;
        if (n == this.p || n == -this.p || n == 42) {
            n2 = 10;
        } else if (n == this.q || n == -this.q || n == 35) {
            n2 = 11;
        } else {
            switch (n) {
                case 48: {
                    n2 = 0;
                    break;
                }
                case 49: {
                    n2 = 1;
                    break;
                }
                case 51: {
                    n2 = 3;
                    break;
                }
                case 55: {
                    n2 = 7;
                    break;
                }
                case 57: {
                    n2 = 9;
                }
            }
            if (n2 != -1) {
                return (byte)n2;
            }
            int n3 = this.getGameAction(n);
            if (n3 == 8 || n == 53) {
                n2 = 5;
            } else if (n3 == 1 || n == 50) {
                n2 = 2;
            } else if (n3 == 6 || n == 56) {
                n2 = 8;
            } else if (n3 == 2 || n == 52) {
                n2 = 4;
            } else if (n3 == 5 || n == 54) {
                n2 = 6;
            }
        }
        return (byte)n2;
    }

    static void a(long l) {
        if (l <= 0L) {
            l = 1L;
        }
        try {
            Thread.sleep(l);
            return;
        }
        catch (InterruptedException interruptedException) {
            return;
        }
    }

    private void o() {
        this.aD = new Image[1][];
        this.p();
        System.gc();
        a.a(10L);
        this.q();
        System.gc();
        a.a(10L);
        this.r();
    }

    private void p() {
        byte by = this.aE[0];
        this.aD[0] = new Image[by];
        int[] nArray = null;
        byte[] byArray = null;
        nArray = new int[17415];
        byArray = new byte[17415];
        byte[] byArray2 = new byte[33000];
        int n = 0;
        n = 0;
        for (int j = 0; j < 1; ++j) {
            String cfr_ignored_0 = "Load images " + aF + "\tIMG_COUNT:" + by;
            try {
                int n2;
                DataInputStream dataInputStream = new DataInputStream(this.getClass().getResourceAsStream(aF + j));
                for (int k = 0; k < by * 2 && (n2 = dataInputStream.readByte() & 0xFF) != 255; ++k) {
                    int n3;
                    int n4 = dataInputStream.readByte() & 0xFF;
                    int n5 = n2 << 16 | n4 << 8 | (n3 = dataInputStream.readByte() & 0xFF);
                    if (n5 > 0) {
                        dataInputStream.read(byArray2, 0, n5);
                    }
                    try {
                        if (n / 2 != 31 && n / 2 != 32 && n / 2 != 33 && n / 2 != 34 && n / 2 != 41 && n5 > 0) {
                            if ((n & 1) == 0) {
                                this.aD[0][n >> 1] = Image.createImage((byte[])byArray2, (int)0, (int)n5);
                            } else {
                                int n6;
                                Image image = Image.createImage((byte[])byArray2, (int)0, (int)n5);
                                int n7 = this.aD[0][n >> 1].getWidth();
                                int n8 = this.aD[0][n >> 1].getHeight();
                                image.getRGB(nArray, 0, n7, 0, 0, n7, n8);
                                for (n6 = 0; n6 < n7 * n8; ++n6) {
                                    byArray[n6] = (byte)nArray[n6];
                                }
                                this.aD[0][n >> 1].getRGB(nArray, 0, n7, 0, 0, n7, n8);
                                for (n6 = 0; n6 < n7 * n8; ++n6) {
                                    nArray[n6] = byArray[n6] << 24 | nArray[n6] & 0xFFFFFF;
                                }
                                this.aD[0][n >> 1] = null;
                                System.gc();
                                a.a(10L);
                                this.aD[0][n >> 1] = Image.createRGBImage((int[])nArray, (int)n7, (int)n8, (boolean)true);
                            }
                        }
                    }
                    catch (Exception exception) {}
                    System.gc();
                    a.a(10L);
                    Thread.yield();
                    ++n;
                }
                dataInputStream.close();
                System.gc();
                continue;
            }
            catch (Exception exception) {}
        }
    }

    private void q() {
        try {
            int n;
            int n2;
            int n3;
            DataInputStream dataInputStream = new DataInputStream(this.getClass().getResourceAsStream("/d0"));
            for (n3 = 0; n3 < 26; ++n3) {
                n2 = dataInputStream.readShort();
                this.aG[n3] = new byte[n2];
                for (n = 0; n < n2; ++n) {
                    this.aG[n3][n] = dataInputStream.readByte();
                }
            }
            for (n3 = 0; n3 < 18; ++n3) {
                n2 = dataInputStream.readShort();
                this.aH[n3] = new short[n2];
                for (n = 0; n < n2; ++n) {
                    this.aH[n3][n] = dataInputStream.readShort();
                }
            }
            dataInputStream.close();
            System.gc();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void r() {
        try {
            DataInputStream dataInputStream = new DataInputStream(this.getClass().getResourceAsStream("/ml"));
            int n = dataInputStream.readByte();
            this.aI = new short[n][];
            this.aJ = new short[n][30];
            for (int j = 0; j < n; ++j) {
                int n2;
                int n3 = dataInputStream.readShort();
                this.aI[j] = new short[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    this.aI[j][n2] = dataInputStream.readShort();
                }
                for (n2 = 0; n2 < 30; ++n2) {
                    this.aJ[j][n2] = dataInputStream.readShort();
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void hideNotify() {
        this.d();
    }

    public final void showNotify() {
        this.e();
    }

    public final void d() {
        this.aK = true;
        this.aL = true;
        if (this.aM && !this.aN) {
            this.t();
        }
        this.aN = true;
    }

    public final void e() {
        this.aK = false;
    }

    final void f() {
        this.w = (byte)2;
        this.s();
    }

    final void g() {
        this.w = 0;
        this.t();
    }

    private void s() {
        if (this.y == null || this.y.b() <= 100) {
            this.t();
            this.y = new c("/s" + x, "audio/midi");
        }
        this.y.a(this.w);
    }

    private void t() {
        if (this.y != null) {
            this.y.a();
            this.y.c();
            this.y = null;
        }
    }

    private void u() {
        a.a(10L);
        if (this.aL) {
            this.m.b();
        }
        if (this.aL) {
            while (this.aK) {
                Thread.yield();
                a.a(10L);
            }
        }
        this.aL = false;
        this.aN = false;
        if (this.w == 2 && (this.y == null || this.y != null && this.y.b() != 400)) {
            this.s();
        }
    }

    protected final void pointerPressed(int n, int n2) {
    }

    protected final void pointerReleased(int n, int n2) {
    }

    protected final void pointerDragged(int n, int n2) {
    }

    static {
        aF = "/i";
    }
}

