package o;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public final class vc6 implements ar7 {
    public static final a e = new a(null);
    public final cy8 b;
    public final pa0 c;
    public final c d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements sc6.a {
        public final Bitmap a;
        public final boolean b;
        public final int c;

        public b(Bitmap bitmap, boolean z, int i) {
            cr3.f(bitmap, "bitmap");
            this.a = bitmap;
            this.b = z;
            this.c = i;
        }

        @Override // o.sc6.a
        public boolean a() {
            return this.b;
        }

        @Override // o.sc6.a
        public Bitmap b() {
            return this.a;
        }

        public final int c() {
            return this.c;
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends je4 {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(i);
            this.b = i;
        }

        @Override // o.je4
        /* renamed from: b */
        public void entryRemoved(boolean z, MemoryCache$Key memoryCache$Key, b bVar, b bVar2) {
            cr3.f(memoryCache$Key, "key");
            cr3.f(bVar, "oldValue");
            if (!vc6.this.c.b(bVar.b())) {
                vc6.this.b.d(memoryCache$Key, bVar.b(), bVar.a(), bVar.c());
            }
        }

        @Override // o.je4
        /* renamed from: c */
        public int sizeOf(MemoryCache$Key memoryCache$Key, b bVar) {
            cr3.f(memoryCache$Key, "key");
            cr3.f(bVar, "value");
            return bVar.c();
        }
    }

    public vc6(cy8 cy8Var, pa0 pa0Var, int i, hb4 hb4Var) {
        cr3.f(cy8Var, "weakMemoryCache");
        cr3.f(pa0Var, "referenceCounter");
        this.b = cy8Var;
        this.c = pa0Var;
        this.d = new c(i);
    }

    @Override // o.ar7
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                f();
            } else if (10 <= i && i < 20) {
                this.d.trimToSize(h() / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.ar7
    public synchronized sc6.a c(MemoryCache$Key memoryCache$Key) {
        cr3.f(memoryCache$Key, "key");
        return (sc6.a) this.d.get(memoryCache$Key);
    }

    @Override // o.ar7
    public synchronized void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z) {
        cr3.f(memoryCache$Key, "key");
        cr3.f(bitmap, "bitmap");
        int a2 = o.b.a(bitmap);
        if (a2 > g()) {
            if (((b) this.d.remove(memoryCache$Key)) == null) {
                this.b.d(memoryCache$Key, bitmap, z, a2);
            }
            return;
        }
        this.c.c(bitmap);
        this.d.put(memoryCache$Key, new b(bitmap, z, a2));
    }

    public synchronized void f() {
        this.d.trimToSize(-1);
    }

    public int g() {
        return this.d.maxSize();
    }

    public int h() {
        return this.d.size();
    }
}
