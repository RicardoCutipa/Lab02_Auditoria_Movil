package o;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public final class gq2 implements ar7 {
    public final cy8 b;

    public gq2(cy8 cy8Var) {
        cr3.f(cy8Var, "weakMemoryCache");
        this.b = cy8Var;
    }

    @Override // o.ar7
    public sc6.a c(MemoryCache$Key memoryCache$Key) {
        cr3.f(memoryCache$Key, "key");
        return null;
    }

    @Override // o.ar7
    public void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z) {
        cr3.f(memoryCache$Key, "key");
        cr3.f(bitmap, "bitmap");
        this.b.d(memoryCache$Key, bitmap, z, b.a(bitmap));
    }

    @Override // o.ar7
    public void a(int i) {
    }
}
