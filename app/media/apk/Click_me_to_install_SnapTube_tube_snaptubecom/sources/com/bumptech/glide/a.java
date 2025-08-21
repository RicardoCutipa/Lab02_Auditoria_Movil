package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.manager.b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.aq4;
import o.ax7;
import o.eo;
import o.j58;
import o.kk3;
import o.la0;
import o.nt;
import o.oi8;
import o.qh4;
import o.t21;
import o.ti6;
import o.w16;
import o.xi6;
/* loaded from: classes.dex */
public class a implements ComponentCallbacks2 {
    public static volatile a k;
    public static volatile boolean l;
    public final f a;
    public final la0 b;
    public final aq4 c;
    public final c d;
    public final nt e;
    public final com.bumptech.glide.manager.b f;
    public final t21 g;
    public final InterfaceC0060a i;
    public final List h = new ArrayList();
    public MemoryCategory j = MemoryCategory.NORMAL;

    /* renamed from: com.bumptech.glide.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0060a {
        xi6 build();
    }

    public a(Context context, f fVar, aq4 aq4Var, la0 la0Var, nt ntVar, com.bumptech.glide.manager.b bVar, t21 t21Var, int i, InterfaceC0060a interfaceC0060a, Map map, List list, List list2, eo eoVar, d dVar) {
        this.a = fVar;
        this.b = la0Var;
        this.e = ntVar;
        this.c = aq4Var;
        this.f = bVar;
        this.g = t21Var;
        this.i = interfaceC0060a;
        this.d = new c(context, ntVar, e.d(this, list2, eoVar), new kk3(), interfaceC0060a, map, list, fVar, dVar, i);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!l) {
            l = true;
            m(context, generatedAppGlideModule);
            l = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    public static a c(Context context) {
        if (k == null) {
            GeneratedAppGlideModule d = d(context.getApplicationContext());
            synchronized (a.class) {
                try {
                    if (k == null) {
                        a(context, d);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    public static com.bumptech.glide.manager.b l(Context context) {
        w16.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    public static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new b(), generatedAppGlideModule);
    }

    public static void n(Context context, b bVar, GeneratedAppGlideModule generatedAppGlideModule) {
        b.InterfaceC0072b interfaceC0072b;
        Context applicationContext = context.getApplicationContext();
        List emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            emptyList = new qh4(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            generatedAppGlideModule.d();
            Iterator it2 = emptyList.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it3 = emptyList.iterator();
            if (it3.hasNext()) {
                j58.a(it3.next());
                new StringBuilder().append("Discovered GlideModule from manifest: ");
                throw null;
            }
        }
        if (generatedAppGlideModule != null) {
            interfaceC0072b = generatedAppGlideModule.e();
        } else {
            interfaceC0072b = null;
        }
        bVar.f(interfaceC0072b);
        Iterator it4 = emptyList.iterator();
        if (!it4.hasNext()) {
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.b(applicationContext, bVar);
            }
            a a = bVar.a(applicationContext, emptyList, generatedAppGlideModule);
            applicationContext.registerComponentCallbacks(a);
            k = a;
            return;
        }
        j58.a(it4.next());
        throw null;
    }

    public static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static ti6 t(Activity activity) {
        return l(activity).j(activity);
    }

    public static ti6 u(Fragment fragment) {
        return l(fragment.getActivity()).k(fragment);
    }

    public static ti6 v(Context context) {
        return l(context).l(context);
    }

    public static ti6 w(View view) {
        return l(view.getContext()).m(view);
    }

    public static ti6 x(androidx.fragment.app.Fragment fragment) {
        return l(fragment.getContext()).n(fragment);
    }

    public static ti6 y(FragmentActivity fragmentActivity) {
        return l(fragmentActivity).o(fragmentActivity);
    }

    public void b() {
        oi8.b();
        this.c.c();
        this.b.c();
        this.e.c();
    }

    public nt e() {
        return this.e;
    }

    public la0 f() {
        return this.b;
    }

    public t21 g() {
        return this.g;
    }

    public Context h() {
        return this.d.getBaseContext();
    }

    public c i() {
        return this.d;
    }

    public Registry j() {
        return this.d.i();
    }

    public com.bumptech.glide.manager.b k() {
        return this.f;
    }

    public void o(ti6 ti6Var) {
        synchronized (this.h) {
            try {
                if (!this.h.contains(ti6Var)) {
                    this.h.add(ti6Var);
                } else {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    public boolean p(ax7 ax7Var) {
        synchronized (this.h) {
            try {
                for (ti6 ti6Var : this.h) {
                    if (ti6Var.F(ax7Var)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i) {
        oi8.b();
        synchronized (this.h) {
            try {
                for (ti6 ti6Var : this.h) {
                    ti6Var.onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.a(i);
        this.b.a(i);
        this.e.a(i);
    }

    public void s(ti6 ti6Var) {
        synchronized (this.h) {
            try {
                if (this.h.contains(ti6Var)) {
                    this.h.remove(ti6Var);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
