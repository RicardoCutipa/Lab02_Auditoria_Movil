package o;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes.dex */
public class ni6 implements aw2, si6 {
    public static final a k = new a();
    public final int a;
    public final int b;
    public final boolean c;
    public final a d;
    public Object e;
    public ei6 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public GlideException j;

    /* loaded from: classes.dex */
    public static class a {
        public void a(Object obj) {
            obj.notifyAll();
        }

        public void b(Object obj, long j) {
            obj.wait(j);
        }
    }

    public ni6(int i, int i2) {
        this(i, i2, true, k);
    }

    @Override // o.ax7
    public synchronized ei6 b() {
        return this.f;
    }

    @Override // o.si6
    public synchronized boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
        this.i = true;
        this.j = glideException;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.g = true;
                this.d.a(this);
                ei6 ei6Var = null;
                if (z) {
                    ei6 ei6Var2 = this.f;
                    this.f = null;
                    ei6Var = ei6Var2;
                }
                if (ei6Var != null) {
                    ei6Var.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.si6
    public synchronized boolean d(Object obj, Object obj2, ax7 ax7Var, DataSource dataSource, boolean z) {
        this.h = true;
        this.e = obj;
        this.d.a(this);
        return false;
    }

    public final synchronized Object f(Long l) {
        try {
            if (this.c && !isDone()) {
                oi8.a();
            }
            if (!this.g) {
                if (!this.i) {
                    if (this.h) {
                        return this.e;
                    }
                    if (l == null) {
                        this.d.b(this, 0L);
                    } else if (l.longValue() > 0) {
                        long currentTimeMillis = System.currentTimeMillis();
                        long longValue = l.longValue() + currentTimeMillis;
                        while (!isDone() && currentTimeMillis < longValue) {
                            this.d.b(this, longValue - currentTimeMillis);
                            currentTimeMillis = System.currentTimeMillis();
                        }
                    }
                    if (!Thread.interrupted()) {
                        if (!this.i) {
                            if (!this.g) {
                                if (this.h) {
                                    return this.e;
                                }
                                throw new TimeoutException();
                            }
                            throw new CancellationException();
                        }
                        throw new ExecutionException(this.j);
                    }
                    throw new InterruptedException();
                }
                throw new ExecutionException(this.j);
            }
            throw new CancellationException();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return f(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // o.ax7
    public synchronized void i(Object obj, d88 d88Var) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.g && !this.h) {
            if (!this.i) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // o.ax7
    public synchronized void k(ei6 ei6Var) {
        this.f = ei6Var;
    }

    @Override // o.ax7
    public void l(sd7 sd7Var) {
        sd7Var.e(this.a, this.b);
    }

    @Override // o.ax7
    public synchronized void s(Drawable drawable) {
    }

    public String toString() {
        ei6 ei6Var;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                ei6Var = null;
                if (this.g) {
                    str = "CANCELLED";
                } else if (this.i) {
                    str = "FAILURE";
                } else if (this.h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    ei6Var = this.f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ei6Var != null) {
            return str2 + str + ", request=[" + ei6Var + "]]";
        }
        return str2 + str + "]";
    }

    public ni6(int i, int i2, boolean z, a aVar) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return f(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // o.h24
    public void onDestroy() {
    }

    @Override // o.h24
    public void onStart() {
    }

    @Override // o.h24
    public void onStop() {
    }

    @Override // o.ax7
    public void e(sd7 sd7Var) {
    }

    @Override // o.ax7
    public void n(Drawable drawable) {
    }

    @Override // o.ax7
    public void p(Drawable drawable) {
    }
}
