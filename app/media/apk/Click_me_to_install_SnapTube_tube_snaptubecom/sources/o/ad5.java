package o;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
/* loaded from: classes5.dex */
public final class ad5 extends vc5 {
    public final Iterable a;

    /* loaded from: classes5.dex */
    public static final class a extends h80 {
        public final pd5 a;
        public final Iterator b;
        public volatile boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        public a(pd5 pd5Var, Iterator it2) {
            this.a = pd5Var;
            this.b = it2;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    this.a.onNext(sc5.d(this.b.next(), "The iterator returned a null value"));
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.b.hasNext()) {
                            if (!isDisposed()) {
                                this.a.onComplete();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        a62.b(th);
                        this.a.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    a62.b(th2);
                    this.a.onError(th2);
                    return;
                }
            }
        }

        @Override // o.ob7
        public void clear() {
            this.e = true;
        }

        @Override // o.co1
        public void dispose() {
            this.c = true;
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.c;
        }

        @Override // o.ob7
        public boolean isEmpty() {
            return this.e;
        }

        @Override // o.ob7
        public Object poll() {
            if (this.e) {
                return null;
            }
            if (this.f) {
                if (!this.b.hasNext()) {
                    this.e = true;
                    return null;
                }
            } else {
                this.f = true;
            }
            return sc5.d(this.b.next(), "The iterator returned a null value");
        }

        @Override // o.bb6
        public int requestFusion(int i) {
            if ((i & 1) != 0) {
                this.d = true;
                return 1;
            }
            return 0;
        }
    }

    public ad5(Iterable iterable) {
        this.a = iterable;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        try {
            Iterator it2 = this.a.iterator();
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.complete(pd5Var);
                    return;
                }
                a aVar = new a(pd5Var, it2);
                pd5Var.onSubscribe(aVar);
                if (!aVar.d) {
                    aVar.a();
                }
            } catch (Throwable th) {
                a62.b(th);
                EmptyDisposable.error(th, pd5Var);
            }
        } catch (Throwable th2) {
            a62.b(th2);
            EmptyDisposable.error(th2, pd5Var);
        }
    }
}
