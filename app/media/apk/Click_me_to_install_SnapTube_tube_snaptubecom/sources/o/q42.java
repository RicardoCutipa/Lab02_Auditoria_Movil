package o;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public class q42 implements or7, t96 {
    public final Map a = new HashMap();
    public Queue b = new ArrayDeque();
    public final Executor c;

    public q42(Executor executor) {
        this.c = executor;
    }

    public static /* synthetic */ void f(Map.Entry entry, m42 m42Var) {
        ((v42) entry.getKey()).a(m42Var);
    }

    @Override // o.or7
    public synchronized void a(Class cls, Executor executor, v42 v42Var) {
        try {
            z16.b(cls);
            z16.b(v42Var);
            z16.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(cls)).put(v42Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.or7
    public void b(Class cls, v42 v42Var) {
        a(cls, this.c, v42Var);
    }

    public void d() {
        Queue<Object> queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            for (Object obj : queue) {
                j58.a(obj);
                g(null);
            }
        }
    }

    public final synchronized Set e(m42 m42Var) {
        throw null;
    }

    public void g(final m42 m42Var) {
        z16.b(m42Var);
        synchronized (this) {
            try {
                Queue queue = this.b;
                if (queue != null) {
                    queue.add(m42Var);
                    return;
                }
                for (final Map.Entry entry : e(m42Var)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, m42Var) { // from class: o.p42
                        public final /* synthetic */ Map.Entry a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            q42.f(this.a, null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
