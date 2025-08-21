package o;
/* loaded from: classes5.dex */
public final class tx7 extends hx7 {
    public final Runnable c;

    public tx7(Runnable runnable, long j, nx7 nx7Var) {
        super(j, nx7Var);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.c.run();
        } finally {
            this.b.a();
        }
    }

    public String toString() {
        return "Task[" + ce1.a(this.c) + '@' + ce1.b(this.c) + ", " + this.a + ", " + this.b + ']';
    }
}
