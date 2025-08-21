package o;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class gx {
    public final long e;
    public final Executor f;
    public it7 i;
    public jt7 a = null;
    public final Handler b = new Handler(Looper.getMainLooper());
    public Runnable c = null;
    public final Object d = new Object();
    public int g = 0;
    public long h = SystemClock.uptimeMillis();
    public boolean j = false;
    public final Runnable k = new a();
    public final Runnable l = new b();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gx gxVar = gx.this;
            gxVar.f.execute(gxVar.l);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (gx.this.d) {
                try {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    gx gxVar = gx.this;
                    if (uptimeMillis - gxVar.h < gxVar.e) {
                        return;
                    }
                    if (gxVar.g != 0) {
                        return;
                    }
                    Runnable runnable = gxVar.c;
                    if (runnable != null) {
                        runnable.run();
                        it7 it7Var = gx.this.i;
                        if (it7Var != null && it7Var.isOpen()) {
                            try {
                                gx.this.i.close();
                            } catch (IOException e) {
                                ug7.a(e);
                            }
                            gx.this.i = null;
                        }
                        return;
                    }
                    throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public gx(long j, TimeUnit timeUnit, Executor executor) {
        this.e = timeUnit.toMillis(j);
        this.f = executor;
    }

    public void a() {
        synchronized (this.d) {
            try {
                this.j = true;
                it7 it7Var = this.i;
                if (it7Var != null) {
                    it7Var.close();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.d) {
            try {
                int i = this.g;
                if (i > 0) {
                    int i2 = i - 1;
                    this.g = i2;
                    if (i2 == 0) {
                        if (this.i == null) {
                            return;
                        }
                        this.b.postDelayed(this.k, this.e);
                    }
                    return;
                }
                throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object c(tv2 tv2Var) {
        try {
            return tv2Var.apply(e());
        } finally {
            b();
        }
    }

    public it7 d() {
        it7 it7Var;
        synchronized (this.d) {
            it7Var = this.i;
        }
        return it7Var;
    }

    public it7 e() {
        synchronized (this.d) {
            try {
                this.b.removeCallbacks(this.k);
                this.g++;
                if (!this.j) {
                    it7 it7Var = this.i;
                    if (it7Var != null && it7Var.isOpen()) {
                        return this.i;
                    }
                    jt7 jt7Var = this.a;
                    if (jt7Var != null) {
                        it7 writableDatabase = jt7Var.getWritableDatabase();
                        this.i = writableDatabase;
                        return writableDatabase;
                    }
                    throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                throw new IllegalStateException("Attempting to open already closed database.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(jt7 jt7Var) {
        if (this.a != null) {
            Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        } else {
            this.a = jt7Var;
        }
    }

    public boolean g() {
        return !this.j;
    }

    public void h(Runnable runnable) {
        this.c = runnable;
    }
}
