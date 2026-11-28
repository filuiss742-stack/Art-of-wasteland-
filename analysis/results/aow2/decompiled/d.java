/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public final class d {
    a a;
    byte[] b;
    short[] c;
    byte[][] d;
    byte[] e;
    byte[] f;
    byte[] g;
    byte[] h = new byte[1200];
    byte[] i = new byte[1200];
    short[] j = new short[140];
    byte[] k = new byte[14997];
    byte[] l = new byte[14997];
    short[] m = new short[127];
    byte[] n = new byte[17940];
    byte[] o = new byte[17940];
    short[] p = new short[116];
    int q;
    byte[][] r = new byte[][]{this.h, this.k, this.n};
    byte[][] s = new byte[][]{this.i, this.l, this.o};
    short[][] t = new short[][]{this.j, this.m, this.p};
    String[] u = new String[]{"/s", "/t", "/d"};
    byte[][] v = new byte[13][22];
    byte[][] w = new byte[13][22];
    byte[] x = new byte[13];
    short[] y = new short[13];
    short[] z = new short[13];
    short[] A = new short[13];
    byte B = 0;
    int C;
    InputStream D = null;
    int E;
    int F;
    int G;
    int H;
    int I;
    byte J;
    int K;
    int L;
    int M;
    int N;
    int O;
    int P;
    short[] Q = new short[250];
    short[] R = new short[250];
    int S;
    int T;
    int U;
    int V;
    int W;
    boolean X;
    boolean Y;
    int Z;
    int aa;
    int ab;
    int ac;

    public d(a a2) {
        this.a = a2;
        this.b = this.a.H;
        this.c = this.a.I;
        this.d = new byte[][]{{0, 8, 16, 24, 32, 39, 46, 54, 62, 68, 75, 83, 90, 99, 107, 115, 123}, {0, 9, 17, 25, 33, 41, 49, 59, 67, 75, 83, 90, 98, 106, 114, 122}, {0, 7, 11, 18, 25, 32, 39, 46, 52, 59, 66, 71, 77, 79, 82, 84, 87, 89, 96, 104, 107}, {0, 7, 11, 18, 25, 32, 39, 46, 52, 59, 66, 72, 80, 89, 98, 106, 110, 114}, {0, 4, 7, 11, 15, 19, 23, 27, 31, 35, 39, 43, 46, 50, 54, 58, 62, 66, 70, 74, 78}, {0, 7, 14, 21, 28, 35, 42, 50, 57, 64, 71, 78, 85, 92, 99, 106, 113, 120}, {0, 7, 13, 20, 30, 37, 45, 52, 62, 73, 81, 91, 98, 105, 115, 122}, {0, 8, 18, 25, 33, 42, 50, 58, 68, 76, 88, 96}, {0, 9, 18, 26, 36, 47, 56, 67, 75, 82, 90, 98}};
        this.e = new byte[]{7, 9, 8, 7, 5, 7, 7, 7, 8};
        this.f = new byte[]{0, 7, 16, 24, 31, 0, 7, 14, 21};
        this.g = new byte[]{0, -1, 0, 0, 1, 0, 2, 0, 0};
    }

    final void a(int n) {
        try {
            try {
                this.D = this.getClass().getResourceAsStream("/0" + this.u[n] + "0");
                if (this.D != null) {
                    this.G = 0;
                    this.t[n][0] = 0;
                    this.F = 0;
                    while ((this.E = this.D.read()) != -1) {
                        if (this.E == 124) {
                            ++this.G;
                            this.t[n][this.G] = (short)this.F;
                            continue;
                        }
                        if (this.E == 31) {
                            this.H = 0;
                            while (this.H < this.a.ai.length()) {
                                this.r[n][this.F] = this.b[this.c[133] + (byte)this.a.ai.charAt(this.H)];
                                this.s[n][this.F] = this.b[this.c[134] + (byte)this.a.ai.charAt(this.H)];
                                ++this.H;
                                ++this.F;
                            }
                            --this.F;
                        } else {
                            this.r[n][this.F] = this.b[this.c[133] + this.E];
                            this.s[n][this.F] = this.b[this.c[134] + this.E];
                        }
                        ++this.F;
                    }
                    if (n == 0) {
                        this.q = this.G;
                    }
                }
                this.D.close();
                this.D = null;
            }
            catch (IOException iOException) {
                return;
            }
        }
        catch (Exception exception) {}
    }

    final void a(int n, int n2, int n3, String string, int n4) {
        this.C = 0;
        while (this.C < string.length()) {
            int n5 = string.charAt(this.C);
            if (n5 > 500) {
                n5 -= 848;
            }
            if (n4 < 0 || n5 < 48 || n5 > 57) {
                this.h[this.j[this.q] + this.C] = this.b[this.c[133] + n5];
                this.i[this.j[this.q] + this.C] = this.b[this.c[134] + n5];
            } else {
                this.h[this.j[this.q] + this.C] = this.b[this.c[135] + n4];
                this.i[this.j[this.q] + this.C] = (byte)(n5 - 48 + this.b[this.c[136] + n4]);
            }
            ++this.C;
        }
        this.j[this.q + 1] = (short)(this.j[this.q] + string.length());
        this.a(n, n2, n3, this.q);
    }

    final void a(int n, int n2, int n3, byte[] byArray, int n4, int n5) {
        this.C = 0;
        while (this.C < n4) {
            int n6 = byArray[this.C] & 0xFF;
            if (n5 < 0 || n6 < 48 || n6 > 57) {
                this.h[this.j[this.q] + this.C] = this.b[this.c[133] + n6];
                this.i[this.j[this.q] + this.C] = this.b[this.c[134] + n6];
            } else {
                this.h[this.j[this.q] + this.C] = this.b[this.c[135] + n5];
                this.i[this.j[this.q] + this.C] = (byte)(n6 - 48 + this.b[this.c[136] + n5]);
            }
            ++this.C;
        }
        this.j[this.q + 1] = (short)(this.j[this.q] + n4);
        this.a(n, n2, n3, this.q);
    }

    final void a(int n, int n2, int n3, int n4) {
        this.I = this.B;
        this.x[this.I] = (byte)(this.j[n4 + 1] - this.j[n4]);
        this.y[this.I] = (short)((this.x[this.I] - 1) * 1);
        this.A[this.I] = (short)n;
        this.z[this.I] = (short)n2;
        this.C = 0;
        while (this.C < this.x[this.I]) {
            if (this.J == 126) {
                this.w[this.I][this.C] = this.J;
                int n5 = this.I;
                this.y[n5] = (short)(this.y[n5] - 4);
            } else {
                this.w[this.I][this.C] = this.h[this.j[n4] + this.C];
                this.v[this.I][this.C] = this.i[this.j[n4] + this.C];
                int n6 = this.I;
                this.y[n6] = (short)(this.y[n6] + (this.d[this.w[this.I][this.C] & 0xF][this.v[this.I][this.C] + 1] - this.d[this.w[this.I][this.C] & 0xF][this.v[this.I][this.C]]));
            }
            ++this.C;
        }
        int n7 = this.I;
        this.A[n7] = (short)(this.A[n7] - this.y[this.I] * n3 / 2);
        if (this.I == 1 && this.a.m.aM == 46) {
            this.a.m.bS = this.A[this.I] + this.y[this.I];
            if (this.a.m.bP >= 0) {
                this.a.m.bS -= this.d[this.w[this.I][this.x[this.I] - 1] & 0xF][this.v[this.I][this.x[this.I] - 1] + 1] - this.d[this.w[this.I][this.x[this.I] - 1] & 0xF][this.v[this.I][this.x[this.I] - 1]];
            }
        }
        this.B = (byte)(this.B + 1);
    }

    private int a(String string, Graphics graphics) {
        this.C = 0;
        while (this.C < string.length()) {
            byte by = (byte)string.charAt(this.C);
            this.h[this.j[this.q] + this.C] = this.b[this.c[133] + by];
            this.i[this.j[this.q] + this.C] = this.b[this.c[134] + by];
            ++this.C;
        }
        this.j[this.q + 1] = (short)(this.j[this.q] + string.length());
        return this.a(this.q, graphics);
    }

    private int a(int n, Graphics graphics) {
        int n2 = this.j[n + 1] - this.j[n];
        int n3 = (n2 - 1) * 1;
        this.C = 0;
        while (this.C < n2) {
            n3 += this.d[this.h[this.j[n] + this.C] & 0xF][this.i[this.j[n] + this.C] + 1] - this.d[this.h[this.j[n] + this.C] & 0xF][this.i[this.j[n] + this.C]];
            if (graphics != null) {
                this.N = this.S + (this.K - this.W) * 11 + this.g[this.h[this.j[n] + this.C] & 0xF];
                this.O = this.d[this.h[this.j[n] + this.C] & 0xF][this.i[this.j[n] + this.C] + 1] - this.d[this.h[this.j[n] + this.C] & 0xF][this.i[this.j[n] + this.C]];
                this.P = this.M;
                this.P += 15 + this.a.m.bu;
                this.N += 10 + this.a.m.bv;
                e.a(graphics, this.a.aD[0][36 + (this.h[this.j[n] + this.C] >> 4)], this.d[this.h[this.j[n] + this.C] & 0xF][this.i[this.j[n] + this.C]], this.f[this.h[this.j[n] + this.C] & 0xF], this.O, this.e[this.h[this.j[n] + this.C] & 0xF], this.P, this.N, 20);
                this.M += this.O + 1;
            }
            ++this.C;
        }
        return n3;
    }

    final void a(Graphics graphics) {
        this.K = 0;
        while (this.K < this.B) {
            this.M = this.A[this.K];
            this.L = 0;
            while (this.L < this.x[this.K]) {
                if (this.w[this.K][this.L] == 126) {
                    this.M -= 3;
                } else {
                    this.N = this.z[this.K] + this.g[this.w[this.K][this.L] & 0xF];
                    this.P = this.M;
                    this.P += 15 + this.a.m.bu;
                    this.N += 10 + this.a.m.bv;
                    if (this.a.z && !this.a.m.bs) {
                        this.P -= this.a.r;
                        this.N -= this.a.s;
                    }
                    this.O = this.d[this.w[this.K][this.L] & 0xF][this.v[this.K][this.L] + 1] - this.d[this.w[this.K][this.L] & 0xF][this.v[this.K][this.L]];
                    e.a(graphics, this.a.aD[0][36 + (this.w[this.K][this.L] >> 4)], this.d[this.w[this.K][this.L] & 0xF][this.v[this.K][this.L]], this.f[this.w[this.K][this.L] & 0xF], this.O, this.e[this.w[this.K][this.L] & 0xF], this.P, this.N, 20);
                    this.M += this.O + 1;
                }
                ++this.L;
            }
            ++this.K;
        }
        this.B = 0;
    }

    final void a(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.aa = 0;
        this.V = 0;
        this.T = n5;
        this.Q[0] = this.t[this.T][n6];
        this.ab = 0;
        this.Z = this.t[this.T][n6] & 0xFFFF;
        while (this.Z < (this.t[this.T][n6 + 1] & 0xFFFF)) {
            if (this.r[this.T][this.Z] == 1 && this.s[this.T][this.Z] == 10 && (this.s[this.T][this.Z + 1] < 90 || this.s[this.T][this.Z + 1] >= 112) || this.r[this.T][this.Z] == -1) {
                this.aa = this.Z + 1;
                this.ac = this.ab;
            }
            if (this.r[this.T][this.Z] == 32) {
                ++this.ab;
                switch (this.s[this.T][this.Z]) {
                    case 21: {
                        this.ab += this.a(94 + this.a.m.r, null);
                        break;
                    }
                    case 23: {
                        this.ab += this.a("" + this.a.m.h, null);
                        break;
                    }
                    case 24: {
                        this.ab += this.a("" + this.a.m.cL, null);
                        break;
                    }
                    case 25: {
                        this.ab += this.a("" + -this.a.o.c, null);
                        break;
                    }
                    case 28: {
                        this.ab += this.a(f.f(), null);
                        break;
                    }
                    case 22: {
                        this.ab += this.a(this.a.m.H == 4 ? this.a.m.e[this.a.m.J * 3 + 2] : this.a.at[1][this.a.m.G] + (this.a.m.H == 2 ? "41+" : "41 ") + this.a.m.h + "", null);
                        break;
                    }
                    case 20: {
                        break;
                    }
                    case 26: {
                        this.ab += this.a("" + this.a.au[this.a.m.G], null);
                        break;
                    }
                    case 29: {
                        this.ab += this.a(this.a.at[0][this.a.m.G], null);
                        break;
                    }
                    case 30: {
                        this.ab += this.a(this.a.at[2][this.a.m.G], null);
                        break;
                    }
                    default: {
                        this.ab += this.a("nullissimo", null);
                        break;
                    }
                }
            } else if (this.r[this.T][this.Z] != -1) {
                ++this.ab;
                this.ab += this.d[this.r[this.T][this.Z] & 0xF][this.s[this.T][this.Z] + 1] - this.d[this.r[this.T][this.Z] & 0xF][this.s[this.T][this.Z]];
            }
            if (this.ab > n3 && this.aa > (this.Q[this.V] & 0xFFFF) || this.r[this.T][this.Z] == -1) {
                ++this.V;
                this.Q[this.V] = (short)this.aa;
                this.R[this.V - 1] = (short)(n + (n3 - this.ac) * (n7 & 1) / 2);
                this.Z = this.aa - 1;
                this.ab = 0;
            }
            if (this.r[this.T][this.Z] == 1 && (this.s[this.T][this.Z] == 12 || this.s[this.T][this.Z] == 13)) {
                this.aa = this.Z + 1;
                this.ac = this.ab;
            }
            ++this.Z;
        }
        if (this.ab > 0) {
            ++this.V;
            this.R[this.V - 1] = (short)(n + (n3 - this.ab) * (n7 & 1) / 2);
            this.Q[this.V] = this.t[this.T][n6 + 1];
        }
        this.S = n2 + (n7 == 3 && this.V * 11 < n4 ? (n4 - this.V * 11) / 2 : 0);
        this.U = n4 / 11;
        this.W = 0;
    }

    final void b(Graphics graphics) {
        try {
            this.K = this.W;
            while (this.K < this.W + this.U && this.K < this.V) {
                this.M = this.R[this.K];
                this.L = this.Q[this.K] & 0xFFFF;
                while (this.L < (this.Q[this.K + 1] & 0xFFFF)) {
                    if (this.r[this.T][this.L] != -1) {
                        this.N = this.S + (this.K - this.W) * 11 + this.g[this.r[this.T][this.L] & 0xF];
                        this.P = this.M;
                        this.P += 15 + this.a.m.bu;
                        this.N += 10 + this.a.m.bv;
                        if (this.a.z && !this.a.m.bs) {
                            this.P -= this.a.r;
                            this.N -= this.a.s;
                        }
                        if (this.r[this.T][this.L] == 32) {
                            switch (this.s[this.T][this.L]) {
                                case 21: {
                                    this.a(94 + this.a.m.r, graphics);
                                    break;
                                }
                                case 23: {
                                    this.ab += this.a("" + this.a.m.h, graphics);
                                    break;
                                }
                                case 24: {
                                    this.ab += this.a("" + this.a.m.cL, graphics);
                                    break;
                                }
                                case 25: {
                                    this.ab += this.a("" + -this.a.o.c, graphics);
                                    break;
                                }
                                case 28: {
                                    this.ab += this.a(f.f(), graphics);
                                    break;
                                }
                                case 22: {
                                    this.ab += this.a(this.a.m.H == 4 ? this.a.m.e[this.a.m.J * 3 + 2] : this.a.at[1][this.a.m.G] + (this.a.m.H == 2 ? "41+" : "41 ") + this.a.m.h + "", graphics);
                                    break;
                                }
                                case 20: {
                                    break;
                                }
                                case 26: {
                                    this.ab += this.a("" + this.a.au[this.a.m.G], graphics);
                                    break;
                                }
                                case 29: {
                                    this.ab += this.a(this.a.at[0][this.a.m.G], graphics);
                                    break;
                                }
                                case 30: {
                                    this.ab += this.a(this.a.at[2][this.a.m.G], graphics);
                                    break;
                                }
                                default: {
                                    this.a("nullissimo", graphics);
                                }
                            }
                            ++this.M;
                        } else {
                            this.O = this.d[this.r[this.T][this.L] & 0xF][this.s[this.T][this.L] + 1] - this.d[this.r[this.T][this.L] & 0xF][this.s[this.T][this.L]];
                            e.a(graphics, this.a.aD[0][36 + (this.r[this.T][this.L] >> 4)], this.d[this.r[this.T][this.L] & 0xF][this.s[this.T][this.L]], this.f[this.r[this.T][this.L] & 0xF], this.O, this.e[this.r[this.T][this.L] & 0xF], this.P, this.N, 20);
                            this.M += this.O + 1;
                        }
                    }
                    ++this.L;
                }
                ++this.K;
            }
            this.X = this.W == 0;
            this.Y = this.W + this.U >= this.V;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

