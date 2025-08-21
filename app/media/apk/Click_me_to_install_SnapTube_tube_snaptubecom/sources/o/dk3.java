package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import coil.memory.MemoryCache$Key;
import coil.request.CachePolicy;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.Size;
import coil.size.ViewSizeResolver;
import coil.target.ImageViewTarget;
import coil.transition.CrossfadeTransition;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import o.b23;
import o.ek3;
import o.wl5;
/* loaded from: classes.dex */
public final class dk3 {
    public final Integer A;
    public final Drawable B;
    public final Integer C;
    public final Drawable D;
    public final Integer E;
    public final Drawable F;
    public final ui1 G;
    public final vh1 H;
    public final Context a;
    public final Object b;
    public final zw7 c;
    public final b d;
    public final MemoryCache$Key e;
    public final MemoryCache$Key f;
    public final ColorSpace g;
    public final Pair h;
    public final me1 i;
    public final List j;
    public final b23 k;
    public final wl5 l;
    public final Lifecycle m;
    public final td7 n;

    /* renamed from: o  reason: collision with root package name */
    public final Scale f545o;
    public final CoroutineDispatcher p;
    public final c88 q;
    public final Precision r;
    public final Bitmap.Config s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final CachePolicy x;
    public final CachePolicy y;
    public final CachePolicy z;

    /* loaded from: classes.dex */
    public interface b {
        void onCancel(dk3 dk3Var);

        void onError(dk3 dk3Var, Throwable th);

        void onStart(dk3 dk3Var);

        void onSuccess(dk3 dk3Var, ek3.a aVar);
    }

    public /* synthetic */ dk3(Context context, Object obj, zw7 zw7Var, b bVar, MemoryCache$Key memoryCache$Key, MemoryCache$Key memoryCache$Key2, ColorSpace colorSpace, Pair pair, me1 me1Var, List list, b23 b23Var, wl5 wl5Var, Lifecycle lifecycle, td7 td7Var, Scale scale, CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, ui1 ui1Var, vh1 vh1Var, nf1 nf1Var) {
        this(context, obj, zw7Var, bVar, memoryCache$Key, memoryCache$Key2, colorSpace, pair, me1Var, list, b23Var, wl5Var, lifecycle, td7Var, scale, coroutineDispatcher, c88Var, precision, config, z, z2, z3, z4, cachePolicy, cachePolicy2, cachePolicy3, num, drawable, num2, drawable2, num3, drawable3, ui1Var, vh1Var);
    }

