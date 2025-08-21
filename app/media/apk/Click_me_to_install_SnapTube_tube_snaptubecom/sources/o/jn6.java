package o;

import java.io.PrintStream;
import java.util.Queue;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
/* loaded from: classes5.dex */
public class jn6 implements qr7 {
    public static final int d;
    public Queue a;
    public final int b;
    public volatile Object c;

    static {
        int i;
        if (er5.b()) {
            i = 16;
        } else {
            i = 128;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                i = Integer.parseInt(property);
            } catch (NumberFormatException e) {
                PrintStream printStream = System.err;
                printStream.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e.getMessage());
            }
        }
        d = i;
    }

    public jn6(Queue queue, int i) {
        this.a = queue;
        this.b = i;
    }

    public static jn6 a() {
        if (wd8.b()) {
            return new jn6(true, d);
        }
        return new jn6();
    }

    public static jn6 b() {
        if (wd8.b()) {
            return new jn6(false, d);
        }
        return new jn6();
    }

    public Object c(Object obj) {
        return NotificationLite.e(obj);
    }

    public boolean d(Object obj) {
        return NotificationLite.f(obj);
    }

    public boolean e() {
        Queue queue = this.a;
        if (queue != null && !queue.isEmpty()) {
            return false;
        }
        return true;
    }

    public void f() {
        if (this.c == null) {
            this.c = NotificationLite.b();
        }
    }

    public void g(Object obj) {
        boolean z;
        boolean z2;
        synchronized (this) {
            try {
                Queue queue = this.a;
                z = true;
                z2 = false;
                if (queue != null) {
                    z2 = !queue.offer(NotificationLite.h(obj));
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            if (!z2) {
                return;
            }
            throw new MissingBackpressureException();
        }
        throw new IllegalStateException("This instance has been unsubscribed and the queue is no longer usable.");
    }

    public Object h() {
        synchronized (this) {
            try {
                Queue queue = this.a;
                if (queue == null) {
                    return null;
                }
                Object peek = queue.peek();
                Object obj = this.c;
                if (peek == null && obj != null && queue.peek() == null) {
                    peek = obj;
                }
                return peek;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object i() {
        synchronized (this) {
            try {
                Queue queue = this.a;
                if (queue == null) {
                    return null;
                }
                Object poll = queue.poll();
                Object obj = this.c;
                if (poll == null && obj != null && queue.peek() == null) {
                    this.c = null;
                    poll = obj;
                }
                return poll;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    public synchronized void j() {
    }

    @Override // o.qr7
    public void unsubscribe() {
        j();
    }

    public jn6(boolean z, int i) {
        this.a = z ? new zk7(i) : new ll7(i);
        this.b = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jn6() {
        /*
            r2 = this;
            o.sl7 r0 = new o.sl7
            int r1 = o.jn6.d
            r0.<init>(r1)
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.jn6.<init>():void");
    }
}
