package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.aa;
import com.mbridge.msdk.e.a.z;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes2.dex */
final class h {

    /* loaded from: classes2.dex */
    public static class a {
        private final String a;
        private final z b;

        private a(String str, z zVar) {
            this.a = str;
            this.b = zVar;
        }
    }

    public static byte[] a(InputStream inputStream, int i, c cVar) throws IOException {
        byte[] bArr;
        j jVar = new j(cVar, i);
        try {
            bArr = cVar.a(1024);
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    jVar.write(bArr, 0, read);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            aa.a("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    cVar.a(bArr);
                    jVar.close();
                    throw th;
                }
            }
            byte[] byteArray = jVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                aa.a("Error occurred when closing InputStream", new Object[0]);
            }
            cVar.a(bArr);
            jVar.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArr = null;
        }
    }
}
