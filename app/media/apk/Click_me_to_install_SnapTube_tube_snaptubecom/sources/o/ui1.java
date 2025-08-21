package o;

import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes.dex */
public final class ui1 {
    public final Lifecycle a;
    public final td7 b;
    public final Scale c;
    public final CoroutineDispatcher d;
    public final c88 e;
    public final Precision f;
    public final Bitmap.Config g;
    public final Boolean h;
    public final Boolean i;
    public final CachePolicy j;
    public final CachePolicy k;
    public final CachePolicy l;

    public ui1(Lifecycle lifecycle, td7 td7Var, Scale scale, CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, Boolean bool, Boolean bool2, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.a = lifecycle;
        this.b = td7Var;
        this.c = scale;
        this.d = coroutineDispatcher;
        this.e = c88Var;
        this.f = precision;
        this.g = config;
        this.h = bool;
        this.i = bool2;
        this.j = cachePolicy;
        this.k = cachePolicy2;
        this.l = cachePolicy3;
    }

    public final Boolean a() {
        return this.h;
    }

    public final Boolean b() {
        return this.i;
    }

    public final Bitmap.Config c() {
        return this.g;
    }

    public final CachePolicy d() {
        return this.k;
    }

    public final CoroutineDispatcher e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ui1) {
            ui1 ui1Var = (ui1) obj;
            if (cr3.a(this.a, ui1Var.a) && cr3.a(this.b, ui1Var.b) && this.c == ui1Var.c && cr3.a(this.d, ui1Var.d) && cr3.a(this.e, ui1Var.e) && this.f == ui1Var.f && this.g == ui1Var.g && cr3.a(this.h, ui1Var.h) && cr3.a(this.i, ui1Var.i) && this.j == ui1Var.j && this.k == ui1Var.k && this.l == ui1Var.l) {
                return true;
            }
        }
        return false;
    }

    public final Lifecycle f() {
        return this.a;
    }

    public final CachePolicy g() {
        return this.j;
    }

    public final CachePolicy h() {
        return this.l;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        Lifecycle lifecycle = this.a;
        int i = 0;
        if (lifecycle == null) {
            hashCode = 0;
        } else {
            hashCode = lifecycle.hashCode();
        }
        int i2 = hashCode * 31;
        td7 td7Var = this.b;
        if (td7Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = td7Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        Scale scale = this.c;
        if (scale == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = scale.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        CoroutineDispatcher coroutineDispatcher = this.d;
        if (coroutineDispatcher == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = coroutineDispatcher.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        c88 c88Var = this.e;
        if (c88Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = c88Var.hashCode();
        }
        int i6 = (i5 + hashCode5) * 31;
        Precision precision = this.f;
        if (precision == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = precision.hashCode();
        }
        int i7 = (i6 + hashCode6) * 31;
        Bitmap.Config config = this.g;
        if (config == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = config.hashCode();
        }
        int i8 = (i7 + hashCode7) * 31;
        Boolean bool = this.h;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int i9 = (i8 + hashCode8) * 31;
        Boolean bool2 = this.i;
        if (bool2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool2.hashCode();
        }
        int i10 = (i9 + hashCode9) * 31;
        CachePolicy cachePolicy = this.j;
        if (cachePolicy == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = cachePolicy.hashCode();
        }
        int i11 = (i10 + hashCode10) * 31;
        CachePolicy cachePolicy2 = this.k;
        if (cachePolicy2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = cachePolicy2.hashCode();
        }
        int i12 = (i11 + hashCode11) * 31;
        CachePolicy cachePolicy3 = this.l;
        if (cachePolicy3 != null) {
            i = cachePolicy3.hashCode();
        }
        return i12 + i;
    }

    public final Precision i() {
        return this.f;
    }

    public final Scale j() {
        return this.c;
    }

    public final td7 k() {
        return this.b;
    }

    public final c88 l() {
        return this.e;
    }

    public String toString() {
        return "DefinedRequestOptions(lifecycle=" + this.a + ", sizeResolver=" + this.b + ", scale=" + this.c + ", dispatcher=" + this.d + ", transition=" + this.e + ", precision=" + this.f + ", bitmapConfig=" + this.g + ", allowHardware=" + this.h + ", allowRgb565=" + this.i + ", memoryCachePolicy=" + this.j + ", diskCachePolicy=" + this.k + ", networkCachePolicy=" + this.l + ')';
    }
}
