package o;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public interface ar7 {
    public static final a a = a.a;

    /* loaded from: classes.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        public final ar7 a(cy8 cy8Var, pa0 pa0Var, int i, hb4 hb4Var) {
            cr3.f(cy8Var, "weakMemoryCache");
            cr3.f(pa0Var, "referenceCounter");
            if (i > 0) {
                return new vc6(cy8Var, pa0Var, i, hb4Var);
            }
            if (cy8Var instanceof bd6) {
                return new gq2(cy8Var);
            }
            return x22.b;
        }
    }

    void a(int i);

    sc6.a c(MemoryCache$Key memoryCache$Key);

    void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z);
}
