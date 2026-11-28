/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.PlayerListener
 *  javax.microedition.media.control.VolumeControl
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public final class c
implements PlayerListener {
    VolumeControl a;
    Player b;

    public c(String string, String string2) {
        try {
            InputStream inputStream = this.getClass().getResourceAsStream(string);
            this.b = Manager.createPlayer((InputStream)inputStream, (String)string2);
            this.b.realize();
            this.b.addPlayerListener((PlayerListener)this);
            this.b(127);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void d() {
        try {
            if (this.b == null) {
                return;
            }
            if (this.b.getState() == 300) {
                this.a();
            }
            if (this.b.getState() != 400) {
                this.b.prefetch();
                this.b.start();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void a() {
        try {
            if (this.b == null) {
                return;
            }
            if (this.b.getState() == 400) {
                this.b.setMediaTime(0L);
                this.b.stop();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final int b() {
        if (this.b == null) {
            return -1;
        }
        return this.b.getState();
    }

    final void c() {
        if (this.b == null) {
            return;
        }
        if (this.b.getState() != 0) {
            this.b.close();
        }
    }

    private void b(int n) {
        try {
            if (this.b == null) {
                return;
            }
            this.b.setLoopCount(n);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void a(int n) {
        try {
            if (this.b == null) {
                return;
            }
            this.a = (VolumeControl)this.b.getControl("VolumeControl");
            if (n != 0) {
                this.a.setLevel(n * 20);
                if (this.b.getState() != 400) {
                    this.d();
                }
                return;
            }
            this.a();
        }
        catch (Exception exception) {}
    }

    public final void playerUpdate(Player player, String string, Object object) {
        if (string.equals("deviceUnavailable")) {
            this.a();
            System.currentTimeMillis();
        }
        if (string.equals("deviceAvailable")) {
            this.d();
        }
    }
}

