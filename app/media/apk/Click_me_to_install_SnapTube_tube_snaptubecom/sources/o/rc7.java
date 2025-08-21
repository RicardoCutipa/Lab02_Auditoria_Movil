package o;
/* loaded from: classes5.dex */
public abstract class rc7 implements qr7 {
    public final bs7 a = new bs7();

    public final void a(qr7 qr7Var) {
        this.a.a(qr7Var);
    }

    public abstract void b(Throwable th);

    public abstract void c(Object obj);

    @Override // o.qr7
    public final boolean isUnsubscribed() {
        return this.a.isUnsubscribed();
    }

    @Override // o.qr7
    public final void unsubscribe() {
        this.a.unsubscribe();
    }
}
