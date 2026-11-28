/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.ConnectionNotFoundException
 *  javax.microedition.io.Connector
 *  javax.wireless.messaging.Message
 *  javax.wireless.messaging.MessageConnection
 */
import java.io.IOException;
import java.io.InterruptedIOException;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;

public final class i
implements Runnable {
    public a a;
    public Thread b;
    private MessageConnection g;
    String c;
    public String d = "";
    public boolean e;
    int f = 0;

    final int a(a a2) {
        this.a = a2;
        if (this.b == null) {
            this.f = this.a.b;
            this.e = true;
            this.b = new Thread(this);
            this.b.start();
        } else {
            this.f = 10;
        }
        return this.f;
    }

    public final void run() {
        if (this.g == null) {
            try {
                this.g = (MessageConnection)Connector.open((String)this.c);
            }
            catch (ConnectionNotFoundException connectionNotFoundException) {
                this.f = 3;
                this.e = false;
                return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.f = 1;
                this.e = false;
                return;
            }
            catch (IOException iOException) {
                this.f = 2;
                this.e = false;
                return;
            }
            catch (SecurityException securityException) {
                this.f = 4;
                this.e = false;
                return;
            }
        }
        try {
            this.a.m.a(this.g);
            this.g.send((Message)this.a.m.d());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.f = 5;
            this.e = false;
            return;
        }
        catch (InterruptedIOException interruptedIOException) {
            this.f = 6;
            this.e = false;
            return;
        }
        catch (NullPointerException nullPointerException) {
            this.f = 7;
            this.e = false;
            return;
        }
        catch (SecurityException securityException) {
            this.f = 8;
            this.e = false;
            return;
        }
        catch (IOException iOException) {
            this.f = 9;
            this.e = false;
            return;
        }
        try {
            this.g.close();
        }
        catch (Exception exception) {
            this.f = 11;
        }
        this.e = false;
    }
}

