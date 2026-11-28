/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class e {
    a a;
    g b;
    d c;
    h d;
    String[] e;
    long f;
    boolean g = false;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m = 0;
    int n;
    int o;
    int p;
    int q;
    int r = 0;
    boolean s = false;
    boolean t;
    int u;
    short[] v = new short[100];
    String[] w = new String[100];
    int x;
    int y;
    int z;
    int A;
    boolean B = true;
    boolean C;
    byte D = (byte)-1;
    byte E;
    int F;
    byte G = (byte)3;
    int H;
    int I;
    int J;
    byte[] K;
    short[] L;
    short[] M;
    short[] N;
    byte O = (byte)4;
    byte P;
    byte Q;
    byte R;
    byte S;
    byte T;
    short U;
    short V;
    short W;
    short X;
    int Y;
    int Z;
    byte aa;
    byte ab;
    byte ac;
    byte ad;
    boolean ae;
    short af;
    Graphics[] ag;
    byte ah;
    short ai;
    short aj;
    byte ak;
    boolean al = false;
    short am = (short)-1;
    int an;
    int ao;
    int ap;
    int aq;
    short ar;
    byte[] as = new byte[16];
    byte[] at = new byte[6];
    int au;
    int av;
    int aw;
    int ax;
    int ay;
    int az;
    int aA;
    int aB;
    int aC;
    int aD = -1;
    int aE = -1;
    int aF = 0;
    int aG = 0;
    int aH;
    int aI;
    int aJ;
    int aK;
    byte[] aL = new byte[5];
    int aM = 27;
    boolean aN = true;
    boolean aO;
    int aP;
    int aQ;
    boolean aR = true;
    int aS;
    int aT;
    int aU;
    int aV;
    int aW;
    byte[][] aX;
    short[][] aY;
    short[] aZ;
    short[] ba;
    byte[][] bb;
    byte[] bc;
    byte[][] bd;
    byte[] be;
    byte[][] bf;
    byte bg;
    byte bh;
    byte bi;
    int bj;
    byte[][] bk;
    byte[][] bl;
    byte[][] bm;
    byte bn;
    short[][] bo = new short[2][7];
    byte[] bp = new byte[7];
    byte[] bq = new byte[16];
    byte[] br = new byte[2];
    boolean bs = false;
    byte bt;
    int bu = 0;
    int bv = 0;
    int bw;
    int bx;
    int by;
    int bz;
    int bA;
    int bB;
    int bC;
    int bD;
    int bE = 2;
    boolean bF = true;
    byte bG;
    byte bH;
    byte bI;
    byte bJ;
    byte bK;
    byte bL;
    byte bM;
    byte[] bN = new byte[12];
    byte bO;
    byte bP = (byte)-1;
    byte bQ;
    long bR;
    int bS;
    byte[] bT;
    byte[] bU;
    int bV;
    byte[] bW = new byte[30];
    int bX;
    int bY;
    int bZ;
    TextMessage ca;
    String cb;
    Image cc;
    byte cd;
    byte ce;
    int cf;
    int cg;
    boolean ch = true;
    String ci;
    int cj;
    short[] ck = new short[100];
    byte[] cl = new byte[100];
    String[][] cm = new String[3][100];
    byte cn;
    String co;
    String cp;
    String cq;
    byte cr = 0;
    int cs;
    int ct;
    int cu;
    int cv;
    long cw;
    byte[] cx = new byte[]{56, 117, 23, 98, 41, 111, 60, 86};
    int cy;
    int cz = 4104;
    int cA = 66;
    int cB = 4163;
    int cC = 4106;
    RecordStore cD;
    DataOutputStream cE;
    DataInputStream cF;
    boolean cG = false;
    int cH = -1000;
    byte cI = 0;
    byte[] cJ = new byte[]{115, 109, 115, 58, 47, 47};
    String[] cK = new String[]{"lic1", "lic2", "cash", "score"};
    int cL;

    public e(a a2) {
        String[] stringArray = new String[]{"A", "B", "+", "S"};
        this.a = a2;
        this.K = this.a.H;
        this.L = this.a.I;
        this.M = this.a.J;
        this.N = this.a.K;
        this.ag = this.a.u;
        this.be = this.a.V;
        this.bf = this.a.P;
        this.bl = this.a.W;
        this.bm = this.a.X;
        this.bk = this.a.ab;
        this.aX = this.a.L;
        this.aY = this.a.M;
        this.bb = this.a.Q;
        this.bc = this.a.R;
        this.bd = this.a.S;
        for (int j = 0; j < this.as.length; ++j) {
            this.as[j] = -1;
        }
        this.aW = 20;
        this.bU = new byte[]{0, 2, 5, 13, 21, 29, 37, 45, 54, 62, 71};
        this.bT = new byte[]{48, 32, 49, 46, 44, -32, -31, -30, -29, 50, 97, 98, 99, -28, -27, -26, -25, 51, 100, 101, 102, -24, -23, -22, -21, 52, 103, 104, 105, -20, -19, -18, -17, 53, 106, 107, 108, -16, -15, -14, -13, 54, 109, 110, 111, -12, -11, -10, -9, 55, 112, 113, 114, 115, -8, -7, -6, -5, 56, 116, 117, 118, -4, -3, -2, -1, 57, 119, 120, 121, 122};
    }

    private void j() {
        int n;
        this.b.a();
        this.a(this.m);
        this.F = 0;
        this.at[0] = this.K[this.L[129] + Math.min(this.m, 7)];
        for (n = 1; n < 6; ++n) {
            this.at[n] = 0;
        }
        this.av = 0;
        for (n = 0; n < this.bp.length; ++n) {
            this.bp[n] = this.K[this.L[124] + n];
        }
        for (n = 0; n < this.bq.length; ++n) {
            this.bq[n] = this.K[this.L[125] + n];
        }
        this.A = 2;
        this.z = 2;
        this.af = (short)-1;
        this.T = (byte)-1;
        this.X = (short)-1;
        this.V = 0;
        this.U = 0;
        this.bj = 0;
        this.ai = (short)-1;
        this.am = (short)-1;
        this.ad = (byte)-1;
        this.P = this.be[5253];
        this.Q = this.be[5354];
        this.c();
        this.bg = (byte)-1;
        for (n = 0; n < this.as.length; ++n) {
            this.as[n] = -1;
        }
        this.ar = 0;
        this.bn = (byte)-1;
        this.a.Z[this.a.af][4] = 1000;
        this.bM = (byte)-1;
        this.bL = (byte)-1;
        this.bH = (byte)-1;
        this.aj = (short)-1;
        this.bG = (byte)20;
        this.br[0] = 15;
        this.br[1] = 25;
        if (this.B) {
            for (n = 0; n < 48; ++n) {
                if ((this.b.aC & 1L << n) == 0L) continue;
                this.b.d(n);
            }
        }
        switch (this.m) {
            case 0: {
                this.bK = 1;
                break;
            }
            case 1: {
                this.bK = (byte)11;
                break;
            }
            case 2: {
                this.bK = (byte)15;
                break;
            }
            case 3: {
                this.bK = (byte)18;
                break;
            }
            case 4: {
                this.bK = (byte)20;
                break;
            }
            case 5: {
                this.bK = (byte)26;
                break;
            }
            case 6: {
                this.bK = (byte)28;
                break;
            }
            default: {
                this.bK = (byte)32;
            }
        }
        this.t = false;
        this.a.ah = 0;
    }

    private void a(int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        if (n <= 6) {
            this.a.a("mi" + n);
        } else {
            this.d(n - 6 - 1);
        }
        this.bV = 0;
        byte by = (byte)this.b(1);
        if (by >= 0) {
            this.a.a("m" + by);
            this.bV = 0;
            this.k();
            this.a.a("mi" + n);
            this.bV = 1;
        } else {
            this.k();
        }
        int n7 = this.b(1);
        byte[][] byArray = new byte[4][51];
        byArray[0][50] = 0;
        for (n6 = 0; n6 < n7; ++n6) {
            n5 = this.b(1);
            int n8 = this.b(1);
            int n9 = this.b(1);
            int n10 = this.b(1);
            if (n8 < 0 || n9 < 0 || n8 >= this.b.c || n9 >= this.b.d) continue;
            if (this.B) {
                if (n5 >= 15) {
                    this.aY[n9][n8] = (short)(1001 + 100 * ((n5 - 15) / 10) + (n5 - 15) % 5 * 20);
                } else {
                    this.a((byte)n5, n8, n9, n5 / 8, n10, true);
                }
            }
            if (n5 >= 15 || n5 / 8 != this.a.ag) continue;
            byArray[0][byArray[0][50]] = (byte)n5;
            byArray[1][byArray[0][50]] = (byte)n8;
            byArray[2][byArray[0][50]] = (byte)n9;
            byArray[3][byArray[0][50]] = (byte)n10;
            byte[] byArray2 = byArray[0];
            byArray2[50] = (byte)(byArray2[50] + 1);
        }
        for (n6 = 0; n6 < 2; ++n6) {
            for (n4 = 0; n4 < 3; ++n4) {
                this.b.bp[n6][n4][20] = (byte)this.b(1);
                for (n3 = 0; n3 < this.b.bp[n6][n4][20]; ++n3) {
                    for (n2 = 0; n2 < 4; ++n2) {
                        this.b.bp[n6][n4][n3 * 4 + n2] = (byte)this.b(1);
                    }
                }
            }
        }
        this.b.bt[2][50] = 0;
        this.b.bt[1][50] = 0;
        this.b.bt[0][50] = 0;
        for (n6 = 0; n6 < byArray[0][50]; ++n6) {
            n4 = this.K[this.L[109] + byArray[0][n6]];
            for (n3 = 0; n3 < this.b.bp[n4][byArray[3][n6]][20]; ++n3) {
                if (byArray[1][n6] < this.b.bp[n4][byArray[3][n6]][n3 * 4] || byArray[2][n6] < this.b.bp[n4][byArray[3][n6]][n3 * 4 + 1] || byArray[1][n6] >= this.b.bp[n4][byArray[3][n6]][n3 * 4] + this.b.bp[n4][byArray[3][n6]][n3 * 4 + 2] || byArray[2][n6] >= this.b.bp[n4][byArray[3][n6]][n3 * 4 + 1] + this.b.bp[n4][byArray[3][n6]][n3 * 4 + 3]) continue;
                this.b.bt[byArray[3][n6]][this.b.bt[byArray[3][n6]][50]] = byArray[0][n6];
                byte[] byArray3 = this.b.bt[byArray[3][n6]];
                byArray3[50] = (byte)(byArray3[50] + 1);
                break;
            }
            if (n4 != 1 || !this.B || n3 < this.b.bp[n4][byArray[3][n6]][20]) continue;
            this.be[6666 + n6 + 50 * this.a.ag + 1] = 3;
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.b.bq[n6][40] = (byte)this.b(1);
            for (n4 = 0; n4 < this.b.bq[n6][40]; ++n4) {
                for (n3 = 0; n3 < 4; ++n3) {
                    this.b.bq[n6][n4 * 4 + n3] = (byte)this.b(1);
                }
            }
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.b.br[n6][40] = (byte)this.b(1);
            for (n4 = 0; n4 < this.b.br[n6][40]; ++n4) {
                for (n3 = 0; n3 < 4; ++n3) {
                    this.b.br[n6][n4 * 4 + n3] = (byte)this.b(1);
                }
            }
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.b.bO[n6] = (byte)this.b(1);
            n7 = this.b(1);
            for (n4 = 0; n4 < n7; ++n4) {
                this.b.bM[n6][n4] = (byte)this.b(1);
            }
            for (n4 = 0; n4 < this.b.bO[n6] + 1; ++n4) {
                this.b.bN[n6][n4] = (byte)this.b(1);
            }
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.b.bR[n6][8] = (byte)this.b(1);
            for (n4 = 0; n4 < this.b.bR[n6][8]; ++n4) {
                for (n3 = 0; n3 < 2; ++n3) {
                    this.b.bR[n6][n4 * 2 + n3] = (byte)this.b(1);
                }
            }
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.b.bu[n6][8] = (byte)this.b(1);
            for (n4 = 0; n4 < this.b.bu[n6][8]; ++n4) {
                for (n3 = 0; n3 < 4; ++n3) {
                    this.b.bu[n6][n4 * 4 + n3] = (byte)this.b(1);
                }
            }
        }
        this.b.bA = this.b(1);
        for (n6 = 0; n6 < this.b.bA; ++n6) {
            for (n4 = 0; n4 < 6; ++n4) {
                this.b.bz[n4][n6] = (byte)this.b(1);
            }
        }
        if (n > 6) {
            n7 = this.b(2);
            n6 = 0;
            for (n4 = 0; n4 < n7; ++n4) {
                n5 = this.b(1);
                if (n5 == 124) {
                    this.c.p[95 + n6 + 1] = (short)(this.c.p[95] + n4 - n6);
                    ++n6;
                    continue;
                }
                this.c.n[this.c.p[95] + n4 - n6] = this.K[this.L[133] + n5];
                this.c.o[this.c.p[95] + n4 - n6] = this.K[this.L[134] + n5];
            }
            this.b(2);
            n4 = this.b(2);
            n3 = this.b(2);
            for (n2 = 0; n2 < n4 + 1; ++n2) {
                this.K[this.L[139] + 32 + n2] = (byte)(95 + this.b(1));
            }
            for (n2 = 0; n2 < n4; ++n2) {
                this.K[this.L[140] + 32 + n2] = (byte)this.b(1);
            }
            for (n2 = 0; n2 < n3; ++n2) {
                this.K[this.L[141] + 95 + n2] = (byte)this.b(1);
            }
        }
    }

    private void k() {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        this.b.c = (byte)this.b(1);
        this.b.d = (byte)this.b(1);
        for (n5 = 0; n5 < this.b.d; ++n5) {
            for (int j = 0; j < this.b.c; ++j) {
                this.aY[n5][j] = 124;
                this.aX[n5][j] = 0;
            }
        }
        n5 = this.b(1);
        this.aZ = this.a.aI[n5];
        this.ba = this.a.aJ[n5];
        n5 = this.b(2);
        int n6 = 0;
        int n7 = 0;
        Object var5_3 = null;
        for (n4 = 0; n4 < n5; ++n4) {
            n3 = this.b(1);
            n2 = this.b(1);
            for (n = 0; n < n3; ++n) {
                this.aX[n6][n7] = (byte)n2;
                for (int j = 0; j < 5; ++j) {
                    if (this.aX[n6][n7] < this.ba[j] || this.aX[n6][n7] >= this.ba[j + 1]) continue;
                    this.aX[n6][n7] = (byte)(this.ba[j] + (this.b.h.nextInt() & 0xFFFF) % (this.ba[j + 1] - this.ba[j]));
                    break;
                }
                if (this.aX[n6][n7] >= this.ba[13]) {
                    this.aY[n6][n7] = 126;
                }
                if (++n7 < this.b.c) continue;
                n7 -= this.b.c;
                ++n6;
            }
        }
        n5 = this.b(2);
        for (n4 = 0; n4 < n5; ++n4) {
            n2 = this.b(1);
            n7 = this.b(1);
            n6 = this.b(1);
            n2 += this.ba[14];
            if (n7 < 0 || n6 < 0 || n7 >= this.b.c || n6 >= this.b.d) continue;
            for (n3 = n7; n3 < n7 + this.a.aG[18][this.aZ[n2]]; ++n3) {
                for (n = n6; n < n6 + this.a.aG[19][this.aZ[n2]]; ++n) {
                    this.aY[n][n3] = (short)(n2 >= this.ba[13] && n2 < this.ba[15] ? 126 : 125);
                }
            }
            this.aY[n6][n7] = (short)(128 + n2);
        }
        for (n4 = 0; n4 < this.b.d; ++n4) {
            for (n3 = 0; n3 < (this.b.c - 1) / 32 + 1; ++n3) {
                n2 = this.b(4);
                for (n = n3 * 32; n < (n3 + 1) * 32 && n < this.b.c; ++n) {
                    if ((n2 & 1 << (n3 + 1) * 32 - 1 - n) != 0 || this.aY[n4][n] <= 100 || this.aY[n4][n] >= 1001) continue;
                    this.aY[n4][n] = 0;
                }
            }
        }
    }

    private int b(int n) {
        int n2 = 0;
        for (int j = 0; j < n; ++j) {
            n2 += (this.a.ad[this.bV + j] & 0xFF) << (n - 1 - j) * 8;
        }
        this.bV += n;
        return n2;
    }

    final void a() {
        if (this.r == 0 && this.m == 1 && this.a.ah >= 2500 && this.a.aa == 1) {
            this.a.aa = 0;
            this.aM = 0;
            this.a(29, true);
            this.aJ = -7;
            this.aH = 0;
            this.aK = -1;
            this.aI = 0;
            this.aW = 52;
            this.O = (byte)4;
            this.a.az = (byte)-1;
            return;
        }
        this.l();
        if (this.b.aG != 0 && this.a.aa == 1) {
            this.b.aH = (byte)(this.b.aH + 1);
            if (this.b.aH >= 50) {
                this.m();
            }
        }
        for (int j = 10; j < this.as.length; ++j) {
            if (this.as[j] < 0) continue;
            int n = j;
            this.as[n] = (byte)(this.as[n] + 1);
            if (this.as[j] < this.K[this.L[126] + j]) continue;
            this.as[j] = -1;
        }
        switch (this.a.aa) {
            case 1: {
                this.n();
                if (this.bH >= 0) {
                    this.o();
                    this.a.az = (byte)-1;
                    break;
                }
                if (this.am >= 0) break;
                if (this.ai == -1) {
                    this.q();
                    break;
                }
                this.y();
                break;
            }
            case 0: {
                if (this.bJ != 0) {
                    this.p();
                }
                if (this.aM == 46) {
                    this.J();
                    break;
                }
                if (this.aM == 62) {
                    this.K();
                    break;
                }
                this.E();
                break;
            }
            case 2: {
                this.D();
            }
        }
        if (this.a.az != -1) {
            ++this.a.aB;
            if (this.a.aA) {
                this.a.az = (byte)-1;
            }
        }
    }

    private void l() {
        if (this.a.aC > 0 && this.a.aC < 4) {
            this.a.aC = (byte)(this.a.aC - 1);
        }
        if (this.am >= 0) {
            this.ak = (byte)(this.ak + 1);
            if (this.ak > this.a.aH[6][this.am] - this.a.aH[5][this.am]) {
                if (this.a.aa == 0 && this.am == 271) {
                    this.a.aa = 1;
                    this.O = (byte)4;
                    if (this.aj >= 0) {
                        if (this.a.B) {
                            this.am = (short)270;
                            this.ak = 0;
                        }
                        this.ai = this.aj;
                        this.aj = (short)-1;
                        this.U = (short)this.aH;
                        this.aw = this.aI;
                    }
                }
                this.am = (short)-1;
            }
        }
        if (this.a.aa == 1 && this.a.ah % 300 == 0) {
            this.p = this.a.ah;
            this.ah();
        }
    }

    private void m() {
        if (this.b.aG == 1) {
            short[] sArray = this.a.Z[this.a.af];
            sArray[9] = (short)(sArray[9] + (this.a.Z[this.a.af][6] * 10 - this.a.Z[this.a.af][8] * 5));
            int n = g.a(this.a.Z[this.a.af][9], 0, this.z > 0 ? this.A * 100 : 100000);
            int n2 = Math.max(this.z * 500 - this.a.ah / 20, 0);
            if (this.q > 0) {
                for (int j = 0; j < this.q; ++j) {
                    n2 = n2 * 9 / 10;
                }
            }
            this.a.Z[this.a.af][9] = this.z > 0 ? (short)((n2 + n * (n2 / 2) / (this.A * 100)) / (2 - this.x)) : (short)(n / (2 - this.x));
            if (this.u == 0) {
                short[] sArray2 = this.a.Z[this.a.af];
                sArray2[10] = (short)(sArray2[10] + this.a.Z[this.a.af][9]);
            } else if (this.m > 6) {
                this.F = this.m;
                this.aj();
            }
            this.p = 0;
            this.q = 0;
            this.ah();
        }
        if (this.b.aG == 1 && this.u == 0) {
            if (this.m < 6) {
                ++this.m;
                this.j = this.m;
                this.l = Math.max(this.j, this.l);
            } else {
                this.m = -1;
                this.i = -1;
                this.j = -1;
            }
            this.aj();
        }
        this.a.aa = 0;
        this.O = (byte)4;
        this.aM = -1;
        if (this.bL >= 0 && this.b.aG == 1) {
            this.a(18, true);
            this.bI = 0;
            this.bJ = 1;
            this.bH = this.bL;
            this.aW = this.K[this.L[139] + this.bL];
            this.bL = (byte)-1;
        } else {
            this.a(25 + this.b.aG - 1, true);
        }
        if (this.a.B) {
            this.am = (short)270;
            this.ak = 0;
        }
        this.aR = true;
    }

    private void n() {
        int n;
        if (this.af >= 0) {
            this.ac = (byte)(this.ac + 1);
            if (this.ac > this.a.aH[6][this.af] - this.a.aH[5][this.af]) {
                this.af = (short)-1;
            }
        }
        if (this.bn >= 0) {
            this.bn = (byte)(this.bn + 1);
            if (this.bn >= 5) {
                this.bn = (byte)-1;
            }
        }
        for (n = 0; n < 10; ++n) {
            if (this.as[n] < 0) continue;
            int n2 = n;
            this.as[n2] = (byte)(this.as[n2] + 1);
            if (this.as[n] < this.K[this.L[126] + n]) continue;
            this.as[n] = -1;
        }
        if (this.T >= 0 && this.X >= 0) {
            this.T = (byte)(this.T + 1);
            if (this.T > this.a.aH[6][this.X] - this.a.aH[5][this.X]) {
                this.T = (byte)-1;
                this.X = (short)(this.U > 0 ? this.X - 4 : (this.X == 261 ? 1985 : 1993));
            }
        }
        n = 1;
        if (this.ar == 0 && this.ad < 0 && this.bg < 0 && this.ai == -1) {
            n = this.Q() ? 1 : 0;
        }
        this.W = (short)(this.ar != 0 ? 249 : (n != 0 ? (this.bf[0][50] > 0 ? 251 : 250) : 252));
        if (this.V != this.U) {
            if (this.U != 0 && (n != 0 || this.bf[0][50] > 0)) {
                this.X = (short)((this.U > 0 && (0x403F & 1 << this.be[2323 + this.U]) == 0 ? 1 : 0) + (this.U < 0 ? (n != 0 ? 261 : 265) : (n != 0 ? 257 : 259)));
                this.T = 0;
            } else {
                this.T = (byte)-1;
                this.X = (short)-1;
            }
            this.V = this.U;
        }
    }

    private void o() {
        if (this.am < 0 && this.ai >= 0) {
            this.aj = this.ai;
            short s = this.U;
            this.aH = s;
            this.aJ = s;
            this.aK = this.aI = this.aw;
            if (this.a.B) {
                this.am = (short)271;
                this.ak = 0;
            }
            this.ai = (short)-1;
        }
        if (this.am < 0 && this.ai < 0) {
            this.a.aa = 0;
            this.aM = -1;
            if (this.bH < 50) {
                this.a(18, true);
                this.bI = 0;
                this.bJ = 1;
                this.aW = this.K[this.L[139] + this.bH];
            } else {
                this.a(17, true);
            }
            if (this.a.B) {
                this.am = (short)270;
                this.ak = 0;
            }
            this.aR = true;
        }
    }

    private void p() {
        if (this.bJ < 0) {
            this.bJ = (byte)(this.bJ - 1);
            if (-this.bJ - 1 > this.a.aH[6][285] - this.a.aH[5][285]) {
                this.bI = (byte)(this.bI + 1);
                if (this.bI < this.K[this.L[139] + this.bH + 1] - this.K[this.L[139] + this.bH]) {
                    this.bJ = 1;
                    this.aW = this.K[this.L[139] + this.bH] + this.bI;
                    this.aR = true;
                    return;
                }
                if (this.bM >= 0) {
                    this.bH = this.bM;
                    this.bM = (byte)-1;
                    this.aM = -1;
                    this.a(17, true);
                    this.aR = true;
                    this.bJ = 0;
                    return;
                }
                if (this.b.aH >= 50) {
                    this.a(25 + this.b.aG - 1, true);
                    this.bH = (byte)-1;
                    this.bJ = 0;
                    return;
                }
                if (this.a.B) {
                    this.am = (short)271;
                    this.ak = 0;
                } else {
                    this.a.aa = 1;
                    this.O = (byte)4;
                    if (this.aj >= 0) {
                        this.ai = this.aj;
                        this.aj = (short)-1;
                        this.U = (short)this.aH;
                        this.aw = this.aI;
                    }
                }
                this.bH = (byte)-1;
                this.bJ = 0;
                return;
            }
        } else {
            this.bJ = (byte)(this.bJ + 1);
            if (this.bJ - 1 > this.a.aH[6][289] - this.a.aH[5][289]) {
                this.bJ = 0;
            }
        }
    }

    private void q() {
        switch (this.a.az) {
            case -1: {
                return;
            }
            case 1: 
            case 3: 
            case 7: 
            case 9: {
                if (this.ar != 0 || this.ad >= 0 || this.bg >= 0) {
                    this.a.aC = 0;
                    this.a.az = (byte)-1;
                    break;
                }
                if (this.a.aC == 4) {
                    if (this.bj == this.K[this.L[67] + this.a.az]) {
                        this.S();
                    }
                    this.a.aC = 0;
                    this.a.az = (byte)-1;
                    break;
                }
                if (this.a.aB >= 4) {
                    this.b(0, this.K[this.L[67] + this.a.az]);
                    this.a.az = (byte)-1;
                    break;
                }
                if (!this.a.aA) break;
                this.b(this.K[this.L[67] + this.a.az], 0);
                this.a.az = (byte)-1;
                break;
            }
            case 4: {
                this.u();
                this.R();
                break;
            }
            case 6: {
                this.v();
                this.R();
                break;
            }
            case 2: {
                this.w();
                this.R();
                break;
            }
            case 8: {
                this.x();
                this.R();
                break;
            }
            case 5: {
                this.s();
                break;
            }
            case 10: {
                this.a.aa = (byte)2;
                this.O = (byte)4;
                this.a.az = (byte)-1;
                break;
            }
            case 11: {
                this.t();
                this.a.az = (byte)-1;
            }
        }
        if (this.ad >= 0 && (this.a.az == 4 || this.a.az == 6 || this.a.az == 2 || this.a.az == 8)) {
            this.r();
        }
    }

    private void r() {
        this.ae = false;
        for (int j = this.a.af * 50 + 1; j <= (this.a.af + 1) * 50 && !this.ae; ++j) {
            if ((this.be[5454 + j] + 1 & 0xFF) <= 1 || (this.be[6060 + j] & 1) != 0 || this.K[this.L[94] + this.be[5656 + j]] % 3 != 0) continue;
            this.ae = (this.P + this.a.aG[18][this.ad] / 2 - this.be[5252 + j]) * (this.P + this.a.aG[18][this.ad] / 2 - this.be[5252 + j]) + (this.Q + this.a.aG[19][this.ad] / 2 - this.be[5353 + j]) * (this.Q + this.a.aG[19][this.ad] / 2 - this.be[5353 + j]) <= this.bG * this.bG;
        }
    }

    private void s() {
        if (this.ad < 0 && this.ar == 0) {
            this.L();
            return;
        }
        if (this.ar != 0) {
            this.be[6161 + -this.ar] = this.P;
            this.be[6262 + -this.ar] = this.Q;
            this.U = this.ar;
            this.ar = 0;
            this.ai = (short)135;
            if (this.a.B) {
                this.am = (short)270;
                this.ak = 0;
            }
            this.a.az = (byte)-1;
            return;
        }
        if (this.ad >= 0) {
            if (this.a.Z[this.a.af][1] < 50 || this.ad >= 15) {
                if (this.a.Z[this.a.af][4] >= this.M[this.N[6] + this.ad]) {
                    if (this.c(this.P, this.Q, this.ad)) {
                        short[] sArray = this.a.Z[this.a.af];
                        sArray[4] = (short)(sArray[4] - this.M[this.N[6] + this.ad]);
                        if (this.ad < 15) {
                            this.a(this.ad, this.P, this.Q, 0, 0, false);
                        } else {
                            this.aY[this.Q][this.P] = (short)(1001 + this.a.af * 100);
                            this.O = (byte)4;
                        }
                    }
                } else {
                    this.as[5] = 0;
                }
            }
            this.a.az = (byte)-1;
        }
    }

    private void t() {
        if (this.ar != 0) {
            this.U = this.ar;
            this.ar = 0;
            this.ai = (short)135;
            if (this.a.B) {
                this.am = (short)270;
                this.ak = 0;
                return;
            }
        } else {
            if (this.ad >= 0) {
                this.ad = (byte)-1;
                return;
            }
            if (this.bg >= 0 || this.bf[0][50] > 0) {
                this.bg = (byte)-1;
                this.c(0);
                return;
            }
            this.a.aa = 0;
            this.aM = -1;
            this.a(1, true);
            if (this.a.B) {
                this.am = (short)270;
                this.ak = 0;
            }
        }
    }

    final void b() {
        if (this.a.aa == 1) {
            this.a.aa = 0;
            this.aM = -1;
            this.a(1, true);
        }
    }

    private void u() {
        if (this.P > 0) {
            this.P = (byte)(this.P - 1);
            if (this.P < this.b.e + 1 && this.b.e > 0) {
                int n;
                this.b.e = (byte)(this.b.e - 1);
                for (n = 10; n > 0; --n) {
                    for (int j = 0; j < 18; ++j) {
                        this.bm[j][n] = this.bm[j][n - 1];
                    }
                }
                for (n = 0; n < 18; ++n) {
                    this.bm[n][0] = -1;
                }
                for (n = 0; n < 50; ++n) {
                    if (this.bl[1][n] == -1) continue;
                    byte[] byArray = this.bl[2];
                    int n2 = n;
                    byArray[n2] = (byte)(byArray[n2] + 1);
                    if (this.bl[2][n] < 11) continue;
                    this.bl[6][n] = -1;
                    this.bl[1][n] = -1;
                }
                if (this.a.z) {
                    this.a.r = -15;
                }
                this.O = (byte)(this.O == -1 ? 0 : 4);
            }
            if (this.a.z) {
                this.Y = -15;
            }
        }
    }

    private void v() {
        if (this.P + (this.ad >= 0 ? this.a.aG[18][this.ad] - 1 : 0) < this.b.c - 1) {
            this.P = (byte)(this.P + 1);
            if (this.P + (this.ad >= 0 ? this.a.aG[18][this.ad] - 1 : 0) >= this.b.e + 8 - 1 && this.b.e + 8 < this.b.c) {
                int n;
                this.b.e = (byte)(this.b.e + 1);
                for (n = 0; n < 10; ++n) {
                    for (int j = 0; j < 18; ++j) {
                        this.bm[j][n] = this.bm[j][n + 1];
                    }
                }
                for (n = 0; n < 18; ++n) {
                    this.bm[n][10] = -1;
                }
                for (n = 0; n < 50; ++n) {
                    if (this.bl[1][n] == -1) continue;
                    byte[] byArray = this.bl[2];
                    int n2 = n;
                    byArray[n2] = (byte)(byArray[n2] - 1);
                    if (this.bl[2][n] >= 0) continue;
                    this.bl[6][n] = -1;
                    this.bl[1][n] = -1;
                }
                if (this.a.z) {
                    this.a.r = 15;
                }
                this.O = (byte)(this.O == -1 ? 1 : 4);
            }
            if (this.a.z) {
                this.Y = 15;
            }
        }
    }

    private void w() {
        if (this.Q > 0) {
            this.Q = (byte)(this.Q - 1);
            if (this.Q < this.b.f + 3 && this.b.f > 0) {
                int n;
                this.b.f = (byte)(this.b.f - 1);
                for (n = 0; n < 11; ++n) {
                    for (int j = 17; j > 0; --j) {
                        this.bm[j][n] = this.bm[j - 1][n];
                    }
                }
                for (n = 0; n < 11; ++n) {
                    this.bm[0][n] = -1;
                }
                for (n = 0; n < 50; ++n) {
                    if (this.bl[1][n] == -1) continue;
                    byte[] byArray = this.bl[3];
                    int n2 = n;
                    byArray[n2] = (byte)(byArray[n2] + 1);
                    if (this.bl[3][n] < 18) continue;
                    this.bl[6][n] = -1;
                    this.bl[1][n] = -1;
                }
                if (this.a.z) {
                    this.a.s = -10;
                }
                this.O = (byte)(this.O == -1 ? 2 : 4);
            }
            if (this.a.z) {
                this.Z = -10;
            }
        }
    }

    private void x() {
        if (this.Q + (this.ad >= 0 ? this.a.aG[19][this.ad] - 1 : 0) < this.b.d - 1) {
            this.Q = (byte)(this.Q + 1);
            if (this.Q + (this.ad >= 0 ? this.a.aG[19][this.ad] - 1 : 0) >= this.b.f + this.b.g - 2 && this.b.f + this.b.g < this.b.d) {
                int n;
                this.b.f = (byte)(this.b.f + 1);
                for (n = 0; n < 11; ++n) {
                    for (int j = 0; j < 17; ++j) {
                        this.bm[j][n] = this.bm[j + 1][n];
                    }
                }
                for (n = 0; n < 11; ++n) {
                    this.bm[17][n] = -1;
                }
                for (n = 0; n < 50; ++n) {
                    if (this.bl[1][n] == -1) continue;
                    byte[] byArray = this.bl[3];
                    int n2 = n;
                    byArray[n2] = (byte)(byArray[n2] - 1);
                    if (this.bl[3][n] >= 0) continue;
                    this.bl[6][n] = -1;
                    this.bl[1][n] = -1;
                }
                if (this.a.z) {
                    this.a.s = 10;
                }
                this.O = (byte)(this.O == -1 ? 3 : 4);
            }
            if (this.a.z) {
                this.Z = 10;
            }
        }
    }

    private void y() {
        if (this.a.aB < 1 || this.a.aB > 2) {
            switch (this.a.az) {
                case -1: {
                    return;
                }
                case 1: {
                    if (this.ai == 135) {
                        this.ar = this.U;
                        this.a.az = (byte)-1;
                        if (this.a.B) {
                            this.am = (short)271;
                            this.ak = 0;
                        }
                        this.ai = (short)-1;
                        return;
                    }
                }
                case 3: 
                case 7: 
                case 9: {
                    if (this.ai == 145 && this.K[this.L[67] + this.a.az] <= this.ax) {
                        this.aw = this.K[this.L[67] + this.a.az] - 1;
                        this.P();
                        this.ai = (short)-1;
                    }
                    this.a.az = (byte)-1;
                    return;
                }
                case 0: {
                    this.z();
                    this.a.az = (byte)-1;
                    return;
                }
                case 4: {
                    if (this.ai == 137) {
                        if (this.be[6868 + -this.U] < 0 && this.a(this.aw, -1) >= 0) {
                            this.aw = this.a(this.aw, -1);
                            this.aR = true;
                        }
                    } else if (this.aw > 0) {
                        --this.aw;
                    }
                    this.as[10] = 0;
                    return;
                }
                case 6: {
                    if (this.ai == 137) {
                        if (this.be[6868 + -this.U] < 0 && this.a(this.aw, 1) >= 0) {
                            this.aw = this.a(this.aw, 1);
                            this.aR = true;
                        }
                    } else if (this.aw < this.ax - 1) {
                        ++this.aw;
                    }
                    this.as[11] = 0;
                    return;
                }
                case 2: {
                    if (!this.c.X) {
                        --this.c.W;
                    }
                    if (this.ai == 135 && this.aL[this.aw] < this.K[this.L[130] + this.r]) {
                        int n = this.aw;
                        this.aL[n] = (byte)(this.aL[n] + 1);
                    }
                    this.as[12] = 0;
                    return;
                }
                case 8: {
                    if (!this.c.Y) {
                        ++this.c.W;
                    }
                    if (this.ai == 135 && this.aL[this.aw] > 0) {
                        int n = this.aw;
                        this.aL[n] = (byte)(this.aL[n] - 1);
                    }
                    this.as[13] = 0;
                    return;
                }
                case 5: {
                    if (this.ai == 145) {
                        this.P();
                    }
                }
                case 10: {
                    if (this.A()) {
                        return;
                    }
                    if (this.B()) {
                        return;
                    }
                }
                case 11: {
                    this.C();
                    this.a.az = (byte)-1;
                }
            }
        }
    }

    private void z() {
        this.aW = -1;
        byte by = this.K[this.L[95 + this.au * 2] + this.K[this.L[96 + this.au * 2] + this.at[this.au]] + this.aw];
        switch (this.ai) {
            case 135: {
                this.aW = by + 94;
                break;
            }
            case 136: {
                this.aW = Math.min(by, 8) + 85;
                break;
            }
            case 137: {
                this.aW = this.aw + 101;
            }
        }
        this.aM = -1;
        if (this.aW >= 0) {
            this.aj = this.ai;
            this.aI = this.aw;
            this.aH = this.U;
            this.aM = -1;
            this.aR = true;
            this.al = true;
            this.a(2, true);
            this.a.aa = 0;
        }
    }

    private boolean A() {
        if (this.s) {
            this.s = false;
            this.aJ = -12;
            this.aH = -12;
            this.aM = -12;
            this.a.aa = 0;
            this.G = (byte)3;
            this.H = this.r;
            this.a(34, true);
            this.O = (byte)4;
            this.a.az = (byte)-1;
            return true;
        }
        if (this.ai == 136) {
            this.ad = this.b.aA[this.K[this.L[95 + this.au * 2] + this.K[this.L[96 + this.au * 2] + this.at[this.au]] + this.aw]];
            if (this.ad < 15 && this.a.Z[this.a.af][1] >= this.K[this.L[131] + this.r]) {
                this.ad = (byte)-1;
                this.al = true;
                this.aM = -1;
                this.ai = (short)139;
                this.aW = 30;
                this.aI = 136;
                this.aK = 136;
                this.s = true;
                this.aR = true;
                return true;
            }
            if (this.ad < 15 && this.a.Z[this.a.af][1] >= 50) {
                this.ad = (byte)-1;
                this.al = true;
                this.aM = -1;
                this.ai = (short)139;
                this.aW = 37;
                this.aR = true;
                return true;
            }
            this.be[6868 + -this.U] = (byte)this.aw;
            this.ae = true;
            this.P = (byte)g.a(this.P, this.b.e + 1, this.b.e + 8 - this.a.aG[18][this.ad] - 1);
            this.Q = (byte)g.a(this.Q, this.b.f + 1, this.b.f + this.b.g - this.a.aG[19][this.ad] - 1);
        }
        return false;
    }

    private boolean B() {
        if (this.ai == 135) {
            int n;
            int n2;
            if (this.be[6767 + -this.U] >= 0) {
                for (n2 = this.be[6767 + -this.U]; n2 < 60 && this.b.as[n2] == -this.U; ++n2) {
                    this.b.as[n2] = 0;
                }
                this.be[6767 + -this.U] = -1;
            }
            n2 = 0;
            for (n = 0; n < this.ax; ++n) {
                if (this.aL[n] <= 0) continue;
                ++n2;
            }
            if (n2 > 0) {
                byte by = this.b.a(n2);
                n = by;
                if (by >= 0) {
                    n2 = 0;
                    for (int n3 = 0; n3 < this.ax; n3 = (int)((byte)(n3 + 1))) {
                        if (this.aL[n3] <= 0) continue;
                        this.b.as[n + n2] = (byte)(-this.U);
                        this.b.aq[n + n2] = n3;
                        this.b.ar[n + n2] = this.aL[n3];
                        ++n2;
                    }
                    this.be[6767 + -this.U] = n;
                }
            } else if (this.be[6868 + -this.U] >= 0) {
                byte by = this.b.a(1);
                n = by;
                if (by >= 0) {
                    this.b.as[n] = (byte)(-this.U);
                    this.b.aq[n] = this.be[6868 + -this.U];
                    this.b.ar[n] = 0;
                    this.be[6767 + -this.U] = n;
                }
            }
        }
        if (this.ai == 137) {
            if ((this.b.aC & 1L << this.aw) != 0L || (this.b.aD & 1L << this.aw) == 0L) {
                return true;
            }
            if (this.a.Z[this.a.af][4] >= this.M[this.N[7] + this.aw]) {
                this.be[6868 + -this.U] = (byte)this.aw;
                this.be[6767 + -this.U] = 100;
                this.be[6565 + -this.U] = 0;
                this.b.aC |= 1L << this.aw;
                short[] sArray = this.a.Z[this.a.af];
                sArray[4] = (short)(sArray[4] - this.M[this.N[7] + this.aw]);
            } else {
                this.as[5] = 0;
                return true;
            }
        }
        return false;
    }

    private void C() {
        this.s = false;
        if (this.ai == 137 && this.be[6868 + -this.U] < 0) {
            this.be[6565 + -this.U] = (byte)this.aw;
        }
        if (this.aj >= 0) {
            this.ai = this.aj;
            this.aj = (short)-1;
            this.aR = true;
            this.a.az = (byte)-1;
            return;
        }
        if (this.ai != 145 && this.a.B) {
            this.am = (short)271;
            this.ak = 0;
        }
        this.ai = (short)-1;
    }

    private void D() {
        switch (this.a.az) {
            case -1: {
                return;
            }
            case 1: 
            case 3: {
                this.bE = (this.a.az + 1) / 2;
                this.O = (byte)4;
                this.a.az = (byte)-1;
                return;
            }
            case 4: {
                if (this.bC <= 0) break;
                this.bC = Math.max(this.bC - (this.a.aB == 0 ? 1 : 2), 0);
                if (this.bA <= 0 || this.bC - this.bA >= 5) break;
                this.bA -= 20;
                this.O = 0;
                return;
            }
            case 6: {
                if (this.bC >= this.b.c - 1) break;
                this.bC = Math.min(this.bC + (this.a.aB == 0 ? 1 : 2), this.b.c - 1);
                if (this.bA >= this.b.c - this.bw / this.bE || this.bA + this.bw / this.bE - this.bC >= 5) break;
                this.bA += 20;
                this.O = 1;
                return;
            }
            case 2: {
                if (this.bD <= 0) break;
                this.bD = Math.max(this.bD - (this.a.aB == 0 ? 1 : 2), 0);
                if (this.bB <= 0 || this.bD - this.bB >= 5) break;
                this.bB -= 20;
                this.O = (byte)2;
                return;
            }
            case 8: {
                if (this.bD >= this.b.d - 1) break;
                this.bD = Math.min(this.bD + (this.a.aB == 0 ? 1 : 2), this.b.d - 1);
                if (this.bB >= this.b.d - this.bx / this.bE || this.bB + this.bx / this.bE - this.bD >= 5) break;
                this.bB += 20;
                this.O = (byte)3;
                return;
            }
            case 5: 
            case 10: {
                this.P = (byte)this.bC;
                this.Q = (byte)this.bD;
                int n = this.b.e;
                int n2 = this.b.f;
                this.b.e = (byte)g.a(this.P - 4, 0, this.b.c - 8);
                this.b.f = (byte)g.a(this.Q - this.b.g / 2, 0, this.b.d - this.b.g);
                n = this.b.e - n;
                n2 = this.b.f - n2;
                this.c(n, n2);
                this.R();
                if (this.ad >= 0) {
                    this.r();
                }
            }
            case 11: {
                this.O = (byte)4;
                this.a.aa = 1;
                this.bF = true;
                this.a.az = (byte)-1;
            }
        }
    }

    private void E() {
        if (this.F()) {
            return;
        }
        if (this.a.aB < 1 || this.a.aB > 2) {
            byte by = this.K[this.L[80] + this.K[this.L[81] + this.aM] + this.aw];
            boolean bl = this.K[this.L[81] + this.aM + 1] - this.K[this.L[81] + this.aM] > 0;
            boolean bl2 = (this.K[this.L[89] + (this.aM >> 3)] & 1 << (this.aM & 7)) != 0;
            switch (this.a.az) {
                case -1: {
                    return;
                }
                case 3: {
                    this.a.az = (byte)-1;
                    return;
                }
                case 7: {
                    this.a.az = (byte)-1;
                    return;
                }
                case 9: {
                    this.a.az = (byte)-1;
                    return;
                }
                case 2: {
                    if (!bl2) {
                        if (this.aw > 0) {
                            --this.aw;
                            if (this.aw < this.aA) {
                                this.aA = this.aw;
                            }
                            this.aG = this.a.A ? 1 : 0;
                        }
                    } else if (!this.c.X) {
                        --this.c.W;
                    }
                    this.as[12] = 0;
                    return;
                }
                case 8: {
                    if (!bl2) {
                        if (this.aw < this.ax - 1) {
                            ++this.aw;
                            if (this.aw >= this.aA + this.aB) {
                                this.aA = this.aw - this.aB + 1;
                            }
                            this.aG = this.a.A ? -1 : 0;
                        }
                    } else if (!this.c.Y) {
                        ++this.c.W;
                    }
                    this.as[13] = 0;
                    return;
                }
                case 5: 
                case 10: {
                    this.as[14] = 0;
                    if (!this.ch && this.aM != 52) {
                        if (this.aM == 48) {
                            this.a.aq = (byte)this.aw;
                        } else {
                            if (this.aM == 60) {
                                this.a.as = null;
                            }
                            this.g();
                            if (!this.ch) {
                                return;
                            }
                        }
                    }
                    if (this.G()) {
                        return;
                    }
                    if (bl && (this.K[this.L[83] + by] < 0 || !this.a((int)this.K[this.L[83] + by], true))) {
                        by = this.K[this.L[80] + this.K[this.L[81] + this.aM] + this.aw];
                        switch (this.K[this.L[83] + by]) {
                            case -17: 
                            case -15: 
                            case -14: 
                            case -13: 
                            case -12: 
                            case -11: 
                            case -10: 
                            case -9: 
                            case -8: {
                                this.a(by);
                                break;
                            }
                            case -7: 
                            case -2: {
                                this.b(by);
                                break;
                            }
                            case -6: 
                            case -5: 
                            case -4: 
                            case -3: {
                                this.c(by);
                            }
                        }
                    }
                    if (this.aM == 18) {
                        if (this.bI + 1 >= this.K[this.L[139] + this.bH + 1] - this.K[this.L[139] + this.bH] || this.K[this.L[141] + this.K[this.L[139] + this.bH] + this.bI] != this.K[this.L[141] + this.K[this.L[139] + this.bH] + this.bI + 1]) {
                            this.bJ = (byte)-1;
                        } else {
                            this.bI = (byte)(this.bI + 1);
                            this.aW = this.K[this.L[139] + this.bH] + this.bI;
                            this.aR = true;
                        }
                    }
                    this.a.az = (byte)-1;
                    return;
                }
                case 11: {
                    this.as[15] = 0;
                    if (!this.ch && this.aM != 53 && this.aM != 60 && (this.K[this.L[91] + (this.aM >> 3)] & 1 << (this.aM & 7)) != 0) {
                        this.g();
                        if (!this.ch) {
                            return;
                        }
                    }
                    this.H();
                    this.a.az = (byte)-1;
                }
            }
        }
    }

    private boolean F() {
        if (this.D >= 0) {
            this.D = (byte)(this.D + 1);
            switch (this.E) {
                case 0: {
                    if (this.D <= this.a.aH[6][293] - this.a.aH[5][293]) break;
                    this.D = 0;
                    this.E = this.m == 0 || this.m == 3 || this.m == 5 ? (byte)(this.m / 2 + 1) : (byte)4;
                    this.a(16, true);
                    break;
                }
                case 1: 
                case 2: 
                case 3: {
                    if (this.D <= this.a.aH[6][294 + this.E - 1] - this.a.aH[5][294 + this.E - 1]) break;
                    this.D = 0;
                    this.E = (byte)4;
                    break;
                }
                case 4: {
                    if (this.D <= this.a.aH[6][297 + this.m] - this.a.aH[5][297 + this.m]) break;
                    this.D = 0;
                }
            }
            if (this.E < 4) {
                this.a.az = (byte)-1;
                return true;
            }
        }
        if (this.aG != 0) {
            this.aG = 0;
            return true;
        }
        if (this.am >= 0) {
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 18 && this.bJ != 0) {
            this.a.az = (byte)-1;
            return true;
        }
        return false;
    }

    private boolean G() {
        if (this.aM == 28) {
            this.C = true;
            this.aj();
        }
        if (this.aM == 0 && this.aw < 2) {
            this.u = -1;
            if (this.aw == 0 && this.j < 0 && this.a.Z[this.a.af][10] > 0) {
                this.u = 0;
            } else if (this.F > 0) {
                this.u = 1;
            }
            if (this.u >= 0) {
                this.aM = this.aw == 0 ? 4 : 6;
                this.aJ = 0;
                this.aH = 0;
                this.aI = this.aK = this.aw;
                this.a(42, true);
                this.a.az = (byte)-1;
                return true;
            }
        }
        if (this.aM == 57) {
            this.aH = 57;
            this.aI = this.aw;
            this.a(58, true);
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 8) {
            if (this.ck[this.aw] == 0) {
                this.a(59, true);
            } else {
                this.aJ = 8;
                this.aH = 8;
                this.aI = this.aK = this.aw;
                this.a(this.cl[this.aw] < 2 ? 54 : 55, true);
            }
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 59) {
            this.aJ = 59;
            this.aH = 59;
            this.aI = this.aK = this.aw;
            this.H = 2;
            int n = 0;
            this.G = 0;
            while (this.G < 5) {
                if (this.a.au[this.G] > 0) {
                    if (this.aw == n) break;
                    ++n;
                }
                this.G = (byte)(this.G + 1);
            }
            this.a(34, true);
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 48) {
            this.a.aq = (byte)this.aw;
            for (int j = 0; j < this.c.t[1][50] - this.c.t[1][49]; ++j) {
                this.c.r[1][j + this.c.t[1][125]] = this.c.r[1][j + this.c.t[1][49]];
                this.c.s[1][j + this.c.t[1][125]] = this.c.s[1][j + this.c.t[1][49]];
            }
            this.c.t[1][126] = (short)(this.c.t[1][125] + this.c.t[1][50] - this.c.t[1][49]);
            if (!this.ch) {
                this.cn = (byte)2;
                this.aa();
            } else {
                this.a.a(2);
            }
            this.a(60, true);
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 60) {
            this.a.as = null;
            this.a.a(1);
            if (this.a.ar == 4 && (this.a.aq == 1 || this.a.aq == 2) && System.currentTimeMillis() >= 1241092746184L) {
                this.a.at[0][3] = "" + (this.cz | this.cA);
                this.a.at[0][4] = "" + (this.cB | this.cC);
            }
            this.aj();
            if (this.g) {
                this.a(50, true);
                this.aJ = 27;
                this.aH = 27;
                this.g = false;
                this.a.az = (byte)-1;
                return true;
            }
        }
        if (this.aM == 15 && this.aW < this.K[this.L[139] + 0 + 1] - 1) {
            ++this.aW;
            this.aR = true;
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 63 && this.aW != 51) {
            this.aW = 51;
            this.aR = true;
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 7) {
            if (this.aw <= Math.min(this.l, this.K[this.L[132] + this.r])) {
                this.m = this.aw;
            } else {
                int n = 0;
                this.m = 0;
                while (this.m < 100 && (this.v[this.m] < 0 || ++n != this.aw - Math.min(this.l, this.K[this.L[132] + this.r]))) {
                    ++this.m;
                }
                this.m += 7;
            }
            this.a(10, true);
            this.a.az = (byte)-1;
            return true;
        }
        if (this.aM == 27) {
            this.y = 1;
            this.a.f();
        }
        if (this.aM == 10) {
            this.x = this.aw;
            if (this.u == 0) {
                this.n = this.x;
            } else {
                this.o = this.x;
            }
            this.aj();
        }
        if (this.aM == 12) {
            if (this.u == 0 && this.m < 0 || this.m > 6) {
                this.aM = 0;
                this.aJ = 0;
                this.aH = 0;
                this.aK = 0;
                this.aI = 0;
                if (this.u != 0) {
                    this.a(33, true);
                } else {
                    this.a(47, true);
                }
                this.a.az = (byte)-1;
                return true;
            }
            if (this.u == 1) {
                this.aM = -1;
                this.a(0, true);
                this.a.az = (byte)-1;
                return true;
            }
        }
        return false;
    }

    private void a(byte by) {
        switch (this.K[this.L[83] + by]) {
            case -17: {
                int n;
                int n2 = 0;
                for (n = 0; n < 100; ++n) {
                    if (this.v[n] < 0) continue;
                    if (this.aI == n2) break;
                    ++n2;
                }
                try {
                    RecordStore.deleteRecordStore((String)((n < 10 ? "aow210" : "aow21") + n));
                }
                catch (Exception exception) {}
                this.v[n] = -1;
                if (this.k == n + 6 + 1) {
                    this.k = -1;
                }
                this.aj();
                this.aM = 6;
                this.a(57, true);
                return;
            }
            case -15: {
                try {
                    this.a.j.platformRequest(this.cp);
                }
                catch (Exception exception) {}
                this.aM = -1;
                this.a(this.aJ, true);
                return;
            }
            case -14: {
                if (this.aJ < 0) {
                    this.ai = (short)this.aK;
                    this.a.aa = 1;
                    this.O = (byte)4;
                    return;
                }
                this.a(this.aJ, false);
                this.aw = this.aK;
                return;
            }
            case -13: {
                try {
                    if (this.cq == "" || this.cq == null) {
                        this.cq = "http://gear-games.com/wap/?p=score&game=0&mid=" + this.h + "&rating=" + (this.u == 0 ? 0 : this.v[this.m - 6 - 1]) + "&page=0&count=25&center=1";
                    }
                    this.a.j.platformRequest(this.cq);
                }
                catch (Exception exception) {}
                this.a(this.aH, false);
                this.aw = this.aI;
                return;
            }
            case -12: {
                if (this.aH < 0) {
                    this.ai = (short)this.aI;
                    this.a.aa = 1;
                    this.O = (byte)4;
                    return;
                }
                this.a(this.aH, false);
                this.aw = this.aI;
                return;
            }
            case -11: {
                return;
            }
            case -10: {
                if (this.H == 4) {
                    if (this.f(this.G, 4) == 0) {
                        this.a(62, true);
                        return;
                    }
                    this.a(36, true);
                    return;
                }
                if (this.H == 2) {
                    if (this.f(this.G, 2) == 0) {
                        this.a(38, true);
                        return;
                    }
                    this.a(36, true);
                    return;
                }
                if (this.f(3, this.r) == 0) {
                    this.ag();
                    this.aj();
                    this.a(37, true);
                    return;
                }
                this.a(35, true);
                return;
            }
            case -9: {
                this.d(this.a.v, (this.a.v + 1) % 3);
                this.aj();
                return;
            }
            case -8: {
                this.y ^= 1;
                if (this.y == 0) {
                    this.a.g();
                    return;
                }
                this.a.f();
            }
        }
    }

    private void b(byte by) {
        switch (this.K[this.L[83] + by]) {
            case -7: {
                this.bH = (byte)-1;
                this.aR = true;
                if (this.a.B) {
                    this.am = (short)271;
                    this.ak = 0;
                    return;
                }
                this.a.aa = 1;
                this.O = (byte)4;
                if (this.aj < 0) break;
                this.ai = this.aj;
                this.aj = (short)-1;
                this.U = (short)this.aH;
                this.aw = this.aI;
                return;
            }
            case -2: {
                if (this.u == 0) {
                    if (this.j > this.i) {
                        this.m = this.j;
                        if (this.m > this.K[this.L[132] + this.r]) {
                            this.aM = 0;
                            this.aH = 0;
                            this.aI = 0;
                            this.aJ = 9;
                            this.aK = 0;
                            this.H = this.r;
                            this.G = (byte)3;
                            this.a(29, true);
                            return;
                        }
                        this.aW = 0;
                        this.a(9, true);
                        return;
                    }
                    this.m = this.i;
                    this.B = false;
                    this.j();
                    this.am();
                } else if (this.k >= 0) {
                    this.m = this.k;
                    this.B = false;
                    this.j();
                    this.am();
                }
                this.a.aa = 1;
                this.O = (byte)4;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(byte by) {
        switch (this.K[this.L[83] + by]) {
            case -3: {
                this.al();
                if (this.u == 0) {
                    this.i = this.m;
                } else {
                    this.k = this.m;
                }
                this.aj();
                this.a(this.aD, true);
                return;
            }
            case -4: {
                try {
                    if (this.aM == 0) {
                        this.e = this.a.n.d();
                        if (this.e == null) {
                            this.a.j.platformRequest(this.a.n.e());
                            return;
                        }
                        this.a(62, true);
                        return;
                    }
                    if (this.aM != 3 || !f.g()) return;
                    this.a.j.platformRequest(f.f());
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
            case -5: {
                this.a.b();
                return;
            }
            case -6: {
                if (this.u == 0) {
                    if (this.m == 0) {
                        this.p = 0;
                        this.q = 0;
                        this.j = 0;
                        this.l = Math.max(this.j, this.l);
                        this.i = -1;
                        this.a.Z[this.a.af][10] = 0;
                        this.aj();
                        this.ah();
                    } else {
                        this.ai();
                        if (this.p > 0) {
                            ++this.q;
                            this.p = 0;
                            this.ah();
                        }
                    }
                } else {
                    this.p = 0;
                    this.q = 0;
                    this.k = -1;
                    this.ah();
                }
                this.D = (byte)-1;
                this.B = true;
                this.j();
                this.a.aa = 1;
                this.O = (byte)4;
            }
        }
    }

    private void H() {
        if (this.aM == 28) {
            this.C = false;
            this.aj();
        }
        if (this.aM == 14 && !this.aO) {
            this.aD = 1;
            this.aE = 5;
        }
        if (this.K[this.L[85] + this.aM] == -20) {
            this.d.a();
            this.a(61, false);
            this.aw = 0;
            return;
        }
        if (this.K[this.L[85] + this.aM] == -12) {
            if (this.aH < 0) {
                this.ai = (short)this.aI;
                this.a.aa = 1;
                this.O = (byte)4;
                return;
            }
            this.a(this.aH, false);
            this.aw = this.aI;
            return;
        }
        if (this.K[this.L[85] + this.aM] >= -2 && this.aD >= 0) {
            this.a(this.aD, false);
            return;
        }
        if (this.K[this.L[85] + this.aM] == -2) {
            if (this.bM >= 0) {
                this.bH = this.bM;
                this.bM = (byte)-1;
                this.aM = -1;
                this.a(17, true);
                this.aR = true;
                return;
            }
            if (this.aM == 18 && this.b.aH >= 50) {
                this.a(25 + this.b.aG - 1, true);
                return;
            }
            if (this.aM == 2 && this.aW >= 85) {
                this.aw = this.aI;
            }
            if (this.a.B && (this.aM != 2 || this.aW < 85)) {
                this.am = (short)271;
                this.ak = 0;
            } else {
                this.a.aa = 1;
                this.O = (byte)4;
                if (this.aj >= 0) {
                    this.ai = this.aj;
                    this.aj = (short)-1;
                    this.U = (short)this.aH;
                    this.aw = this.aI;
                }
            }
            this.bH = (byte)-1;
            this.bJ = 0;
            this.aR = true;
            return;
        }
        if (this.K[this.L[85] + this.aM] >= 0) {
            this.a((int)this.K[this.L[85] + this.aM], false);
        }
    }

    private void I() {
        int n;
        if (this.u == 0) {
            this.bW[1] = 0;
            this.bW[0] = 0;
            this.bW[2] = (byte)(this.a.Z[0][10] >> 24);
            this.bW[3] = (byte)(this.a.Z[0][10] >> 16);
            this.bW[4] = (byte)(this.a.Z[0][10] >> 8);
            this.bW[5] = (byte)this.a.Z[0][10];
        } else {
            this.bW[0] = 0;
            this.bW[1] = (byte)this.v[this.F - 6 - 1];
            this.bW[2] = (byte)(this.a.Z[0][9] >> 24);
            this.bW[3] = (byte)(this.a.Z[0][9] >> 16);
            this.bW[4] = (byte)(this.a.Z[0][9] >> 8);
            this.bW[5] = (byte)this.a.Z[0][9];
        }
        this.bW[6] = this.bO;
        for (n = 0; n < this.bO; ++n) {
            this.bW[7 + n] = this.bN[n];
        }
        this.bW[7 + this.bO] = (byte)this.q;
        this.bX = 8 + this.bO;
        this.bW[this.bX] = 0;
        for (n = 0; n < this.bX; ++n) {
            int n2 = this.bX;
            this.bW[n2] = (byte)(this.bW[n2] ^ this.bW[n]);
        }
        ++this.bX;
        this.bX = this.a(this.bW, 0, this.bX);
    }

    private void J() {
        switch (this.a.az) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                if (this.bP != this.a.az - 0) {
                    if (this.bO < 12) {
                        this.bP = (byte)(this.a.az - 0);
                        this.bQ = 0;
                        byte by = this.bO;
                        this.bO = (byte)(by + 1);
                        this.bN[by] = this.bT[this.bU[this.bP]];
                        if ((this.bO <= 1 || (this.bN[this.bO - 2] & 0xFF) < 192) && (this.bN[this.bO - 1] & 0xFF) >= 224) {
                            int n = this.bO - 1;
                            this.bN[n] = (byte)(this.bN[n] - 32);
                        }
                    }
                } else {
                    this.bQ = (byte)((this.bQ + 1) % (this.bU[this.bP + 1] - this.bU[this.bP]));
                    this.bN[this.bO - 1] = this.bT[this.bU[this.bP] + this.bQ];
                    if ((this.bO <= 1 || (this.bN[this.bO - 2] & 0xFF) < 192) && (this.bN[this.bO - 1] & 0xFF) >= 224) {
                        int n = this.bO - 1;
                        this.bN[n] = (byte)(this.bN[n] - 32);
                    }
                }
                this.bR = System.currentTimeMillis();
                this.a.az = (byte)-1;
                return;
            }
            case 10: {
                if (this.bO < 6) {
                    this.a(43, true);
                    this.aD = 46;
                } else {
                    this.aj();
                    this.I();
                    if (this.I == 0) {
                        this.cq = "";
                        this.a(53, true);
                    } else {
                        this.H = 3;
                        this.G = 0;
                        if (this.f(this.G, 3) == 0) {
                            this.a(40, true);
                        } else {
                            this.a(41, true);
                        }
                    }
                }
                this.a.az = (byte)-1;
                return;
            }
            case 11: {
                this.a.az = (byte)-1;
                this.bR = 0L;
                if (this.bP >= 0) {
                    this.bP = (byte)-1;
                    this.bO = (byte)(this.bO - 1);
                    return;
                }
                if (this.bO > 0) {
                    this.bO = (byte)(this.bO - 1);
                }
                return;
            }
        }
    }

    private void K() {
        switch (this.a.az) {
            case 4: {
                this.aN = true;
                this.aw = (this.aw + this.ax - 1) % this.ax;
                this.a.az = (byte)-1;
                return;
            }
            case 6: {
                this.aN = true;
                this.aw = (this.aw + this.ax + 1) % this.ax;
                this.a.az = (byte)-1;
                return;
            }
            case 5: 
            case 10: {
                this.G = (byte)3;
                this.H = 4;
                this.J = this.aw;
                this.aJ = 62;
                this.aH = 62;
                this.aI = this.aK = this.aw;
                this.a(34, true);
                this.a.az = (byte)-1;
                return;
            }
            case 11: {
                this.a(0, false);
                this.a.az = (byte)-1;
                return;
            }
        }
    }

    private void L() {
        if (this.bg == -1 && !this.a.aA) {
            this.M();
            return;
        }
        if (this.bg != -1) {
            this.a(this.bg, this.bh, this.P, this.Q);
            this.bg = (byte)-1;
            this.a.aC = 0;
        } else if (this.U > this.a.af * 50 && this.U <= (this.a.af + 1) * 50) {
            this.a(this.R, this.S, this.R, this.S);
            if (this.R - this.P == -1) {
                this.u();
            } else if (this.R - this.P == 1) {
                this.v();
            }
            if (this.S - this.Q == -1) {
                this.w();
            } else if (this.S - this.Q == 1) {
                this.x();
            }
        } else if (-this.U > this.a.af * 50 && -this.U <= (this.a.af + 1) * 50 && (this.be[6060 + -this.U] & 1) == 0 && (this.K[this.L[94] + this.be[5656 + -this.U]] >= 0 || this.be[5656 + -this.U] == 4)) {
            this.N();
        } else if (this.bf[0][50] > 0) {
            this.O();
        }
        if (this.a.aC == 4) {
            this.a(this.b.e, this.b.f, this.b.e + 8 - 1, this.b.f + this.b.g - 1);
            this.a.aC = 0;
        }
        this.a.az = (byte)-1;
    }

    private void M() {
        if (this.a.aB == 4) {
            if (this.bf[0][50] > 0) {
                this.ai = (short)145;
                this.aw = 0;
                this.ay = 0;
                this.bt = 1;
                for (int j = 0; j < this.bf[0][50]; ++j) {
                    if (this.K[this.L[58] + this.be[2323 + this.bf[0][j]]] > this.ay) {
                        this.ay = this.K[this.L[58] + this.be[2323 + this.bf[0][j]]];
                    }
                    if (this.K[this.L[52] + this.be[2323 + this.bf[0][j]]] < 0 || this.K[this.L[52] + this.be[2323 + this.bf[0][j]]] <= this.be[2323 + this.bf[0][j]]) continue;
                    this.bt = 0;
                }
                this.ax = this.ay + 2;
                this.aP = g.a((this.P - this.b.e) * 30, 0, 240 - 27 * (this.ay + 2));
                this.aQ = g.a((this.Q - this.b.f + 1) * 20, 0, 299);
            } else {
                this.bg = this.P;
                this.bh = this.Q;
                this.R();
            }
            this.a.az = (byte)-1;
        }
    }

    private void N() {
        this.bg = (byte)-1;
        if (this.a.B) {
            this.am = (short)270;
            this.ak = 0;
        }
        if (this.be[5656 + -this.U] == 4) {
            this.ai = (short)137;
            this.aw = this.be[6868 + -this.U];
            if (this.aw < 0) {
                this.aw = this.be[6565 + -this.U];
            }
            this.aR = true;
            return;
        }
        this.ai = (short)(136 - this.be[5656 + -this.U] / 2);
        this.au = this.K[this.L[94] + this.be[5656 + -this.U]];
        this.ax = this.K[this.L[96 + this.au * 2] + this.at[this.au] + 1] - this.K[this.L[96 + this.au * 2] + this.at[this.au]];
        if (this.ai == 135) {
            if (!this.t && this.a.Z[this.a.af][0] >= this.K[this.L[130] + this.r] && this.r < 2) {
                this.al = true;
                this.aM = -1;
                this.ai = (short)139;
                this.aj = (short)135;
                this.aW = 30;
                this.aI = -1;
                this.aK = -1;
                this.s = true;
                this.aR = true;
                this.t = true;
            }
            int n = 0;
            for (int j = 0; j < this.ax; ++j) {
                if (this.be[6767 + -this.U] >= 0 && this.b.aq[this.be[6767 + -this.U] + n] == j && this.b.as[this.be[6767 + -this.U] + n] == -this.U) {
                    this.aL[j] = this.b.ar[this.be[6767 + -this.U] + n];
                    ++n;
                    continue;
                }
                this.aL[j] = 0;
            }
        }
        if (this.ai != 139) {
            this.aw = Math.max(this.be[6868 + -this.U], 0);
        }
    }

    private void O() {
        int n = this.U > (this.a.af ^ 1) * 50 && this.U <= ((this.a.af ^ 1) + 1) * 50 ? 1 : (-this.U > (this.a.af ^ 1) * 50 && -this.U <= ((this.a.af ^ 1) + 1) * 50 ? 2 : (this.U >= 1001 + (this.a.af ^ 1) * 100 && this.U < 1001 + ((this.a.af ^ 1) + 1) * 100 ? 3 : 0));
        int n2 = 0;
        for (int j = 0; j < this.bf[0][50]; ++j) {
            if ((this.be[2929 + this.bf[0][j]] & 0x60) != 0) continue;
            this.be[1717 + this.bf[0][j]] = (byte)(n == 2 ? (this.bk[3][this.be[2323 + this.bf[0][j]]] > 1 ? this.be[5252 + -this.U] : g.a(this.be[0 + this.bf[0][j]], this.be[6363 + -this.U], this.be[6363 + -this.U] + this.a.aG[18][this.be[5656 + -this.U]] - 1)) : this.R);
            this.be[1818 + this.bf[0][j]] = (byte)(n == 2 ? (this.bk[3][this.be[2323 + this.bf[0][j]]] > 1 ? this.be[5353 + -this.U] : g.a(this.be[101 + this.bf[0][j]], this.be[6464 + -this.U], this.be[6464 + -this.U] + this.a.aG[19][this.be[5656 + -this.U]] - 1)) : this.S);
            this.be[1111 + this.bf[0][j]] = 0;
            this.be[4545 + this.bf[0][j]] = 0;
            n2 = this.a.F < 2 ? (n > 0 && this.bk[3][this.be[2323 + this.bf[0][j]]] > 0 && ((this.a.N[1][this.R >> 5][this.S] >> (this.R & 0x1F) & 1) != 0 || (this.a.N[0][this.R >> 5][this.S] >> (this.R & 0x1F) & 1) != 0 && n >= 2) ? (n <= 2 ? (int)this.U : 126) : 0) : (this.a.F == 2 ? (n > 0 && this.bk[3][this.be[2323 + this.bf[0][j]]] > 0 && (this.a.O[this.R >> 5][this.S] >> (this.R & 0x1F) & 1) != 0 ? (n <= 2 ? (int)this.U : 126) : 0) : (n > 0 && this.bk[3][this.be[2323 + this.bf[0][j]]] > 0 ? (n <= 2 ? (int)this.U : 126) : 0));
            this.be[1919 + this.bf[0][j]] = (byte)n2;
            this.be[3131 + this.bf[0][j]] = n == 3 ? (byte)0 : (n == 1 ? this.be[3030 + this.U] : this.be[5858 + -this.U]);
            this.be[707 + this.bf[0][j]] = this.be[404 + this.bf[0][j]];
            this.be[1515 + this.bf[0][j]] = 1;
            this.a(n > 0 ? (short)248 : 246);
        }
        this.a.aC = 0;
    }

    private void P() {
        switch (this.aw) {
            case 0: {
                this.c(0);
                this.bg = this.P;
                this.bh = this.Q;
                this.R();
                break;
            }
            case 1: {
                for (int j = 0; j < this.bf[0][50]; ++j) {
                    byte by;
                    if ((this.be[2929 + this.bf[0][j]] & 6) != 0 || (by = this.be[4545 + this.bf[0][j]]) >= 5) continue;
                    if (by == 0) {
                        this.be[4646 + this.bf[0][j]] = -1;
                    }
                    this.be[3535 + by * 101 * 2 + this.bf[0][j]] = this.P;
                    this.be[3636 + by * 101 * 2 + this.bf[0][j]] = this.Q;
                    int n = 4545 + this.bf[0][j];
                    this.be[n] = (byte)(this.be[n] + 1);
                }
                this.a((short)246);
                break;
            }
            case 2: {
                for (int j = 0; j < this.bf[0][50]; ++j) {
                    if ((this.be[2929 + this.bf[0][j]] & 0x60) != 0 || this.K[this.L[52] + this.be[2323 + this.bf[0][j]]] < 0 || (this.bt != 0 || this.K[this.L[52] + this.be[2323 + this.bf[0][j]]] <= this.be[2323 + this.bf[0][j]]) && (this.bt != 1 || this.K[this.L[52] + this.be[2323 + this.bf[0][j]]] >= this.be[2323 + this.bf[0][j]])) continue;
                    int n = 2929 + this.bf[0][j];
                    this.be[n] = (byte)(this.be[n] | 0x20);
                }
                break;
            }
            case 3: {
                for (int j = 0; j < this.bf[0][50]; ++j) {
                    if ((this.be[2929 + this.bf[0][j]] & 0x60) != 0 || this.K[this.L[58] + this.be[2323 + this.bf[0][j]]] < 2) continue;
                    this.be[1717 + this.bf[0][j]] = this.P;
                    this.be[1818 + this.bf[0][j]] = this.Q;
                    this.be[1919 + this.bf[0][j]] = 127;
                    this.be[1111 + this.bf[0][j]] = 0;
                    this.be[4545 + this.bf[0][j]] = 0;
                    this.be[707 + this.bf[0][j]] = this.be[404 + this.bf[0][j]];
                    this.be[1515 + this.bf[0][j]] = 1;
                    this.a((short)248);
                }
                break;
            }
        }
        this.a.az = (byte)-1;
    }

    final int a(int n, int n2) {
        for (int j = n + n2; j >= 0 && j < 24; j += n2) {
            if ((this.b.aE & 1L << j) != 0L) continue;
            return j;
        }
        return -1;
    }

    final boolean a(int n, boolean bl) {
        this.a.c = this.K[32];
        this.a.d = this.K[33];
        this.a.e = this.K[34];
        if (n == 53) {
            if (this.aM == 6) {
                this.aH = 6;
                this.aI = 1;
                this.d.e = 1;
            } else if (this.aM == 54) {
                this.d.e = 2;
            } else if (this.aM == 50) {
                this.d.e = 3;
            } else if (this.aM == 46) {
                this.d.e = 4;
            } else if (this.aM == 34 || this.aM == 64) {
                this.d.e = 6;
                this.aH = 64;
                this.aI = 0;
            }
            this.d.a((byte)2);
        }
        if (n == 48 && this.a.as == null) {
            this.a.a(0);
        }
        if (n == 8) {
            this.ax = this.cj;
            this.aB = 3;
        }
        if (n == 40) {
            this.F = 0;
            this.a.Z[this.a.af][10] = 0;
            this.aj();
        }
        if (this.aM == 13) {
            this.I = this.aw;
        }
        if (n == 7 && this.l < 0 || n == 57) {
            int n2;
            for (n2 = 0; n2 < 100 && this.v[n2] < 0; ++n2) {
            }
            if (n2 >= 100) {
                n = 44;
            }
        }
        if (n == 30 && this.aM >= 0 && bl) {
            this.aJ = this.aH = this.aM;
            this.aK = this.aI = this.aw;
        }
        if (n == 30 && this.r >= 2) {
            n = 31;
        }
        if (n == 30) {
            this.H = this.r;
            this.G = (byte)3;
        }
        if (n == 4) {
            if (this.i < 0 && this.j <= 0) {
                this.u = 0;
                this.aM = 23;
                this.aw = 0;
                n = 10;
            }
        } else {
            if (n == 16) {
                this.aM = 16;
                this.aw = 0;
                return false;
            }
            if (n == 5 && this.k < 0) {
                this.u = 1;
                n = 6;
            } else if (n == 28 && this.u == 1) {
                this.aM = 28;
                this.aw = 0;
                n = 9;
            }
        }
        if (n == 0) {
            this.m = 0;
        }
        if (this.aM == 14) {
            this.aW = 1 + this.aw;
            this.aR = true;
        }
        if (bl) {
            if (this.aM >= 19 || n >= 25 && n < 29) {
                this.aD = -1;
                this.aF = 0;
            } else {
                this.aD = this.aM;
                this.aE = this.aw;
                this.aF = this.aA;
            }
            this.aw = 0;
            this.aA = 0;
        } else {
            if (this.aM != 28) {
                this.aw = this.aE >= 0 ? this.aE : this.K[this.L[86] + this.aM];
                this.aA = this.aF;
            } else {
                this.aA = 0;
                this.aw = 0;
            }
            this.aE = -1;
            this.aD = -1;
            this.aF = 0;
        }
        if (this.aM < 0 || (this.K[this.L[88] + (n >> 3)] & 1 << (n & 7)) == 0) {
            this.O = (byte)4;
        }
        this.aM = n;
        this.aN = true;
        if (this.aM == 4) {
            this.u = 0;
        } else if (this.aM == 5) {
            this.u = 1;
        }
        if (this.aM == 9) {
            this.aW = -1;
        }
        if (this.K[this.L[84] + this.aM] >= 0) {
            this.aW = this.K[this.L[84] + this.aM] == 127 ? 125 : this.K[this.L[84] + this.aM] + (this.aM >= 19 ? 12 : 0);
            this.aR = true;
        }
        if (this.aM == 17) {
            this.aW = this.K[this.L[139] + this.bK + this.b.bD];
            this.aR = true;
        }
        return true;
    }

    private boolean Q() {
        int n;
        int n2;
        int n3;
        this.U = 0;
        this.R = this.P;
        this.S = this.Q;
        if (this.a.F < 2 && (this.a.N[0][this.P >> 5][this.Q] >> (this.P & 0x1F) & 1) != 0 || this.a.F == 2 && (this.a.O[this.P >> 5][this.Q] >> (this.P & 0x1F) & 1) != 0 || this.a.F > 2) {
            if (-this.aY[this.Q][this.P] <= 100 && this.aY[this.Q][this.P] <= 100 && this.aY[this.Q][this.P] != 0) {
                n3 = this.aY[this.Q][this.P] > 0 ? 1 : 0;
                int n4 = n3 != 0 ? (this.aY[this.Q][this.P] > this.a.af * 50 && this.aY[this.Q][this.P] <= (this.a.af + 1) * 50 ? 1 : 0) : (n2 = -this.aY[this.Q][this.P] > this.a.af * 50 && -this.aY[this.Q][this.P] <= (this.a.af + 1) * 50 ? 1 : 0);
                int n5 = n3 != 0 ? (this.be[1616 + this.aY[this.Q][this.P]] > 0 ? 1 : 0) : (n = (this.be[5454 + -this.aY[this.Q][this.P]] + 1 & 0xFF) > 1 ? 1 : 0);
                if (n5 != 0) {
                    if (this.a.F < 2) {
                        if ((this.a.N[1][this.P >> 5][this.Q] >> (this.P & 0x1F) & 1) != 0 || n3 == 0 && (this.be[6060 + -this.aY[this.Q][this.P]] & 2) != 0) {
                            this.U = this.aY[this.Q][this.P];
                            return n2 != 0;
                        }
                    } else {
                        this.U = this.aY[this.Q][this.P];
                        return n2 != 0;
                    }
                }
            }
            if (this.bf[0][50] > 0 && this.aY[this.Q][this.P] >= 1001 + (this.a.af ^ 1) * 100 && this.aY[this.Q][this.P] < 1001 + ((this.a.af ^ 1) + 1) * 100) {
                this.U = this.aY[this.Q][this.P];
                return false;
            }
        }
        n3 = this.bf[0][50] <= 0 ? this.a.af : this.a.af ^ 1;
        n2 = 10000;
        n = 0;
        int n6 = 0;
        int n7 = 0;
        for (int j = Math.max(this.Q - 1, 0); j <= Math.min(this.Q + 1, this.b.d - 1); ++j) {
            for (int k = Math.max(this.P - 1, 0); k <= Math.min(this.P + 1, this.b.c - 1); ++k) {
                int n8;
                if (this.a.F < 2 && (this.a.N[1][k >> 5][j] >> (k & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[k >> 5][j] >> (k & 0x1F) & 1) == 0 || this.aY[j][k] <= n3 * 50 || this.aY[j][k] > (n3 + 1) * 50 || this.be[1616 + this.aY[j][k]] <= 0 || n2 <= (n8 = ((k - this.P) * 30 + this.be[202 + this.aY[j][k]]) * ((k - this.P) * 30 + this.be[202 + this.aY[j][k]]) + ((j - this.Q) * 20 + this.be[303 + this.aY[j][k]]) * ((j - this.Q) * 20 + this.be[303 + this.aY[j][k]]))) continue;
                n2 = n8;
                n7 = this.aY[j][k];
                n = k;
                n6 = j;
            }
        }
        if (n7 > 0) {
            this.U = (short)n7;
            this.R = (byte)n;
            this.S = (byte)n6;
            return n3 == this.a.af;
        }
        return true;
    }

    private void a(int n, int n2, int n3, int n4) {
        this.c(0);
        for (int j = Math.min(n, n3); j <= Math.max(n, n3); ++j) {
            for (int k = Math.min(n2, n4); k <= Math.max(n2, n4); ++k) {
                if (this.aY[k][j] <= this.a.af * 50 || this.aY[k][j] > (this.a.af + 1) * 50 || this.be[1616 + this.aY[k][j]] <= 0) continue;
                this.bf[0][this.bf[0][50]] = (byte)this.aY[k][j];
                int n5 = 2929 + this.aY[k][j];
                this.be[n5] = (byte)(this.be[n5] | 1);
                byte[] byArray = this.bf[0];
                byArray[50] = (byte)(byArray[50] + 1);
            }
        }
    }

    private void b(int n, int n2) {
        if (this.bf[n][50] <= 0) {
            return;
        }
        this.c(n2);
        for (int j = 0; j < this.bf[n][50]; ++j) {
            if (n2 > 0) {
                block1: for (int k = 1; k <= 4; ++k) {
                    if ((this.be[2929 + this.bf[n][j]] & 1 << k) == 0) continue;
                    int n3 = 2929 + this.bf[n][j];
                    this.be[n3] = (byte)(this.be[n3] & ~(1 << k));
                    for (int i2 = 0; i2 < this.bf[k][50]; ++i2) {
                        if (this.bf[k][i2] != this.bf[n][j]) continue;
                        while (i2 < this.bf[k][50] - 1) {
                            this.bf[k][i2] = this.bf[k][i2 + 1];
                            ++i2;
                        }
                        byte[] byArray = this.bf[k];
                        byArray[50] = (byte)(byArray[50] - 1);
                        continue block1;
                    }
                }
            }
            this.bf[n2][j] = this.bf[n][j];
            int n4 = 2929 + this.bf[n2][j];
            this.be[n4] = (byte)(this.be[n4] | 1 << n2);
        }
        this.bf[n2][50] = this.bf[n][50];
        this.bj = Math.max(n, n2);
    }

    private void c(int n) {
        for (int j = 0; j < this.bf[n][50]; ++j) {
            int n2 = 2929 + this.bf[n][j];
            this.be[n2] = (byte)(this.be[n2] & ~(1 << n));
        }
        this.bf[n][50] = 0;
        this.bj = 0;
    }

    private void R() {
        if (this.bg < 0) {
            return;
        }
        this.bi = 0;
        for (int j = Math.min(this.P, this.bg); j <= Math.max(this.P, this.bg); ++j) {
            for (int k = Math.min(this.Q, this.bh); k <= Math.max(this.Q, this.bh); ++k) {
                if (this.aY[k][j] <= this.a.af * 50 || this.aY[k][j] > (this.a.af + 1) * 50 || this.be[1616 + this.aY[k][j]] <= 0) continue;
                this.bi = (byte)(this.bi + 1);
            }
        }
    }

    private void S() {
        int n;
        if (this.bf[0][50] <= 0) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 1000;
        int n5 = 0;
        for (n = 0; n < this.bf[0][50]; ++n) {
            n2 += this.be[0 + this.bf[0][n]];
            n3 += this.be[101 + this.bf[0][n]];
        }
        n2 /= this.bf[0][50];
        n3 /= this.bf[0][50];
        for (n = 0; n < this.bf[0][50]; ++n) {
            int n6 = Math.abs(n2 - this.be[0 + this.bf[0][n]]) + Math.abs(n3 - this.be[101 + this.bf[0][n]]);
            if (n6 >= n4) continue;
            n4 = n6;
            n5 = this.bf[0][n];
        }
        this.P = this.be[0 + n5];
        this.Q = this.be[101 + n5];
        this.c();
    }

    final void c() {
        byte by = this.b.e;
        byte by2 = this.b.f;
        this.b.e = (byte)g.a(this.P - 4, 0, this.b.c - 8);
        this.b.f = (byte)g.a(this.Q - this.b.g / 2, 0, this.b.d - this.b.g);
        this.c(this.b.e - by, this.b.f - by2);
        this.O = (byte)4;
    }

    private void c(int n, int n2) {
        int n3;
        int n4 = n3 = n >= 0 ? 0 : 10;
        while (n >= 0 && n3 < 11 || n < 0 && n3 >= 0) {
            int n5;
            int n6 = n5 = n2 >= 0 ? 0 : 17;
            while (n2 >= 0 && n5 < 18 || n2 < 0 && n5 >= 0) {
                this.bm[n5][n3] = n3 + n >= 0 && n5 + n2 >= 0 && n3 + n < 11 && n5 + n2 < 18 ? this.bm[n5 + n2][n3 + n] : -1;
                n6 = n5 + (n2 >= 0 ? 1 : -1);
            }
            n4 = n3 + (n >= 0 ? 1 : -1);
        }
        for (n3 = 0; n3 < 50; ++n3) {
            if (this.bl[1][n3] == -1) continue;
            byte[] byArray = this.bl[2];
            int n7 = n3;
            byArray[n7] = (byte)(byArray[n7] - n);
            byte[] byArray2 = this.bl[3];
            int n8 = n3;
            byArray2[n8] = (byte)(byArray2[n8] - n2);
            if (this.bl[2][n3] >= 0 && this.bl[3][n3] >= 0 && this.bl[2][n3] < 11 && this.bl[3][n3] < 18) continue;
            this.bl[6][n3] = -1;
            this.bl[1][n3] = -1;
        }
    }

    private void a(short s) {
        this.af = s;
        this.aa = this.R;
        this.ab = this.S;
        this.ac = 0;
    }

    private void d(int n, int n2) {
        this.a.v = (byte)n2;
        this.a.z = n2 >= 2;
        this.a.A = n2 >= 2;
        this.a.B = n2 >= 1;
        this.a.C = n2 >= 1;
        this.a.D = n2 >= 1;
        this.a.E = n2 >= 1;
        this.a.F = (byte)(n2 < 1 ? 1 : 0);
        if (this.aD == 1) {
            int n3;
            int n4;
            if (n <= 1 && n2 >= 2) {
                for (n4 = 0; n4 < 400; ++n4) {
                    n3 = this.b.ak[n4] - this.b.aj[n4];
                    if (n3 <= 0) continue;
                    int n5 = n4;
                    this.b.ak[n5] = (byte)(this.b.ak[n5] + n3);
                    int n6 = n4;
                    this.b.ag[n6] = (byte)(this.b.ag[n6] / 2);
                    int n7 = n4;
                    this.b.ah[n7] = (byte)(this.b.ah[n7] / 2);
                }
            }
            if (n == 2 && n2 <= 1) {
                for (n4 = 0; n4 < 400; ++n4) {
                    n3 = this.b.ak[n4] - this.b.aj[n4];
                    if (n3 <= 0) continue;
                    int n8 = n4;
                    this.b.ak[n8] = (byte)(this.b.ak[n8] - n3 / 2);
                    int n9 = n4;
                    this.b.ag[n9] = (byte)(this.b.ag[n9] * 2);
                    int n10 = n4;
                    this.b.ah[n10] = (byte)(this.b.ah[n10] * 2);
                }
            }
        }
        if (n2 == 0) {
            this.b.g = (byte)15;
        }
        if (n2 >= 1) {
            this.b.g = (byte)16;
            if (this.aD == 1) {
                this.b.f = (byte)Math.min(this.b.f, this.b.d - 16);
            }
        }
    }

    final void a(boolean bl) {
        this.bs = true;
        if (this.O != -1) {
            this.ah = 0;
            this.T();
        }
        this.bu = 0;
        this.bv = -(this.b.f + this.b.g == this.b.d ? (20 - (this.a.z ? 320 : 290) % 20) % 20 : 0) + (this.a.z ? 0 : 15);
        this.ah = 1;
        this.ag[this.ah].drawImage(this.a.t[0], this.bu * 1, this.bv * 1, 0);
        if (!bl) {
            this.ah = 0;
            this.ag[this.ah].drawImage(this.a.t[1], 0, 0, 0);
        }
        this.U();
        this.W();
        this.bs = false;
        this.bv = 0;
        this.bu = 0;
        this.a(133, 0, 0, 1, 0);
        this.a(134, 0, 320, 1, 0);
        if (!bl) {
            this.a(2103, 0, 0);
        }
        this.a(144, 0, 320, 1, 0);
        if (this.am >= 0 && bl) {
            this.o(this.am, 120, 160, this.ak, -1);
            return;
        }
        if (this.ai >= 0 && bl) {
            this.a((int)this.ai, this.ai != 145 ? 120 : this.aP, this.ai != 145 ? 160 : this.aQ, 1, 0);
        }
    }

    private void T() {
        int n;
        int n2;
        if (this.O != 4) {
            this.ag[1].drawImage(this.a.t[0], this.K[this.L[12] + this.O * 2] * 30 * 1, this.K[this.L[12] + this.O * 2 + 1] * 20 * 1, 0);
            this.ag[0].drawImage(this.a.t[1], 0, 0, 0);
        }
        int n3 = this.O == 1 ? this.b.e + 8 - 2 : this.b.e - 1;
        int n4 = this.O == 0 ? this.b.e + 1 : this.b.e + 8 + 1;
        int n5 = this.O == 3 ? this.b.f + this.b.g - 2 : this.b.f - 1;
        int n6 = this.O == 2 ? this.b.f + 1 : this.b.f + this.b.g + 1;
        for (n2 = n5; n2 < n6; ++n2) {
            if (n2 < 0 || n2 >= this.b.d) continue;
            for (n = n3; n < n4; ++n) {
                if (n < 0 || n >= this.b.c) continue;
                this.a(this.aZ[this.aX[n2][n] & 0xFF], (n - this.b.e) * 30, (n2 - this.b.f) * 20);
            }
        }
        for (n2 = n5 - 1; n2 < n6 + 1; ++n2) {
            if (n2 < 0 || n2 >= this.b.d) continue;
            for (n = n3 - 1; n < n4 + 1; ++n) {
                if (n < 0 || n >= this.b.c) continue;
                byte by = this.bb[n2][n];
                while (by >= 0) {
                    this.a(this.b.K[this.bd[5][by]] + this.bd[6][by], (n - this.b.e) * 30 + this.bd[2][by] - 90, (n2 - this.b.f) * 20 + this.bd[3][by] - 60);
                    by = this.bc[by];
                }
            }
        }
        for (n2 = this.b.f - 4; n2 < this.b.f + this.b.g + 2; ++n2) {
            if (n2 < 0 || n2 >= this.b.d) continue;
            for (n = this.b.e - 4; n < this.b.e + 8 + 1; ++n) {
                if (n < 0 || n >= this.b.c) continue;
                this.b(n, n2, 0);
            }
        }
        this.O = (byte)-1;
    }

    private void U() {
        int n;
        int n2;
        for (n2 = this.b.f - 4; n2 < this.b.f + this.b.g + 2; ++n2) {
            if (n2 < 0 || n2 >= this.b.d) continue;
            for (n = this.b.e - 4; n < this.b.e + 8 + 1; ++n) {
                if (n < 0 || n >= this.b.c) continue;
                int n3 = 0;
                if (n >= this.b.e - 1 && n2 >= this.b.f - 1 && n < this.b.e + 8 + 1 && n2 < this.b.f + this.b.g + 1) {
                    int n4 = this.a.F < 2 && (this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 2 : (n3 = this.a.F < 2 && (this.a.N[1][n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 1 : 0);
                }
                if (this.aY[n2][n] >= 1 && this.aY[n2][n] <= 100) {
                    if (n >= this.b.e - 1 && n2 >= this.b.f - 1 && n < this.b.e + 8 + 1 && n2 < this.b.f + this.b.g + 1 && (this.a.F >= 3 || n3 == 0)) {
                        this.d(this.aY[n2][n], (n - this.b.e) * 30, (n2 - this.b.f) * 20);
                    }
                } else {
                    this.b(n, n2, 1);
                }
                if ((this.a.F >= 3 || n3 < 2) && n >= this.b.e - 3 && n2 >= this.b.f - 2 && n < this.b.e + 8 && n2 < this.b.f + this.b.g) {
                    byte by = this.bm[n2 - this.b.f + 2][n - this.b.e + 3];
                    while (by >= 0) {
                        this.o(this.bl[0][by], (n - this.b.e) * 30 + this.bl[4][by], (n2 - this.b.f) * 20 + this.bl[5][by], this.bl[1][by], -1);
                        by = this.bl[6][by];
                    }
                }
                if (n < this.b.e - 1 || n2 < this.b.f - 1 || n >= this.b.e + 8 + 1 || n2 >= this.b.f + this.b.g + 1) continue;
                if ((this.a.F >= 3 || n3 == 0) && n >= this.b.e - 1 && n2 >= this.b.f - 1 && n <= this.b.e + 8 && n2 <= this.b.f + this.b.g) {
                    this.e(n - this.b.e, n2 - this.b.f);
                }
                if (this.ai == 135 && this.be[6161 + -this.U] == n && this.be[6262 + -this.U] == n2) {
                    this.a(1830, (n - this.b.e) * 30 - 90, (n2 - this.b.f) * 20 - 60);
                }
                if (this.a.F >= 2 || n3 != 1) continue;
                this.a(1852 + this.a.F, (n - this.b.e) * 30 - 90, (n2 - this.b.f) * 20 - 60);
            }
        }
        if (this.ad >= 0) {
            this.ag[this.ah].setColor(65280);
            for (n2 = this.a.af * 50 + 1; n2 <= (this.a.af + 1) * 50; ++n2) {
                if ((this.be[5454 + n2] + 1 & 0xFF) <= 1 || (this.be[6060 + n2] & 1) != 0 || this.K[this.L[94] + this.be[5656 + n2]] % 3 != 0) continue;
                for (n = 0; n < 20; ++n) {
                    e.d(this.ag[this.ah], 15 + this.bu + (this.be[5252 + n2] - this.b.e) * 30 + this.M[this.N[8] + n * 2] * this.bG / 20, 10 + this.bv + (this.be[5353 + n2] - this.b.f) * 20 + this.M[this.N[8] + n * 2 + 1] * this.bG / 20, 15 + this.bu + (this.be[5252 + n2] - this.b.e) * 30 + this.M[this.N[8] + n * 2 + 2] * this.bG / 20, 10 + this.bv + (this.be[5353 + n2] - this.b.f) * 20 + this.M[this.N[8] + n * 2 + 3] * this.bG / 20);
                }
            }
        }
        if (this.a.F < 3) {
            this.V();
        }
    }

    private void V() {
        int n;
        int n2;
        boolean bl = false;
        int n3 = 0;
        for (n2 = this.b.f - 1; n2 < this.b.f + this.b.g + 1; ++n2) {
            if (n2 < 0 || n2 >= this.b.d) continue;
            for (n = this.b.e - 1; n < this.b.e + 8 + 1; ++n) {
                int n4;
                if (n < 0) continue;
                if (n >= this.b.c) {
                    if (!bl) continue;
                    n4 = n - n3 + 1;
                    this.ag[this.ah].setColor(0);
                    e.a(this.ag[this.ah], 15 + this.bu + (n3 - this.b.e) * 30, 10 + this.bv + (n2 - this.b.f) * 20, n4 * 30, 20);
                    bl = false;
                    continue;
                }
                if ((this.a.F < 2 && (this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 2 : (n4 = this.a.F < 2 && (this.a.N[1][n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 1 : 0)) == 2 && !bl) {
                    bl = true;
                    n3 = n;
                }
                if (n4 >= 2 && n + 1 < this.b.e + 8 + 1 || !bl) continue;
                int n5 = n - n3 + (n4 == 2 ? 1 : 0);
                this.ag[this.ah].setColor(0);
                e.a(this.ag[this.ah], 15 + this.bu + (n3 - this.b.e) * 30, 10 + this.bv + (n2 - this.b.f) * 20, n5 * 30, 20);
                bl = false;
            }
        }
        if (this.a.F == 0) {
            for (n2 = this.b.f - 1; n2 < this.b.f + this.b.g + 1; ++n2) {
                if (n2 < 0 || n2 >= this.b.d) continue;
                for (n = this.b.e - 1; n < this.b.e + 8 + 1; ++n) {
                    if (n < 0 || n >= this.b.c || (this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) != 0 || !(n > 0 && (this.a.N[0][n - 1 >> 5][n2] >> (n - 1 & 0x1F) & 1) != 0 || n < this.b.c - 1 && (this.a.N[0][n + 1 >> 5][n2] >> (n + 1 & 0x1F) & 1) != 0 || n2 > 0 && (this.a.N[0][n >> 5][n2 - 1] >> (n & 0x1F) & 1) != 0) && (n2 >= this.b.d - 1 || (this.a.N[0][n >> 5][n2 + 1] >> (n & 0x1F) & 1) == 0)) continue;
                    this.a(1851, (n - this.b.e) * 30 - 90, (n2 - this.b.f) * 20 - 60);
                }
            }
        }
    }

    private void b(int n, int n2, int n3) {
        boolean bl;
        boolean bl2;
        boolean bl3 = -this.aY[n2][n] >= 1 && -this.aY[n2][n] <= 100;
        boolean bl4 = this.aY[n2][n] >= 1001 && this.aY[n2][n] <= 1200;
        boolean bl5 = bl2 = this.aY[n2][n] >= 128;
        int n4 = bl3 ? this.be[5656 + -this.aY[n2][n]] : (bl4 ? 15 + (this.aY[n2][n] - 1001) % 100 / 50 : (bl2 && this.aY[n2][n] - 128 >= this.ba[14] ? this.aZ[this.aY[n2][n] - 128] : -1));
        boolean bl6 = bl = n3 == 1 && (this.a.F < 2 && (this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) == 0);
        if (!(n >= this.b.e - 1 && n2 >= this.b.f - 1 && n2 < this.b.f + this.b.g + 1 || n4 >= 0 && n >= this.b.e - this.a.aG[18][n4] && n2 > this.b.f - this.a.aG[19][n4])) {
            return;
        }
        if (bl) {
            if (n4 < 0 || bl4) {
                return;
            }
            for (int j = 0; j < this.a.aG[18][n4] && bl; ++j) {
                int n5;
                int n6 = n5 = n2 > 0 ? -n3 : 0;
                while (n5 < this.a.aG[19][n4] && bl) {
                    bl = this.a.F < 2 && (this.a.N[0][n + j >> 5][n2 + n5] >> (n + j & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[n + j >> 5][n2 + n5] >> (n + j & 0x1F) & 1) == 0;
                    ++n5;
                }
            }
            if (bl) {
                return;
            }
        }
        if (bl3) {
            if (this.a.F < 2 && (this.a.N[1][n >> 5][n2] >> (n & 0x1F) & 1) != 0 || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) != 0 || this.a.F > 2) {
                if ((this.be[6060 + -this.aY[n2][n]] & 2) == 0 && (this.be[6363 + -this.aY[n2][n]] != n || this.be[6464 + -this.aY[n2][n]] != n2 || n3 != 0)) {
                    this.ah = 0;
                    this.a(n4, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30 - this.bu, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20 - this.bv, 0, -this.aY[n2][n]);
                    this.ah = (byte)n3;
                }
                int n7 = 6060 + -this.aY[n2][n];
                this.be[n7] = (byte)(this.be[n7] | 2);
            }
            if (this.be[6363 + -this.aY[n2][n]] == n && this.be[6464 + -this.aY[n2][n]] == n2 && (this.be[6060 + -this.aY[n2][n]] & 2) != 0) {
                this.b(n, n2, n3, n4);
                return;
            }
        } else {
            if (bl4) {
                this.a(this.br[this.aY[n2][n] / 1101] + (this.aY[n2][n] - 1001) % 100 / 20, (n - this.b.e) * 30, (n2 - this.b.f) * 20, n3, 0);
                return;
            }
            if (bl2) {
                if (this.aY[n2][n] - 128 < this.ba[14]) {
                    if (n3 == 1) {
                        this.a(this.aZ[this.aY[n2][n] - 128], (n - this.b.e) * 30, (n2 - this.b.f) * 20);
                        return;
                    }
                } else {
                    this.a((int)this.aZ[this.aY[n2][n] - 128], (n - this.b.e) * 30, (n2 - this.b.f) * 20, n3, 0);
                }
            }
        }
    }

    private void b(int n, int n2, int n3, int n4) {
        this.a(n4, (n - this.b.e) * 30, (n2 - this.b.f) * 20, n3, -this.aY[n2][n]);
        if (n3 == 1 && (this.be[5454 + -this.aY[n2][n]] + 1 & 0xFF) > 1) {
            int n5;
            int n6;
            int n7 = 30 + ((this.K[this.L[59] + n4] & 0xFF) - 100) / 35 * 10;
            int n8 = this.a.aG[3][1399] & 0xFF;
            if (this.U == this.aY[n2][n] && (-this.aY[n2][n] - 1) / 50 == this.a.af || (this.be[6060 + -this.aY[n2][n]] & 1) != 0) {
                this.a(1863 + ((this.K[this.L[59] + n4] & 0xFF) - 100) / 35, (n - this.b.e) * 30 + this.a.aG[18][n4] * 15 - 90, (n2 - this.b.f) * 20 - 60);
                this.aq = (this.be[6060 + -this.aY[n2][n]] & 1) == 0 ? 1399 - ((this.be[5454 + -this.aY[n2][n]] & 0xFF) - 1) * 3 / (this.K[this.L[59] + n4] & 0xFF) : 1401;
                n6 = n7 * (this.be[5454 + -this.aY[n2][n]] & 0xFF) / (this.K[this.L[59] + n4] & 0xFF);
                this.ap = n8;
                for (n5 = 0; n5 < n6 / n8; ++n5) {
                    this.e(this.aq, this.an + n5 * this.ap, this.ao);
                }
                this.ap = n6 % n8;
                this.e(this.aq, this.an + n5 * n8, this.ao);
            }
            if (this.be[6868 + -this.aY[n2][n]] >= 0 && (-this.aY[n2][n] - 1) / 50 == this.a.af && (this.K[this.L[94] + n4] > 0 || n4 == 4 || n4 == 12)) {
                n6 = n4 == 4 ? 0 : this.b.az[this.K[this.L[95 + this.K[this.L[94] + n4] * 2] + this.K[this.L[96 + this.K[this.L[94] + n4] * 2] + this.at[this.K[this.L[94] + n4]]] + this.be[6868 + -this.aY[n2][n]]]];
                this.a(1863 + ((this.K[this.L[59] + n4] & 0xFF) - 100) / 35, (n - this.b.e) * 30 + this.a.aG[18][n4] * 15 - 90, (n2 - this.b.f) * 20 - 60 + 5);
                int n9 = n7 * this.be[6565 + -this.aY[n2][n]] / (n4 == 4 ? this.be[6767 + -this.aY[n2][n]] : this.K[this.L[42] + n6] * this.b.av[this.K[this.L[94] + n4]] / 10);
                this.ap = n8;
                for (n5 = 0; n5 < n9 / n8; ++n5) {
                    this.e(1400, this.an + n5 * this.ap, this.ao);
                }
                this.ap = n9 % n8;
                this.e(1400, this.an + n5 * n8, this.ao);
            }
            if (this.be[7171 + -this.aY[n2][n]] == 0) {
                this.o(269, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30 + (this.a.aG[18][n4] - 1) * 15, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20 + (this.a.aG[19][n4] - 1) * 10, this.a.ah + -this.aY[n2][n], -1);
            }
            if (this.U == this.aY[n2][n] && this.X >= 0) {
                if (this.T >= 0) {
                    this.o(this.X, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20, this.T, -1);
                    this.o(this.X + 1, (this.be[6363 + -this.aY[n2][n]] + this.a.aG[18][n4] - 1 - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20, this.T, -1);
                    this.o(this.X + 2, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] + this.a.aG[19][n4] - 1 - this.b.f) * 20, this.T, -1);
                    this.o(this.X + 3, (this.be[6363 + -this.aY[n2][n]] + this.a.aG[18][n4] - 1 - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] + this.a.aG[19][n4] - 1 - this.b.f) * 20, this.T, -1);
                    return;
                }
                this.a(this.X, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20);
                this.a(this.X + 1, (this.be[6363 + -this.aY[n2][n]] + this.a.aG[18][n4] - 1 - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] - this.b.f) * 20);
                this.a(this.X + 2, (this.be[6363 + -this.aY[n2][n]] - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] + this.a.aG[19][n4] - 1 - this.b.f) * 20);
                this.a(this.X + 3, (this.be[6363 + -this.aY[n2][n]] + this.a.aG[18][n4] - 1 - this.b.e) * 30, (this.be[6464 + -this.aY[n2][n]] + this.a.aG[19][n4] - 1 - this.b.f) * 20);
            }
        }
    }

    private void W() {
        int n;
        int n2;
        if (this.af >= 0) {
            this.o(this.af, (this.aa - this.b.e) * 30, (this.ab - this.b.f) * 20, this.ac, -1);
        }
        if (this.a.z) {
            if (this.ad >= 0) {
                for (n2 = this.Q; n2 < this.Q + this.a.aG[19][this.ad]; ++n2) {
                    for (n = this.P; n < this.P + this.a.aG[18][this.ad]; ++n) {
                        this.a(this.aY[n2][n] != 0 || !this.ae || this.a.F < 2 && ((this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) == 0 || (this.a.N[1][n >> 5][n2] >> (n & 0x1F) & 1) == 0) || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 2015 : 2014, (n - this.b.e) * 30 - this.Y, (n2 - this.b.f) * 20 - this.Z);
                    }
                }
                this.a(1989, (this.P - this.b.e) * 30 - this.Y, (this.Q - this.b.f) * 20 - this.Z);
                this.a(1990, (this.P + this.a.aG[18][this.ad] - 1 - this.b.e) * 30 - this.Y, (this.Q - this.b.f) * 20 - this.Z);
                this.a(1991, (this.P - this.b.e) * 30 - this.Y, (this.Q + this.a.aG[19][this.ad] - 1 - this.b.f) * 20 - this.Z);
                this.a(1992, (this.P + this.a.aG[18][this.ad] - 1 - this.b.e) * 30 - this.Y, (this.Q + this.a.aG[19][this.ad] - 1 - this.b.f) * 20 - this.Z);
                this.c.a((this.P - this.b.e) * 30 - this.Y + 2, (this.Q - 1 - this.b.f) * 20 - this.Z + 9, 0, "" + this.M[this.N[6] + this.ad] + "^", 0);
                this.c.a(this.ag[this.ah]);
            } else {
                this.o(this.W, (this.P - this.b.e) * 30 - this.Y, (this.Q - this.b.f) * 20 - this.Z, this.a.ah, -1);
                if (this.bf[0][50] > 0) {
                    this.c.a((this.P + 1 - this.b.e) * 30 - this.Y - 7, (this.Q + 1 - this.b.f) * 20 - this.Z + 4, 0, "" + this.bf[0][50], 0);
                    this.c.a(this.ag[this.ah]);
                }
            }
            this.Z = 0;
            this.Y = 0;
        } else if (this.ad >= 0) {
            for (n2 = this.Q; n2 < this.Q + this.a.aG[19][this.ad]; ++n2) {
                for (n = this.P; n < this.P + this.a.aG[18][this.ad]; ++n) {
                    this.a(this.aY[n2][n] != 0 || !this.ae || this.a.F < 2 && ((this.a.N[0][n >> 5][n2] >> (n & 0x1F) & 1) == 0 || (this.a.N[1][n >> 5][n2] >> (n & 0x1F) & 1) == 0) || this.a.F == 2 && (this.a.O[n >> 5][n2] >> (n & 0x1F) & 1) == 0 ? 2015 : 2014, (n - this.b.e) * 30, (n2 - this.b.f) * 20);
                }
            }
            this.a(1989, (this.P - this.b.e) * 30, (this.Q - this.b.f) * 20);
            this.a(1990, (this.P + this.a.aG[18][this.ad] - 1 - this.b.e) * 30, (this.Q - this.b.f) * 20);
            this.a(1991, (this.P - this.b.e) * 30, (this.Q + this.a.aG[19][this.ad] - 1 - this.b.f) * 20);
            this.a(1992, (this.P + this.a.aG[18][this.ad] - 1 - this.b.e) * 30, (this.Q + this.a.aG[19][this.ad] - 1 - this.b.f) * 20);
            this.c.a((this.P - this.b.e) * 30 + 2, (this.Q - 1 - this.b.f) * 20 + 9, 0, "" + this.M[this.N[6] + this.ad] + "^", 0);
            this.c.a(this.ag[this.ah]);
        } else {
            this.o(this.W, (this.P - this.b.e) * 30, (this.Q - this.b.f) * 20, this.a.ah, -1);
            if (this.bf[0][50] > 0) {
                this.c.a((this.P + 1 - this.b.e) * 30 - 7, (this.Q + 1 - this.b.f) * 20 + 4, 0, "" + this.bf[0][50], 0);
                this.c.a(this.ag[this.ah]);
            }
        }
        if (this.bg >= 0) {
            int n3;
            n2 = Math.max(this.b.e - 1, Math.min(this.P, this.bg));
            n = Math.min(this.b.e + 8, Math.max(this.P, this.bg));
            int n4 = Math.max(this.b.f - 1, Math.min(this.Q, this.bh));
            int n5 = Math.min(this.b.f + this.b.g, Math.max(this.Q, this.bh));
            if (this.a.E) {
                for (n3 = n2; n3 <= n; ++n3) {
                    for (int j = n4; j <= n5; ++j) {
                        this.a(2013, (n3 - this.b.e) * 30, (j - this.b.f) * 20);
                    }
                }
            }
            for (n3 = n2; n3 <= n; ++n3) {
                this.a(2009, (n3 - this.b.e) * 30, (Math.min(this.Q, this.bh) - this.b.f) * 20);
                this.a(2010, (n3 - this.b.e) * 30, (Math.max(this.Q, this.bh) - this.b.f) * 20);
            }
            for (n3 = n4; n3 <= n5; ++n3) {
                this.a(2011, (Math.min(this.P, this.bg) - this.b.e) * 30, (n3 - this.b.f) * 20);
                this.a(2012, (Math.max(this.P, this.bg) - this.b.e) * 30, (n3 - this.b.f) * 20);
            }
            this.a(1985, (Math.min(this.P, this.bg) - this.b.e) * 30, (Math.min(this.Q, this.bh) - this.b.f) * 20);
            this.a(1986, (Math.max(this.P, this.bg) - this.b.e) * 30, (Math.min(this.Q, this.bh) - this.b.f) * 20);
            this.a(1987, (Math.min(this.P, this.bg) - this.b.e) * 30, (Math.max(this.Q, this.bh) - this.b.f) * 20);
            this.a(1988, (Math.max(this.P, this.bg) - this.b.e) * 30, (Math.max(this.Q, this.bh) - this.b.f) * 20);
            this.c.a((this.P + 1 - this.b.e) * 30 - 7, (this.Q + 1 - this.b.f) * 20 + 4, 0, "" + this.bi, -1);
            this.c.a(this.ag[this.ah]);
        }
    }

    private void e(int n, int n2) {
        short s = this.b.y[n2 + 1][n + 1];
        while (s >= 0) {
            int n3 = n * 30 + this.b.ab[s] + 15 - 90;
            int n4 = n2 * 20 + this.b.ac[s] - this.b.al[s] * (this.b.ak[s] + 1 - this.b.aj[s]) / (this.b.ak[s] + 1) + 10 - 60 - 10;
            switch (this.K[this.L[48] + this.b.am[s]]) {
                case 0: {
                    this.a(1277 + this.K[this.L[49] + this.b.am[s]] * 32 + this.b.ai[s], n3, n4);
                    break;
                }
                case 1: {
                    this.a(1341 + this.K[this.L[49] + this.b.am[s]] * 32 + this.b.ai[s], n3, n4);
                    break;
                }
                case 2: {
                    int n5;
                    int n6;
                    if ((0 & 1 << this.b.am[s]) != 0) {
                        n4 -= this.K[this.L[50] + 15 - this.b.ak[s] + this.b.aj[s] * 2] - this.K[this.L[50] + 15 - this.b.ak[s]];
                    }
                    if (this.b.an[1][0][s] >= 0) {
                        this.a(1405 + this.K[this.L[49] + this.b.am[s]] * 16 + this.b.ai[s], n3, n4);
                    }
                    int n7 = n3;
                    int n8 = n4;
                    if (this.K[this.L[49] + this.b.am[s]] == 0) {
                        // empty if block
                    }
                    int n9 = n6 = 4 / (this.a.z ? 1 : 2);
                    int n10 = 0;
                    for (n5 = 0; n5 < 4 && (this.b.an[0][n5][s] != 0 || this.b.an[1][n5][s] != 0); ++n5) {
                        while (n9 < 7 && n10 < 7) {
                            this.bo[0][n10] = (short)(n7 + this.b.an[0][n5][s] * n9 / 7);
                            this.bo[1][n10] = (short)(n8 + this.b.an[1][n5][s] * n9 / 7);
                            n9 += n6;
                            ++n10;
                        }
                        n9 -= 7;
                        n7 += this.b.an[0][n5][s];
                        n8 += this.b.an[1][n5][s];
                    }
                    int n11 = n5 = this.b.an[1][0][s] >= 0 ? 0 : n10 - 1;
                    while (this.b.an[1][0][s] >= 0 && n5 < n10 || this.b.an[1][0][s] < 0 && n5 >= 0) {
                        this.a(1440 + this.K[this.L[49] + this.b.am[s]] * 7 + n5, (int)this.bo[0][n5], (int)this.bo[1][n5]);
                        n11 = n5 + (this.b.an[1][0][s] >= 0 ? 1 : -1);
                    }
                    if (this.b.an[1][0][s] >= 0) break;
                    this.a(1405 + this.K[this.L[49] + this.b.am[s]] * 16 + this.b.ai[s], n3, n4);
                    break;
                }
                case 3: {
                    this.o(59, n * 30 + this.b.ab[s], n2 * 20 + this.b.ac[s], this.b.aj[s] - 1, s);
                }
            }
            s = this.b.x[s];
        }
    }

    private void b(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 0: {
                if (n2 == 0) {
                    if (this.as[4] >= 0) {
                        this.o(n3, n4, n5, this.as[4], -1);
                        return;
                    }
                } else if (n2 == 1) {
                    if (this.as[6] >= 0) {
                        this.o(n3, n4, n5, this.as[6], -1);
                        return;
                    }
                } else {
                    this.c.a(n4, n5, 0, "" + this.a.Z[this.a.af][0], -1);
                }
                return;
            }
            case 1: {
                if (n2 == 0) {
                    if (this.a.Z[this.a.af][2] > this.a.Z[this.a.af][3]) {
                        this.a(n3, n4, n5);
                        return;
                    }
                } else if (n2 == 1) {
                    if (this.as[8] >= 0) {
                        this.o(n3, n4, n5, this.as[8], -1);
                        return;
                    }
                } else {
                    this.c.a(n4, n5, 0, "" + this.a.Z[this.a.af][2] + "/" + this.a.Z[this.a.af][3], -1);
                }
                return;
            }
            case 2: {
                if (n2 == 0) {
                    if (this.as[5] >= 0) {
                        this.o(n3, n4, n5, this.as[5], -1);
                        return;
                    }
                } else if (n2 == 1) {
                    if (this.as[7] >= 0) {
                        this.o(n3, n4, n5, this.as[7], -1);
                        return;
                    }
                } else {
                    this.c.a(n4, n5, 0, "" + this.a.Z[this.a.af][4], this.as[5] >= 0 && this.as[5] <= 1 ? 0 : -1);
                }
                return;
            }
            case 3: {
                if (n2 == 0) {
                    this.bY = n4;
                    this.bZ = n5;
                    return;
                }
                if (n2 == 2) {
                    if (this.as[9] < 0) break;
                    this.o(n3, n4, n5, this.as[9], -1);
                    return;
                }
                int n6 = this.b.e + 4 - this.bY;
                int n7 = this.b.f + this.b.g / 2 - this.bZ;
                if (this.a.z) {
                    e.c(this.ag[this.ah], 15 + this.bu - this.a.r, 10 + this.bv - this.a.s, n4, n5);
                } else {
                    e.c(this.ag[this.ah], 15 + this.bu, 10 + this.bv, n4, n5);
                }
                for (int j = 0; j < this.bZ * 2; ++j) {
                    if (n7 + j < 0 || n7 + j >= this.b.d) continue;
                    for (int k = 0; k < this.bY * 2; ++k) {
                        if (n6 + k < 0 || n6 + k >= this.b.c || this.a.F < 2 && (this.a.N[0][n6 + k >> 5][n7 + j] >> (n6 + k & 0x1F) & 1) == 0 || this.a.F == 2 && (this.a.O[n6 + k >> 5][n7 + j] >> (n6 + k & 0x1F) & 1) == 0) continue;
                        short s = this.aY[n7 + j][n6 + k];
                        if (s >= 1 && s <= 100) {
                            if (this.a.F < 2 && (this.a.N[1][n6 + k >> 5][n7 + j] >> (n6 + k & 0x1F) & 1) == 0) continue;
                            this.a(2017 + this.K[this.L[57] + this.be[2323 + s]] + (s - 1) / 50 * 4, k - 90, j - 60);
                            if (this.be[5151 + s] < 0 || this.be[5151 + s] > this.a.aH[6][284] - this.a.aH[5][284]) continue;
                            this.o(284, k, j, this.be[5151 + s], -1);
                            continue;
                        }
                        if (-s < 1 || -s > 100 || (this.be[6060 + -s] >> 1 & 1) == 0 || this.be[5252 + -s] != n6 + k || this.be[5353 + -s] != n7 + j) continue;
                        this.a(2017 + (-s - 1) / 50 * 4, k - 90, j - 60);
                    }
                }
                e.c(this.ag[this.ah], 0, 0, 500, 500);
                return;
            }
            case 4: {
                this.a(n3, n4, n5);
                return;
            }
            case 5: {
                this.a(n3 + (this.a.D ? 0 : 1), n4, n5);
            }
        }
    }

    private void c(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 6: {
                this.a(n3 + (this.a.D ? 0 : 1), n4, n5);
                return;
            }
            case 15: {
                return;
            }
        }
        if (this.a.aa == 2) {
            if (n > 2 && n < 5 && n2 > 1) {
                this.c.a(n4, n5, n2 == 2 ? 1 : 0, n2 == 2 ? (n == 3 ? "-" : "+") : "" + this.K[this.L[66] + n - 3], n2 == 2 ? -1 : 1);
                return;
            }
        } else {
            if (n2 == 1 && this.as[0 + n - 2] >= 0) {
                this.o(n3, n4, n5, this.as[0 + n - 2], -1);
            }
            if (n - 1 == this.bj) {
                if (n2 == 0) {
                    this.a(n3, n4, n5);
                    return;
                }
                if (n2 > 1) {
                    this.c.a(n4, n5, n2 == 2 ? 1 : 0, "" + (n2 == 2 ? this.bf[n - 1][50] : this.K[this.L[66] + n - 2]), n2 == 2 ? -1 : 2);
                    return;
                }
            } else if (n2 > 1) {
                this.c.a(n4, n5, n2 == 2 ? 1 : 0, "" + (n2 == 2 ? this.bf[n - 1][50] : this.K[this.L[66] + n - 2]), n2 == 2 ? -1 : 1);
            }
        }
    }

    private void d(int n, int n2, int n3, int n4, int n5) {
        byte by = this.K[this.L[95 + this.au * 2] + this.K[this.L[96 + this.au * 2] + this.at[this.au]] + this.aw];
        byte by2 = this.b.az[by];
        switch (n) {
            case 0: {
                if (this.aw > 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[10] >= 0) {
                        this.o(n3, n4, n5, this.as[10], -1);
                    }
                }
                return;
            }
            case 1: {
                if (this.aw < this.ax - 1) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[11] >= 0) {
                        this.o(n3, n4, n5, this.as[11], -1);
                    }
                }
                return;
            }
            case 2: {
                if (this.aL[this.aw] < 50) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[12] >= 0) {
                        this.o(n3, n4, n5, this.as[12], -1);
                    }
                }
                return;
            }
            case 3: {
                if (this.aL[this.aw] > 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[13] >= 0) {
                        this.o(n3, n4, n5, this.as[13], -1);
                    }
                }
                return;
            }
            case 4: {
                this.c.a(n4, n5, 1, 49 + by);
                return;
            }
            case 5: {
                this.a(n3 + this.bp[this.K[this.L[95 + this.au * 2] + this.K[this.L[96 + this.au * 2] + this.at[this.au]] + this.aw]], n4, n5);
                return;
            }
            case 6: {
                this.c.a(n4, n5, 1, "" + this.aL[this.aw], -1);
                return;
            }
            case 7: {
                this.c.a(n4, n5, 1, "" + this.bk[4][by2], -1);
                return;
            }
            case 8: {
                this.c.a(n4, n5, 1, "" + this.bk[2][by2], -1);
                return;
            }
            case 9: {
                this.c.a(n4, n5, 1, "" + (10 - this.bk[0][by2]), -1);
                return;
            }
            case 10: {
                this.c.a(n4, n5, 1, "" + this.M[this.N[5] + by2] * this.b.ax[0] / 10, -1);
                return;
            }
            case 11: {
                if (this.aw == this.be[6868 + -this.U]) {
                    int n6;
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    int n7 = this.K[this.L[42] + by2] * this.b.av[this.K[this.L[94] + this.be[5656 + -this.U]]] / 10;
                    int n8 = 52 * this.be[6565 + -this.U] / n7;
                    for (n6 = 0; n6 < n8 / (this.a.aG[3][1402] & 0xFF); ++n6) {
                        this.ap = this.a.aG[3][1402] & 0xFF;
                        this.e(n3, n4 + n6 * this.ap, n5);
                    }
                    this.ap = n8 % (this.a.aG[3][1402] & 0xFF);
                    this.e(n3, n4 + n6 * (this.a.aG[3][1402] & 0xFF), n5);
                }
                return;
            }
        }
    }

    private void e(int n, int n2, int n3, int n4, int n5) {
        byte by = this.K[this.L[95 + this.au * 2] + this.K[this.L[96 + this.au * 2] + this.at[this.au]] + this.aw];
        byte by2 = this.K[this.L[93] + by];
        switch (n) {
            case 0: {
                if (this.aw > 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[10] >= 0) {
                        this.o(n3, n4, n5, this.as[10], -1);
                    }
                }
                return;
            }
            case 1: {
                if (this.aw < this.ax - 1) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[11] >= 0) {
                        this.o(n3, n4, n5, this.as[11], -1);
                    }
                }
                return;
            }
            case 2: {
                this.c.a(n4, n5, 1, 63 + by);
                return;
            }
            case 3: {
                this.a(n3 + this.bq[by], n4, n5);
                return;
            }
            case 4: {
                this.c.a(n4, n5, 1, "" + this.M[this.N[6] + by2], -1);
                return;
            }
            case 5: {
                this.c.a(n4, n5, 1, "" + this.K[this.L[61] + by2], -1);
                return;
            }
        }
    }

    private void f(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 0: {
                if (this.be[6868 + -this.U] < 0 && this.a(this.aw, -1) >= 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[10] >= 0) {
                        this.o(n3, n4, n5, this.as[10], -1);
                    }
                }
                return;
            }
            case 1: {
                if (this.be[6868 + -this.U] < 0 && this.a(this.aw, 1) >= 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    if (this.as[11] >= 0) {
                        this.o(n3, n4, n5, this.as[11], -1);
                    }
                }
                return;
            }
            case 2: {
                if (this.aR) {
                    if (n2 == 0) {
                        this.aS = n4;
                        this.aT = n5;
                    } else {
                        this.aU = n4 - this.aS;
                        this.aV = n5 - this.aT;
                        this.c.a(this.aS, this.aT, this.aU, this.aV, 1, 61 + this.aw, 1);
                        this.aR = false;
                    }
                }
                if (n2 == 1) {
                    this.c.b(this.ag[this.ah]);
                }
                return;
            }
            case 3: {
                if (n2 == 0) {
                    this.a(n3 + this.aw, n4, n5);
                    return;
                }
                if ((this.b.aD & 1L << this.aw) == 0L) {
                    this.a(n3, n4, n5);
                    return;
                }
                if ((this.b.aC & 1L << this.aw) != 0L && this.be[6868 + -this.U] < 0) {
                    this.a(n3 + 1, n4, n5);
                }
                return;
            }
            case 4: {
                this.c.a(n4, n5, 1, "" + this.M[this.N[7] + this.aw], -1);
                return;
            }
            case 5: {
                if (this.be[6868 + -this.U] >= 0) {
                    if (n2 == 0) {
                        this.a(n3, n4, n5);
                        return;
                    }
                    this.ap = 34 * this.be[6565 + -this.U] / this.be[6767 + -this.U];
                    this.e(n3, n4, n5);
                }
                return;
            }
        }
    }

    private void c(int n, int n2, int n3, int n4) {
        switch (n) {
            case 0: {
                if (System.currentTimeMillis() - this.bR > 1000L) {
                    this.bR = 0L;
                    this.bP = (byte)-1;
                }
                this.c.a(n3, n4, 1, 47);
                return;
            }
            case 1: {
                this.c.a(n3, n4 + 2, 1, this.bN, this.bO, -1);
                if ((System.currentTimeMillis() / 500L & 1L) == 0L) {
                    this.e(n2, this.bS, n4);
                }
                return;
            }
        }
    }

    final void a(MessageConnection messageConnection) {
        this.ca = (TextMessage)messageConnection.newMessage("text");
        this.ca.setPayloadText(this.a.c());
    }

    private void g(int n, int n2, int n3, int n4, int n5) {
        int n6;
        block26: {
            int n7;
            block25: {
                block24: {
                    n6 = -1;
                    if (this.aM != 17 && this.aW >= 12) break block24;
                    n7 = 0 + this.K[this.L[82] + this.aM];
                    break block25;
                }
                if (this.aW >= 101 || this.aW >= 22 && this.aW < 61) break block26;
                n7 = this.aW < 85 ? this.K[this.L[82] + this.aW - 12 + 19] : (this.aW < 94 ? 63 + this.aW - 85 + (this.aW - 85 == 8 ? 7 : 0) : (this.aW < 101 ? 49 + this.aW - 94 : -1));
            }
            n6 = n7;
        }
        switch (n) {
            case 0: {
                if (n6 >= 0) {
                    switch (n2) {
                        case 0: {
                            this.c.a(n4, n5, 1, n6);
                            return;
                        }
                        case 1: {
                            this.a(n3, n4, n5);
                        }
                    }
                }
                return;
            }
            case 1: {
                if ((n6 >= 0 && n2 == 1 || n6 < 0 && n2 == 0) && this.aR) {
                    this.aS = n4;
                    this.aT = n5;
                }
                return;
            }
            case 2: {
                if (this.aR) {
                    this.aU = n4 - this.aS;
                    this.aV = n5 - this.aT;
                    this.c.a(this.aS, this.aT, this.aU, this.aV, this.aM != 17 && this.aM != 15 ? 1 : 2, this.aW, this.aM == 17 ? 0 : (this.aW >= 12 && this.aW < 61 && this.aM != 30 && this.aM != 31 || this.aW == 125 ? 3 : 1));
                    this.aR = false;
                }
                this.c.b(this.ag[this.ah]);
                return;
            }
            case 3: {
                if (!this.c.Y) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[13] >= 0) {
                        this.o(n3, n4, n5, this.as[13], -1);
                    }
                }
                return;
            }
            case 4: {
                if (!this.c.X) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[12] >= 0) {
                        this.o(n3, n4, n5, this.as[12], -1);
                    }
                }
                return;
            }
            case 5: {
                if (this.aM != 30 && this.aM != 31) break;
                this.a(n3 + this.r, n4, n5);
            }
        }
    }

    private void h(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 0: {
                if (this.K[this.L[82] + this.aM] >= 0) {
                    switch (n2) {
                        case 0: {
                            this.c.a(n4, n5, 1, 0 + this.K[this.L[82] + this.aM]);
                            return;
                        }
                        case 1: {
                            this.a(n3, n4, n5);
                        }
                    }
                }
                return;
            }
            case 1: {
                if (this.aN && (this.K[this.L[82] + this.aM] >= 0 && n2 == 1 || this.K[this.L[82] + this.aM] < 0 && n2 == 0)) {
                    this.aT = n5;
                }
                return;
            }
            case 2: {
                int n6;
                if (this.aN) {
                    this.aV = n5 - this.aT;
                    if (this.aM == 7) {
                        this.ax = Math.min(this.l, this.K[this.L[132] + this.r]) + 1;
                        for (n6 = 0; n6 < 100; ++n6) {
                            if (this.v[n6] < 0) continue;
                            ++this.ax;
                        }
                    } else if (this.aM == 57) {
                        this.ax = 0;
                        for (n6 = 0; n6 < 100; ++n6) {
                            if (this.v[n6] < 0) continue;
                            ++this.ax;
                        }
                    } else if (this.aM == 59) {
                        this.ax = 0;
                        for (n6 = 0; n6 < 5; ++n6) {
                            if (this.a.au[n6] <= 0) continue;
                            ++this.ax;
                        }
                    } else {
                        this.ax = this.aM == 48 ? this.a.as.length : this.K[this.L[81] + this.aM + 1] - this.K[this.L[81] + this.aM];
                    }
                    this.az = this.ax * 12 - 5;
                    if (this.az > this.aV) {
                        this.az = this.aT + 2;
                        this.aB = this.aV / 12;
                    } else {
                        this.az = this.aT + (this.aV - this.az) / 2 + 2;
                        this.aB = this.ax;
                    }
                    if (this.aw >= this.ax) {
                        this.aw = 0;
                    }
                    this.aN = false;
                }
                n6 = 4;
                int n7 = 0;
                for (int j = 0; j < this.aB; ++j) {
                    if (this.aM == 59 && this.a.au[j + n7] <= 0) {
                        n7 = (byte)(n7 + 1);
                        --j;
                        continue;
                    }
                    if (this.aw == j + this.aA || this.aw == j + this.aA - 1) {
                        n6 = (byte)(n6 - 2);
                    }
                    if (this.aM == 48) {
                        this.c.a(120, this.az + 12 * j - n6 - (this.aG != 0 && (this.aw == j + this.aA || this.aw + this.aG == j + this.aA) ? this.aG : 0), 1, this.a.as[j + this.aA], -1);
                    } else if (this.aM == 59) {
                        this.c.a(120, this.az + 12 * j - n6 - (this.aG != 0 && (this.aw == j + this.aA || this.aw + this.aG == j + this.aA) ? this.aG : 0), 1, "" + this.a.at[2][j + this.aA + n7] + " - " + this.a.at[3][j + this.aA + n7], -1);
                    } else if (this.aM == 7 && j + this.aA > Math.min(this.l, this.K[this.L[132] + this.r]) || this.aM == 57) {
                        int n8;
                        int n9 = this.aM == 7 ? Math.min(this.l, this.K[this.L[132] + this.r]) : -1;
                        for (n8 = 0; n8 < 100 && (this.v[n8] < 0 || j + this.aA != ++n9); ++n8) {
                        }
                        this.c.a(120, this.az + 12 * j - n6 - (this.aG != 0 && (this.aw == j + this.aA || this.aw + this.aG == j + this.aA) ? this.aG : 0), 1, this.w[n8], -1);
                    } else {
                        this.c.a(120, this.az + 12 * j - n6 - (this.aG != 0 && (this.aw == j + this.aA || this.aw + this.aG == j + this.aA) ? this.aG : 0), 1, (this.aM == 7 ? 87 + j + this.aA : 0 + this.K[this.L[80] + this.K[this.L[81] + this.aM] + j + this.aA]) + (this.aM == 11 ? (j == 0 ? this.y : (int)this.a.v) : 0));
                    }
                    if (j + this.aA != this.aw) continue;
                    this.aC = this.aG != 0 ? (this.c.y[this.c.I] + this.aC) / 2 : this.c.y[this.c.I];
                }
                return;
            }
            case 3: {
                if (this.aA + this.aB < this.ax) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[13] >= 0) {
                        this.o(n3, n4, n5, this.as[13], -1);
                    }
                }
                return;
            }
            case 4: {
                if (this.aA > 0) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[12] >= 0) {
                        this.o(n3, n4, n5, this.as[12], -1);
                    }
                }
                return;
            }
        }
    }

    final TextMessage d() {
        this.a.d = (byte)(this.a.d + this.K[this.L[0] + 36]);
        return this.ca;
    }

    private void i(int n, int n2, int n3, int n4, int n5) {
        byte by = this.K[this.L[141] + this.K[this.L[139] + this.bH] + this.bI];
        switch (n) {
            case 0: {
                if (this.bJ == 0 && n2 == 0) {
                    this.a(n3 + by, n4, n5);
                    return;
                }
                if (this.bJ < 0 && n2 == 1) {
                    this.o(n3 + by, n4, n5, -this.bJ - 1, -1);
                    return;
                }
                if (this.bJ > 1 && n2 == 2) {
                    this.o(n3 + by, n4, n5, this.bJ - 1, -1);
                }
                return;
            }
            case 1: {
                if (this.aR) {
                    this.aS = n4;
                    this.aT = n5;
                }
                return;
            }
            case 2: {
                if (this.aR) {
                    this.aU = n4 - this.aS;
                    this.aV = n5 - this.aT;
                    this.c.a(this.aS, this.aT, this.aU, this.aV, 2, this.aW, 0);
                    this.aR = false;
                }
                this.c.b(this.ag[this.ah]);
                return;
            }
            case 3: {
                if (!this.c.Y) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[13] >= 0) {
                        this.o(n3, n4, n5, this.as[13], -1);
                    }
                }
                return;
            }
            case 4: {
                if (!this.c.X) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[12] >= 0) {
                        this.o(n3, n4, n5, this.as[12], -1);
                    }
                }
                return;
            }
            case 5: {
                this.c.a(n4, n5, 0, 97 + by);
                return;
            }
            case 6: {
                this.c.a(n4, n5, 0, 101 + by);
                return;
            }
            case 7: {
                this.c.a(n4, n5, 0, 105 + by);
                return;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private void j(int var1_1, int var2_2, int var3_3, int var4_4, int var5_5) {
        if (var1_1 == 6 && this.aM == 12 || var1_1 != 6 && this.aM != 12) {
            return;
        }
        block0 : switch (var1_1) {
            case 0: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 0, 109);
                        break block0;
                    }
                    case 1: {
                        var6_6 = this.a.ah * 100 / 1000 % 60;
                        var7_7 = this.a.ah * 100 / 60000 % 60;
                        var8_8 = this.a.ah * 100 / 3600000;
                        this.c.a(var4_4, var5_5, 2, (var8_8 < 10 ? "0" : "") + var8_8 + (var7_7 < 10 ? ":0" : ":") + var7_7 + (var6_6 < 10 ? ":0" : ":") + var6_6, -1);
                        break block0;
                    }
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: {
                        if (this.aM != 12) break;
                        this.a(var3_3, var4_4, var5_5);
                    }
                }
                return;
            }
            case 1: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 1, 110);
                        break block0;
                    }
                    case 1: {
                        this.c.a(var4_4, var5_5, 0, "" + this.a.Z[this.a.af][5], -1);
                    }
                }
                return;
            }
            case 2: {
                v0 = this.c;
                v1 = var4_4;
                v2 = var5_5;
                v3 = 2;
                v4 = new StringBuffer().append("");
                v5 = this.a.Z[this.a.af];
                v6 = 6;
                ** GOTO lbl85
            }
            case 3: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 1, 111);
                        break block0;
                    }
                    case 1: {
                        this.c.a(var4_4, var5_5, 0, "" + this.a.Z[this.a.af][7], -1);
                    }
                }
                return;
            }
            case 4: {
                v0 = this.c;
                v1 = var4_4;
                v2 = var5_5;
                v3 = 2;
                v4 = new StringBuffer().append("");
                v5 = this.a.Z[this.a.af];
                v6 = 8;
                ** GOTO lbl85
            }
            case 5: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 0, 112);
                        break block0;
                    }
                    case 1: {
                        this.c.a(var4_4, var5_5, 2, "" + this.a.Z[this.a.af][9], -1);
                    }
                }
                return;
            }
            case 6: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 1, 79 + (this.u == 0 ? this.m : 7));
                        break block0;
                    }
                    case 1: {
                        if (this.m <= 6) {
                            this.c.a(var4_4, var5_5, 1, 87 + this.m);
                            break block0;
                        }
                        this.c.a(var4_4, var5_5, 1, this.w[this.m - 6 - 1], -1);
                    }
                }
                return;
            }
            case 7: {
                switch (var2_2) {
                    case 0: {
                        this.c.a(var4_4, var5_5, 0, 113);
                        return;
                    }
                    case 1: {
                        v0 = this.c;
                        v1 = var4_4;
                        v2 = var5_5;
                        v3 = 2;
                        v4 = new StringBuffer().append("");
                        v5 = this.a.Z[this.a.af];
                        v6 = this.u == 0 ? 10 : 9;
lbl85:
                        // 3 sources

                        v0.a(v1, v2, v3, v4.append(v5[v6]).toString(), -1);
                    }
                }
            }
        }
    }

    private void k(int n, int n2, int n3, int n4, int n5) {
        block18: {
            block17: {
                if (this.aM != 62) break block17;
                if (this.aN) {
                    this.ax = this.e.length / 3;
                    try {
                        this.cc = Image.createImage((String)((this.aw < 10 ? "/r0" : "/r") + this.aw));
                    }
                    catch (Exception exception) {}
                    this.aN = false;
                }
                if (n != 1) break block18;
                switch (n2) {
                    case 0: {
                        this.c.a(n4, n5, 1, this.e[this.aw * 3], -1);
                        break block18;
                    }
                    case 1: {
                        e.a(this.ag[this.ah], this.cc, 0, 0, this.cc.getWidth() / 1, this.cc.getHeight() / 1, n4 - this.cc.getWidth() / 2 + 15, n5 - this.cc.getHeight() / 2 + 10, 0);
                        break block18;
                    }
                    case 2: 
                    case 3: {
                        this.a(n3, n4, n5);
                    }
                    default: {
                        return;
                    }
                }
            }
            if (n == 0) {
                switch (n2) {
                    case 0: {
                        this.a(n3, n4, n5);
                        return;
                    }
                    case 1: {
                        switch (this.E) {
                            case 1: 
                            case 2: 
                            case 3: {
                                this.o(294 + this.E - 1, n4, n5, this.D, -1);
                                return;
                            }
                            case 4: {
                                this.o(297 + this.m, n4, n5, this.D, -1);
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private void l(int n, int n2, int n3, int n4, int n5) {
        block0 : switch (n) {
            case 0: {
                this.c.a(n4, n5, 1, this.ci, -1);
                return;
            }
            case 1: 
            case 2: 
            case 3: {
                if (this.ax < n) {
                    return;
                }
                switch (n2) {
                    case 0: {
                        if (this.aw != this.aA + n - 1) break;
                        this.a(n3, n4, n5);
                        break block0;
                    }
                    case 1: 
                    case 2: 
                    case 3: {
                        if (n2 == 3 && this.cl[this.aA + n - 1] == 1) {
                            this.c.a(n4, n5, 2, ">", 0);
                            break block0;
                        }
                        if (n2 == 3 && this.cl[this.aA + n - 1] != 0) break;
                        this.c.a(n4, n5, n2 == 1 ? 1 : (n2 == 2 ? 0 : 2), this.cm[n2 - 1][this.aA + n - 1], -1);
                        break block0;
                    }
                    case 4: {
                        if (this.cl[this.aA + n - 1] < 2) break;
                        this.a(n3, n4, n5);
                    }
                }
                return;
            }
            case 4: {
                if (this.aA + this.aB < this.ax) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[13] >= 0) {
                        this.o(n3, n4, n5, this.as[13], -1);
                    }
                }
                return;
            }
            case 5: {
                if (this.aA > 0) {
                    if (n2 == 0) {
                        this.e(n3, n4, n5);
                        return;
                    }
                    if (this.as[12] >= 0) {
                        this.o(n3, n4, n5, this.as[12], -1);
                    }
                }
                return;
            }
        }
    }

    private void m(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 0: {
                if (this.a.aa == 0 && (this.K[this.L[90] + (this.aM >> 3)] & 1 << (this.aM & 7)) == 0 && (this.aO || n2 > 0)) {
                    return;
                }
                if (n2 == 2) {
                    if (this.as[14] >= 0) {
                        this.o(n3, n4, n5, this.as[14], -1);
                        return;
                    }
                } else {
                    this.a(n3 + (n2 == 1 && this.ai == -1 && this.a.aa == 1 ? 1 : 0), n4, n5);
                }
                return;
            }
            case 1: {
                if (this.a.aa == 0 && (this.K[this.L[91] + (this.aM >> 3)] & 1 << (this.aM & 7)) == 0 && (this.aO || n2 > 0)) {
                    return;
                }
                if (n2 == 2) {
                    if (this.as[15] >= 0) {
                        this.o(n3, n4, n5, this.as[15], -1);
                        return;
                    }
                } else {
                    this.a(n3 + (n2 == 1 && this.ad < 0 && this.bg < 0 && this.ar == 0 && this.ai == -1 && this.a.aa == 1 && this.bf[0][50] == 0 ? 1 : 0), n4, n5);
                }
                return;
            }
        }
    }

    private void n(int n, int n2, int n3, int n4, int n5) {
        switch (n) {
            case 0: {
                this.a(n3 + this.ay, n4, n5);
                return;
            }
            case 15: {
                return;
            }
        }
        if (n > this.ay + 2) {
            return;
        }
        switch (n2) {
            case 0: {
                if (n - 1 != this.aw) break;
                this.a(n3, n4, n5);
                return;
            }
            case 1: {
                this.e(n3 + (n == 3 ? this.bt : (byte)0), n4, n5);
                return;
            }
            case 2: {
                this.c.a(n4, n5, 0, "" + this.K[this.L[66] + n - 1], n - 1 == this.aw ? 2 : 1);
            }
        }
    }

    final void e() {
        if (this.O != -1) {
            this.ah = 0;
            this.X();
        }
        this.ah = 1;
        this.ag[this.ah].drawImage(this.a.t[0], 0, 0, 0);
        e.c(this.ag[this.ah], 15 + this.bu + this.by, 10 + this.bv + this.bz, this.bw, this.bx);
        this.a(2032, this.by + (this.bC - this.bA) * this.bE - 200, this.bz + (this.bD - this.bB) * this.bE - 200);
        e.c(this.ag[this.ah], 0, 0, 500, 500);
    }

    private void X() {
        int n;
        int n2;
        int n3;
        this.O = (byte)4;
        if (this.O != 4) {
            this.ag[1].drawImage(this.a.t[0], this.K[this.L[12] + this.O * 2] * 20 * 1, this.K[this.L[12] + this.O * 2 + 1] * 20 * 1, 0);
            this.ag[0].drawImage(this.a.t[1], 0, 0, 0);
        } else {
            this.a(false);
            this.O = (byte)4;
            if (this.bF) {
                this.bC = this.b.e + 4;
                this.bD = this.b.f + this.b.g / 2;
                this.bF = false;
            }
            if (this.b.c * this.bE < 200) {
                this.bw = this.b.c * this.bE;
                this.bA = 0;
            } else {
                this.bw = 200;
                this.bA = g.a(this.bC - this.bw / 2 / this.bE, 0, this.b.c - this.bw / this.bE);
            }
            if (this.b.d * this.bE < 280) {
                this.bx = this.b.d * this.bE;
                this.bB = 0;
            } else {
                this.bx = 280;
                this.bB = g.a(this.bD - this.bx / 2 / this.bE, 0, this.b.d - this.bx / this.bE);
            }
            this.by = (240 - this.bw) / 2;
            this.bz = (320 - this.bx) / 2;
            this.a(2033, this.by - 90, this.bz - 60);
            this.a(2034, this.by + this.bw - 90, this.bz - 60);
            this.a(2035, this.by + this.bw - 90, this.bz + this.bx - 60);
            this.a(2036, this.by - 90, this.bz + this.bx - 60);
            for (n3 = 0; n3 < this.bw; n3 += 20) {
                this.a(2037, this.by + n3 - 90, this.bz - 60);
            }
            for (n3 = 0; n3 < this.bx; n3 += 20) {
                this.a(2038, this.by + this.bw - 90, this.bz + n3 - 60);
            }
            for (n3 = 0; n3 < this.bw; n3 += 20) {
                this.a(2039, this.by + n3 - 90, this.bz + this.bx - 60);
            }
            for (n3 = 0; n3 < this.bx; n3 += 20) {
                this.a(2040, this.by - 90, this.bz + n3 - 60);
            }
            this.ag[this.ah].setColor(1825);
            e.a(this.ag[this.ah], 15 + this.bu + this.by, 10 + this.bv + this.bz, this.bw, this.bx);
        }
        e.c(this.ag[this.ah], 15 + this.bu + this.by, 10 + this.bv + this.bz, this.bw, this.bx);
        n3 = this.O == 1 ? this.by + this.bw - 20 : this.by;
        int n4 = this.O == 0 ? this.by + 20 : this.by + this.bw;
        int n5 = this.O == 3 ? this.bz + this.bx - 20 : this.bz;
        int n6 = this.O == 2 ? this.bz + 1 : this.bz + this.bx;
        int n7 = 0;
        int n8 = 0;
        byte by = -1;
        int n9 = -1;
        for (n2 = n5; n2 < n6; n2 += this.bE) {
            block5: for (n = n3; n < n4; n += this.bE) {
                int n10 = this.aY[this.bB + (n2 - this.bz) / this.bE][this.bA + (n - this.by) / this.bE];
                int n11 = 0;
                if (this.a.F < 2) {
                    if ((this.a.N[0][this.bA + (n - this.by) / this.bE >> 5][this.bB + (n2 - this.bz) / this.bE] >> (this.bA + (n - this.by) / this.bE & 0x1F) & 1) == 0) {
                        n10 = -101;
                    } else if ((this.a.N[1][this.bA + (n - this.by) / this.bE >> 5][this.bB + (n2 - this.bz) / this.bE] >> (this.bA + (n - this.by) / this.bE & 0x1F) & 1) == 0) {
                        if (-n10 >= 1 && -n10 <= 100 && (this.be[6060 + -n10] >> 1 & 1) == 0) {
                            n10 = 0;
                        }
                        n11 = 3;
                    }
                }
                if (this.a.F == 2 && (this.a.O[this.bA + (n - this.by) / this.bE >> 5][this.bB + (n2 - this.bz) / this.bE] >> (this.bA + (n - this.by) / this.bE & 0x1F) & 1) == 0) {
                    n10 = -101;
                }
                for (int j = 0; j < 15; ++j) {
                    if (n10 > this.M[this.N[3] + j]) continue;
                    if (n >= n4 - this.bE) {
                        if (by == this.K[this.L[79] + j] && n9 == n11) {
                            e.a(this.ag[this.ah], 15 + this.bu + n7, 10 + this.bv + n2, ++n8 * this.bE, this.bE);
                        } else {
                            e.a(this.ag[this.ah], 15 + this.bu + n7, 10 + this.bv + n2, n8 * this.bE, this.bE);
                            this.ag[this.ah].setColor(this.K[this.L[73 + n11] + j] & 0xFF, this.K[this.L[74 + n11] + j] & 0xFF, this.K[this.L[75 + n11] + j] & 0xFF);
                            e.a(this.ag[this.ah], 15 + this.bu + n, 10 + this.bv + n2, this.bE, this.bE);
                        }
                        n8 = 0;
                        by = -1;
                        continue block5;
                    }
                    if (by != this.K[this.L[79] + j] || n9 != n11) {
                        if (n8 > 0) {
                            e.a(this.ag[this.ah], 15 + this.bu + n7, 10 + this.bv + n2, n8 * this.bE, this.bE);
                        }
                        n8 = 1;
                        by = this.K[this.L[79] + j];
                        n7 = n;
                        n9 = n11;
                        this.ag[this.ah].setColor(this.K[this.L[73 + n11] + j] & 0xFF, this.K[this.L[74 + n11] + j] & 0xFF, this.K[this.L[75 + n11] + j] & 0xFF);
                        continue block5;
                    }
                    ++n8;
                    continue block5;
                }
            }
        }
        for (n2 = n5 - this.bB * this.bE % 20; n2 < n6; n2 += 20) {
            for (n = n3 - this.bA * this.bE % 20; n < n4; n += 20) {
                this.a(2041, n, n2);
            }
        }
        e.c(this.ag[this.ah], 0, 0, 500, 500);
        this.O = (byte)-1;
    }

    final void f() {
        if (this.O != -1) {
            this.ah = 0;
            if ((this.K[this.L[87] + (this.aM >> 3)] & 1 << (this.aM & 7)) != 0 || this.aM == 2 && this.aW >= 85) {
                this.a(false);
                this.aO = false;
            } else {
                this.a(2105, 0, 0);
                this.aO = true;
            }
            this.O = (byte)-1;
        }
        this.ah = 1;
        this.ag[this.ah].drawImage(this.a.t[0], 0, 0, 0);
        if (this.am >= 0) {
            this.o(this.am, 120, 160, this.ak, -1);
        } else if (this.aM == 12 || this.aM == 9) {
            this.a(141, 120, 160, 1, 0);
        } else if (this.aM == 46) {
            this.a(138, 120, 160, 1, 0);
        } else if (this.aM == 62) {
            this.a(142, 120, 160, 1, 0);
        } else if (this.aM == 18) {
            this.a(140, 120, 160, 1, 0);
        } else if (this.aM == 8) {
            this.a(143, 120, 160, 1, 0);
        } else if ((this.K[this.L[89] + (this.aM >> 3)] & 1 << (this.aM & 7)) == 0) {
            this.al = false;
            this.a(139, 120, 160, 1, 0);
            this.a(1886 + Math.max((this.aC - 40) / 10, 0), 30, this.az + (this.aw - this.aA) * 12 + 6 * this.aG + 3 - 2 - 60);
        } else {
            this.al = true;
            this.a(139, 120, 160, 1, 0);
        }
        this.a(144, 0, 320, 1, 0);
    }

    private boolean c(int n, int n2, int n3) {
        for (int j = n2; j < n2 + this.a.aG[19][n3]; ++j) {
            for (int k = n; k < n + this.a.aG[18][n3]; ++k) {
                if (this.aY[j][k] == 0 && (this.a.F >= 2 || (this.a.N[0][k >> 5][j] >> (k & 0x1F) & 1) != 0 && (this.a.N[1][k >> 5][j] >> (k & 0x1F) & 1) != 0) && (this.a.F != 2 || (this.a.O[k >> 5][j] >> (k & 0x1F) & 1) != 0)) continue;
                return false;
            }
        }
        return this.ae;
    }

    final boolean a(byte by, int n, int n2, int n3, int n4, boolean bl) {
        if (this.a.Z[n3][1] >= 50) {
            return false;
        }
        for (byte by2 = (byte)(n3 * 50 + 1); by2 <= (n3 + 1) * 50; by2 = (byte)(by2 + 1)) {
            if (this.be[5454 + by2] != 0) continue;
            this.be[6363 + by2] = (byte)n;
            this.be[6464 + by2] = (byte)n2;
            this.be[5252 + by2] = (byte)(n + this.a.aG[18][by] / 2);
            this.be[5353 + by2] = (byte)(n2 + this.a.aG[19][by] / 2);
            this.be[6161 + by2] = (byte)(this.be[6363 + by2] + this.a.aG[18][by] - 1);
            this.be[6262 + by2] = (byte)(this.be[6464 + by2] + this.a.aG[19][by]);
            this.be[5656 + by2] = by;
            if (bl) {
                this.be[5454 + by2] = this.K[this.L[59] + by];
                this.be[6060 + by2] = 0;
            } else {
                this.be[5454 + by2] = (byte)((this.K[this.L[59] + by] & 0xFF) / 10);
                this.be[6060 + by2] = 1;
            }
            this.be[6565 + by2] = 0;
            this.be[5959 + by2] = 0;
            this.be[5757 + by2] = 0;
            this.be[7070 + by2] = 0;
            this.be[6868 + by2] = -1;
            this.be[6767 + by2] = -1;
            this.be[6666 + by2] = (byte)n4;
            this.be[5858 + by2] = this.a.Y;
            this.be[6969 + by2] = -1;
            this.be[5555 + by2] = 0;
            this.a.Y = (byte)(this.a.Y + 1);
            for (int j = n2; j < n2 + this.a.aG[19][by]; ++j) {
                for (int k = n; k < n + this.a.aG[18][by]; ++k) {
                    this.aY[j][k] = -by2;
                }
            }
            short[] sArray = this.a.Z[n3];
            sArray[1] = (short)(sArray[1] + 1);
            if (n3 == this.a.af) {
                this.ad = (byte)-1;
                if (this.a.F == 2) {
                    this.b.b(this.be[5252 + by2], this.be[5353 + by2], this.b.aB[by]);
                }
            }
            this.b.e(-by2);
            this.b.c(n3);
            if (n3 == this.a.ag && this.K[this.L[94] + by] % 3 == 0) {
                int n5 = n4;
                this.b.bQ[n5] = (byte)(this.b.bQ[n5] + 1);
            }
            if (n + this.a.aG[18][by] > this.b.e && n2 + this.a.aG[19][by] > this.b.f && n < this.b.e + 8 && n2 < this.b.f + this.b.g) {
                this.O = (byte)4;
            }
            return true;
        }
        return false;
    }

    final void g() {
        this.ch = true;
        if (this.ce >= this.cd) {
            this.d.d = null;
            return;
        }
        while (this.ce < this.cd && this.ch) {
            this.cg = (this.d.d[this.cf++] & 0xFF) << 24 | (this.d.d[this.cf++] & 0xFF) << 16 | (this.d.d[this.cf++] & 0xFF) << 8 | this.d.d[this.cf++] & 0xFF;
            byte by = this.d.d[this.cf++];
            --this.cg;
            switch (by) {
                case 0: {
                    this.aa();
                    break;
                }
                case 1: {
                    this.ae();
                    break;
                }
                case 3: {
                    this.ab();
                    break;
                }
                case 4: {
                    this.ac();
                    break;
                }
                case 5: {
                    this.ad();
                    break;
                }
                case 6: {
                    this.af();
                    break;
                }
                case 20: {
                    this.Y();
                    break;
                }
                case 21: {
                    this.Z();
                }
            }
            if (by == 0 && (this.cn & 1) == 0) {
                this.cn = (byte)((this.cn & 1) + 1);
                this.ce = (byte)(this.ce - 1);
                this.cf -= 5;
            } else {
                this.cf += this.cg;
            }
            this.ce = (byte)(this.ce + 1);
        }
        if (this.ch) {
            this.a(this.aH, false);
            this.aw = this.aI;
        }
    }

    private void Y() {
        int n;
        int n2 = this.d.d[this.cf];
        int n3 = 0;
        this.ci = "";
        for (n = 0; n < n2; ++n) {
            this.ci = this.ci + (char)(this.d.d[this.cf + 1 + n] & 0xFF);
        }
        n3 = 1 + n2;
        this.cj = this.d.d[this.cf + n3++];
        block1: for (n = 0; n < this.cj; ++n) {
            int n4;
            this.ck[n] = (short)((this.d.d[this.cf + n3] & 0xFF) << 8 | this.d.d[this.cf + n3 + 1] & 0xFF);
            this.cl[n] = this.d.d[this.cf + n3 + 2];
            n3 += 3;
            for (n4 = 0; n4 < 3; ++n4) {
                int n5 = this.d.d[this.cf + n3++];
                this.cm[n4][n] = "";
                for (int j = 0; j < n5; ++j) {
                    String[] stringArray = this.cm[n4];
                    int n6 = n;
                    stringArray[n6] = stringArray[n6] + (char)(this.d.d[this.cf + n3 + j] & 0xFF);
                }
                n3 += n5;
            }
            if (this.cl[n] <= 0) continue;
            for (n4 = 0; n4 < 100; ++n4) {
                if (this.ck[n] != this.v[n4]) continue;
                int n7 = n;
                this.cl[n7] = (byte)(this.cl[n7] + 1);
                continue block1;
            }
        }
        this.aM = 6;
        this.a(8, true);
        this.ch = false;
    }

    private void Z() {
        int n;
        short s = (short)(this.d.d[this.cf + 0] << 8 | this.d.d[this.cf + 1]);
        String string = "";
        int n2 = this.d.d[this.cf + 2];
        for (n = 0; n < n2; ++n) {
            string = string + (char)(this.d.d[this.cf + 3 + n] & 0xFF);
        }
        n = (this.d.d[this.cf + 3 + n2] & 0xFF) << 24 | (this.d.d[this.cf + 4 + n2] & 0xFF) << 16 | (this.d.d[this.cf + 5 + n2] & 0xFF) << 8 | this.d.d[this.cf + 6 + n2] & 0xFF;
        for (int j = 0; j < 100; ++j) {
            if (this.v[j] >= 0) continue;
            boolean bl = false;
            try {
                String string2 = (j < 10 ? "aow210" : "aow21") + j;
                try {
                    RecordStore.deleteRecordStore((String)string2);
                }
                catch (Exception exception) {}
                this.cD = RecordStore.openRecordStore((String)string2, (boolean)true);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                this.cE = new DataOutputStream(byteArrayOutputStream);
                this.cE.writeShort(n);
                for (int k = 0; k < n; ++k) {
                    this.cE.writeByte(this.d.d[this.cf + 7 + n2 + k]);
                }
                byte[] byArray = byteArrayOutputStream.toByteArray();
                this.cE.close();
                this.cD.addRecord(byArray, 0, byArray.length);
                this.cD.closeRecordStore();
                bl = true;
            }
            catch (Exception exception) {}
            if (!bl) break;
            this.v[j] = s;
            this.w[j] = string;
            this.aj();
            this.aM = -1;
            this.a(55, true);
            this.ch = false;
            return;
        }
        this.aM = -1;
        this.a(56, true);
        this.ch = false;
    }

    private void aa() {
        int n;
        int n2;
        int n3;
        int n4;
        int n5 = 0;
        ++n5;
        this.a.ar = this.d.d[this.cf + 0];
        ++n5;
        int n6 = this.d.d[this.cf + 1];
        if (this.cn == 0) {
            this.a.as = new String[n6];
        }
        for (n4 = 0; n4 < n6; ++n4) {
            if (this.cn == 0) {
                this.a.as[n4] = "";
            }
            n3 = this.d.d[this.cf + n5++];
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.cn == 0) {
                    int n7 = n4;
                    this.a.as[n7] = this.a.as[n7] + (char)(this.d.d[this.cf + n5++] & 0xFF);
                    continue;
                }
                ++n5;
            }
            n2 = this.cn == 1 && n4 == this.a.aq ? 1 : 0;
            if (n2 != 0) {
                for (n = 0; n < 5; ++n) {
                    this.a.au[n] = 0;
                }
            }
            n3 = this.d.d[this.cf + n5++];
            for (n = 0; n < n3; ++n) {
                byte by = this.d.d[this.cf + n5++];
                for (int j = 0; j < 4; ++j) {
                    if (n2 != 0) {
                        this.a.at[j][by] = "";
                    }
                    int n8 = this.d.d[this.cf + n5++];
                    for (int k = 0; k < n8; ++k) {
                        if (n2 != 0) {
                            String[] stringArray = this.a.at[j];
                            byte by2 = by;
                            stringArray[by2] = stringArray[by2] + (char)(this.d.d[this.cf + n5++] & 0xFF);
                            continue;
                        }
                        ++n5;
                    }
                }
                if (n2 != 0) {
                    this.a.au[by] = this.d.d[this.cf + n5++];
                    continue;
                }
                ++n5;
            }
        }
        if (this.cn == 2) {
            for (n4 = 0; n4 < n6; ++n4) {
                n3 = n4 == this.a.aq ? 1 : 0;
                n2 = ((this.d.d[this.cf + n5++] & 0xFF) << 8) + (this.d.d[this.cf + n5++] & 0xFF);
                for (n = 0; n < n2; ++n) {
                    if (n3 != 0) {
                        this.c.r[1][n + this.c.t[1][126]] = this.K[this.L[133] + (this.d.d[this.cf + n5] & 0xFF)];
                        this.c.s[1][n + this.c.t[1][126]] = this.K[this.L[134] + (this.d.d[this.cf + n5++] & 0xFF)];
                        continue;
                    }
                    ++n5;
                }
                if (n3 == 0) continue;
                short[] sArray = this.c.t[1];
                sArray[126] = (short)(sArray[126] + n2);
                break;
            }
        }
        if (this.cn == 0) {
            this.aM = -1;
            this.a(52, true);
            this.ch = false;
            return;
        }
        if (this.cn == 1) {
            this.aj();
        }
    }

    private void ab() {
        byte by = f.b();
        int n = (this.d.d[this.cf + 0] >> 6 & 1) != 0 ? 2 : ((this.d.d[this.cf + 0] >> 7 & 1) != 0 ? 1 : 0);
        this.r = Math.min(by + n, 2);
        this.aj();
    }

    private void ac() {
        this.h = (this.d.d[this.cf + 0] & 0xFF) << 24 | (this.d.d[this.cf + 1] & 0xFF) << 16 | (this.d.d[this.cf + 2] & 0xFF) << 8 | this.d.d[this.cf + 3] & 0xFF;
        this.aj();
    }

    private void ad() {
        int n;
        this.co = "";
        int n2 = this.d.d[this.cf + 0];
        for (n = 0; n < n2; ++n) {
            this.co = this.co + (char)(this.d.d[this.cf + 1 + n] & 0xFF);
        }
        n = ((this.d.d[this.cf + ++n2] & 0xFF) << 8) + (this.d.d[this.cf + n2 + 1] & 0xFF);
        n2 += 2;
        for (int j = 0; j < n; ++j) {
            this.c.r[1][j + this.c.t[1][125]] = this.K[this.L[133] + (this.d.d[this.cf + n2 + j] & 0xFF)];
            this.c.s[1][j + this.c.t[1][125]] = this.K[this.L[134] + (this.d.d[this.cf + n2 + j] & 0xFF)];
        }
        this.c.t[1][126] = (short)(this.c.t[1][125] + n);
        this.a(49, true);
        this.ch = false;
    }

    private void ae() {
        int n;
        this.cp = "";
        int n2 = 0;
        int n3 = this.d.d[this.cf + 0] & 0xFF;
        for (n = 0; n < n3; ++n) {
            this.c.r[1][n + this.c.t[1][125]] = this.K[this.L[133] + (this.d.d[this.cf + 1 + n] & 0xFF)];
            this.c.s[1][n + this.c.t[1][125]] = this.K[this.L[134] + (this.d.d[this.cf + 1 + n] & 0xFF)];
        }
        this.c.t[1][126] = (short)(this.c.t[1][125] + n3);
        n2 = 1 + n3;
        n3 = this.d.d[this.cf + n2] & 0xFF;
        ++n2;
        for (n = 0; n < n3; ++n) {
            this.cp = this.cp + (char)(this.d.d[this.cf + n2 + n] & 0xFF);
        }
        this.a(51, true);
        this.ch = false;
    }

    private void af() {
        this.cq = "";
        int n = this.d.d[this.cf + 0] & 0xFF;
        for (int j = 0; j < n; ++j) {
            this.cq = this.cq + (char)(this.d.d[this.cf + 1 + j] & 0xFF);
        }
        this.a(40, true);
        this.ch = false;
    }

    final void h() {
        byte[] byArray = new byte[]{3, 7, 9, 7};
        if (this.cr >= 4) {
            this.cr = 0;
            switch (this.a.az) {
                case 1: {
                    this.a.f = !this.a.f;
                    break;
                }
                case 3: {
                    int n;
                    int n2;
                    boolean bl = this.a.g = !this.a.g;
                    if (this.a.F < 2) {
                        for (n2 = 0; n2 < 4; ++n2) {
                            for (n = 0; n < 128; ++n) {
                                this.a.N[1][n2][n] = -1;
                                this.a.N[0][n2][n] = -1;
                            }
                        }
                    }
                    if (this.a.F != 2) break;
                    for (n2 = 0; n2 < 4; ++n2) {
                        for (n = 0; n < 128; ++n) {
                            this.a.O[n2][n] = -1;
                        }
                    }
                    break;
                }
                case 7: {
                    this.a.Z[this.a.af][4] = (short)g.a(this.a.Z[this.a.af][4] + 5000, 0, 30000);
                    break;
                }
                case 9: {
                    this.b.aG = 1;
                    this.b.aH = (byte)50;
                }
            }
            this.a.az = (byte)-1;
            return;
        }
        if (byArray[this.cr] != this.a.az) {
            this.cr = 0;
        }
        if (byArray[this.cr] == this.a.az) {
            this.cr = (byte)(this.cr + 1);
        }
    }

    private void ag() {
        int n = (this.a.c | this.a.d | this.a.e) ^ this.K[this.L[0] + 38];
        for (int j = 0; j < 8; ++j) {
            n = n & 1 | n >> 1;
        }
        this.r += 1 - n;
    }

    private void a(boolean[] blArray, byte[] byArray, short[] sArray, int[] nArray, int n, int n2, int n3, int n4) {
        try {
            this.cs = n2;
            while (this.cs < n2 + n3) {
                this.cw <<= n;
                this.cu += n;
                if (blArray != null) {
                    if (blArray[this.cs]) {
                        ++this.cw;
                    }
                } else if (byArray != null) {
                    this.cw += (long)(byArray[this.cs] + n4);
                } else if (sArray != null) {
                    this.cw += (long)(sArray[this.cs] + n4);
                } else if (nArray != null) {
                    this.cw += (long)(nArray[this.cs] + n4);
                }
                if (this.cu >= 32 || this.cs == n2 + n3 - 1) {
                    while (this.cu >= 8) {
                        this.cE.write((int)(this.cw >> this.cu - 8));
                        this.cu -= 8;
                    }
                }
                ++this.cs;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void b(boolean[] blArray, byte[] byArray, short[] sArray, int[] nArray, int n, int n2, int n3, int n4) {
        try {
            this.cv = 1;
            this.cs = 0;
            while (this.cs < n) {
                this.cv *= 2;
                ++this.cs;
            }
            --this.cv;
            this.cs = n2;
            while (this.cs < n2 + n3) {
                while (this.cu < n) {
                    this.cw <<= 8;
                    this.cw += (long)this.cF.read();
                    this.cu += 8;
                }
                this.ct = (int)(this.cw >> this.cu - n & (long)this.cv);
                this.ct -= n4;
                if (blArray != null) {
                    blArray[this.cs] = this.ct > 0;
                } else if (byArray != null) {
                    byArray[this.cs] = (byte)this.ct;
                } else if (sArray != null) {
                    sArray[this.cs] = (short)this.ct;
                } else if (nArray != null) {
                    nArray[this.cs] = this.ct;
                }
                this.cu -= n;
                ++this.cs;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void d(int n) {
        try {
            boolean bl = false;
            this.cD = RecordStore.openRecordStore((String)((n < 10 ? "aow210" : "aow21") + n), (boolean)true);
            if (this.cD.getNumRecords() > 0) {
                byte[] byArray = this.cD.getRecord(1);
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                    this.cF = new DataInputStream(byteArrayInputStream);
                    int n2 = this.cF.readShort();
                    for (int j = 0; j < n2; ++j) {
                        this.a.ad[j] = this.cF.readByte();
                    }
                }
                catch (Exception exception) {}
                if (this.cF != null) {
                    this.cF.close();
                }
            }
            this.cD.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void ah() {
        try {
            try {
                RecordStore.deleteRecordStore((String)"aow213");
            }
            catch (Exception exception) {}
            this.cD = RecordStore.openRecordStore((String)"aow213", (boolean)true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.cE = new DataOutputStream(byteArrayOutputStream);
            this.cE.writeInt(this.p);
            this.cE.writeInt(this.q);
            byte[] byArray = byteArrayOutputStream.toByteArray();
            this.cE.close();
            this.cD.addRecord(byArray, 0, byArray.length);
            this.cD.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void ai() {
        try {
            boolean bl = true;
            this.cD = RecordStore.openRecordStore((String)"aow213", (boolean)true);
            if (this.cD.getNumRecords() > 0) {
                byte[] byArray = this.cD.getRecord(1);
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                    this.cF = new DataInputStream(byteArrayInputStream);
                    this.p = this.cF.readInt();
                    this.q = this.cF.readInt();
                }
                catch (Exception exception) {
                    bl = false;
                }
                if (this.cF != null) {
                    this.cF.close();
                }
            } else {
                bl = false;
            }
            this.cD.closeRecordStore();
            if (!bl) {
                this.p = 0;
                this.q = 0;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void aj() {
        try {
            int n;
            int n2;
            try {
                RecordStore.deleteRecordStore((String)"aow212");
            }
            catch (Exception exception) {}
            this.cD = RecordStore.openRecordStore((String)"aow212", (boolean)true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.cE = new DataOutputStream(byteArrayOutputStream);
            this.cE.writeInt(this.h);
            this.cE.writeInt(this.a.n.k);
            this.cE.writeByte(this.a.ar);
            this.cE.writeByte(this.a.aq);
            this.cE.writeByte(this.i);
            this.cE.writeByte(this.j);
            this.cE.writeByte(this.l);
            this.cE.writeByte(this.k);
            this.cE.writeByte(this.r);
            this.cE.writeBoolean(this.C);
            this.cE.writeByte(this.a.v);
            this.cE.writeByte(this.n);
            this.cE.writeByte(this.o);
            this.cE.writeShort(this.a.Z[this.a.af][10]);
            for (n2 = 0; n2 < 100; ++n2) {
                this.cE.writeShort(this.v[n2]);
                if (this.v[n2] < 0) continue;
                this.cE.writeByte(this.w[n2].length());
                for (n = 0; n < this.w[n2].length(); ++n) {
                    this.cE.writeByte((byte)this.w[n2].charAt(n));
                }
            }
            ((OutputStream)this.cE).write(this.bN);
            this.cE.writeByte(this.bO);
            this.cE.writeLong(this.f);
            this.cE.writeByte(2);
            n2 = 0;
            for (n = 0; n < 5; ++n) {
                if (this.a.au[n] <= 0) continue;
                ++n2;
            }
            this.cE.writeByte(n2);
            this.cy = 0;
            for (n = 0; n < 5; ++n) {
                if (this.a.au[n] <= 0) continue;
                this.e(n);
                for (int j = 0; j < 4; ++j) {
                    this.e(this.a.at[j][n].length());
                    for (n2 = 0; n2 < this.a.at[j][n].length(); ++n2) {
                        this.e(this.a.at[j][n].charAt(n2));
                    }
                    this.e(this.a.au[n]);
                }
            }
            this.cE.writeByte(this.F);
            this.cE.writeShort(this.a.Z[this.a.af][9]);
            this.cE.writeInt(this.a.aj);
            byte[] byArray = byteArrayOutputStream.toByteArray();
            this.cE.close();
            this.cD.addRecord(byArray, 0, byArray.length);
            this.cD.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void e(int n) {
        try {
            this.cE.writeByte(n ^ this.cx[this.cy]);
            this.cy = (this.cy + 1) % this.cx.length;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private int ak() {
        int n = 0;
        try {
            n = this.cF.readByte() ^ this.cx[this.cy];
            this.cy = (this.cy + 1) % this.cx.length;
        }
        catch (Exception exception) {}
        return n;
    }

    final void i() {
        try {
            boolean bl = true;
            int n = 0;
            int n2 = 0;
            this.cD = RecordStore.openRecordStore((String)"aow212", (boolean)true);
            if (this.cD.getNumRecords() > 0) {
                byte[] byArray = this.cD.getRecord(1);
                try {
                    int n3;
                    int n4;
                    int n5;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                    this.cF = new DataInputStream(byteArrayInputStream);
                    this.h = this.cF.readInt();
                    this.a.n.k = this.cF.readInt();
                    this.a.ar = this.cF.readByte();
                    this.a.aq = this.cF.readByte();
                    this.i = this.cF.readByte();
                    this.j = this.cF.readByte();
                    this.l = this.cF.readByte();
                    this.k = this.cF.readByte();
                    this.r = this.cF.readByte();
                    this.C = this.cF.readBoolean();
                    this.a.v = this.cF.readByte();
                    this.n = this.cF.readByte();
                    this.o = this.cF.readByte();
                    this.a.Z[this.a.af][10] = this.cF.readShort();
                    for (n5 = 0; n5 < 100; ++n5) {
                        this.v[n5] = this.cF.readShort();
                        if (this.v[n5] < 0) continue;
                        n4 = this.cF.readByte();
                        this.w[n5] = "";
                        for (n3 = 0; n3 < n4; ++n3) {
                            int n6 = n5;
                            this.w[n6] = this.w[n6] + (char)(this.cF.readByte() & 0xFF);
                        }
                    }
                    this.cF.read(this.bN);
                    this.bO = this.cF.readByte();
                    this.f = this.cF.readLong();
                    try {
                        byte by = this.cF.readByte();
                        n = by;
                        if (by >= 1) {
                            n4 = this.cF.readByte();
                            this.cy = 0;
                            for (n5 = 0; n5 < 5; ++n5) {
                                this.a.au[n5] = 0;
                            }
                            for (n5 = 0; n5 < n4; ++n5) {
                                n3 = this.ak();
                                for (int j = 0; j < 4; ++j) {
                                    int n7 = this.ak();
                                    this.a.at[j][n3] = "";
                                    for (int k = 0; k < n7; ++k) {
                                        String[] stringArray = this.a.at[j];
                                        int n8 = n3;
                                        stringArray[n8] = stringArray[n8] + (char)this.ak();
                                    }
                                    this.a.au[n3] = (byte)this.ak();
                                }
                            }
                        }
                        this.F = this.cF.readByte();
                        this.a.Z[this.a.af][9] = this.cF.readShort();
                        n2 = this.cF.readInt();
                    }
                    catch (Exception exception) {}
                }
                catch (Exception exception) {
                    bl = false;
                }
                if (this.cF != null) {
                    this.cF.close();
                }
            } else {
                bl = false;
            }
            if (bl) {
                bl = this.a.n.a(this.a.n.k);
            }
            this.cD.closeRecordStore();
            if (!bl) {
                this.h = 100000000 + (this.b.h.nextInt() & Integer.MAX_VALUE) % 900000000;
                this.a.n.a(0);
                this.i = -1;
                this.j = -1;
                this.l = -1;
                this.k = -1;
                this.r = f.b();
                for (int j = 0; j < 100; ++j) {
                    this.v[j] = -1;
                }
                this.bO = 0;
                this.a.aq = (byte)-1;
                this.a.ar = (byte)-1;
                this.f = 0L;
                this.F = 0;
            } else if (n < 2) {
                this.k = -1;
            }
            long l = System.currentTimeMillis();
            if (l - this.f > 1209600000L) {
                this.g = true;
                this.f = l;
            }
            if (this.a.aq < 0 || n2 != this.a.aj) {
                this.a(63, true);
            } else {
                if (n <= 0) {
                    this.a.a(1);
                }
                if (this.g) {
                    this.a(50, true);
                    this.aJ = 27;
                    this.aH = 27;
                    this.g = false;
                }
            }
            if (this.a.ar == 4 && (this.a.aq == 1 || this.a.aq == 2) && l >= 1241092746184L) {
                this.a.at[0][3] = "" + (this.cz | this.cA);
                this.a.at[0][4] = "" + (this.cB | this.cC);
            }
            this.d(-1, this.a.v);
            this.aj();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void al() {
        try {
            int n;
            int n2;
            int n3;
            try {
                RecordStore.deleteRecordStore((String)("aow21" + (this.u == 0 ? "1" : "4")));
            }
            catch (Exception exception) {}
            this.cD = RecordStore.openRecordStore((String)("aow21" + (this.u == 0 ? "1" : "4")), (boolean)true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.cE = new DataOutputStream(byteArrayOutputStream);
            this.cE.writeByte(this.a.Y);
            this.cE.writeInt(this.a.ah);
            this.cE.writeByte(this.a.af);
            this.cE.writeInt(this.b.ao);
            this.cE.writeInt(this.b.ap);
            this.cE.writeByte(this.b.bE);
            this.cE.writeByte(this.b.bB);
            this.cE.writeByte(this.z);
            this.cE.writeByte(this.A);
            this.cE.writeByte(this.b.bC);
            this.cE.writeByte(this.b.bD);
            this.cE.writeInt(this.b.bF);
            this.cE.writeInt(this.b.bG);
            this.cE.writeByte(this.b.bP);
            this.cE.writeByte(this.b.e);
            this.cE.writeByte(this.b.f);
            this.cE.writeLong(this.b.aC);
            this.cE.writeByte(this.b.aG);
            this.cE.writeByte(this.b.aH);
            this.cE.writeByte(this.b.aI);
            this.cE.writeByte(this.b.aJ);
            this.cE.writeByte(this.P);
            this.cE.writeByte(this.Q);
            this.cE.writeByte(this.bE);
            this.cE.writeByte(this.bL);
            if (this.a.F < 2) {
                for (n3 = 0; n3 < 4; ++n3) {
                    for (n2 = 0; n2 < 128; ++n2) {
                        this.cE.writeInt(this.a.N[0][n3][n2]);
                    }
                }
            } else if (this.a.F < 3) {
                for (n3 = 0; n3 < 4; ++n3) {
                    for (n2 = 0; n2 < 128; ++n2) {
                        this.cE.writeInt(this.a.O[n3][n2]);
                    }
                }
            }
            n3 = 0;
            for (n2 = 0; n2 < this.b.d; ++n2) {
                for (n = 0; n < this.b.c; ++n) {
                    if (this.aY[n2][n] < 121 || this.aY[n2][n] > 123) continue;
                    ++n3;
                }
            }
            this.cE.writeInt(n3);
            for (n2 = 0; n2 < this.b.d; ++n2) {
                for (n = 0; n < this.b.c; ++n) {
                    if (this.aY[n2][n] < 121 || this.aY[n2][n] > 123) continue;
                    this.cE.writeByte(n);
                    this.cE.writeByte(n2);
                    this.cE.writeByte(this.aY[n2][n] - 121);
                }
            }
            n3 = 0;
            for (n2 = 0; n2 < this.b.d; ++n2) {
                for (n = 0; n < this.b.c; ++n) {
                    if (this.aY[n2][n] < 1001 || this.aY[n2][n] > 1200) continue;
                    ++n3;
                }
            }
            this.cE.writeInt(n3);
            for (n2 = 0; n2 < this.b.d; ++n2) {
                for (n = 0; n < this.b.c; ++n) {
                    if (this.aY[n2][n] < 1001 || this.aY[n2][n] > 1200) continue;
                    this.cE.writeByte(n);
                    this.cE.writeByte(n2);
                    this.cE.writeByte(this.aY[n2][n] - 1001);
                }
            }
            this.cu = 0;
            this.a(null, null, this.a.Z[0], null, 18, 0, 10, 65536);
            this.a(null, null, this.a.Z[1], null, 18, 0, 10, 65536);
            for (n2 = 1; n2 <= 4; ++n2) {
                this.a(null, this.bf[n2], null, null, 7, 0, 51, 0);
            }
            n2 = 0;
            for (n = 0; n < 72; ++n) {
                if (this.K[this.L[8] + n] > 0) {
                    byte by = this.K[this.L[8] + n];
                    if (n < 52) {
                        // empty if block
                    }
                    this.a(null, this.be, null, null, by, n2 + 1, 100, this.K[this.L[9] + n] & 0xFF);
                }
                if (n < 52) {
                    // empty if block
                }
                n2 += 101;
            }
            this.a(null, this.b.aq, null, null, 5, 0, 60, 1);
            this.a(null, this.b.ar, null, null, 6, 0, 60, 1);
            this.a(null, this.b.as, null, null, 7, 0, 60, 1);
            this.a(null, this.b.Z, null, null, 7, 0, 400, 0);
            this.a(null, this.b.aa, null, null, 7, 0, 400, 0);
            this.a(null, this.b.ab, null, null, 5, 0, 400, 16);
            this.a(null, this.b.ac, null, null, 5, 0, 400, 16);
            this.a(null, this.b.ad, null, null, 8, 0, 400, 128);
            this.a(null, this.b.ae, null, null, 8, 0, 400, 128);
            this.a(null, this.b.af, null, null, 8, 0, 400, 128);
            this.a(null, this.b.ag, null, null, 8, 0, 400, 128);
            this.a(null, this.b.ah, null, null, 8, 0, 400, 128);
            this.a(null, this.b.ai, null, null, 5, 0, 400, 0);
            this.a(null, this.b.aj, null, null, 5, 0, 400, 1);
            this.a(null, this.b.ak, null, null, 5, 0, 400, 1);
            this.a(null, this.b.al, null, null, 5, 0, 400, 1);
            this.a(null, this.b.am, null, null, 5, 0, 400, 1);
            this.a(this.b.bo, null, null, null, 1, 0, 3, 0);
            this.a(null, this.b.bs, null, null, 5, 0, 3, 0);
            this.a(null, this.b.bQ, null, null, 5, 0, 3, 0);
            this.a(this.b.bv, null, null, null, 1, 0, 3, 0);
            this.a(this.b.bw, null, null, null, 1, 0, 3, 0);
            this.a(null, this.b.bH[0], null, null, 5, 0, 3, 1);
            this.a(null, this.b.bH[1], null, null, 5, 0, 3, 1);
            this.a(null, this.b.bI, null, null, 5, 0, 3, 1);
            this.a(null, null, null, this.b.bJ, 24, 0, 3, 1);
            this.a(null, null, null, this.b.bK, 24, 0, 3, 1);
            this.a(null, null, null, this.b.bL, 24, 0, 3, 1);
            if (this.cu > 0) {
                this.cE.write((int)(this.cw << 8 - this.cu));
            }
            this.cE.writeByte(this.av);
            this.cE.writeByte(this.b.bS);
            byte[] byArray = byteArrayOutputStream.toByteArray();
            this.cE.close();
            this.cD.addRecord(byArray, 0, byArray.length);
            this.cD.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void am() {
        try {
            byte by;
            int n;
            this.cD = RecordStore.openRecordStore((String)("aow21" + (this.u == 0 ? "1" : "4")), (boolean)true);
            if (this.cD.getNumRecords() > 0) {
                byte[] byArray = this.cD.getRecord(1);
                try {
                    byte by2;
                    int n2;
                    int n3;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                    this.cF = new DataInputStream(byteArrayInputStream);
                    this.a.Y = this.cF.readByte();
                    this.a.ah = this.cF.readInt();
                    this.a.af = this.cF.readByte();
                    this.b.ao = this.cF.readInt();
                    this.b.ap = this.cF.readInt();
                    this.b.bE = this.cF.readByte();
                    this.b.bB = this.cF.readByte();
                    this.z = this.cF.readByte();
                    this.A = this.cF.readByte();
                    this.b.bC = this.cF.readByte();
                    this.b.bD = this.cF.readByte();
                    this.b.bF = this.cF.readInt();
                    this.b.bG = this.cF.readInt();
                    this.b.bP = this.cF.readByte();
                    this.b.e = this.cF.readByte();
                    this.b.f = this.cF.readByte();
                    this.b.aC = this.cF.readLong();
                    this.b.aG = this.cF.readByte();
                    this.b.aH = this.cF.readByte();
                    this.b.aI = this.cF.readByte();
                    this.b.aJ = this.cF.readByte();
                    this.P = this.cF.readByte();
                    this.Q = this.cF.readByte();
                    this.bE = this.cF.readByte();
                    this.bL = this.cF.readByte();
                    if (this.a.F < 2) {
                        for (n = 0; n < 4; ++n) {
                            for (n3 = 0; n3 < 128; ++n3) {
                                this.a.N[0][n][n3] = this.cF.readInt();
                            }
                        }
                    } else if (this.a.F < 3) {
                        for (n = 0; n < 4; ++n) {
                            for (n3 = 0; n3 < 128; ++n3) {
                                this.a.O[n][n3] = this.cF.readInt();
                            }
                        }
                    }
                    n = this.cF.readInt();
                    for (n2 = 0; n2 < n; ++n2) {
                        n3 = this.cF.readByte();
                        by2 = this.cF.readByte();
                        this.aY[by2][n3] = (short)(121 + this.cF.readByte());
                    }
                    n = this.cF.readInt();
                    for (n2 = 0; n2 < n; ++n2) {
                        n3 = this.cF.readByte();
                        by2 = this.cF.readByte();
                        this.aY[by2][n3] = (short)(1001 + (this.cF.readByte() & 0xFF));
                    }
                    this.cu = 0;
                    this.b(null, null, this.a.Z[0], null, 18, 0, 10, 65536);
                    this.b(null, null, this.a.Z[1], null, 18, 0, 10, 65536);
                    for (n2 = 1; n2 <= 4; ++n2) {
                        this.b(null, this.bf[n2], null, null, 7, 0, 51, 0);
                    }
                    n2 = 0;
                    for (int j = 0; j < 72; ++j) {
                        if (this.K[this.L[8] + j] > 0) {
                            byte by3 = this.K[this.L[8] + j];
                            if (j < 52) {
                                // empty if block
                            }
                            this.b(null, this.be, null, null, by3, n2 + 1, 100, this.K[this.L[9] + j] & 0xFF);
                        } else {
                            for (int k = 1; k < 101; ++k) {
                                this.be[n2 + k] = 0;
                            }
                        }
                        if (j < 52) {
                            // empty if block
                        }
                        n2 += 101;
                    }
                    this.b(null, this.b.aq, null, null, 5, 0, 60, 1);
                    this.b(null, this.b.ar, null, null, 6, 0, 60, 1);
                    this.b(null, this.b.as, null, null, 7, 0, 60, 1);
                    this.b(null, this.b.Z, null, null, 7, 0, 400, 0);
                    this.b(null, this.b.aa, null, null, 7, 0, 400, 0);
                    this.b(null, this.b.ab, null, null, 5, 0, 400, 16);
                    this.b(null, this.b.ac, null, null, 5, 0, 400, 16);
                    this.b(null, this.b.ad, null, null, 8, 0, 400, 128);
                    this.b(null, this.b.ae, null, null, 8, 0, 400, 128);
                    this.b(null, this.b.af, null, null, 8, 0, 400, 128);
                    this.b(null, this.b.ag, null, null, 8, 0, 400, 128);
                    this.b(null, this.b.ah, null, null, 8, 0, 400, 128);
                    this.b(null, this.b.ai, null, null, 5, 0, 400, 0);
                    this.b(null, this.b.aj, null, null, 5, 0, 400, 1);
                    this.b(null, this.b.ak, null, null, 5, 0, 400, 1);
                    this.b(null, this.b.al, null, null, 5, 0, 400, 1);
                    this.b(null, this.b.am, null, null, 5, 0, 400, 1);
                    this.b(this.b.bo, null, null, null, 1, 0, 3, 0);
                    this.b(null, this.b.bs, null, null, 5, 0, 3, 0);
                    this.b(null, this.b.bQ, null, null, 5, 0, 3, 0);
                    this.b(this.b.bv, null, null, null, 1, 0, 3, 0);
                    this.b(this.b.bw, null, null, null, 1, 0, 3, 0);
                    this.b(null, this.b.bH[0], null, null, 5, 0, 3, 1);
                    this.b(null, this.b.bH[1], null, null, 5, 0, 3, 1);
                    this.b(null, this.b.bI, null, null, 5, 0, 3, 1);
                    this.b(null, null, null, this.b.bJ, 24, 0, 3, 1);
                    this.b(null, null, null, this.b.bK, 24, 0, 3, 1);
                    this.b(null, null, null, this.b.bL, 24, 0, 3, 1);
                    try {
                        this.av = this.cF.readByte();
                        this.b.b(this.av);
                        this.b.bS = this.cF.readByte();
                    }
                    catch (Exception exception) {}
                }
                catch (Exception exception) {}
                if (this.cF != null) {
                    this.cF.close();
                }
            }
            this.cD.closeRecordStore();
            this.bf[0][50] = 0;
            for (by = 0; by < 48; ++by) {
                if ((this.b.aC & 1L << by) == 0L) continue;
                boolean bl = true;
                for (n = by / 24 * 50 + 1; n <= (by / 24 + 1) * 50; ++n) {
                    if ((this.be[5454 + n] + 1 & 0xFF) <= 1 || this.be[5656 + n] != 4 && this.be[5656 + n] != 12 || this.be[6868 + n] != by) continue;
                    bl = false;
                    break;
                }
                if (!bl) continue;
                this.b.d(by);
            }
            for (by = 0; by < 2; ++by) {
                this.b.c((int)by);
            }
            for (by = 1; by < 101; ++by) {
                this.be[5151 + by] = -1;
            }
            for (by = 1; by <= 100; ++by) {
                if (this.be[5454 + by] == 0) continue;
                for (int j = 0; j < this.a.aG[18][this.be[5656 + by]]; ++j) {
                    for (n = 0; n < this.a.aG[19][this.be[5656 + by]]; ++n) {
                        this.aY[this.be[6464 + by] + n][this.be[6363 + by] + j] = -by;
                    }
                }
            }
            for (by = 1; by <= 100; by = (byte)((byte)(by + 1))) {
                if (this.be[1616 + by] == 0) continue;
                if (this.aY[this.be[101 + by]][this.be[0 + by]] == 0) {
                    this.aY[this.be[101 + by]][this.be[0 + by]] = by;
                }
                if ((this.be[2828 + by] & 0x10) == 0 || this.aY[this.be[101 + by] + this.K[this.L[1] + 8 + this.be[404 + by]]][this.be[0 + by] + this.K[this.L[1] + this.be[404 + by]]] != 0) continue;
                this.aY[this.be[101 + by] + this.K[this.L[1] + 8 + this.be[404 + by]]][this.be[0 + by] + this.K[this.L[1] + this.be[404 + by]]] = 127;
            }
            this.b.d();
            this.ai();
            if (this.p > this.a.ah) {
                ++this.q;
                this.p = this.a.ah;
                this.ah();
            }
            if (this.a.F < 2) {
                this.b.e();
            }
            this.x = this.u == 0 ? this.n : this.o;
            for (by = 0; by < 3; by = (byte)(by + 1)) {
                if (this.b.bs[by] <= 0) continue;
                this.b.bt[by][50] = (byte)(this.K[this.L[108] + this.b.bs[by] + 1] - this.K[this.L[108] + this.b.bs[by]]);
                for (byte by4 = 0; by4 < this.b.bt[by][50]; by4 = (byte)(by4 + 1)) {
                    this.b.bt[by][by4] = this.b.aA[this.K[this.L[107] + this.K[this.L[108] + this.b.bs[by]] + by4]];
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private int a(byte[] byArray, int n, int n2) {
        int n3;
        byte[] byArray2 = new byte[]{72, 100, 50, 95, 98, 99, 71, 114, 86, 69, 68, 82, 102, 117, 122, 80, 73, 87, 66, 56, 78, 89, 45, 113, 81, 54, 109, 120, 76, 75, 90, 106, 52, 108, 79, 110, 53, 121, 74, 105, 77, 65, 116, 115, 97, 85, 88, 67, 84, 57, 112, 111, 119, 70, 49, 104, 103, 83, 48, 101, 51, 107, 118, 55};
        if (n2 <= 0) {
            return 0;
        }
        int n4 = 0;
        byte[] byArray3 = new byte[120000];
        for (int j = 0; j <= (n2 - 1) / 3; ++j) {
            int n5 = g.a(n2 - j * 3, 1, 3);
            int n6 = 0;
            for (n3 = 0; n3 < n5; ++n3) {
                n6 += (byArray[j * 3 + n3 + n] & 0xFF) << 16 - 8 * n3;
            }
            for (n3 = 0; n3 <= n5; ++n3) {
                byArray3[n4] = byArray2[n6 >> 18 - 6 * n3 & 0x3F];
                ++n4;
            }
        }
        Object var9_8 = null;
        for (n3 = 0; n3 < n4; ++n3) {
            byArray[n + n3] = byArray3[n3];
        }
        return n4 + n;
    }

    static boolean a(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        try {
            graphics.drawRegion(image, n, n2, n3, n4, 0, n5, n6, n7);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static void a(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.fillRect(n, n2, n3, n4 + 0);
    }

    private static void b(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.drawRect(n, n2, n3, n4);
    }

    private static void c(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.setClip(n, n2, n3, n4);
    }

    private static void d(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.drawLine(n, n2, n3, n4);
    }

    /*
     * Enabled aggressive block sorting
     */
    final void a(int n, int n2, int n3, int n4, int n5) {
        byte by = 0;
        int n6 = -1;
        byte by2 = 0;
        if (n5 > 0) {
            by2 = this.be[5454 + n5] == -1 ? (byte)7 : g.a((this.be[6060 + n5] & 1) != 0 ? 4 : 7 - (this.be[5454 + n5] & 0xFF) * 4 / (this.K[this.L[59] + n] & 0xFF), 4, 7);
        }
        block20: for (int j = this.a.aH[14][n]; j <= this.a.aH[15][n]; ++j) {
            short s = this.a.aH[16][j];
            if (this.a.aG[24][j] == 2) {
                if (n < 15) {
                    switch (this.a.aG[25][j]) {
                        case 1: {
                            if (n4 != 1 || this.a.aG[23][j] != 2 || this.be[6969 + n5] < 0 || this.be[6969 + n5] >= this.K[this.L[46] + this.K[this.L[60] + n]]) break;
                            this.o(s + this.be[7070 + n5], n2 + this.a.aH[17][j], n3 + this.a.aG[20][j], this.be[6969 + n5], -1);
                            continue block20;
                        }
                        case 2: {
                            if (n4 != 1 || this.a.aG[23][j] != 1) break;
                            this.a(s + this.be[7070 + n5], n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                            continue block20;
                        }
                        case 10: {
                            if (n4 != 1 || (this.be[6060 + n5] & 1) == 0 && this.be[7171 + n5] != 0 && (this.K[this.L[94] + n] % 3 <= 0 && n != 4 && n != 12 || this.be[6868 + n5] >= 0) || this.a.aG[23][j] != 1) break;
                            this.a(s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        }
                    }
                    continue;
                }
                if (this.a.aG[25][j] != by) {
                    by = this.a.aG[25][j];
                    n6 = 0;
                } else {
                    ++n6;
                }
                switch (n) {
                    case 133: {
                        this.b(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 134: {
                        this.c(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 135: {
                        this.d(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 136: {
                        this.e(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 137: {
                        this.f(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 138: {
                        this.c(by, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 139: {
                        if (this.al) {
                            this.g(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                            break;
                        }
                        this.h(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 140: {
                        this.i(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 141: {
                        this.j(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 142: {
                        this.k(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 143: {
                        this.l(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 144: {
                        this.m(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                        break;
                    }
                    case 145: {
                        this.n(by, n6, s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                    }
                }
                continue;
            }
            if (this.a.aG[24][j] != n4 && n < 133 || this.a.aG[25][j] > 0 && (n4 == 0 && this.a.aG[25][j] != by2 || n4 == 1 && this.a.aG[25][j] > by2)) continue;
            if (this.a.aG[23][j] == 0) {
                this.e(s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                continue;
            }
            if (this.a.aG[23][j] == 1) {
                this.a(s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j]);
                continue;
            }
            if (this.a.aG[23][j] != 2 || this.be[7171 + n5] == 0 || (this.be[6060 + n5] & 1) != 0 || (this.K[this.L[94] + n] % 3 > 0 || n == 4 || n == 12) && this.be[6868 + n5] < 0) continue;
            this.o(s, n2 + this.a.aH[17][j], n3 + this.a.aG[20][j], this.a.ah + n + n5, -1);
        }
        if (this.c.B > 0) {
            this.c.a(this.ag[this.ah]);
        }
    }

    private void d(int n, int n2, int n3) {
        n2 += this.be[202 + n];
        n3 += this.be[303 + n];
        if (this.be[1616 + n] > 0 && n > this.a.af * 50 && n <= (this.a.af + 1) * 50 && (this.be[2929 + n] & 1) != 0) {
            this.a(1811 + (3 - this.K[this.L[57] + this.be[2323 + n]]), n2 - 90, n3 - 60);
        }
        int n4 = this.be[1414 + n] >= 10 ? 231 + this.be[1414 + n] - 10 : this.b.I[this.be[2323 + n]][this.be[1414 + n]] + ((0xF & 1 << this.be[2323 + n]) != 0 && this.be[1414 + n] == 0 && (this.be[2828 + n] & 7) != 0 ? 8 : 0) + this.be[404 + n];
        int n5 = this.a.aH[12][n4] - this.a.aH[11][n4] + 1;
        boolean bl = this.bg >= 0 && n > this.a.af * 50 && n <= (this.a.af + 1) * 50 && Math.min(this.bg, this.P) <= this.be[0 + n] && Math.max(this.bg, this.P) >= this.be[0 + n] && Math.min(this.bh, this.Q) <= this.be[101 + n] && Math.max(this.bh, this.Q) >= this.be[101 + n];
        int n6 = this.a.aH[11][n4] + (this.be[1313 + n] < n5 ? this.be[1313 + n] : (short)0);
        this.a(n, (int)this.a.aH[13][n6], n2 + this.a.aG[15][n6], n3 + this.a.aG[16][n6], n >= 51);
        if (this.be[1616 + n] > 0 && (n - 1) / 50 == this.a.af && ((this.be[2929 + n] & 1) != 0 || this.U == n || bl)) {
            this.a(1854 + (this.K[this.L[42] + this.be[2323 + n]] - 30) / 12, n2 - 90, n3 - 60);
            this.ap = (12 + (this.K[this.L[42] + this.be[2323 + n]] - 30) / 12 * 2) * this.be[1616 + n] / this.K[this.L[42] + this.be[2323 + n]];
            this.aq = (this.be[1616 + n] - 1) * 3 / this.K[this.L[42] + this.be[2323 + n]];
            this.e(1399 - this.aq, this.an, this.ao);
        }
        if (this.be[1616 + n] > 0) {
            if (this.U == n && this.X >= 0) {
                this.o(this.X, n2, n3, Math.max(this.T, 0), -1);
            }
            if (bl) {
                this.o(253 + ((0x403F & 1 << this.be[2323 + n]) == 0 ? 1 : 0), n2, n3, Math.max(this.T, 0), -1);
            }
        }
    }

    private void a(int n, int n2, int n3, int n4, boolean bl) {
        int n5;
        int n6 = 7;
        this.cG = bl;
        for (n5 = 0; n5 < 3; ++n5) {
            n6 = (byte)(n6 | 1 << this.K[this.L[54 + (this.be[2828 + n] >> n5 & 1)] + n5]);
        }
        for (n5 = this.a.aH[8][n2]; n5 <= this.a.aH[9][n2]; ++n5) {
            if ((n6 & 1 << this.a.aG[13][n5]) == 0) continue;
            int n7 = this.a.aH[10][n5];
            byte by = this.K[this.L[53] + this.a.aG[13][n5]];
            if (by > 0) {
                if (this.be[2323 + n] == 17) continue;
                n7 += this.be[404 + by * 101 + n] - this.be[404 + n];
            }
            if (this.a.aG[12][n5] == 0) {
                this.e(n7, n3 + this.a.aG[10][n5], n4 + this.a.aG[11][n5]);
                continue;
            }
            if (this.a.aG[12][n5] == 1) {
                this.a(n7, n3 + this.a.aG[10][n5], n4 + this.a.aG[11][n5]);
                continue;
            }
            if (this.a.aG[13][n5] <= 2) {
                this.o(n7, n3 + this.a.aG[10][n5], n4 + this.a.aG[11][n5], this.a.ah + n, -1);
                continue;
            }
            if (this.be[2525 + by * 101 + n] > this.a.aH[6][n7] - this.a.aH[5][n7]) continue;
            n6 = (byte)(n6 & ~(1 << this.K[this.L[54] + this.a.aG[13][n5] - 3]));
            this.o(n7, n3 + this.a.aG[10][n5], n4 + this.a.aG[11][n5], this.be[2525 + by * 101 + n], -1);
        }
        this.cG = false;
    }

    private void o(int n, int n2, int n3, int n4, int n5) {
        try {
            int n6 = this.a.aH[5][n] + n4 % (this.a.aH[6][n] - this.a.aH[5][n] + 1);
            if (n == 59) {
                this.cH = n2;
                this.cI = this.b.ai[n5];
            }
            if (this.a.aG[9][n6] == 0) {
                this.e(this.a.aH[7][n6], n2 + this.a.aG[7][n6], n3 + this.a.aG[8][n6]);
            } else {
                this.a(this.a.aH[7][n6], n2 + this.a.aG[7][n6], n3 + this.a.aG[8][n6]);
            }
            this.cH = -1000;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void a(int n, int n2, int n3) {
        if (!this.a.C && n >= 2228) {
            return;
        }
        for (int j = this.a.aH[0][n]; j <= this.a.aH[1][n]; ++j) {
            short s = this.a.aH[2][j];
            if (this.a.aG[6][j] == 0) {
                this.e(s, n2 + this.a.aH[3][j], n3 + this.a.aH[4][j]);
            } else {
                this.a(s, n2 + this.a.aH[3][j], n3 + this.a.aH[4][j]);
            }
            if (j != this.a.aH[0][n] || n < 1854 || n > 1867) continue;
            this.an = n2 + this.a.aH[3][j] + 1;
            this.ao = n3 + this.a.aH[4][j] + 1;
        }
    }

    private void e(int n, int n2, int n3) {
        if (!this.a.C && n >= 2050) {
            return;
        }
        int n4 = this.a.aG[0][n] & 0xFF;
        try {
            if (this.cH > -1000) {
                n3 += (n2 - this.cH) * this.K[this.L[14] + 32 + this.cI] / 100;
                n2 = this.cH + (n2 - this.cH - 15 + (this.a.aG[3][n] & 0xFF) / 2) * this.K[this.L[14] + this.cI] / 100 - (this.a.aG[3][n] & 0xFF) / 2 + 15;
            }
            n2 += 15 + this.bu;
            n3 += 10 + this.bv;
            if (this.a.z && !this.bs) {
                n2 -= this.a.r;
                n3 -= this.a.s;
            }
            switch (n4) {
                case 46: {
                    this.ag[this.ah].setColor(b.a[this.a.aG[5][n] & 0xFF]);
                    e.d(this.ag[this.ah], n2 + (this.a.aG[1][n] & 0xFF), n3 + (this.a.aG[2][n] & 0xFF), n2 + (this.a.aG[3][n] & 0xFF), n3 + (this.a.aG[4][n] & 0xFF));
                    break;
                }
                case 47: {
                    this.ag[this.ah].setColor(b.a[this.a.aG[5][n] & 0xFF]);
                    e.b(this.ag[this.ah], n2 + (this.a.aG[1][n] & 0xFF), n3 + (this.a.aG[2][n] & 0xFF), this.a.aG[3][n] & 0xFF, this.a.aG[4][n] & 0xFF);
                    break;
                }
                case 48: {
                    this.ag[this.ah].setColor(b.a[this.a.aG[5][n] & 0xFF]);
                    e.a(this.ag[this.ah], n2 + (this.a.aG[1][n] & 0xFF), n3 + (this.a.aG[2][n] & 0xFF), this.a.aG[3][n] & 0xFF, this.a.aG[4][n] & 0xFF);
                    break;
                }
                case 49: {
                    this.ag[this.ah].setColor(b.a[this.a.aG[5][n] & 0xFF]);
                    e.b(this.ag[this.ah], n2 + ((this.a.aG[1][n] & 0xFF) << 2), n3 + ((this.a.aG[2][n] & 0xFF) << 2), (this.a.aG[3][n] & 0xFF) << 2, (this.a.aG[4][n] & 0xFF) << 2);
                    break;
                }
                default: {
                    e.a(this.ag[this.ah], this.a.aD[0][n4 + (n4 == 9 && this.cG ? 1 : 0)], this.a.aG[1][n] & 0xFF, this.a.aG[2][n] & 0xFF, n < 1397 || n > 1402 ? this.a.aG[3][n] & 0xFF : this.ap, this.a.aG[4][n] & 0xFF, n2, n3, 20);
                    return;
                }
            }
        }
        catch (Exception exception) {}
    }

    private int f(int n, int n2) {
        int n3;
        int n4 = 0;
        i i2 = new i();
        new i().d = this.a.at[0][n];
        if (n2 == 4) {
            this.cb = this.e[this.J * 3 + 2];
        } else {
            this.cb = this.a.at[1][n] + "41 " + this.a.n.c()[1] + " " + "aow21" + " " + this.cK[n2] + " " + this.h;
            if (n2 == 3) {
                this.cb = this.cb + " ";
                for (n3 = 0; n3 < this.bX; ++n3) {
                    this.cb = this.cb + (char)this.bW[n3];
                }
            }
        }
        i2.c = "";
        for (n3 = 0; n3 < 6; ++n3) {
            i2.c = i2.c + (char)this.cJ[n3];
        }
        i2.c = i2.c + i2.d.toString();
        i2.a(this.a);
        while (i2.e) {
            Thread.yield();
            a.a(1000L);
        }
        this.cL = n4 = i2.f;
        this.a.e = (byte)(this.K[this.L[0] + 37] ^ n4);
        return n4;
    }
}

