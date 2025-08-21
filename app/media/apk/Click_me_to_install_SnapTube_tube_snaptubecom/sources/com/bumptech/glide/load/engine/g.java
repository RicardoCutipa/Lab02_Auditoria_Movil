package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import o.g06;
import o.hd2;
import o.jj6;
import o.ln7;
import o.mj6;
import o.r32;
import o.r62;
import o.w16;
import o.xx2;
import o.yx3;
/* loaded from: classes.dex */
public class g implements DecodeJob.b, hd2.f {
    public static final c z = new c();
    public final e a;
    public final ln7 b;
    public final h.a c;
    public final g06 d;
    public final c e;
    public final r32 f;
    public final xx2 g;
    public final xx2 h;
    public final xx2 i;
    public final xx2 j;
    public final AtomicInteger k;
    public yx3 l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f79o;
    public boolean p;
    public jj6 q;
    public DataSource r;
    public boolean s;
    public GlideException t;
    public boolean u;
    public h v;
    public DecodeJob w;
    public volatile boolean x;
    public boolean y;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final mj6 a;

        public a(mj6 mj6Var) {
            this.a = mj6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (g.this) {
                    if (g.this.a.b(this.a)) {
                        g.this.f(this.a);
                    }
                    g.this.i();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public final mj6 a;

        public b(mj6 mj6Var) {
            this.a = mj6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (g.this) {
                    if (g.this.a.b(this.a)) {
                        g.this.v.b();
                        g.this.g(this.a);
                        g.this.r(this.a);
                    }
                    g.this.i();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public h a(jj6 jj6Var, boolean z, yx3 yx3Var, h.a aVar) {
            return new h(jj6Var, z, true, yx3Var, aVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public final mj6 a;
        public final Executor b;

        public d(mj6 mj6Var, Executor executor) {
            this.a = mj6Var;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class e implements Iterable {
        public final List a;

        public e() {
            this(new ArrayList(2));
        }

        public static d d(mj6 mj6Var) {
            return new d(mj6Var, r62.a());
        }

        public void a(mj6 mj6Var, Executor executor) {
            this.a.add(new d(mj6Var, executor));
        }

        public boolean b(mj6 mj6Var) {
            return this.a.contains(d(mj6Var));
        }

        public e c() {
            return new e(new ArrayList(this.a));
        }

        public void clear() {
            this.a.clear();
        }

        public void e(mj6 mj6Var) {
            this.a.remove(d(mj6Var));
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.a.iterator();
        }

        public int size() {
            return this.a.size();
        }

        public e(List list) {
            this.a = list;
        }
    }

    public g(xx2 xx2Var, xx2 xx2Var2, xx2 xx2Var3, xx2 xx2Var4, r32 r32Var, h.a aVar, g06 g06Var) {
        this(xx2Var, xx2Var2, xx2Var3, xx2Var4, r32Var, aVar, g06Var, z);
    }

    private boolean m() {
        if (!this.u && !this.s && !this.x) {
            return false;
        }
        return true;
    }

    private synchronized void q() {
        if (this.l != null) {
            this.a.clear();
            this.l = null;
            this.v = null;
            this.q = null;
            this.u = false;
            this.x = false;
            this.s = false;
            this.y = false;
            this.w.y(false);
            this.w = null;
            this.t = null;
            this.r = null;
            this.d.b(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void a(mj6 mj6Var, Executor executor) {
        try {
            this.b.c();
            this.a.a(mj6Var, executor);
            if (this.s) {
                k(1);
                executor.execute(new b(mj6Var));
            } else if (this.u) {
                k(1);
                executor.execute(new a(mj6Var));
            } else {
                w16.a(!this.x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void b(jj6 jj6Var, DataSource dataSource, boolean z2) {
        synchronized (this) {
            this.q = jj6Var;
            this.r = dataSource;
            this.y = z2;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(GlideException glideException) {
        synchronized (this) {
            this.t = glideException;
        }
        n();
    }

    @Override // o.hd2.f
    public ln7 d() {
        return this.b;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void e(DecodeJob decodeJob) {
        j().execute(decodeJob);
    }

    public void f(mj6 mj6Var) {
        try {
            mj6Var.c(this.t);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    public void g(mj6 mj6Var) {
        try {
            mj6Var.b(this.v, this.r, this.y);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    public void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.f();
        this.f.b(this, this.l);
    }

    public void i() {
        boolean z2;
        h hVar;
        synchronized (this) {
            try {
                this.b.c();
                w16.a(m(), "Not yet complete!");
                int decrementAndGet = this.k.decrementAndGet();
                if (decrementAndGet >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w16.a(z2, "Can't decrement below 0");
                if (decrementAndGet == 0) {
                    hVar = this.v;
                    q();
                } else {
                    hVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hVar != null) {
            hVar.g();
        }
    }

    public final xx2 j() {
        if (this.n) {
            return this.i;
        }
        if (this.f79o) {
            return this.j;
        }
        return this.h;
    }

    public synchronized void k(int i) {
        h hVar;
        w16.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (hVar = this.v) != null) {
            hVar.b();
        }
    }

    public synchronized g l(yx3 yx3Var, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = yx3Var;
        this.m = z2;
        this.n = z3;
        this.f79o = z4;
        this.p = z5;
        return this;
    }

    public void n() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.x) {
                    q();
                } else if (!this.a.isEmpty()) {
                    if (!this.u) {
                        this.u = true;
                        yx3 yx3Var = this.l;
                        e c2 = this.a.c();
                        k(c2.size() + 1);
                        this.f.d(this, yx3Var, null);
                        Iterator it2 = c2.iterator();
                        while (it2.hasNext()) {
                            d dVar = (d) it2.next();
                            dVar.b.execute(new a(dVar.a));
                        }
                        i();
                        return;
                    }
                    throw new IllegalStateException("Already failed once");
                } else {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.x) {
                    this.q.c();
                    q();
                } else if (!this.a.isEmpty()) {
                    if (!this.s) {
                        this.v = this.e.a(this.q, this.m, this.l, this.c);
                        this.s = true;
                        e c2 = this.a.c();
                        k(c2.size() + 1);
                        this.f.d(this, this.l, this.v);
                        Iterator it2 = c2.iterator();
                        while (it2.hasNext()) {
                            d dVar = (d) it2.next();
                            dVar.b.execute(new b(dVar.a));
                        }
                        i();
                        return;
                    }
                    throw new IllegalStateException("Already have resource");
                } else {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        return this.p;
    }

    public synchronized void r(mj6 mj6Var) {
        try {
            this.b.c();
            this.a.e(mj6Var);
            if (this.a.isEmpty()) {
                h();
                if (!this.s) {
                    if (this.u) {
                    }
                }
                if (this.k.get() == 0) {
                    q();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(DecodeJob decodeJob) {
        xx2 j;
        try {
            this.w = decodeJob;
            if (decodeJob.G()) {
                j = this.g;
            } else {
                j = j();
            }
            j.execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    public g(xx2 xx2Var, xx2 xx2Var2, xx2 xx2Var3, xx2 xx2Var4, r32 r32Var, h.a aVar, g06 g06Var, c cVar) {
        this.a = new e();
        this.b = ln7.a();
        this.k = new AtomicInteger();
        this.g = xx2Var;
        this.h = xx2Var2;
        this.i = xx2Var3;
        this.j = xx2Var4;
        this.f = r32Var;
        this.c = aVar;
        this.d = g06Var;
        this.e = cVar;
    }
}
