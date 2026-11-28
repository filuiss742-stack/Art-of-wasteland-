/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.HttpConnection
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

public final class h
implements Runnable {
    e a;
    private HttpConnection i = null;
    private InputStream j = null;
    private OutputStream k = null;
    byte b;
    byte c;
    byte[] d;
    int e;
    byte[] f = new byte[14];
    int g;
    boolean h;

    public final void run() {
        this.b();
    }

    final void a(byte by) {
        this.h = false;
        this.b = by;
        this.c = (byte)2;
        new Thread(this).start();
    }

    /*
     * Exception decompiling
     */
    private void b() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void c() throws Exception {
        String string = "http://gear-games.com/srv/srv.php";
        String string2 = "" + this.e;
        String string3 = "" + this.a.h;
        String string4 = "0";
        String string5 = "" + this.a.a.ar;
        String string6 = "0";
        String string7 = null;
        String string8 = "" + this.a.a.aj;
        String string9 = "";
        for (int j = 0; j < this.f.length; ++j) {
            this.f[j] = (byte)((byte)string.charAt(j + 7) ^ this.a.h >> 8 * (j % 4));
        }
        String string10 = "";
        if (this.e == 2) {
            string7 = "" + this.a.ck[this.a.aI];
            string10 = "&did=" + string7;
        } else if (this.e != 3 && this.e == 4) {
            for (int j = 0; j < this.a.bX; ++j) {
                string9 = string9 + (char)this.a.bW[j];
            }
            string10 = "&score=" + string9;
        }
        String string11 = string + "?act=" + string2 + "&mid=" + string3 + "&game=" + string4 + "&num=" + string5 + "&ver=" + string8 + "&chan=" + string6 + string10;
        this.i = (HttpConnection)Connector.open((String)string11);
        if (this.h) {
            return;
        }
        this.c = 1;
        this.i.setRequestMethod("POST");
        this.i.setRequestProperty("Connection", "close");
        this.i.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        this.i.setRequestProperty("User-Agent", h.e());
        this.j = this.i.openInputStream();
        int n = this.j.read() << 24 | this.j.read() << 16 | this.j.read() << 8 | this.j.read();
        this.d = new byte[n];
        this.g = 0;
        for (int j = 0; j < n; ++j) {
            if (this.h) {
                return;
            }
            this.d[j] = (byte)this.d();
        }
        this.a.cd = this.d[0];
        this.a.cf = 1;
        this.a.ce = 0;
        this.a.cn = 0;
        this.a.g();
    }

    private int d() {
        int n = 0;
        try {
            n = this.j.read() ^ this.f[this.g];
            this.g = (this.g + 1) % this.f.length;
        }
        catch (IOException iOException) {}
        return n;
    }

    final void a() {
        this.h = true;
        Thread.yield();
        try {
            if (this.i != null) {
                this.i.close();
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    private static String e() {
        String string = System.getProperty("microedition.platform");
        if (string != null) {
            return string + " " + "aow21";
        }
        return "aow21";
    }
}

