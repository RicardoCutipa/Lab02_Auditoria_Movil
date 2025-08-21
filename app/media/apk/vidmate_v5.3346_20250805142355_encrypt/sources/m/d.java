package m;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import m.e;
import m.g;
/* compiled from: Fragment.java */
/* loaded from: classes.dex */
public class d implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.g, androidx.lifecycle.p {
    public static final d.f<String, Class<?>> O = new d.f<>();
    public static final Object P = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean E;
    public ViewGroup F;
    public View G;
    public boolean H;
    public b J;
    public boolean K;
    public boolean L;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f2309b;

    /* renamed from: c  reason: collision with root package name */
    public SparseArray<Parcelable> f2310c;
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public Bundle f2312f;

    /* renamed from: g  reason: collision with root package name */
    public d f2313g;

    /* renamed from: i  reason: collision with root package name */
    public int f2315i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2316j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2317k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2318l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2319m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2320n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2321o;

    /* renamed from: p  reason: collision with root package name */
    public int f2322p;

    /* renamed from: q  reason: collision with root package name */
    public g f2323q;

    /* renamed from: r  reason: collision with root package name */
    public f f2324r;

    /* renamed from: s  reason: collision with root package name */
    public g f2325s;

    /* renamed from: t  reason: collision with root package name */
    public h f2326t;

    /* renamed from: u  reason: collision with root package name */
    public androidx.lifecycle.o f2327u;

    /* renamed from: v  reason: collision with root package name */
    public d f2328v;

    /* renamed from: w  reason: collision with root package name */
    public int f2329w;

    /* renamed from: x  reason: collision with root package name */
    public int f2330x;

    /* renamed from: y  reason: collision with root package name */
    public String f2331y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2332z;

    /* renamed from: a  reason: collision with root package name */
    public int f2308a = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f2311d = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f2314h = -1;
    public boolean D = true;
    public boolean I = true;
    public androidx.lifecycle.h M = new androidx.lifecycle.h(this);
    public androidx.lifecycle.k<androidx.lifecycle.g> N = new androidx.lifecycle.k<>();

    /* compiled from: Fragment.java */
    /* loaded from: classes.dex */
    public class a extends a2.a {
        public a() {
        }

        @Override // a2.a
        public final d i(Context context, String str, Bundle bundle) {
            d.this.f2324r.getClass();
            return d.g(context, str, bundle);
        }

        @Override // a2.a
        public final View l(int i6) {
            d.this.getClass();
            throw new IllegalStateException("Fragment does not have a view");
        }

        @Override // a2.a
        public final boolean m() {
            d.this.getClass();
            return false;
        }
    }

    /* compiled from: Fragment.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public View f2334a;

        /* renamed from: b  reason: collision with root package name */
        public Animator f2335b;

        /* renamed from: c  reason: collision with root package name */
        public int f2336c;

        /* renamed from: d  reason: collision with root package name */
        public int f2337d;
        public int e;

        /* renamed from: f  reason: collision with root package name */
        public int f2338f;

        /* renamed from: g  reason: collision with root package name */
        public Object f2339g;

        /* renamed from: h  reason: collision with root package name */
        public Object f2340h;

        /* renamed from: i  reason: collision with root package name */
        public Object f2341i;

