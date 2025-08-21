package o;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class he4 implements la0 {
    public static final Bitmap.Config k = Bitmap.Config.ARGB_8888;
    public final ke4 a;
    public final Set b;
    public final long c;
    public final a d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public int j;

    /* loaded from: classes.dex */
    public interface a {
        void b(Bitmap bitmap);

        void c(Bitmap bitmap);
    }

    public he4(long j, ke4 ke4Var, Set set) {
        this.c = j;
        this.e = j;
        this.a = ke4Var;
        this.b = set;
        this.d = new b();
    }

    public static void e(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.HARDWARE;
            if (config != config2) {
                return;
            }
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    public static Bitmap f(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = k;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public static Set j() {
        Bitmap.Config config;
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            config = Bitmap.Config.HARDWARE;
            hashSet.remove(config);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static ke4 k() {
        return new rd7();
    }

    public static void n(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    public static void o(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        n(bitmap);
    }

    @Override // o.la0
    public void a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i < 40 && (Build.VERSION.SDK_INT < 23 || i < 20)) {
            if (i >= 20 || i == 15) {
                p(m() / 2);
                return;
            }
            return;
        }
        c();
    }

    @Override // o.la0
    public synchronized void b(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && this.a.d(bitmap) <= this.e && this.b.contains(bitmap.getConfig())) {
                        int d = this.a.d(bitmap);
                        this.a.b(bitmap);
                        this.d.c(bitmap);
                        this.i++;
                        this.f += d;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            Log.v("LruBitmapPool", "Put bitmap in pool=" + this.a.a(bitmap));
                        }
                        g();
                        i();
                        return;
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.b.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            throw new NullPointerException("Bitmap must not be null");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.la0
    public void c() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        p(0L);
    }

    @Override // o.la0
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        Bitmap l = l(i, i2, config);
        if (l == null) {
            return f(i, i2, config);
        }
        return l;
    }

    public final void g() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            h();
        }
    }

    @Override // o.la0
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        Bitmap l = l(i, i2, config);
        if (l != null) {
            l.eraseColor(0);
            return l;
        }
        return f(i, i2, config);
    }

    public final void h() {
        Log.v("LruBitmapPool", "Hits=" + this.g + ", misses=" + this.h + ", puts=" + this.i + ", evictions=" + this.j + ", currentSize=" + this.f + ", maxSize=" + this.e + "\nStrategy=" + this.a);
    }

    public final void i() {
        p(this.e);
    }

    public final synchronized Bitmap l(int i, int i2, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap bitmap;
        try {
            e(config);
            ke4 ke4Var = this.a;
            if (config != null) {
                config2 = config;
            } else {
                config2 = k;
            }
            bitmap = ke4Var.get(i, i2, config2);
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.a.c(i, i2, config));
                }
                this.h++;
            } else {
                this.g++;
                this.f -= this.a.d(bitmap);
                this.d.b(bitmap);
                o(bitmap);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.a.c(i, i2, config));
            }
            g();
        } catch (Throwable th) {
            throw th;
        }
        return bitmap;
    }

    public long m() {
        return this.e;
    }

    public final synchronized void p(long j) {
        while (this.f > j) {
            try {
                Bitmap removeLast = this.a.removeLast();
                if (removeLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        h();
                    }
                    this.f = 0L;
                    return;
                }
                this.d.b(removeLast);
                this.f -= this.a.d(removeLast);
                this.j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.a.a(removeLast));
                }
                g();
                removeLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public he4(long j) {
        this(j, k(), j());
    }

    /* loaded from: classes.dex */
    public static final class b implements a {
        @Override // o.he4.a
        public void b(Bitmap bitmap) {
        }

        @Override // o.he4.a
        public void c(Bitmap bitmap) {
        }
    }
}
