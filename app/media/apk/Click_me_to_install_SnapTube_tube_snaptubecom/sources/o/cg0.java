package o;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes4.dex */
public class cg0 implements ExecutorService {
    public final BlockingQueue a;
    public int b;
    public final List c;
    public final long d;
    public final AtomicInteger e;
    public final String f;
    public boolean g;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Callable a;
        public final /* synthetic */ d b;

        public a(Callable callable, d dVar) {
            this.a = callable;
            this.b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.d(this.a.call());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ d b;
        public final /* synthetic */ Object c;

        public b(Runnable runnable, d dVar, Object obj) {
            this.a = runnable;
            this.b = dVar;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
                this.b.d(this.c);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ d b;

        public c(Runnable runnable, d dVar) {
            this.a = runnable;
            this.b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
                this.b.d(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: classes4.dex */
    public final class d implements Future {
        public Runnable a;
        public boolean b;
        public Object c;
        public final CountDownLatch d;

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            boolean g = cg0.this.g(this.a, z);
            this.b = g;
            return g;
        }

        public final void d(Object obj) {
            this.c = obj;
            this.d.countDown();
        }

        public final void e(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            this.d.await();
            return this.c;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.b;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            if (this.d.getCount() == 0) {
                return true;
            }
            return false;
        }

        public d() {
            this.d = new CountDownLatch(1);
        }

        @Override // java.util.concurrent.Future
        public Object get(long j, TimeUnit timeUnit) {
            this.d.await(j, timeUnit);
            return this.c;
        }
    }

    public cg0(int i) {
        this(i, 0L, null);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        long currentTimeMillis;
        long millis;
        synchronized (this.c) {
            do {
                try {
                    if (!this.c.isEmpty()) {
                        currentTimeMillis = System.currentTimeMillis();
                        millis = timeUnit.toMillis(j);
                        this.c.wait(millis);
                    } else {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } while (System.currentTimeMillis() - currentTimeMillis < millis);
            return false;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (this.g) {
            return;
        }
        synchronized (this.a) {
            this.a.add(runnable);
        }
        synchronized (this.c) {
            try {
                if (this.c.size() < this.b) {
                    i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(Runnable runnable, boolean z) {
        boolean remove;
        if (z) {
            synchronized (this.c) {
                try {
                    for (e eVar : this.c) {
                        if (eVar.b() == runnable) {
                            eVar.interrupt();
                            return true;
                        }
                    }
                } finally {
                }
            }
        }
        synchronized (this.a) {
            remove = this.a.remove(runnable);
        }
        return remove;
    }

    public void h(int i) {
        this.b = i;
        if (this.a.size() > 0 && this.c.size() < i) {
            synchronized (this.c) {
                while (this.c.size() < i) {
                    try {
                        i();
                    } finally {
                    }
                }
            }
        }
    }

    public final void i() {
        e eVar;
        if (this.f != null) {
            eVar = new e(this.f + "-" + this.e.getAndIncrement());
        } else {
            eVar = new e();
        }
        this.c.add(eVar);
        eVar.start();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.g;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        if (this.g && this.c.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        synchronized (this.a) {
            this.a.clear();
        }
        synchronized (this.c) {
            try {
                for (Thread thread : this.c) {
                    thread.interrupt();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = true;
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        LinkedList linkedList = new LinkedList();
        synchronized (this.a) {
            this.a.drainTo(linkedList);
            this.a.clear();
        }
        synchronized (this.c) {
            try {
                for (Thread thread : this.c) {
                    thread.interrupt();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = true;
        return linkedList;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        if (!this.g) {
            d dVar = new d();
            a aVar = new a(callable, dVar);
            dVar.e(aVar);
            execute(aVar);
            return dVar;
        }
        throw new RejectedExecutionException("This executive service is shut down already.");
    }

    /* loaded from: classes4.dex */
    public final class e extends Thread {
        public Runnable a;

        public e() {
        }

        public final Runnable b() {
            return this.a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!cg0.this.g) {
                try {
                    Thread.interrupted();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (cg0.this.c.size() > cg0.this.b) {
                    break;
                }
                if (cg0.this.d > 0) {
                    this.a = (Runnable) cg0.this.a.poll(cg0.this.d, TimeUnit.MILLISECONDS);
                } else {
                    this.a = (Runnable) cg0.this.a.poll();
                }
                Runnable runnable = this.a;
                if (runnable == null) {
                    break;
                }
                runnable.run();
                this.a = null;
            }
            synchronized (cg0.this.c) {
                try {
                    cg0.this.c.remove(this);
                    if (cg0.this.c.isEmpty()) {
                        cg0.this.c.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public e(String str) {
            super(str);
        }
    }

    public cg0(int i, long j) {
        this(i, new LinkedBlockingQueue(), j, null);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public cg0(int i, long j, String str) {
        this(i, new LinkedBlockingQueue(), j, str);
    }

    public cg0(int i, BlockingQueue blockingQueue, long j, String str) {
        this.c = new LinkedList();
        this.e = new AtomicInteger(0);
        this.b = i;
        this.a = blockingQueue;
        this.d = j;
        this.f = str;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        if (!this.g) {
            d dVar = new d();
            b bVar = new b(runnable, dVar, obj);
            dVar.e(bVar);
            execute(bVar);
            return dVar;
        }
        throw new RejectedExecutionException("This executive service is shut down already.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        if (!this.g) {
            d dVar = new d();
            c cVar = new c(runnable, dVar);
            dVar.e(cVar);
            execute(cVar);
            return dVar;
        }
        throw new RejectedExecutionException("This executive service is shut down already.");
    }
}
