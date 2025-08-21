package o;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class rn5 {
    public static byte[] a(File file, int i) {
        ByteBuffer byteBuffer;
        Map b = b(file);
        if (b == null || (byteBuffer = (ByteBuffer) b.get(Integer.valueOf(i))) == null) {
            return null;
        }
        return c(byteBuffer);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
        if (r1 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map b(java.io.File r3) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L31
            java.lang.String r2 = "r"
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L31
            java.nio.channels.FileChannel r3 = r1.getChannel()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            o.pl5 r2 = o.dm.b(r3)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            java.lang.Object r2 = r2.a()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            java.util.Map r0 = o.dm.f(r2)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            if (r3 == 0) goto L1f
            r3.close()     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L4c
        L1f:
            r1.close()     // Catch: java.lang.Throwable -> L4c
            goto L4c
        L23:
            r2 = move-exception
            goto L35
        L25:
            goto L42
        L27:
            r2 = move-exception
            r3 = r0
            goto L35
        L2a:
            r3 = r0
            goto L42
        L2d:
            r2 = move-exception
            r3 = r0
            r1 = r3
            goto L35
        L31:
            r3 = r0
            r1 = r3
            goto L42
        L35:
            if (r3 == 0) goto L3c
            r3.close()     // Catch: java.io.IOException -> L3b
            goto L3c
        L3b:
        L3c:
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.io.IOException -> L41
        L41:
            throw r2     // Catch: java.lang.Throwable -> L4c
        L42:
            if (r3 == 0) goto L49
            r3.close()     // Catch: java.io.IOException -> L48
            goto L49
        L48:
        L49:
            if (r1 == 0) goto L4c
            goto L1f
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.rn5.b(java.io.File):java.util.Map");
    }

    public static byte[] c(ByteBuffer byteBuffer) {
        byte[] array = byteBuffer.array();
        int arrayOffset = byteBuffer.arrayOffset();
        return Arrays.copyOfRange(array, byteBuffer.position() + arrayOffset, arrayOffset + byteBuffer.limit());
    }

    public static String d(File file, int i) {
        byte[] a = a(file, i);
        if (a == null) {
            return null;
        }
        try {
            return new String(a, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
