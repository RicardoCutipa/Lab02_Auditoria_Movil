package o;

import android.util.Log;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes2.dex */
public class x01 {
    public static final Map d = new HashMap();
    public static final Executor e = new c56();
    public final ExecutorService a;
    public final j11 b;
    public Task c = null;

    /* loaded from: classes2.dex */
    public static class b implements OnSuccessListener, OnFailureListener, OnCanceledListener {
        public final CountDownLatch a;

        public b() {
            this.a = new CountDownLatch(1);
        }

        public boolean a(long j, TimeUnit timeUnit) {
            return this.a.await(j, timeUnit);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(Object obj) {
            this.a.countDown();
        }
    }

    public x01(ExecutorService executorService, j11 j11Var) {
        this.a = executorService;
        this.b = j11Var;
    }

    public static Object c(Task task, long j, TimeUnit timeUnit) {
        b bVar = new b();
        Executor executor = e;
        task.addOnSuccessListener(executor, bVar);
        task.addOnFailureListener(executor, bVar);
        task.addOnCanceledListener(executor, bVar);
        if (bVar.a(j, timeUnit)) {
            if (task.isSuccessful()) {
                return task.getResult();
            }
            throw new ExecutionException(task.getException());
        }
        throw new TimeoutException("Task await timed out.");
    }

    public static synchronized x01 h(ExecutorService executorService, j11 j11Var) {
        x01 x01Var;
        synchronized (x01.class) {
            try {
                String b2 = j11Var.b();
                Map map = d;
                if (!map.containsKey(b2)) {
                    map.put(b2, new x01(executorService, j11Var));
                }
                x01Var = (x01) map.get(b2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return x01Var;
    }

    public void d() {
        synchronized (this) {
            this.c = Tasks.forResult(null);
        }
        this.b.a();
    }

    public synchronized Task e() {
        try {
            Task task = this.c;
            if (task != null) {
                if (task.isComplete() && !this.c.isSuccessful()) {
                }
            }
            ExecutorService executorService = this.a;
            final j11 j11Var = this.b;
            Objects.requireNonNull(j11Var);
            this.c = Tasks.call(executorService, new Callable() { // from class: o.u01
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j11.this.d();
                }
            });
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public com.google.firebase.remoteconfig.internal.a f() {
        return g(5L);
    }

    public com.google.firebase.remoteconfig.internal.a g(long j) {
        synchronized (this) {
            try {
                Task task = this.c;
                if (task != null && task.isSuccessful()) {
                    return (com.google.firebase.remoteconfig.internal.a) this.c.getResult();
                }
                try {
                    return (com.google.firebase.remoteconfig.internal.a) c(e(), j, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ Void i(com.google.firebase.remoteconfig.internal.a aVar) {
        return this.b.e(aVar);
    }

    public final /* synthetic */ Task j(boolean z, com.google.firebase.remoteconfig.internal.a aVar, Void r3) {
        if (z) {
            m(aVar);
        }
        return Tasks.forResult(aVar);
    }

    public Task k(com.google.firebase.remoteconfig.internal.a aVar) {
        return l(aVar, true);
    }

    public Task l(final com.google.firebase.remoteconfig.internal.a aVar, final boolean z) {
        return Tasks.call(this.a, new Callable() { // from class: o.v01
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void i;
                i = x01.this.i(aVar);
                return i;
            }
        }).onSuccessTask(this.a, new SuccessContinuation() { // from class: o.w01
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                Task j;
                j = x01.this.j(z, aVar, (Void) obj);
                return j;
            }
        });
    }

    public final synchronized void m(com.google.firebase.remoteconfig.internal.a aVar) {
        this.c = Tasks.forResult(aVar);
    }
}
