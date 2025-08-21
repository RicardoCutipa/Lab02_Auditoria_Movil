package o;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
/* loaded from: classes.dex */
public class zd4 {
    public static Executor e = Executors.newCachedThreadPool();
    public final Set a;
    public final Set b;
    public final Handler c;
    public volatile xd4 d;

    /* loaded from: classes.dex */
    public class a extends FutureTask {
        public a(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    zd4.this.k((xd4) get());
                } catch (InterruptedException | ExecutionException e) {
                    zd4.this.k(new xd4(e));
                }
            }
        }
    }

    public zd4(Callable callable) {
        this(callable, false);
    }

    public synchronized zd4 c(sd4 sd4Var) {
        try {
            xd4 xd4Var = this.d;
            if (xd4Var != null && xd4Var.a() != null) {
                sd4Var.a(xd4Var.a());
            }
            this.b.add(sd4Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized zd4 d(sd4 sd4Var) {
        try {
            xd4 xd4Var = this.d;
            if (xd4Var != null && xd4Var.b() != null) {
                sd4Var.a(xd4Var.b());
            }
            this.a.add(sd4Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final /* synthetic */ void e() {
        xd4 xd4Var = this.d;
        if (xd4Var == null) {
            return;
        }
        if (xd4Var.b() != null) {
            h(xd4Var.b());
        } else {
            f(xd4Var.a());
        }
    }

    public final synchronized void f(Throwable th) {
        ArrayList<sd4> arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            ib4.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        for (sd4 sd4Var : arrayList) {
            sd4Var.a(th);
        }
    }

    public final void g() {
        this.c.post(new Runnable() { // from class: o.yd4
            @Override // java.lang.Runnable
            public final void run() {
                zd4.this.e();
            }
        });
    }

    public final synchronized void h(Object obj) {
        for (sd4 sd4Var : new ArrayList(this.a)) {
            sd4Var.a(obj);
        }
    }

    public synchronized zd4 i(sd4 sd4Var) {
        this.b.remove(sd4Var);
        return this;
    }

    public synchronized zd4 j(sd4 sd4Var) {
        this.a.remove(sd4Var);
        return this;
    }

    public final void k(xd4 xd4Var) {
        if (this.d == null) {
            this.d = xd4Var;
            g();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public zd4(Callable callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (z) {
            try {
                k((xd4) callable.call());
                return;
            } catch (Throwable th) {
                k(new xd4(th));
                return;
            }
        }
        e.execute(new a(callable));
    }
}