        public b() {
            Object obj = d.P;
            this.f2339g = obj;
            this.f2340h = obj;
            this.f2341i = obj;
        }
    }

    /* compiled from: Fragment.java */
    /* loaded from: classes.dex */
    public static class c extends RuntimeException {
        public c(String str, ReflectiveOperationException reflectiveOperationException) {
            super(str, reflectiveOperationException);
        }
    }

    public static d g(Context context, String str, Bundle bundle) {
        try {
            d.f<String, Class<?>> fVar = O;
            Class<?> cls = fVar.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                fVar.put(str, cls);
            }
            d dVar = (d) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(dVar.getClass().getClassLoader());
                dVar.B(bundle);
            }
            return dVar;
        } catch (ClassNotFoundException e) {
            throw new c("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e6) {
            throw new c("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e6);
        } catch (InstantiationException e7) {
            throw new c("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e7);
        } catch (NoSuchMethodException e8) {
            throw new c(c.b.b("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e8);
        } catch (InvocationTargetException e9) {
            throw new c(c.b.b("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e9);
        }
    }

    public final void A(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            if (this.f2325s == null) {
                h();
            }
            this.f2325s.o0(parcelable, this.f2326t);
            this.f2326t = null;
            g gVar = this.f2325s;
            gVar.f2371p = false;
            gVar.f2372q = false;
            gVar.V(1);
        }
    }

    public final void B(Bundle bundle) {
        if (this.f2311d >= 0) {
            g gVar = this.f2323q;
            boolean z5 = false;
            if (gVar != null && (gVar.f2371p || gVar.f2372q)) {
                z5 = true;
            }
            if (z5) {
                throw new IllegalStateException("Fragment already active and state has been saved");
            }
        }
        this.f2312f = bundle;
    }

    public final void C(int i6, d dVar) {
        this.f2311d = i6;
        if (dVar != null) {
            this.e = dVar.e + ":" + this.f2311d;
            return;
        }
        StringBuilder c6 = c.b.c("android:fragment:");
        c6.append(this.f2311d);
        this.e = c6.toString();
    }

    public final void D(int i6) {
        if (this.J == null && i6 == 0) {
            return;
        }
        c().f2337d = i6;
    }

    public final void E(g.f fVar) {
        c();
        this.J.getClass();
        if (fVar != null && fVar != null) {
            fVar.f2386a++;
        }
    }

    @Override // androidx.lifecycle.g
    public final androidx.lifecycle.e a() {
        return this.M;
    }

    @Override // androidx.lifecycle.p
    public final androidx.lifecycle.o b() {
        Context context;
        f fVar = this.f2324r;
        if (fVar == null) {
            context = null;
        } else {
            context = fVar.f2353b;
        }
        if (context != null) {
            if (this.f2327u == null) {
                this.f2327u = new androidx.lifecycle.o();
            }
            return this.f2327u;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final b c() {
        if (this.J == null) {
            this.J = new b();
        }
        return this.J;
    }

    public final d d(String str) {
        if (str.equals(this.e)) {
            return this;
        }
        g gVar = this.f2325s;
        if (gVar != null) {
            return gVar.d0(str);
        }
        return null;
    }

    public final View e() {
        b bVar = this.J;
        if (bVar == null) {
            return null;
        }
        return bVar.f2334a;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final Animator f() {
        b bVar = this.J;
        if (bVar == null) {
            return null;
        }
        return bVar.f2335b;
    }

    public final void h() {
        if (this.f2324r != null) {
            g gVar = new g();
            this.f2325s = gVar;
            f fVar = this.f2324r;
            a aVar = new a();
            if (gVar.f2367l == null) {
                gVar.f2367l = fVar;
                gVar.f2368m = aVar;
                gVar.f2369n = this;
                return;
            }
            throw new IllegalStateException("Already attached");
        }
        throw new IllegalStateException("Fragment has not been attached yet.");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void i(Bundle bundle) {
        this.E = true;
    }

    public void j(Context context) {
        Activity activity;
        this.E = true;
        f fVar = this.f2324r;
        if (fVar == null) {
            activity = null;
        } else {
            activity = fVar.f2352a;
        }
        if (activity != null) {
            this.E = true;
        }
    }

    public void k(Bundle bundle) {
        boolean z5;
        this.E = true;
        A(bundle);
        g gVar = this.f2325s;
        if (gVar != null) {
            if (gVar.f2366k >= 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                gVar.f2371p = false;
                gVar.f2372q = false;
                gVar.V(1);
            }
        }
    }

    public void l() {
        this.E = true;
    }

    public void m() {
        this.E = true;
    }

    public LayoutInflater n(Bundle bundle) {
        f fVar = this.f2324r;
        if (fVar != null) {
            e.b bVar = (e.b) fVar;
            LayoutInflater cloneInContext = e.this.getLayoutInflater().cloneInContext(e.this);
            if (this.f2325s == null) {
                h();
                int i6 = this.f2308a;
                if (i6 >= 4) {
                    g gVar = this.f2325s;
                    gVar.f2371p = false;
                    gVar.f2372q = false;
                    gVar.V(4);
                } else if (i6 >= 3) {
                    g gVar2 = this.f2325s;
                    gVar2.f2371p = false;
                    gVar2.f2372q = false;
                    gVar2.V(3);
                } else if (i6 >= 2) {
                    g gVar3 = this.f2325s;
                    gVar3.f2371p = false;
                    gVar3.f2372q = false;
                    gVar3.V(2);
                } else if (i6 >= 1) {
                    g gVar4 = this.f2325s;
                    gVar4.f2371p = false;
                    gVar4.f2372q = false;
                    gVar4.V(1);
                }
            }
            g gVar5 = this.f2325s;
            gVar5.getClass();
            cloneInContext.setFactory2(gVar5);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void o(Bundle bundle) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.E = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        e eVar;
        f fVar = this.f2324r;
        if (fVar == null) {
            eVar = null;
        } else {
            eVar = (e) fVar.f2352a;
        }
        eVar.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.E = true;
    }

    public void p() {
        this.E = true;
    }

    public void q() {
        this.E = true;
    }

    public final void r() {
        this.E = true;
        g gVar = this.f2325s;
        if (gVar != null) {
            for (int i6 = 0; i6 < gVar.f2360d.size(); i6++) {
                d dVar = gVar.f2360d.get(i6);
                if (dVar != null) {
                    dVar.r();
                }
            }
        }
    }

    public final boolean s() {
        g gVar;
        if (!this.f2332z && (gVar = this.f2325s) != null && gVar.C()) {
            return true;
        }
        return false;
    }

    public final void t() {
        this.E = true;
        g gVar = this.f2325s;
        if (gVar != null) {
            for (int i6 = 0; i6 < gVar.f2360d.size(); i6++) {
                d dVar = gVar.f2360d.get(i6);
                if (dVar != null) {
                    dVar.t();
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        u1.a.k(this, sb);
        if (this.f2311d >= 0) {
            sb.append(" #");
            sb.append(this.f2311d);
        }
        if (this.f2329w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2329w));
        }
        if (this.f2331y != null) {
            sb.append(" ");
            sb.append(this.f2331y);
        }
        sb.append('}');
        return sb.toString();
    }

    public final void u(boolean z5) {
        g gVar = this.f2325s;
        if (gVar != null) {
            int size = gVar.f2360d.size();
            while (true) {
                size--;
                if (size >= 0) {
                    d dVar = gVar.f2360d.get(size);
                    if (dVar != null) {
                        dVar.u(z5);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final boolean v() {
        g gVar;
        if (!this.f2332z && (gVar = this.f2325s) != null && gVar.S()) {
            return true;
        }
        return false;
    }

    public final void w() {
        g gVar;
        if (!this.f2332z && (gVar = this.f2325s) != null) {
            gVar.T();
        }
    }

    public final void x(boolean z5) {
        g gVar = this.f2325s;
        if (gVar != null) {
            int size = gVar.f2360d.size();
            while (true) {
                size--;
                if (size >= 0) {
                    d dVar = gVar.f2360d.get(size);
                    if (dVar != null) {
                        dVar.x(z5);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final boolean y() {
        g gVar;
        if (this.f2332z || (gVar = this.f2325s) == null) {
            return false;
        }
        return false | gVar.U();
    }

    public final void z(Bundle bundle) {
        i p02;
        o(bundle);
        g gVar = this.f2325s;
        if (gVar != null && (p02 = gVar.p0()) != null) {
            bundle.putParcelable("android:support:fragments", p02);
        }
    }
}
