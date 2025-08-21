package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import o.a62;
import o.bn6;
import o.co1;
import o.f24;
import o.l31;
import o.m21;
import o.nd5;
import o.pd5;
/* loaded from: classes5.dex */
public final class ObservablePublish extends m21 {
    public final nd5 a;
    public final AtomicReference b;
    public final nd5 c;

    /* loaded from: classes5.dex */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements co1 {
        private static final long serialVersionUID = -1100270633763673112L;
        final pd5 child;

        public InnerDisposable(pd5 pd5Var) {
            this.child = pd5Var;
        }

        @Override // o.co1
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((a) andSet).b(this);
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            if (get() == this) {
                return true;
            }
            return false;
        }

        public void setParent(a aVar) {
            if (!compareAndSet(null, aVar)) {
                aVar.b(this);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a implements pd5, co1 {
        public static final InnerDisposable[] e = new InnerDisposable[0];
        public static final InnerDisposable[] f = new InnerDisposable[0];
        public final AtomicReference a;
        public final AtomicReference d = new AtomicReference();
        public final AtomicReference b = new AtomicReference(e);
        public final AtomicBoolean c = new AtomicBoolean();

        public a(AtomicReference atomicReference) {
            this.a = atomicReference;
        }

        public boolean a(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.b.get();
                if (innerDisposableArr == f) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!f24.a(this.b, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        public void b(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.b.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (innerDisposableArr[i].equals(innerDisposable)) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = e;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                    System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!f24.a(this.b, innerDisposableArr, innerDisposableArr2));
        }

        @Override // o.co1
        public void dispose() {
            AtomicReference atomicReference = this.b;
            InnerDisposable[] innerDisposableArr = f;
            if (((InnerDisposable[]) atomicReference.getAndSet(innerDisposableArr)) != innerDisposableArr) {
                f24.a(this.a, this, null);
                DisposableHelper.dispose(this.d);
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            if (this.b.get() == f) {
                return true;
            }
            return false;
        }

        @Override // o.pd5
        public void onComplete() {
            f24.a(this.a, this, null);
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.b.getAndSet(f)) {
                innerDisposable.child.onComplete();
            }
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            f24.a(this.a, this, null);
            InnerDisposable[] innerDisposableArr = (InnerDisposable[]) this.b.getAndSet(f);
            if (innerDisposableArr.length != 0) {
                for (InnerDisposable innerDisposable : innerDisposableArr) {
                    innerDisposable.child.onError(th);
                }
                return;
            }
            bn6.p(th);
        }

        @Override // o.pd5
        public void onNext(Object obj) {
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.b.get()) {
                innerDisposable.child.onNext(obj);
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            DisposableHelper.setOnce(this.d, co1Var);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements nd5 {
        public final AtomicReference a;

        public b(AtomicReference atomicReference) {
            this.a = atomicReference;
        }

        @Override // o.nd5
        public void a(pd5 pd5Var) {
            InnerDisposable innerDisposable = new InnerDisposable(pd5Var);
            pd5Var.onSubscribe(innerDisposable);
            while (true) {
                a aVar = (a) this.a.get();
                if (aVar == null || aVar.isDisposed()) {
                    a aVar2 = new a(this.a);
                    if (f24.a(this.a, aVar, aVar2)) {
                        aVar = aVar2;
                    } else {
                        continue;
                    }
                }
                if (aVar.a(innerDisposable)) {
                    innerDisposable.setParent(aVar);
                    return;
                }
            }
        }
    }

    public ObservablePublish(nd5 nd5Var, nd5 nd5Var2, AtomicReference atomicReference) {
        this.c = nd5Var;
        this.a = nd5Var2;
        this.b = atomicReference;
    }

    public static m21 H(nd5 nd5Var) {
        AtomicReference atomicReference = new AtomicReference();
        return bn6.j(new ObservablePublish(new b(atomicReference), nd5Var, atomicReference));
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        this.c.a(pd5Var);
    }

    @Override // o.m21
    public void F(l31 l31Var) {
        a aVar;
        while (true) {
            aVar = (a) this.b.get();
            if (aVar != null && !aVar.isDisposed()) {
                break;
            }
            a aVar2 = new a(this.b);
            if (f24.a(this.b, aVar, aVar2)) {
                aVar = aVar2;
                break;
            }
        }
        boolean z = false;
        if (!aVar.c.get() && aVar.c.compareAndSet(false, true)) {
            z = true;
        }
        try {
            l31Var.accept(aVar);
            if (z) {
                this.a.a(aVar);
            }
        } catch (Throwable th) {
            a62.b(th);
            throw ExceptionHelper.c(th);
        }
    }
}
