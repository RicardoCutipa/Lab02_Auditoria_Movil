package com.pgl.ssdk;

import java.io.BufferedInputStream;
/* loaded from: classes3.dex */
public class d0 {
    private static void a(byte[] bArr, int i, byte[] bArr2) {
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % bArr2.length]);
        }
    }

    private static String a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception unused) {
            }
        } while (read >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x007a, code lost:
        if (r1 == null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.lang.String r5) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L52
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L52
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            byte[] r5 = r5.getBytes()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r2.write(r5)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r5 = 10
            r2.write(r5)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r2.flush()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r2.close()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r1.waitFor()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            java.lang.String r0 = a(r3)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r2.close()     // Catch: java.io.IOException -> L39
        L39:
            r3.close()     // Catch: java.io.IOException -> L7d
            goto L7d
        L3d:
            r5 = move-exception
            goto L41
        L3f:
            goto L6c
        L41:
            r0 = r2
            goto L55
        L43:
            r5 = move-exception
            goto L47
        L45:
            goto L49
        L47:
            r3 = r0
            goto L41
        L49:
            r3 = r0
            goto L6c
        L4b:
            r5 = move-exception
            goto L54
        L4d:
            goto L6a
        L4f:
            r5 = move-exception
            r1 = r0
            goto L54
        L52:
            goto L69
        L54:
            r3 = r0
        L55:
            if (r0 == 0) goto L5c
            r0.close()     // Catch: java.io.IOException -> L5b
            goto L5c
        L5b:
        L5c:
            if (r3 == 0) goto L63
            r3.close()     // Catch: java.io.IOException -> L62
            goto L63
        L62:
        L63:
            if (r1 == 0) goto L68
            r1.destroy()
        L68:
            throw r5
        L69:
            r1 = r0
        L6a:
            r2 = r0
            r3 = r2
        L6c:
            if (r2 == 0) goto L73
            r2.close()     // Catch: java.io.IOException -> L72
            goto L73
        L72:
        L73:
            if (r3 == 0) goto L7a
            r3.close()     // Catch: java.io.IOException -> L79
            goto L7a
        L79:
        L7a:
            if (r1 != 0) goto L7d
            goto L80
        L7d:
            r1.destroy()
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.d0.a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dd, code lost:
        if (r9.length() == 0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String a(android.content.Context r9) {
        /*
            r0 = 0
            java.lang.Class<com.pgl.ssdk.d0> r1 = com.pgl.ssdk.d0.class
            monitor-enter(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld5
            r2.<init>()     // Catch: java.lang.Throwable -> Ld5
            java.io.File r3 = r9.getFilesDir()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Throwable -> Ld5
            r2.append(r3)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = "/dic"
            r2.append(r3)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Ld5
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> Ld5
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Ld5
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> Ld5
            if (r3 == 0) goto L50
            java.lang.String r3 = "chmod 777 "
            java.lang.String r4 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> Ld5
            a(r3)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = a(r2)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r4 = "chmod 600 "
            java.lang.String r5 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r4 = r4.concat(r5)     // Catch: java.lang.Throwable -> Ld5
            a(r4)     // Catch: java.lang.Throwable -> Ld5
            if (r3 == 0) goto L50
            int r4 = r3.length()     // Catch: java.lang.Throwable -> Ld5
            if (r4 <= 0) goto L50
            monitor-exit(r1)
            return r3
        L50:
            android.content.res.Resources r9 = r9.getResources()     // Catch: java.lang.Throwable -> Ld5
            android.content.res.AssetManager r9 = r9.getAssets()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = "dic"
            java.io.InputStream r9 = r9.open(r3)     // Catch: java.lang.Throwable -> Ld5
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> Ld5
            r3.<init>()     // Catch: java.lang.Throwable -> Ld5
            r4 = 4096(0x1000, float:5.74E-42)
            byte[] r5 = new byte[r4]     // Catch: java.lang.Throwable -> Ld5
        L67:
            int r6 = r9.read(r5, r0, r4)     // Catch: java.lang.Throwable -> Ld5
            r7 = -1
            if (r6 == r7) goto L83
            java.lang.String r7 = "dic"
            java.lang.String r8 = "UTF-8"
            java.nio.charset.Charset r8 = java.nio.charset.Charset.forName(r8)     // Catch: java.lang.Throwable -> Ld5
            byte[] r7 = r7.getBytes(r8)     // Catch: java.lang.Throwable -> Ld5
            a(r5, r6, r7)     // Catch: java.lang.Throwable -> Ld5
            r3.write(r5, r0, r6)     // Catch: java.lang.Throwable -> Ld5
            goto L67
        L81:
            r9 = move-exception
            goto Le3
        L83:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Ld5
            r9.<init>(r2)     // Catch: java.lang.Throwable -> Ld5
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Throwable -> Ld5
            r9.write(r3)     // Catch: java.lang.Throwable -> Ld5
            r9.close()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r9 = "chmod 777 "
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r9 = r9.concat(r3)     // Catch: java.lang.Throwable -> Ld5
            a(r9)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r9 = a(r2)     // Catch: java.lang.Throwable -> Ld5
            if (r9 == 0) goto Lab
            int r3 = r9.length()     // Catch: java.lang.Throwable -> Ld5
            if (r3 != 0) goto Lc7
        Lab:
            java.io.RandomAccessFile r9 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = "rw"
            r9.<init>(r2, r3)     // Catch: java.lang.Throwable -> Ld5
            r3 = 1
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r4 = 2
            r3[r0] = r4     // Catch: java.lang.Throwable -> Ld5
            r4 = 16
            r9.seek(r4)     // Catch: java.lang.Throwable -> Ld5
            r9.write(r3)     // Catch: java.lang.Throwable -> Ld5
            r9.close()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r9 = a(r2)     // Catch: java.lang.Throwable -> Ld5
        Lc7:
            java.lang.String r0 = "chmod 600 "
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Throwable -> Ld5
            a(r0)     // Catch: java.lang.Throwable -> Ld5
            goto Ld7
        Ld5:
            java.lang.String r9 = "0[<!>]EXCEPTION[<!>]"
        Ld7:
            if (r9 == 0) goto Ldf
            int r0 = r9.length()     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto Le1
        Ldf:
            java.lang.String r9 = "0[<!>]ERROR[<!>]"
        Le1:
            monitor-exit(r1)
            return r9
        Le3:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L81
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.d0.a(android.content.Context):java.lang.String");
    }
}
