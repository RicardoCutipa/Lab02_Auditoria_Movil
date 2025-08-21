package o;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.Priority;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import o.s21;
/* loaded from: classes.dex */
public class ti6 implements ComponentCallbacks2, h24 {
    public static final xi6 l = (xi6) xi6.y0(Bitmap.class).V();
    public static final xi6 m = (xi6) xi6.y0(ix2.class).V();
    public static final xi6 n = (xi6) ((xi6) xi6.z0(xm1.c).g0(Priority.LOW)).o0(true);
    public final com.bumptech.glide.a a;
    public final Context b;
    public final c24 c;
    public final zi6 d;
    public final wi6 e;
    public final dx7 f;
    public final Runnable g;
    public final s21 h;
    public final CopyOnWriteArrayList i;
    public xi6 j;
    public boolean k;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ti6 ti6Var = ti6.this;
            ti6Var.c.a(ti6Var);
        }
    }

    /* loaded from: classes.dex */
    public class c implements s21.a {
        public final zi6 a;

        public c(zi6 zi6Var) {
            this.a = zi6Var;
        }

        @Override // o.s21.a
        public void a(boolean z) {
            if (z) {
                synchronized (ti6.this) {
                    this.a.e();
                }
            }
        }
    }

    public ti6(com.bumptech.glide.a aVar, c24 c24Var, wi6 wi6Var, Context context) {
        this(aVar, c24Var, wi6Var, new zi6(), aVar.g(), context);
    }

    public synchronized void A() {
        z();
        for (ti6 ti6Var : this.e.a()) {
            ti6Var.z();
        }
    }

    public synchronized void B() {
        this.d.d();
    }

    public synchronized void C() {
        this.d.f();
    }

    public synchronized void D(xi6 xi6Var) {
        this.j = (xi6) ((xi6) xi6Var.clone()).b();
    }

    public synchronized void E(ax7 ax7Var, ei6 ei6Var) {
        this.f.d(ax7Var);
        this.d.g(ei6Var);
    }

    public synchronized boolean F(ax7 ax7Var) {
        ei6 b2 = ax7Var.b();
        if (b2 == null) {
            return true;
        }
        if (this.d.a(b2)) {
            this.f.f(ax7Var);
            ax7Var.k(null);
            return true;
        }
        return false;
    }

    public final void G(ax7 ax7Var) {
        boolean F = F(ax7Var);
        ei6 b2 = ax7Var.b();
        if (!F && !this.a.p(ax7Var) && b2 != null) {
            ax7Var.k(null);
            b2.clear();
        }
    }

    public hi6 a(Class cls) {
        return new hi6(this.a, this, cls, this.b);
    }

    public hi6 c() {
        return a(Bitmap.class).a(l);
    }

    public hi6 d() {
        return a(Drawable.class);
    }

    public hi6 f() {
        return a(File.class).a(xi6.F0(true));
    }

    public hi6 g() {
        return a(ix2.class).a(m);
    }

    public void h(View view) {
        j(new b(view));
    }

    public void j(ax7 ax7Var) {
        if (ax7Var == null) {
            return;
        }
        G(ax7Var);
    }

    public List m() {
        return this.i;
    }

    public synchronized xi6 o() {
        return this.j;
    }

    @Override // o.h24
    public synchronized void onDestroy() {
        try {
            this.f.onDestroy();
            for (ax7 ax7Var : this.f.c()) {
                j(ax7Var);
            }
            this.f.a();
            this.d.b();
            this.c.c(this);
            this.c.c(this.h);
            oi8.w(this.g);
            this.a.s(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.h24
    public synchronized void onStart() {
        C();
        this.f.onStart();
    }

    @Override // o.h24
    public synchronized void onStop() {
        B();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            A();
        }
    }

    public g88 q(Class cls) {
        return this.a.i().e(cls);
    }

    public hi6 r(Bitmap bitmap) {
        return d().K0(bitmap);
    }

    public hi6 t(Drawable drawable) {
        return d().L0(drawable);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    public hi6 u(Uri uri) {
        return d().M0(uri);
    }

    public hi6 v(File file) {
        return d().N0(file);
    }

    public hi6 w(Integer num) {
        return d().O0(num);
    }

    public hi6 x(Object obj) {
        return d().P0(obj);
    }

    public hi6 y(String str) {
        return d().Q0(str);
    }

    public synchronized void z() {
        this.d.c();
    }

    public ti6(com.bumptech.glide.a aVar, c24 c24Var, wi6 wi6Var, zi6 zi6Var, t21 t21Var, Context context) {
        this.f = new dx7();
        a aVar2 = new a();
        this.g = aVar2;
        this.a = aVar;
        this.c = c24Var;
        this.e = wi6Var;
        this.d = zi6Var;
        this.b = context;
        s21 a2 = t21Var.a(context.getApplicationContext(), new c(zi6Var));
        this.h = a2;
        if (oi8.r()) {
            oi8.v(aVar2);
        } else {
            c24Var.a(this);
        }
        c24Var.a(a2);
        this.i = new CopyOnWriteArrayList(aVar.i().c());
        D(aVar.i().d());
        aVar.o(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* loaded from: classes.dex */
    public static class b extends z91 {
        public b(View view) {
            super(view);
        }

        @Override // o.z91
        public void f(Drawable drawable) {
        }

        @Override // o.ax7
        public void s(Drawable drawable) {
        }

        @Override // o.ax7
        public void i(Object obj, d88 d88Var) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
