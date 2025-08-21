package o;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public final class c32 implements cy8 {
    public static final c32 a = new c32();

    @Override // o.cy8
    public boolean b(Bitmap bitmap) {
        cr3.f(bitmap, "bitmap");
        return false;
    }

    @Override // o.cy8
    public sc6.a c(MemoryCache$Key memoryCache$Key) {
        cr3.f(memoryCache$Key, "key");
        return null;
    }

    @Override // o.cy8
    public void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z, int i) {
        cr3.f(memoryCache$Key, "key");
        cr3.f(bitmap, "bitmap");
    }

    @Override // o.cy8
    public void a(int i) {
    }
}
