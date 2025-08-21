package o;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.snaptube.imageloader.DiskCacheStrategy;
import com.snaptube.imageloader.DownsampleStrategy;
import com.snaptube.imageloader.Priority;
import java.io.File;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import o.kw1;
/* loaded from: classes3.dex */
public class ay2 implements nj3 {
    public static final String a = "ay2";

    /* loaded from: classes3.dex */
    public class a implements si6 {
        public final /* synthetic */ r44 a;

        public a(r44 r44Var) {
            this.a = r44Var;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            this.a.D.onLoadFailed();
            return false;
        }

        @Override // o.si6
        public boolean d(Object obj, Object obj2, ax7 ax7Var, DataSource dataSource, boolean z) {
            this.a.D.a(dataSource);
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class b extends qw1 {
        public b(ImageView imageView) {
            super(imageView);
        }

        @Override // o.jk3, o.ax7
        /* renamed from: B */
        public void i(Drawable drawable, d88 d88Var) {
            super.i(drawable, d88Var);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[DiskCacheStrategy.values().length];
            d = iArr;
            try {
                iArr[DiskCacheStrategy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[DiskCacheStrategy.AUTOMATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[DiskCacheStrategy.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[DiskCacheStrategy.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[DiskCacheStrategy.RESOURCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[Priority.values().length];
            c = iArr2;
            try {
                iArr2[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[DownsampleStrategy.values().length];
            b = iArr3;
            try {
                iArr3[DownsampleStrategy.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[DownsampleStrategy.AT_LEAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[DownsampleStrategy.AT_MOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[DownsampleStrategy.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[DownsampleStrategy.CENTER_INSIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[DownsampleStrategy.CENTER_OUTSIDE.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[DownsampleStrategy.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr4 = new int[ImageView.ScaleType.values().length];
            a = iArr4;
            try {
                iArr4[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    @Override // o.nj3
    public void a(r44 r44Var) {
        if (p(r44Var)) {
            return;
        }
        ri6 ri6Var = r44Var.D;
        if (ri6Var != null) {
            ri6Var.onLoadStart();
        }
        hi6 l = l(r44Var);
        v44 v44Var = r44Var.w;
        if (v44Var != null) {
            v44Var.onLoadStart();
        }
        if (r44Var.j != null) {
            n(r44Var, l);
        } else if (r44Var.k instanceof ax7) {
            o(r44Var, l);
        } else {
            v44 v44Var2 = r44Var.w;
            if (v44Var2 != null) {
                v44Var2.onLoadFailed();
            }
            ri6 ri6Var2 = r44Var.D;
            if (ri6Var2 != null) {
                ri6Var2.onLoadFailed();
            }
            throw new IllegalStateException("glide: target is null");
        }
    }

    @Override // o.nj3
    public File b(r44 r44Var) {
        return (File) com.bumptech.glide.a.v(r44Var.f).f().a(new xi6().W(true)).Q0(r44Var.c).V0().get();
    }

    @Override // o.nj3
    public void c(r44 r44Var) {
        ti6 m = m(r44Var);
        ImageView imageView = r44Var.j;
        if (imageView != null) {
            m.h(imageView);
        }
        Object obj = r44Var.k;
        if (obj != null) {
            if (obj instanceof Future) {
                v44 v44Var = r44Var.w;
                if (v44Var != null) {
                    v44Var.onLoadCleared();
                }
                ((Future) r44Var.k).cancel(false);
            } else if (obj instanceof ax7) {
                m.j((ax7) obj);
            }
        }
    }

    @Override // o.nj3
    public void d(r44 r44Var) {
        if (p(r44Var)) {
            return;
        }
        ti6 m = m(r44Var);
        hi6 a2 = m.y(r44Var.c).a(k(r44Var));
        if (r44Var.t == 0) {
            r44Var.t = Integer.MIN_VALUE;
        }
        if (r44Var.u == 0) {
            r44Var.u = Integer.MIN_VALUE;
        }
        v44 v44Var = r44Var.w;
        if (v44Var != null) {
            v44Var.onLoadStart();
        }
        if (!(r44Var.k instanceof e96)) {
            r44Var.k = h(r44Var, m);
        }
        a2.E0((e96) r44Var.k);
    }

    @Override // o.nj3
    public Drawable e(r44 r44Var) {
        Drawable drawable;
        if (p(r44Var)) {
            return null;
        }
        hi6 a2 = m(r44Var).y(r44Var.c).a(k(r44Var));
        if (r44Var.t == 0) {
            r44Var.t = Integer.MIN_VALUE;
        }
        if (r44Var.u == 0) {
            r44Var.u = Integer.MIN_VALUE;
        }
        v44 v44Var = r44Var.w;
        if (v44Var != null) {
            v44Var.onLoadStart();
        }
        aw2 W0 = a2.W0(r44Var.t, r44Var.u);
        if (r44Var.k == null) {
            r44Var.k = W0;
        }
        v44 v44Var2 = r44Var.w;
        if (v44Var2 != null) {
            v44Var2.setTarget(W0);
        }
        try {
            long j = r44Var.x;
            if (j > 0) {
                drawable = (Drawable) W0.get(j, TimeUnit.MILLISECONDS);
            } else {
                drawable = (Drawable) W0.get();
            }
            v44 v44Var3 = r44Var.w;
            if (v44Var3 != null) {
                v44Var3.onResourceReady(drawable);
            }
            return drawable;
        } catch (Exception e) {
            e.printStackTrace();
            v44 v44Var4 = r44Var.w;
            if (v44Var4 != null) {
                v44Var4.onLoadFailed();
            }
            return null;
        }
    }

    public final e96 f(r44 r44Var) {
        return new e96((ax7) r44Var.k, r44Var.w);
    }

    public final e96 g(r44 r44Var) {
        return new e96(new qw1(r44Var.j), r44Var.w);
    }

    public final e96 h(r44 r44Var, ti6 ti6Var) {
        return new e96(a36.d(ti6Var, r44Var.t, r44Var.u), r44Var.w);
    }

    public final g88 i() {
        return yw1.l(new kw1.a().b(true));
    }

    public final e96 j(r44 r44Var) {
        return new e96(new b(r44Var.j), r44Var.w);
    }

    public final xi6 k(r44 r44Var) {
        xi6 xi6Var = new xi6();
        int i = r44Var.l;
        if (i != 0) {
            xi6Var = (xi6) xi6Var.e0(i);
        } else {
            Drawable drawable = r44Var.f645o;
            if (drawable != null) {
                xi6Var = (xi6) xi6Var.f0(drawable);
            }
        }
        int i2 = r44Var.m;
        if (i2 != 0) {
            xi6Var = (xi6) xi6Var.m(i2);
        } else {
            Drawable drawable2 = r44Var.p;
            if (drawable2 != null) {
                xi6Var = (xi6) xi6Var.n(drawable2);
            }
        }
        int i3 = r44Var.n;
        if (i3 != 0) {
            xi6Var = (xi6) xi6Var.o(i3);
        } else {
            Drawable drawable3 = r44Var.q;
            if (drawable3 != null) {
                xi6Var = (xi6) xi6Var.p(drawable3);
            }
        }
        xi6 x = x(r44Var, r(r44Var, s(r44Var, v(r44Var, q(r44Var, u(r44Var, xi6Var))))));
        w(x, r44Var);
        return x;
    }

    public final hi6 l(r44 r44Var) {
        hi6 hi6Var;
        boolean z;
        hi6 w;
        hi6 y;
        hi6 y2;
        ti6 m = m(r44Var);
        if (r44Var.a == 5) {
            hi6Var = m.c();
            z = true;
        } else {
            hi6Var = null;
            z = false;
        }
        if (!TextUtils.isEmpty(r44Var.c)) {
            if (hi6Var != null) {
                w = hi6Var.Q0(r44Var.c);
            } else {
                w = m.y(r44Var.c);
            }
        } else {
            Uri uri = r44Var.d;
            if (uri != null) {
                if (hi6Var != null) {
                    w = hi6Var.M0(uri);
                } else {
                    w = m.u(uri);
                }
            } else if (hi6Var != null) {
                w = hi6Var.O0(Integer.valueOf(r44Var.b));
            } else {
                w = m.w(Integer.valueOf(r44Var.b));
            }
        }
        hi6 a2 = w.a(k(r44Var));
        if (!TextUtils.isEmpty(r44Var.e)) {
            if (z) {
                y2 = m.c().Q0(r44Var.e);
            } else {
                y2 = m.y(r44Var.e);
            }
            a2 = a2.X0(y2);
        }
        if (!TextUtils.isEmpty(r44Var.r)) {
            if (z) {
                y = m.c().Q0(r44Var.r);
            } else {
                y = m.y(r44Var.r);
            }
            a2 = a2.B0(y).a(k(r44Var));
        }
        if (r44Var.E) {
            a2 = a2.Y0(i());
        }
        if (r44Var.D != null) {
            return a2.J0(new a(r44Var));
        }
        return a2;
    }

    public final ti6 m(r44 r44Var) {
        Fragment fragment = r44Var.g;
        if (fragment != null) {
            return com.bumptech.glide.a.u(fragment);
        }
        androidx.fragment.app.Fragment fragment2 = r44Var.h;
        if (fragment2 != null) {
            return com.bumptech.glide.a.x(fragment2);
        }
        View view = r44Var.i;
        if (view != null) {
            return com.bumptech.glide.a.w(view);
        }
        Context context = r44Var.f;
        if (context != null) {
            return com.bumptech.glide.a.v(context);
        }
        throw new IllegalStateException("glide: context or fragment is null");
    }

    public final void n(r44 r44Var, hi6 hi6Var) {
        int i = r44Var.a;
        if (i != 2 && i != 3) {
            hi6Var.E0(g(r44Var));
        } else {
            hi6Var.E0(j(r44Var));
        }
    }

    public final void o(r44 r44Var, hi6 hi6Var) {
        if (r44Var.a != 5) {
            hi6Var.E0(f(r44Var));
        } else {
            hi6Var.E0(new e96((ax7) r44Var.k, r44Var.w));
        }
    }

    public final boolean p(r44 r44Var) {
        Activity activity;
        if (r44Var == null) {
            Log.e(a, "glide: no config");
            return true;
        } else if (r44Var.b == 0 && TextUtils.isEmpty(r44Var.c) && r44Var.d == null) {
            Log.e(a, "glide: no url");
            t(r44Var);
            return true;
        } else {
            Fragment fragment = r44Var.g;
            if (fragment == null && r44Var.h == null && r44Var.i == null && r44Var.f == null) {
                return true;
            }
            if (fragment != null) {
                activity = uv7.a(fragment.getActivity());
            } else {
                androidx.fragment.app.Fragment fragment2 = r44Var.h;
                if (fragment2 != null) {
                    activity = uv7.a(fragment2.getActivity());
                } else {
                    View view = r44Var.i;
                    if (view != null) {
                        activity = uv7.a(view.getContext());
                    } else {
                        Context context = r44Var.f;
                        if (context != null) {
                            activity = uv7.a(context);
                        } else {
                            activity = null;
                        }
                    }
                }
            }
            if (activity != null && uv7.b(activity)) {
                return false;
            }
            if (activity != null || !(r44Var.f instanceof Application)) {
                return true;
            }
            return false;
        }
    }

    public final xi6 q(r44 r44Var, xi6 xi6Var) {
        xm1 xm1Var;
        DiskCacheStrategy diskCacheStrategy = r44Var.F;
        if (diskCacheStrategy != null) {
            int i = c.d[diskCacheStrategy.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                xm1Var = null;
                            } else {
                                xm1Var = xm1.d;
                            }
                        } else {
                            xm1Var = xm1.b;
                        }
                    } else {
                        xm1Var = xm1.c;
                    }
                } else {
                    xm1Var = xm1.e;
                }
            } else {
                xm1Var = xm1.a;
            }
            if (xm1Var != null) {
                return (xi6) xi6Var.i(xm1Var);
            }
            return xi6Var;
        }
        return xi6Var;
    }

    public final xi6 r(r44 r44Var, xi6 xi6Var) {
        if (r44Var.H) {
            return (xi6) xi6Var.k();
        }
        return xi6Var;
    }

    public final xi6 s(r44 r44Var, xi6 xi6Var) {
        DownsampleStrategy downsampleStrategy = r44Var.G;
        if (downsampleStrategy != null) {
            switch (c.b[downsampleStrategy.ordinal()]) {
                case 1:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.g);
                case 2:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.a);
                case 3:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.b);
                case 4:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.c);
                case 5:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.d);
                case 6:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.e);
                case 7:
                    return (xi6) xi6Var.l(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.f);
                default:
                    return xi6Var;
            }
        }
        return xi6Var;
    }

    public final void t(r44 r44Var) {
        View view = r44Var.i;
        if (!(view instanceof ImageView)) {
            return;
        }
        int i = r44Var.l;
        if (i != 0) {
            ((ImageView) view).setImageResource(i);
        }
        Drawable drawable = r44Var.f645o;
        if (drawable != null) {
            ((ImageView) r44Var.i).setImageDrawable(drawable);
        }
    }

    public final xi6 u(r44 r44Var, xi6 xi6Var) {
        com.bumptech.glide.Priority valueOf;
        Priority priority = r44Var.v;
        if (priority != null) {
            int i = c.c[priority.ordinal()];
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                valueOf = com.bumptech.glide.Priority.NORMAL;
            } else {
                valueOf = com.bumptech.glide.Priority.valueOf(r44Var.v.name());
            }
            return (xi6) xi6Var.g0(valueOf);
        }
        return xi6Var;
    }

    public final xi6 v(r44 r44Var, xi6 xi6Var) {
        ImageView.ScaleType scaleType = r44Var.s;
        if (scaleType != null) {
            int i = c.a[scaleType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return (xi6) xi6Var.q();
                    }
                    return xi6Var;
                }
                return (xi6) xi6Var.e();
            }
            return (xi6) xi6Var.c();
        }
        return xi6Var;
    }

    public final void w(xi6 xi6Var, r44 r44Var) {
        int i = r44Var.z;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    xi6Var.r0(new RoundedCornersTransformation(r44Var.A, 0));
                    return;
                }
                return;
            }
            xi6Var.f();
            return;
        }
        xi6Var.r0(new e81());
    }

    public final xi6 x(r44 r44Var, xi6 xi6Var) {
        if (r44Var.I) {
            return (xi6) xi6Var.o0(true);
        }
        return xi6Var;
    }
}
