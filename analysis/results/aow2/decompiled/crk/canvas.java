/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.rms.RecordStore
 */
package crk;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.rms.RecordStore;

public class canvas
extends Canvas
implements Runnable {
    byte[][] maps1 = new byte[][]{{0, 1, 4, -63, -16, -18, -28}, {0, 2, 8, -62, 32, -22, -18, -21, -4, -10, -27}, {0, 3, 7, -62, -18, -16, -18, -19, -22, -32}, {0, 4, 17, -49, -16, -24, -22, -32, -25, -32, -19, -18, 32, -30, -5, -26, -24, -14, -4, 33}, {0, 5, 12, -40, -27, -15, -14, -4, 32, -20, -18, -15, -14, -18, -30}, {0, 6, 11, -46, -16, -18, -17, -32, 32, -30, -18, -23, -19, -5}, {0, 7, 14, -49, -16, -18, -16, -5, -30, 32, -31, -21, -18, -22, -32, -28, -5}, {0, 8, 11, -52, -32, -21, -5, -23, 32, -22, -16, -27, -15, -14}, {0, 9, 10, -60, -30, -32, 32, -31, -27, -16, -27, -29, -32}, {0, 10, 12, -62, -16, -32, -29, 32, -13, 32, -30, -18, -16, -18, -14}, {0, 11, 15, -50, -17, -27, -16, -32, -10, -24, -1, 32, -60, -27, -21, -4, -14, -32}, {0, 12, 15, -47, -17, -32, -15, -14, -24, 32, -48, -18, -28, -26, -27, -16, -15, -32}, {0, 13, 12, -54, -32, -19, -4, -18, -19, 32, -49, -32, -13, -22, -32}, {0, 14, 12, -50, -15, -14, -16, -18, -30, 45, -41, -27, -16, -27, -17}, {0, 15, 8, -60, -30, -32, 32, -17, -13, -14, -24}};
    int count1;
    byte[] str = new byte[]{-48, -102, -48, -80, -47, -128, -47, -126, -47, -117, 32, -48, -76, -48, -66, -48, -79, -48, -80, -48, -78, -48, -69, -48, -75, -48, -67, -47, -117};
    byte[] str1 = new byte[]{85, 84, 70, 45, 56};
    byte[] str2 = new byte[]{-48, -95, -48, -66, -48, -78, -48, -75, -47, -126, -47, -125, -47, -114, 32, -48, -65, -48, -66, -47, -127, -48, -75, -47, -126, -48, -72, -47, -126, -47, -116, 32, -47, -127, -48, -80, -48, -71, -47, -126};
    byte[] str3 = new byte[]{119, 97, 112, 46, 107, 111, 110, 111, 110, 46, 109, 111, 98, 105};

    public void start() {
        try {
            RecordStore m_acRecordStore;
            this.count1 = 15;
            byte[] b2 = null;
            if (!this.loadRMSCrack()) {
                int j;
                for (int i2 = 0; i2 < this.count1; ++i2) {
                    DataInputStream di = new DataInputStream("a".getClass().getResourceAsStream("/map" + (i2 + 1)));
                    b2 = new byte[di.available()];
                    di.read(b2);
                    di.close();
                    String s = i2 < 10 ? "0" + i2 : String.valueOf(i2);
                    m_acRecordStore = RecordStore.openRecordStore((String)("aow21" + s), (boolean)true);
                    if (m_acRecordStore.getNumRecords() == 0) {
                        m_acRecordStore.addRecord(b2, 0, b2.length);
                    }
                    m_acRecordStore.closeRecordStore();
                }
                m_acRecordStore = RecordStore.openRecordStore((String)"aow212", (boolean)true);
                b2 = new byte[m_acRecordStore.getSize()];
                m_acRecordStore.getRecord(1, b2, 0);
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream dos = new DataOutputStream(baos);
                dos.write(b2, 0, 21);
                for (j = 0; j < this.count1; ++j) {
                    dos.write(this.maps1[j]);
                }
                for (j = 100; j > this.count1; --j) {
                    dos.writeShort(65535);
                }
                dos.write(b2, 221, b2.length - 221);
                b2 = new byte[baos.size()];
                b2 = baos.toByteArray();
                m_acRecordStore.setRecord(1, b2, 0, b2.length);
                m_acRecordStore.closeRecordStore();
                this.createRMSCrack();
            }
            m_acRecordStore = RecordStore.openRecordStore((String)"aow212", (boolean)true);
            b2 = new byte[m_acRecordStore.getSize()];
            m_acRecordStore.getRecord(1, b2, 0);
            b2[14] = 2;
            m_acRecordStore.setRecord(1, b2, 0, b2.length);
            m_acRecordStore.closeRecordStore();
        }
        catch (Exception ex) {
            System.out.println("fuck");
        }
    }

    private boolean loadRMSCrack() {
        try {
            RecordStore recordstore = RecordStore.openRecordStore((String)"crack21", (boolean)true);
            byte[] abyte0 = recordstore.getRecord(1);
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            DataInputStream datainputstream = new DataInputStream(bytearrayinputstream);
            datainputstream.readBoolean();
            recordstore.closeRecordStore();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private boolean createRMSCrack() {
        Object recordstore = null;
        boolean flag = false;
        try {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);
            dataoutputstream.writeBoolean(true);
            byte[] abyte0 = bytearrayoutputstream.toByteArray();
            dataoutputstream.close();
            RecordStore recordstore1 = RecordStore.openRecordStore((String)"crack21", (boolean)true);
            recordstore1.addRecord(abyte0, 0, abyte0.length);
            recordstore1.closeRecordStore();
        }
        catch (Exception exception1) {
            return false;
        }
        return true;
    }

    public void paint(Graphics g2) {
        g2.setColor(0xFFFFFF);
        g2.fillRect(0, 0, 320, 320);
        g2.setColor(0);
        try {
            g2.drawString(new String(this.str, new String(this.str1)), 5, 5, 0);
            g2.drawString(new String(this.str2, new String(this.str1)), 5, 5 + g2.getFont().getHeight() + 2, 0);
            g2.drawString(new String(this.str3, new String(this.str1)), 5, 5 + (g2.getFont().getHeight() + 2) * 2, 0);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void run() {
        while (true) {
            try {
                while (true) {
                    Thread.sleep(20L);
                }
            }
            catch (InterruptedException interruptedException) {
                continue;
            }
            break;
        }
    }
}

