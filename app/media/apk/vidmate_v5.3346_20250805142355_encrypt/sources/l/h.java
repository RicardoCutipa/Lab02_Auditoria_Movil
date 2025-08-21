package l;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import l.e;
/* compiled from: WindowInsetsCompat.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final k f2213a;

    /* compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static Field f2214a;

        /* renamed from: b  reason: collision with root package name */
        public static Field f2215b;

        /* renamed from: c  reason: collision with root package name */
        public static Field f2216c;

        /* renamed from: d  reason: collision with root package name */
        public static boolean f2217d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2214a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2215b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f2216c = declaredField3;
                declaredField3.setAccessible(true);
                f2217d = true;
            } catch (ReflectiveOperationException e) {
                StringBuilder c6 = c.b.c("Failed to get visible insets from AttachInfo ");
                c6.append(e.getMessage());
                Log.w("WindowInsetsCompat", c6.toString(), e);
            }
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class b extends e {

        /* renamed from: c  reason: collision with root package name */
        public static Field f2218c = null;

        /* renamed from: d  reason: collision with root package name */
        public static boolean f2219d = false;
        public static Constructor<WindowInsets> e = null;

        /* renamed from: f  reason: collision with root package name */
        public static boolean f2220f = false;

        /* renamed from: a  reason: collision with root package name */
        public WindowInsets f2221a = e();

        /* renamed from: b  reason: collision with root package name */
        public h.a f2222b;

        private static WindowInsets e() {
            if (!f2219d) {
                try {
                    f2218c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f2219d = true;
            }
            Field field = f2218c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!f2220f) {
                try {
                    e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                f2220f = true;
            }
            Constructor<WindowInsets> constructor = e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // l.h.e
        public h b() {
            a();
            h b6 = h.b(this.f2221a, null);
            b6.f2213a.j(null);
            b6.f2213a.l(this.f2222b);
            return b6;
        }

        @Override // l.h.e
        public void c(h.a aVar) {
            this.f2222b = aVar;
        }

        @Override // l.h.e
        public void d(h.a aVar) {
            WindowInsets windowInsets = this.f2221a;
            if (windowInsets != null) {
                this.f2221a = windowInsets.replaceSystemWindowInsets(aVar.f1773a, aVar.f1774b, aVar.f1775c, aVar.f1776d);
            }
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class c extends e {

        /* renamed from: a  reason: collision with root package name */
        public final WindowInsets.Builder f2223a = new WindowInsets.Builder();

        @Override // l.h.e
        public h b() {
            a();
            h b6 = h.b(this.f2223a.build(), null);
            b6.f2213a.j(null);
            return b6;
        }

        @Override // l.h.e
        public void c(h.a aVar) {
            this.f2223a.setStableInsets(aVar.b());
        }

        @Override // l.h.e
        public void d(h.a aVar) {
            this.f2223a.setSystemWindowInsets(aVar.b());
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class d extends c {
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class e {
        public e() {
            this(new h());
        }

        public final void a() {
        }

        public h b() {
            throw null;
        }

        public void c(h.a aVar) {
            throw null;
        }

        public void d(h.a aVar) {
            throw null;
        }

        public e(h hVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class f extends k {

        /* renamed from: f  reason: collision with root package name */
        public static boolean f2224f = false;

        /* renamed from: g  reason: collision with root package name */
        public static Method f2225g;

        /* renamed from: h  reason: collision with root package name */
        public static Class<?> f2226h;

        /* renamed from: i  reason: collision with root package name */
        public static Field f2227i;

        /* renamed from: j  reason: collision with root package name */
        public static Field f2228j;

        /* renamed from: c  reason: collision with root package name */
        public final WindowInsets f2229c;

        /* renamed from: d  reason: collision with root package name */
        public h.a f2230d;
        public h.a e;

        public f(h hVar, WindowInsets windowInsets) {
            super(hVar);
            this.f2230d = null;
            this.f2229c = windowInsets;
        }

        private h.a m(View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f2224f) {
                    n();
                }
                Method method = f2225g;
                if (method == null || f2226h == null || f2227i == null) {
                    return null;
                }
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2227i.get(f2228j.get(invoke));
                    if (rect == null) {
                        return null;
                    }
                    return h.a.a(rect.left, rect.top, rect.right, rect.bottom);
                } catch (ReflectiveOperationException unused) {
                    return null;
                }
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @SuppressLint({"PrivateApi"})
        private static void n() {
            try {
                f2225g = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2226h = cls;
                f2227i = cls.getDeclaredField("mVisibleInsets");
                f2228j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f2227i.setAccessible(true);
                f2228j.setAccessible(true);
            } catch (ReflectiveOperationException unused) {
            }
            f2224f = true;
        }

        @Override // l.h.k
        public void d(View view) {
            h.a m6 = m(view);
            if (m6 == null) {
                m6 = h.a.e;
            }
            o(m6);
        }

        @Override // l.h.k
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.e, ((f) obj).e);
        }

        @Override // l.h.k
        public final h.a g() {
            if (this.f2230d == null) {
                this.f2230d = h.a.a(this.f2229c.getSystemWindowInsetLeft(), this.f2229c.getSystemWindowInsetTop(), this.f2229c.getSystemWindowInsetRight(), this.f2229c.getSystemWindowInsetBottom());
            }
            return this.f2230d;
        }

        @Override // l.h.k
        public boolean i() {
            return this.f2229c.isRound();
        }

        @Override // l.h.k
        public void j(h.a[] aVarArr) {
        }

        @Override // l.h.k
        public void k(h hVar) {
        }

        public void o(h.a aVar) {
            this.e = aVar;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class g extends f {

        /* renamed from: k  reason: collision with root package name */
        public h.a f2231k;

        public g(h hVar, WindowInsets windowInsets) {
            super(hVar, windowInsets);
            this.f2231k = null;
        }

        @Override // l.h.k
        public h b() {
            return h.b(this.f2229c.consumeStableInsets(), null);
        }

        @Override // l.h.k
        public h c() {
            return h.b(this.f2229c.consumeSystemWindowInsets(), null);
        }

        @Override // l.h.k
        public final h.a f() {
            if (this.f2231k == null) {
                this.f2231k = h.a.a(this.f2229c.getStableInsetLeft(), this.f2229c.getStableInsetTop(), this.f2229c.getStableInsetRight(), this.f2229c.getStableInsetBottom());
            }
            return this.f2231k;
        }

        @Override // l.h.k
        public boolean h() {
            return this.f2229c.isConsumed();
        }

        @Override // l.h.k
        public void l(h.a aVar) {
            this.f2231k = aVar;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: l.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0036h extends g {
        public C0036h(h hVar, WindowInsets windowInsets) {
            super(hVar, windowInsets);
        }

        @Override // l.h.k
        public h a() {
            return h.b(this.f2229c.consumeDisplayCutout(), null);
        }

        @Override // l.h.k
        public l.a e() {
            DisplayCutout displayCutout = this.f2229c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new l.a(displayCutout);
        }

        @Override // l.h.f, l.h.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0036h)) {
                return false;
            }
            C0036h c0036h = (C0036h) obj;
            if (Objects.equals(this.f2229c, c0036h.f2229c) && Objects.equals(this.e, c0036h.e)) {
                return true;
            }
            return false;
        }

        @Override // l.h.k
        public int hashCode() {
            return this.f2229c.hashCode();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class i extends C0036h {
        public i(h hVar, WindowInsets windowInsets) {
            super(hVar, windowInsets);
        }

        @Override // l.h.g, l.h.k
        public void l(h.a aVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class j extends i {

        /* renamed from: l  reason: collision with root package name */
        public static final /* synthetic */ int f2232l = 0;

        static {
            h.b(WindowInsets.CONSUMED, null);
        }

        public j(h hVar, WindowInsets windowInsets) {
            super(hVar, windowInsets);
        }

        @Override // l.h.f, l.h.k
        public final void d(View view) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int f2233b = 0;

        /* renamed from: a  reason: collision with root package name */
        public final h f2234a;

        static {
            e bVar;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                bVar = new d();
            } else if (i6 >= 29) {
                bVar = new c();
            } else {
                bVar = new b();
            }
            bVar.b().f2213a.a().f2213a.b().f2213a.c();
        }

        public k(h hVar) {
            this.f2234a = hVar;
        }

        public h a() {
            return this.f2234a;
        }

        public h b() {
            return this.f2234a;
        }

        public h c() {
            return this.f2234a;
        }

        public void d(View view) {
        }

        public l.a e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            if (i() == kVar.i() && h() == kVar.h() && k.b.a(g(), kVar.g()) && k.b.a(f(), kVar.f()) && k.b.a(e(), kVar.e())) {
                return true;
            }
            return false;
        }

        public h.a f() {
            return h.a.e;
        }

        public h.a g() {
            return h.a.e;
        }

        public boolean h() {
            return false;
        }

        public int hashCode() {
            return k.b.b(Boolean.valueOf(i()), Boolean.valueOf(h()), g(), f(), e());
        }

        public boolean i() {
            return false;
        }

        public void j(h.a[] aVarArr) {
        }

        public void k(h hVar) {
        }

        public void l(h.a aVar) {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i6 = j.f2232l;
        } else {
            int i7 = k.f2233b;
        }
    }

    public h(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f2213a = new j(this, windowInsets);
        } else if (i6 >= 29) {
            this.f2213a = new i(this, windowInsets);
        } else if (i6 >= 28) {
            this.f2213a = new C0036h(this, windowInsets);
        } else {
            this.f2213a = new g(this, windowInsets);
        }
    }

    public static h b(WindowInsets windowInsets, View view) {
        h j6;
        windowInsets.getClass();
        h hVar = new h(windowInsets);
        if (view != null) {
            int i6 = l.e.f2206a;
            if (e.a.b(view)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    j6 = e.d.a(view);
                } else {
                    j6 = e.c.j(view);
                }
                hVar.f2213a.k(j6);
                hVar.f2213a.d(view.getRootView());
            }
        }
        return hVar;
    }

    public final WindowInsets a() {
        k kVar = this.f2213a;
        if (kVar instanceof f) {
            return ((f) kVar).f2229c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        return k.b.a(this.f2213a, ((h) obj).f2213a);
    }

    public final int hashCode() {
        k kVar = this.f2213a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    public h() {
        this.f2213a = new k(this);
    }
}
