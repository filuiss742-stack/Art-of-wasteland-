/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
import java.io.InputStream;
import javax.microedition.midlet.MIDlet;

public final class f {
    MIDlet a;
    String[] b;
    String c = "http://wap.gear-games.com/";
    String d;
    String e;
    String f;
    String[] g = new String[]{"1161", "731131", "2.99 ye"};
    String[] h;
    boolean i = true;
    boolean j = true;
    int k;
    String l;

    public f(MIDlet mIDlet) {
        this.a = mIDlet;
        this.b = new String[]{"\u0424\u0443\u0442\u0431\u043e\u043b\u044c\u043d\u044b\u0439 \u043c\u0435\u043d\u0435\u0434\u0436\u0435\u0440", "", "07", "\u041f\u0435\u0440\u0432\u043e\u0431\u044b\u0442\u043d\u044b\u0435 \u0412\u043e\u0439\u043d\u044b", "", "00", "\u041f\u0435\u0440\u0432\u043e\u0431\u044b\u0442\u043d\u044b\u0439 \u041f\u0430\u0440\u043a", "", "02", "\u041a\u0430\u0440\u0442\u0430 \u041c\u043e\u0441\u043a\u0432\u044b \u0438 \u041c\u0435\u0442\u0440\u043e", "", "03", "\u041a\u0430\u0440\u0442\u0430 \u041f\u0438\u0442\u0435\u0440\u0430 \u0438 \u041c\u0435\u0442\u0440\u043e", "", "04"};
    }

    public final boolean a() {
        this.i();
        return false;
    }

    public static byte b() {
        return 0;
    }

    public final String[] c() {
        return this.g;
    }

    public final String[] d() {
        return this.b;
    }

    public final String e() {
        return this.d;
    }

    public static String f() {
        return "wap.gear-games.com";
    }

    public static boolean g() {
        return true;
    }

    private void i() {
        int n;
        this.j();
        try {
            this.d = this.a.getAppProperty("Wap-Link");
        }
        catch (Exception exception) {}
        try {
            this.a.getAppProperty("Short-Number");
            this.a.getAppProperty("Payment-Text");
            this.f = this.a.getAppProperty("Code");
        }
        catch (Exception exception) {}
        try {
            this.a.getAppProperty("Partner-Code");
        }
        catch (Exception exception) {}
        boolean bl = false;
        this.g[0] = Integer.toString(1161);
        this.g[1] = this.f == null ? "gg" : this.f;
        for (n = 0; n < this.b.length / 3; ++n) {
            this.b[n * 3 + 1] = this.g[0];
            this.b[n * 3 + 2] = "610" + this.b[n * 3 + 2] + " " + (this.f == null || this.f.equals("replaced_partner") ? "gg" : this.f) + " " + "aow21";
        }
        this.e = this.d = this.c;
        if (this.d == null || this.d.length() < 2) {
            this.d = this.c;
        }
        if (this.e == null || this.e.length() < 2) {
            this.e = "Skachal zdes' horoshie igri i poleznie prilojeniya - http://wap.gear-games.com/";
        }
        if (this.g[0] == null || this.g[1] == null || this.g[0].length() < 2 || this.g[1].length() < 2) {
            this.g[0] = Integer.toString(1161);
            this.g[1] = "gg";
        }
        if (this.g[2] == null || this.g[2].length() < 2) {
            this.g[2] = "2.99 ye";
        }
        if (this.b[2] == null || this.b[2].length() < 2) {
            this.b[2] = "07";
            this.b[5] = "00";
            this.b[8] = "02";
            this.b[11] = "03";
            this.b[14] = "04";
            for (n = 0; n < this.b.length / 3; ++n) {
                this.b[n * 3 + 1] = Integer.toString(1161);
                this.b[n * 3 + 2] = "610" + this.b[n * 3 + 2] + " " + "gg" + " " + "aow21";
            }
        }
    }

    private void j() {
        int n;
        int n2;
        Object object;
        try {
            object = null;
            n2 = 0;
            String string = "";
            String string2 = "MIDlet-Jar-URL";
            n = "MIDlet-Jar-URL".length();
            object = this.getClass().getResourceAsStream("/META-INF/MANIFEST.MF");
            if (object != null) {
                while ((n2 = ((InputStream)object).read()) != -1) {
                    if (n2 == 10) {
                        if (string.length() > n && string.substring(0, n).equals(string2)) {
                            this.i = false;
                        }
                        string = "";
                        continue;
                    }
                    string = string + (char)(n2 & 0xFF);
                }
                ((InputStream)object).close();
            } else {
                this.i = true;
            }
        }
        catch (Exception exception) {
            this.i = true;
        }
        object = "";
        n2 = 0;
        this.j = false;
        try {
            object = this.a.getAppProperty("MIDlet-Jar-URL").toLowerCase();
            n2 = ((String)object).length();
        }
        catch (Exception exception) {}
        if (this.h != null) {
            for (int j = 0; j < this.h.length; ++j) {
                int n3 = this.h[j].length() + 1;
                for (n = 0; n < n2 - n3; ++n) {
                    if (!((String)object).substring(n, n + n3).equals(this.h[j] + "/")) continue;
                    for (int k = 1; k < n; ++k) {
                        if (((String)object).charAt(k) != '/' || ((String)object).charAt(k - 1) == '/' || ((String)object).charAt(k - 1) == ':') continue;
                        return;
                    }
                    this.j = true;
                    return;
                }
            }
        }
    }

    final boolean a(int n) {
        String string = System.getProperty("microedition.platform");
        String string2 = System.getProperty("video.encodings");
        String string3 = (string == null ? "" : string) + (string2 == null ? "" : string2);
        this.k = 0;
        for (int j = 0; j < string3.length(); ++j) {
            this.k ^= string3.charAt(j) << j % 24;
        }
        return this.k == n;
    }

    final int h() {
        this.l = this.a.getAppProperty("MIDlet-Version");
        return Integer.parseInt(this.l.substring(0, 1) + this.l.substring(2, 3) + this.l.substring(4, 6));
    }
}

