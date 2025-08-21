package o;

import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class wb0 implements qr7 {
    public static final v3 b = new a();
    public final AtomicReference a;

    public wb0() {
        this.a = new AtomicReference();
    }

    public static wb0 a() {
        return new wb0();
    }

    public static wb0 b(v3 v3Var) {
        return new wb0(v3Var);
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        if (this.a.get() == b) {
            return true;
        }
        return false;
    }

    @Override // o.qr7
    public void unsubscribe() {
        v3 v3Var;
        v3 v3Var2 = (v3) this.a.get();
        v3 v3Var3 = b;
        if (v3Var2 != v3Var3 && (v3Var = (v3) this.a.getAndSet(v3Var3)) != null && v3Var != v3Var3) {
            v3Var.call();
        }
    }

    public wb0(v3 v3Var) {
        this.a = new AtomicReference(v3Var);
    }

    /* loaded from: classes5.dex */
    public static class a implements v3 {
        @Override // o.v3
        public void call() {
        }
    }
}
