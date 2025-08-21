package o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil.request.CachePolicy;
import coil.size.Precision;
import com.mopub.mraid.ImpressionData;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes.dex */
public final class vh1 {
    public static final a m = new a(null);
    public static final vh1 n = new vh1(null, null, null, null, false, false, null, null, null, null, null, null, 4095, null);
    public final CoroutineDispatcher a;
    public final c88 b;
    public final Precision c;
    public final Bitmap.Config d;
    public final boolean e;
    public final boolean f;
    public final Drawable g;
    public final Drawable h;
    public final Drawable i;
    public final CachePolicy j;
    public final CachePolicy k;
    public final CachePolicy l;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public vh1() {
        this(null, null, null, null, false, false, null, null, null, null, null, null, 4095, null);
    }

    public final vh1 a(CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, boolean z, boolean z2, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        cr3.f(coroutineDispatcher, "dispatcher");
        cr3.f(c88Var, "transition");
        cr3.f(precision, ImpressionData.PRECISION);
        cr3.f(config, "bitmapConfig");
        cr3.f(cachePolicy, "memoryCachePolicy");
        cr3.f(cachePolicy2, "diskCachePolicy");
        cr3.f(cachePolicy3, "networkCachePolicy");
        return new vh1(coroutineDispatcher, c88Var, precision, config, z, z2, drawable, drawable2, drawable3, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public final boolean c() {
        return this.e;
    }

    public final boolean d() {
        return this.f;
    }

    public final Bitmap.Config e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vh1) {
            vh1 vh1Var = (vh1) obj;
            if (cr3.a(this.a, vh1Var.a) && cr3.a(this.b, vh1Var.b) && this.c == vh1Var.c && this.d == vh1Var.d && this.e == vh1Var.e && this.f == vh1Var.f && cr3.a(this.g, vh1Var.g) && cr3.a(this.h, vh1Var.h) && cr3.a(this.i, vh1Var.i) && this.j == vh1Var.j && this.k == vh1Var.k && this.l == vh1Var.l) {
                return true;
            }
        }
        return false;
    }

    public final CachePolicy f() {
        return this.k;
    }

    public final CoroutineDispatcher g() {
        return this.a;
    }

    public final Drawable h() {
        return this.h;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + b54.a(this.e)) * 31) + b54.a(this.f)) * 31;
        Drawable drawable = this.g;
        int i = 0;
        if (drawable == null) {
            hashCode = 0;
        } else {
            hashCode = drawable.hashCode();
        }
        int i2 = (hashCode3 + hashCode) * 31;
        Drawable drawable2 = this.h;
        if (drawable2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = drawable2.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        Drawable drawable3 = this.i;
        if (drawable3 != null) {
            i = drawable3.hashCode();
        }
        return ((((((i3 + i) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    public final Drawable i() {
        return this.i;
    }

    public final CachePolicy j() {
        return this.j;
    }

    public final CachePolicy k() {
        return this.l;
    }

    public final Drawable l() {
        return this.g;
    }

    public final Precision m() {
        return this.c;
    }

    public final c88 n() {
        return this.b;
    }

    public String toString() {
        return "DefaultRequestOptions(dispatcher=" + this.a + ", transition=" + this.b + ", precision=" + this.c + ", bitmapConfig=" + this.d + ", allowHardware=" + this.e + ", allowRgb565=" + this.f + ", placeholder=" + this.g + ", error=" + this.h + ", fallback=" + this.i + ", memoryCachePolicy=" + this.j + ", diskCachePolicy=" + this.k + ", networkCachePolicy=" + this.l + ')';
    }

    public vh1(CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, boolean z, boolean z2, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        cr3.f(coroutineDispatcher, "dispatcher");
        cr3.f(c88Var, "transition");
        cr3.f(precision, ImpressionData.PRECISION);
        cr3.f(config, "bitmapConfig");
        cr3.f(cachePolicy, "memoryCachePolicy");
        cr3.f(cachePolicy2, "diskCachePolicy");
        cr3.f(cachePolicy3, "networkCachePolicy");
        this.a = coroutineDispatcher;
        this.b = c88Var;
        this.c = precision;
        this.d = config;
        this.e = z;
        this.f = z2;
        this.g = drawable;
        this.h = drawable2;
        this.i = drawable3;
        this.j = cachePolicy;
        this.k = cachePolicy2;
        this.l = cachePolicy3;
    }

    public /* synthetic */ vh1(CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, boolean z, boolean z2, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? nn1.b() : coroutineDispatcher, (i & 2) != 0 ? c88.b : c88Var, (i & 4) != 0 ? Precision.AUTOMATIC : precision, (i & 8) != 0 ? kj8.a.d() : config, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : drawable, (i & 128) != 0 ? null : drawable2, (i & 256) == 0 ? drawable3 : null, (i & 512) != 0 ? CachePolicy.ENABLED : cachePolicy, (i & 1024) != 0 ? CachePolicy.ENABLED : cachePolicy2, (i & 2048) != 0 ? CachePolicy.ENABLED : cachePolicy3);
    }
}