    public static /* synthetic */ a M(dk3 dk3Var, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = dk3Var.a;
        }
        return dk3Var.L(context);
    }

    public final CachePolicy A() {
        return this.z;
    }

    public final wl5 B() {
        return this.l;
    }

    public final Drawable C() {
        return k.c(this, this.B, this.A, this.H.l());
    }

    public final MemoryCache$Key D() {
        return this.f;
    }

    public final Precision E() {
        return this.r;
    }

    public final boolean F() {
        return this.w;
    }

    public final Scale G() {
        return this.f545o;
    }

    public final td7 H() {
        return this.n;
    }

    public final zw7 I() {
        return this.c;
    }

    public final List J() {
        return this.j;
    }

    public final c88 K() {
        return this.q;
    }

    public final a L(Context context) {
        cr3.f(context, "context");
        return new a(this, context);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dk3) {
            dk3 dk3Var = (dk3) obj;
            if (cr3.a(this.a, dk3Var.a) && cr3.a(this.b, dk3Var.b) && cr3.a(this.c, dk3Var.c) && cr3.a(this.d, dk3Var.d) && cr3.a(this.e, dk3Var.e) && cr3.a(this.f, dk3Var.f) && ((Build.VERSION.SDK_INT < 26 || cr3.a(this.g, dk3Var.g)) && cr3.a(this.h, dk3Var.h) && cr3.a(this.i, dk3Var.i) && cr3.a(this.j, dk3Var.j) && cr3.a(this.k, dk3Var.k) && cr3.a(this.l, dk3Var.l) && cr3.a(this.m, dk3Var.m) && cr3.a(this.n, dk3Var.n) && this.f545o == dk3Var.f545o && cr3.a(this.p, dk3Var.p) && cr3.a(this.q, dk3Var.q) && this.r == dk3Var.r && this.s == dk3Var.s && this.t == dk3Var.t && this.u == dk3Var.u && this.v == dk3Var.v && this.w == dk3Var.w && this.x == dk3Var.x && this.y == dk3Var.y && this.z == dk3Var.z && cr3.a(this.A, dk3Var.A) && cr3.a(this.B, dk3Var.B) && cr3.a(this.C, dk3Var.C) && cr3.a(this.D, dk3Var.D) && cr3.a(this.E, dk3Var.E) && cr3.a(this.F, dk3Var.F) && cr3.a(this.G, dk3Var.G) && cr3.a(this.H, dk3Var.H))) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        return this.t;
    }

    public final boolean h() {
        return this.u;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int intValue;
        int hashCode8;
        int intValue2;
        int hashCode9;
        int intValue3;
        int hashCode10 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        zw7 zw7Var = this.c;
        int i = 0;
        if (zw7Var == null) {
            hashCode = 0;
        } else {
            hashCode = zw7Var.hashCode();
        }
        int i2 = (hashCode10 + hashCode) * 31;
        b bVar = this.d;
        if (bVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bVar.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        MemoryCache$Key memoryCache$Key = this.e;
        if (memoryCache$Key == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = memoryCache$Key.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        MemoryCache$Key memoryCache$Key2 = this.f;
        if (memoryCache$Key2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = memoryCache$Key2.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        ColorSpace colorSpace = this.g;
        if (colorSpace != null) {
            hashCode5 = colorSpace.hashCode();
        } else {
            hashCode5 = 0;
        }
        int i6 = (i5 + hashCode5) * 31;
        Pair pair = this.h;
        if (pair == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = pair.hashCode();
        }
        int i7 = (i6 + hashCode6) * 31;
        me1 me1Var = this.i;
        if (me1Var == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = me1Var.hashCode();
        }
        int hashCode11 = (((((((((((((((((((((((((((((((((((i7 + hashCode7) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.f545o.hashCode()) * 31) + this.p.hashCode()) * 31) + this.q.hashCode()) * 31) + this.r.hashCode()) * 31) + this.s.hashCode()) * 31) + b54.a(this.t)) * 31) + b54.a(this.u)) * 31) + b54.a(this.v)) * 31) + b54.a(this.w)) * 31) + this.x.hashCode()) * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31;
        Integer num = this.A;
        if (num == null) {
            intValue = 0;
        } else {
            intValue = num.intValue();
        }
        int i8 = (hashCode11 + intValue) * 31;
        Drawable drawable = this.B;
        if (drawable == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = drawable.hashCode();
        }
        int i9 = (i8 + hashCode8) * 31;
        Integer num2 = this.C;
        if (num2 == null) {
            intValue2 = 0;
        } else {
            intValue2 = num2.intValue();
        }
        int i10 = (i9 + intValue2) * 31;
        Drawable drawable2 = this.D;
        if (drawable2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = drawable2.hashCode();
        }
        int i11 = (i10 + hashCode9) * 31;
        Integer num3 = this.E;
        if (num3 == null) {
            intValue3 = 0;
        } else {
            intValue3 = num3.intValue();
        }
        int i12 = (i11 + intValue3) * 31;
        Drawable drawable3 = this.F;
        if (drawable3 != null) {
            i = drawable3.hashCode();
        }
        return ((((i12 + i) * 31) + this.G.hashCode()) * 31) + this.H.hashCode();
    }

    public final boolean i() {
        return this.v;
    }

    public final Bitmap.Config j() {
        return this.s;
    }

    public final ColorSpace k() {
        return this.g;
    }

    public final Context l() {
        return this.a;
    }

    public final Object m() {
        return this.b;
    }

    public final me1 n() {
        return this.i;
    }

    public final vh1 o() {
        return this.H;
    }

    public final ui1 p() {
        return this.G;
    }

    public final CachePolicy q() {
        return this.y;
    }

    public final CoroutineDispatcher r() {
        return this.p;
    }

    public final Drawable s() {
        return k.c(this, this.D, this.C, this.H.h());
    }

    public final Drawable t() {
        return k.c(this, this.F, this.E, this.H.i());
    }

    public String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=" + this.d + ", memoryCacheKey=" + this.e + ", placeholderMemoryCacheKey=" + this.f + ", colorSpace=" + this.g + ", fetcher=" + this.h + ", decoder=" + this.i + ", transformations=" + this.j + ", headers=" + this.k + ", parameters=" + this.l + ", lifecycle=" + this.m + ", sizeResolver=" + this.n + ", scale=" + this.f545o + ", dispatcher=" + this.p + ", transition=" + this.q + ", precision=" + this.r + ", bitmapConfig=" + this.s + ", allowConversionToBitmap=" + this.t + ", allowHardware=" + this.u + ", allowRgb565=" + this.v + ", premultipliedAlpha=" + this.w + ", memoryCachePolicy=" + this.x + ", diskCachePolicy=" + this.y + ", networkCachePolicy=" + this.z + ", placeholderResId=" + this.A + ", placeholderDrawable=" + this.B + ", errorResId=" + this.C + ", errorDrawable=" + this.D + ", fallbackResId=" + this.E + ", fallbackDrawable=" + this.F + ", defined=" + this.G + ", defaults=" + this.H + ')';
    }

    public final Pair u() {
        return this.h;
    }

    public final b23 v() {
        return this.k;
    }

    public final Lifecycle w() {
        return this.m;
    }

    public final b x() {
        return this.d;
    }

    public final MemoryCache$Key y() {
        return this.e;
    }

    public final CachePolicy z() {
        return this.x;
    }

    public dk3(Context context, Object obj, zw7 zw7Var, b bVar, MemoryCache$Key memoryCache$Key, MemoryCache$Key memoryCache$Key2, ColorSpace colorSpace, Pair pair, me1 me1Var, List list, b23 b23Var, wl5 wl5Var, Lifecycle lifecycle, td7 td7Var, Scale scale, CoroutineDispatcher coroutineDispatcher, c88 c88Var, Precision precision, Bitmap.Config config, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, ui1 ui1Var, vh1 vh1Var) {
        this.a = context;
        this.b = obj;
        this.c = zw7Var;
        this.d = bVar;
        this.e = memoryCache$Key;
        this.f = memoryCache$Key2;
        this.g = colorSpace;
        this.h = pair;
        this.i = me1Var;
        this.j = list;
        this.k = b23Var;
        this.l = wl5Var;
        this.m = lifecycle;
        this.n = td7Var;
        this.f545o = scale;
        this.p = coroutineDispatcher;
        this.q = c88Var;
        this.r = precision;
        this.s = config;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = z4;
        this.x = cachePolicy;
        this.y = cachePolicy2;
        this.z = cachePolicy3;
        this.A = num;
        this.B = drawable;
        this.C = num2;
        this.D = drawable2;
        this.E = num3;
        this.F = drawable3;
        this.G = ui1Var;
        this.H = vh1Var;
    }

    /* loaded from: classes.dex */
    public static final class a {
        public CachePolicy A;
        public Integer B;
        public Drawable C;
        public Integer D;
        public Drawable E;
        public Integer F;
        public Drawable G;
        public Lifecycle H;
        public td7 I;
        public Scale J;
        public final Context a;
        public vh1 b;
        public Object c;
        public zw7 d;
        public b e;
        public MemoryCache$Key f;
        public MemoryCache$Key g;
        public ColorSpace h;
        public Pair i;
        public me1 j;
        public List k;
        public b23.a l;
        public wl5.a m;
        public Lifecycle n;

        /* renamed from: o  reason: collision with root package name */
        public td7 f546o;
        public Scale p;
        public CoroutineDispatcher q;
        public c88 r;
        public Precision s;
        public Bitmap.Config t;
        public Boolean u;
        public Boolean v;
        public boolean w;
        public boolean x;
        public CachePolicy y;
        public CachePolicy z;

        /* renamed from: o.dk3$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0508a implements zw7 {
            public final /* synthetic */ vu2 a;
            public final /* synthetic */ vu2 b;
            public final /* synthetic */ vu2 c;

            public C0508a(vu2 vu2Var, vu2 vu2Var2, vu2 vu2Var3) {
                this.a = vu2Var;
                this.b = vu2Var2;
                this.c = vu2Var3;
            }

            @Override // o.zw7
            public void onError(Drawable drawable) {
                this.b.invoke(drawable);
            }

            @Override // o.zw7
            public void onStart(Drawable drawable) {
                this.a.invoke(drawable);
            }

            @Override // o.zw7
            public void onSuccess(Drawable drawable) {
                cr3.f(drawable, DbParams.KEY_CHANNEL_RESULT);
                this.c.invoke(drawable);
            }
        }

        public a(Context context) {
            cr3.f(context, "context");
            this.a = context;
            this.b = vh1.n;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            if (Build.VERSION.SDK_INT >= 26) {
                this.h = null;
            }
            this.i = null;
            this.j = null;
            this.k = vu0.j();
            this.l = null;
            this.m = null;
            this.n = null;
            this.f546o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.w = true;
            this.x = true;
            this.y = null;
            this.z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.I = null;
            this.J = null;
        }

        public static /* synthetic */ a r(a aVar, String str, Object obj, String str2, int i, Object obj2) {
            if ((i & 4) != 0) {
                if (obj == null) {
                    str2 = null;
                } else {
                    str2 = obj.toString();
                }
            }
            return aVar.q(str, obj, str2);
        }

        public final a A(c88 c88Var) {
            cr3.f(c88Var, "transition");
            this.r = c88Var;
            return this;
        }

        public final dk3 a() {
            b23 f;
            boolean booleanValue;
            boolean booleanValue2;
            Context context = this.a;
            Object obj = this.c;
            if (obj == null) {
                obj = ic5.a;
            }
            Object obj2 = obj;
            zw7 zw7Var = this.d;
            b bVar = this.e;
            MemoryCache$Key memoryCache$Key = this.f;
            MemoryCache$Key memoryCache$Key2 = this.g;
            ColorSpace colorSpace = this.h;
            Pair pair = this.i;
            me1 me1Var = this.j;
            List list = this.k;
            b23.a aVar = this.l;
            wl5 wl5Var = null;
            if (aVar == null) {
                f = null;
            } else {
                f = aVar.f();
            }
            b23 n = f.n(f);
            wl5.a aVar2 = this.m;
            if (aVar2 != null) {
                wl5Var = aVar2.a();
            }
            wl5 o2 = f.o(wl5Var);
            Lifecycle lifecycle = this.n;
            if (lifecycle == null && (lifecycle = this.H) == null) {
                lifecycle = m();
            }
            Lifecycle lifecycle2 = lifecycle;
            td7 td7Var = this.f546o;
            if (td7Var == null && (td7Var = this.I) == null) {
                td7Var = o();
            }
            td7 td7Var2 = td7Var;
            Scale scale = this.p;
            if (scale == null && (scale = this.J) == null) {
                scale = n();
            }
            Scale scale2 = scale;
            CoroutineDispatcher coroutineDispatcher = this.q;
            if (coroutineDispatcher == null) {
                coroutineDispatcher = this.b.g();
            }
            CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher;
            c88 c88Var = this.r;
            if (c88Var == null) {
                c88Var = this.b.n();
            }
            c88 c88Var2 = c88Var;
            Precision precision = this.s;
            if (precision == null) {
                precision = this.b.m();
            }
            Precision precision2 = precision;
            Bitmap.Config config = this.t;
            if (config == null) {
                config = this.b.e();
            }
            Bitmap.Config config2 = config;
            boolean z = this.x;
            Boolean bool = this.u;
            if (bool == null) {
                booleanValue = this.b.c();
            } else {
                booleanValue = bool.booleanValue();
            }
            boolean z2 = booleanValue;
            Boolean bool2 = this.v;
            if (bool2 == null) {
                booleanValue2 = this.b.d();
            } else {
                booleanValue2 = bool2.booleanValue();
            }
            boolean z3 = booleanValue2;
            boolean z4 = this.w;
            CachePolicy cachePolicy = this.y;
            if (cachePolicy == null) {
                cachePolicy = this.b.j();
            }
            CachePolicy cachePolicy2 = cachePolicy;
            CachePolicy cachePolicy3 = this.z;
            if (cachePolicy3 == null) {
                cachePolicy3 = this.b.f();
            }
            CachePolicy cachePolicy4 = cachePolicy3;
            CachePolicy cachePolicy5 = this.A;
            if (cachePolicy5 == null) {
                cachePolicy5 = this.b.k();
            }
            CachePolicy cachePolicy6 = cachePolicy5;
            ui1 ui1Var = new ui1(this.n, this.f546o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.y, this.z, this.A);
            vh1 vh1Var = this.b;
            Integer num = this.B;
            Drawable drawable = this.C;
            Integer num2 = this.D;
            Drawable drawable2 = this.E;
            Integer num3 = this.F;
            Drawable drawable3 = this.G;
            cr3.e(n, "orEmpty()");
            return new dk3(context, obj2, zw7Var, bVar, memoryCache$Key, memoryCache$Key2, colorSpace, pair, me1Var, list, n, o2, lifecycle2, td7Var2, scale2, coroutineDispatcher2, c88Var2, precision2, config2, z, z2, z3, z4, cachePolicy2, cachePolicy4, cachePolicy6, num, drawable, num2, drawable2, num3, drawable3, ui1Var, vh1Var, null);
        }

        public final a b(int i) {
            c88 c88Var;
            if (i > 0) {
                c88Var = new CrossfadeTransition(i, false, 2, null);
            } else {
                c88Var = c88.b;
            }
            return A(c88Var);
        }

        public final a c(boolean z) {
            int i;
            if (z) {
                i = 100;
            } else {
                i = 0;
            }
            return b(i);
        }

        public final a d(Object obj) {
            this.c = obj;
            return this;
        }

        public final a e(vh1 vh1Var) {
            cr3.f(vh1Var, "defaults");
            this.b = vh1Var;
            k();
            return this;
        }

        public final a f(int i) {
            this.D = Integer.valueOf(i);
            this.E = null;
            return this;
        }

        public final a g(Drawable drawable) {
            this.E = drawable;
            this.D = 0;
            return this;
        }

        public final a h(b bVar) {
            this.e = bVar;
            return this;
        }

        public final a i(int i) {
            this.B = Integer.valueOf(i);
            this.C = null;
            return this;
        }

        public final a j(Drawable drawable) {
            this.C = drawable;
            this.B = 0;
            return this;
        }

        public final void k() {
            this.J = null;
        }

        public final void l() {
            this.H = null;
            this.I = null;
            this.J = null;
        }

        public final Lifecycle m() {
            Context context;
            zw7 zw7Var = this.d;
            if (zw7Var instanceof nu8) {
                context = ((nu8) zw7Var).getView().getContext();
            } else {
                context = this.a;
            }
            Lifecycle c = d.c(context);
            if (c == null) {
                return ly2.b;
            }
            return c;
        }

        public final Scale n() {
            td7 td7Var = this.f546o;
            if (td7Var instanceof ViewSizeResolver) {
                View view = ((ViewSizeResolver) td7Var).getView();
                if (view instanceof ImageView) {
                    return f.h((ImageView) view);
                }
            }
            zw7 zw7Var = this.d;
            if (zw7Var instanceof nu8) {
                View view2 = ((nu8) zw7Var).getView();
                if (view2 instanceof ImageView) {
                    return f.h((ImageView) view2);
                }
            }
            return Scale.FILL;
        }

        public final td7 o() {
            ImageView.ScaleType scaleType;
            zw7 zw7Var = this.d;
            if (zw7Var instanceof nu8) {
                View view = ((nu8) zw7Var).getView();
                if ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) {
                    return td7.b.a(OriginalSize.a);
                }
                return ViewSizeResolver.a.b(ViewSizeResolver.a, view, false, 2, null);
            }
            return new bo1(this.a);
        }

        public final a p(String str, Object obj) {
            cr3.f(str, "key");
            return r(this, str, obj, null, 4, null);
        }

        public final a q(String str, Object obj, String str2) {
            cr3.f(str, "key");
            wl5.a aVar = this.m;
            if (aVar == null) {
                aVar = new wl5.a();
            }
            aVar.b(str, obj, str2);
            dd8 dd8Var = dd8.a;
            this.m = aVar;
            return this;
        }

        public final a s(int i, int i2) {
            return t(new PixelSize(i, i2));
        }

        public final a t(Size size) {
            cr3.f(size, Format.Fields.SIZE);
            return u(td7.b.a(size));
        }

        public final a u(td7 td7Var) {
            cr3.f(td7Var, "resolver");
            this.f546o = td7Var;
            l();
            return this;
        }

        public final a v(ImageView imageView) {
            cr3.f(imageView, "imageView");
            return x(new ImageViewTarget(imageView));
        }

        public final a w(vu2 vu2Var, vu2 vu2Var2, vu2 vu2Var3) {
            cr3.f(vu2Var, "onStart");
            cr3.f(vu2Var2, "onError");
            cr3.f(vu2Var3, "onSuccess");
            return x(new C0508a(vu2Var, vu2Var2, vu2Var3));
        }

        public final a x(zw7 zw7Var) {
            this.d = zw7Var;
            l();
            return this;
        }

        public final a y(List list) {
            cr3.f(list, "transformations");
            this.k = CollectionsKt___CollectionsKt.J0(list);
            return this;
        }

        public final a z(x78... x78VarArr) {
            cr3.f(x78VarArr, "transformations");
            return y(ArraysKt___ArraysKt.T(x78VarArr));
        }

        public a(dk3 dk3Var, Context context) {
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(context, "context");
            this.a = context;
            this.b = dk3Var.o();
            this.c = dk3Var.m();
            this.d = dk3Var.I();
            this.e = dk3Var.x();
            this.f = dk3Var.y();
            this.g = dk3Var.D();
            if (Build.VERSION.SDK_INT >= 26) {
                this.h = dk3Var.k();
            }
            this.i = dk3Var.u();
            this.j = dk3Var.n();
            this.k = dk3Var.J();
            this.l = dk3Var.v().d();
            this.m = dk3Var.B().d();
            this.n = dk3Var.p().f();
            this.f546o = dk3Var.p().k();
            this.p = dk3Var.p().j();
            this.q = dk3Var.p().e();
            this.r = dk3Var.p().l();
            this.s = dk3Var.p().i();
            this.t = dk3Var.p().c();
            this.u = dk3Var.p().a();
            this.v = dk3Var.p().b();
            this.w = dk3Var.F();
            this.x = dk3Var.g();
            this.y = dk3Var.p().g();
            this.z = dk3Var.p().d();
            this.A = dk3Var.p().h();
            this.B = dk3Var.A;
            this.C = dk3Var.B;
            this.D = dk3Var.C;
            this.E = dk3Var.D;
            this.F = dk3Var.E;
            this.G = dk3Var.F;
            if (dk3Var.l() == context) {
                this.H = dk3Var.w();
                this.I = dk3Var.H();
                this.J = dk3Var.G();
                return;
            }
            this.H = null;
            this.I = null;
            this.J = null;
        }
    }
}
