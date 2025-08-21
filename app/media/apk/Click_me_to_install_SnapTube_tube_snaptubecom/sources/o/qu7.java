package o;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import coil.RealImageLoader;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import o.n35;
/* loaded from: classes.dex */
public final class qu7 implements ComponentCallbacks2, n35.b {
    public static final a f = new a(null);
    public final Context a;
    public final WeakReference b;
    public final n35 c;
    public volatile boolean d;
    public final AtomicBoolean e;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public qu7(RealImageLoader realImageLoader, Context context, boolean z) {
        cr3.f(realImageLoader, "imageLoader");
        cr3.f(context, "context");
        this.a = context;
        this.b = new WeakReference(realImageLoader);
        n35.a aVar = n35.a;
        realImageLoader.i();
        n35 a2 = aVar.a(context, z, this, null);
        this.c = a2;
        this.d = a2.a();
        this.e = new AtomicBoolean(false);
        context.registerComponentCallbacks(this);
    }

    @Override // o.n35.b
    public void a(boolean z) {
        RealImageLoader realImageLoader = (RealImageLoader) this.b.get();
        if (realImageLoader == null) {
            c();
            return;
        }
        this.d = z;
        realImageLoader.i();
    }

    public final boolean b() {
        return this.d;
    }

    public final void c() {
        if (this.e.getAndSet(true)) {
            return;
        }
        this.a.unregisterComponentCallbacks(this);
        this.c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        cr3.f(configuration, "newConfig");
        if (((RealImageLoader) this.b.get()) == null) {
            c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        dd8 dd8Var;
        RealImageLoader realImageLoader = (RealImageLoader) this.b.get();
        if (realImageLoader == null) {
            dd8Var = null;
        } else {
            realImageLoader.m(i);
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            c();
        }
    }
}
