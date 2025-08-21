package o;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import o.b69;
/* loaded from: classes.dex */
public class s46 implements j62, np2 {
    public static final String l = gb4.f("Processor");
    public Context b;
    public androidx.work.a c;
    public rx7 d;
    public WorkDatabase e;
    public List h;
    public Map g = new HashMap();
    public Map f = new HashMap();
    public Set i = new HashSet();
    public final List j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();

    /* loaded from: classes.dex */
    public static class a implements Runnable {
        public j62 a;
        public String b;
        public i44 c;

        public a(j62 j62Var, String str, i44 i44Var) {
            this.a = j62Var;
            this.b = str;
            this.c = i44Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                z = ((Boolean) this.c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z = true;
            }
            this.a.e(this.b, z);
        }
    }

    public s46(Context context, androidx.work.a aVar, rx7 rx7Var, WorkDatabase workDatabase, List list) {
        this.b = context;
        this.c = aVar;
        this.d = rx7Var;
        this.e = workDatabase;
        this.h = list;
    }

    public static boolean d(String str, b69 b69Var) {
        if (b69Var != null) {
            b69Var.d();
            gb4.c().a(l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
            return true;
        }
        gb4.c().a(l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
        return false;
    }

    @Override // o.np2
    public void a(String str, mp2 mp2Var) {
        synchronized (this.k) {
            try {
                gb4.c().d(l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                b69 b69Var = (b69) this.g.remove(str);
                if (b69Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock b = ix8.b(this.b, "ProcessorForegroundLck");
                        this.a = b;
                        b.acquire();
                    }
                    this.f.put(str, b69Var);
                    ContextCompat.startForegroundService(this.b, androidx.work.impl.foreground.a.c(this.b, str, mp2Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.np2
    public void b(String str) {
        synchronized (this.k) {
            this.f.remove(str);
            m();
        }
    }

    public void c(j62 j62Var) {
        synchronized (this.k) {
            this.j.add(j62Var);
        }
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        synchronized (this.k) {
            try {
                this.g.remove(str);
                gb4.c().a(l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
                for (j62 j62Var : this.j) {
                    j62Var.e(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(String str) {
        boolean contains;
        synchronized (this.k) {
            contains = this.i.contains(str);
        }
        return contains;
    }

    public boolean g(String str) {
        boolean z;
        synchronized (this.k) {
            try {
                if (!this.g.containsKey(str) && !this.f.containsKey(str)) {
                    z = false;
                }
                z = true;
            } finally {
            }
        }
        return z;
    }

    public boolean h(String str) {
        boolean containsKey;
        synchronized (this.k) {
            containsKey = this.f.containsKey(str);
        }
        return containsKey;
    }

    public void i(j62 j62Var) {
        synchronized (this.k) {
            this.j.remove(j62Var);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.k) {
            try {
                if (g(str)) {
                    gb4.c().a(l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                b69 a2 = new b69.c(this.b, this.c, this.d, this, this.e, str).c(this.h).b(aVar).a();
                i44 b = a2.b();
                b.a(new a(this, str, b), this.d.a());
                this.g.put(str, a2);
                this.d.getBackgroundExecutor().execute(a2);
                gb4.c().a(l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean d;
        boolean z = false;
        synchronized (this.k) {
            try {
                gb4.c().a(l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.i.add(str);
                b69 b69Var = (b69) this.f.remove(str);
                if (b69Var != null) {
                    z = true;
                }
                if (b69Var == null) {
                    b69Var = (b69) this.g.remove(str);
                }
                d = d(str, b69Var);
                if (z) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public final void m() {
        synchronized (this.k) {
            try {
                if (!(!this.f.isEmpty())) {
                    this.b.startService(androidx.work.impl.foreground.a.d(this.b));
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean n(String str) {
        boolean d;
        synchronized (this.k) {
            gb4.c().a(l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            d = d(str, (b69) this.f.remove(str));
        }
        return d;
    }

    public boolean o(String str) {
        boolean d;
        synchronized (this.k) {
            gb4.c().a(l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            d = d(str, (b69) this.g.remove(str));
        }
        return d;
    }
}
