package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.engine.h;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import o.jj6;
import o.w16;
import o.yx3;
/* loaded from: classes.dex */
public final class a {
    public final boolean a;
    public final Executor b;
    public final Map c;
    public final ReferenceQueue d;
    public h.a e;
    public volatile boolean f;

    /* renamed from: com.bumptech.glide.load.engine.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ThreadFactoryC0065a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0066a implements Runnable {
            public final /* synthetic */ Runnable a;

            public RunnableC0066a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0066a(runnable), "glide-active-resources");
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends WeakReference {
        public final yx3 a;
        public final boolean b;
        public jj6 c;

        public c(yx3 yx3Var, h hVar, ReferenceQueue referenceQueue, boolean z) {
            super(hVar, referenceQueue);
            jj6 jj6Var;
            this.a = (yx3) w16.d(yx3Var);
            if (hVar.f() && z) {
                jj6Var = (jj6) w16.d(hVar.d());
            } else {
                jj6Var = null;
            }
            this.c = jj6Var;
            this.b = hVar.f();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0065a()));
    }

    public synchronized void a(yx3 yx3Var, h hVar) {
        c cVar = (c) this.c.put(yx3Var, new c(yx3Var, hVar, this.d, this.a));
        if (cVar != null) {
            cVar.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(c cVar) {
        jj6 jj6Var;
        synchronized (this) {
            this.c.remove(cVar.a);
            if (cVar.b && (jj6Var = cVar.c) != null) {
                this.e.c(cVar.a, new h(jj6Var, true, false, cVar.a, this.e));
            }
        }
    }

    public synchronized void d(yx3 yx3Var) {
        c cVar = (c) this.c.remove(yx3Var);
        if (cVar != null) {
            cVar.a();
        }
    }

    public synchronized h e(yx3 yx3Var) {
        c cVar = (c) this.c.get(yx3Var);
        if (cVar == null) {
            return null;
        }
        h hVar = (h) cVar.get();
        if (hVar == null) {
            c(cVar);
        }
        return hVar;
    }

    public void f(h.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    public a(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
