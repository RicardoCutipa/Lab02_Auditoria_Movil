package o;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public final class x22 implements ar7 {
    public static final x22 b = new x22();

    @Override // o.ar7
    public sc6.a c(MemoryCache$Key memoryCache$Key) {
        cr3.f(memoryCache$Key, "key");
        return null;
    }

    @Override // o.ar7
    public void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z) {
        cr3.f(memoryCache$Key, "key");
        cr3.f(bitmap, "bitmap");
    }

    @Override // o.ar7
    public void a(int i) {
    }
}
