package o;
/* loaded from: classes2.dex */
public final class o01 {
    public final ut0 a;
    public boolean b;

    public o01() {
        this(ut0.a);
    }

    public synchronized void a() {
        while (!this.b) {
            wait();
        }
    }

    public synchronized boolean b() {
        boolean z;
        z = this.b;
        this.b = false;
        return z;
    }

    public synchronized boolean c() {
        return this.b;
    }

    public synchronized boolean d() {
        if (this.b) {
            return false;
        }
        this.b = true;
        notifyAll();
        return true;
    }

    public o01(ut0 ut0Var) {
        this.a = ut0Var;
    }
}
