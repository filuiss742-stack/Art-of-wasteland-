/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class aow2
extends MIDlet {
    a a;
    Display b;

    public void startApp() {
        if (this.a != null) {
            this.a.e();
            return;
        }
        this.b = Display.getDisplay((MIDlet)this);
        this.a = new a(this);
        this.a.a();
    }

    public void pauseApp() {
        if (this.a != null) {
            this.a.d();
        }
    }

    public void destroyApp(boolean bl) {
        if (this.a != null) {
            this.a.b();
        }
    }
}

