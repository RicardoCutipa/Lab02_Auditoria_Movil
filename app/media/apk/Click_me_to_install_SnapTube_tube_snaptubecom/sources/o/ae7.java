package o;

import rx.d;
/* loaded from: classes5.dex */
public class ae7 implements v3 {
    public final v3 a;
    public final d.a b;
    public final long c;

    public ae7(v3 v3Var, d.a aVar, long j) {
        this.a = v3Var;
        this.b = aVar;
        this.c = j;
    }

    @Override // o.v3
    public void call() {
        if (this.b.isUnsubscribed()) {
            return;
        }
        long a = this.c - this.b.a();
        if (a > 0) {
            try {
                Thread.sleep(a);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                b62.c(e);
            }
        }
        if (this.b.isUnsubscribed()) {
            return;
        }
        this.a.call();
    }
}
