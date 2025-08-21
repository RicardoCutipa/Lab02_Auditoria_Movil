package p1;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n4 extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3816a;

    /* renamed from: b  reason: collision with root package name */
    public final BlockingQueue<k4<?>> f3817b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3818c = false;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j4 f3819d;

    public n4(j4 j4Var, String str, BlockingQueue<k4<?>> blockingQueue) {
        this.f3819d = j4Var;
        a1.n.g(blockingQueue);
        this.f3816a = new Object();
        this.f3817b = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.f3819d.f3657j) {
            if (!this.f3818c) {
                this.f3819d.f3658k.release();
                this.f3819d.f3657j.notifyAll();
                j4 j4Var = this.f3819d;
                if (this == j4Var.f3652d) {
                    j4Var.f3652d = null;
                } else if (this == j4Var.e) {
                    j4Var.e = null;
                } else {
                    j4Var.k().f3767g.b("Current scheduler thread is neither worker nor network");
                }
                this.f3818c = true;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i6;
        boolean z5 = false;
        while (!z5) {
            try {
                this.f3819d.f3658k.acquire();
                z5 = true;
            } catch (InterruptedException e) {
                this.f3819d.k().f3770j.a(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                k4<?> poll = this.f3817b.poll();
                if (poll != null) {
                    if (poll.f3680b) {
                        i6 = threadPriority;
                    } else {
                        i6 = 10;
                    }
                    Process.setThreadPriority(i6);
                    poll.run();
                } else {
                    synchronized (this.f3816a) {
                        if (this.f3817b.peek() == null) {
                            this.f3819d.getClass();
                            try {
                                this.f3816a.wait(30000L);
                            } catch (InterruptedException e6) {
                                this.f3819d.k().f3770j.a(e6, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f3819d.f3657j) {
                        if (this.f3817b.peek() == null) {
                            break;
                        }
                    }
                }
            }
            if (this.f3819d.r().x(null, m.f3759y0)) {
                a();
            }
        } finally {
            a();
        }
    }
}
