package o;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class gj {
    public static final ThreadLocal g = new ThreadLocal();
    public c d;
    public final xa7 a = new xa7();
    public final ArrayList b = new ArrayList();
    public final a c = new a();
    public long e = 0;
    public boolean f = false;

    /* loaded from: classes.dex */
    public class a {
        public a() {
        }

        public void a() {
            gj.this.e = SystemClock.uptimeMillis();
            gj gjVar = gj.this;
            gjVar.c(gjVar.e);
            if (gj.this.b.size() > 0) {
                gj.this.e().a();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean a(long j);
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        public final a a;

        public c(a aVar) {
            this.a = aVar;
        }

        public abstract void a();
    }

    /* loaded from: classes.dex */
    public static class d extends c {
        public final Choreographer b;
        public final Choreographer.FrameCallback c;

        /* loaded from: classes.dex */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                d.this.a.a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.b = Choreographer.getInstance();
            this.c = new a();
        }

        @Override // o.gj.c
        public void a() {
            this.b.postFrameCallback(this.c);
        }
    }

    public static gj d() {
        ThreadLocal threadLocal = g;
        if (threadLocal.get() == null) {
            threadLocal.set(new gj());
        }
        return (gj) threadLocal.get();
    }

    public void a(b bVar, long j) {
        if (this.b.size() == 0) {
            e().a();
        }
        if (!this.b.contains(bVar)) {
            this.b.add(bVar);
        }
        if (j > 0) {
            this.a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    public final void b() {
        if (this.f) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                if (this.b.get(size) == null) {
                    this.b.remove(size);
                }
            }
            this.f = false;
        }
    }

    public void c(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.b.size(); i++) {
            b bVar = (b) this.b.get(i);
            if (bVar != null && f(bVar, uptimeMillis)) {
                bVar.a(j);
            }
        }
        b();
    }

    public c e() {
        if (this.d == null) {
            this.d = new d(this.c);
        }
        return this.d;
    }

    public final boolean f(b bVar, long j) {
        Long l = (Long) this.a.get(bVar);
        if (l == null) {
            return true;
        }
        if (l.longValue() < j) {
            this.a.remove(bVar);
            return true;
        }
        return false;
    }

    public void g(b bVar) {
        this.a.remove(bVar);
        int indexOf = this.b.indexOf(bVar);
        if (indexOf >= 0) {
            this.b.set(indexOf, null);
            this.f = true;
        }
    }
}
