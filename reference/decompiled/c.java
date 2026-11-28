/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.game.GameCanvas
 *  javax.microedition.rms.RecordStore
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c
extends GameCanvas
implements Runnable {
    Wasteland a;
    private boolean ae;
    private boolean af;
    boolean a;
    boolean b;
    boolean c;
    boolean d;
    short a;
    boolean e;
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    short b;
    int h;
    long a;
    long b;
    long c;
    byte a;
    int i;
    int j;
    int k;
    boolean f;
    boolean g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    boolean q;
    private a a;
    private a b;
    private a c;
    private a d;
    private a e;
    private a f;
    byte b;
    byte c;
    byte d;
    byte[] a;
    byte[] b;
    byte[] c;
    short c;
    byte e;
    short d;
    byte f;
    boolean r;
    boolean s;
    boolean t;
    String a;
    byte g;
    byte h;
    boolean u;
    boolean v;
    boolean w;
    Graphics a;
    short e;
    short f;
    short g;
    short h;
    short i;
    short j;
    short k;
    int l;
    int m;
    int n;
    int o;
    short l;
    int p;
    int q;
    byte i;
    int r;
    int s;
    int t;
    int u;
    int v;
    int w;
    int x;
    int y;
    int z;
    int A;
    int B;
    short m;
    static short n;
    static short o;
    short p;
    byte j;
    short q;
    short r;
    byte k;
    static short s;
    short t;
    int C;
    int D;
    byte[][] a;
    byte[][] b;
    int[][] a;
    short[] a;
    short[] b;
    short[] c;
    short[] d;
    short[] e;
    short[] f;
    short u;
    int E;
    int F;
    int G;
    int H;
    byte l;
    byte m;
    byte n;
    Image[] a;
    Random a;
    short v;
    short w;
    int I;
    byte[] d;
    byte o;
    short x;
    int J;
    short y;
    byte p;
    final int[] a;
    final int[] b;
    byte q;
    byte r;
    byte s;
    byte t;
    byte u;
    byte v;
    byte w;
    byte x;
    byte y;
    final byte[] e;
    final byte[] f;
    final byte[] g;
    final byte[][] c;
    final byte[][] d;
    short[] g;
    byte[] h;
    byte[] i;
    byte[] j;
    byte[] k;
    byte[] l;
    byte[] m;
    byte[] n;
    int[] c;
    byte[] o;
    byte[] p;
    byte[] q;
    byte[] r;
    short[][] a;
    byte[][] e;
    byte[] s;
    byte[] t;
    byte[] u;
    byte[] v;
    byte[] w;
    int[] d;
    short[] h;
    byte[] x;
    short[] i;
    byte[] y;
    byte[] z;
    byte[] A;
    byte[] B;
    byte[] C;
    int[] e;
    byte[] D;
    byte[] E;
    byte[] F;
    byte[] G;
    byte[] H;
    byte[] I;
    byte[] J;
    byte[] K;
    short[] j;
    byte[] L;
    byte[] M;
    short[] k;
    byte[] N;
    byte[] O;
    short[] l;
    byte[] P;
    byte[] Q;
    byte[] R;
    byte[] S;
    byte[] T;
    byte[] U;
    byte[] V;
    short[] m;
    byte[] W;
    byte[] X;
    final String[] a;
    final short[][] b;
    final short[][] c;
    final short[][] d;
    final short[][] e;
    final short[][] f;
    final short[][] g;
    final short[][] h;
    final short[][] i;
    final short[][] j;
    final String[][] a;
    final byte[][] f;
    final byte[][] g;
    final String[] b;
    int K;
    int L;
    byte[] Y;
    byte z;
    byte A;
    byte B;
    byte C;
    byte D;
    boolean x;
    final byte[] Z;
    final byte[] aa;
    final byte[] ab;
    final byte[] ac;
    final byte[] ad;
    final byte[] ae;
    final byte[] af;
    final byte[] ag;
    final byte[] ah;
    final byte[] ai;
    final byte[] aj;
    final byte[] ak;
    final byte[] al;
    final byte[] am;
    final byte[] an;
    final byte[] ao;
    final byte[] ap;
    final byte[] aq;
    final byte[] ar;
    final byte[] as;
    final byte[] at;
    final byte[] au;
    final byte[] av;
    final short[] n;
    final short[] o;
    final short[] p;
    byte[] aw;
    final short[] q;
    final short[] r;
    final short[] s;
    final short[] t;
    final short[] u;
    final short[] v;
    short z;
    final short[] w;
    byte E;
    byte F;
    byte G;
    byte H;
    boolean y;
    byte I;
    byte J;
    byte K;
    short A;
    short B;
    final short[] x;
    final short[] y;
    final short[] z;
    final short[] A;
    final short[] B;
    final String[] c;
    final String[] d;
    final String[] e = 0;
    byte L;
    final String[] f;
    final short[] C;
    final short[] D;
    String[] g;
    static boolean z;
    boolean A;
    boolean B;
    boolean C;
    final String[] h;
    final String[] i;
    byte M;
    short C;
    byte[] ax;
    byte[] ay;
    short D;
    short E;
    short F;
    short G;
    short H;
    short I;
    short J;
    short K;
    short L;
    final short[] E;
    final short[] F;
    final short[] G;
    final short[] H;
    final short[] I;
    final short[] J;
    final short[] K;
    final short[] L;
    final short[] M;
    final short[] N;
    final short[] O;
    byte[] az;
    final short[] P;
    final short[] Q;
    short[] R;
    short[] S;
    final String[] j;
    final String[] k;
    final String[] l;
    final String[] m;
    byte[] aA;
    final short[] T;
    final short[] U;
    final byte[][] h;
    final byte[][] i;
    final byte[][] j;
    final byte[][] k;
    final byte[][] l;
    final byte[][] m;
    final byte[][] n;
    final byte[][] o;
    final byte[][] p;
    final byte[][] q = false;
    final byte[][] r;
    final byte[][] s;
    final byte[][] t;
    final byte[][] u;
    final byte[][] v;
    final byte[][] w;
    final byte[][] x;
    final byte[][] y;
    final byte[][] z;
    final byte[][] A;
    final byte[][] B;
    final byte[][] C;
    final byte[][] D;
    final byte[][] E;
    final byte[][] F;
    final byte[][] G;
    final byte[][] H;
    final byte[][] I;
    final byte[][] J;
    final byte[][] K;
    final byte[][] L;
    final byte[][] M;
    final byte[][] N;
    final byte[][] O;
    final byte[][] P;
    static final byte[] aB;
    final short[] V;
    final short[] W;
    final byte[] aC;
    final byte[] aD;
    final byte[] aE;
    final byte[] aF;
    final byte[] aG;
    final byte[] aH;
    final byte[] aI;
    final byte[] aJ;
    final byte[] aK;
    final byte[] aL;
    final short[] X;
    final byte[] aM;
    final byte[][][] a;
    final byte[][] Q;
    final byte[][] R;
    final byte[][] S;
    final byte[][] T;
    byte[][] U;
    final short[] Y;
    final byte[] aN;
    final short[] Z;
    final byte[] aO;
    final byte[] aP;
    final short[] aa;
    final byte[] aQ;
    final byte[] aR;
    long d = false;
    final String[] n;
    final short[] ab;
    final byte[] aS;
    final byte[] aT;
    final byte[] aU;
    byte N;
    byte O;
    ByteArrayOutputStream a;
    DataOutputStream a;
    DataInputStream a;
    RecordStore a;
    boolean D;
    short M;
    int M;
    int N;
    int O;
    int P;
    short N;
    short O;
    short P;
    short Q;
    short R;
    byte P;
    byte Q;
    final short[][] k;
    final byte[] aV;
    final byte[] aW;
    final byte[] aX;
    final byte[][] V;
    final byte[][] W;
    int Q;
    int R;
    int S;
    int T;
    byte[] aY;
    int U;
    int V;
    int W;
    int X;
    int Y;
    int Z;
    int aa;
    int ab;
    int ac;
    int ad;
    int ae;
    boolean E;
    byte R;
    boolean F;
    boolean G;
    byte S;
    final byte[] aZ;
    short[] ac;
    int af;
    int ag;
    int ah;
    short S;
    int ai;
    int[] f = false;
    int[] g = false;
    int[] h = false;
    int aj;
    int ak;
    int al;
    int am;
    int an;
    int ao;
    int ap;
    int aq;
    int ar;
    boolean H;
    int as;
    int at;
    int au;
    int av;
    int aw;
    boolean I;
    boolean J;
    byte T;
    byte U;
    byte V;
    boolean K;
    boolean L;
    byte W;
    byte X;
    int ax;
    int ay;
    byte Y;
    boolean M;
    byte Z;
    byte aa;
    int az;
    int aA;
    int aB;
    int aC;
    int aD;
    byte ab;
    byte ac;
    byte ad;
    byte ae;
    byte af;
    byte ag;
    byte ah;
    int aE;
    int aF;
    boolean N;
    boolean O;
    byte ai;
    byte aj;
    byte ak;
    String b;
    byte[] ba;
    int aG;
    int aH;
    int aI;
    int aJ;
    int aK;
    int aL;
    int aM;
    byte al;
    boolean P;
    boolean Q;
    boolean R;
    char a;
    int aN;
    int aO;
    int aP;
    int aQ;
    int aR;
    int aS;
    int aT;
    boolean S;
    byte am;
    byte[][] X;
    byte[][] Y;
    int[] i = false;
    int[] j = false;
    int[] k = false;
    int[] l = false;
    int[] m = false;
    int[] n = false;
    int[] o = false;
    int[] p = false;
    byte[] bb;
    boolean[] a;
    boolean[] b = 0;
    boolean[] c = 180;
    byte[] bc;
    byte an;
    byte ao;
    int aU;
    byte ap;
    int aV;
    boolean T;
    int aW;
    int aX;
    boolean U;
    int aY;
    int aZ;
    int ba;
    int bb;
    int bc;
    byte aq;
    byte ar;
    byte as;
    byte at;
    boolean V;
    boolean W;
    byte au;
    byte av;
    byte aw;
    byte ax;
    byte ay;
    int bd;
    int be;
    boolean X;
    int bf;
    int bg;
    int bh;
    int bi;
    int bj;
    int bk;
    int bl;
    int bm;
    int bn;
    int bo;
    int bp;
    int bq;
    int br;
    int bs;
    int bt;
    int bu;
    int bv;
    int bw;
    int bx;
    int by;
    boolean Y;
    byte az;
    byte aA;
    int bz;
    int bA;
    int bB;
    int bC;
    int bD;
    int bE;
    int bF;
    int bG;
    int bH;
    int bI;
    int bJ;
    int bK;
    int bL;
    int bM;
    byte aB;
    boolean Z;
    boolean aa;
    boolean ab;
    boolean ac;
    StringBuffer a = 0;
    int bN;
    int bO;
    int bP;
    int bQ;
    int bR;
    int bS;
    int bT;
    int bU;
    boolean ad;
    byte aC;
    byte aD;
    int bV;
    int bW;
    int bX;
    int bY;
    int bZ;
    int ca;
    int cb;

    final void a() {
        this.M = false;
        this.an = 0;
        this.ap = this.F[this.s];
        if (!this.M) {
            this.aU = 0;
            while (this.aU < 2) {
                if (this.X == 0) {
                    if (this.aU == 0) {
                        this.ax = this.g[this.s] - this.aW[this.P[this.s]];
                        this.ay = this.g[this.s];
                    } else {
                        this.ax = this.g[this.s] + 1;
                        this.ay = this.g[this.s] + this.aW[this.P[this.s]];
                    }
                } else if (this.aU == 0) {
                    this.ax = this.g[this.s] - this.aW[this.P[this.s]];
                    this.ay = this.ax + 1;
                } else {
                    this.ay = this.g[this.s] + this.aW[this.P[this.s]];
                    this.ax = this.ay - 1;
                }
                this.as = this.ax;
                while (this.as <= this.ay) {
                    this.at = 0;
                    while (this.at < n) {
                        this.Y = this.b[this.at][this.as];
                        if (this.as == this.g[this.s] && this.at == this.h[this.s]) {
                            this.Y = this.s[this.s];
                        }
                        this.ao = 0;
                        if (this.Y >= 45 && this.Y <= 74) {
                            if ((this.Y < 60 && this.s >= 15 || this.Y >= 60 && this.s < 15) && (this.ap == 31 || this.ap == 0)) {
                                this.ao = this.Y;
                            }
                            if (this.ao != 0) {
                                this.bc[this.an] = this.ao;
                                this.an = (byte)(this.an + 1);
                            }
                            this.Y = this.s[this.Y - 45];
                        }
                        if (this.s < 15) {
                            switch (this.Y) {
                                case -4: {
                                    if (this.ap != 11 && this.ap != 12 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -5: {
                                    if (this.ap != 11 && this.ap != 13 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -6: {
                                    if (this.ap != 11 && this.ap != 14 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -7: {
                                    if (this.ap != 11 && this.ap != 12 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -8: {
                                    if (this.ap != 11 && this.ap != 13 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -9: {
                                    if (this.ap != 11 && this.ap != 14 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -11: {
                                    if (this.ap != 11 && this.ap != 15 && this.ap != 35 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -12: {
                                    if (this.ap != 11 && this.ap != 15 && this.ap != 33 && this.ap != 36) break;
                                    this.M = true;
                                }
                            }
                        } else {
                            switch (this.Y) {
                                case -4: {
                                    if (this.ap != 11 && this.ap != 12 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -5: {
                                    if (this.ap != 11 && this.ap != 13 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -6: {
                                    if (this.ap != 11 && this.ap != 14 && this.ap != 34 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -1: {
                                    if (this.ap != 11 && this.ap != 12 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -2: {
                                    if (this.ap != 11 && this.ap != 13 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -3: {
                                    if (this.ap != 11 && this.ap != 14 && this.ap != 32 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -11: {
                                    if (this.ap != 11 && this.ap != 15 && this.ap != 35 && this.ap != 36) break;
                                    this.M = true;
                                    break;
                                }
                                case -10: {
                                    if (this.ap != 11 && this.ap != 15 && this.ap != 33 && this.ap != 36) break;
                                    this.M = true;
                                }
                            }
                        }
                        if (this.M) break;
                        ++this.at;
                    }
                    if (this.M) break;
                    ++this.as;
                }
                if (this.M) break;
                ++this.aU;
            }
        }
        if (this.M) {
            this.av = this.as;
            this.aw = this.at;
            if (this.F[this.s] >= 32 && this.F[this.s] <= 49 || this.F[this.s] >= 10 && this.F[this.s] <= 29) {
                this.aY = this.av;
                this.aZ = this.aw;
                this.h();
                this.D[this.s] = (byte)this.ba;
                if (this.ba == -1) {
                    this.M = false;
                }
            }
            return;
        }
        if (this.an > 0) {
            this.aa = (byte)(this.bc[(this.a.nextInt() & 0x3F) % this.an] - 45);
            this.c();
            if (this.Z != 0) {
                this.D[this.s] = this.aa;
                this.E[this.s] = this.Z;
                this.M = true;
                this.av = this.g[this.aa];
                this.aw = this.h[this.aa];
            }
        }
    }

    final void b() {
        this.T = true;
        this.au = 0;
        while (this.au < 15) {
            if (this.S[this.au] > 0) {
                this.aV = this.g[this.s] - this.g[this.au];
                if (this.p[this.s] == 1) {
                    if (this.p[this.s] != this.p[this.au]) {
                        if (this.aV > -9 && this.aV < 50) {
                            this.T = false;
                        }
                    } else if (this.aV > -40 && this.aV < 10) {
                        this.T = false;
                    }
                } else if (this.p[this.s] == 0) {
                    if (this.p[this.s] != this.p[this.au]) {
                        if (this.aV > -50 && this.aV < 9) {
                            this.T = false;
                        }
                    } else if (this.aV > -9 && this.aV < 40) {
                        this.T = false;
                    }
                }
                if (!this.T) {
                    return;
                }
            }
            ++this.au;
        }
    }

    final void c() {
        try {
            this.Z = 0;
            this.aA = this.g[this.s];
            this.aB = this.h[this.s];
            this.aC = this.g[this.aa];
            this.aD = this.h[this.aa];
            this.az = this.aC - this.aA;
            if (this.S[this.aa] > 0) {
                if (this.p[this.s] == 0) {
                    if (this.p[this.s] != this.p[this.aa]) {
                        if (this.az >= 0) {
                            this.Z = this.S[this.s] >= this.S[this.aa] || this.Q[this.s] - this.Q[this.aa] > 1 || this.P[this.s] - this.P[this.aa] > 1 ? (byte)4 : (byte)2;
                            if (this.P[this.s] != 2) {
                                if ((this.a.nextInt() & 0xF) % 8 == 1) {
                                    this.Z = (byte)4;
                                }
                                if ((this.a.nextInt() & 0xF) % 8 == 2) {
                                    this.Z = (byte)2;
                                }
                            }
                        } else {
                            this.Z = (byte)3;
                        }
                    }
                } else if (this.p[this.s] != this.p[this.aa]) {
                    if (this.az <= 0) {
                        this.Z = this.S[this.s] >= this.S[this.aa] || this.Q[this.s] - this.Q[this.aa] > 1 || this.P[this.s] - this.P[this.aa] > 1 ? (byte)4 : (byte)2;
                        if (this.P[this.s] != 2) {
                            if ((this.a.nextInt() & 0xF) % 8 == 1) {
                                this.Z = (byte)4;
                            }
                            if ((this.a.nextInt() & 0xF) % 8 == 2) {
                                this.Z = (byte)2;
                            }
                        }
                    } else {
                        this.Z = (byte)3;
                    }
                }
                if (this.p[this.s] == this.p[this.aa]) {
                    this.Z = (byte)3;
                }
                if (this.Z == 4 && this.K[this.aa] >= 10) {
                    this.Z = (byte)2;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void d() {
        try {
            this.N = false;
            this.ah = (byte)-1;
            switch (this.ag) {
                case 3: {
                    this.ab = 1;
                    this.ac = 0;
                    break;
                }
                case 7: {
                    this.ab = (byte)-1;
                    this.ac = 0;
                    break;
                }
                case 5: {
                    this.ab = 0;
                    this.ac = (byte)-1;
                    break;
                }
                case 1: {
                    this.ab = 0;
                    this.ac = 1;
                }
            }
            this.aE = this.g[this.s];
            this.aF = this.h[this.s];
            this.ad = 1;
            while (this.ad <= this.aW[this.P[this.s]]) {
                this.aE += this.ab;
                this.aF += this.ac;
                if (this.aF >= 0 && this.aF < n) {
                    this.ae = this.b[this.aF][this.aE];
                    this.af = this.a[this.aF][this.aE];
                    if (this.ae >= 3 && this.ae < 45) {
                        if (this.af >= 108 && this.af <= 110) {
                            this.N = true;
                        }
                        return;
                    }
                    if (this.ae >= 45 && this.ae <= 74) {
                        if (this.s < 15 && this.ae >= 60) {
                            if (this.O) {
                                if (this.K[this.ae - 45] >= 10) {
                                    this.ah = (byte)(this.ae - 45);
                                    this.N = true;
                                    return;
                                }
                            } else {
                                this.N = true;
                                return;
                            }
                        }
                        if (this.s >= 15 && this.ae < 60) {
                            if (this.O) {
                                if (this.K[this.ae - 45] >= 10) {
                                    this.ah = (byte)(this.ae - 45);
                                    this.N = true;
                                    return;
                                }
                            } else {
                                this.N = true;
                                return;
                            }
                        }
                        this.N = false;
                        return;
                    }
                } else {
                    this.N = false;
                    return;
                }
                this.ad = (byte)(this.ad + 1);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void e() {
        try {
            this.W = 0;
            do {
                this.F = false;
                this.J = false;
                this.M = false;
                this.E = false;
                this.K[this.s] = 10;
                if (this.s >= 15 && this.F[this.s] == 31 && this.J[this.s] == 0) {
                    this.J[this.s] = 1;
                }
                if (this.T == 2) {
                    this.G[this.s] = 1;
                    this.p[this.s] = this.s < 15 ? (byte)0 : 1;
                }
                this.N = false;
                this.O = false;
                this.L = false;
                this.ag = this.o[this.s];
                this.d();
                if (this.a - this.e[this.s] > this.ab[this.Q[this.s]] && this.N) {
                    this.v[this.s] = 1;
                    this.e[this.s] = this.a;
                }
                if (this.N) {
                    this.L = true;
                }
                if (this.G[this.s] < 3 || this.G[this.s] == 126) {
                    if (this.G[this.s] == 2) {
                        this.X = 1;
                    } else if (this.G[this.s] == 1 || this.G[this.s] == 126) {
                        if (this.J[this.s] != 0) {
                            this.J[this.s] = 1;
                        }
                        this.r[this.s] = 0;
                        this.q[this.s] = 0;
                        this.X = 0;
                        if (this.F[this.s] == 50 || this.G[this.s] == 126) {
                            if (this.F[this.s] != 0) {
                                this.m[this.s] = (short)(this.g[this.s] + this.V[this.s] * 10);
                            }
                            if (this.m[this.s] > this.m - 25) {
                                this.m[this.s] = (short)(this.m - 25);
                            }
                            if (this.m[this.s] < 20) {
                                this.m[this.s] = 20;
                            }
                            this.K = false;
                            do {
                                this.au = 0;
                                while (this.au < n) {
                                    this.aq = this.m[this.s];
                                    this.ar = this.au++;
                                    this.s();
                                    if (!this.H) continue;
                                    this.K = true;
                                    break;
                                }
                                if (this.K) continue;
                                if (this.m[this.s] > 0) {
                                    byte by = this.s;
                                    this.m[by] = (short)(this.m[by] - 1);
                                    continue;
                                }
                                byte by = this.s;
                                this.m[by] = (short)(this.m[by] + 1);
                            } while (!this.K);
                            this.G[this.s] = 127;
                        }
                        if (this.G[this.s] != 127) {
                            this.G[this.s] = 2;
                        }
                    }
                    if (this.s >= 15) {
                        if (this.J[this.s] == 1 && (this.F[this.s] == 31 || this.F[this.s] == 11)) {
                            this.b();
                            this.F[this.s] = this.T ? 11 : 31;
                        }
                        if (this.J[this.s] != 0) {
                            byte by = this.s;
                            this.J[by] = (byte)(this.J[by] + 1);
                            if (this.J[this.s] > 10) {
                                this.J[this.s] = 1;
                            }
                        }
                    }
                    this.M = false;
                    if (this.G[this.s] != 127) {
                        this.a();
                    }
                    if (this.M) {
                        this.G[this.s] = 3;
                        this.j[this.s] = (short)this.av;
                        this.L[this.s] = (byte)this.aw;
                        this.r[this.s] = 0;
                        this.q[this.s] = 0;
                    } else if (this.F[this.s] >= 10 && this.F[this.s] <= 49) {
                        this.t();
                    } else {
                        this.K[this.s] = 10;
                    }
                }
                if (this.G[this.s] >= 3) {
                    if (this.G[this.s] < 127) {
                        if (this.F[this.s] >= 10 && this.F[this.s] <= 29) {
                            this.g();
                        }
                        if (this.F[this.s] == 31) {
                            this.k();
                        }
                        if (this.F[this.s] >= 32 && this.F[this.s] <= 49) {
                            this.j();
                        }
                        if (this.F[this.s] == 0) {
                            if (this.M) {
                                this.m[this.s] = this.g[this.s];
                                this.G[this.s] = 100;
                            }
                            if (this.G[this.s] >= 100 && this.G[this.s] <= 114) {
                                this.k();
                            } else if (this.G[this.s] == 91 || this.G[this.s] == 90) {
                                this.f();
                            }
                        }
                    }
                    if (this.G[this.s] >= 127) {
                        if (this.m[this.s] == this.g[this.s]) {
                            this.G[this.s] = 1;
                            this.J = true;
                            if (this.F[this.s] == 50) {
                                this.F[this.s] = 0;
                            }
                        } else {
                            this.V = this.p[this.s];
                            this.p[this.s] = this.m[this.s] - this.g[this.s] >= 0 ? (byte)0 : 1;
                            this.t();
                            this.p[this.s] = this.V;
                            this.V[this.s] = (byte)((this.m[this.s] - this.g[this.s]) / 10);
                        }
                    }
                }
                if (this.K[this.s] == 2 && (this.q[this.s] == 0 || this.r[this.s] >= this.q[this.s])) {
                    this.q[this.s] = 0;
                    this.r[this.s] = 0;
                    this.K[this.s] = 10;
                    if ((this.a.nextInt() & 0xF) % 4 == 1) {
                        this.G[this.s] = 1;
                    }
                }
                if (this.W >= 4) {
                    if ((this.a.nextInt() & 0xF) % 2 == 1) {
                        this.K[this.s] = 10;
                        break;
                    }
                    this.K[this.s] = 10;
                    this.G[this.s] = 126;
                    if (this.p[this.s] == 0) {
                        this.V[this.s] = 1;
                        break;
                    }
                    this.V[this.s] = -1;
                    break;
                }
                this.W = (byte)(this.W + 1);
            } while (this.J);
            this.T = 0;
            this.W[this.s] = 0;
            if (this.v[this.s] == 1) {
                this.z[this.s] = this.o[this.s];
                this.h[this.s] = this.g[this.s];
                this.x[this.s] = this.h[this.s];
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void f() {
        try {
            if (this.G[this.s] == 91) {
                this.aW = this.g[this.s];
                this.U = false;
                this.aX = this.h[this.s] + 1;
                while (this.aX < n) {
                    this.aq = this.aW;
                    this.ar = this.aX;
                    this.s();
                    if (this.H) {
                        this.U = true;
                    }
                    ++this.aX;
                }
            }
            if (this.U && this.h[this.s] < n - 1) {
                this.aq = this.g[this.s];
                this.ar = this.h[this.s] + 1;
                this.s();
                if (this.H) {
                    this.q[this.s] = 1;
                    this.r[this.s] = 0;
                    this.a[this.s][0] = (short)this.aq;
                    this.e[this.s][0] = (byte)this.ar;
                    this.K[this.s] = 2;
                } else {
                    this.K[this.s] = 10;
                }
            } else {
                this.F[this.s] = 0;
                this.G[this.s] = 1;
                this.K[this.s] = 10;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void g() {
        try {
            if (this.D[this.s] != -1 && this.aa[this.D[this.s]] > 0) {
                if (this.G[this.s] == 3 || this.G[this.s] == 11) {
                    if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                        if (this.G[this.s] != 12) {
                            this.K[this.s] = this.s < 15 ? 1 : 7;
                        }
                        this.G[this.s] = 12;
                    }
                    if (this.G[this.s] == 3 || this.G[this.s] == 11) {
                        this.U = this.b[this.L[this.s]][this.j[this.s]];
                        if (this.U >= 45 && this.U <= 74) {
                            if (this.K[this.U - 45] >= 10 || this.q == this.U - 45) {
                                this.K[this.s] = 10;
                                this.G[this.s] = 126;
                                this.V[this.s] = this.p[this.s] == 0 ? 1 : -1;
                            }
                        } else {
                            this.F = true;
                            this.t();
                        }
                        if (this.E && this.G[this.s] == 3) {
                            this.G[this.s] = 11;
                        }
                    }
                }
                if (this.G[this.s] == 12) {
                    if (this.W[this.s] == 0) {
                        if (this.K[this.s] != 1 && this.K[this.s] != 7) {
                            this.K[this.s] = 13;
                        }
                    } else {
                        this.K[this.s] = this.o[this.s] == this.W[this.s] || this.L ? 13 : this.W[this.s];
                    }
                }
            } else {
                this.G[this.s] = 1;
                this.K[this.s] = 10;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void h() {
        try {
            this.ba = -1;
            this.bb = this.a[this.aZ - 2][this.aY];
            this.ba = this.bb < 0 ? this.bb * -1 : -1;
            return;
        }
        catch (Exception exception) {
            this.ba = -1;
            return;
        }
    }

    final void i() {
        this.bc = 0;
        while (this.bc < 100) {
            if (this.aP[this.bc] >= -9 && this.aP[this.bc] <= -1) {
                if (this.aa[this.bc] > 0 && this.aa[this.bc] < 500) {
                    int n = this.bc;
                    this.aa[n] = (short)(this.aa[n] + 10);
                }
            } else if (this.aa[this.bc] > 0 && this.aa[this.bc] < 1500) {
                int n = this.bc;
                this.aa[n] = (short)(this.aa[n] + 10);
            }
            ++this.bc;
        }
    }

    final void j() {
        try {
            this.ar = 0;
            this.aq = this.D[this.s];
            this.V = true;
            if (this.G[this.s] == 3) {
                this.G[this.s] = 115;
            }
            if (this.aq != -1 && this.aa[this.aq] > 0) {
                this.W = false;
                this.at = this.aP[this.aq];
                if (this.s < 15) {
                    if (this.at == -1 || this.at == -2 || this.at == -3 || this.at == -10) {
                        this.W = true;
                    }
                } else if (this.at == -7 || this.at == -8 || this.at == -9 || this.at == -12) {
                    this.W = true;
                }
                if (!this.W) {
                    do {
                        this.V = true;
                        if (this.G[this.s] == 115) {
                            switch (this.aP[this.aq]) {
                                case -7: 
                                case -4: 
                                case -1: {
                                    this.aA = 1;
                                    break;
                                }
                                case -8: 
                                case -5: 
                                case -2: {
                                    this.aA = (byte)2;
                                    break;
                                }
                                case -9: 
                                case -6: 
                                case -3: {
                                    this.aA = (byte)3;
                                    break;
                                }
                                case -12: 
                                case -11: 
                                case -10: {
                                    this.aA = 0;
                                }
                            }
                            this.bi = this.g[this.s];
                            this.bj = this.h[this.s];
                            this.bk = this.Z[this.aq];
                            this.bl = this.aO[this.aq];
                            this.n();
                            if (this.Y) {
                                this.G[this.s] = 116;
                            } else if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                this.K[this.s] = 10;
                            } else {
                                this.K[this.s] = 10;
                                this.G[this.s] = 126;
                                this.V[this.s] = this.p[this.s] == 0 ? 2 : -2;
                            }
                        }
                        if (this.G[this.s] == 116) {
                            this.as = this.b[this.L[this.s]][this.j[this.s]];
                            if (this.as >= 45 && this.as <= 74 && this.K[this.as - 45] >= 10) {
                                this.G[this.s] = 115;
                                this.V = false;
                            }
                            if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 117;
                            } else {
                                this.F = true;
                                this.t();
                            }
                        }
                        if (this.G[this.s] == 117) {
                            this.K[this.s] = 11;
                            if (this.W[this.s] != 0 && this.o[this.s] != this.W[this.s]) {
                                this.K[this.s] = this.W[this.s];
                            } else {
                                this.bh = 0;
                                if (!this.L) {
                                    this.l();
                                }
                                if (this.K[this.s] == 11) {
                                    this.bE = this.g[this.s];
                                    this.bF = this.h[this.s];
                                    this.bG = this.k[this.s];
                                    this.bH = this.N[this.s];
                                    this.q();
                                    if (this.aa) {
                                        if ((this.a.nextInt() & 0xF) % 3 != 1) {
                                            this.G[this.s] = 115;
                                            this.V = false;
                                        } else {
                                            this.K[this.s] = 10;
                                        }
                                    } else if (this.a - this.e[this.s] >= this.ab[this.Q[this.s]]) {
                                        this.p();
                                        if (this.Z) {
                                            this.v[this.s] = 1;
                                            if (this.Q[this.s] == 0) {
                                                this.K[this.s] = 12;
                                            }
                                            this.e[this.s] = this.a;
                                        }
                                    }
                                }
                            }
                        }
                        if (this.ar >= 4) {
                            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ \u041c\u0415\u0413\u0410\u0417\u0410\u0412\u0418\u0421\u041e\u041d DestroyBuilding" + this.s + "+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
                            this.K[this.s] = 10;
                            if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                this.G[this.s] = 1;
                                this.J = true;
                            }
                            break;
                        }
                        this.ar = (byte)(this.ar + 1);
                    } while (!this.V);
                } else {
                    this.K[this.s] = 10;
                    this.G[this.s] = 1;
                }
            } else {
                this.K[this.s] = 10;
                this.G[this.s] = 1;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void k() {
        try {
            this.ay = 0;
            this.au = this.D[this.s];
            this.X = true;
            if (this.G[this.s] == 3) {
                this.G[this.s] = 100;
                this.H[this.s] = 0;
            }
            if (this.au > 74) {
                this.au = 0;
                this.G[this.s] = 1;
                return;
            }
            if (this.q == this.au && this.H[this.s] == 0) {
                this.H[this.s] = 1;
                this.G[this.s] = 100;
            } else if (this.q != this.au && this.H[this.s] == 1) {
                this.H[this.s] = 0;
                this.G[this.s] = 100;
            }
            if (this.g[this.au] >= this.g[this.s] - this.aW[this.P[this.s]] && this.g[this.au] <= this.g[this.s] + this.aW[this.P[this.s]] && this.S[this.au] > 0) {
                do {
                    if (this.G[this.s] == 100) {
                        this.aa = this.au;
                        this.c();
                        this.E[this.s] = this.Z;
                        this.r[this.s] = 0;
                        this.q[this.s] = 0;
                        if (this.E[this.s] == 4) {
                            this.aq = this.g[this.s];
                            this.ar = this.h[this.au];
                            this.s();
                            if (this.H) {
                                this.bE = this.aq;
                                this.bF = this.ar;
                                this.bG = this.g[this.au];
                                this.bH = this.h[this.au];
                                this.p();
                                if (this.Z) {
                                    this.j[this.s] = (short)this.aq;
                                    this.L[this.s] = (byte)this.ar;
                                    this.k[this.s] = this.g[this.au];
                                    this.N[this.s] = this.h[this.au];
                                    this.G[this.s] = 102;
                                }
                            }
                            if (this.G[this.s] == 100) {
                                this.E[this.s] = 2;
                            }
                        }
                        if (this.E[this.s] == 2) {
                            if (this.G[this.au] >= 100) {
                                this.bE = this.g[this.s];
                                this.bF = this.h[this.s];
                                this.bG = this.g[this.au];
                                this.bH = this.h[this.au];
                                if (this.bE == this.bG || this.bF == this.bH) {
                                    this.p();
                                    if (this.Z) {
                                        this.j[this.s] = this.g[this.s];
                                        this.L[this.s] = this.h[this.s];
                                        this.k[this.s] = this.g[this.au];
                                        this.N[this.s] = this.h[this.au];
                                        this.G[this.s] = 109;
                                    }
                                }
                            }
                            if (this.G[this.s] == 100) {
                                if (this.K[this.au] == 2) {
                                    this.k[this.s] = this.g[this.au];
                                    this.N[this.s] = this.h[this.au];
                                    if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                        this.bd = this.h[this.au] - this.h[this.s];
                                        this.aq = this.g[this.s];
                                        this.ar = this.h[this.s] + this.bd / 2;
                                        if (this.ar > 0 && this.ar < n) {
                                            this.s();
                                            if (this.H) {
                                                this.j[this.s] = (short)this.aq;
                                                this.L[this.s] = (byte)this.ar;
                                                this.G[this.s] = 102;
                                            }
                                        }
                                    }
                                    if (this.G[this.s] == 100) {
                                        this.j[this.s] = this.g[this.s];
                                        this.L[this.s] = this.h[this.s];
                                        this.G[this.s] = 110;
                                    }
                                } else {
                                    this.bi = this.g[this.s];
                                    this.bj = this.h[this.s];
                                    this.bk = this.g[this.au];
                                    this.bl = this.h[this.au];
                                    this.bm = this.o[this.au];
                                    this.m();
                                    if (this.Y) {
                                        this.k[this.s] = this.g[this.au];
                                        this.N[this.s] = this.h[this.au];
                                        this.G[this.s] = 103;
                                    } else {
                                        this.K[this.s] = 10;
                                    }
                                }
                            }
                        } else if (this.E[this.s] == 1) {
                            this.j[this.s] = this.g[this.s];
                            this.L[this.s] = this.h[this.au];
                            this.k[this.s] = this.g[this.au];
                            this.N[this.s] = this.h[this.au];
                            this.aq = this.j[this.s];
                            this.ar = this.L[this.s];
                            this.s();
                            this.bE = this.j[this.s];
                            this.bF = this.L[this.s];
                            this.bG = this.g[this.au];
                            this.bH = this.h[this.au];
                            this.p();
                            if (this.H && this.Z) {
                                this.G[this.s] = 104;
                            } else {
                                this.E[this.s] = 3;
                            }
                        }
                        if (this.E[this.s] == 3) {
                            if (this.K[this.au] == 2) {
                                this.j[this.s] = this.g[this.au];
                                this.L[this.s] = this.h[this.au];
                                this.k[this.s] = this.g[this.au];
                                this.N[this.s] = this.h[this.au];
                                this.G[this.s] = 113;
                            } else {
                                this.bi = this.g[this.s];
                                this.bj = this.h[this.s];
                                this.bk = this.g[this.au];
                                this.bl = this.h[this.au];
                                this.bm = this.o[this.au];
                                this.m();
                                if (this.Y) {
                                    this.k[this.s] = this.g[this.au];
                                    this.N[this.s] = this.h[this.au];
                                    this.G[this.s] = 106;
                                } else {
                                    this.K[this.s] = 10;
                                }
                            }
                        }
                    }
                    this.X = true;
                    this.bh = 0;
                    if (this.G[this.s] >= 101 && this.G[this.s] <= 107) {
                        if (this.G[this.s] == 102) {
                            if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 110;
                            } else {
                                this.F = true;
                                this.t();
                            }
                        }
                        if (this.G[this.s] == 103) {
                            if (this.k[this.s] != this.g[this.au] || this.N[this.s] != this.h[this.au]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 111;
                            } else {
                                this.F = true;
                                this.t();
                            }
                        }
                        if (this.G[this.s] == 104) {
                            if (this.N[this.s] != this.h[this.au]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 112;
                            } else {
                                this.F = true;
                                this.t();
                            }
                        }
                        if (this.G[this.s] == 105) {
                            this.bz = this.g[this.s];
                            this.bA = this.h[this.s];
                            this.bB = this.j[this.s];
                            this.bC = this.L[this.s];
                            this.o();
                            this.be = this.bD;
                            this.bz = this.g[this.s];
                            this.bA = this.h[this.s];
                            this.bB = this.g[this.au];
                            this.bC = this.h[this.au];
                            this.o();
                            if (this.be > this.bD || this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 113;
                                this.j[this.s] = this.g[this.au];
                                this.L[this.s] = this.h[this.au];
                            } else {
                                this.F = true;
                                this.t();
                            }
                        }
                        if (this.G[this.s] == 106) {
                            this.aq = this.j[this.s];
                            this.ar = this.L[this.s];
                            this.s();
                            if (this.g[this.s] == this.j[this.s] && this.h[this.s] == this.L[this.s]) {
                                this.G[this.s] = 111;
                            } else if (this.H) {
                                this.F = true;
                                this.t();
                            } else if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                this.K[this.s] = 10;
                            } else {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                        }
                    }
                    if (this.G[this.s] >= 108 && this.G[this.s] <= 114) {
                        if (this.G[this.s] == 109 || this.G[this.s] == 110) {
                            this.ax = (byte)((this.o[this.s] - 1) / 2);
                            this.aw = 0;
                            while (this.aw < 4) {
                                this.O = true;
                                this.ag = this.aV[this.ax * 4 + this.aw];
                                this.d();
                                if (this.ah != -1) {
                                    if (this.au != this.ah) {
                                        this.G[this.s] = 100;
                                        this.X = false;
                                    }
                                    this.au = this.ah;
                                    break;
                                }
                                this.aw = (byte)(this.aw + 1);
                            }
                        }
                        if (this.G[this.s] == 109) {
                            if (this.p[this.s] == 0 && this.g[this.s] > this.g[this.au] || this.p[this.s] == 1 && this.g[this.s] < this.g[this.au] || this.g[this.au] != this.g[this.s] && this.h[this.au] != this.h[this.s]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            this.k[this.s] = this.g[this.au];
                            this.N[this.s] = this.h[this.au];
                        }
                        if (this.G[this.s] == 110) {
                            if (this.K[this.au] >= 10 || this.p[this.s] == 0 && this.g[this.s] > this.g[this.au] || this.p[this.s] == 1 && this.g[this.s] < this.g[this.au]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            this.k[this.s] = this.g[this.au];
                            this.N[this.s] = this.h[this.au];
                            this.bh = 1;
                            if (this.N[this.s] != this.h[this.s]) {
                                this.bE = this.g[this.s];
                                this.bF = this.h[this.s];
                                this.bG = this.k[this.s];
                                this.bH = this.h[this.s];
                                this.q();
                                if (this.aa) {
                                    this.aq = this.g[this.s];
                                    this.ar = this.h[this.au];
                                    this.s();
                                    if (this.H) {
                                        this.bE = this.aq;
                                        this.bF = this.ar;
                                        this.bG = this.g[this.au];
                                        this.bH = this.h[this.au];
                                        this.p();
                                        if (this.Z) {
                                            this.j[this.s] = (short)this.aq;
                                            this.L[this.s] = (byte)this.ar;
                                            this.k[this.s] = this.g[this.au];
                                            this.N[this.s] = this.h[this.au];
                                            this.G[this.s] = 102;
                                        }
                                    }
                                }
                            }
                        }
                        if (this.G[this.s] == 111) {
                            this.bE = this.g[this.s];
                            this.bF = this.h[this.s];
                            this.bG = this.k[this.s];
                            this.bH = this.N[this.s];
                            this.q();
                            if (this.aa && (this.a.nextInt() & 0xF) % 2 == 1) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            if (this.k[this.s] != this.g[this.au] || this.N[this.s] != this.h[this.au]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                        }
                        if (this.G[this.s] == 112) {
                            if (this.p[this.s] != this.p[this.au] && (this.p[this.s] == 0 && this.g[this.s] <= this.g[this.au] || this.p[this.s] == 1 && this.g[this.s] >= this.g[this.au])) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                            if (this.h[this.s] != this.h[this.au]) {
                                this.G[this.s] = 100;
                                this.X = false;
                            }
                        }
                        if (this.G[this.s] == 113) {
                            this.k[this.s] = this.g[this.au];
                            this.N[this.s] = this.h[this.au];
                            if (this.p[this.s] != this.p[this.au] && (this.p[this.s] == 0 && this.g[this.s] <= this.g[this.au] || this.p[this.s] == 1 && this.g[this.s] >= this.g[this.au] || this.K[this.au] >= 10)) {
                                this.G[this.s] = 100;
                                if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                    this.X = false;
                                }
                            }
                            if ((this.g[this.s] != this.j[this.s] || this.h[this.s] != this.L[this.s]) && (this.g[this.s] == this.g[this.au] && this.g[this.s] != this.j[this.s] || this.h[this.s] == this.h[this.au] && this.h[this.s] != this.L[this.s])) {
                                this.j[this.s] = this.g[this.au];
                                this.L[this.s] = this.h[this.au];
                            }
                            if (this.g[this.au] != this.j[this.s] || this.h[this.au] != this.L[this.s]) {
                                this.G[this.s] = 105;
                                if ((this.a.nextInt() & 0xF) % 2 == 1) {
                                    this.X = false;
                                }
                            }
                        }
                        this.l();
                    }
                    if (this.ay >= 4) {
                        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ \u041c\u0415\u0413\u0410\u0417\u0410\u0412\u0418\u0421\u041e\u041d - DR  " + this.s + "+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
                        this.K[this.s] = 10;
                        if ((this.a.nextInt() & 0xF) % 2 == 1) {
                            this.G[this.s] = 1;
                            this.J = true;
                        }
                        break;
                    }
                    this.ay = (byte)(this.ay + 1);
                } while (!this.X);
            } else {
                this.G[this.s] = this.F[this.s] != 0 ? 1 : 126;
                this.J = true;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void l() {
        this.Q = this.g[this.s] - this.k[this.s];
        this.y();
        this.bf = this.Q;
        this.Q = this.h[this.s] - this.N[this.s];
        this.y();
        this.bg = this.Q;
        if (this.bf == this.bg) {
            switch (this.o[this.au]) {
                case 1: 
                case 5: {
                    ++this.bf;
                    break;
                }
                case 3: 
                case 7: {
                    ++this.bg;
                    break;
                }
                default: {
                    ++this.bg;
                }
            }
        }
        if (this.bh == 1) {
            if (this.h[this.s] != this.N[this.s]) {
                ++this.bg;
                ++this.bg;
            }
            this.bh = 0;
        }
        if (this.bf > this.bg) {
            if (this.g[this.s] < this.k[this.s]) {
                this.av = (byte)3;
            } else if (this.g[this.s] > this.k[this.s]) {
                this.av = (byte)7;
            }
        } else if (this.bf < this.bg) {
            if (this.h[this.s] < this.N[this.s]) {
                this.av = 1;
            } else if (this.h[this.s] > this.N[this.s]) {
                this.av = (byte)5;
            }
        }
        if (this.o[this.s] != this.av) {
            this.K[this.s] = this.av;
            return;
        }
        this.K[this.s] = 11;
    }

    final void m() {
        this.bp = this.bk - this.bi;
        this.bq = this.bl - this.bj;
        this.Q = this.bp;
        this.y();
        this.bp = this.Q;
        this.bt = this.R;
        if (this.bt == 0) {
            this.bt = 1;
        }
        this.Q = this.bq;
        this.y();
        this.bq = this.Q;
        this.bu = this.R;
        if (this.bu == 0) {
            this.bu = 1;
        }
        this.Y = false;
        this.bx = 1000;
        this.bo = 0;
        while (this.bo < 4) {
            block27: {
                if (this.bo > 1 && this.Y) {
                    return;
                }
                switch (this.bm) {
                    case 5: {
                        if (this.bo == 0) {
                            this.br = 0 - this.bt;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo == 1) {
                            this.br = 0;
                            this.bs = 1;
                            break;
                        }
                        if (this.bo == 2) {
                            this.br = this.bt;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo != 3) break;
                        this.br = 0;
                        this.bs = -1;
                        break;
                    }
                    case 1: {
                        if (this.bo == 0) {
                            this.br = 0 - this.bt;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo == 1) {
                            this.br = 0;
                            this.bs = -1;
                            break;
                        }
                        if (this.bo == 2) {
                            this.br = this.bt;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo != 3) break;
                        this.br = 0;
                        this.bs = 1;
                        break;
                    }
                    case 7: {
                        if (this.bo == 0) {
                            this.br = 0;
                            this.bs = 0 - this.bu;
                            break;
                        }
                        if (this.bo == 1) {
                            this.br = 1;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo == 2) {
                            this.br = 0;
                            this.bs = this.bu;
                            break;
                        }
                        if (this.bo != 3) break;
                        this.br = -1;
                        this.bs = 0;
                        break;
                    }
                    case 3: {
                        if (this.bo == 0) {
                            this.br = 0;
                            this.bs = 0 - this.bu;
                            break;
                        }
                        if (this.bo == 1) {
                            this.br = -1;
                            this.bs = 0;
                            break;
                        }
                        if (this.bo == 2) {
                            this.br = 0;
                            this.bs = this.bu;
                            break;
                        }
                        if (this.bo != 3) break;
                        this.br = 1;
                        this.bs = 0;
                        break;
                    }
                    default: {
                        break block27;
                    }
                }
                this.bv = this.bk;
                this.bw = this.bl;
                this.bn = 0;
                while (this.bn < this.aW[this.P[this.s]]) {
                    this.bv += this.br;
                    this.bw += this.bs;
                    if (this.bw >= 0 && this.bw < n) {
                        this.aq = this.bv;
                        this.ar = this.bw;
                        this.s();
                        if (this.H) {
                            this.bE = this.bv;
                            this.bF = this.bw;
                            this.bG = this.bk;
                            this.bH = this.bl;
                            this.p();
                            if (this.Z) {
                                this.bz = this.bv;
                                this.bA = this.bw;
                                this.bB = this.bi;
                                this.bC = this.bj;
                                this.o();
                                if (this.bD < this.bx) {
                                    this.bx = this.bD;
                                    this.j[this.s] = (short)this.bv;
                                    this.L[this.s] = (byte)this.bw;
                                    this.Y = true;
                                }
                            }
                        }
                    }
                    ++this.bn;
                }
            }
            ++this.bo;
        }
    }

    final void n() {
        this.bp = this.bk - this.bi;
        this.bq = this.bl - this.bj;
        this.Y = false;
        this.bx = 1000;
        if (this.p[this.s] == 0) {
            this.bo = 0;
            this.bm = 1;
        } else {
            this.bo = 14;
            this.bm = -1;
        }
        if (this.bq < 2 && (this.a.nextInt() & 0xF) % 3 == 0) {
            if (this.p[this.s] == 0) {
                this.bo = 5;
                this.bm = 1;
            } else {
                this.bo = 9;
                this.bm = -1;
            }
        }
        this.az = (byte)8;
        this.bn = 0;
        while (this.bn < this.az) {
            this.by = this.bo + this.bn * this.bm;
            if (this.by > 0 && this.by < 15) {
                this.bv = this.bk + this.V[this.aA][this.by];
                this.bw = this.bl + this.W[this.aA][this.by];
                if (this.by < 5) {
                    this.br = -2;
                    this.bs = 0;
                } else if (this.by >= 5 && this.by < 10) {
                    this.br = 0;
                    this.bs = 2;
                } else if (this.by >= 10) {
                    this.br = 2;
                    this.bs = 0;
                }
                this.aq = this.bv + this.br;
                this.ar = this.bw + this.bs;
                if (this.ar >= 0 && this.ar < n) {
                    this.s();
                    if (this.aq == this.g[this.s] && this.ar == this.h[this.s]) {
                        this.H = true;
                    }
                    if (this.H) {
                        this.bE = this.aq;
                        this.bF = this.ar;
                        this.bG = this.bv;
                        this.bH = this.bw;
                        this.p();
                        if (this.Z) {
                            this.bz = this.g[this.s];
                            this.bA = this.h[this.s];
                            this.bB = this.aq;
                            this.bC = this.ar;
                            this.o();
                            if (this.bD < this.bx) {
                                this.bx = this.bD;
                                this.j[this.s] = (short)this.aq;
                                this.L[this.s] = (byte)this.ar;
                                this.k[this.s] = (short)this.bv;
                                this.N[this.s] = (byte)this.bw;
                                this.Y = true;
                            }
                        }
                    }
                }
            }
            ++this.bn;
        }
    }

    final void o() {
        this.Q = this.bB - this.bz;
        this.y();
        this.bD = this.Q;
        this.Q = this.bC - this.bA;
        this.y();
        this.bD += this.Q;
    }

    final void p() {
        try {
            this.Z = true;
            this.bJ = this.bG - this.bE;
            this.bK = this.bH - this.bF;
            this.Q = this.bJ;
            this.y();
            this.bJ = this.Q;
            this.bL = this.R;
            this.Q = this.bK;
            this.y();
            this.bK = this.Q;
            this.bM = this.R;
            if (this.bF == this.bH) {
                this.bI = 1;
                while (this.bI < this.bJ) {
                    if (this.b[this.bF][this.bE + this.bL * this.bI] >= 3) {
                        this.Z = false;
                        break;
                    }
                    ++this.bI;
                }
            } else if (this.bE == this.bG) {
                this.bI = 1;
                while (this.bI < this.bK) {
                    if (this.b[this.bF + this.bM * this.bI][this.bE] >= 3) {
                        this.Z = false;
                        break;
                    }
                    ++this.bI;
                }
            } else {
                this.Z = false;
            }
            return;
        }
        catch (Exception exception) {
            this.Z = false;
            return;
        }
    }

    final void q() {
        try {
            this.aa = false;
            this.bJ = this.bG - this.bE;
            this.bK = this.bH - this.bF;
            this.Q = this.bJ;
            this.y();
            this.bJ = this.Q;
            this.bL = this.R;
            this.Q = this.bK;
            this.y();
            this.bK = this.Q;
            this.bM = this.R;
            if (this.bF == this.bH) {
                this.bI = 1;
                while (this.bI < this.bJ) {
                    this.aB = this.b[this.bF][this.bE + this.bL * this.bI];
                    if ((this.aB >= 45 && this.aB < 60 && this.s < 15 || this.aB >= 60 && this.aB <= 74 && this.s >= 15) && this.K[this.aB - 45] >= 10) {
                        this.aa = true;
                        break;
                    }
                    ++this.bI;
                }
            } else if (this.bE == this.bG) {
                this.bI = 1;
                while (this.bI < this.bK) {
                    this.aB = this.b[this.bF + this.bM * this.bI][this.bE];
                    if ((this.aB >= 45 && this.aB < 60 && this.s < 15 || this.aB >= 60 && this.aB <= 74 && this.s >= 15) && this.K[this.aB - 45] >= 10) {
                        this.aa = true;
                        break;
                    }
                    ++this.bI;
                }
            }
            return;
        }
        catch (Exception exception) {
            this.aa = false;
            return;
        }
    }

    final void r() {
        try {
            this.ac = false;
            this.a.delete(0, 120);
            this.aY = this.g[this.s];
            this.aZ = this.h[this.s];
            this.h();
            if (this.ba != -1) {
                switch (this.s[this.s]) {
                    case -1: {
                        if (this.ab) {
                            this.a[3] = (byte)(this.a[3] - 1);
                            break;
                        }
                        if (this.s < 15) break;
                        this.a[3] = (byte)(this.a[3] - 1);
                        this.b[3] = (byte)(this.b[3] + 1);
                        this.s[this.s] = -7;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u0430\u0448 \u0437\u0430\u0432\u043e\u0434 \u0437\u0430\u0445\u0432\u0430\u0447\u0435\u043d \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ak;
                        this.e.a((byte)2);
                        this.e.a();
                        break;
                    }
                    case -2: {
                        if (this.ab) {
                            this.a[4] = (byte)(this.a[4] - 1);
                            break;
                        }
                        if (this.s < 15) break;
                        this.a[4] = (byte)(this.a[4] - 1);
                        this.b[4] = (byte)(this.b[4] + 1);
                        this.s[this.s] = -8;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u0430\u0448 \u0437\u0430\u0432\u043e\u0434 \u0437\u0430\u0445\u0432\u0430\u0447\u0435\u043d \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ak;
                        this.e.a((byte)2);
                        this.e.a();
                        break;
                    }
                    case -3: {
                        if (this.ab) {
                            this.a[5] = (byte)(this.a[5] - 1);
                            break;
                        }
                        if (this.s < 15) break;
                        this.a[5] = (byte)(this.a[5] - 1);
                        this.b[5] = (byte)(this.b[5] + 1);
                        this.s[this.s] = -9;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u0430\u0448 \u0437\u0430\u0432\u043e\u0434 \u0437\u0430\u0445\u0432\u0430\u0447\u0435\u043d \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ak;
                        this.e.a((byte)2);
                        this.e.a();
                        break;
                    }
                    case -4: {
                        if (this.ab) {
                            this.c[3] = (byte)(this.c[3] - 1);
                            break;
                        }
                        if (this.s < 15) {
                            this.a[3] = (byte)(this.a[3] + 1);
                            this.c[3] = (byte)(this.c[3] - 1);
                            this.s[this.s] = -1;
                            this.ac = true;
                            this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                            this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                            this.b = this.a.toString();
                            this.al = this.ai;
                            break;
                        }
                        this.b[3] = (byte)(this.b[3] + 1);
                        this.c[3] = (byte)(this.c[3] - 1);
                        this.s[this.s] = -7;
                        break;
                    }
                    case -5: {
                        if (this.ab) {
                            this.c[4] = (byte)(this.c[4] - 1);
                            break;
                        }
                        if (this.s < 15) {
                            this.a[4] = (byte)(this.a[4] + 1);
                            this.c[4] = (byte)(this.c[4] - 1);
                            this.s[this.s] = -2;
                            this.ac = true;
                            this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                            this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                            this.b = this.a.toString();
                            this.al = this.ai;
                            break;
                        }
                        this.b[4] = (byte)(this.b[4] + 1);
                        this.c[4] = (byte)(this.c[4] - 1);
                        this.s[this.s] = -8;
                        break;
                    }
                    case -6: {
                        if (this.ab) {
                            this.c[5] = (byte)(this.c[5] - 1);
                            break;
                        }
                        if (this.s < 15) {
                            this.a[5] = (byte)(this.a[5] + 1);
                            this.c[5] = (byte)(this.c[5] - 1);
                            this.s[this.s] = -3;
                            this.ac = true;
                            this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                            this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                            this.b = this.a.toString();
                            this.al = this.ai;
                            break;
                        }
                        this.b[5] = (byte)(this.b[5] + 1);
                        this.c[5] = (byte)(this.c[5] - 1);
                        this.s[this.s] = -9;
                        break;
                    }
                    case -7: {
                        if (this.ab) {
                            this.b[3] = (byte)(this.b[3] - 1);
                            break;
                        }
                        if (this.s >= 15) break;
                        this.a[3] = (byte)(this.a[3] + 1);
                        this.b[3] = (byte)(this.b[3] - 1);
                        this.s[this.s] = -1;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ai;
                        break;
                    }
                    case -8: {
                        if (this.ab) {
                            this.b[4] = (byte)(this.b[4] - 1);
                            break;
                        }
                        if (this.s >= 15) break;
                        this.a[4] = (byte)(this.a[4] + 1);
                        this.b[4] = (byte)(this.b[4] - 1);
                        this.s[this.s] = -2;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ai;
                        break;
                    }
                    case -9: {
                        if (this.ab) {
                            this.b[5] = (byte)(this.b[5] - 1);
                            break;
                        }
                        if (this.s >= 15) break;
                        this.a[5] = (byte)(this.a[5] + 1);
                        this.b[5] = (byte)(this.b[5] - 1);
                        this.s[this.s] = -3;
                        this.ac = true;
                        this.b = Integer.toString(this.Y[this.ba] / 100) + "." + Integer.toString(this.Y[this.ba] % 100 / 10) + "\u043a\u043c";
                        this.a.append("\u0432\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0437\u0430\u0432\u043e\u0434 \u043d\u0430 ").append(this.b);
                        this.b = this.a.toString();
                        this.al = this.ai;
                        break;
                    }
                    case -10: {
                        if (this.ab) {
                            this.a[6] = (byte)(this.a[6] - 1);
                            this.ac = true;
                            this.a.append("\u0412\u0430\u0448\u0430 \u0431\u0430\u0437\u0430 \"").append(this.n[this.aR[this.ba]]).append("\" \u0443\u043d\u0438\u0447\u0442\u043e\u0436\u0435\u043d\u0430");
                            this.b = this.a.toString();
                            this.al = this.ak;
                            break;
                        }
                        if (this.s < 15) break;
                        this.b[6] = (byte)(this.b[6] + 1);
                        this.a[6] = (byte)(this.a[6] - 1);
                        this.s[this.s] = -12;
                        this.ac = true;
                        this.a.append("\u0412\u0430\u0448\u0430 \u0431\u0430\u0437\u0430 \"").append(this.n[this.aR[this.ba]]).append("\" \u0437\u0430\u0445\u0432\u0430\u0447\u0435\u043d\u0430");
                        this.b = this.a.toString();
                        this.al = this.ak;
                        this.e.a((byte)4);
                        this.e.a();
                        break;
                    }
                    case -11: {
                        if (this.ab) {
                            this.c[6] = (byte)(this.c[6] - 1);
                            break;
                        }
                        if (this.s < 15) {
                            this.a[6] = (byte)(this.a[6] + 1);
                            this.s[this.s] = -10;
                            this.ac = true;
                            this.a.append("\u0412\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0431\u0430\u0437\u0443 \"").append(this.n[this.aR[this.ba]]);
                            this.b = this.a.toString();
                            this.al = this.ai;
                            break;
                        }
                        this.b[6] = (byte)(this.b[6] + 1);
                        this.s[this.s] = -12;
                        break;
                    }
                    case -12: {
                        if (this.ab) {
                            this.b[6] = (byte)(this.b[6] - 1);
                            break;
                        }
                        if (this.s >= 15) break;
                        this.b[6] = (byte)(this.b[6] - 1);
                        this.a[6] = (byte)(this.a[6] + 1);
                        this.s[this.s] = -10;
                        this.ac = true;
                        this.a.append("\u0412\u044b \u0437\u0430\u0445\u0432\u0430\u0442\u0438\u043b\u0438 \u0431\u0430\u0437\u0443 \"").append(this.n[this.aR[this.ba]]).append('\"');
                        this.b = this.a.toString();
                        this.al = this.ai;
                    }
                }
                if (this.ac) {
                    this.am = 1;
                    this.aG = this.g + 4 + this.i - 128;
                    this.aH = this.g + this.i - 68;
                    this.aI = this.h + this.j - 10;
                    this.aJ = 0;
                    this.aK = this.b.length();
                    this.P = false;
                    this.aL = 2;
                    this.aM = 1;
                    this.Q = false;
                    this.R();
                }
                if (!this.ab) {
                    this.aP[this.ba] = this.s[this.s];
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void s() {
        try {
            this.H = false;
            if (this.g[this.s] == this.aq && this.h[this.s] == this.ar) {
                this.H = true;
            } else if (this.b[this.ar][this.aq] <= 0) {
                this.H = true;
            } else if (this.b[this.ar][this.aq] <= 1 && this.R[this.s] == 1) {
                this.H = true;
            } else if (this.b[this.ar][this.aq] <= 2 && this.R[this.s] == 2) {
                this.H = true;
            }
            return;
        }
        catch (Exception exception) {
            this.H = false;
            return;
        }
    }

    final void t() {
        try {
            this.I = false;
            if (this.F && (this.q[this.s] == 0 || this.j[this.s] != this.a[this.s][this.q[this.s] - 1] || this.L[this.s] != this.e[this.s][this.q[this.s] - 1])) {
                this.I = true;
            }
            if (!this.I && this.r[this.s] < this.q[this.s]) {
                this.au = 0;
                while (this.au < this.aX[this.P[this.s]]) {
                    if (this.r[this.s] + this.au < this.q[this.s]) {
                        this.aq = this.a[this.s][this.r[this.s] + this.au];
                        this.ar = this.e[this.s][this.r[this.s] + this.au];
                        this.s();
                        if (!this.H) {
                            if ((this.a.nextInt() & 0xF) % 3 > 0) {
                                this.G = true;
                            }
                            this.I = false;
                            break;
                        }
                    }
                    ++this.au;
                }
            }
            if (this.r[this.s] >= this.q[this.s] || this.I || this.T == 1) {
                this.q[this.s] = 0;
                this.r[this.s] = 0;
                this.au = 0;
                while (this.au < 20) {
                    this.a[this.s][this.au] = 0;
                    this.e[this.s][this.au] = 0;
                    ++this.au;
                }
                this.R = this.p[this.s];
                this.v();
                if (!this.E) {
                    this.w();
                }
                if (!this.E) {
                    if ((this.a.nextInt() & 0xF) % 2 != 0) {
                        this.R = (byte)(this.p[this.s] + 2);
                        this.v();
                        if (!this.E) {
                            this.w();
                        }
                    } else {
                        this.K[this.s] = 10;
                        this.G[this.s] = 126;
                        this.V[this.s] = this.p[this.s] == 0 ? 1 : -1;
                    }
                }
                if (this.E) {
                    this.K[this.s] = this.q[this.s] > 0 ? 2 : 10;
                } else {
                    this.K[this.s] = 10;
                    if (this.p[this.s] == 0 && this.g[this.s] > this.m - 30) {
                        this.p[this.s] = 1;
                    }
                    if (this.p[this.s] == 1 && this.g[this.s] < 20) {
                        this.p[this.s] = 0;
                    }
                }
            } else {
                this.E = true;
                this.K[this.s] = this.q[this.s] > 0 ? 2 : 10;
            }
            if (this.K[this.s] == 2 && (this.q[this.s] == 0 || this.r[this.s] >= this.q[this.s])) {
                System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ \u041c\u0415\u0413\u0410\u0417\u0410\u0412\u0418\u0421\u041e\u041d - PATH  " + this.s + "+++++++++++ r_path_pos[r_cur] = " + this.r[this.s] + "+++++r_path_len[r_cur] = " + this.q[this.s] + "+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
                this.q[this.s] = 0;
                this.r[this.s] = 0;
                this.K[this.s] = 10;
                if ((this.a.nextInt() & 0xF) % 4 == 1) {
                    this.G[this.s] = 1;
                }
            }
            return;
        }
        catch (Exception exception) {
            this.E = false;
            return;
        }
    }

    final void u() {
        try {
            this.U = this.ad * 2 + 1;
            this.V = n;
            this.W = this.U * this.V;
            if (this.R == 0 || this.R == 1) {
                this.aa = this.Y;
                this.aq = this.Z;
                this.ar = this.aa;
                this.s();
                if (this.G) {
                    this.H = false;
                    this.S = (byte)((this.a.nextInt() & 0x1F) % this.V);
                    this.G = false;
                } else {
                    this.S = (byte)this.Y;
                }
            } else if (this.R == 2 || this.R == 3) {
                this.Z = this.X - this.ad + (this.a.nextInt() & 0x1F) % this.U;
                this.aa = (this.a.nextInt() & 0x1F) % this.V;
                this.aq = this.Z;
                this.ar = this.aa;
                this.s();
                this.S = (byte)((this.a.nextInt() & 0x1F) % this.V);
            }
            if (!this.H) {
                this.al = 0;
                while (this.al < 9) {
                    this.aq = this.Z;
                    this.ar = this.aZ[this.S * 9 + this.al];
                    this.s();
                    if (this.H) {
                        this.aa = this.aZ[this.S * 9 + this.al];
                        break;
                    }
                    ++this.al;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void v() {
        try {
            this.E = false;
            this.q[this.s] = 0;
            this.r[this.s] = 0;
            this.X = this.g[this.s];
            this.Y = this.h[this.s];
            this.ab = 3;
            this.ac = 3;
            this.ad = 3;
            if (this.F) {
                this.Z = this.j[this.s];
                this.aa = this.L[this.s];
            } else if (this.R == 0) {
                this.Z = this.X + this.ab;
            } else if (this.R == 1) {
                this.Z = this.X - this.ac;
            }
            if (!this.F) {
                this.u();
            }
            this.bN = this.Z - this.X;
            this.bO = this.aa - this.Y;
            if (this.Z == this.X && this.aa == this.Y) {
                this.E = true;
            } else {
                this.Q = this.bN;
                this.y();
                this.bN = this.Q;
                this.bP = this.R;
                this.Q = this.bO;
                this.y();
                this.bO = this.Q;
                this.bQ = this.R;
                this.ad = false;
                this.bR = 1;
                while (this.bR <= this.bN) {
                    this.aq = this.X + this.bR * this.bP;
                    this.ar = this.Y;
                    this.s();
                    if (this.r[this.s] == 0 && this.aq == this.v + this.q && this.ar == this.w && this.m[this.s] >= this.x) {
                        this.H = false;
                    }
                    if (this.H) {
                        if (this.r[this.s] < 20) {
                            this.a[this.s][this.r[this.s]] = (short)this.aq;
                            this.e[this.s][this.r[this.s]] = (byte)this.ar;
                            byte by = this.s;
                            this.r[by] = (byte)(this.r[by] + 1);
                        }
                    } else {
                        this.ad = true;
                        break;
                    }
                    ++this.bR;
                }
                if (!this.ad) {
                    this.bS = 1;
                    while (this.bS <= this.bO) {
                        this.aq = this.Z;
                        this.ar = this.Y + this.bS * this.bQ;
                        this.s();
                        if (this.r[this.s] == 0 && this.aq == this.v + this.q && this.ar == this.w && this.m[this.s] >= this.x) {
                            this.H = false;
                        }
                        if (this.H) {
                            if (this.r[this.s] < 20) {
                                this.a[this.s][this.r[this.s]] = (short)this.aq;
                                this.e[this.s][this.r[this.s]] = (byte)this.ar;
                                byte by = this.s;
                                this.r[by] = (byte)(this.r[by] + 1);
                            }
                        } else {
                            this.ad = true;
                            break;
                        }
                        ++this.bS;
                    }
                }
                if (this.ad) {
                    this.q[this.s] = 0;
                    this.r[this.s] = 0;
                    this.ad = false;
                    this.bS = 1;
                    while (this.bS <= this.bO) {
                        this.aq = this.X;
                        this.ar = this.Y + this.bS * this.bQ;
                        this.s();
                        if (this.r[this.s] == 0 && this.aq == this.v + this.q && this.ar == this.w && this.m[this.s] >= this.x) {
                            this.H = false;
                        }
                        if (this.H) {
                            if (this.r[this.s] < 20) {
                                this.a[this.s][this.r[this.s]] = (short)this.aq;
                                this.e[this.s][this.r[this.s]] = (byte)this.ar;
                                byte by = this.s;
                                this.r[by] = (byte)(this.r[by] + 1);
                            }
                        } else {
                            this.ad = true;
                            break;
                        }
                        ++this.bS;
                    }
                    if (!this.ad) {
                        this.bR = 1;
                        while (this.bR <= this.bN) {
                            this.aq = this.X + this.bR * this.bP;
                            this.ar = this.aa;
                            this.s();
                            if (this.r[this.s] == 0 && this.aq == this.v + this.q && this.ar == this.w && this.m[this.s] >= this.x) {
                                this.H = false;
                            }
                            if (this.H) {
                                if (this.r[this.s] < 20) {
                                    this.a[this.s][this.r[this.s]] = (short)this.Z;
                                    this.e[this.s][this.r[this.s]] = (byte)this.aa;
                                    byte by = this.s;
                                    this.r[by] = (byte)(this.r[by] + 1);
                                }
                            } else {
                                this.ad = true;
                                break;
                            }
                            ++this.bR;
                        }
                    }
                }
                if (this.ad && this.Y == this.aa) {
                    this.bU = (this.a.nextInt() & 0xF) % 2;
                    this.bT = 0;
                    while (this.bT < 2) {
                        this.ar = this.bU == 0 ? this.Y - 1 + this.bT * 2 : this.Y + 1 - this.bT * 2;
                        if (this.ar > 0 && this.ar < n) {
                            this.q[this.s] = 0;
                            this.r[this.s] = 0;
                            this.ad = false;
                            this.bR = 0;
                            while (this.bR <= this.bN) {
                                this.aq = this.X + this.bR * this.bP;
                                this.s();
                                if (this.r[this.s] == 0 && this.aq == this.v + this.q && this.ar == this.w && this.m[this.s] >= this.x) {
                                    this.H = false;
                                }
                                if (this.H) {
                                    if (this.r[this.s] < 20) {
                                        this.a[this.s][this.r[this.s]] = (short)this.aq;
                                        this.e[this.s][this.r[this.s]] = (byte)this.ar;
                                        byte by = this.s;
                                        this.r[by] = (byte)(this.r[by] + 1);
                                    }
                                } else {
                                    this.ad = true;
                                    break;
                                }
                                ++this.bR;
                            }
                            if (!this.ad && this.F) {
                                this.a[this.s][this.r[this.s]] = (short)this.Z;
                                this.e[this.s][this.r[this.s]] = (byte)this.aa;
                                byte by = this.s;
                                this.r[by] = (byte)(this.r[by] + 1);
                            }
                        }
                        ++this.bT;
                    }
                }
                if (!this.ad) {
                    this.q[this.s] = this.r[this.s];
                    this.r[this.s] = 0;
                    this.E = true;
                } else {
                    this.q[this.s] = 0;
                    this.r[this.s] = 0;
                    this.E = false;
                }
            }
            return;
        }
        catch (Exception exception) {
            this.E = false;
            return;
        }
    }

    final void w() {
        try {
            this.E = false;
            this.X = this.g[this.s];
            this.Y = this.h[this.s];
            this.bZ = 0;
            this.ca = 0;
            this.aC = 0;
            this.aD = 0;
            this.ad = this.aW[this.P[this.s]];
            this.q[this.s] = 0;
            this.r[this.s] = 0;
            if (this.F) {
                this.Z = this.j[this.s];
                this.aa = this.L[this.s];
            } else if (this.R == 0) {
                this.Z = this.X + this.ad;
            } else if (this.R == 1) {
                this.Z = this.X - this.ad;
            }
            if (!this.F) {
                this.u();
            }
            this.Q = this.Z - this.X;
            this.y();
            this.ae = this.Q;
            if (this.X <= this.Z) {
                this.bV = this.X;
                this.bW = this.Z;
            } else {
                this.bV = this.Z;
                this.bW = this.X;
            }
            if (this.Y <= this.aa) {
                this.bX = this.Y;
                this.bY = this.aa;
            } else {
                this.bX = this.aa;
                this.bY = this.Y;
            }
            this.al = this.bX + 1;
            while (this.al < this.bY) {
                this.am = this.bV + 1;
                while (this.am < this.bW) {
                    this.ar = this.al;
                    this.aq = this.am;
                    this.s();
                    if (this.H) {
                        ++this.bZ;
                    } else {
                        ++this.ca;
                    }
                    ++this.am;
                }
                ++this.al;
            }
            if (this.ca > this.bZ) {
                if (this.p[this.s] == 0 && this.U + 2 < this.S) {
                    this.aD = (byte)2;
                    this.ae += 2;
                } else {
                    this.aC = (byte)2;
                    this.ae += 2;
                }
            }
            if (this.ae + 1 <= this.U) {
                this.U = this.ae + 1;
                this.V = n;
                this.W = this.U * this.V;
                if (this.X <= this.Z) {
                    this.ac = this.X;
                    this.ab = this.Z;
                } else {
                    this.ac = this.Z;
                    this.ab = this.X;
                }
                if (this.aD != 0) {
                    this.ab += 2;
                }
                if (this.aC != 0) {
                    this.ac -= 2;
                }
                this.cb = 0;
                this.am = 0;
                while (this.am < this.V) {
                    this.al = this.ac;
                    while (this.al <= this.ab) {
                        this.aq = this.al;
                        this.ar = this.am;
                        this.aY[this.cb] = 127;
                        this.s();
                        if (this.H) {
                            this.aY[this.cb] = 3;
                        }
                        ++this.cb;
                        ++this.al;
                    }
                    ++this.am;
                }
                if (this.X <= this.Z) {
                    this.aY[this.Y * this.U] = 0;
                } else {
                    this.aY[(this.Y + 1) * this.U - 1] = 0;
                }
                this.aq = this.v + this.q;
                this.ar = this.w;
                if (this.aq - this.X >= -1 && this.aq - this.X <= 1 && this.ar - this.Y >= -1 && this.ar - this.Y <= 1 && (this.aq - this.X != 0 || this.ar - this.Y != 0) && this.m[this.s] >= this.x) {
                    this.al = this.ar * this.U + this.aq - this.ac;
                    if (this.al >= 0 && this.al < this.W) {
                        this.aY[this.ar * this.U + this.aq - this.ac] = 127;
                    }
                }
                this.aj = this.Y * this.U + this.ac;
                if (this.X <= this.Z) {
                    this.aj = this.Y * this.U + this.aC;
                    this.ak = (this.aa + 1) * this.U - 1 - this.aD;
                } else {
                    this.aj = (this.Y + 1) * this.U - 1 - this.aD;
                    this.ak = this.aa * this.U + this.aC;
                }
                this.q[this.s] = 0;
                this.r[this.s] = 0;
                if (this.aj == this.ak) {
                    this.E = true;
                } else {
                    this.x();
                    if (this.E) {
                        this.al = 1;
                        while (this.al < this.af && this.q[this.s] < 20) {
                            this.a[this.s][this.al - 1] = (short)(this.ac + this.ac[this.al] % this.U);
                            this.e[this.s][this.al - 1] = (byte)(this.ac[this.al] / this.U);
                            byte by = this.s;
                            this.q[by] = (byte)(this.q[by] + 1);
                            ++this.al;
                        }
                    }
                }
            } else {
                this.q[this.s] = 0;
                this.r[this.s] = 0;
                this.E = false;
            }
            this.F = false;
            return;
        }
        catch (Exception exception) {
            this.E = false;
            return;
        }
    }

    final void x() {
        try {
            this.E = false;
            this.al = 0;
            while (this.al < this.W) {
                this.f[this.al] = this.ai;
                this.ah = this.aj - this.al;
                if ((this.ah == 1 || this.ah == -1) && this.aj / this.U == this.al / this.U || this.ah == this.U || this.ah == -this.U) {
                    this.f[this.al] = this.aY[this.al];
                } else if (this.ah == 0) {
                    this.f[this.al] = 0;
                }
                this.g[this.al] = -1;
                this.h[this.al] = -1;
                ++this.al;
            }
            this.g[this.aj] = 0;
            this.h[0] = this.aj;
            this.an = 0;
            while (this.an < this.W) {
                this.ao = this.ai;
                this.al = 0;
                while (this.al < this.W) {
                    if (this.g[this.al] == -1 && this.f[this.al] < this.ao) {
                        this.ao = this.f[this.al];
                        this.ap = this.al;
                    }
                    ++this.al;
                }
                this.g[this.ap] = 0;
                if (this.ap % this.U != 0) {
                    this.S = this.aY[this.ap - 1];
                    if (this.f[this.ap - 1] > this.f[this.ap] + this.S) {
                        this.f[this.ap - 1] = this.f[this.ap] + this.S;
                        this.h[this.ap - 1] = this.ap;
                    }
                }
                if (this.ap % this.U != this.U - 1) {
                    this.S = this.aY[this.ap + 1];
                    if (this.f[this.ap + 1] > this.f[this.ap] + this.S) {
                        this.f[this.ap + 1] = this.f[this.ap] + this.S;
                        this.h[this.ap + 1] = this.ap;
                    }
                }
                if (this.ap - this.U >= 0) {
                    this.S = this.aY[this.ap - this.U];
                    if (this.f[this.ap - this.U] > this.f[this.ap] + this.S) {
                        this.f[this.ap - this.U] = this.f[this.ap] + this.S;
                        this.h[this.ap - this.U] = this.ap;
                    }
                }
                if (this.ap + this.U < this.W) {
                    this.S = this.aY[this.ap + this.U];
                    if (this.f[this.ap + this.U] > this.f[this.ap] + this.S) {
                        this.f[this.ap + this.U] = this.f[this.ap] + this.S;
                        this.h[this.ap + this.U] = this.ap;
                    }
                }
                ++this.an;
            }
            this.an = 0;
            this.am = this.ak;
            while (this.am != -1) {
                this.f[this.an++] = this.am;
                this.am = this.h[this.am];
            }
            this.f[this.an] = this.aj;
            this.af = 0;
            this.ag = 0;
            this.al = this.an;
            while (this.al >= 0) {
                if (this.al == this.an || this.ac[this.af - 1] != this.f[this.al]) {
                    this.ac[this.af] = (short)this.f[this.al];
                    if (this.al < 20) {
                        this.ag += this.aY[this.ac[this.af]];
                    }
                    ++this.af;
                }
                --this.al;
            }
            if (this.ag < 127) {
                this.E = true;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void y() {
        this.R = 1;
        if (this.Q < 0) {
            this.Q *= -1;
            this.R = -1;
            return;
        }
        if (this.Q == 0) {
            this.R = 0;
        }
    }

    public c(Wasteland wasteland) {
        super(false);
        this.b = (byte)50;
        byte[] byArray = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray2 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray3 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray4 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray5 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray6 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.c = 0;
        this.d = (byte)2;
        this.a = new byte[]{44, 22, 11, 0, 0, 0, 0, 0, 0, 0};
        this.b = new byte[]{64, 32, 11, 0, 0, 0, 0, 0, 0, 0};
        this.c = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.r = false;
        this.s = false;
        this.g = 1;
        this.h = 1;
        this.u = false;
        this.v = false;
        this.w = false;
        this.a = this.getGraphics();
        this.e = 0;
        this.f = 0;
        this.i = (short)128;
        this.j = (short)176;
        this.k = 0;
        this.i = 0;
        this.m = (short)610;
        this.p = 0;
        this.j = 0;
        this.q = (short)11;
        this.r = (short)11;
        this.k = 0;
        this.t = (short)-4;
        this.C = 0;
        this.D = 0;
        this.a = new byte[n][1007];
        this.b = new byte[n][1007];
        this.u = 0;
        this.n = (byte)2;
        this.a = new Image[127];
        this.a = new Random(123456L);
        this.I = 0;
        this.o = 1;
        this.x = (short)40;
        this.J = 0;
        this.y = (short)4;
        this.p = 0;
        this.a = new int[]{0, -8, -8, 8, 8};
        this.b = new int[]{0, -4, 4, 4, -4};
        byte[] byArray7 = new byte[]{0, 17, 30, 39, 44};
        this.q = (byte)30;
        this.r = (byte)30;
        this.s = 0;
        this.t = 0;
        this.u = (byte)-100;
        this.v = 0;
        this.e = new byte[]{0, -1, 1, -1, 1, 1, 1, 1, 1};
        this.f = new byte[]{0, -1, 1, 1, 1, 1, 1, -1, 1};
        this.g = new byte[]{8, 7, 6, 5, 4, 3, 2, 1};
        this.c = new byte[][]{{0, 1, 3, 5, 7, 7, 5, 3, 1}, {0, 1, 3, 6, 8, 6, 3, 1}, {0, 2, 5, 7, 6, 3, 1}, {0, 2, 5, 8, 5, 2}, {0, 2, 6, 6, 2}};
        this.d = new byte[][]{{0, 0, 1, 2, 3, 4, 3, 2, 1}, {0, 1, 2, 3, 4, 3, 2, 1}, {0, 1, 2, 4, 3, 2, 0}, {0, 1, 3, 4, 2, 1}, {0, 1, 3, 3, 1}};
        this.g = new short[31];
        this.h = new byte[31];
        this.i = new byte[31];
        this.j = new byte[31];
        this.k = new byte[31];
        this.l = new byte[31];
        this.m = new byte[31];
        this.n = new byte[31];
        this.c = new int[31];
        this.o = new byte[31];
        this.p = new byte[31];
        this.q = new byte[31];
        this.r = new byte[31];
        this.a = new short[31][20];
        this.e = new byte[31][20];
        this.s = new byte[31];
        this.t = new byte[31];
        this.u = new byte[31];
        this.v = new byte[31];
        this.w = new byte[31];
        this.d = new int[31];
        this.h = new short[31];
        this.x = new byte[31];
        this.i = new short[31];
        this.y = new byte[31];
        this.z = new byte[31];
        this.A = new byte[31];
        this.B = new byte[31];
        this.C = new byte[31];
        this.e = new int[31];
        this.D = new byte[31];
        this.E = new byte[31];
        this.F = new byte[31];
        this.G = new byte[31];
        this.H = new byte[31];
        this.I = new byte[31];
        this.J = new byte[31];
        this.K = new byte[31];
        this.j = new short[31];
        this.L = new byte[31];
        this.M = new byte[31];
        this.k = new short[31];
        this.N = new byte[31];
        this.O = new byte[31];
        this.l = new short[31];
        this.P = new byte[31];
        this.Q = new byte[31];
        this.R = new byte[31];
        this.S = new byte[31];
        this.T = new byte[31];
        this.U = new byte[31];
        this.V = new byte[31];
        this.m = new short[31];
        this.W = new byte[31];
        this.X = new byte[31];
        this.a = new String[]{"Dragon", "Lakosta", "Tiran", "Gorbis", "Shaman", "Avuza", "Kasuk", "Sharoid", "Liters", "Kidal", "Rotor", "Dinamo", "Kilo", "Novik", "Zapal", "Granad", "Stupor", "Rakuza", "Noise", "Gospodin", "Absolut", "Razum", "Krater", "Spigel", "Rurick", "Giron", "Corul", "Mizon", "Dino", "Bishep", "Jocker"};
        this.b = new short[][]{{10, 10, 10, 10, 10, 10, 10, 10}, {10, 10, 10, 10, 10, 10, 10, 10}, {12, 12, 12, 12, 12, 12, 12, 12}, {11, 10, 11, 10, 11, 10, 11, 10}, {8, 8, 8, 8, 8, 8, 8, 8}, {13, 12, 13, 12, 13, 12, 13, 12}, {11, 10, 11, 10, 11, 10, 11, 10}, {5, 5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5, 5}};
        this.c = new short[][]{{0, 24, 44, 68, 86, 110, 130, 154, 172}, {0, 25, 45, 70, 88, 113, 133, 158, 176}, {0, 22, 40, 62, 80, 102, 120, 142, 160}, {0, 26, 43, 68, 86, 111, 128, 154, 172}, {0, 21, 39, 59, 73, 93, 111, 132, 146}, {0, 24, 41, 65, 87, 111, 128, 152, 174}, {0, 30, 51, 81, 105, 135, 156, 186, 210}, {0, 10, 18, 28, 40, 50, 58, 68, 80}, {0, 10, 20, 30, 40, 50, 60, 70, 80}, {0, 10, 20, 30, 40, 50, 60, 70, 80}};
        this.d = new short[][]{{14, 14, 14, 14, 14, 14, 14, 14}, {14, 14, 14, 14, 14, 14, 14, 14}, {16, 16, 16, 16, 16, 16, 16, 16}, {13, 13, 13, 13, 13, 13, 13, 13}, {12, 12, 12, 12, 12, 12, 12, 12}, {18, 18, 18, 18, 18, 18, 18, 18}, {16, 15, 15, 16, 15, 15, 16, 14}, {10, 10, 10, 10, 10, 10, 10, 10}, {9, 9, 9, 9, 9, 9, 9, 9}, {8, 8, 8, 8, 8, 8, 8, 8}};
        this.e = new short[][]{{11, 34, 55, 76, 97, 119, 141, 162}, {11, 34, 57, 78, 99, 122, 145, 166}, {10, 30, 50, 70, 90, 110, 130, 150}, {11, 32, 54, 76, 98, 120, 141, 162}, {8, 27, 47, 65, 83, 103, 122, 138}, {10, 30, 51, 75, 99, 120, 140, 162}, {14, 39, 65, 92, 119, 145, 170, 197}, {4, 13, 22, 33, 44, 53, 62, 73}, {4, 14, 24, 34, 44, 54, 64, 74}, {4, 14, 24, 34, 44, 54, 64, 74}};
        this.f = new short[][]{{17}, {13}, {13}, {17}};
        this.g = new short[][]{{0}, {17}, {30}, {43}};
        this.h = new short[][]{{0, 18, 36, 54, 72}, {0, 29, 58, 87, 115}, {0, 29, 58, 87, 115}, {0, 18, 36, 54, 72}};
        this.i = new short[][]{{9, 9, 9, 9}, {2, 2, 2, 2}, {2, 2, 2, 2}, {9, 9, 9, 9}};
        this.j = new short[][]{{17, 35, 53, 71}, {17, 46, 75, 104}, {11, 40, 69, 98}, {0, 18, 36, 54, 72}};
        this.a = new String[][]{{"\u0422\u0422-\u043b\u043e\u0433\u0438\u043a\u0430", "\u041a\u041c\u041e\u041f-\u043b\u043e\u0433\u0438\u043a\u0430", "\u0411\u0418\u041e-\u043b\u043e\u0433\u0438\u043a\u0430"}, {"\u041f\u0443\u043b\u0435\u043c\u0435\u0442", "\u041b\u0430\u0437\u0435\u0440", "\u0420\u0430\u043a\u0435\u0442\u043e\u043c\u0435\u0442", "\u041f\u0443\u0448\u043a\u0430"}, {"\u041a\u043e\u043b\u0435\u0441\u0430", "\u0413\u0443\u0441\u0435\u043d\u0438\u0446\u044b", "\u0410\u043d\u0442\u0438\u0433\u0440\u0430\u0432"}};
        this.f = new byte[][]{{15, 10, 5}, {15, 25, 35, 50}, {10, 35, 20}};
        this.g = new byte[][]{{1, 0, 0, 2, 2, 1, 4, 2, 6}, {2, 1, 0, 4, 6, 2, 7, 3, 4, 10, 6, 8}, {2, 1, 0, 9, 3, 2, 9, 6, 8}};
        String[] stringArray = new String[]{"\u0421\u041a\u041e\u0420\u041e\u0421\u0422\u042c", "\u041f\u0420\u041e\u0425\u041e\u0414\u0418\u041c\u041e\u0421\u0422\u042c", "\u0418\u0421\u041a. \u0418\u041d\u0422\u0415\u041b\u041b\u0415\u041a\u0422", "\u0421\u0418\u041b\u0410 \u0423\u0414\u0410\u0420\u0410", "\u0421\u041a\u041e\u0420\u041e\u0421\u0422\u042c \u041e\u0413\u041d\u042f", "\u0411\u0420\u041e\u041d\u042f", "\u0420\u0415\u0421\u0423\u0420\u0421\u042b"};
        this.b = new String[]{"\u0415\u0414\u0418\u041d\u0418\u0426\u042b", "\u0411\u0410\u0417\u0410", "\u041c\u0415\u0422. \u0417\u0410\u0412\u041e\u0414", "\u042d\u041b\u0415\u041a\u0422\u0420\u041e\u0421\u0422.", "\u0425\u0418\u041c. \u0417\u0410\u0412\u041e\u0414", "\u0420\u041e\u0411\u041e\u0422", "\u0412\u0420\u0415\u041c\u042f", "\u041e\u041f\u0415\u0420\u0410\u0426\u0418\u0418"};
        this.K = 0;
        this.L = 0;
        this.Y = new byte[]{0, 0, 0, 0};
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.x = true;
        this.Z = new byte[]{5, 15, 18, 27};
        this.aa = new byte[]{5, 5, 8, 13};
        this.ab = new byte[]{4, 17, 15, 20};
        this.ac = new byte[]{1, 18, 19, 23};
        this.ad = new byte[]{5, 17, 20, 27};
        this.ae = new byte[]{9, 18, 21, 31};
        this.af = new byte[]{13, 17, 22, 35};
        this.ag = new byte[]{39, 42, 45, 45};
        this.ah = new byte[]{1, 0, 0, 2};
        this.ai = new byte[]{10, 10, 13, 10};
        this.aj = new byte[]{10, 10, 2, 10};
        this.ak = new byte[]{40, 0, 20, 60};
        this.al = new byte[]{32, 0, 11, 32};
        this.am = new byte[]{4, 2, 10, 4};
        this.an = new byte[]{-5, 0, 0, 30};
        this.ao = new byte[]{-7, 0, -2, 0};
        this.ap = new byte[]{23, 13, 38, 38};
        this.aq = new byte[]{27, 28, 50, 50};
        this.ar = new byte[]{3, 3, 5, 5};
        this.as = new byte[]{6, 8, -4, -4};
        this.at = new byte[]{0, -8, 0, 0};
        this.au = new byte[]{-13, -13, -17, -17};
        this.av = new byte[]{-4, -21, -22, -5};
        this.n = new short[]{0, 60, 120, 180, 240};
        this.o = new short[]{0, 32, 64, 96, 128};
        this.p = new short[]{0, 26, 53, 79, 106, 136, 172, 194};
        this.aw = new byte[]{0, 4, 5, 6, 3, 4, 5, 6, 2, 4, 5, 6, 1, 4, 5, 6};
        short[] sArray = new short[]{16, 18, -5, -4};
        short[] sArray2 = new short[]{-14, -23, -25, -14};
        this.q = d.r;
        this.r = d.s;
        this.s = d.t;
        this.t = d.u;
        this.u = d.v;
        this.v = d.w;
        this.z = this.t[1];
        this.w = new short[]{50, 53, 56, 59};
        this.E = 0;
        this.F = 1;
        this.G = 0;
        this.H = 0;
        this.y = true;
        this.I = (byte)10;
        this.J = 0;
        this.K = (byte)8;
        this.A = 0;
        this.B = 0;
        this.x = d.B;
        this.y = d.C;
        this.z = d.D;
        this.A = d.E;
        this.B = d.F;
        this.c = new String[]{"\u041d\u043e\u0432\u0430\u044f \u0438\u0433\u0440\u0430", "\u0418\u043d\u0441\u0442\u0440\u0443\u043a\u0446\u0438\u044f", "\u041f\u0440\u043e\u0434\u043e\u043b\u0436\u0438\u0442\u044c \u0438\u0433\u0440\u0443", "\u041b\u0435\u0433\u0435\u043d\u0434\u0430", "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438", "\u041e\u0431 \u0418\u0433\u0440\u0435", "\u0412\u044b\u0439\u0442\u0438 \u0438\u0437 \u0438\u0433\u0440\u044b"};
        this.d = new String[]{"\u0423\u0449\u0435\u043b\u044c\u0435", "\u041f\u0440\u043e\u0440\u044b\u0432", "\u0412\u0440\u0430\u0433 \u0432 \u0442\u044b\u043b\u0443"};
        this.e = new String[]{"\u041f\u0440\u043e\u0434\u043e\u043b\u0436\u0438\u0442\u044c", "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c", "\u0417\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c", "\u0417\u0430\u0434\u0430\u043d\u0438\u0435", "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438", "\u0412\u044b\u0439\u0442\u0438 \u0432 \u043c\u0435\u043d\u044e"};
        this.L = 0;
        this.f = new String[]{"", "\u041d\u0435\u0442 \u0437\u0430\u043f\u0438\u0441\u0435\u0439", "\u041d\u0435\u0442 \u043c\u0435\u0441\u0442\u0430", "\u041c\u0438\u0441\u0441\u0438\u044f \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430!", "\u041c\u0438\u0441\u0441\u0438\u044f \u043f\u0440\u043e\u0432\u0430\u043b\u0435\u043d\u0430!", "\u0421\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u0435...", "\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430..."};
        this.C = d.G;
        this.D = d.H;
        this.g = new String[]{"", "\u041d\u0435\u0442", "\u0414\u0430"};
        this.A = false;
        this.B = true;
        this.C = true;
        this.h = new String[]{"\u0414\u0432\u0438\u0436. \u043c\u0435\u043d\u044e", "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u0437\u0432\u0443\u043a\u0430", "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0438\u0433\u0440\u044b", "\u0421\u043b\u043e\u0436\u043d\u043e\u0441\u0442\u044c", "\u041d\u0430\u0437\u0430\u0434"};
        this.i = d.a;
        this.M = 1;
        this.G = 1;
        this.K = (short)114;
        this.L = (short)139;
        this.E = d.a;
        this.F = d.b;
        this.G = d.c;
        this.H = d.d;
        this.I = d.e;
        this.J = d.f;
        this.K = d.g;
        this.L = d.h;
        this.M = d.i;
        this.N = d.j;
        this.O = d.k;
        this.az = new byte[]{0, 0, 0};
        this.P = d.l;
        this.Q = d.m;
        this.R = d.n;
        this.S = d.o;
        this.j = new String[]{"\u0417\u0430\u0434\u0430\u043d\u0438\u0435", "\u0417\u0430\u0445\u0432\u0430\u0442", "\u0423\u043d\u0438\u0447\u0442\u043e\u0436\u0435\u043d\u0438\u0435", "\u041c\u0430\u0440\u0448", "\u041e\u0445\u0440\u0430\u043d\u0430", "\u041d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435:"};
        this.k = new String[]{"\u0417\u0430\u0445\u0432\u0430\u0442 \u0432\u0441\u0435\u0445 \u0441\u043e\u043e\u0440\u0443\u0436.", "\u0417\u0430\u0445\u0432\u0430\u0442 \u043c\u0435\u0442. \u0437\u0430\u0432\u043e\u0434\u043e\u0432", "\u0417\u0430\u0445\u0432\u0430\u0442 \u044d\u043b\u0435\u043a\u0442\u0440\u043e\u0441\u0442\u0430\u043d\u0446\u0438\u0439", "\u0417\u0430\u0445\u0432\u0430\u0442 \u0445\u0438\u043c. \u0437\u0430\u0432\u043e\u0434\u043e\u0432", "\u0417\u0430\u0445\u0432\u0430\u0442 \u0431\u0430\u0437"};
        this.l = new String[]{"\u0423\u043d\u0438\u0447\u0442. \u0432\u0440\u0430\u0436. \u0440\u043e\u0431\u043e\u0442\u043e\u0432", "\u0423\u043d\u0438\u0447\u0442. \u0432\u0440\u0430\u0436. \u0437\u0430\u0432\u043e\u0434\u043e\u0432", "\u0423\u043d\u0438\u0447\u0442.  \u0432\u0440\u0430\u0436. \u0431\u0430\u0437", "\u0423\u043d\u0438\u0447\u0442. \u043d\u0435\u0439\u0442\u0440. \u0437\u0430\u0432\u043e\u0434\u043e\u0432", "\u0423\u043d\u0438\u0447\u0442.  \u043d\u0435\u0439\u0442\u0440. \u0431\u0430\u0437", "\u0423\u043d\u0438\u0447\u0442. \u0432\u0441\u0435\u0445 \u0441\u043e\u043e\u0440\u0443\u0436."};
        this.m = new String[]{"\u041e\u0445\u0440\u0430\u043d\u0430 \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u0438", "\u041c\u0430\u0440\u0448 \u043d\u0430 \u0437\u0430\u043f\u0430\u0434", "\u041c\u0430\u0440\u0448 \u043d\u0430 \u0432\u043e\u0441\u0442\u043e\u043a"};
        this.aA = new byte[]{0, 0, 0, 0, 0, 0};
        this.T = d.p;
        this.U = d.q;
        this.h = d.c;
        this.i = d.d;
        this.j = d.e;
        this.k = d.f;
        this.l = d.g;
        this.m = new byte[][]{{12, 16, 28}, {12, 12, 20}};
        this.n = new byte[][]{{32, 26}, {20, 20}};
        this.o = new byte[][]{{10, 10}, {12, 16}, {10, 8}};
        this.p = new byte[][]{{12, 24}, {22, 14}};
        this.q = new byte[][]{{10, 8}, {6, 6}};
        this.r = new byte[][]{{80}};
        (new byte[1][])[0] = new byte[]{0};
        this.s = new byte[][]{{8, 10}, {8, 12}};
        this.t = new byte[][]{{8, 8}, {6, 8}};
        this.u = new byte[][]{{6}};
        this.v = new byte[][]{{20, 14}, {18, 10}};
        this.w = new byte[][]{{8, 12}, {8, 8}};
        this.x = new byte[][]{{12}};
        this.y = new byte[][]{{6, 26, 28}, {0, 26, 22}};
        this.z = new byte[][]{{28, 28, 28}, {28, 28, 28}, {8, 28, 22}};
        this.A = new byte[][]{{0}};
        this.B = new byte[][]{{5}};
        this.C = new byte[][]{{6}};
        this.D = new byte[][]{{6}};
        this.E = new byte[][]{{5}};
        this.F = new byte[][]{{14}};
        this.G = new byte[][]{{18}};
        this.H = new byte[][]{{16}};
        this.I = new byte[][]{{0}};
        this.J = new byte[][]{{4, 4}, {4, 4}};
        this.K = new byte[][]{{4, 4}, {4, 4}};
        this.L = new byte[][]{{4}};
        this.M = new byte[][]{{2, 2}, {2, 2}};
        this.N = new byte[][]{{2, 2}, {2, 2}};
        this.O = new byte[][]{{2}};
        this.P = new byte[][]{{80}};
        this.V = d.Q;
        this.W = d.R;
        this.aC = d.c;
        this.aD = d.d;
        this.aE = d.e;
        this.aF = d.f;
        this.aG = d.g;
        this.aH = d.h;
        this.aI = d.i;
        this.aJ = d.j;
        this.aK = d.k;
        this.aL = d.l;
        this.X = d.S;
        this.aM = d.m;
        this.a = new byte[][][]{this.h, this.j, this.l, this.k, this.i, this.m, this.n, this.o, this.q, this.p, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.A, this.A, this.A, this.A, this.A, this.A, this.A, this.A, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.r};
        this.Q = new byte[][]{{0, 0, 12, 12, 0, 0, 0, 0, 12}, {10, 0, 0, 0, 10, 0, 10, 0, 12}, {0, 0, 11, 0, 11, 0, 12, 0, 0}, {11, 0, 0, 0, 0, 0, 0, 10, 0}, {12, 12, 10, 0, 11, 0, 10, 0, 12}};
        this.R = new byte[][]{{0, 0, 0, 12}, {0, 11, 0, 0}, {0, 0, 10, 0}};
        this.S = new byte[][]{{0, 0, 0, 0, 12}, {11, 0, 10, 0, 12}, {10, 0, 12, 0, 0}, {0, 0, 12, 11, 0}};
        this.T = new byte[][]{{0, 0, 0, 0}, {10, 0, 11, 0}, {12, 12, 0, 0}, {0, 12, 10, 0}};
        this.U = this.R;
        this.Y = new short[100];
        this.aN = new byte[100];
        this.Z = new short[100];
        this.aO = new byte[100];
        this.aP = new byte[100];
        this.aa = new short[100];
        this.aQ = new byte[100];
        this.aR = new byte[100];
        this.n = new String[]{"", "\u041c\u0435\u0442\u0430\u043b\u043b\u0443\u0440\u0433\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0437\u0430\u0432\u043e\u0434", "\u0425\u0438\u043c\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0437\u0430\u0432\u043e\u0434", "\u042d\u043b\u0435\u043a\u0442\u0440\u043e\u0441\u0442\u0430\u043d\u0446\u0438\u044f", "\u0410\u043b\u044c\u0444\u0430", "\u0421\u0438\u0433\u043c\u0430", "\u041a\u043e\u043d\u0443\u0441", "\u0426\u0435\u043d\u0442\u0443\u0440", "\u041e\u043c\u0435\u0433\u0430", "\u0428\u0442\u0430\u0437\u0438", "\u0413\u0438\u043d\u0435\u0441", "\u0421\u0438\u0442\u0440\u043e\u043d", "\u0411\u0435\u0442\u0430"};
        this.ab = new short[]{2, 63, 73, 83, 93, 98, 106, 114, 139};
        this.aS = new byte[]{-48, -98, -93, -88, -83, -97, -93, -89, -29};
        this.aT = new byte[]{34, 13, 13, 13, 13, 13, 13, 13, 27};
        this.aU = new byte[]{37, 22, 22, 22, 22, 22, 22, 22, 47};
        this.N = 0;
        this.O = 0;
        this.k = new short[][]{{0, 4, 5, 9, 13, 17, 21, 25, 28, 32, 36, 40, 44, 48, 52, 56, 60, 64, 68, 69, 72, 76, 79, 84, 88, 92, 96, 100, 104, 108, 111, 115, 119, 124, 128, 132, 136}, {0, 4, 8, 12, 15, 19, 23, 28, 32, 36, 40, 44, 48, 53, 57, 61, 65, 69, 73, 76, 80, 85, 89, 93, 97, 102, 107, 112, 118, 122, 126, 132, 136}, {0, 3, 4, 7, 10, 13, 16, 19, 22, 25, 28, 31, 32, 33, 34, 35, 36, 39, 42, 46, 51, 54, 56, 58, 60, 62, 63, 66, 71, 76, 81, 86, 91, 96, 101}};
        this.aV = new byte[]{1, 3, 7, 5, 3, 5, 1, 7, 5, 7, 3, 1, 7, 1, 5, 3};
        this.aW = new byte[]{3, 6, 9};
        byte[] byArray8 = new byte[]{1, 2, 3};
        this.aX = new byte[]{1, 2, 3};
        this.V = d.a;
        this.W = d.b;
        this.S = 12;
        this.T = 9;
        this.aY = new byte[this.S * this.T];
        this.U = 12;
        this.V = 9;
        this.W = this.U * this.V;
        this.E = false;
        this.R = 0;
        this.F = false;
        this.G = false;
        this.S = 0;
        this.aZ = new byte[]{0, 3, 2, 1, 4, 5, 6, 7, 8, 1, 0, 4, 2, 3, 5, 6, 7, 8, 2, 1, 3, 0, 4, 5, 6, 7, 8, 3, 2, 4, 1, 5, 0, 6, 7, 8, 4, 3, 5, 2, 6, 1, 7, 0, 8, 5, 4, 6, 3, 7, 2, 8, 1, 0, 6, 5, 7, 4, 8, 3, 2, 1, 0, 7, 5, 8, 6, 4, 3, 2, 1, 0, 8, 5, 6, 7, 4, 3, 2, 1, 0};
        this.ac = new short[this.W];
        this.af = 0;
        this.ag = 0;
        this.ah = 0;
        this.S = 0;
        this.ai = 2000;
        this.f = new int[this.S * this.T];
        this.g = new int[this.S * this.T];
        this.h = new int[this.S * this.T];
        this.aj = 0;
        this.ak = 0;
        this.al = 0;
        this.am = 0;
        this.an = 0;
        this.ap = 0;
        this.av = -1;
        this.aw = -1;
        this.I = false;
        this.J = false;
        this.T = 0;
        this.W = 0;
        this.X = 0;
        this.M = false;
        this.Z = 0;
        this.ai = 0;
        this.aj = 1;
        this.ak = (byte)2;
        this.aK = 0;
        this.aL = 1;
        this.aM = 0;
        this.R = false;
        this.am = 0;
        this.X = new byte[5][200];
        this.Y = new byte[5][200];
        this.i = new int[5];
        this.j = new int[5];
        this.k = new int[5];
        this.l = new int[5];
        this.m = new int[5];
        this.n = new int[5];
        this.o = new int[5];
        this.p = new int[5];
        this.bb = new byte[5];
        this.a = new boolean[5];
        this.b = new boolean[5];
        this.c = new boolean[5];
        byte[] byArray9 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray10 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray11 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] byArray12 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.bc = new byte[15];
        this.aV = 0;
        this.bb = 0;
        this.bc = 0;
        this.a = new StringBuffer(120);
        this.bU = 1;
        this.ad = false;
        this.a = wasteland;
    }

    public final void z() {
        this.e();
        this.ae = true;
        Thread thread = new Thread(this);
        thread.start();
    }

    public final void run() {
        try {
            if (!this.a) {
                this.A();
                this.a = true;
            }
            while (this.ae) {
                this.af = false;
                this.a.setClip(0, 0, (int)this.e, (int)this.f);
                this.a.setColor(0);
                this.a.fillRect(0, 0, (int)this.e, (int)this.f);
                try {
                    if (this.a[69] != null) {
                        this.a.drawImage(this.a[69], this.g + (this.i - this.a[69].getWidth()) / 2, this.h + (this.j - this.a[69].getHeight()) / 2, 20);
                    }
                }
                catch (Exception exception) {}
                this.flushGraphics(0, 0, this.e, this.f);
                this.a.a();
                this.G = 0;
                this.K();
                if (this.af) {
                    this.a.b();
                }
                while (this.af) {
                    while (this.e) {
                        this.b = (short)1000;
                        this.M();
                    }
                    this.b = System.currentTimeMillis();
                    if (this.g == 1 && this.b[6] == 0 && this.b[7] == 0 || this.g == 2 && this.b[6] == 0 && this.v && this.u || this.g == 3 && this.b[6] == 0 && this.b[7] == 0 && this.w) {
                        this.a.a();
                        this.L = (byte)3;
                        this.H = (byte)3;
                        this.G = (byte)9;
                        this.K();
                        this.b = (short)200;
                        this.M();
                        this.g = (byte)(this.g + 1);
                        this.y = false;
                        this.G = (byte)6;
                        if (this.g >= 4) {
                            this.J = (byte)6;
                            this.K();
                            this.af = false;
                            this.g = 1;
                            break;
                        }
                        this.h = this.g;
                        if (this.g == 2) {
                            this.J = (byte)4;
                        } else if (this.g == 3) {
                            this.J = (byte)5;
                        }
                        this.K();
                        this.P();
                        this.a.b();
                    } else if (this.a[6] == 0 && this.a[7] == 0 || this.a[6] == 1 && this.a[7] == 0 && this.a[3] == 0 && this.a[0] < 5 && this.a[4] == 0 && this.a[1] < 3) {
                        this.a.a();
                        this.L = (byte)4;
                        this.H = (byte)3;
                        this.G = (byte)9;
                        this.K();
                        this.b = (short)200;
                        this.M();
                        this.af = false;
                        break;
                    }
                    if (this.o != 2) {
                        this.D();
                    } else if (this.o == 2 && this.n[this.q] <= 1) {
                        this.I();
                    }
                    this.N();
                    this.E();
                    this.C();
                    this.am = (byte)100;
                    this.a(this.a);
                    ++this.a;
                    if ((long)this.a >= this.d) {
                        this.i();
                        this.d = this.a + 50;
                    }
                    if (this.e <= this.a) {
                        this.e += this.c;
                        this.M = 0;
                        while (this.M <= 2) {
                            int n = this.M;
                            this.a[n] = (byte)(this.a[n] + this.a[this.M + 3]);
                            if (this.a[this.M] > 99) {
                                this.a[this.M] = 99;
                            }
                            ++this.M;
                        }
                    }
                    if (this.f <= this.a) {
                        this.f += this.d;
                        this.M = 0;
                        while (this.M <= 2) {
                            int n = this.M;
                            this.b[n] = (byte)(this.b[n] + this.b[this.M + 3]);
                            if (this.b[this.M] > 99) {
                                this.b[this.M] = 99;
                            }
                            ++this.M;
                        }
                    }
                    this.c = System.currentTimeMillis();
                    this.a = this.c - this.b;
                    if (this.c) {
                        this.h = (int)(this.a * 100L / (long)this.a);
                        this.b = Integer.toString(this.h) + "%";
                        this.l = this.a.getFont().stringWidth(this.b) + 2;
                        this.m = this.a.getFont().getHeight();
                        this.a.setColor(0);
                        this.a.setClip(0, 0, (int)this.e, (int)this.f);
                        this.a.drawRect(this.e - this.l, this.f - this.m, this.l, this.m);
                        this.a.drawString(this.h + "%", (int)this.e, (int)this.f, 40);
                    }
                    if (this.c) {
                        this.flushGraphics(0, 0, this.e, this.f);
                    } else {
                        this.flushGraphics(this.g, this.h, this.i, this.j);
                    }
                    try {
                        this.a = (short)((long)this.a - this.a);
                        if (this.a < 0L) {
                            this.a = 0L;
                        }
                        Thread.sleep(this.a);
                    }
                    catch (InterruptedException interruptedException) {}
                    if (this.l) {
                        this.l = false;
                        this.G = (byte)3;
                        this.K();
                    } else if (this.k) {
                        this.k = false;
                        this.G = (byte)7;
                        this.K();
                    }
                    this.r = (byte)30;
                    this.R = this.b[this.w][this.v + this.q];
                    this.P = this.a[this.w][this.v + this.q];
                    this.M = 59;
                    if (this.c) {
                        this.M = 74;
                    }
                    if (this.R >= 45 && this.R <= this.M) {
                        this.u = this.s = (byte)(this.R - 45);
                        this.r = this.s;
                        if (this.m[this.s] > this.x) {
                            this.x = (short)(this.x + 30);
                        }
                        if (this.o != 2 && this.m[this.s] == this.x && this.k == 0 && this.p == 0) {
                            if (this.s < 15) {
                                this.n[this.s] = 0;
                                this.q = this.s;
                                this.r = (byte)30;
                                this.o = (byte)2;
                                this.G = (byte)2;
                                this.J();
                                this.v[this.s] = 0;
                            } else {
                                this.E = 1;
                            }
                        } else {
                            this.E = this.z > 0 ? (byte)1 : 1;
                        }
                        if (this.z < 1) {
                            this.z = 0;
                        }
                    } else if (this.o != 2 && this.a[this.w][this.v + this.q] == 100 && this.x == this.b[this.w][this.v + this.q] * 2 && this.k == 0 && this.p == 0 && this.b[this.w + 2][this.v + this.q - 1] == -10) {
                        this.o = (byte)3;
                        this.G = 1;
                        this.J();
                    } else if (this.P >= 0) {
                        if (this.z == 0) {
                            this.E = 0;
                            this.z = (short)(this.z + 1);
                        } else {
                            this.E = this.z < this.t[1] ? (byte)0 : 0;
                        }
                    }
                    if (this.P < 0 && (this.R < 45 || this.R > 74)) {
                        this.E = (byte)2;
                        this.u = this.P;
                    }
                    if (this.E == 0) {
                        this.z = (short)(this.z * 2);
                        if (this.z >= this.t[1]) {
                            this.v = (byte)-100;
                            this.z = this.t[1];
                            this.v = (byte)-100;
                            this.am = (byte)2;
                            this.aG = 0;
                            this.aH = 0;
                            this.aM = 3;
                            this.R();
                        }
                    } else if (this.z > 0) {
                        this.z = (short)(this.z / 2);
                        if (this.z < 1) {
                            this.z = 0;
                        }
                        this.n[2] = 0;
                        this.p[2] = 2;
                    } else if (this.z == 0) {
                        this.p[2] = 1;
                    }
                    if (this.z <= this.t[1]) continue;
                    this.z = this.t[1];
                }
                System.gc();
            }
            System.gc();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void A() {
        try {
            this.isDoubleBuffered();
            this.e = (short)this.getWidth();
            this.f = (short)this.getHeight();
            this.a = (byte)4;
            this.i = (short)128;
            this.j = (short)128;
            this.n = (byte)2;
            s = d.a;
            this.t = (short)-2;
            this.a = d.a;
            this.j = (byte)16;
            this.k = 0;
            this.d = d.a;
            this.B = (short)115;
            this.K = (short)114;
            this.L = (short)114;
            if (this.a == 2) {
                this.f = (short)208;
            } else if (this.a == 1 && this.f == 176) {
                this.a = 0;
            }
            if (this.e <= 208) {
                this.i = this.e;
                if (this.f != 130) {
                    this.j = this.f;
                }
            }
            this.g = (short)((this.e - this.i) / 2);
            this.h = (short)((this.f - this.j) / 2 - this.k);
            if (this.M == 0) {
                this.d = 180;
            } else if (this.M == 1) {
                this.d = 120;
            } else if (this.M == 2) {
                this.d = 60;
            }
            this.p = this.j;
            this.a.setClip(0, 0, (int)this.e, (int)this.f);
            this.a.setColor(0xFFFFFF);
            this.a.fillRect(0, 0, (int)this.e, (int)this.f);
            try {
                this.a[76] = Image.createImage((String)"/graphics/splash0.png");
                this.a.drawImage(this.a[76], this.g + (this.i - this.a[76].getWidth()) / 2, this.h + (this.j - this.a[76].getHeight()) / 2, 20);
            }
            catch (Exception exception) {}
            this.a[76] = null;
            this.flushGraphics(0, 0, this.e, this.f);
            this.M = 0;
            this.b = new short[(s - this.t) * n + this.M];
            this.c = new short[(s - this.t) * n + this.M];
            this.d = new short[(s - this.t) * n + this.M];
            this.e = new short[(s - this.t) * n + this.M];
            this.f = new short[(s - this.t) * n];
            try {
                short[] sArray = d.T;
                if (this.a != 8) {
                    this.a = new DataInputStream(this.getClass().getResourceAsStream("/graphics/file.dat"));
                    try {
                        this.b = System.currentTimeMillis();
                        this.D = true;
                        this.s = 0;
                        while (true) {
                            this.M = this.a.readByte();
                            if ((this.M & 0xFF) == 255) break;
                            this.N = this.a.readByte();
                            this.C = (short)((this.M & 0xFF) << 8 | this.N & 0xFF);
                            byte[] byArray = new byte[this.C];
                            this.a.read(byArray, 0, this.C);
                            System.gc();
                            if (this.b + 2000L < System.currentTimeMillis() && this.D) {
                                try {
                                    this.a.setClip(0, 0, (int)this.e, (int)this.f);
                                    this.a.setColor(0);
                                    this.a.fillRect(0, 0, (int)this.e, (int)this.f);
                                    this.a[69] = Image.createImage((String)"/graphics/splash.png");
                                    this.a.drawImage(this.a[69], this.g + (this.i - this.a[69].getWidth()) / 2, this.h + (this.j - this.a[69].getHeight()) / 2, 20);
                                }
                                catch (Exception exception) {}
                                this.flushGraphics(0, 0, this.e, this.f);
                                this.D = false;
                            }
                            try {
                                this.a[sArray[this.s]] = Image.createImage((byte[])byArray, (int)0, (int)this.C);
                            }
                            catch (Exception exception) {}
                            this.s = (byte)(this.s + 1);
                        }
                        this.a.close();
                    }
                    catch (Exception exception) {}
                    System.gc();
                } else {
                    this.a[31] = Image.createImage((String)"/graphics/chassis_green_1.png");
                    this.a[32] = Image.createImage((String)"/graphics/chassis_green_2.png");
                    this.a[33] = Image.createImage((String)"/graphics/chassis_green_3.png");
                    this.a[41] = Image.createImage((String)"/graphics/chassis_red_1.png");
                    this.a[42] = Image.createImage((String)"/graphics/chassis_red_2.png");
                    this.a[43] = Image.createImage((String)"/graphics/chassis_red_3.png");
                    this.a[34] = Image.createImage((String)"/graphics/body1.png");
                    this.a[35] = Image.createImage((String)"/graphics/body2.png");
                    this.a[36] = Image.createImage((String)"/graphics/body3.png");
                    this.a[37] = Image.createImage((String)"/graphics/body4.png");
                    this.a[38] = Image.createImage((String)"/graphics/head1.png");
                    this.a[39] = Image.createImage((String)"/graphics/head2.png");
                    this.a[40] = Image.createImage((String)"/graphics/head3.png");
                    this.a[76] = Image.createImage((String)"/graphics/base_left.png");
                    this.a[77] = Image.createImage((String)"/graphics/factory_m.png");
                    this.a[120] = Image.createImage((String)"/graphics/fac_signs.png");
                    this.a[81] = Image.createImage((String)"/graphics/rock1.png");
                    this.a[82] = Image.createImage((String)"/graphics/rock2.png");
                    this.a[86] = Image.createImage((String)"/graphics/ruins_big_1.png");
                    this.a[88] = Image.createImage((String)"/graphics/ruins_big_3.png");
                    this.a[89] = Image.createImage((String)"/graphics/building1.png");
                    try {
                        this.a.setClip(0, 0, (int)this.e, (int)this.f);
                        this.a.setColor(0);
                        this.a.fillRect(0, 0, (int)this.e, (int)this.f);
                        this.a[69] = Image.createImage((String)"/graphics/splash.png");
                        this.a.drawImage(this.a[69], this.g + (this.i - this.a[69].getWidth()) / 2, this.h + (this.j - this.a[69].getHeight()) / 2, 20);
                        this.a[69] = null;
                    }
                    catch (Exception exception) {}
                    this.flushGraphics(0, 0, this.e, this.f);
                    this.a[113] = Image.createImage((String)"/graphics/stones2.png");
                    this.a[116] = Image.createImage((String)"/graphics/stones5.png");
                    this.a[117] = Image.createImage((String)"/graphics/stones6.png");
                    this.a[44] = Image.createImage((String)"/graphics/panel128.png");
                    this.a[51] = Image.createImage((String)"/graphics/panel_r.png");
                    this.a[46] = Image.createImage((String)"/graphics/icons.png");
                    this.a[97] = Image.createImage((String)"/graphics/shadow.png");
                    this.a[101] = Image.createImage((String)"/graphics/cursor1.png");
                    this.a[102] = Image.createImage((String)"/graphics/signs.png");
                    this.a[60] = Image.createImage((String)"/graphics/rockets.png");
                    this.a[61] = Image.createImage((String)"/graphics/gun_fire.png");
                    this.a[62] = Image.createImage((String)"/graphics/mining_fire.png");
                    this.a[63] = Image.createImage((String)"/graphics/rocket_boom.png");
                    this.a[64] = Image.createImage((String)"/graphics/laser_boom.png");
                    this.a[65] = Image.createImage((String)"/graphics/mining_boom.png");
                    this.a[68] = Image.createImage((String)"/graphics/desert.png");
                    this.a[75] = Image.createImage((String)"/graphics/font.png");
                    this.a[47] = Image.createImage((String)"/graphics/base_inside.png");
                }
                this.a = new DataInputStream(this.getClass().getResourceAsStream("/text.dat"));
                this.C = this.a.readShort();
                this.ay = new byte[this.C];
                this.a.read(this.ay, 0, this.C);
                this.C = this.a.readShort();
                this.ax = new byte[this.C];
                this.a.read(this.ax, 0, this.C);
                this.a.close();
                try {
                    this.a = new a("phase_one.mid", "audio/midi");
                    this.a.a((byte)20);
                    this.a.b(this.b);
                }
                catch (Exception exception) {
                    this.a = null;
                }
                try {
                    this.b = new a("m_gun.wav", "audio/x-wav");
                    this.c = new a("laser.wav", "audio/x-wav");
                    this.d = new a("gun.wav", "audio/x-wav");
                    this.e = new a("warn.wav", "audio/x-wav");
                    this.f = new a("created.wav", "audio/x-wav");
                    this.b.b(this.b);
                    this.c.b(this.b);
                    this.d.b(this.b);
                    this.e.b(this.b);
                    this.f.b(this.b);
                }
                catch (Exception exception) {
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    this.f = null;
                }
                if (this.a[75].getHeight() != 63) {
                    this.ak = this.aj;
                }
            }
            catch (Exception exception) {}
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void B() {
        try {
            this.a.setColor(0xFFFFFF);
            this.a.setClip(0, 0, (int)this.e, (int)this.f);
            this.a.fillRect(0, 0, (int)this.e, (int)this.f);
            this.ae = false;
            this.af = false;
            this.Q();
            this.a.c();
            this.b.c();
            this.c.c();
            this.d.c();
            this.e.c();
            this.f.c();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void C() {
        try {
            this.a.setClip(0, 0, (int)this.e, (int)this.f);
            this.a.setColor(0);
            this.a.fillRect(0, 0, (int)this.e, (int)this.f);
            if (this.q > this.r) {
                this.k = (byte)4;
                this.C = 8;
                this.D = -4;
            } else if (this.q < this.r) {
                this.k = (byte)2;
                this.C = -8;
                this.D = 4;
            } else {
                this.C = 0;
                this.D = 0;
                this.k = 0;
            }
            this.n = 0;
            this.o = 0;
            this.R = this.b[this.w][this.v + this.q];
            if (this.R >= 45 && this.b[this.w][this.v + this.q] <= 74 && (this.o[this.R - 45] == 3 || this.o[this.R - 45] == 7)) {
                this.s = (byte)(this.b[this.w][this.v + this.q] - 45);
                this.w = this.o[this.s];
                this.M = this.k[this.s] > this.X[this.s] && this.X[this.s] != 0 ? -1 : 1;
                if (this.w == 3) {
                    this.n = this.M * this.c[this.l[this.s]][this.k[this.s]];
                    this.o = this.M * -this.d[this.l[this.s]][this.k[this.s]];
                } else if (this.w == 7) {
                    this.n = this.M * -this.c[this.l[this.s]][this.k[this.s]];
                    this.o = this.M * this.d[this.l[this.s]][this.k[this.s]];
                }
                this.C = 0;
                this.D = 0;
            }
            this.M = -56;
            this.N = -147;
            this.P = (short)(this.q % 8);
            this.l = this.g + this.M - this.P * 16 + this.C + this.n;
            this.m = this.h + 8 * this.n + this.j + this.p + this.N + this.P * 8 + this.D + this.o;
            this.N = (short)45;
            if (this.a[68].getWidth() == 32) {
                this.O = 0;
                while (this.O < 10) {
                    this.P = 0;
                    while (this.P < 3) {
                        this.a.drawImage(this.a[68], this.l + this.N + this.O * 32, this.m + this.P * 49 - this.O * 16 + 48, 36);
                        ++this.P;
                    }
                    ++this.O;
                }
            } else {
                if (this.a[68] != null) {
                    this.a.drawImage(this.a[68], this.l + this.N, this.m + 147, 36);
                    this.a.drawImage(this.a[68], this.l + this.N + 128, this.m + 147 - 64, 36);
                    this.a.drawImage(this.a[68], this.l + this.N + 256, this.m + 147 - 64 - 64, 36);
                }
                if (this.a[67] != null) {
                    this.a.drawImage(this.a[67], this.l + this.N, this.m, 36);
                    this.a.drawImage(this.a[67], this.l + this.N + 128, this.m - 64, 36);
                    this.a.drawImage(this.a[67], this.l + this.N + 256, this.m - 64 - 64, 36);
                }
            }
            this.u = 0;
        }
        catch (Exception exception) {}
        this.v = 0;
        this.w = n;
        this.s = this.v;
        while (this.s < this.w) {
            if (this.i == 0) {
                this.t = s;
                this.u = this.t;
            } else {
                --this.u;
            }
            this.r = this.t;
            while (this.r > this.u) {
                try {
                    this.l = this.g + this.i + this.s * 16 - 16 * (s - this.r + 1);
                    this.m = this.h + this.j - 16 * (n + 3) + this.s * 8 + 8 * (s - this.r + 1);
                    this.R = this.b[this.w][this.v + this.q];
                    if (this.R < 45 || this.R > 74 || this.o[this.R - 45] != 3 && this.o[this.R - 45] != 7) {
                        this.l += this.a[this.k];
                        this.m += this.b[this.k];
                    }
                    this.m += this.p;
                    this.p = this.l + this.n;
                    this.q = this.m + this.o;
                    this.l = (short)(this.r + this.q);
                    this.R = this.b[this.s][this.l];
                    this.P = this.a[this.s][this.l];
                    this.D = false;
                    if (this.P >= 76 && this.P <= 118 && this.i == 0 && this.a[aB[this.P - 76] + 76] != null) {
                        this.O = (short)(this.P - 76);
                        this.b[this.u] = (short)this.p;
                        this.c[this.u] = (short)this.q;
                        this.d[this.u] = this.P;
                        this.e[this.u] = this.u;
                        this.u = (short)(this.u + 1);
                        if (this.P >= 76 && this.P <= 79) {
                            this.f[this.u - 1] = (byte)(this.a[this.s - 1][this.l] * -1);
                        }
                        if (this.P >= 76 && this.aE[this.O] > 1 && this.aF[this.O] > 1) {
                            this.x = this.u;
                            this.y = this.r;
                            this.z = this.s;
                            this.A = this.w;
                            this.t = this.r + this.aE[this.O] - 1;
                            this.u = this.r - 1;
                            this.v = this.s - this.aF[this.O] + 1;
                            this.w = this.s + 1;
                            this.r = this.t;
                            this.s = this.v - 1;
                            this.B = this.w - 1;
                            this.i = 1;
                            break;
                        }
                    }
                    if (this.i == 1) {
                        if (this.b[this.s][this.l - 1] >= 45 && this.b[this.s][this.l - 1] <= 74) {
                            --this.u;
                        }
                        if (this.r == this.u + 1 && this.s == this.B) {
                            this.t = this.y;
                            this.u = this.x;
                            this.v = this.z;
                            this.w = this.A;
                            this.r = this.t;
                            this.s = this.v - 1;
                            this.i = (byte)2;
                            break;
                        }
                    } else if (this.i == 2) {
                        this.i = 0;
                        this.v = 0;
                        this.w = n;
                        this.t = s;
                        this.u = this.t;
                    }
                }
                catch (Exception exception) {}
                try {
                    if (this.R >= 45 && this.R <= 74 && this.S[this.R - 45] > -2) {
                        this.s = (byte)(this.R - 45);
                        this.w = this.o[this.s];
                        this.M = this.k[this.s] > this.X[this.s] && this.X[this.s] != 0 ? -1 : 1;
                        this.E = this.M * this.e[this.w] * this.c[this.l[this.s]][this.k[this.s]];
                        this.F = this.M * this.f[this.w] * this.d[this.l[this.s]][this.k[this.s]];
                        this.p += this.E;
                        this.q += this.F;
                        if (this.b[this.w][this.v + this.q] - 45 == this.s && (this.w == 3 || this.w == 7)) {
                            this.p = this.l;
                            this.q = this.m;
                        }
                        this.b[this.u] = (short)this.p;
                        this.c[this.u] = (short)this.q;
                        this.d[this.u] = this.R;
                        this.e[this.u] = this.u;
                        this.u = (short)(this.u + 1);
                        this.D = true;
                    }
                }
                catch (Exception exception) {}
                try {
                    if ((this.i != 1 || this.r != this.t || this.s >= this.w - 1) && this.r >= 0 && this.r < s - this.t - 1 && this.a[this.s][this.r] > 0) {
                        this.K = this.a[this.s][this.r];
                        this.D = false;
                        this.H();
                        this.M = 0;
                        while (this.M < this.Y.length) {
                            if (this.Y[this.M] > 0) {
                                this.b[this.u] = (short)this.p;
                                this.d[this.u] = this.Y[this.M];
                                this.c[this.u] = this.R >= 45 && this.R <= 74 && this.d[this.u] < this.ag[0] ? (this.R[this.R - 45] == 2 ? (short)(this.q - 12) : (short)(this.q - 10)) : (short)this.q;
                                short s = this.u;
                                this.d[s] = (short)(this.d[s] * -1);
                                this.e[this.u] = this.u;
                                this.u = (short)(this.u + 1);
                            }
                            ++this.M;
                        }
                    }
                }
                catch (Exception exception) {}
                try {
                    if (this.q + this.v == this.l && this.w == this.s) {
                        this.p += this.a[this.p];
                        this.q += this.b[this.p];
                        this.I = this.q - this.p;
                        this.J = this.R * 2;
                        if (this.R <= 0 || this.R > 74) {
                            this.J = 0;
                        }
                        this.M = this.x - this.J;
                        this.N = this.M * 100 / 70;
                        this.d[this.u] = this.N < 25 ? 97 : (this.N < 50 ? 98 : (this.N < 75 ? 99 : 100));
                        if (this.R >= 45 && this.R <= 74) {
                            this.J = this.m[this.R - 45];
                            this.d[this.u] = 99;
                        } else if (this.J == 60 || this.J == 56) {
                            this.d[this.u] = 100;
                        }
                        this.b[this.u] = (short)this.p;
                        this.c[this.u] = (short)(this.q - this.J);
                        this.e[this.u] = this.u;
                        this.u = (short)(this.u + 1);
                        this.b[this.u] = (short)this.p;
                        this.c[this.u] = (short)(this.q - this.x);
                        this.d[this.u] = 101;
                        this.e[this.u] = this.u;
                        this.u = (short)(this.u + 1);
                    }
                }
                catch (Exception exception) {}
                --this.r;
            }
            ++this.s;
        }
        this.b = this.a % 3;
        if (this.N != 0) {
            this.N = (byte)(this.N + 1);
        }
        if (this.N > 19) {
            this.N = 0;
        }
        try {
            this.M = 0;
            while (this.M < this.u) {
                block167: {
                    block168: {
                        block166: {
                            if (this.d[this.e[this.M]] <= 74) break block166;
                            this.P = (byte)(this.d[this.e[this.M]] - 76);
                            this.M = this.b[this.e[this.M]] + this.aC[this.P];
                            this.N = this.c[this.e[this.M]] + this.aD[this.P];
                            if (this.M + this.V[this.P] < this.g || this.M > this.g + this.i) break block167;
                            this.a.setClip(this.M, this.N - this.W[this.P], (int)this.V[this.P], (int)this.W[this.P]);
                            this.a.drawImage(this.a[aB[this.P] + 76], this.M + this.aG[this.P], this.N + this.aH[this.P], 36);
                            if (this.P >= 0 && this.P <= 3) {
                                this.P = 0;
                                this.O = (byte)this.f[this.e[this.M]];
                                this.P = (short)26;
                                this.a.setClip(this.M + this.X[this.P], this.N - this.W[this.P] + this.aM[this.P], (int)this.V[this.P], (int)this.W[this.P]);
                                if (this.aP[this.O] == -1 || this.aP[this.O] == -2 || this.aP[this.O] == -3 || this.aP[this.O] == -10) {
                                    this.P = (short)26;
                                    this.a.drawImage(this.a[aB[this.P] + 76], this.M + this.aG[this.P] + this.X[this.P], this.N + this.aH[this.P] + this.aM[this.P], 36);
                                } else if (this.aP[this.O] == -7 || this.aP[this.O] == -9 || this.aP[this.O] == -8 || this.aP[this.O] == -12) {
                                    this.P = (short)27;
                                    this.a.drawImage(this.a[aB[this.P] + 76], this.M + this.aG[this.P] + this.X[this.P], this.N + this.aH[this.P] + this.aM[this.P], 36);
                                }
                                if (this.a == 8) {
                                    this.M += 7;
                                    this.N -= 45;
                                    this.a.setClip(this.M, this.N, 17, 11);
                                    if (this.P == 1) {
                                        this.a.drawImage(this.a[120], this.M, this.N, 20);
                                    } else if (this.P == 3) {
                                        this.a.drawImage(this.a[120], this.M - 34, this.N, 20);
                                    } else if (this.P == 2) {
                                        this.a.drawImage(this.a[120], this.M - 17, this.N, 20);
                                    }
                                }
                            }
                            if (this.a[72] != null && this.d[this.e[this.M]] == 118) {
                                this.a.setClip(this.M + this.ab[0], this.N + this.aS[0] - this.aU[0], (int)this.aT[0], (int)this.aU[0]);
                                this.a.drawImage(this.a[72], this.M + this.ab[0] - this.b * this.aT[0], this.N + this.aS[0], 36);
                            }
                            if (this.a[71] != null && this.d[this.e[this.M]] == 77) {
                                this.N = 1;
                                while (this.N <= 4) {
                                    this.a.setClip(this.M + this.ab[this.N], this.N + this.aS[this.N] - this.aU[this.N], (int)this.aT[this.N], (int)this.aU[this.N]);
                                    this.a.drawImage(this.a[71], this.M + this.ab[this.N] - this.b * this.aT[this.N], this.N + this.aS[this.N], 36);
                                    this.N = (short)(this.N + 1);
                                }
                            }
                            if (this.a[71] != null && this.d[this.e[this.M]] == 78) {
                                this.N = (short)5;
                                while (this.N <= 7) {
                                    this.a.setClip(this.M + this.ab[this.N], this.N + this.aS[this.N] - this.aU[this.N], (int)this.aT[this.N], (int)this.aU[this.N]);
                                    this.a.drawImage(this.a[71], this.M + this.ab[this.N] - this.b * this.aT[this.N], this.N + this.aS[this.N], 36);
                                    this.N = (short)(this.N + 1);
                                }
                            }
                            if (this.a[70] == null || this.d[this.e[this.M]] != 76 || this.N == 0 || this.O != this.O) break block168;
                            this.N = (short)8;
                            this.a.setClip(this.M + this.ab[this.N], this.N + this.aS[this.N] - this.aU[this.N], (int)this.aT[this.N], (int)this.aU[this.N]);
                            if (this.N < 4) {
                                this.a.drawImage(this.a[70], this.M + this.ab[this.N] - (3 - this.N) * this.aT[this.N], this.N + this.aS[this.N], 36);
                            } else if (this.N >= 17) {
                                this.a.drawImage(this.a[70], this.M + this.ab[this.N] - (this.N - 17) * this.aT[this.N], this.N + this.aS[this.N], 36);
                            } else if (this.N < 17) {
                                this.a.drawImage(this.a[70], this.M + this.ab[this.N], this.N + this.aS[this.N], 36);
                            }
                            if (this.N <= 19) break block168;
                            this.N = 0;
                            break block168;
                        }
                        if (this.d[this.e[this.M]] >= 45) {
                            this.d[this.e[this.M]] = this.d[this.e[this.M]];
                            this.w = this.o[this.d[this.e[this.M]] - 45];
                            this.r = this.b[this.e[this.M]] + 16 - 2;
                            this.s = this.c[this.e[this.M]] - 8 + 2;
                            this.s = (byte)(this.d[this.e[this.M]] - 45);
                            this.N = 0;
                            while (this.N < 3) {
                                if (this.N == 0) {
                                    this.M = this.R[this.s];
                                } else if (this.N == 1) {
                                    this.M = this.Q[this.s] + this.a[2].length;
                                } else if (this.N == 2) {
                                    this.M = this.P[this.s] + this.a[2].length + this.a[1].length;
                                }
                                if (this.a[121] != null && this.N == 0 && this.k[this.s] != 0) {
                                    this.N = this.a % 4;
                                    this.w = (byte)((this.w - 1) / 2);
                                    this.E = this.r - (this.j[this.w][this.N] - this.h[this.w][this.N]);
                                    this.F = this.s - this.i[this.w][this.N];
                                    this.G = this.h[this.w][this.N + 1] - this.h[this.w][this.N];
                                    this.H = this.f[this.w][0];
                                    if (this.F + this.H > this.h && this.F < this.h + this.j && this.E + this.G > this.g && this.E < this.g + this.i) {
                                        this.a.setClip(this.E, this.F, this.G, this.H);
                                        this.a.drawImage(this.a[121], this.r - this.j[this.w][this.N], this.F - this.g[this.w][0], 20);
                                    }
                                }
                                if (this.N == 1 && this.Q[this.s] == 3) {
                                    if (this.B[this.s] == 1) {
                                        this.l = (byte)(this.e[this.o[this.s]] * 2);
                                        this.m = this.f[this.o[this.s]];
                                        byte by = this.s;
                                        this.B[by] = (byte)(this.B[by] + 1);
                                    } else if (this.B[this.s] == 2) {
                                        this.l = this.e[this.o[this.s]];
                                        this.m = this.f[this.o[this.s]];
                                        this.B[this.s] = 0;
                                    }
                                }
                                this.w = this.o[this.d[this.e[this.M]] - 45];
                                this.x = this.N == 0 ? (this.R[this.s] == 2 ? (byte)((this.w - 1) % 2) : (byte)((this.w - 1) % 4)) : (byte)(this.w - 1);
                                this.E = this.r - (this.e[this.M][this.x] - this.c[this.M][this.x]) + this.l;
                                this.F = this.s - this.d[this.M][this.x] + this.m;
                                this.G = this.c[this.M][this.x + 1] - this.c[this.M][this.x];
                                this.H = this.a[31 + this.M].getHeight();
                                if (this.F + this.H > this.h && this.F < this.h + this.j && this.E + this.G > this.g && this.E < this.g + this.i) {
                                    this.a.setClip(this.E, this.F, this.G, this.H);
                                    if (this.s >= 15 && this.N == 0) {
                                        this.a.drawImage(this.a[41 + this.M], this.r - this.e[this.M][this.x], this.F, 20);
                                    } else {
                                        this.a.drawImage(this.a[31 + this.M], this.r - this.e[this.M][this.x] + this.l, this.F, 20);
                                    }
                                }
                                this.s -= this.b[this.M][this.x];
                                this.l = 0;
                                this.m = 0;
                                this.N = (short)(this.N + 1);
                            }
                        }
                    }
                    short s = this.e[this.M];
                    this.d[s] = (short)(this.d[s] * -1);
                    if (this.d[this.e[this.M]] >= 56) {
                        this.O = (short)(this.d[this.e[this.M]] - 56);
                        this.a.setClip(this.b[this.e[this.M]] - 3, this.c[this.e[this.M]] - 26 - 11, this.p[this.O + 1] - this.p[this.O], 26);
                        this.a.drawImage(this.a[66], this.b[this.e[this.M]] - this.p[this.O] - 3, this.c[this.e[this.M]] - 11, 36);
                    } else if (this.d[this.e[this.M]] >= 50) {
                        if (this.d[this.e[this.M]] < 50 + this.ar[2]) {
                            this.a.setClip(this.b[this.e[this.M]] - 16, this.c[this.e[this.M]] - this.aq[2] - 8 - (this.d[this.e[this.M]] - 50) * 2, (int)this.ap[2], (int)this.aq[2]);
                            this.a.drawImage(this.a[63], this.b[this.e[this.M]] - 16 - (this.d[this.e[this.M]] - 50) * this.ap[2], this.c[this.e[this.M]] - 8 - (this.d[this.e[this.M]] - 50) * 2, 36);
                        }
                        if (this.d[this.e[this.M]] > 50) {
                            this.a.setClip(this.b[this.e[this.M]] - 0, this.c[this.e[this.M]] - this.aq[2] - 8 + 16 - (this.d[this.e[this.M]] - 50) * 2, (int)this.ap[2], (int)this.aq[2]);
                            this.a.drawImage(this.a[63], this.b[this.e[this.M]] - 0 - (this.d[this.e[this.M]] - 50 - 1) * this.ap[2], this.c[this.e[this.M]] - 8 + 16 - (this.d[this.e[this.M]] - 50) * 2, 36);
                        }
                    } else if (this.d[this.e[this.M]] >= this.ag[2]) {
                        this.a.setClip(this.b[this.e[this.M]] + this.as[2], this.c[this.e[this.M]] - this.aq[2] - 8 - (this.d[this.e[this.M]] - this.ag[2]) * 2, (int)this.ap[2], (int)this.aq[2]);
                        this.a.drawImage(this.a[63], this.b[this.e[this.M]] + this.as[2] - (this.d[this.e[this.M]] - this.ag[2]) * this.ap[2], this.c[this.e[this.M]] - 8 - (this.d[this.e[this.M]] - this.ag[2]) * 2, 36);
                    } else if (this.d[this.e[this.M]] >= this.ag[1]) {
                        this.a.setClip(this.b[this.e[this.M]] + this.as[1], this.c[this.e[this.M]] - this.aq[1] + this.at[1] - 8, (int)this.ap[1], (int)this.aq[1]);
                        this.a.drawImage(this.a[64], this.b[this.e[this.M]] + this.as[1] - (this.d[this.e[this.M]] - this.ag[1]) * this.ap[1], this.c[this.e[this.M]] + this.at[1] - 8, 36);
                    } else if (this.d[this.e[this.M]] >= this.ag[0]) {
                        this.a.setClip(this.b[this.e[this.M]] + this.as[0], this.c[this.e[this.M]] - this.aq[0] - 8, (int)this.ap[0], (int)this.aq[0]);
                        this.a.drawImage(this.a[65], this.b[this.e[this.M]] + this.as[0] - (this.d[this.e[this.M]] - this.ag[0]) * this.ap[0], this.c[this.e[this.M]] - 8, 36);
                    } else if (this.d[this.e[this.M]] >= this.ac[3]) {
                        this.M = (this.d[this.e[this.M]] - this.ac[3]) / 4;
                        this.N = (this.d[this.e[this.M]] - this.ac[3]) % 4;
                        this.a.setClip(this.b[this.e[this.M]] + this.au[this.M], this.c[this.e[this.M]] - 16 + this.av[this.M], (int)this.ak[3], (int)this.al[3]);
                        this.a.drawImage(this.a[61], this.b[this.e[this.M]] + this.au[this.M] - this.n[this.N], this.c[this.e[this.M]] - 16 + this.av[this.M] - this.o[this.M], 20);
                    } else if (this.d[this.e[this.M]] >= this.ac[2]) {
                        this.a.setClip(this.b[this.e[this.M]] + this.an[2], this.c[this.e[this.M]] - this.al[2] - 16 + this.ao[2], (int)this.ak[2], (int)this.al[2]);
                        this.a.drawImage(this.a[60], this.b[this.e[this.M]] - (this.d[this.e[this.M]] - this.ac[2]) * this.ak[2] + this.an[2], this.c[this.e[this.M]] - 16 + this.ao[2], 36);
                    } else if (this.d[this.e[this.M]] == this.ac[1]) {
                        this.a.setClip((int)this.g, (int)this.h, this.g + this.i, this.h + this.j);
                        this.a.setColor(0xFF0000);
                        this.a.drawLine(this.b[this.e[this.M]] - 16 + 37 + 2, this.c[this.e[this.M]] - 16 + 1, this.b[this.e[this.M]] - 16 + 21 - 2, this.c[this.e[this.M]] - 16 - 8 - 1);
                        this.a.drawLine(this.b[this.e[this.M]] - 16 + 37 + 4 + 2, this.c[this.e[this.M]] - 16 - 2 + 1, this.b[this.e[this.M]] - 16 + 21 + 4 - 2, this.c[this.e[this.M]] - 16 - 8 - 2 - 1);
                    } else if (this.d[this.e[this.M]] == this.ad[1]) {
                        this.a.setClip((int)this.g, (int)this.h, this.g + this.i, this.h + this.j);
                        this.a.setColor(0xFF0000);
                        this.a.drawLine(this.b[this.e[this.M]] - 16 + 18 - 2, this.c[this.e[this.M]] - 16 - 1 + 1, this.b[this.e[this.M]] - 16 + 34 + 2, this.c[this.e[this.M]] - 16 - 8 - 1 - 1);
                        this.a.drawLine(this.b[this.e[this.M]] - 16 + 18 + 6 - 2, this.c[this.e[this.M]] - 16 + 0 + 1, this.b[this.e[this.M]] - 16 + 34 + 6 + 2, this.c[this.e[this.M]] - 16 - 8 + 0 - 1);
                    } else if (this.d[this.e[this.M]] >= this.ac[0]) {
                        this.M = (this.d[this.e[this.M]] - this.ac[0]) / 4;
                        this.N = (this.d[this.e[this.M]] - this.ac[0]) % 4;
                        this.a.setClip(this.b[this.e[this.M]] + this.an[0], this.c[this.e[this.M]] - 16 + this.ao[0], (int)this.ak[0], (int)this.al[0]);
                        this.a.drawImage(this.a[62], this.b[this.e[this.M]] - this.N * this.ak[0] + this.an[0], this.c[this.e[this.M]] + this.al[0] * (4 - this.M) - 16 + this.ao[0], 36);
                    }
                }
                this.M = (short)(this.M + 1);
            }
        }
        catch (Exception exception) {}
        try {
            this.M = 0;
            while (this.M < this.a.length) {
                this.N = 0;
                while (this.N < this.a[0].length) {
                    this.a[this.M][this.N] = 0;
                    ++this.N;
                }
                ++this.M;
            }
            this.a.setClip(this.g + this.i - this.s[0], this.h + this.j - this.t[0], (int)this.s[0], (int)this.t[0]);
            this.a.drawImage(this.a[44], this.g + this.i, this.h + this.j - this.t[0], 24);
            this.a.setClip(this.g + this.i - this.q[7], this.h + this.j - this.r[7], (int)this.s[7], (int)this.t[7]);
            this.a.drawImage(this.a[44], this.g + this.i + this.u[7], this.h + this.j - this.v[7], 40);
            this.u = 0;
            this.r = this.g + this.u[2] - this.q * 2;
            this.a.setClip(this.g + this.i - this.q[2], this.h + this.j - this.v[2], (int)this.s[2], (int)this.t[2]);
            this.F = (byte)(this.q % 3);
            if (this.a[45] != null) {
                this.a.drawImage(this.a[45], this.g + this.i + this.F * 2 - 1, this.h + this.j - this.v[2], 24);
            } else {
                this.a.setColor(0, 0, 0);
                this.a.fillRect(this.g + this.i - this.q[2], this.h + this.j - this.v[2], 64, 18);
            }
            this.M = this.q;
            while (this.M <= this.q + this.s[2] - this.u[2] * 2) {
                this.N = 0;
                while (this.N < n) {
                    if (this.b[this.N][this.M] >= 45 && this.b[this.N][this.M] <= 74) {
                        if (this.b[this.N][this.M] < 60) {
                            this.a.setColor(2031360);
                        } else {
                            this.a.setColor(0xFF0000);
                        }
                        this.a.drawRect(this.r + this.i - this.q[2] + this.M * 2 - this.u[2], this.h + this.j - this.v[2] + this.N * 2, 1, 1);
                    } else if (this.b[this.N][this.M] > 2 && this.b[this.N][this.M] < 45) {
                        this.a.setColor(10397696);
                        this.a.drawRect(this.r + this.i - this.q[2] + this.M * 2 - this.u[2], this.h + this.j - this.v[2] + this.N * 2, 1, 1);
                    }
                    ++this.N;
                }
                ++this.M;
            }
            this.a.setColor(61695);
            this.a.drawRect(this.r + this.i - this.q[2] + (this.v + this.q) * 2 - this.u[2], this.h + this.j - this.v[2] + this.w * 2, 1, 1);
            if (this.z > 0) {
                this.a.setClip(this.g + this.i - this.q[4], this.h + this.j - this.r[4] - this.t[4], (int)this.s[4], (int)this.t[4]);
                this.a.drawImage(this.a[46], this.g + this.i - this.q[4] - this.u[4], this.h + this.j - this.r[4] - this.v[4], 20);
                this.z = (byte)(this.z + 1);
                if (this.z > 2) {
                    this.z = 0;
                }
            }
            if (this.A > 0) {
                this.a.setClip(this.g + this.i - this.q[5], this.h + this.j - this.r[5] - this.t[5], (int)this.s[5], (int)this.t[5]);
                this.a.drawImage(this.a[46], this.g + this.i - this.q[5] - this.u[5], this.h + this.j - this.r[5] - this.v[5], 20);
                this.A = (byte)(this.A + 1);
                if (this.A > 2) {
                    this.A = 0;
                }
            }
            this.M = this.a % 50;
            if (this.M == 0) {
                this.am = (byte)3;
                this.M = this.a / 60;
                this.N = this.M / 60;
                this.N %= 24;
                this.M %= 60;
                this.b = "";
                if (this.N < 10) {
                    this.b = this.b + "0";
                }
                this.b = this.b + Integer.toString(this.N) + ":";
                if (this.M < 10) {
                    this.b = this.b + "0";
                }
                this.b = this.b + Integer.toString(this.M);
                this.aG = this.g + this.i - this.q[6];
                this.aH = this.g + this.i - this.q[6] + 20;
                this.aI = this.h + this.j - this.r[6];
                this.aJ = 0;
                this.aK = this.b.length();
                this.P = true;
                this.aL = 1;
                this.aM = 1;
                this.al = this.ai;
                this.R();
            } else if (this.M == 25) {
                this.am = (byte)3;
                this.b = Integer.toString(this.q / 100) + "." + Integer.toString(this.q % 100 / 10) + "\u043a\u043c";
                this.aG = this.g + this.i - this.q[6];
                this.aH = this.g + this.i - this.q[6] + 20;
                this.aI = this.h + this.j - this.r[6];
                this.aJ = 0;
                this.aK = this.b.length();
                this.P = true;
                this.aL = 1;
                this.aM = 1;
                this.al = this.ai;
                this.R();
            }
            this.a.setClip((int)this.g, (int)this.h, (int)this.s[1], this.t[1] - this.z);
            this.a.drawImage(this.a[51], this.g - this.q[1], this.h - this.r[1] - this.z, 20);
            if (this.z < this.t[1]) {
                if (this.u >= 0 && this.u < 30) {
                    this.s = this.u;
                    this.N = this.s[3] * this.S[this.s] / this.T[this.s];
                    this.b = this.a[this.U[this.s]] + " - ";
                    if (this.F[this.s] == 11) {
                        this.b = this.b + this.k[0];
                    } else if (this.F[this.s] == 12) {
                        this.b = this.b + this.k[1];
                    } else if (this.F[this.s] == 13) {
                        this.b = this.b + this.k[2];
                    } else if (this.F[this.s] == 14) {
                        this.b = this.b + this.k[3];
                    } else if (this.F[this.s] == 15) {
                        this.b = this.b + this.k[4];
                    } else if (this.F[this.s] == 31) {
                        this.b = this.b + this.l[0];
                    } else if (this.F[this.s] == 32) {
                        this.b = this.b + this.l[1];
                    } else if (this.F[this.s] == 33) {
                        this.b = this.b + this.l[2];
                    } else if (this.F[this.s] == 34) {
                        this.b = this.b + this.l[3];
                    } else if (this.F[this.s] == 35) {
                        this.b = this.b + this.l[4];
                    } else if (this.F[this.s] == 36) {
                        this.b = this.b + this.l[5];
                    } else if (this.F[this.s] == 0) {
                        this.b = this.b + this.m[0];
                    } else if (this.F[this.s] == 50 && this.V[this.s] >= 0) {
                        this.b = Integer.toString(this.V[this.s] / 10) + "." + Integer.toString(this.V[this.s] % 10) + " " + "\u043a\u043c";
                        this.b = this.m[2] + " " + this.b;
                    } else if (this.F[this.s] == 50 && this.V[this.s] < 0) {
                        this.b = Integer.toString(this.V[this.s] / 10 * -1) + "." + Integer.toString(this.V[this.s] % 10 * -1) + " " + "\u043a\u043c";
                        this.b = this.m[1] + " " + this.b;
                    }
                } else if (this.u < 0 && this.aP[this.u * -1] <= -10) {
                    this.s = (byte)(this.u * -1);
                    this.N = this.s[3] * this.aa[this.s] / 1500;
                    this.b = "\u0411\u0430\u0437\u0430 - '" + this.n[this.aR[this.s]] + "'";
                } else {
                    this.s = (byte)(this.u * -1);
                    this.N = this.s[3] * this.aa[this.s] / 500;
                    this.b = this.n[this.aR[this.s]];
                }
                this.M = this.N > this.s[3] / 4 * 3 ? 0 : (this.N > this.s[3] / 4 * 2 ? 1 : (this.N > this.s[3] / 4 ? 2 : 3));
                this.a.setClip(this.g + this.q[3], this.h + this.r[3] - this.t[3] - this.z, this.N, (int)this.t[3]);
                this.a.drawImage(this.a[46], this.g + this.q[3] - this.u[3], this.h + this.r[3] - this.w[this.M] - this.z, 20);
                if (this.u != this.v) {
                    this.am = (byte)2;
                    this.aG = this.g + 6;
                    this.aH = this.g + 71;
                    this.aI = this.h + 6 - this.z;
                    this.aJ = 0;
                    this.aK = this.b.length();
                    this.P = false;
                    this.aL = 2;
                    this.aM = 1;
                    this.al = this.ai;
                    this.Q = true;
                    this.R();
                    this.v = this.u;
                }
                this.k[2] = this.h + 6 - this.z;
            }
            this.a.setClip(0, 0, (int)this.e, (int)this.f);
            this.a.setColor(0);
            this.M = this.b[this.w][this.v + this.q];
            this.N = this.M < 45 ? 0 : this.M - 45;
            if (this.c) {
                this.a.setColor(0, 255, 0);
                this.a.drawString("k_h:" + this.x + ";kc:" + this.i + ";ClanAI:" + this.d, 0, 0, 20);
                this.a.drawString("map_d:" + this.b[this.w][this.v + this.q] + ";map_s:" + this.a[this.w][this.v + this.q] + ";i:" + this.l, 0, 15, 20);
                this.a.drawString("X:" + (this.v + this.q) + ";Y:" + this.w + ";Speed:" + this.l[this.N] + ";DB:" + this.isDoubleBuffered(), 0, 30, 20);
                this.a.drawString("x_0:" + this.g + ";p_w:" + this.i + ";s_w:" + this.e, 0, 45, 20);
            }
            if (this.x > 4 && this.I - this.x - 32 < this.h) {
                this.p = (short)((this.h - (this.I - this.x - 32) + this.j - 1) / 4 * 4);
            }
            this.r = this.q;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void keyPressed(int n) {
        try {
            this.m = true;
            if (n == this.j) {
                this.l = true;
            }
            if (n == this.k) {
                this.k = true;
            }
            switch (n) {
                case 42: {
                    this.j = true;
                    break;
                }
                case 35: {
                    this.l = true;
                    break;
                }
                case 48: {
                    this.k = true;
                }
            }
            this.i = this.getGameAction(n);
            switch (this.i) {
                case 8: {
                    this.j = true;
                    break;
                }
                case 1: {
                    this.f = true;
                    break;
                }
                case 6: {
                    this.g = true;
                    break;
                }
                case 2: {
                    this.h = true;
                    break;
                }
                case 5: {
                    this.i = true;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void keyReleased(int n) {
        this.m = false;
        if (n == this.j) {
            this.l = false;
        }
        if (n == this.k) {
            this.k = false;
        }
        switch (n) {
            case 42: {
                this.j = false;
                break;
            }
            case 35: {
                this.l = false;
                break;
            }
            case 48: {
                this.k = false;
            }
        }
        this.i = this.getGameAction(n);
        switch (this.i) {
            case 8: {
                this.j = false;
                return;
            }
            case 1: {
                this.f = false;
                return;
            }
            case 6: {
                this.g = false;
                return;
            }
            case 2: {
                this.h = false;
                return;
            }
            case 5: {
                this.i = false;
            }
        }
    }

    final void D() {
        try {
            this.l = (short)(this.v + this.q);
            if (this.h || this.p == 4) {
                if (this.p == 4) {
                    this.p = 0;
                } else {
                    this.R = this.b[this.w][this.l - 1];
                    if (this.R < 45 && this.R <= 2 && this.x <= 3) {
                        this.x = (short)(this.x + this.y);
                    }
                    if (this.R < 45 && this.R * 2 <= this.x || this.R >= 45 && this.R <= 74 && this.m[this.R - 45] < this.x || this.R == 75 && 20 <= this.x) {
                        if (this.v > this.d[2] && this.w + this.v > this.d[3]) {
                            this.v = (short)(this.v - 1);
                        } else if (this.k == 0) {
                            this.q = (short)(this.q - 1);
                        }
                        this.p = (byte)4;
                    }
                }
            } else if (this.i || this.p == 2) {
                if (this.p == 2) {
                    this.p = 0;
                } else {
                    this.R = this.b[this.w][this.l + 1];
                    if (this.R < 45 && this.R <= 2 && this.x <= 3) {
                        this.x = (short)(this.x + this.y);
                    }
                    if (this.R < 45 && this.R * 2 <= this.x || this.R >= 45 && this.R <= 74 && this.m[this.R - 45] < this.x || this.R == 75 && 20 <= this.x) {
                        if (this.v < this.d[0] && this.v + this.w < this.d[1]) {
                            this.v = (short)(this.v + 1);
                        } else if (this.k == 0) {
                            this.q = (short)(this.q + 1);
                        }
                        this.p = (byte)2;
                    }
                }
            } else if (this.f || this.p == 3) {
                if (this.p == 3) {
                    this.p = 0;
                } else if (this.w > 0) {
                    this.R = this.b[this.w - 1][this.l];
                    if (this.R < 45 && this.R <= 2 && this.x <= 3) {
                        this.x = (short)(this.x + this.y);
                    }
                    if (this.R < 45 && this.R * 2 <= this.x || this.R >= 45 && this.R <= 74 && this.m[this.R - 45] < this.x) {
                        if (this.v + this.w <= this.d[3]) {
                            if (this.k == 0) {
                                this.q = (short)(this.q - 1);
                            }
                            this.v = (short)(this.v + 1);
                        }
                        this.w = (short)(this.w - 1);
                        this.p = (byte)3;
                    }
                }
            } else if (this.g || this.p == 1) {
                if (this.p == 1) {
                    this.p = 0;
                } else if (this.w < 8) {
                    this.R = this.b[this.w + 1][this.l];
                    if (this.R < 45 && this.R <= 2 && this.x <= 3) {
                        this.x = (short)(this.x + this.y);
                    }
                    if (this.R < 45 && this.R * 2 <= this.x || this.R >= 45 && this.R <= 74 && this.m[this.R - 45] < this.x) {
                        if (this.v + this.w >= this.d[1]) {
                            if (this.k == 0) {
                                this.q = (short)(this.q + 1);
                            }
                            this.v = (short)(this.v - 1);
                        }
                        this.w = (short)(this.w + 1);
                        this.p = 1;
                    }
                }
            }
            if ((this.j || this.x == 0) && this.x < 70) {
                this.x = (short)(this.x + this.y);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void E() {
        try {
            this.t = (byte)-1;
            while (this.t < 30) {
                block145: {
                    block153: {
                        block147: {
                            block148: {
                                block152: {
                                    block149: {
                                        block151: {
                                            block150: {
                                                block146: {
                                                    block144: {
                                                        this.s = this.t;
                                                        if (this.s != -1) break block144;
                                                        if (this.q == 30 && this.r == 30) break block145;
                                                        if (this.q != 30) {
                                                            this.s = this.q;
                                                        } else if (this.r != 30) {
                                                            this.s = this.r;
                                                        }
                                                    }
                                                    if (this.t == this.q || this.t == this.r) break block145;
                                                    if (this.S[this.s] > 0) {
                                                        if (this.s[this.s] >= 0) {
                                                            this.l[this.s] = 0;
                                                        } else {
                                                            byte by = this.s;
                                                            this.l[by] = (short)(this.l[by] + 1);
                                                            if (this.l[this.s] >= 300 && this.s[this.s] >= -9 && this.s[this.s] <= -1) {
                                                                this.ab = false;
                                                                this.r();
                                                                this.G[this.s] = 1;
                                                            }
                                                            if (this.l[this.s] >= 600 && this.s[this.s] >= -12 && this.s[this.s] <= -10) {
                                                                this.ab = false;
                                                                this.r();
                                                                this.G[this.s] = 1;
                                                            }
                                                        }
                                                    }
                                                    if (this.g[this.s] == 0) break block145;
                                                    if (this.k[this.s] > 0) {
                                                        byte by = this.s;
                                                        this.k[by] = (byte)(this.k[by] - 1);
                                                    }
                                                    if (this.S[this.s] > 0) break block146;
                                                    byte by = this.s;
                                                    this.S[by] = (byte)(this.S[by] - 1);
                                                    if (this.S[this.s] == -2) {
                                                        if (this.X[this.s] == 0) {
                                                            this.b[this.h[this.s]][this.g[this.s]] = this.s[this.s];
                                                        } else {
                                                            this.b[this.h[this.s]][this.g[this.s]] = this.s[this.s];
                                                            if (this.o[this.s] == 3) {
                                                                this.b[this.h[this.s]][this.g[this.s] + 1] = this.t[this.s];
                                                            } else if (this.o[this.s] == 7) {
                                                                this.b[this.h[this.s]][this.g[this.s] - 1] = this.t[this.s];
                                                            } else if (this.o[this.s] == 1) {
                                                                this.b[this.h[this.s] + 1][this.g[this.s]] = this.t[this.s];
                                                            } else if (this.o[this.s] == 5) {
                                                                this.b[this.h[this.s] - 1][this.g[this.s]] = this.t[this.s];
                                                            }
                                                        }
                                                        if (this.a[this.h[this.s]][this.g[this.s]] == 0 && this.b[this.h[this.s]][this.g[this.s]] == 0) {
                                                            this.a[this.h[this.s]][this.g[this.s]] = (byte)((this.a.nextInt() & 7) % 3 + 94);
                                                        }
                                                    } else if (this.S[this.s] == -7) {
                                                        this.g[this.s] = 0;
                                                        this.v[this.s] = -1;
                                                    }
                                                    this.r = this.g[this.s] - this.q;
                                                    this.s = this.h[this.s];
                                                    this.D = false;
                                                    if (this.r > 0 && this.r < s - this.t - 1) {
                                                        this.D = true;
                                                    }
                                                    if (this.D) {
                                                        this.K = this.a[this.s][this.r];
                                                        this.L = this.v[this.s];
                                                        this.H();
                                                        this.a[this.s][this.r] = this.L;
                                                    }
                                                    byte by2 = this.s;
                                                    this.v[by2] = (byte)(this.v[by2] + 1);
                                                    break block145;
                                                }
                                                if (this.c[this.s] != this.a) break block147;
                                                this.c[this.s] = this.a + (8 - this.l[this.s]);
                                                if (this.s == this.q) break block148;
                                                if (this.n[this.s] == 0) {
                                                    this.e();
                                                }
                                                if (this.K[this.s] != 2) break block149;
                                                if (this.a[this.s][this.r[this.s]] == this.g[this.s] || this.e[this.s][this.r[this.s]] == this.h[this.s]) break block150;
                                                this.T = 1;
                                                this.K[this.s] = 10;
                                                this.n[this.s] = 0;
                                                this.e();
                                                break block145;
                                            }
                                            if (this.a[this.s][this.r[this.s]] != this.g[this.s] || this.e[this.s][this.r[this.s]] != this.h[this.s]) break block151;
                                            this.T = 1;
                                            this.K[this.s] = 10;
                                            this.n[this.s] = 0;
                                            this.e();
                                            break block145;
                                        }
                                        if (this.v[this.s] == 1) {
                                            this.v[this.s] = 2;
                                        }
                                        if (this.a[this.s][this.r[this.s]] < this.g[this.s] && this.o[this.s] != 7) {
                                            if (this.o[this.s] > 3 && this.o[this.s] < 7) {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] + 1);
                                            } else {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] - 1);
                                            }
                                            this.n[this.s] = 9;
                                            byte by = this.s;
                                            this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                        } else if (this.a[this.s][this.r[this.s]] > this.g[this.s] && this.o[this.s] != 3) {
                                            if (this.o[this.s] > 7 || this.o[this.s] < 3) {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] + 1);
                                            } else {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] - 1);
                                            }
                                            this.n[this.s] = 9;
                                            byte by = this.s;
                                            this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                        } else if (this.e[this.s][this.r[this.s]] < this.h[this.s] && this.o[this.s] != 5) {
                                            if (this.o[this.s] < 5) {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] + 1);
                                            } else {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] - 1);
                                            }
                                            this.n[this.s] = 9;
                                            byte by = this.s;
                                            this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                        } else if (this.e[this.s][this.r[this.s]] > this.h[this.s] && this.o[this.s] != 1) {
                                            if (this.o[this.s] > 5) {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] + 1);
                                            } else {
                                                byte by = this.s;
                                                this.o[by] = (byte)(this.o[by] - 1);
                                            }
                                            this.n[this.s] = 9;
                                            byte by = this.s;
                                            this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                        } else {
                                            this.n[this.s] = 1;
                                            byte by = this.s;
                                            this.r[by] = (byte)(this.r[by] + 1);
                                            if (this.v[this.s] == 2) {
                                                this.v[this.s] = 1;
                                            }
                                        }
                                        break block152;
                                    }
                                    if (this.K[this.s] == this.o[this.s]) {
                                        this.n[this.s] = 0;
                                    } else if (this.K[this.s] == 1 && (this.v[this.s] > 4 || this.v[this.s] == 0)) {
                                        if (this.o[this.s] > 5) {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] + 1);
                                        } else {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] - 1);
                                        }
                                        this.n[this.s] = 9;
                                        byte by = this.s;
                                        this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                    } else if (this.K[this.s] == 3 && (this.v[this.s] > 4 || this.v[this.s] == 0)) {
                                        if (this.o[this.s] > 7 || this.o[this.s] < 3) {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] + 1);
                                        } else {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] - 1);
                                        }
                                        this.n[this.s] = 9;
                                        byte by = this.s;
                                        this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                    } else if (this.K[this.s] == 5 && (this.v[this.s] > 4 || this.v[this.s] == 0)) {
                                        if (this.o[this.s] < 5) {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] + 1);
                                        } else {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] - 1);
                                        }
                                        this.n[this.s] = 9;
                                        byte by = this.s;
                                        this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                    } else if (this.K[this.s] == 7 && (this.v[this.s] > 4 || this.v[this.s] == 0)) {
                                        if (this.o[this.s] < 7 && this.o[this.s] > 3) {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] + 1);
                                        } else {
                                            byte by = this.s;
                                            this.o[by] = (byte)(this.o[by] - 1);
                                        }
                                        this.n[this.s] = 9;
                                        byte by = this.s;
                                        this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                    } else if (this.K[this.s] == 11) {
                                        this.c[this.s] = this.a + 2;
                                        this.n[this.s] = 0;
                                    } else if (this.K[this.s] == 12) {
                                        this.c[this.s] = this.a + 4;
                                        this.n[this.s] = 0;
                                    } else if (this.K[this.s] == 13) {
                                        this.c[this.s] = this.a + 10;
                                        this.n[this.s] = 0;
                                    }
                                }
                                if (this.v[this.s] == 2) {
                                    this.v[this.s] = 0;
                                }
                                if (this.o[this.s] < 1) {
                                    this.o[this.s] = 8;
                                } else if (this.o[this.s] > 8) {
                                    this.o[this.s] = 1;
                                }
                            }
                            if (this.n[this.s] == 1) {
                                this.D = false;
                                this.K[this.s] = 2;
                                if (this.o[this.s] == 3) {
                                    if (this.b[this.h[this.s]][this.g[this.s] + 1] <= this.R[this.s]) {
                                        if (this.h[this.s] == this.w && this.g[this.s] + 1 == this.v + this.q && this.m[this.s] > this.x) {
                                            if (this.b[this.h[this.s]][this.g[this.s] + 2] <= this.R[this.s]) {
                                                this.q = (short)(this.q + 1);
                                                this.D = true;
                                            } else {
                                                this.T = 1;
                                                this.K[this.s] = 10;
                                                this.e();
                                            }
                                        } else {
                                            this.D = true;
                                        }
                                        if (this.D) {
                                            this.t[this.s] = this.b[this.h[this.s]][this.g[this.s] + 1];
                                            this.b[this.h[this.s]][this.g[this.s] + 1] = 75;
                                            this.k[this.s] = this.g[this.l[this.s]];
                                            this.X[this.s] = (byte)(this.k[this.s] / 2);
                                        }
                                    } else if (this.s != this.q) {
                                        this.T = 1;
                                        this.K[this.s] = 10;
                                        this.e();
                                    }
                                } else if (this.o[this.s] == 7) {
                                    if (this.b[this.h[this.s]][this.g[this.s] - 1] <= this.R[this.s]) {
                                        if (this.h[this.s] == this.w && this.g[this.s] - 1 == this.v + this.q && this.m[this.s] > this.x) {
                                            if (this.b[this.h[this.s]][this.g[this.s] - 2] <= this.R[this.s]) {
                                                this.q = (short)(this.q - 1);
                                                this.D = true;
                                            } else {
                                                this.T = 1;
                                                this.K[this.s] = 10;
                                                this.e();
                                            }
                                        } else {
                                            this.D = true;
                                        }
                                        if (this.D) {
                                            this.t[this.s] = this.b[this.h[this.s]][this.g[this.s] - 1];
                                            this.b[this.h[this.s]][this.g[this.s] - 1] = 75;
                                            this.k[this.s] = this.g[this.l[this.s]];
                                            this.X[this.s] = (byte)(this.k[this.s] / 2);
                                        }
                                    } else if (this.s != this.q) {
                                        this.T = 1;
                                        this.K[this.s] = 10;
                                        this.e();
                                    }
                                } else if (this.o[this.s] == 5) {
                                    if (this.h[this.s] > 0) {
                                        if (this.b[this.h[this.s] - 1][this.g[this.s]] <= this.R[this.s]) {
                                            if (this.h[this.s] - 1 != this.w || this.g[this.s] != this.v + this.q || this.m[this.s] <= this.x) {
                                                this.D = true;
                                            } else {
                                                this.T = 1;
                                                this.K[this.s] = 10;
                                                this.e();
                                            }
                                            if (this.D) {
                                                this.t[this.s] = this.b[this.h[this.s] - 1][this.g[this.s]];
                                                this.b[this.h[this.s] - 1][this.g[this.s]] = 75;
                                                this.k[this.s] = this.g[this.l[this.s]];
                                                this.X[this.s] = (byte)(this.k[this.s] / 2);
                                            }
                                        } else if (this.s != this.q) {
                                            this.T = 1;
                                            this.K[this.s] = 10;
                                            this.e();
                                        }
                                    }
                                } else if (this.o[this.s] == 1 && this.h[this.s] < n - 1) {
                                    if (this.b[this.h[this.s] + 1][this.g[this.s]] <= this.R[this.s]) {
                                        if (this.h[this.s] + 1 != this.w || this.g[this.s] != this.v + this.q || this.m[this.s] <= this.x) {
                                            this.D = true;
                                        } else {
                                            this.T = 1;
                                            this.K[this.s] = 10;
                                            this.e();
                                        }
                                        if (this.D) {
                                            this.t[this.s] = this.b[this.h[this.s] + 1][this.g[this.s]];
                                            this.b[this.h[this.s] + 1][this.g[this.s]] = 75;
                                            this.k[this.s] = this.g[this.l[this.s]];
                                            this.X[this.s] = (byte)(this.k[this.s] / 2);
                                        }
                                    } else if (this.s != this.q) {
                                        this.T = 1;
                                        this.K[this.s] = 10;
                                        this.e();
                                    }
                                }
                                this.n[this.s] = 0;
                            } else if (this.n[this.s] == 6 || this.n[this.s] == 7) {
                                byte by = this.s;
                                this.o[by] = (byte)(this.o[by] - 1);
                                byte by3 = this.s;
                                this.n[by3] = (byte)(this.n[by3] - 1);
                                byte by4 = this.s;
                                this.c[by4] = this.c[by4] - (8 - this.l[this.s]) / 2;
                                this.K[this.s] = 10;
                            } else if (this.n[this.s] == 3 || this.n[this.s] == 4) {
                                byte by = this.s;
                                this.o[by] = (byte)(this.o[by] + 1);
                                byte by5 = this.s;
                                this.n[by5] = (byte)(this.n[by5] + 1);
                                byte by6 = this.s;
                                this.c[by6] = this.c[by6] - (8 - this.l[this.s]) / 2;
                                this.K[this.s] = 10;
                            } else if (this.n[this.s] == 5) {
                                this.n[this.s] = 0;
                                byte by = this.s;
                                this.c[by] = this.c[by] - (8 - this.l[this.s]) / 2;
                                this.K[this.s] = 10;
                            } else if (this.s == this.q) {
                                this.K[this.s] = 10;
                            }
                            break block153;
                        }
                        if (this.k[this.s] == this.X[this.s] && this.X[this.s] != 0) {
                            this.b[this.h[this.s]][this.g[this.s]] = this.s[this.s];
                            if (this.o[this.s] == 3) {
                                if (this.q == this.s || this.g[this.s] == this.v + this.q && this.h[this.s] == this.w) {
                                    this.q = (short)(this.q + 1);
                                }
                                byte by = this.s;
                                this.g[by] = (short)(this.g[by] + 1);
                            } else if (this.o[this.s] == 7) {
                                if (this.q == this.s || this.g[this.s] == this.v + this.q && this.h[this.s] == this.w) {
                                    this.q = (short)(this.q - 1);
                                }
                                byte by = this.s;
                                this.g[by] = (short)(this.g[by] - 1);
                            } else if (this.o[this.s] == 5) {
                                if (this.q == this.s || this.g[this.s] == this.v + this.q && this.h[this.s] == this.w) {
                                    if (this.v + this.w <= this.d[3] + 1) {
                                        this.q = (short)(this.q - 1);
                                        this.v = (short)(this.v + 1);
                                    }
                                    this.w = (short)(this.w - 1);
                                }
                                byte by = this.s;
                                this.h[by] = (byte)(this.h[by] - 1);
                            } else if (this.o[this.s] == 1) {
                                if (this.q == this.s || this.g[this.s] == this.v + this.q && this.h[this.s] == this.w) {
                                    if (this.v + this.w >= this.d[0] + 1) {
                                        this.q = (short)(this.q + 1);
                                        this.v = (short)(this.v - 1);
                                    }
                                    this.w = (short)(this.w + 1);
                                }
                                byte by = this.s;
                                this.h[by] = (byte)(this.h[by] + 1);
                            }
                            this.s[this.s] = this.t[this.s];
                            this.b[this.h[this.s]][this.g[this.s]] = (byte)(this.s + 45);
                            this.X[this.s] = 0;
                            if (this.a[this.h[this.s]][this.g[this.s]] >= 94 && (this.g[this.s] < this.q - 5 - (this.a.nextInt() & 0x1F) % 30 || this.g[this.s] > this.q + 10 + (this.a.nextInt() & 0x1F) % 30) && this.s[this.s] == 0) {
                                this.a[this.h[this.s]][this.g[this.s]] = 0;
                            }
                        }
                    }
                    if (this.o[this.s] < 1) {
                        this.o[this.s] = 8;
                    } else if (this.o[this.s] > 8) {
                        this.o[this.s] = 1;
                    }
                    if (this.a > this.c[this.s] && this.S[this.s] > 0) {
                        this.c[this.s] = this.a + 1;
                    }
                    this.F();
                }
                this.t = (byte)(this.t + 1);
            }
            this.R = this.b[this.w][this.v + this.q];
            if (this.x > 0 && this.o != 2 && (this.R < 45 && this.R * 2 < this.x || this.R >= 45 && this.R <= 74 && this.m[this.R - 45] < this.x)) {
                this.x = (short)(this.x - 1);
            }
            if (this.D > 0) {
                this.M = 0;
                while (this.M < this.aF[this.B]) {
                    this.N = 0;
                    while (this.N < this.aE[this.B]) {
                        if (this.Y[this.C] + this.N - this.q > 0 && this.Y[this.C] + this.N - this.q < s - this.t - 1) {
                            this.a[this.aN[this.C] - this.M][this.Y[this.C] + this.N - this.q] = this.ag[3] + this.D;
                        }
                        ++this.N;
                    }
                    ++this.M;
                }
                if (this.D >= 4) {
                    this.D = 0;
                    this.Y[this.Q] = 0;
                } else {
                    this.D = (byte)(this.D + 1);
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void F() {
        this.D = false;
        if (this.v[this.s] > 0 && this.v[this.s] < 50) {
            this.r = this.h[this.s];
            this.s = this.x[this.s];
            this.x = true;
            if (this.r - this.q + 1 > 0 && this.r - this.q < s - this.t - 1) {
                this.D = true;
            }
            if (this.g[this.s] - this.q - this.t + 5 <= 0 || this.g[this.s] - this.q >= s - this.t - 1) {
                this.D = false;
            }
            if (this.v[this.s] == 1) {
                this.d[this.s] = this.a + this.ab[this.Q[this.s]];
                this.A[this.s] = 11;
                if (this.D && z) {
                    if (this.Q[this.s] == 0) {
                        this.b.a();
                    } else if (this.Q[this.s] == 1) {
                        this.c.a();
                    } else if (this.Q[this.s] != 2 && this.Q[this.s] == 3) {
                        this.d.a();
                    }
                }
            }
            this.w = this.z[this.s];
            this.N = 1;
            while (this.N <= this.aj[this.Q[this.s]]) {
                try {
                    if (this.w == 3) {
                        this.P = this.s;
                        this.O = this.r + this.N - this.q;
                        this.P = this.ad[this.Q[this.s]];
                    } else if (this.w == 7) {
                        this.P = this.s;
                        this.O = this.r - this.N - this.q;
                        this.P = this.af[this.Q[this.s]];
                    } else if (this.w == 1) {
                        this.P = this.s + this.N;
                        this.O = this.r - this.q;
                        this.P = this.ac[this.Q[this.s]];
                    } else if (this.w == 5) {
                        this.P = this.s - this.N;
                        this.O = this.r - this.q;
                        this.P = this.ae[this.Q[this.s]];
                    }
                    if ((this.O < 0 || this.O >= s - this.t - 1) && this.Q[this.s] != 2) {
                        this.D = false;
                    }
                    if ((this.P < 0 || this.P >= o) && this.Q[this.s] != 2) {
                        byte by = this.s;
                        this.v[by] = (byte)(this.v[by] + 1);
                        if (this.v[this.s] > 15) {
                            this.v[this.s] = 0;
                        }
                        return;
                    }
                    if (this.P >= 0 && this.P < o) {
                        this.R = this.b[this.P][this.O + this.q];
                        this.P = this.b[this.P][this.O + this.q];
                    }
                }
                catch (Exception exception) {}
                try {
                    if (this.v[this.s] >= this.ai[this.Q[this.s]]) {
                        this.v[this.s] = 0;
                        return;
                    }
                    if (this.v[this.s] <= this.am[this.Q[this.s]] && this.x) {
                        if (this.Q[this.s] == 0) {
                            if (this.a[62] != null && this.D) {
                                this.K = this.a[this.h[this.s]][this.g[this.s] - this.q];
                                this.L = this.P + this.v[this.s] - 1;
                                this.H();
                                this.a[this.h[this.s]][this.g[this.s] - this.q] = this.L;
                            }
                            this.x = false;
                        } else if (this.Q[this.s] == 1) {
                            if (this.D && this.b[this.P][this.O + this.q] < 6) {
                                this.K = this.a[this.P][this.O];
                                this.L = this.P;
                                this.H();
                                this.a[this.P][this.O] = this.L;
                            }
                        } else if (this.Q[this.s] == 3 && this.A[this.s] != 12) {
                            if (this.a[61] != null && this.D) {
                                this.K = this.a[this.h[this.s]][this.g[this.s] - this.q];
                                this.L = this.P + this.v[this.s] - 1;
                                this.H();
                                this.a[this.h[this.s]][this.g[this.s] - this.q] = this.L;
                                if (this.v[this.s] == 1) {
                                    byte by = this.s;
                                    this.B[by] = (byte)(this.B[by] + 1);
                                }
                            }
                            this.x = false;
                        } else if (this.Q[this.s] == 2 && this.N == 1) {
                            if (this.P >= 0 && this.P < o && (this.b[this.P][this.O + this.q] < 45 || this.b[this.P][this.O + this.q] > 75) && this.A[this.s] != 12 && this.D && this.P >= 0 && this.P < o) {
                                this.K = this.a[this.P][this.O];
                                this.L = this.P;
                                this.H();
                                this.a[this.P][this.O] = this.L;
                            }
                            if (this.w == 3) {
                                if (this.h[this.s] < this.m - 15) {
                                    byte by = this.s;
                                    this.h[by] = (short)(this.h[by] + 1);
                                }
                                if (this.a[66] != null && this.D) {
                                    this.M = 1;
                                    while (this.M <= 4) {
                                        if ((this.A[this.s] == 12 && this.i[this.s] >= this.O + this.q - this.M || this.A[this.s] != 12) && this.v[this.s] > this.M) {
                                            this.K = this.a[this.P][this.O - this.M];
                                            this.L = 56 + this.aw[this.M - 1];
                                            this.H();
                                            this.a[this.P][this.O - this.M] = this.L;
                                        }
                                        this.M = (short)(this.M + 1);
                                    }
                                }
                            } else if (this.w == 7) {
                                if (this.h[this.s] > 15) {
                                    byte by = this.s;
                                    this.h[by] = (short)(this.h[by] - 1);
                                }
                                if (this.a[66] != null && this.D) {
                                    this.M = 1;
                                    while (this.M <= 4) {
                                        if ((this.A[this.s] == 12 && this.i[this.s] <= this.O + this.q + this.M || this.A[this.s] != 12) && this.v[this.s] > this.M) {
                                            this.K = this.a[this.P][this.O + this.M];
                                            this.L = 56 + this.aw[this.M + 3];
                                            this.H();
                                            this.a[this.P][this.O + this.M] = this.L;
                                        }
                                        this.M = (short)(this.M + 1);
                                    }
                                }
                            } else if (this.w == 1) {
                                byte by = this.s;
                                this.x[by] = (byte)(this.x[by] + 1);
                                if (this.a[66] != null && this.D) {
                                    this.M = 1;
                                    while (this.M <= 4) {
                                        if ((this.A[this.s] == 12 && this.y[this.s] >= this.P - this.M || this.A[this.s] != 12) && this.v[this.s] > this.M && this.P - this.M < o) {
                                            this.K = this.a[this.P - this.M][this.O];
                                            this.L = 56 + this.aw[this.M + 7];
                                            this.H();
                                            this.a[this.P - this.M][this.O] = this.L;
                                        }
                                        this.M = (short)(this.M + 1);
                                    }
                                }
                            } else if (this.w == 5) {
                                byte by = this.s;
                                this.x[by] = (byte)(this.x[by] - 1);
                                if (this.a[66] != null && this.D) {
                                    this.M = 1;
                                    while (this.M <= 4) {
                                        if ((this.A[this.s] == 12 && this.y[this.s] <= this.P + this.M || this.A[this.s] != 12) && this.v[this.s] > this.M && this.P + this.M >= 0) {
                                            this.K = this.a[this.P + this.M][this.O];
                                            this.L = 56 + this.aw[this.M + 11];
                                            this.H();
                                            this.a[this.P + this.M][this.O] = this.L;
                                        }
                                        this.M = (short)(this.M + 1);
                                    }
                                }
                            }
                        }
                    }
                }
                catch (Exception exception) {}
                try {
                    if (this.R > 3 && this.R <= 74 && this.R != this.s + 45 && this.R != 75 && this.v[this.s] > this.ah[this.Q[this.s]] || this.A[this.s] == 12) {
                        if (this.A[this.s] != 12) {
                            this.i[this.s] = (short)(this.O + this.q);
                            this.y[this.s] = (byte)this.P;
                            this.w[this.s] = this.v[this.s];
                            this.A[this.s] = 12;
                            if (this.D && this.Q[this.s] == 2) {
                                this.d.a();
                            }
                            if (this.P >= 0 && this.P < o) {
                                this.R = this.b[this.y[this.s]][this.i[this.s]];
                                this.P = this.a[this.y[this.s]][this.i[this.s]];
                                this.G();
                            }
                        }
                        if (this.v[this.s] < this.ar[this.Q[this.s]] + this.w[this.s]) {
                            if (this.i[this.s] - this.q <= 0 || this.i[this.s] - this.q >= s - this.t - 1 || this.y[this.s] < 0 || this.y[this.s] >= n) break;
                            this.O = this.i[this.s] - this.q;
                            this.P = this.y[this.s];
                            this.K = this.a[this.P][this.O];
                            this.L = this.ag[this.Q[this.s]] + this.v[this.s] - this.w[this.s];
                            this.H();
                            this.a[this.P][this.O] = this.L;
                            break;
                        }
                        this.v[this.s] = 0;
                        this.A[this.s] = 0;
                        return;
                    }
                }
                catch (Exception exception) {}
                this.N = (short)(this.N + 1);
            }
            byte by = this.s;
            this.v[by] = (byte)(this.v[by] + 1);
        }
    }

    final void G() {
        try {
            if (this.R >= 45) {
                this.Q = (byte)(this.R - 45);
                if (this.Q < 15) {
                    this.z = 1;
                } else if (this.Q >= 15) {
                    this.A = 1;
                }
                this.W[this.Q] = (byte)((this.z[this.s] + 4) % 8);
                if (this.S[this.Q] > 0) {
                    short s = this.Q;
                    this.S[s] = (byte)(this.S[s] - (this.Z[this.Q[this.s]] + (this.a.nextInt() & 0x7F) % this.aa[this.Q[this.s]]));
                    if (this.S[this.Q] <= 0) {
                        this.S[this.Q] = 0;
                        if (this.Q == this.q) {
                            this.q = (byte)30;
                            this.o = 1;
                            this.x = (short)(this.x + 12);
                        }
                        this.v[this.Q] = 50;
                        if (this.Q < 15) {
                            this.a[7] = (byte)(this.a[7] - 1);
                        } else if (this.Q >= 15) {
                            this.b[7] = (byte)(this.b[7] - 1);
                        }
                        if (this.Q < 15) {
                            this.b = "\u0412\u0430\u0448 \u0440\u043e\u0431\u043e\u0442 " + this.a[this.U[this.Q]] + " \u0443\u043d\u0438\u0447\u0442\u043e\u0436\u0435\u043d.";
                            this.al = this.ak;
                        } else {
                            this.b = "\u0420\u043e\u0431\u043e\u0442 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430 \u0443\u043d\u0438\u0447\u0442\u043e\u0436\u0435\u043d!";
                            this.al = this.ai;
                        }
                        this.am = 1;
                        this.aG = this.g + 4 + this.i - 128;
                        this.aH = this.g + this.i - 68;
                        this.aI = this.h + this.j - 10;
                        this.aJ = 0;
                        this.aK = this.b.length();
                        this.P = false;
                        this.aL = 2;
                        this.aM = 1;
                        this.Q = false;
                        this.R();
                    }
                }
            } else if (this.P < 0) {
                int n = this.P * -1;
                this.aa[n] = (short)(this.aa[n] - this.Z[this.Q[this.s]]);
                if (this.aa[this.P * -1] <= 0) {
                    this.Q = (short)(this.P * -1);
                    this.O = (short)(this.a[this.aN[this.Q]][this.Y[this.Q]] - 76);
                    this.M = this.s;
                    this.s = (byte)30;
                    this.s[this.s] = this.b[this.aO[this.Q]][this.Z[this.Q]] >= 45 && this.b[this.aO[this.Q]][this.Z[this.Q]] <= 74 ? this.s[this.b[this.aO[this.Q]][this.Z[this.Q]] - 45] : this.b[this.aO[this.Q]][this.Z[this.Q]];
                    this.ab = true;
                    this.r();
                    this.s = (byte)this.M;
                    if (this.O == 0) {
                        this.U = this.Q;
                    } else if (this.O == 1) {
                        this.U = this.R;
                    } else if (this.O == 3) {
                        this.U = this.S;
                    } else if (this.O == 2) {
                        this.U = this.T;
                    }
                    this.C = (byte)this.Q;
                    this.B = (byte)this.O;
                    this.D = 1;
                    this.Q = this.aE[this.O];
                    if (this.O == 0) {
                        this.Q = (byte)(this.Q + 2);
                    }
                    this.P = 0;
                    while (this.P < this.aF[this.O]) {
                        this.O = 0;
                        while (this.O < this.Q) {
                            if (this.b[this.aN[this.Q] - this.P][this.Y[this.Q] + this.O] < 45 && this.b[this.aN[this.Q] - this.P][this.Y[this.Q] + this.O] != 0) {
                                this.a[this.aN[this.Q] - this.P][this.Y[this.Q] + this.O] = this.U[this.aF[this.O] - 1 - this.P][this.O] > 0 ? (this.a[this.U[this.aF[this.O] - 1 - this.P][this.O] + 76] == null ? 86 : (byte)(this.U[this.aF[this.O] - 1 - this.P][this.O] + 76)) : 0;
                                this.b[this.aN[this.Q] - this.P][this.Y[this.Q] + this.O] = 6;
                            }
                            if (this.Y[this.Q] + this.O - this.q > 0 && this.Y[this.Q] + this.O - this.q < s - this.t - 1) {
                                this.a[this.aN[this.Q] - this.P][this.Y[this.Q] + this.O - this.q] = this.ag[3];
                            }
                            ++this.O;
                        }
                        ++this.P;
                    }
                    if (this.b[this.aO[this.Q]][this.Z[this.Q]] >= 45 && this.b[this.aO[this.Q]][this.Z[this.Q]] <= 74) {
                        this.s[this.b[this.aO[this.Q]][this.Z[this.Q]] - 45] = 0;
                    } else {
                        this.b[this.aO[this.Q]][this.Z[this.Q]] = 0;
                    }
                    this.a[this.aN[this.Q]][this.Y[this.Q]] = 0;
                    this.a[this.aO[this.Q]][this.Z[this.Q]] = 0;
                    if (this.aR[this.Q] == 9) {
                        this.u = true;
                    } else if (this.aR[this.Q] == 10) {
                        this.v = true;
                    } else if (this.aR[this.Q] == 8) {
                        this.w = true;
                    }
                    this.e.a((byte)3);
                    this.e.a();
                }
            } else if (this.P == 108 || this.P == 109 || this.P == 110) {
                this.a[this.y[this.s]][this.i[this.s]] = 111;
                this.b[this.y[this.s]][this.i[this.s]] = 0;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void H() {
        try {
            this.Y[0] = (byte)(this.K & 0xFF);
            this.Y[1] = (byte)(this.K >> 8 & 0xFF);
            this.Y[2] = (byte)(this.K >> 16 & 0xFF);
            this.Y[3] = (byte)(this.K >> 24 & 0xFF);
            if (this.D) {
                if (this.Y[0] == 0) {
                    this.Y[0] = (byte)this.L;
                } else if (this.Y[1] == 0) {
                    this.Y[1] = (byte)this.L;
                } else if (this.Y[2] == 0) {
                    this.Y[2] = (byte)this.L;
                } else if (this.Y[3] == 0) {
                    this.Y[3] = (byte)this.L;
                }
                this.L = (this.Y[3] << 24) + (this.Y[2] << 16) + (this.Y[1] << 8) + this.Y[0];
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void I() {
        try {
            if (this.i && (this.v[this.q] < 1 || this.v[this.q] > 6)) {
                this.n[this.q] = 7;
            } else if (this.h && (this.v[this.q] < 1 || this.v[this.q] > 6)) {
                this.n[this.q] = 3;
            } else if (this.f) {
                this.n[this.q] = 1;
            } else if (this.g) {
                this.o = 1;
                this.x = (short)(this.x + 12);
                this.G[this.q] = 1;
                this.r[this.q] = 0;
                this.q[this.q] = this.r[this.q];
                this.q = (byte)30;
                this.n[this.q] = 0;
            }
            if (this.j && this.v[this.q] == 0 && !this.i && !this.h && this.d[this.s] <= this.a) {
                this.v[this.q] = 1;
                this.z[this.q] = this.o[this.q];
                this.h[this.q] = this.g[this.q];
                this.x[this.q] = this.h[this.q];
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void J() {
        try {
            this.z = this.t[1];
            this.v = (byte)-100;
            this.am = (byte)2;
            this.aG = 0;
            this.aH = 0;
            this.aM = 3;
            this.R();
            this.y = this.F[this.s];
            this.b = System.currentTimeMillis();
            this.q = true;
            if (this.G == 1) {
                this.s = (byte)30;
                this.R[this.s] = 0;
                this.Q[this.s] = 0;
                this.P[this.s] = 0;
                this.U[this.s] = (byte)((this.a.nextInt() & 0x3F) % this.a.length);
                this.T[this.s] = 99;
                this.p[this.s] = 0;
            } else if (this.G == 2) {
                this.q = (byte)30;
                if (this.o[this.s] == 2 || this.o[this.s] == 4 || this.o[this.s] == 6 || this.o[this.s] == 8) {
                    byte by = this.s;
                    this.o[by] = (byte)(this.o[by] - 1);
                }
            }
            this.D = false;
            this.t = true;
            this.Q = 0;
            this.aH = this.g + this.i;
            this.aJ = 0;
            this.P = true;
            this.aM = 1;
            this.al = this.ai;
            this.S[30] = 99;
            this.n[this.s] = 0;
            this.Q = 1;
            this.w = (byte)8;
            block2: while (true) {
                this.a.setClip(0, 0, (int)this.e, (int)this.f);
                this.a.setColor(0);
                this.a.fillRect(0, 0, (int)this.e, (int)this.f);
                if (this.a[47] != null) {
                    this.a.drawImage(this.a[47], this.g + this.E[0], this.h + this.F[0], 20);
                }
                if (this.G == 2) {
                    this.a.setColor(0);
                    this.a.fillRect(this.g + this.R[0], this.h + this.S[0], (int)this.R[1], (int)this.S[1]);
                    this.a.setColor(661760);
                    this.M = this.R[0];
                    while (this.M < this.R[0] + this.R[1]) {
                        this.a.drawLine(this.g + this.M, this.h + this.S[0], this.g + this.M, this.h + this.S[0] + this.S[1]);
                        this.M += 5;
                    }
                    this.a.setColor(661760);
                    this.M = this.S[0];
                    while (this.M < this.S[0] + this.S[1]) {
                        this.a.drawLine(this.g + this.R[0], this.h + this.M, this.g + this.R[0] + this.R[1], this.h + this.M);
                        this.M += 5;
                    }
                    this.a.setColor(1129472);
                    this.a.drawRect(this.g + this.R[4], this.h + this.S[4], (int)this.R[5], (int)this.S[5]);
                    this.a.setColor(1190912);
                    this.a.fillRect(this.g + this.R[2], this.h + this.S[2], (int)this.R[3], (int)this.S[3]);
                    this.a.setColor(1129472);
                    this.a.drawRect(this.g + this.R[2], this.h + this.S[2], (int)this.R[3], (int)this.S[3]);
                }
                while (!this.q) {
                    if (System.currentTimeMillis() > this.b) {
                        this.w = this.w == 8 ? (byte)1 : (byte)(this.w + 1);
                        this.b += 800L;
                        break;
                    }
                    if (this.G == 1) {
                        if (this.g && this.Q < 5) {
                            this.g = false;
                            this.Q = (byte)(this.Q + 1);
                            if (this.Q == 4 && !this.t) {
                                this.Q = (byte)(this.Q + 1);
                            }
                            this.q = true;
                            continue;
                        }
                        if (this.f && this.Q > 0) {
                            this.f = false;
                            this.Q = (byte)(this.Q - 1);
                            if (this.Q == 4 && !this.t) {
                                this.Q = (byte)(this.Q - 1);
                            }
                            this.q = true;
                            continue;
                        }
                        if (this.i) {
                            this.i = false;
                            if (this.Q == 0) {
                                if (this.U[this.s] < this.a.length - 1) {
                                    byte by = this.s;
                                    this.U[by] = (byte)(this.U[by] + 1);
                                } else {
                                    this.U[this.s] = 0;
                                }
                            } else if (this.Q == 1) {
                                if (this.P[this.s] < 2) {
                                    byte by = this.s;
                                    this.P[by] = (byte)(this.P[by] + 1);
                                } else {
                                    this.P[this.s] = 0;
                                }
                            } else if (this.Q == 2) {
                                if (this.Q[this.s] < 3) {
                                    byte by = this.s;
                                    this.Q[by] = (byte)(this.Q[by] + 1);
                                } else {
                                    this.Q[this.s] = 0;
                                }
                            } else if (this.Q == 3) {
                                if (this.R[this.s] < 2) {
                                    byte by = this.s;
                                    this.R[by] = (byte)(this.R[by] + 1);
                                } else {
                                    this.R[this.s] = 0;
                                }
                            }
                            this.q = true;
                            continue;
                        }
                        if (this.h) {
                            this.h = false;
                            if (this.Q == 0) {
                                if (this.U[this.s] > 0) {
                                    byte by = this.s;
                                    this.U[by] = (byte)(this.U[by] - 1);
                                } else {
                                    this.U[this.s] = (byte)(this.a.length - 1);
                                }
                            } else if (this.Q == 1) {
                                if (this.P[this.s] > 0) {
                                    byte by = this.s;
                                    this.P[by] = (byte)(this.P[by] - 1);
                                } else {
                                    this.P[this.s] = 2;
                                }
                            } else if (this.Q == 2) {
                                if (this.Q[this.s] > 0) {
                                    byte by = this.s;
                                    this.Q[by] = (byte)(this.Q[by] - 1);
                                } else {
                                    this.Q[this.s] = 3;
                                }
                            } else if (this.Q == 3) {
                                if (this.R[this.s] > 0) {
                                    byte by = this.s;
                                    this.R[by] = (byte)(this.R[by] - 1);
                                } else {
                                    this.R[this.s] = 2;
                                }
                            }
                            this.q = true;
                            continue;
                        }
                        if (this.j && this.Q == 4 || this.k && this.t) {
                            this.k = false;
                            this.Q = (byte)4;
                            break block2;
                        }
                        if ((!this.j || this.Q != 5) && !this.l) continue;
                        this.l = false;
                        this.Q = (byte)5;
                        break block2;
                    }
                    if (this.G != 2) continue;
                    if (this.D) {
                        if (this.h) {
                            this.h = false;
                            if (this.Q == 1) {
                                if (this.F[this.s] > 11) {
                                    byte by = this.s;
                                    this.F[by] = (byte)(this.F[by] - 1);
                                } else {
                                    this.F[this.s] = 15;
                                }
                            } else if (this.Q == 2) {
                                if (this.F[this.s] > 31) {
                                    byte by = this.s;
                                    this.F[by] = (byte)(this.F[by] - 1);
                                } else {
                                    this.F[this.s] = 36;
                                }
                            } else if (this.Q == 3) {
                                if (this.V[this.s] > -50) {
                                    byte by = this.s;
                                    this.V[by] = (byte)(this.V[by] - 1);
                                }
                            } else if (this.Q == 4) {
                                this.F[this.s] = 0;
                            } else if (this.Q == 5) {
                                this.p[this.s] = 1;
                            }
                            this.q = true;
                            continue;
                        }
                        if (this.i) {
                            this.i = false;
                            if (this.Q == 1) {
                                if (this.F[this.s] < 15) {
                                    byte by = this.s;
                                    this.F[by] = (byte)(this.F[by] + 1);
                                } else {
                                    this.F[this.s] = 11;
                                }
                            } else if (this.Q == 2) {
                                if (this.F[this.s] < 36) {
                                    byte by = this.s;
                                    this.F[by] = (byte)(this.F[by] + 1);
                                } else {
                                    this.F[this.s] = 31;
                                }
                            } else if (this.Q == 3) {
                                if (this.V[this.s] < 50) {
                                    byte by = this.s;
                                    this.V[by] = (byte)(this.V[by] + 1);
                                }
                            } else if (this.Q == 4) {
                                this.F[this.s] = 0;
                            } else if (this.Q == 5) {
                                this.p[this.s] = 0;
                            }
                            this.q = true;
                            continue;
                        }
                        if (!this.j) continue;
                        this.j = false;
                        this.D = false;
                        this.q = true;
                        continue;
                    }
                    if (this.g && this.Q <= 6) {
                        this.g = false;
                        this.Q = (byte)(this.Q + 1);
                        this.q = true;
                        continue;
                    }
                    if (this.f && this.Q > 1) {
                        this.f = false;
                        this.Q = (byte)(this.Q - 1);
                        this.q = true;
                        continue;
                    }
                    if (this.j && this.Q <= 5) {
                        this.j = false;
                        this.D = true;
                        if (this.Q == 1) {
                            this.F[this.s] = 11;
                        } else if (this.Q == 2) {
                            this.F[this.s] = 31;
                        } else if (this.Q == 3) {
                            this.V[this.s] = 0;
                            this.F[this.s] = 50;
                        } else if (this.Q == 4) {
                            this.F[this.s] = 0;
                        }
                        this.q = true;
                        continue;
                    }
                    if (this.j && this.Q == 6 || this.l) {
                        this.l = false;
                        this.Q = (byte)6;
                        break block2;
                    }
                    if ((!this.j || this.Q != 7) && !this.k) continue;
                    this.j = false;
                    this.k = false;
                    this.Q = (byte)7;
                    break block2;
                }
                this.q = false;
                if (this.G == 1) {
                    if (this.Q < 4) {
                        this.a.setClip(this.g + this.K[this.Q * 2], this.h + this.L[this.Q * 2], (int)this.G[3], (int)this.H[3]);
                        this.a.drawImage(this.a[46], this.g + this.K[this.Q * 2] - this.E[3], this.h + this.L[this.Q * 2] - this.F[3], 20);
                        this.a.setClip(this.g + this.K[this.Q * 2 + 1], this.h + this.L[this.Q * 2 + 1], (int)this.G[4], (int)this.H[4]);
                        this.a.drawImage(this.a[46], this.g + this.K[this.Q * 2 + 1] - this.E[4], this.h + this.L[this.Q * 2 + 1] - this.F[4], 20);
                    } else if (this.Q == 4) {
                        this.a.setClip(this.g + this.I[2], this.h + this.J[2], (int)this.G[2], (int)this.H[2]);
                        this.a.drawImage(this.a[46], this.g + this.I[2] - this.E[2], this.h + this.J[2] - this.F[2], 20);
                    } else if (this.Q == 5) {
                        this.a.setClip(this.g + this.I[1], this.h + this.J[1], (int)this.G[1], (int)this.H[1]);
                        this.a.drawImage(this.a[46], this.g + this.I[1] - this.E[1], this.h + this.J[1] - this.F[1], 20);
                    }
                    this.P = 0;
                    while (this.P <= 2) {
                        this.b = Integer.toString(this.a[this.P]);
                        this.aG = this.g + this.M[this.P + 4];
                        this.aI = this.h + this.N[4];
                        this.aK = this.b.length();
                        this.b(this.a);
                        this.al = this.a[this.P] < this.az[this.P] ? this.ak : this.ai;
                        this.b = Integer.toString(this.az[this.P]);
                        this.aG = this.g + this.M[this.P + 4];
                        this.aI = this.h + this.N[8];
                        this.aK = this.b.length();
                        this.b(this.a);
                        this.al = this.ai;
                        this.P = (short)(this.P + 1);
                    }
                    this.b = "\u0411\u0430\u0437\u0430 - '" + this.n[this.aR[this.a[this.w][this.v + this.q - 1] * -1]] + "'";
                    this.aG = this.g + this.P[20];
                    this.aI = this.h + this.Q[20];
                    this.aK = this.b.length();
                    this.al = this.ai;
                    this.b(this.a);
                } else if (this.G == 2) {
                    if (this.F[this.s] == 11) {
                        this.b = this.k[0];
                    } else if (this.F[this.s] == 12) {
                        this.b = this.k[1];
                    } else if (this.F[this.s] == 13) {
                        this.b = this.k[2];
                    } else if (this.F[this.s] == 14) {
                        this.b = this.k[3];
                    } else if (this.F[this.s] == 15) {
                        this.b = this.k[4];
                    } else if (this.F[this.s] == 31) {
                        this.b = this.l[0];
                    } else if (this.F[this.s] == 32) {
                        this.b = this.l[1];
                    } else if (this.F[this.s] == 33) {
                        this.b = this.l[2];
                    } else if (this.F[this.s] == 34) {
                        this.b = this.l[3];
                    } else if (this.F[this.s] == 35) {
                        this.b = this.l[4];
                    } else if (this.F[this.s] == 36) {
                        this.b = this.l[5];
                    } else if (this.F[this.s] == 0) {
                        this.b = this.m[0];
                    } else if (this.F[this.s] == 50 && this.V[this.s] >= 0) {
                        this.b = Integer.toString(this.V[this.s] / 10) + "." + Integer.toString(this.V[this.s] % 10) + " " + "\u043a\u043c";
                        this.b = this.m[2] + " " + this.b;
                        this.p[this.s] = 0;
                    } else if (this.F[this.s] == 50 && this.V[this.s] < 0) {
                        this.b = Integer.toString(this.V[this.s] / 10 * -1) + "." + Integer.toString(this.V[this.s] % 10 * -1) + " " + "\u043a\u043c";
                        this.b = this.m[1] + " " + this.b;
                        this.p[this.s] = 1;
                    }
                    this.al = this.D ? this.aj : this.ai;
                    this.aG = this.g + this.P[0];
                    this.aI = this.h + this.Q[0];
                    this.aK = this.b.length();
                    this.b(this.a);
                    if (this.D && this.Q != 4) {
                        this.N = this.I[3];
                        this.N = this.Q != 5 ? (short)(this.Q[0] + 1) : (short)(this.Q[5] + 1);
                        this.a.setClip(this.g + this.N, this.h + this.N, (int)this.G[3], (int)this.H[3]);
                        this.a.drawImage(this.a[46], this.g + this.N - this.E[3], this.h + this.N - this.F[3], 20);
                        if (this.e > 176) {
                            this.a.setClip(this.g + 176 - this.N - 2, this.h + this.N, (int)this.G[4], (int)this.H[4]);
                            this.a.drawImage(this.a[46], this.g + 176 - this.N - 2 - this.E[4], this.h + this.N - this.F[4], 20);
                        } else if (this.e == 130) {
                            this.a.setClip(this.g + this.i - this.N - 2 - 4, this.h + this.N, (int)this.G[4], (int)this.H[4]);
                            this.a.drawImage(this.a[46], this.g + this.i - this.N - 2 - this.E[4] - 4, this.h + this.N - this.F[4], 20);
                        } else if (this.e == 132) {
                            this.a.setClip(this.g + this.i - this.N - 2 - 6, this.h + this.N, (int)this.G[4], (int)this.H[4]);
                            this.a.drawImage(this.a[46], this.g + this.i - this.N - 2 - this.E[4] - 6, this.h + this.N - this.F[4], 20);
                        } else {
                            this.a.setClip(this.g + this.i - this.N - 2, this.h + this.N, (int)this.G[4], (int)this.H[4]);
                            this.a.drawImage(this.a[46], this.g + this.i - this.N - 2 - this.E[4], this.h + this.N - this.F[4], 20);
                        }
                    }
                    this.M = 1;
                    while (this.M <= 5) {
                        this.al = this.Q == this.M ? this.aj : this.ai;
                        this.b = this.j[this.M];
                        if (this.M == 5) {
                            if (this.p[this.s] == 0) {
                                this.b = this.b + "\u0412\u043e\u0441\u0442\u043e\u043a";
                            } else if (this.p[this.s] == 1) {
                                this.b = this.b + "\u0417\u0430\u043f\u0430\u0434";
                            }
                        }
                        this.aG = this.g + this.P[this.M];
                        this.aI = this.h + this.Q[this.M];
                        this.aK = this.b.length();
                        this.b(this.a);
                        this.al = this.ai;
                        ++this.M;
                    }
                    this.a.setClip(this.g + this.P[10], this.h + this.Q[10], (int)this.P[9], (int)this.Q[9]);
                    this.a.drawImage(this.a[46], this.g + this.P[10] - this.P[8], this.h + this.Q[10] - this.Q[8], 20);
                    this.a.setClip(this.g + this.P[15], this.h + this.Q[15], (int)this.P[14], (int)this.Q[14]);
                    this.a.drawImage(this.a[46], this.g + this.P[15] - this.P[13], this.h + this.Q[15] - this.Q[13], 20);
                    if (this.Q == 7) {
                        this.a.setClip(this.g + this.P[10], this.h + this.Q[10], (int)this.P[7], (int)this.Q[7]);
                        this.a.drawImage(this.a[46], this.g + this.P[10] - this.P[6], this.h + this.Q[10] - this.Q[6], 20);
                    } else if (this.Q == 6) {
                        this.a.setClip(this.g + this.P[15], this.h + this.Q[15], (int)this.P[12], (int)this.Q[12]);
                        this.a.drawImage(this.a[46], this.g + this.P[15] - this.P[11], this.h + this.Q[15] - this.Q[11], 20);
                    }
                }
                this.N = 0;
                this.M = 0;
                while (this.M < 3) {
                    if (this.M == 0) {
                        this.M = this.R[this.s];
                    } else if (this.M == 1) {
                        this.M = this.Q[this.s] + this.a[2].length;
                    } else if (this.M == 2) {
                        this.M = this.P[this.s] + this.a[2].length + this.a[1].length;
                    }
                    this.N = (short)(this.N + this.b[this.M][this.w - 1]);
                    this.M = (short)(this.M + 1);
                }
                this.E = this.g + 33;
                this.F = this.h + 32 + this.N / 2;
                this.M = 0;
                while (this.M < 3) {
                    this.az[this.M] = 0;
                    ++this.M;
                }
                this.N = 0;
                while (this.N < this.a.length) {
                    if (this.N == 0) {
                        this.M = this.R[this.s];
                        this.O = this.R[this.s];
                    } else if (this.N == 1) {
                        this.M = this.Q[this.s] + this.a[2].length;
                        this.O = this.Q[this.s];
                    } else if (this.N == 2) {
                        this.M = this.P[this.s] + this.a[2].length + this.a[1].length;
                        this.O = this.P[this.s];
                    }
                    this.x = this.N == 0 ? (this.R[this.s] == 2 ? (byte)((this.w - 1) % 2) : (byte)((this.w - 1) % 4)) : (byte)(this.w - 1);
                    this.a.setClip(this.E - (this.e[this.M][this.x] - this.c[this.M][this.x]), this.F - this.d[this.M][this.x], this.c[this.M][this.x + 1] - this.c[this.M][this.x], this.a[31 + this.M].getHeight());
                    this.a.drawImage(this.a[31 + this.M], this.E - this.e[this.M][this.x], this.F - this.d[this.M][this.x], 20);
                    this.F -= this.b[this.M][this.x];
                    this.a.setClip((int)this.g, (int)this.h, this.i - 1, this.j - 1);
                    if (this.G == 1) {
                        this.al = 3 - this.N == this.Q ? this.aj : this.ai;
                        this.b = this.a[2 - this.N][this.O];
                        this.aG = this.g + this.M[this.N];
                        this.aI = this.h + this.N[2 - this.N];
                        this.aK = this.b.length();
                        this.b(this.a);
                        this.P = 0;
                        while (this.P < 3) {
                            this.b = Integer.toString(this.g[2 - this.N][this.O * 3 + this.P]);
                            this.aG = this.g + this.M[this.P + 4];
                            this.aI = this.h + this.N[2 - this.N + 5];
                            this.b(this.a);
                            short s = this.P;
                            this.az[s] = (byte)(this.az[s] + this.g[2 - this.N][this.O * 3 + this.P]);
                            this.P = (short)(this.P + 1);
                        }
                        this.t = this.a[0] >= this.az[0] && this.a[1] >= this.az[1] && this.a[2] >= this.az[2];
                    }
                    this.al = this.ai;
                    ++this.N;
                }
                this.al = this.Q == 0 ? this.aj : this.ai;
                this.b = this.a[this.U[this.s]];
                this.aG = this.g + this.M[3];
                this.aI = this.h + this.N[3];
                this.aK = this.b.length();
                this.b(this.a);
                this.al = this.ai;
                this.N = this.H[5] * this.S[this.s] / this.T[this.s];
                this.M = this.N > this.H[5] / 4 * 3 ? 0 : (this.N > this.H[5] / 4 * 2 ? 1 : (this.N > this.H[5] / 4 ? 2 : 3));
                this.a.setClip(this.g + this.I[5], this.h + this.J[5] - this.N, (int)this.G[5], this.N);
                this.a.drawImage(this.a[46], this.g + this.I[5] - this.O[this.M], this.h + this.J[5] - this.F[5], 20);
                this.a.setClip((int)this.g, (int)this.h, this.i - 1, this.j - 1);
                this.N = 0;
                if (this.Q[this.s] == 3) {
                    this.N = 2;
                } else if (this.Q[this.s] == 2) {
                    this.N = 1;
                }
                this.aA[0] = (byte)(5 + this.R[this.s] - this.N);
                this.aA[1] = (byte)((this.R[this.s] + 1) * 2);
                this.aA[2] = (byte)((this.P[this.s] + 1) * 2);
                this.aA[3] = (byte)(this.Q[this.s] * 2 + 1);
                this.aA[4] = (byte)(8 - (this.ab[this.Q[this.s]] - 1) / 3);
                this.M = this.f[0][this.P[this.s]] + this.f[1][this.Q[this.s]] + this.f[2][this.R[this.s]];
                this.aA[5] = (byte)(this.M * 8 / 99 - 1);
                this.M = 0;
                while (this.M <= 5) {
                    this.N = 0;
                    while (this.N < 8) {
                        if (this.aA[this.M] >= this.N) {
                            this.a.setColor(3521536);
                        } else {
                            this.a.setColor(1853696);
                        }
                        if (this.N == 0) {
                            this.al = this.ai;
                            this.b = Integer.toString(this.aA[this.M]);
                            this.aG = this.g + this.T[0];
                            this.aI = this.h + this.U[this.M];
                            this.aK = this.b.length();
                            this.b(this.a);
                        }
                        ++this.N;
                    }
                    ++this.M;
                }
                this.flushGraphics(this.g, this.h, this.i, this.j);
            }
            if (this.Q == 4) {
                this.s = (byte)30;
                this.c = 1;
                this.g[this.s] = (short)(this.v - 1 + this.q);
                this.h[this.s] = (byte)(this.w + 2);
                this.F[this.s] = 0;
                this.G[this.s] = 91;
                this.s[this.s] = -10;
                if (this.b()) {
                    this.M = 0;
                    while (this.M <= 2) {
                        int n = this.M;
                        this.a[n] = (byte)(this.a[n] - this.az[this.M]);
                        ++this.M;
                    }
                    this.O = (byte)(this.a[this.w][this.v + this.q - 1] * -1);
                    this.f.a();
                }
                this.o = 1;
                this.x = (short)(this.x + 12);
            } else if (this.Q == 7 && this.G == 2) {
                this.o = (byte)2;
                this.q = this.s;
            } else if (this.Q == 5 && this.G == 1 || this.Q == 6 && this.G == 2) {
                this.o = 1;
                this.x = (short)(this.x + 12);
                if (this.y != this.F[this.s] || this.G != 2) {
                    this.G[this.s] = 1;
                }
            }
            System.gc();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void K() {
        try {
            try {
                this.a[69] = Image.createImage((String)"/graphics/splash.png");
            }
            catch (Exception exception) {}
            if (this.G == 0) {
                this.H = 0;
            } else if (this.G == 7 || this.G == 3) {
                this.H = (byte)7;
            }
            while (this.I != 13) {
                this.a.setClip((int)this.g, (int)this.h, (int)this.i, (int)this.j);
                this.Q = 0;
                if (this.C && this.B) {
                    if (this.y) {
                        while (this.A < 110) {
                            this.A = (short)(this.A + this.K);
                            if (this.A >= 110) {
                                this.A = (short)110;
                            }
                            this.L();
                        }
                    }
                } else {
                    this.A = (short)110;
                }
                this.L();
                this.m = false;
                this.q = true;
                this.I = (byte)10;
                if (this.G != 6) {
                    while (this.I == 10) {
                        this.y = false;
                        if (this.G == 3) {
                            if (this.q) {
                                this.L();
                                this.m = false;
                                this.q = false;
                            }
                            if (!this.m && !this.l) continue;
                            this.m = false;
                            this.y = true;
                            this.I = (byte)13;
                            continue;
                        }
                        if (this.G == 0) {
                            this.Q = 0;
                            this.I = (byte)9;
                            while (this.I == 9) {
                                if (this.m) {
                                    this.L();
                                }
                                if (this.f) {
                                    this.f = false;
                                    this.Q = (byte)(this.Q - 1);
                                    if (this.Q >= 0) continue;
                                    this.Q = (byte)(this.c.length - 1);
                                    continue;
                                }
                                if (this.g) {
                                    this.g = false;
                                    this.Q = (byte)(this.Q + 1);
                                    if (this.Q != (byte)this.c.length) continue;
                                    this.Q = 0;
                                    continue;
                                }
                                if (this.j && this.Q == 0) {
                                    this.j = false;
                                    this.I = (byte)10;
                                    this.G = (byte)4;
                                    continue;
                                }
                                if (this.j && this.Q == 1) {
                                    this.j = false;
                                    this.H = this.G;
                                    this.J = 1;
                                    this.y = true;
                                    this.I = (byte)12;
                                    continue;
                                }
                                if (this.j && this.Q == 2) {
                                    this.j = false;
                                    this.g[0] = this.c[this.Q] + " ?";
                                    this.G = (byte)8;
                                    if (this.a()) {
                                        if (!this.d()) {
                                            this.L = 1;
                                            this.H = 0;
                                            this.G = (byte)9;
                                            this.I = (byte)10;
                                            continue;
                                        }
                                        this.af = true;
                                        this.I = (byte)13;
                                        continue;
                                    }
                                    this.af = true;
                                    this.G = 0;
                                    continue;
                                }
                                if (this.j && this.Q == 3) {
                                    this.j = false;
                                    this.H = this.G;
                                    this.J = (byte)2;
                                    this.y = true;
                                    this.I = (byte)12;
                                    continue;
                                }
                                if (this.j && this.Q == 4) {
                                    this.j = false;
                                    this.I = (byte)10;
                                    this.G = (byte)5;
                                    continue;
                                }
                                if (this.j && this.Q == 5) {
                                    this.j = false;
                                    this.J = (byte)7;
                                    this.y = true;
                                    this.I = (byte)12;
                                    continue;
                                }
                                if (!this.j || this.Q != 6) continue;
                                this.j = false;
                                this.g[0] = this.c[this.Q] + " ?";
                                this.G = (byte)8;
                                if (this.a()) {
                                    this.y = true;
                                    this.I = (byte)13;
                                    this.B();
                                    this.a.notifyDestroyed();
                                    continue;
                                }
                                this.G = 0;
                            }
                            continue;
                        }
                        if (this.G == 4) {
                            this.Q = 0;
                            this.I = (byte)9;
                            while (this.I == 9) {
                                if (this.m) {
                                    this.L();
                                }
                                if (this.f) {
                                    this.f = false;
                                    if (this.Q <= 0) continue;
                                    this.Q = (byte)(this.Q - 1);
                                    continue;
                                }
                                if (this.g) {
                                    this.g = false;
                                    if (this.Q + 1 >= this.h && (!this.b || this.Q + 1 >= 3)) continue;
                                    this.Q = (byte)(this.Q + 1);
                                    continue;
                                }
                                if (!this.j) continue;
                                this.j = false;
                                if (this.Q == 0) {
                                    this.g = 1;
                                } else if (this.Q == 1) {
                                    this.g = (byte)2;
                                } else if (this.Q == 2) {
                                    this.g = (byte)3;
                                }
                                this.J = (byte)(this.g + 3 - 1);
                                this.y = true;
                                this.I = (byte)12;
                                this.P();
                                this.af = true;
                            }
                            continue;
                        }
                        if (this.G == 7) {
                            this.Q = 0;
                            this.I = (byte)9;
                            while (this.I == 9) {
                                if (this.m) {
                                    this.L();
                                }
                                if (this.f) {
                                    this.f = false;
                                    this.Q = (byte)(this.Q - 1);
                                    if (this.Q >= 0) continue;
                                    this.Q = (byte)(this.e.length - 1);
                                    continue;
                                }
                                if (this.g) {
                                    this.g = false;
                                    this.Q = (byte)(this.Q + 1);
                                    if (this.Q != (byte)this.e.length) continue;
                                    this.Q = 0;
                                    continue;
                                }
                                if ((this.j || this.l) && this.Q == 0) {
                                    this.j = false;
                                    this.l = false;
                                    this.y = true;
                                    this.I = (byte)13;
                                    continue;
                                }
                                if (this.j && this.Q == 1) {
                                    this.j = false;
                                    this.y = true;
                                    this.I = (byte)13;
                                    if (this.c()) continue;
                                    this.L = (byte)2;
                                    this.H = (byte)7;
                                    this.G = (byte)9;
                                    this.I = (byte)10;
                                    continue;
                                }
                                if (this.j && this.Q == 2) {
                                    this.j = false;
                                    this.g[0] = this.e[this.Q] + " ?";
                                    this.G = (byte)8;
                                    if (this.a()) {
                                        if (!this.d()) {
                                            this.L = 1;
                                            this.H = (byte)7;
                                            this.G = (byte)9;
                                            this.I = (byte)10;
                                            continue;
                                        }
                                        this.y = true;
                                        this.I = (byte)13;
                                        continue;
                                    }
                                    this.G = (byte)7;
                                    continue;
                                }
                                if (this.j && this.Q == 3) {
                                    this.j = false;
                                    this.J = (byte)(this.g + 3 - 1);
                                    this.y = true;
                                    this.I = (byte)12;
                                    continue;
                                }
                                if (this.j && this.Q == 4) {
                                    this.j = false;
                                    this.I = (byte)10;
                                    this.G = (byte)5;
                                    continue;
                                }
                                if (!this.j || this.Q != 5) continue;
                                this.j = false;
                                this.g[0] = this.e[this.Q] + " ?";
                                this.G = (byte)8;
                                if (this.a()) {
                                    this.af = false;
                                    this.y = true;
                                    this.I = (byte)13;
                                    continue;
                                }
                                this.G = (byte)7;
                            }
                            continue;
                        }
                        if (this.G == 5) {
                            this.Q = 0;
                            this.I = (byte)9;
                            while (this.I == 9) {
                                if (this.m) {
                                    this.L();
                                }
                                if (this.f) {
                                    this.f = false;
                                    this.Q = (byte)(this.Q - 1);
                                    if (this.Q >= 0) continue;
                                    this.Q = (byte)(this.h.length - 1);
                                    continue;
                                }
                                if (this.g) {
                                    this.g = false;
                                    this.Q = (byte)(this.Q + 1);
                                    if (this.Q != (byte)this.h.length) continue;
                                    this.Q = 0;
                                    continue;
                                }
                                if ((this.h || this.i || this.j) && this.Q == 0) {
                                    this.h = false;
                                    this.i = false;
                                    this.j = false;
                                    this.B = !this.B;
                                    continue;
                                }
                                if ((this.i || this.h) && this.Q == 1) {
                                    if (this.i) {
                                        this.i = false;
                                        this.b = (byte)(this.b + 10);
                                        if (this.b > 90) {
                                            this.b = (byte)100;
                                        }
                                    }
                                    if (this.h) {
                                        this.h = false;
                                        this.b = (byte)(this.b - 10);
                                        if (this.b < 10) {
                                            this.b = 0;
                                        }
                                    }
                                    this.a.b(this.b);
                                    this.b.b(this.b);
                                    this.c.b(this.b);
                                    this.d.b(this.b);
                                    this.e.b(this.b);
                                    this.f.b(this.b);
                                    continue;
                                }
                                if (this.h && this.Q == 2) {
                                    this.h = false;
                                    this.a = (short)(this.a + 50);
                                    if (this.a <= 200) continue;
                                    this.a = (short)200;
                                    continue;
                                }
                                if (this.i && this.Q == 2) {
                                    this.i = false;
                                    this.a = (short)(this.a - 50);
                                    if (this.a >= 10) continue;
                                    this.a = (short)10;
                                    continue;
                                }
                                if ((this.h || this.i) && this.Q == 3) {
                                    if (this.h) {
                                        this.h = false;
                                        if (this.M <= 0) continue;
                                        this.d += 60;
                                        this.M = (byte)(this.M - 1);
                                        continue;
                                    }
                                    if (!this.i) continue;
                                    this.i = false;
                                    if (this.M >= 2) continue;
                                    this.d -= 60;
                                    this.M = (byte)(this.M + 1);
                                    continue;
                                }
                                if (this.j && this.Q == 4) {
                                    this.j = false;
                                    this.I = (byte)10;
                                    this.G = this.H;
                                    continue;
                                }
                                if (this.n) {
                                    this.n = false;
                                    this.c = !this.c;
                                    continue;
                                }
                                if (this.o) {
                                    this.o = false;
                                    this.d = !this.d;
                                    continue;
                                }
                                if (!this.p) continue;
                                this.p = false;
                                this.b = !this.b;
                            }
                            continue;
                        }
                        if (this.G != 9) continue;
                        this.j = false;
                        this.I = (byte)9;
                        while (this.I == 9) {
                            if (this.m) {
                                this.L();
                                this.b = (short)100;
                                this.M();
                            }
                            if (!this.j) continue;
                            this.j = false;
                            this.m = false;
                            this.G = this.H;
                            this.I = (byte)10;
                        }
                        this.Q = 0;
                    }
                }
                if (this.C && this.B) {
                    if (this.y) {
                        while (this.A > 0) {
                            this.A = (short)(this.A - this.K);
                            if (this.A <= 0) {
                                this.A = 0;
                            }
                            this.L();
                        }
                    }
                } else {
                    this.A = 0;
                }
                if (this.J == 0) continue;
                this.G = 1;
                this.I = (byte)9;
                this.j = false;
                this.L();
                while (this.I == 9) {
                    if (this.f) {
                        this.f = false;
                        if (this.G > 1) {
                            this.G = (short)(this.G - 1);
                        }
                    } else if (this.g || this.j) {
                        if (this.g && this.G < this.E) {
                            this.g = false;
                            this.G = (short)(this.G + 1);
                        } else {
                            this.g = false;
                            this.j = false;
                            if (this.J == 7 || this.J == 2 || this.J == 1) {
                                this.I = (byte)10;
                            } else {
                                this.y = true;
                                this.I = (byte)13;
                            }
                        }
                    }
                    if (!this.m) continue;
                    this.L();
                }
                this.G = 1;
                this.J = 0;
            }
            this.I = (byte)10;
            this.y = true;
            this.aM = 0;
            this.R();
            this.a(this.a);
            this.a[69] = null;
            System.gc();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void L() {
        try {
            this.a.setClip(0, 0, (int)this.e, (int)this.f);
            this.a.setColor(0);
            this.a.fillRect(0, 0, (int)this.e, (int)this.f);
            this.a.setColor(661760);
            if (this.a[48] == null) {
                this.O = 0;
                while (this.O <= this.i) {
                    this.P = 0;
                    while (this.P <= this.j) {
                        this.a.drawLine(this.g + this.O, this.h + 0, this.g + this.O, this.h + this.j);
                        this.a.drawLine(this.g + 0, this.h + this.P, this.g + this.i, this.h + this.P);
                        this.P += 4;
                    }
                    this.O += 4;
                }
            }
            if (this.H != 0) {
                if (this.a[48] != null) {
                    this.C();
                }
            } else if (this.a[69] != null) {
                this.a.drawImage(this.a[69], this.g + (this.i - this.a[69].getWidth()) / 2, this.h + (this.j - this.a[69].getHeight()) / 2, 20);
            }
            this.l = this.g + this.i - this.A;
            this.m = this.h + this.j - this.B;
            if (this.a[48] != null) {
                this.a.drawImage(this.a[48], this.l, this.m, 20);
            }
            this.am = (byte)4;
            this.aJ = 0;
            this.b = "";
            this.aK = this.b.length();
            this.P = true;
            this.aL = 1;
            this.aM = 1;
            this.al = this.ai;
            this.aH = this.g + this.i;
            if (this.G == 3) {
                if (this.a[48] != null) {
                    this.a.drawImage(this.a[49], this.l + 8, this.m + 11, 20);
                } else {
                    this.l += 0;
                    this.m += 0;
                    this.a.setColor(1190912);
                    this.a.fillRect(this.l + 0, this.m + 0, 96, 12);
                    this.a.fillRect(this.l + 0, this.m + 84, 48, 12);
                    this.a.fillRect(this.l + 52, this.m + 84, 44, 14);
                    this.a.setColor(1129472);
                    this.a.drawRect(this.l + 0, this.m + 0, 96, 12);
                    this.a.drawRect(this.l + 0, this.m + 16, 96, 60);
                    this.a.drawRect(this.l + 0, this.m + 84, 48, 24);
                    this.a.drawRect(this.l + 52, this.m + 84, 44, 24);
                    this.a.setColor(1129472);
                    this.a.drawLine(this.l + 56, this.m + 0, this.l + 56, this.m + 12);
                    this.a.drawLine(this.l + 76, this.m + 0, this.l + 76, this.m + 12);
                    this.a.drawLine(this.l + 56, this.m + 16, this.l + 56, this.m + 76);
                    this.a.drawLine(this.l + 76, this.m + 16, this.l + 76, this.m + 76);
                    this.a.drawLine(this.l + 0, this.m + 28, this.l + 96, this.m + 28);
                    this.a.drawLine(this.l + 0, this.m + 40, this.l + 96, this.m + 40);
                    this.a.drawLine(this.l + 0, this.m + 52, this.l + 96, this.m + 52);
                    this.a.drawLine(this.l + 0, this.m + 64, this.l + 96, this.m + 64);
                    this.a.drawLine(this.l + 0, this.m + 96, this.l + 48, this.m + 96);
                    this.a.drawLine(this.l + 16, this.m + 84, this.l + 16, this.m + 108);
                    this.a.drawLine(this.l + 32, this.m + 84, this.l + 32, this.m + 108);
                    this.a.drawLine(this.l + 52, this.m + 98, this.l + 96, this.m + 98);
                    this.a.setClip(this.l + 60, this.m + 1, 13, 10);
                    this.a.drawImage(this.a[46], this.l + 60 - 0, this.m + 1 - 59, 20);
                    this.a.setClip(this.l + 81, this.m + 1, 11, 10);
                    this.a.drawImage(this.a[46], this.l + 81 - 13, this.m + 1 - 59, 20);
                    if (this.a[52] != null) {
                        this.a.setClip(this.l + 5, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[52], this.l + 5 - 14, this.m + 87 - 58, 20);
                        this.a.setClip(this.l + 21, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[52], this.l + 21 - 14, this.m + 87 - 65, 20);
                        this.a.setClip(this.l + 37, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[52], this.l + 37 - 14, this.m + 87 - 72, 20);
                    } else if (this.a[47] != null) {
                        this.a.setClip(this.l + 5, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[47], this.l + 5 - 87, this.m + 87 - 60, 20);
                        this.a.setClip(this.l + 21, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[47], this.l + 21 - 99, this.m + 87 - 60, 20);
                        this.a.setClip(this.l + 37, this.m + 87, 6, 7);
                        this.a.drawImage(this.a[47], this.l + 37 - 111, this.m + 87 - 60, 20);
                    }
                    short[] sArray = new short[]{4, 4, 4, 4, 4, 4, 55, 55};
                    short[] sArray2 = new short[]{3, 19, 31, 43, 55, 67, 85, 91};
                    this.M = 0;
                    while (this.M < this.b.length) {
                        this.P = false;
                        this.b = this.b[this.M];
                        this.aG = this.l + sArray[this.M];
                        this.aI = this.m + sArray2[this.M];
                        this.aK = this.b.length();
                        this.b(this.a);
                        ++this.M;
                    }
                    this.l -= 0;
                    this.m -= 0;
                }
                this.P = true;
                this.b = Integer.toString(this.a[6]);
                this.aG = this.l + this.x[0];
                this.aI = this.m + this.y[0];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.b[6]);
                this.aG = this.l + this.x[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[3]);
                this.aG = this.l + this.x[0];
                this.aI = this.m + this.y[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.b[3]);
                this.aG = this.l + this.x[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[4]);
                this.aG = this.l + this.x[0];
                this.aI = this.m + this.y[2];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.b[4]);
                this.aG = this.l + this.x[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[5]);
                this.aG = this.l + this.x[0];
                this.aI = this.m + this.y[3];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.b[5]);
                this.aG = this.l + this.x[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[7]);
                this.aG = this.l + this.x[0];
                this.aI = this.m + this.y[4];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.b[7]);
                this.aG = this.l + this.x[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[0]);
                this.aG = this.l + this.z[0];
                this.aI = this.m + this.A[0];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[1]);
                this.aG = this.l + this.z[1];
                this.aI = this.m + this.A[1];
                this.aK = this.b.length();
                this.b(this.a);
                this.b = Integer.toString(this.a[2]);
                this.aG = this.l + this.z[2];
                this.aI = this.m + this.A[2];
                this.aK = this.b.length();
                this.b(this.a);
                this.M = this.a / 60;
                this.N = this.M / 60;
                this.N = (short)(this.N / 24);
                this.N = (short)(this.N % 31);
                this.N %= 24;
                this.M %= 60;
                this.b = "";
                if (this.N < 10) {
                    this.b = this.b + "0";
                }
                this.b = this.b + Integer.toString(this.N) + ":";
                if (this.M < 10) {
                    this.b = this.b + "0";
                }
                this.b = this.b + Integer.toString(this.M);
                this.aG = this.l + this.z[3];
                this.aI = this.m + this.A[3];
                this.aK = this.b.length();
                this.b(this.a);
            } else if (this.G == 0) {
                this.M = 0;
                while (this.M < this.c.length) {
                    this.al = this.M == this.Q ? this.aj : this.ai;
                    this.b = this.c[this.M];
                    this.aG = this.l + 46;
                    this.aI = this.m + this.B[this.M];
                    this.aK = this.b.length();
                    this.b(this.a);
                    ++this.M;
                }
            } else if (this.G == 4) {
                this.M = 0;
                while (this.M < this.d.length) {
                    if (this.M < this.h || this.b) {
                        this.al = this.M == this.Q ? this.aj : this.ai;
                        this.b = this.d[this.M];
                        this.aG = this.l + 46;
                        this.aI = this.m + this.B[this.M];
                        this.aK = this.b.length();
                        this.b(this.a);
                    }
                    ++this.M;
                }
            } else if (this.G == 7) {
                this.M = 0;
                while (this.M < this.e.length) {
                    this.al = this.M == this.Q ? this.aj : this.ai;
                    this.b = this.e[this.M];
                    this.aG = this.l + 46;
                    this.aI = this.m + this.B[this.M];
                    this.aK = this.b.length();
                    this.b(this.a);
                    ++this.M;
                }
            } else if (this.G == 5) {
                this.M = 0;
                while (this.M < this.h.length) {
                    this.al = this.M == this.Q ? this.aj : this.ai;
                    this.b = this.h[this.M];
                    if (this.M == 0) {
                        this.b = this.B ? this.b + " \u0432\u043a\u043b" : this.b + " \u0432\u044b\u043a\u043b";
                    } else if (this.M == 1) {
                        this.b = this.b + " " + Integer.toString(this.b / 10);
                    } else if (this.M == 2) {
                        this.b = this.b + " " + Integer.toString(5 - this.a / 50);
                    } else if (this.M == 3) {
                        this.b = this.b + " - ";
                        this.b = this.b + this.i[this.M];
                    }
                    this.aG = this.l + 46;
                    this.aI = this.m + this.B[this.M];
                    this.aK = this.b.length();
                    this.b(this.a);
                    ++this.M;
                }
            } else if (this.G == 8) {
                this.M = 0;
                while (this.M < this.g.length) {
                    this.al = this.M - 1 == this.Q ? this.aj : this.ai;
                    this.b = this.g[this.M];
                    this.aG = this.l + this.C[this.M];
                    this.aI = this.m + this.D[this.M];
                    this.aK = this.b.length();
                    this.b(this.a);
                    ++this.M;
                }
            } else if (this.G == 9) {
                this.al = this.ai;
                this.b = this.f[this.L];
                this.aG = this.l + this.C[0];
                this.aI = this.m + this.D[1];
                this.aK = this.b.length();
                this.b(this.a);
            }
            if (this.J != 0 && this.A == 0) {
                this.al = this.ai;
                this.a.setClip(0, 0, (int)this.e, (int)this.f);
                this.a.setColor(0);
                this.a.fillRect(0, 0, (int)this.e, (int)this.f);
                if (this.a[50] != null) {
                    this.a.drawImage(this.a[50], (int)this.g, (int)this.h, 20);
                }
                this.D = (short)((this.ay[this.J * 2 - 1] & 0xFF) << 8 | this.ay[this.J * 2] & 0xFF);
                this.E = (short)(this.ay[this.D] & 0xFF);
                this.F = (short)(this.ay[this.D + this.G] & 0xFF);
                this.H = (short)(this.ay[this.D + this.F] & 0xFF);
                this.I = (short)((this.ay[this.D + this.F + 1] & 0xFF) << 8 | this.ay[this.D + this.F + 2] & 0xFF);
                this.J = (short)(this.D + this.F + 3);
                this.R = true;
                this.am = 0;
                this.ba = this.ax;
                this.P = false;
                this.M = 0;
                while (this.M < this.H) {
                    this.aJ = this.I;
                    this.aK = this.ay[this.J + this.M];
                    this.aG = this.g + 16;
                    this.aI = this.h + this.M * 10 + 10;
                    this.b(this.a);
                    this.I = (short)(this.I + this.ay[this.J + this.M]);
                    ++this.M;
                }
                this.R = false;
                this.b = "";
                this.aK = this.b.length();
                this.b(this.a);
                if (this.G > 1) {
                    this.M = this.g + this.K;
                    this.N = this.h + this.L;
                    this.a.setClip(this.M, this.N, 6, 3);
                    this.a.drawImage(this.a[46], this.M - 0, this.N - 11, 20);
                }
                if (this.G <= this.E) {
                    this.M = this.g + this.K;
                    this.N = this.h + this.L + 4;
                    this.a.setClip(this.M, this.N, 6, 3);
                    this.a.drawImage(this.a[46], this.M - 0, this.N - 13, 20);
                }
            }
            if (this.c) {
                this.a.setColor(0, 255, 0);
                this.a.drawString("kc:" + this.i + "mem=" + Runtime.getRuntime().freeMemory(), 0, 0, 20);
                this.a.drawString("Down:" + this.g + ";pos:" + this.Q, 0, 15, 20);
                this.a.drawString("X:" + (this.v + this.q) + ";Y:" + this.w + ";DB:" + this.isDoubleBuffered(), 0, 30, 20);
                this.a.drawString("mI:" + this.G + ";m_s:" + this.I + ";kI:" + this.l, 0, 60, 20);
            }
            if (this.c) {
                this.flushGraphics(0, 0, this.e, this.f);
            } else {
                this.flushGraphics(this.g, this.h, this.i, this.j);
            }
            this.q = false;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final boolean a() {
        try {
            this.Q = 0;
            while (true) {
                this.L();
                if (this.h || this.i) {
                    this.h = false;
                    this.i = false;
                    if (this.Q == 0) {
                        this.Q = 1;
                        continue;
                    }
                    this.Q = 0;
                    continue;
                }
                if (this.j && this.Q == 0) {
                    this.j = false;
                    return false;
                }
                if (this.j && this.Q == 1) break;
            }
            this.j = false;
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    final boolean b() {
        try {
            this.M = (short)30;
            this.D = false;
            if (this.b[this.h[30]][this.g[30]] <= 0) {
                this.s = (byte)(15 * (this.c - 1));
                while (this.s < (byte)(15 * this.c)) {
                    if (this.g[this.s] == 0) {
                        this.D = true;
                        this.g[this.s] = this.g[this.M];
                        this.h[this.s] = this.h[this.M];
                        this.c[this.s] = this.a + (this.a.nextInt() & 7) % 4;
                        this.o[this.s] = 1;
                        this.p[this.s] = this.p[this.M];
                        this.n[this.s] = 0;
                        this.I[this.s] = 0;
                        this.F[this.s] = this.F[this.M];
                        this.G[this.s] = this.G[this.M];
                        this.K[this.s] = 10;
                        this.s[this.s] = this.s[this.M];
                        this.b[this.h[this.s]][this.g[this.s]] = (byte)(this.s + 45);
                        this.v[this.s] = 0;
                        this.J[this.s] = 0;
                        this.P[this.s] = this.P[this.M];
                        this.Q[this.s] = this.Q[this.M];
                        this.R[this.s] = this.R[this.M];
                        this.m[this.s] = (byte)(this.b[this.R[this.s]][this.o[this.s] - 1] + this.b[this.Q[this.s] + this.a[2].length][this.o[this.s] - 1] + this.b[this.P[this.s] + this.a[2].length + this.a[1].length][this.o[this.s] - 1] - 5);
                        this.N = 0;
                        if (this.Q[this.s] == 3) {
                            this.N = 2;
                        } else if (this.Q[this.s] == 2) {
                            this.N = 1;
                        }
                        this.l[this.s] = (byte)(2 + this.R[this.s] - this.N);
                        this.U[this.s] = this.U[this.M] == 100 ? this.s : this.U[this.M];
                        this.q[this.s] = 0;
                        this.r[this.s] = 0;
                        this.M = this.f[0][this.P[this.s]] + this.f[1][this.Q[this.s]] + this.f[2][this.R[this.s]];
                        this.S[this.s] = (byte)this.M;
                        this.T[this.s] = this.S[this.s];
                        if (this.g[this.s] - this.q != this.v || this.h[this.s] != this.w || this.x >= this.m[this.s]) break;
                        this.x = (short)50;
                        break;
                    }
                    this.s = (byte)(this.s + 1);
                }
                if (this.D) {
                    if (this.c == 1) {
                        this.b = "\u0421\u043e\u0437\u0434\u0430\u043d \u0440\u043e\u0431\u043e\u0442 " + this.a[this.U[this.s]];
                        this.am = 1;
                        this.aG = this.g + 4 + this.i - 128;
                        this.aH = this.g + this.i - 68;
                        this.aI = this.h + this.j - 10;
                        this.aJ = 0;
                        this.aK = this.b.length();
                        this.P = false;
                        this.aL = 2;
                        this.aM = 1;
                        this.al = this.ai;
                        this.Q = false;
                        this.R();
                        this.a[7] = (byte)(this.a[7] + 1);
                    } else {
                        this.b[7] = (byte)(this.b[7] + 1);
                    }
                    this.N = 1;
                } else {
                    this.b = this.c == 1 ? "\u0414\u043e\u0441\u0442\u0438\u0433\u043d\u0443\u0442 \u043f\u0440\u0435\u0434\u0435\u043b \u0440\u043e\u0431\u043e\u0442\u043e\u0432!" : "";
                    this.am = 1;
                    this.aG = this.g + 4 + this.i - 128;
                    this.aH = this.g + this.i - 68;
                    this.aI = this.h + this.j - 10;
                    this.aJ = 0;
                    this.aK = this.b.length();
                    this.P = false;
                    this.aL = 2;
                    this.aM = 1;
                    this.al = this.ai;
                    this.Q = false;
                }
            }
        }
        catch (Exception exception) {
            return false;
        }
        return this.D;
    }

    final void M() {
        try {
            Thread.sleep(this.b);
            return;
        }
        catch (InterruptedException interruptedException) {
            InterruptedException interruptedException2 = interruptedException;
            interruptedException.printStackTrace();
            return;
        }
    }

    final void N() {
        try {
            if (this.g <= this.a) {
                if (this.d == 2) {
                    if (this.b[6] <= 0) {
                        return;
                    }
                    this.s = (byte)30;
                    this.c = (byte)2;
                    this.p[this.s] = 1;
                    this.F[this.s] = this.a[7] > this.b[7] ? 31 : 11;
                    if (this.b[3] < 1 || this.b[4] < 1) {
                        this.F[this.s] = 11;
                    }
                    this.l = 0;
                    this.D = false;
                    this.M = 1;
                    while (this.aR[this.M] != 0) {
                        if (this.aP[this.M] == -12 && this.b[this.aO[this.M]][this.Z[this.M]] == -12) {
                            if (!this.D) {
                                this.d = this.Z[this.M];
                                this.f = this.aO[this.M];
                                this.l = this.d;
                                this.D = true;
                                this.P = (byte)this.M;
                            } else if (this.Z[this.M] < this.d) {
                                System.out.println("true b_cx[a]=" + this.Z[this.M] + "\tb_cy[a]=" + this.aO[this.M]);
                                this.d = this.Z[this.M];
                                this.f = this.aO[this.M];
                                this.l = this.d;
                                this.P = (byte)this.M;
                            }
                        }
                        if (this.D && !this.s && this.Z[this.M] > this.l && this.aP[this.M] != -12 && this.aP[this.M] != -7 && this.aP[this.M] != -8 && this.aP[this.M] != -9 && this.l > 0) {
                            this.p[this.s] = 0;
                            this.F[this.s] = 11;
                            break;
                        }
                        ++this.M;
                    }
                    this.M = 0;
                    while (this.M < 15) {
                        if (this.g[this.M] > this.d && this.g[this.M] != 0) {
                            if ((this.a.nextInt() & 0xF) % 8 == 1) {
                                this.p[this.s] = 0;
                                this.F[this.s] = 31;
                                break;
                            }
                            this.l = this.g[this.M];
                            this.p = this.m;
                            this.M = 0;
                            while (this.M < 100) {
                                if (this.aP[this.M] == -12 && this.Y[this.M] > this.l && this.Y[this.M] < this.p) {
                                    this.p = this.Y[this.M];
                                    this.N = (short)this.M;
                                }
                                ++this.M;
                            }
                            if (this.p != this.m) {
                                this.d = this.Z[this.N];
                                this.f = this.aO[this.N];
                                this.p[this.s] = 1;
                                this.F[this.s] = 31;
                                this.P = (byte)this.M;
                                break;
                            }
                        }
                        ++this.M;
                    }
                    this.g[this.s] = this.d;
                    this.h[this.s] = this.f;
                    this.G[this.s] = 1;
                    this.s[this.s] = -12;
                    if (this.b[7] < 15 && this.b[6] > 0 && this.D) {
                        this.O();
                    }
                    boolean bl = this.s = !this.s;
                    if (this.d) {
                        this.d = 1;
                    }
                } else if (this.d == 1) {
                    this.s = (byte)30;
                    this.c = 1;
                    this.p[this.s] = 0;
                    this.F[this.s] = this.b[7] > this.a[7] ? 31 : 11;
                    if (this.a[3] < 1 || this.a[4] < 1) {
                        this.F[this.s] = 11;
                    }
                    this.l = this.c;
                    this.D = false;
                    this.M = 1;
                    while (this.aR[this.M] != 0) {
                        if (this.aP[this.M] == -10 && this.b[this.aO[this.M]][this.Z[this.M]] == -10) {
                            if (!this.D) {
                                this.c = this.Z[this.M];
                                this.e = this.aO[this.M];
                                this.D = true;
                                this.P = (byte)this.M;
                            } else if (this.Z[this.M] > this.c) {
                                this.c = this.Z[this.M];
                                this.e = this.aO[this.M];
                                this.l = this.c;
                                this.P = (byte)this.M;
                            }
                        }
                        if (this.D && !this.r && this.Z[this.M] < this.l && this.aP[this.M] != -10 && this.aP[this.M] != -1 && this.aP[this.M] != -2 && this.aP[this.M] != -3) {
                            this.p[this.s] = 1;
                            this.F[this.s] = 11;
                            break;
                        }
                        ++this.M;
                    }
                    this.M = 0;
                    while (this.M < 15) {
                        if (this.g[this.M + 15] < this.c && this.g[this.M + 15] != 0 && !this.r) {
                            this.p[this.s] = 1;
                            this.F[this.s] = 31;
                            break;
                        }
                        ++this.M;
                    }
                    this.g[this.s] = this.c;
                    this.h[this.s] = this.e;
                    this.G[this.s] = 1;
                    this.s[this.s] = -10;
                    if (this.a[7] < 15 && this.a[6] > 0 && this.D) {
                        this.O();
                    }
                    this.r = !this.r;
                    this.d = (byte)2;
                }
                this.M = this.d ? 200 : 300;
                this.g = this.a + (this.a.nextInt() & this.M) + 50;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void O() {
        try {
            this.P[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
            this.Q[this.s] = (byte)((this.a.nextInt() & 0xF) % 4);
            this.R[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
            this.U[this.s] = 100;
            this.t = false;
            while (!this.t) {
                this.M = 0;
                while (this.M < 3) {
                    this.az[this.M] = 0;
                    ++this.M;
                }
                if (this.c == 2 && this.b[6] == 1 && this.a > 3600) {
                    this.t = true;
                    break;
                }
                this.N = 0;
                while (this.N < this.a.length) {
                    if (this.N == 0) {
                        this.O = this.R[this.s];
                    } else if (this.N == 1) {
                        this.O = this.Q[this.s];
                    } else if (this.N == 2) {
                        this.O = this.P[this.s];
                    }
                    this.P = 0;
                    while (this.P <= 2) {
                        this.b = Integer.toString(this.g[2 - this.N][this.O * 3 + this.P]);
                        this.aG = this.g + this.M[this.P + 4];
                        this.aI = this.h + this.N[2 - this.N + 5];
                        this.b(this.a);
                        short s = this.P;
                        this.az[s] = (byte)(this.az[s] + this.g[2 - this.N][this.O * 3 + this.P]);
                        this.P = (short)(this.P + 1);
                    }
                    ++this.N;
                }
                this.P = 0;
                while (this.P <= 2) {
                    if (this.c == 1) {
                        if (this.a[this.P] < this.az[this.P]) {
                            this.t = false;
                            break;
                        }
                        this.t = true;
                    } else if (this.c == 2) {
                        if (this.b[this.P] < this.az[this.P]) {
                            this.t = false;
                            break;
                        }
                        this.t = true;
                    }
                    this.P = (short)(this.P + 1);
                }
                if (this.t) continue;
                if (this.R[this.s] > 0) {
                    byte by = this.s;
                    this.R[by] = (byte)(this.R[by] - 1);
                    continue;
                }
                if (this.P[this.s] <= 0) break;
                byte by = this.s;
                this.P[by] = (byte)(this.P[by] - 1);
            }
            if (this.t) {
                this.P = 0;
                while (this.P <= 2) {
                    if (this.c == 1) {
                        short s = this.P;
                        this.a[s] = (byte)(this.a[s] - this.az[this.P]);
                    } else if (this.c == 2) {
                        short s = this.P;
                        this.b[s] = (byte)(this.b[s] - this.az[this.P]);
                    }
                    this.P = (short)(this.P + 1);
                }
                this.O = this.P;
                this.b();
            } else {
                this.P = 0;
                while (this.P <= 2) {
                    this.P = (short)(this.P + 1);
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void P() {
        try {
            this.M = 0;
            while (this.M <= 30) {
                this.g[this.M] = 0;
                this.v[this.M] = 0;
                this.A[this.M] = 0;
                this.K[this.M] = 0;
                this.S[this.M] = 0;
                this.e[this.M] = 0;
                this.g[this.M] = 0;
                this.h[this.M] = 0;
                this.i[this.M] = 0;
                this.j[this.M] = 0;
                this.k[this.M] = 0;
                this.l[this.M] = 0;
                this.m[this.M] = 0;
                this.n[this.M] = 0;
                this.c[this.M] = 0;
                this.o[this.M] = 0;
                this.p[this.M] = 0;
                this.q[this.M] = 0;
                this.r[this.M] = 0;
                this.s[this.M] = 0;
                this.t[this.M] = 0;
                this.u[this.M] = 0;
                this.v[this.M] = 0;
                this.w[this.M] = 0;
                this.d[this.M] = 0;
                this.h[this.M] = 0;
                this.x[this.M] = 0;
                this.i[this.M] = 0;
                this.y[this.M] = 0;
                this.z[this.M] = 0;
                this.A[this.M] = 0;
                this.B[this.M] = 0;
                this.C[this.M] = 0;
                this.e[this.M] = 0;
                this.D[this.M] = 0;
                this.E[this.M] = 0;
                this.F[this.M] = 0;
                this.G[this.M] = 0;
                this.H[this.M] = 0;
                this.I[this.M] = 0;
                this.J[this.M] = 0;
                this.K[this.M] = 0;
                this.j[this.M] = 0;
                this.L[this.M] = 0;
                this.M[this.M] = 0;
                this.k[this.M] = 0;
                this.N[this.M] = 0;
                this.O[this.M] = 0;
                this.l[this.M] = 0;
                this.P[this.M] = 0;
                this.Q[this.M] = 0;
                this.R[this.M] = 0;
                this.S[this.M] = 0;
                this.U[this.M] = 0;
                this.V[this.M] = 0;
                this.m[this.M] = 0;
                this.W[this.M] = 0;
                this.X[this.M] = 0;
                this.M = (short)(this.M + 1);
            }
            this.r = 0;
            this.o = 1;
            this.z = this.t[1];
            this.v = (byte)-100;
            this.am = (byte)2;
            this.aG = 0;
            this.aH = 0;
            this.aM = 3;
            this.R();
            this.M = 0;
            while (this.M < this.a.length) {
                this.a[this.M] = 0;
                this.b[this.M] = 0;
                this.c[this.M] = 0;
                this.M = (short)(this.M + 1);
            }
            this.q = (short)11;
            this.r = (short)11;
            this.v = (short)8;
            this.w = (short)6;
            this.x = (short)40;
            this.o = 1;
            this.a = 0;
            this.g = 100;
            this.e = 0;
            this.f = 0;
            this.M = 0;
            while (this.M < 100) {
                this.Y[this.M] = 0;
                this.aN[this.M] = 0;
                this.Z[this.M] = 0;
                this.aO[this.M] = 0;
                this.aa[this.M] = 0;
                this.aP[this.M] = 0;
                this.aR[this.M] = 0;
                ++this.M;
            }
            this.M = 0;
            while (this.M < n) {
                this.N = 0;
                while (this.N < 1007) {
                    this.a[this.M][this.N] = 0;
                    this.b[this.M][this.N] = 0;
                    ++this.N;
                }
                ++this.M;
            }
            System.gc();
            if (this.g == 1) {
                this.m = (short)610;
                this.a = "lev1.dat";
            } else if (this.g == 2) {
                this.m = (short)1007;
                this.a = "lev2.dat";
            } else if (this.g == 3) {
                this.m = (short)1007;
                this.a = "lev3.dat";
            }
            this.a = new DataInputStream(this.getClass().getResourceAsStream(this.a));
            this.a = new short[n];
            this.s = 0;
            while (this.s < n) {
                this.a[this.s] = this.a.readShort();
                ++this.s;
            }
            this.s = 0;
            while (this.s < n) {
                this.r = 0;
                while (this.r < this.a[this.s] / 2) {
                    this.l = this.a.readShort();
                    this.a[this.s][this.l] = (byte)(this.a.readByte() + 76);
                    ++this.r;
                }
                ++this.s;
            }
            this.a.close();
            this.P = 1;
            this.m = 0;
            while (this.m < n) {
                this.l = 0;
                while (this.l < this.m) {
                    if (this.a[this.m][this.l] > 0) {
                        this.O = (short)(this.a[this.m][this.l] - 76);
                        if (this.a[aB[this.O] + 76] != null || this.O + 76 == 119) {
                            this.O = this.aE[this.O];
                            if (this.a[80] != null && this.O == 0) {
                                this.O += 2;
                            }
                            this.M = 0;
                            while (this.M < this.aF[this.O]) {
                                this.N = 0;
                                while (this.N < this.O) {
                                    this.b[this.m - this.M][this.l + this.N] = (byte)(this.a[this.O][this.aF[this.O] - 1 - this.M][this.N] / 2);
                                    if (this.a[this.m][this.l] >= 76 && this.a[this.m][this.l] <= 79) {
                                        this.a[this.m - this.M][this.l + this.N] = (byte)(-1 * this.P);
                                        this.a[this.m][this.l] = (byte)(this.O + 76);
                                    }
                                    ++this.N;
                                }
                                ++this.M;
                            }
                            if (this.a[80] != null && this.O == 0) {
                                this.a[this.m - 1][this.l + 7] = 80;
                            }
                            if (this.a[this.m][this.l] == 76) {
                                this.c[6] = (byte)(this.c[6] + 1);
                                this.a[this.m - this.aL[this.O]][this.l + this.aK[this.O]] = 100;
                                this.Y[this.P] = (short)this.l;
                                this.aN[this.P] = (byte)this.m;
                                this.Z[this.P] = (short)(this.l + this.aI[this.O]);
                                this.aO[this.P] = (byte)(this.m + this.aJ[this.O]);
                                this.aa[this.P] = 1500;
                                this.aR[this.P] = (byte)(this.a[6] + this.b[6] + this.c[6] + 4);
                                this.aP[this.P] = -11;
                                this.P = (short)(this.P + 1);
                            } else if (this.a[this.m][this.l] >= 77 && this.a[this.m][this.l] <= 79) {
                                this.Y[this.P] = (short)this.l;
                                this.aN[this.P] = (byte)this.m;
                                this.Z[this.P] = (short)(this.l + this.aI[this.O]);
                                this.aO[this.P] = (byte)(this.m + this.aJ[this.O]);
                                this.aa[this.P] = 500;
                                this.aR[this.P] = (byte)this.O;
                                this.P = (short)(this.P + 1);
                            }
                        }
                    }
                    ++this.l;
                }
                ++this.m;
            }
            if (this.g == 1) {
                this.a[0] = 44;
                this.b[0] = 64;
                this.a[1] = 33;
                this.b[1] = 53;
                this.a[2] = 16;
                this.b[2] = 21;
                this.P = 1;
                while (this.P < 100) {
                    if (this.aR[this.P] == 5) {
                        this.aP[this.P] = -10;
                    }
                    if (this.aR[this.P] == 8) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 1) {
                        this.aP[this.P] = -4;
                    }
                    if (this.aR[this.P] == 3) {
                        this.aP[this.P] = -5;
                    }
                    if (this.aR[this.P] == 2) {
                        this.aP[this.P] = -6;
                    }
                    this.P = (short)(this.P + 1);
                }
            } else if (this.g == 2) {
                this.a[0] = 99;
                this.b[0] = 0;
                this.a[1] = 99;
                this.b[1] = 0;
                this.a[2] = 99;
                this.b[2] = 0;
                this.N = 0;
                while (this.N < 9) {
                    this.s = (byte)30;
                    this.c = 1;
                    this.b = "";
                    this.g[this.s] = (short)(20 + (this.a.nextInt() & 0xF) % 3);
                    this.h[this.s] = (byte)(0 + this.N);
                    this.p[this.s] = 0;
                    this.F[this.s] = 31;
                    this.G[this.s] = 1;
                    this.s[this.s] = 0;
                    this.P[this.s] = 2;
                    this.Q[this.s] = (byte)((this.a.nextInt() & 0xF) % 3 + 1);
                    this.R[this.s] = 2;
                    this.U[this.s] = 100;
                    this.b();
                    this.N = (short)(this.N + 1);
                }
                this.P = 1;
                while (this.P < 100) {
                    if (this.aR[this.P] >= 4) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 1) {
                        this.aP[this.P] = -7;
                    }
                    if (this.aR[this.P] == 3) {
                        this.aP[this.P] = -8;
                    }
                    if (this.aR[this.P] == 2) {
                        this.aP[this.P] = -9;
                    }
                    this.P = (short)(this.P + 1);
                }
            } else if (this.g == 3) {
                this.a[0] = 99;
                this.b[0] = 0;
                this.a[1] = 99;
                this.b[1] = 0;
                this.a[2] = 99;
                this.b[2] = 0;
                this.q = (short)135;
                this.N = 0;
                while (this.N < 9) {
                    this.s = (byte)30;
                    this.c = 1;
                    this.b = "";
                    this.g[this.s] = (short)(138 + (this.a.nextInt() & 0xF) % 8);
                    this.h[this.s] = (byte)(0 + this.N);
                    this.p[this.s] = 0;
                    this.F[this.s] = 0;
                    this.G[this.s] = 1;
                    this.s[this.s] = 0;
                    this.P[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.Q[this.s] = (byte)((this.a.nextInt() & 0xF) % 3 + 1);
                    this.R[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.U[this.s] = 100;
                    this.b();
                    this.N = (short)(this.N + 1);
                }
                this.N = 0;
                while (this.N < 4) {
                    this.s = (byte)30;
                    this.c = (byte)2;
                    this.b = "";
                    this.g[this.s] = (short)(168 + this.N);
                    this.h[this.s] = (byte)(2 + this.N);
                    this.p[this.s] = 1;
                    this.F[this.s] = 33;
                    this.G[this.s] = 1;
                    this.s[this.s] = 0;
                    this.P[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.Q[this.s] = (byte)((this.a.nextInt() & 0xF) % 4);
                    this.R[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.U[this.s] = 100;
                    this.b();
                    this.N = (short)(this.N + 1);
                }
                this.N = 0;
                while (this.N < 2) {
                    this.s = (byte)30;
                    this.c = (byte)2;
                    this.b = "";
                    this.g[this.s] = (short)(35 + this.N);
                    this.h[this.s] = (byte)(5 + this.N);
                    this.p[this.s] = 1;
                    this.F[this.s] = 33;
                    this.G[this.s] = 1;
                    this.s[this.s] = 0;
                    this.P[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.Q[this.s] = (byte)((this.a.nextInt() & 0xF) % 4);
                    this.R[this.s] = (byte)((this.a.nextInt() & 0xF) % 3);
                    this.U[this.s] = 100;
                    this.b();
                    this.N = (short)(this.N + 1);
                }
                this.P = 1;
                while (this.P < 100) {
                    if (this.aR[this.P] == 5) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 6) {
                        this.aP[this.P] = -10;
                    }
                    if (this.aR[this.P] == 7) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 8) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 9) {
                        this.aP[this.P] = -12;
                    }
                    if (this.aR[this.P] == 1) {
                        this.aP[this.P] = -7;
                    }
                    if (this.aR[this.P] == 3) {
                        this.aP[this.P] = -8;
                    }
                    if (this.aR[this.P] == 2) {
                        this.aP[this.P] = -9;
                    }
                    this.P = (short)(this.P + 1);
                }
            }
            this.P = 0;
            while (this.P < 100) {
                this.b[this.aO[this.P]][this.Z[this.P]] = this.aP[this.P];
                if (this.aP[this.P] != -11) {
                    if (this.aP[this.P] == -10) {
                        this.a[6] = (byte)(this.a[6] + 1);
                        this.c[6] = (byte)(this.c[6] - 1);
                    } else if (this.aP[this.P] == -12) {
                        this.b[6] = (byte)(this.b[6] + 1);
                        this.c[6] = (byte)(this.c[6] - 1);
                    } else if (this.aP[this.P] == -4) {
                        this.c[3] = (byte)(this.c[3] + 1);
                    } else if (this.aP[this.P] == -1) {
                        this.a[3] = (byte)(this.a[3] + 1);
                    } else if (this.aP[this.P] == -7) {
                        this.b[3] = (byte)(this.b[3] + 1);
                    } else if (this.aP[this.P] == -5) {
                        this.c[4] = (byte)(this.c[4] + 1);
                    } else if (this.aP[this.P] == -2) {
                        this.a[4] = (byte)(this.a[4] + 1);
                    } else if (this.aP[this.P] == -8) {
                        this.b[4] = (byte)(this.b[4] + 1);
                    } else if (this.aP[this.P] == -6) {
                        this.c[5] = (byte)(this.c[5] + 1);
                    } else if (this.aP[this.P] == -3) {
                        this.a[5] = (byte)(this.a[5] + 1);
                    } else if (this.aP[this.P] == -9) {
                        this.b[5] = (byte)(this.b[5] + 1);
                    }
                }
                this.P = (short)(this.P + 1);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final boolean c() {
        try {
            this.L = (byte)5;
            this.G = (byte)9;
            this.L();
            this.a = new ByteArrayOutputStream();
            this.a = new DataOutputStream(this.a);
            this.a.writeInt(this.a);
            this.a.writeShort(this.v);
            this.a.writeShort(this.w);
            this.a.writeShort(this.x);
            this.a.writeByte(this.o);
            this.a.writeShort(this.q);
            this.a.writeShort(this.r);
            this.a.writeByte(this.g);
            this.a.writeByte(this.k);
            this.a.writeByte(this.o);
            this.a.writeByte(this.p);
            this.a.writeByte(this.q);
            this.a.writeInt(this.e);
            this.a.writeInt(this.c);
            this.a.writeInt(this.f);
            this.a.writeInt(this.d);
            this.a.writeShort(this.m);
            this.a.writeShort(n);
            this.D = false;
            this.N = 0;
            this.M = 0;
            while (this.M < n) {
                this.N = 0;
                while (this.N < this.m) {
                    if (!this.D) {
                        if (this.a[this.M][this.N] != 0) {
                            this.N = (short)(this.N + 1);
                        }
                        if (this.N == this.m - 1) {
                            this.a.writeShort(this.N);
                            this.D = true;
                            --this.M;
                        }
                    } else {
                        if (this.a[this.M][this.N] != 0) {
                            this.a.writeShort(this.N);
                            this.a.writeByte(this.a[this.M][this.N]);
                        }
                        if (this.N == this.m - 1) {
                            this.D = false;
                            this.N = 0;
                        }
                    }
                    ++this.N;
                }
                ++this.M;
            }
            ((OutputStream)this.a).write(this.aN);
            ((OutputStream)this.a).write(this.aO);
            ((OutputStream)this.a).write(this.aP);
            ((OutputStream)this.a).write(this.aQ);
            ((OutputStream)this.a).write(this.aR);
            this.M = 1;
            while (this.M < 100) {
                this.a.writeShort(this.Y[this.M]);
                this.a.writeShort(this.Z[this.M]);
                this.a.writeShort(this.aa[this.M]);
                ++this.M;
            }
            ((OutputStream)this.a).write(this.a);
            ((OutputStream)this.a).write(this.b);
            ((OutputStream)this.a).write(this.c);
            ((OutputStream)this.a).write(this.h);
            ((OutputStream)this.a).write(this.i);
            ((OutputStream)this.a).write(this.j);
            ((OutputStream)this.a).write(this.k);
            ((OutputStream)this.a).write(this.l);
            ((OutputStream)this.a).write(this.m);
            ((OutputStream)this.a).write(this.n);
            ((OutputStream)this.a).write(this.o);
            ((OutputStream)this.a).write(this.p);
            ((OutputStream)this.a).write(this.q);
            ((OutputStream)this.a).write(this.r);
            ((OutputStream)this.a).write(this.s);
            ((OutputStream)this.a).write(this.t);
            ((OutputStream)this.a).write(this.u);
            this.M = 0;
            while (this.M < this.a.length) {
                this.N = 0;
                while (this.N < this.a[0].length) {
                    this.a.writeShort(this.a[this.M][this.N]);
                    ++this.N;
                }
                ++this.M;
            }
            this.M = 0;
            while (this.M < this.e.length) {
                this.N = 0;
                while (this.N < this.e[0].length) {
                    this.a.writeByte(this.e[this.M][this.N]);
                    ++this.N;
                }
                ++this.M;
            }
            ((OutputStream)this.a).write(this.v);
            ((OutputStream)this.a).write(this.x);
            ((OutputStream)this.a).write(this.z);
            ((OutputStream)this.a).write(this.A);
            ((OutputStream)this.a).write(this.B);
            ((OutputStream)this.a).write(this.C);
            ((OutputStream)this.a).write(this.D);
            ((OutputStream)this.a).write(this.E);
            ((OutputStream)this.a).write(this.F);
            ((OutputStream)this.a).write(this.G);
            ((OutputStream)this.a).write(this.H);
            ((OutputStream)this.a).write(this.I);
            ((OutputStream)this.a).write(this.K);
            ((OutputStream)this.a).write(this.L);
            ((OutputStream)this.a).write(this.M);
            ((OutputStream)this.a).write(this.N);
            ((OutputStream)this.a).write(this.O);
            ((OutputStream)this.a).write(this.P);
            ((OutputStream)this.a).write(this.Q);
            ((OutputStream)this.a).write(this.R);
            ((OutputStream)this.a).write(this.S);
            ((OutputStream)this.a).write(this.T);
            ((OutputStream)this.a).write(this.U);
            ((OutputStream)this.a).write(this.V);
            ((OutputStream)this.a).write(this.W);
            ((OutputStream)this.a).write(this.X);
            ((OutputStream)this.a).write(this.J);
            this.M = 0;
            while (this.M < 30) {
                this.a.writeShort(this.g[this.M]);
                this.a.writeInt(this.c[this.M]);
                this.a.writeInt(this.d[this.M]);
                this.a.writeShort(this.h[this.M]);
                this.a.writeInt(this.e[this.M]);
                this.a.writeShort(this.j[this.M]);
                this.a.writeShort(this.k[this.M]);
                this.a.writeShort(this.l[this.M]);
                this.a.writeShort(this.m[this.M]);
                ++this.M;
            }
            this.a = RecordStore.openRecordStore((String)"RobotSave", (boolean)true);
            if (this.a.getSizeAvailable() < this.a.size()) {
                return false;
            }
            if (this.a.getNumRecords() > 0) {
                this.a.setRecord(1, this.a.toByteArray(), 0, this.a.size());
            } else {
                this.a.addRecord(this.a.toByteArray(), 0, this.a.size());
                this.a.addRecord(this.a.toByteArray(), 0, this.a.size());
            }
            this.a.closeRecordStore();
            this.a.close();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        try {
            this.L = (byte)6;
            this.G = (byte)9;
            this.L();
            this.a = RecordStore.openRecordStore((String)"RobotSave", (boolean)true);
            if (this.a.getNumRecords() < 1) {
                return false;
            }
            if (this.a.getNumRecords() > 0) {
                this.a = new DataInputStream(new ByteArrayInputStream(this.a.getRecord(1)));
                this.a = this.a.readInt();
                this.v = this.a.readShort();
                this.w = this.a.readShort();
                this.x = this.a.readShort();
                this.o = this.a.readByte();
                this.q = this.a.readShort();
                this.r = this.a.readShort();
                this.g = this.a.readByte();
                this.k = this.a.readByte();
                this.o = this.a.readByte();
                this.p = this.a.readByte();
                this.q = this.a.readByte();
                this.e = this.a.readInt();
                this.c = this.a.readInt();
                this.f = this.a.readInt();
                this.d = this.a.readInt();
                this.m = this.a.readShort();
                n = this.a.readShort();
                this.M = 0;
                while (this.M < n) {
                    this.N = 0;
                    while (this.N < 1007) {
                        this.a[this.M][this.N] = 0;
                        this.b[this.M][this.N] = 0;
                        ++this.N;
                    }
                    ++this.M;
                }
                this.M = 0;
                while (this.M < n) {
                    this.N = this.a.readShort();
                    this.N = 0;
                    while (this.N < this.N) {
                        this.l = this.a.readShort();
                        this.a[this.M][this.l] = this.a.readByte();
                        ++this.N;
                    }
                    ++this.M;
                }
                this.m = 0;
                while (this.m < n) {
                    this.l = 0;
                    while (this.l < this.m) {
                        if (this.a[this.m][this.l] > 0) {
                            this.O = (short)(this.a[this.m][this.l] - 76);
                            this.O = this.aE[this.O];
                            if (this.a[80] != null && this.O == 0) {
                                this.O += 2;
                            }
                            this.M = 0;
                            while (this.M < this.aF[this.O]) {
                                this.N = 0;
                                while (this.N < this.O) {
                                    this.b[this.m - this.M][this.l + this.N] = (byte)(this.a[this.O][this.aF[this.O] - 1 - this.M][this.N] / 2);
                                    ++this.N;
                                }
                                ++this.M;
                            }
                        }
                        ++this.l;
                    }
                    ++this.m;
                }
                this.a.read(this.aN);
                this.a.read(this.aO);
                this.a.read(this.aP);
                this.a.read(this.aQ);
                this.a.read(this.aR);
                this.M = 1;
                while (this.M < 100) {
                    this.Y[this.M] = this.a.readShort();
                    this.Z[this.M] = this.a.readShort();
                    this.aa[this.M] = this.a.readShort();
                    if (this.Y[this.M] != 0) {
                        this.b[this.aO[this.M]][this.Z[this.M]] = this.aP[this.M];
                    }
                    ++this.M;
                }
                this.a.read(this.a);
                this.a.read(this.b);
                this.a.read(this.c);
                this.a.read(this.h);
                this.a.read(this.i);
                this.a.read(this.j);
                this.a.read(this.k);
                this.a.read(this.l);
                this.a.read(this.m);
                this.a.read(this.n);
                this.a.read(this.o);
                this.a.read(this.p);
                this.a.read(this.q);
                this.a.read(this.r);
                this.a.read(this.s);
                this.a.read(this.t);
                this.a.read(this.u);
                this.M = 0;
                while (this.M < this.a.length) {
                    this.N = 0;
                    while (this.N < this.a[0].length) {
                        this.a[this.M][this.N] = this.a.readShort();
                        ++this.N;
                    }
                    ++this.M;
                }
                this.M = 0;
                while (this.M < this.e.length) {
                    this.N = 0;
                    while (this.N < this.e[0].length) {
                        this.e[this.M][this.N] = this.a.readByte();
                        ++this.N;
                    }
                    ++this.M;
                }
                this.a.read(this.v);
                this.a.read(this.x);
                this.a.read(this.z);
                this.a.read(this.A);
                this.a.read(this.B);
                this.a.read(this.C);
                this.a.read(this.D);
                this.a.read(this.E);
                this.a.read(this.F);
                this.a.read(this.G);
                this.a.read(this.H);
                this.a.read(this.I);
                this.a.read(this.K);
                this.a.read(this.L);
                this.a.read(this.M);
                this.a.read(this.N);
                this.a.read(this.O);
                this.a.read(this.P);
                this.a.read(this.Q);
                this.a.read(this.R);
                this.a.read(this.S);
                this.a.read(this.T);
                this.a.read(this.U);
                this.a.read(this.V);
                this.a.read(this.W);
                this.a.read(this.X);
                this.a.read(this.J);
                this.M = 0;
                while (this.M < 30) {
                    this.g[this.M] = this.a.readShort();
                    this.c[this.M] = this.a.readInt();
                    this.d[this.M] = this.a.readInt();
                    this.h[this.M] = this.a.readShort();
                    this.e[this.M] = this.a.readInt();
                    this.j[this.M] = this.a.readShort();
                    this.k[this.M] = this.a.readShort();
                    this.l[this.M] = this.a.readShort();
                    this.m[this.M] = this.a.readShort();
                    this.b[this.h[this.M]][this.g[this.M]] = (byte)(this.M + 45);
                    ++this.M;
                }
            } else {
                return false;
            }
            this.a.closeRecordStore();
            this.a.close();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public final void Q() {
        try {
            this.a = new ByteArrayOutputStream();
            this.a = new DataOutputStream(this.a);
            this.a.writeByte(this.h);
            this.a.writeBoolean(z);
            this.a.writeBoolean(this.A);
            this.a.writeBoolean(this.B);
            this.a.writeShort(this.a);
            this.a.writeByte(this.b);
            this.a.writeByte(this.M);
            this.a = RecordStore.openRecordStore((String)"RobotSaveSettings", (boolean)true);
            if (this.a.getNumRecords() > 0) {
                this.a.setRecord(2, this.a.toByteArray(), 0, this.a.size());
            } else {
                this.a.addRecord(this.a.toByteArray(), 0, this.a.size());
                this.a.addRecord(this.a.toByteArray(), 0, this.a.size());
            }
            this.a.closeRecordStore();
            this.a.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final boolean e() {
        try {
            this.a = RecordStore.openRecordStore((String)"RobotSaveSettings", (boolean)true);
            if (this.a.getNumRecords() <= 0) {
                return false;
            }
            this.a = new DataInputStream(new ByteArrayInputStream(this.a.getRecord(2)));
            this.h = this.a.readByte();
            z = this.a.readBoolean();
            this.A = this.a.readBoolean();
            this.B = this.a.readBoolean();
            this.a = this.a.readShort();
            this.b = this.a.readByte();
            this.M = this.a.readByte();
            this.a.close();
            this.a.closeRecordStore();
        }
        catch (Exception exception) {}
        return true;
    }

    final void R() {
        try {
            this.k[this.am] = this.aI;
            this.l[this.am] = this.aG;
            this.m[this.am] = this.aH;
            if (this.m[this.am] == -1) {
                this.m[this.am] = this.g + this.i;
            }
            this.o[this.am] = this.aL;
            this.p[this.am] = this.aM;
            this.i[this.am] = this.aK;
            this.j[this.am] = 0;
            this.n[this.am] = 0;
            this.bb[this.am] = this.al;
            this.c[this.am] = this.Q;
            this.a[this.am] = this.P;
            if (this.R) {
                if (this.aJ + this.aK >= this.ba.length) {
                    this.i[this.am] = this.ba.length - this.aJ;
                }
            } else if (this.aJ + this.aK >= this.b.length()) {
                this.i[this.am] = this.b.length() - this.aJ;
            }
            this.M = 0;
            while (this.M < this.i[this.am]) {
                this.a = this.R ? (char)(this.ba[this.aJ + this.M] & 0xFF) : this.b.charAt(this.aJ + this.M);
                if (this.a >= '\u0410' && this.a <= '\u042f') {
                    this.Y[this.am][this.M] = 1;
                    this.X[this.am][this.M] = (byte)(this.a - 1040);
                } else if (this.a >= '\u0430' && this.a <= '\u044f') {
                    this.Y[this.am][this.M] = 1;
                    this.X[this.am][this.M] = (byte)(this.a - 1072);
                } else if (this.a >= '0' && this.a <= '9') {
                    this.Y[this.am][this.M] = this.b[this.am] ? 2 : 0;
                    this.X[this.am][this.M] = (byte)(this.a - 48);
                } else if (this.a >= 'A' && this.a <= 'Z') {
                    this.Y[this.am][this.M] = 0;
                    this.X[this.am][this.M] = (byte)(this.a + 10 - 65);
                } else if (this.a >= 'a' && this.a <= 'z') {
                    this.Y[this.am][this.M] = 0;
                    this.X[this.am][this.M] = (byte)(this.a + 10 - 97);
                } else if (this.a >= '\u00c0' && this.a <= '\u00df') {
                    this.Y[this.am][this.M] = 1;
                    this.X[this.am][this.M] = (byte)(this.a - 192);
                } else if (this.a >= '\u00e0' && this.a <= '\u00ff') {
                    this.Y[this.am][this.M] = 1;
                    this.X[this.am][this.M] = (byte)(this.a - 224);
                } else {
                    this.Y[this.am][this.M] = 2;
                    this.X[this.am][this.M] = 10;
                    switch (this.a) {
                        case ' ': {
                            this.X[this.am][this.M] = 10;
                            break;
                        }
                        case '.': {
                            this.X[this.am][this.M] = 11;
                            break;
                        }
                        case ',': {
                            this.X[this.am][this.M] = 12;
                            break;
                        }
                        case ':': {
                            this.X[this.am][this.M] = 13;
                            break;
                        }
                        case ';': {
                            this.X[this.am][this.M] = 14;
                            break;
                        }
                        case '!': {
                            this.X[this.am][this.M] = 15;
                            break;
                        }
                        case '?': {
                            this.X[this.am][this.M] = 16;
                            break;
                        }
                        case '%': {
                            this.X[this.am][this.M] = 17;
                            break;
                        }
                        case '-': 
                        case '\u0096': 
                        case '\u0097': 
                        case '\u00ad': {
                            this.X[this.am][this.M] = 18;
                            break;
                        }
                        case '+': {
                            this.X[this.am][this.M] = 19;
                            break;
                        }
                        case '/': {
                            this.X[this.am][this.M] = 20;
                            break;
                        }
                        case '[': {
                            this.X[this.am][this.M] = 21;
                            break;
                        }
                        case ']': {
                            this.X[this.am][this.M] = 22;
                            break;
                        }
                        case '(': {
                            this.X[this.am][this.M] = 23;
                            break;
                        }
                        case ')': {
                            this.X[this.am][this.M] = 24;
                            break;
                        }
                        case '\'': 
                        case '`': 
                        case '\u0091': 
                        case '\u0092': {
                            this.X[this.am][this.M] = 25;
                            break;
                        }
                        case '\"': {
                            this.X[this.am][this.M] = 26;
                            break;
                        }
                        case '\u00a4': {
                            this.X[this.am][this.M] = 31;
                            break;
                        }
                        case '\u00a6': {
                            this.X[this.am][this.M] = 27;
                            break;
                        }
                        case '\u00a7': {
                            this.X[this.am][this.M] = 28;
                            break;
                        }
                        case '\u00b0': {
                            this.X[this.am][this.M] = 29;
                            break;
                        }
                        case '\u00b1': {
                            this.X[this.am][this.M] = 30;
                            break;
                        }
                        case '*': {
                            this.X[this.am][this.M] = 32;
                            break;
                        }
                        case '#': {
                            this.X[this.am][this.M] = 33;
                        }
                    }
                }
                byte by = this.am;
                this.j[by] = this.j[by] + (this.k[this.Y[this.am][this.M]][this.X[this.am][this.M] + 1] - this.k[this.Y[this.am][this.M]][this.X[this.am][this.M]] + 1);
                this.M = (short)(this.M + 1);
            }
            if (this.a[this.am]) {
                byte by = this.am;
                this.l[by] = this.l[by] - (this.j[this.am] / 2 - 1);
            }
            if (this.o[this.am] == 2) {
                this.n[this.am] = this.m[this.am] - this.l[this.am];
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void a(Graphics graphics) {
        try {
            if (this.am == 100) {
                this.aR = 0;
                this.aS = 5;
            } else {
                this.aR = this.am;
                this.aS = this.am + 1;
            }
            this.aP = this.aR;
            while (this.aP < this.aS) {
                if (this.o[this.aP] != 0) {
                    this.aO = 0;
                    this.aT = this.bb[this.aP] * 7 * 3;
                    if (this.p[this.aP] == 1 || this.p[this.aP] == 2) {
                        if (this.o[this.aP] == 2 && this.p[this.aP] != 2) {
                            int n = this.aP;
                            this.n[n] = this.n[n] - 3;
                            if (this.n[this.aP] + this.j[this.aP] <= 0) {
                                if (this.c[this.aP]) {
                                    this.n[this.aP] = this.m[this.aP] - this.l[this.aP];
                                } else {
                                    this.p[this.aP] = 3;
                                }
                            }
                        }
                        this.aQ = 0;
                        while (this.aQ < this.i[this.aP]) {
                            this.aN = (short)(this.k[this.Y[this.aP][this.aQ]][this.X[this.aP][this.aQ] + 1] - this.k[this.Y[this.aP][this.aQ]][this.X[this.aP][this.aQ]]);
                            this.S = false;
                            if (this.n[this.aP] + this.aO >= 0 && this.n[this.aP] + this.aO + this.aN <= this.m[this.aP] - this.l[this.aP]) {
                                graphics.setClip(this.n[this.aP] + this.l[this.aP] + this.aO, this.k[this.aP], this.aN, 7);
                                this.S = true;
                            } else if (this.n[this.aP] + this.aO <= this.m[this.aP] - this.l[this.aP] && this.n[this.aP] + this.aO + this.aN >= this.m[this.aP] - this.l[this.aP]) {
                                graphics.setClip(this.n[this.aP] + this.l[this.aP] + this.aO, this.k[this.aP], this.m[this.aP] - this.l[this.aP] - this.aO - this.n[this.aP], 7);
                                this.S = true;
                            } else if (this.n[this.aP] + this.aO <= 0 && this.n[this.aP] + this.aO + this.aN >= 0) {
                                graphics.setClip(this.l[this.aP], this.k[this.aP], this.n[this.aP] + this.aO + this.aN, 7);
                                this.S = true;
                            }
                            if (this.S) {
                                graphics.drawImage(this.a[75], this.n[this.aP] + this.l[this.aP] + this.aO - this.k[this.Y[this.aP][this.aQ]][this.X[this.aP][this.aQ]], this.k[this.aP] - 7 * this.Y[this.aP][this.aQ] - this.aT, 20);
                            }
                            this.aO += this.aN + 1;
                            ++this.aQ;
                        }
                    }
                    graphics.setClip((int)this.g, (int)this.h, (int)this.i, (int)this.j);
                }
                ++this.aP;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void b(Graphics graphics) {
        this.am = 0;
        this.aH = -1;
        this.aL = 1;
        this.R();
        this.a(graphics);
        this.o[0] = 0;
    }

    static {
        o = n = (short)9;
        s = (short)17;
        z = true;
        aB = d.b;
    }
}

