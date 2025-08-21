package o;

import java.io.InputStream;
/* loaded from: classes5.dex */
public abstract class fd3 {
    public static void a(InputStream inputStream, byte[] bArr, Object obj, vu6 vu6Var, boolean z) {
        fu0 fu0Var = new fu0(inputStream, bArr, z);
        vu6Var.mergeFrom(fu0Var, obj);
        fu0Var.e(0);
    }
}
