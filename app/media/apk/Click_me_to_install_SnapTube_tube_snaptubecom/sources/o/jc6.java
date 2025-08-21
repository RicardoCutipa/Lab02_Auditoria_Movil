package o;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class jc6 implements ma0 {
    public static final a j = new a(null);
    public static final Set k;
    public final int a;
    public final Set b;
    public final oa0 c;
    public final HashSet d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        Bitmap.Config config;
        Set b = g57.b();
        b.add(Bitmap.Config.ALPHA_8);
        b.add(Bitmap.Config.RGB_565);
        b.add(Bitmap.Config.ARGB_4444);
        b.add(Bitmap.Config.ARGB_8888);
        if (Build.VERSION.SDK_INT >= 26) {
            config = Bitmap.Config.RGBA_F16;
            b.add(config);
        }
        k = g57.a(b);
    }

    public jc6(int i, Set set, oa0 oa0Var, hb4 hb4Var) {
        cr3.f(set, "allowedConfigs");
        cr3.f(oa0Var, "strategy");
        this.a = i;
        this.b = set;
        this.c = oa0Var;
        this.d = new HashSet();
        if (!(i >= 0)) {
            throw new IllegalArgumentException("maxSize must be >= 0.".toString());
        }
    }

    @Override // o.ma0
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                c();
            } else if (10 <= i && i < 20) {
                h(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.ma0
    public synchronized void b(Bitmap bitmap) {
        cr3.f(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return;
        }
        int a2 = b.a(bitmap);
        if (bitmap.isMutable() && a2 <= this.a && this.b.contains(bitmap.getConfig())) {
            if (this.d.contains(bitmap)) {
                return;
            }
            this.c.b(bitmap);
            this.d.add(bitmap);
            this.e += a2;
            this.h++;
            h(this.a);
            return;
        }
        bitmap.recycle();
    }

    public final void c() {
        h(-1);
    }

    @Override // o.ma0
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        Bitmap e = e(i, i2, config);
        if (e == null) {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
            cr3.e(createBitmap, "createBitmap(width, height, config)");
            return createBitmap;
        }
        return e;
    }

    public synchronized Bitmap e(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap;
        try {
            cr3.f(config, "config");
            if (!b.d(config)) {
                bitmap = this.c.get(i, i2, config);
                if (bitmap == null) {
                    this.g++;
                } else {
                    this.d.remove(bitmap);
                    this.e -= b.a(bitmap);
                    this.f++;
                    g(bitmap);
                }
            } else {
                throw new IllegalArgumentException("Cannot create a mutable hardware bitmap.".toString());
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmap;
    }

    public Bitmap f(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        Bitmap e = e(i, i2, config);
        if (e == null) {
            return null;
        }
        e.eraseColor(0);
        return e;
    }

    public final void g(Bitmap bitmap) {
        bitmap.setDensity(0);
        bitmap.setHasAlpha(true);
        bitmap.setPremultiplied(true);
    }

    @Override // o.ma0
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        Bitmap f = f(i, i2, config);
        if (f == null) {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
            cr3.e(createBitmap, "createBitmap(width, height, config)");
            return createBitmap;
        }
        return f;
    }

    public final synchronized void h(int i) {
        while (this.e > i) {
            Bitmap removeLast = this.c.removeLast();
            if (removeLast == null) {
                this.e = 0;
                return;
            }
            this.d.remove(removeLast);
            this.e -= b.a(removeLast);
            this.i++;
            removeLast.recycle();
        }
    }

    public /* synthetic */ jc6(int i, Set set, oa0 oa0Var, hb4 hb4Var, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? k : set, (i2 & 4) != 0 ? oa0.a.a() : oa0Var, (i2 & 8) != 0 ? null : hb4Var);
    }
}
