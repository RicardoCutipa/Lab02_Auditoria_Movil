package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import coil.request.CachePolicy;
import coil.size.Scale;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public final class rj5 {
    public final Context a;
    public final Bitmap.Config b;
    public final ColorSpace c;
    public final Scale d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final b23 h;
    public final wl5 i;
    public final CachePolicy j;
    public final CachePolicy k;
    public final CachePolicy l;

    public rj5(Context context, Bitmap.Config config, ColorSpace colorSpace, Scale scale, boolean z, boolean z2, boolean z3, b23 b23Var, wl5 wl5Var, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        cr3.f(context, "context");
        cr3.f(config, "config");
        cr3.f(scale, "scale");
        cr3.f(b23Var, Format.Fields.HEADERS);
        cr3.f(wl5Var, "parameters");
        cr3.f(cachePolicy, "memoryCachePolicy");
        cr3.f(cachePolicy2, "diskCachePolicy");
        cr3.f(cachePolicy3, "networkCachePolicy");
        this.a = context;
        this.b = config;
        this.c = colorSpace;
        this.d = scale;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = b23Var;
        this.i = wl5Var;
        this.j = cachePolicy;
        this.k = cachePolicy2;
        this.l = cachePolicy3;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.f;
    }

    public final ColorSpace c() {
        return this.c;
    }

    public final Bitmap.Config d() {
        return this.b;
    }

    public final Context e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rj5) {
            rj5 rj5Var = (rj5) obj;
            if (cr3.a(this.a, rj5Var.a) && this.b == rj5Var.b && ((Build.VERSION.SDK_INT < 26 || cr3.a(this.c, rj5Var.c)) && this.d == rj5Var.d && this.e == rj5Var.e && this.f == rj5Var.f && this.g == rj5Var.g && cr3.a(this.h, rj5Var.h) && cr3.a(this.i, rj5Var.i) && this.j == rj5Var.j && this.k == rj5Var.k && this.l == rj5Var.l)) {
                return true;
            }
        }
        return false;
    }

    public final CachePolicy f() {
        return this.k;
    }

    public final b23 g() {
        return this.h;
    }

    public final CachePolicy h() {
        return this.l;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        ColorSpace colorSpace = this.c;
        if (colorSpace != null) {
            hashCode = colorSpace.hashCode();
        } else {
            hashCode = 0;
        }
        return ((((((((((((((((((hashCode2 + hashCode) * 31) + this.d.hashCode()) * 31) + b54.a(this.e)) * 31) + b54.a(this.f)) * 31) + b54.a(this.g)) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    public final wl5 i() {
        return this.i;
    }

    public final boolean j() {
        return this.g;
    }

    public final Scale k() {
        return this.d;
    }

    public String toString() {
        return "Options(context=" + this.a + ", config=" + this.b + ", colorSpace=" + this.c + ", scale=" + this.d + ", allowInexactSize=" + this.e + ", allowRgb565=" + this.f + ", premultipliedAlpha=" + this.g + ", headers=" + this.h + ", parameters=" + this.i + ", memoryCachePolicy=" + this.j + ", diskCachePolicy=" + this.k + ", networkCachePolicy=" + this.l + ')';
    }
}
