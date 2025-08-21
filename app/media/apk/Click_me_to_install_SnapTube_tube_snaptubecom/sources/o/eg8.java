package o;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.BitSet;
/* loaded from: classes4.dex */
public abstract class eg8 {
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static BitSet a = new BitSet(256);

    static {
        for (int i = 97; i <= 122; i++) {
            a.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            a.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            a.set(i3);
        }
        a.set(36);
        a.set(45);
        a.set(95);
        a.set(46);
        a.set(43);
        a.set(63);
        a.set(35);
        a.set(59);
        a.set(37);
        a.set(126);
        a.set(33);
        a.set(42);
        a.set(39);
        a.set(40);
        a.set(41);
        a.set(44);
        a.set(47);
        a.set(58);
        a.set(64);
        a.set(38);
        a.set(61);
    }

    public static String a(String str) {
        OutputStreamWriter outputStreamWriter;
        byte[] byteArray;
        StringBuilder sb = new StringBuilder(str.length());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(10);
        try {
            outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, "UTF8");
        } catch (Exception e) {
            e.printStackTrace();
            outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream);
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (a.get(charAt)) {
                sb.append(charAt);
            } else {
                try {
                    outputStreamWriter.write(charAt);
                    outputStreamWriter.flush();
                    for (byte b2 : byteArrayOutputStream.toByteArray()) {
                        sb.append('%');
                        char[] cArr = b;
                        sb.append(cArr[(b2 & 240) >> 4]);
                        sb.append(cArr[b2 & 15]);
                    }
                    byteArrayOutputStream.reset();
                } catch (IOException unused) {
                    byteArrayOutputStream.reset();
                }
            }
        }
        return sb.toString();
    }
}
