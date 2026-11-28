/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.MediaException
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class a {
    private static Player a;
    private static VolumeControl a;
    private Player b;

    public a(String string, String string2) {
        try {
            InputStream inputStream = this.getClass().getResourceAsStream("/sound/" + string);
            this.b = Manager.createPlayer((InputStream)inputStream, (String)string2);
            this.b.realize();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void a() {
        try {
            if (this.b == null || !c.z) {
                return;
            }
            if (a != null && a.getState() == 300) {
                a.stop();
            }
            this.b.start();
            a = this.b;
            return;
        }
        catch (MediaException mediaException) {
            return;
        }
    }

    public final void b() {
        try {
            if (this.b == null) {
                return;
            }
            if (a != null) {
                a.stop();
            }
            a = null;
            return;
        }
        catch (MediaException mediaException) {
            return;
        }
    }

    public final void c() {
        try {
            if (this.b == null) {
                return;
            }
            this.b.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void a(byte by) {
        try {
            if (this.b == null) {
                return;
            }
            this.b.setLoopCount((int)by);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b(byte by) {
        try {
            if (this.b == null) {
                return;
            }
            a = (VolumeControl)this.b.getControl("VolumeControl");
            a.setLevel((int)by);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

