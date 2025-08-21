package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import o.a62;
import o.c1;
import o.co1;
import o.nd5;
import o.pd5;
import o.sc5;
/* loaded from: classes5.dex */
public final class ObservableBuffer extends c1 {
    public final int b;
    public final int c;
    public final Callable d;

    /* loaded from: classes5.dex */
    public static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements pd5, co1 {
        private static final long serialVersionUID = -8223395059921494546L;
        final Callable<U> bufferSupplier;
        final ArrayDeque<U> buffers = new ArrayDeque<>();
        final int count;
        final pd5 downstream;
        long index;
        final int skip;
        co1 upstream;

        public BufferSkipObserver(pd5 pd5Var, int i, int i2, Callable<U> callable) {
            this.downstream = pd5Var;
            this.count = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }

        @Override // o.co1
        public void dispose() {
            this.upstream.dispose();
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // o.pd5
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            this.buffers.clear();
            this.downstream.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // o.pd5
        public void onNext(T t) {
            long j = this.index;
            this.index = 1 + j;
            if (j % this.skip == 0) {
                try {
                    this.buffers.offer((Collection) sc5.d(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(th);
                    return;
                }
            }
            Iterator<U> it2 = this.buffers.iterator();
            while (it2.hasNext()) {
                U next = it2.next();
                next.add(t);
                if (this.count <= next.size()) {
                    it2.remove();
                    this.downstream.onNext(next);
                }
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.upstream, co1Var)) {
                this.upstream = co1Var;
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a implements pd5, co1 {
        public final pd5 a;
        public final int b;
        public final Callable c;
        public Collection d;
        public int e;
        public co1 f;

        public a(pd5 pd5Var, int i, Callable callable) {
            this.a = pd5Var;
            this.b = i;
            this.c = callable;
        }

        public boolean a() {
            try {
                this.d = (Collection) sc5.d(this.c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                a62.b(th);
                this.d = null;
                co1 co1Var = this.f;
                if (co1Var == null) {
                    EmptyDisposable.error(th, this.a);
                    return false;
                }
                co1Var.dispose();
                this.a.onError(th);
                return false;
            }
        }

        @Override // o.co1
        public void dispose() {
            this.f.dispose();
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // o.pd5
        public void onComplete() {
            Collection collection = this.d;
            if (collection != null) {
                this.d = null;
                if (!collection.isEmpty()) {
                    this.a.onNext(collection);
                }
                this.a.onComplete();
            }
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            this.d = null;
            this.a.onError(th);
        }

        @Override // o.pd5
        public void onNext(Object obj) {
            Collection collection = this.d;
            if (collection != null) {
                collection.add(obj);
                int i = this.e + 1;
                this.e = i;
                if (i >= this.b) {
                    this.a.onNext(collection);
                    this.e = 0;
                    a();
                }
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.f, co1Var)) {
                this.f = co1Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ObservableBuffer(nd5 nd5Var, int i, int i2, Callable callable) {
        super(nd5Var);
        this.b = i;
        this.c = i2;
        this.d = callable;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        int i = this.c;
        int i2 = this.b;
        if (i == i2) {
            a aVar = new a(pd5Var, i2, this.d);
            if (aVar.a()) {
                this.a.a(aVar);
                return;
            }
            return;
        }
        this.a.a(new BufferSkipObserver(pd5Var, this.b, this.c, this.d));
    }
}
