/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Wasteland
extends MIDlet {
    private c a;
    private b a;

    public final void startApp() {
        if (this.a == null) {
            this.a = new c(this);
            this.a.setFullScreenMode(true);
            this.a = new b();
            this.a.j = this.a.a();
            this.a.k = this.a.b();
            this.a.z();
        } else {
            this.a.e = false;
        }
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)this.a);
    }

    public final void pauseApp() {
        this.a.e = true;
    }

    public final void destroyApp(boolean bl) {
        if (this.a != null) {
            this.a.B();
        }
    }
}

