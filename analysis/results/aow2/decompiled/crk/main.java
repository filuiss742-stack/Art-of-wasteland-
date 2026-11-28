/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
package crk;

import crk.canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public class main
extends MIDlet
implements CommandListener {
    public canvas mycanvas;
    Command e = new Command("\u0412\u044b\u0445\u043e\u0434", 7, 0);
    public Display disp;

    public void startApp() {
        try {
            this.mycanvas = new canvas();
            this.mycanvas.start();
            this.mycanvas.addCommand(this.e);
            this.mycanvas.setCommandListener(this);
            Display.getDisplay((MIDlet)this).setCurrent((Displayable)this.mycanvas);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void pauseApp() {
    }

    public void destroyApp(boolean unconditional) {
    }

    public void commandAction(Command c2, Displayable d2) {
        if (c2 == this.e) {
            this.destroyApp(false);
            this.notifyDestroyed();
        }
    }
}

