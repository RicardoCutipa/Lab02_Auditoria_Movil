package o;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class lc6 implements pa0 {
    public static final a e = new a(null);
    public static final Handler f = new Handler(Looper.getMainLooper());
    public final cy8 a;
    public final ma0 b;
    public final ji7 c;
    public int d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final WeakReference a;
        public int b;
        public boolean c;

        public b(WeakReference weakReference, int i, boolean z) {
            cr3.f(weakReference, "bitmap");
            this.a = weakReference;
            this.b = i;
            this.c = z;
        }

        public final WeakReference a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final void d(int i) {
            this.b = i;
        }

        public final void e(boolean z) {
            this.c = z;
        }
    }

    public lc6(cy8 cy8Var, ma0 ma0Var, hb4 hb4Var) {
        cr3.f(cy8Var, "weakMemoryCache");
        cr3.f(ma0Var, "bitmapPool");
        this.a = cy8Var;
        this.b = ma0Var;
        this.c = new ji7();
    }

    public static final void g(lc6 lc6Var, Bitmap bitmap) {
        cr3.f(lc6Var, "this$0");
        cr3.f(bitmap, "$bitmap");
        lc6Var.b.b(bitmap);
    }

    @Override // o.pa0
    public synchronized void a(Bitmap bitmap, boolean z) {
        try {
            cr3.f(bitmap, "bitmap");
            int identityHashCode = System.identityHashCode(bitmap);
            if (z) {
                if (i(identityHashCode, bitmap) == null) {
                    this.c.m(identityHashCode, new b(new WeakReference(bitmap), 0, true));
                }
            } else {
                h(identityHashCode, bitmap).e(false);
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.pa0
    public synchronized boolean b(final Bitmap bitmap) {
        try {
            cr3.f(bitmap, "bitmap");
            int identityHashCode = System.identityHashCode(bitmap);
            b i = i(identityHashCode, bitmap);
            boolean z = false;
            if (i == null) {
                return false;
            }
            i.d(i.b() - 1);
            if (i.b() <= 0 && i.c()) {
                z = true;
            }
            if (z) {
                this.c.n(identityHashCode);
                this.a.b(bitmap);
                f.post(new Runnable() { // from class: o.kc6
                    @Override // java.lang.Runnable
                    public final void run() {
                        lc6.g(lc6.this, bitmap);
                    }
                });
            }
            f();
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.pa0
    public synchronized void c(Bitmap bitmap) {
        cr3.f(bitmap, "bitmap");
        b h = h(System.identityHashCode(bitmap), bitmap);
        h.d(h.b() + 1);
        f();
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        int q = this.c.q();
        int i = 0;
        if (q > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (((b) this.c.r(i2)).a().get() == null) {
                    arrayList.add(Integer.valueOf(i2));
                }
                if (i3 >= q) {
                    break;
                }
                i2 = i3;
            }
        }
        ji7 ji7Var = this.c;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i4 = i + 1;
            ji7Var.o(((Number) arrayList.get(i)).intValue());
            if (i4 <= size) {
                i = i4;
            } else {
                return;
            }
        }
    }

    public final void f() {
        int i = this.d;
        this.d = i + 1;
        if (i >= 50) {
            e();
        }
    }

    public final b h(int i, Bitmap bitmap) {
        b i2 = i(i, bitmap);
        if (i2 == null) {
            b bVar = new b(new WeakReference(bitmap), 0, false);
            this.c.m(i, bVar);
            return bVar;
        }
        return i2;
    }

    public final b i(int i, Bitmap bitmap) {
        b bVar = (b) this.c.g(i);
        if (bVar == null || bVar.a().get() != bitmap) {
            return null;
        }
        return bVar;
    }
}
