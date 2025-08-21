package o;

import io.reactivex.internal.disposables.DisposableHelper;
/* loaded from: classes5.dex */
public abstract class d80 implements pd5, ya6 {
    public final pd5 a;
    public co1 b;
    public ya6 c;
    public boolean d;
    public int e;

    public d80(pd5 pd5Var) {
        this.a = pd5Var;
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        a62.b(th);
        this.b.dispose();
        onError(th);
    }

    @Override // o.ob7
    public void clear() {
        this.c.clear();
    }

    public final int d(int i) {
        ya6 ya6Var = this.c;
        if (ya6Var != null && (i & 4) == 0) {
            int requestFusion = ya6Var.requestFusion(i);
            if (requestFusion != 0) {
                this.e = requestFusion;
            }
            return requestFusion;
        }
        return 0;
    }

    @Override // o.co1
    public void dispose() {
        this.b.dispose();
    }

    @Override // o.co1
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // o.ob7
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // o.ob7
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // o.pd5
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // o.pd5
    public void onError(Throwable th) {
        if (this.d) {
            bn6.p(th);
            return;
        }
        this.d = true;
        this.a.onError(th);
    }

    @Override // o.pd5
    public final void onSubscribe(co1 co1Var) {
        if (DisposableHelper.validate(this.b, co1Var)) {
            this.b = co1Var;
            if (co1Var instanceof ya6) {
                this.c = (ya6) co1Var;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    public void a() {
    }
}
