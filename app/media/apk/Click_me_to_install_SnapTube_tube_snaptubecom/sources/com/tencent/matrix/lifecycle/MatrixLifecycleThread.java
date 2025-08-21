package com.tencent.matrix.lifecycle;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tencent.matrix.lifecycle.MatrixLifecycleThread;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.av0;
import o.cr3;
import o.dd8;
import o.gj4;
import o.hj4;
import o.i14;
import o.lv2;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class MatrixLifecycleThread {
    public static LifecycleThreadConfig a;
    public static final i14 b;
    public static final ArrayList c;
    public static final i14 d;
    public static final ConcurrentHashMap e;
    public static final MatrixLifecycleThread f;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/tencent/matrix/lifecycle/MatrixLifecycleThread$IdleSynchronousQueue;", "Ljava/util/concurrent/SynchronousQueue;", "Ljava/lang/Runnable;", "<init>", "()V", "", PubnativeInsightCrashModel.ERROR_TIMEOUT, "Ljava/util/concurrent/TimeUnit;", "unit", "poll", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "take", CampaignEx.JSON_KEY_AD_R, "Lo/dd8;", "idle", "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/LinkedBlockingQueue;", "idleQueue", "Ljava/util/concurrent/LinkedBlockingQueue;", "lib_release"}, k = 1, mv = {1, 4, 1})
    /* loaded from: classes4.dex */
    public static final class IdleSynchronousQueue extends SynchronousQueue<Runnable> {
        private final LinkedBlockingQueue<Runnable> idleQueue = new LinkedBlockingQueue<>();

        @Override // java.util.concurrent.SynchronousQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
        public final /* bridge */ boolean contains(Object obj) {
            if (obj != null ? obj instanceof Runnable : true) {
                return contains((Runnable) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public final void idle(@NotNull Runnable runnable) {
            cr3.f(runnable, CampaignEx.JSON_KEY_AD_R);
            MatrixLifecycleThread matrixLifecycleThread = MatrixLifecycleThread.f;
            matrixLifecycleThread.f(MatrixLifecycleThread.c(matrixLifecycleThread));
            this.idleQueue.offer(runnable);
        }

        @Override // java.util.concurrent.SynchronousQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
        public final /* bridge */ boolean remove(Object obj) {
            if (obj != null ? obj instanceof Runnable : true) {
                return remove((Runnable) obj);
            }
            return false;
        }

        @Override // java.util.concurrent.SynchronousQueue, java.util.AbstractCollection, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(Runnable runnable) {
            return super.contains((Object) runnable);
        }

        public /* bridge */ boolean remove(Runnable runnable) {
            return super.remove((Object) runnable);
        }

        @Override // java.util.concurrent.SynchronousQueue, java.util.concurrent.BlockingQueue
        @NotNull
        public Runnable take() {
            Runnable poll = this.idleQueue.poll();
            if (poll != null) {
                return poll;
            }
            Object take = super.take();
            cr3.e(take, "super.take()");
            return (Runnable) take;
        }

        @Override // java.util.concurrent.SynchronousQueue, java.util.concurrent.BlockingQueue
        @Nullable
        public Runnable poll(long j, @Nullable TimeUnit timeUnit) {
            Runnable poll = this.idleQueue.poll();
            return poll != null ? poll : (Runnable) super.poll(j, timeUnit);
        }

        @Override // java.util.concurrent.SynchronousQueue, java.util.Queue
        @Nullable
        public Runnable poll() {
            Runnable poll = this.idleQueue.poll();
            return poll != null ? poll : (Runnable) super.poll();
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public static final C0469a c = new C0469a(null);
        public final String a;
        public final long b;

        /* renamed from: com.tencent.matrix.lifecycle.MatrixLifecycleThread$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0469a {
            public C0469a() {
            }

            public final a a(Runnable runnable) {
                if (runnable == null) {
                    return new a("", System.currentTimeMillis());
                }
                return new a(runnable.toString(), System.currentTimeMillis());
            }

            public /* synthetic */ C0469a(nf1 nf1Var) {
                this();
            }
        }

        public a() {
            this(null, 0L, 3, null);
        }

        public final String a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    return cr3.a(this.a, aVar.a) && this.b == aVar.b;
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            String str = this.a;
            int hashCode = str != null ? str.hashCode() : 0;
            long j = this.b;
            return (hashCode * 31) + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            return "TaskInfo(task=" + this.a + ", time=" + this.b + ")";
        }

        public a(String str, long j) {
            cr3.f(str, "task");
            this.a = str;
            this.b = j;
        }

        public /* synthetic */ a(String str, long j, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Runnable {
        public final /* synthetic */ Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            a.C0469a c0469a = a.c;
            a a = c0469a.a(this.a);
            MatrixLifecycleThread matrixLifecycleThread = MatrixLifecycleThread.f;
            ConcurrentHashMap c = MatrixLifecycleThread.c(matrixLifecycleThread);
            Thread currentThread = Thread.currentThread();
            cr3.e(currentThread, "Thread.currentThread()");
            c.put(currentThread, a);
            this.a.run();
            ConcurrentHashMap c2 = MatrixLifecycleThread.c(matrixLifecycleThread);
            Thread currentThread2 = Thread.currentThread();
            cr3.e(currentThread2, "Thread.currentThread()");
            c2.put(currentThread2, c0469a.a(null));
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (currentTimeMillis2 > 500) {
                MatrixLifecycleThread.b(matrixLifecycleThread).a().invoke(toString(), Long.valueOf(currentTimeMillis2));
            }
        }

        public String toString() {
            return this.a.toString();
        }
    }

    static {
        final MatrixLifecycleThread matrixLifecycleThread = new MatrixLifecycleThread();
        f = matrixLifecycleThread;
        a = new LifecycleThreadConfig(0, 0L, null, null, 15, null);
        b = kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.tencent.matrix.lifecycle.MatrixLifecycleThread$handler$2
            @Override // o.tu2
            @NotNull
            public final Handler invoke() {
                HandlerThread c2 = gj4.c("matrix_li", 5);
                cr3.e(c2, "MatrixHandlerThread.getN…i\", Thread.NORM_PRIORITY)");
                return new Handler(c2.getLooper());
            }
        });
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            arrayList.add("matrix_x_" + i);
        }
        c = arrayList;
        d = kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.tencent.matrix.lifecycle.MatrixLifecycleThread$executor$2

            /* loaded from: classes4.dex */
            public static final class a extends ThreadPoolExecutor {
                public final /* synthetic */ MatrixLifecycleThread.IdleSynchronousQueue b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(MatrixLifecycleThread.IdleSynchronousQueue idleSynchronousQueue, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
                    super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
                    this.b = idleSynchronousQueue;
                }

                @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    MatrixLifecycleThread.b bVar;
                    if (runnable != null) {
                        bVar = MatrixLifecycleThread.f.i(runnable);
                    } else {
                        bVar = null;
                    }
                    super.execute(bVar);
                }
            }

            /* loaded from: classes4.dex */
            public static final class b implements ThreadFactory {
                public static final b a = new b();

                /* loaded from: classes4.dex */
                public static final class a implements Runnable {
                    public final /* synthetic */ Runnable a;

                    public a(Runnable runnable) {
                        this.a = runnable;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList;
                        ArrayList arrayList2;
                        ArrayList arrayList3;
                        Thread currentThread = Thread.currentThread();
                        cr3.e(currentThread, "Thread.currentThread()");
                        String name = currentThread.getName();
                        int myTid = Process.myTid();
                        long currentTimeMillis = System.currentTimeMillis();
                        hj4.c("Matrix.Lifecycle.Thread", "thread run: tid = " + myTid + ", name =" + name, new Object[0]);
                        this.a.run();
                        MatrixLifecycleThread matrixLifecycleThread = MatrixLifecycleThread.f;
                        arrayList = MatrixLifecycleThread.c;
                        synchronized (arrayList) {
                            arrayList2 = MatrixLifecycleThread.c;
                            arrayList2.add(name);
                            StringBuilder sb = new StringBuilder();
                            sb.append("thread(");
                            sb.append(myTid);
                            sb.append(',');
                            sb.append(name);
                            sb.append(") finished, alive time ");
                            sb.append(System.currentTimeMillis() - currentTimeMillis);
                            sb.append(", now pool size = ");
                            arrayList3 = MatrixLifecycleThread.c;
                            sb.append(5 - arrayList3.size());
                            hj4.c("Matrix.Lifecycle.Thread", sb.toString(), new Object[0]);
                            dd8 dd8Var = dd8.a;
                        }
                    }
                }

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    String str;
                    Thread currentThread = Thread.currentThread();
                    cr3.e(currentThread, "Thread.currentThread()");
                    ThreadGroup threadGroup = currentThread.getThreadGroup();
                    a aVar = new a(runnable);
                    MatrixLifecycleThread matrixLifecycleThread = MatrixLifecycleThread.f;
                    arrayList = MatrixLifecycleThread.c;
                    synchronized (arrayList) {
                        arrayList2 = MatrixLifecycleThread.c;
                        str = (String) av0.F(arrayList2);
                    }
                    if (str == null) {
                        str = "matrix_x_x";
                    }
                    return new Thread(threadGroup, aVar, str, 0L);
                }
            }

            /* loaded from: classes4.dex */
            public static final class c implements RejectedExecutionHandler {
                public final /* synthetic */ MatrixLifecycleThread.IdleSynchronousQueue a;

                public c(MatrixLifecycleThread.IdleSynchronousQueue idleSynchronousQueue) {
                    this.a = idleSynchronousQueue;
                }

                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    MatrixLifecycleThread.IdleSynchronousQueue idleSynchronousQueue = this.a;
                    cr3.e(runnable, CampaignEx.JSON_KEY_AD_R);
                    idleSynchronousQueue.idle(runnable);
                }
            }

            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final a invoke() {
                MatrixLifecycleThread.IdleSynchronousQueue idleSynchronousQueue = new MatrixLifecycleThread.IdleSynchronousQueue();
                return new a(idleSynchronousQueue, 0, 5, 30L, TimeUnit.SECONDS, idleSynchronousQueue, b.a, new c(idleSynchronousQueue));
            }
        });
        e = new ConcurrentHashMap();
    }

    public static final /* synthetic */ LifecycleThreadConfig b(MatrixLifecycleThread matrixLifecycleThread) {
        return a;
    }

    public static final /* synthetic */ ConcurrentHashMap c(MatrixLifecycleThread matrixLifecycleThread) {
        return e;
    }

    public final void f(ConcurrentHashMap concurrentHashMap) {
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((a) entry.getValue()).a().length() != 0) {
                long currentTimeMillis = System.currentTimeMillis() - ((a) entry.getValue()).b();
                if (currentTimeMillis > TimeUnit.SECONDS.toMillis(30L)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dispatcher Thread Not Responding:\n");
                    StackTraceElement[] stackTrace = ((Thread) entry.getKey()).getStackTrace();
                    cr3.e(stackTrace, "it.key.stackTrace");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append("\tat " + stackTraceElement + '\n');
                    }
                    String sb2 = sb.toString();
                    cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
                    lv2 b2 = a.b();
                    String name = ((Thread) entry.getKey()).getName();
                    cr3.e(name, "it.key.name");
                    b2.invoke(name, sb2, Long.valueOf(currentTimeMillis));
                }
            }
        }
    }

    public final ThreadPoolExecutor g() {
        return (ThreadPoolExecutor) d.getValue();
    }

    public final Handler h() {
        return (Handler) b.getValue();
    }

    public final b i(Runnable runnable) {
        return new b(runnable);
    }
}
