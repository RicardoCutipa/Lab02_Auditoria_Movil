package androidx.paging;

import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c44;
import o.cr3;
import o.g24;
import o.io2;
import o.is3;
import o.jm1;
import o.kl5;
import o.vu2;
import o.zd0;
/* loaded from: classes.dex */
public final class AsyncPagingDataDiffer {
    public final g.f a;
    public final c44 b;
    public final CoroutineDispatcher c;
    public final CoroutineDispatcher d;
    public final jm1 e;
    public boolean f;
    public final AsyncPagingDataDiffer$differBase$1 g;
    public final AtomicInteger h;
    public final io2 i;
    public final io2 j;

    /* loaded from: classes.dex */
    public static final class a implements jm1 {
        public a() {
        }

        @Override // o.jm1
        public void a(int i, int i2) {
            if (i2 > 0) {
                AsyncPagingDataDiffer.this.b.onChanged(i, i2, null);
            }
        }

        @Override // o.jm1
        public void onInserted(int i, int i2) {
            if (i2 > 0) {
                AsyncPagingDataDiffer.this.b.onInserted(i, i2);
            }
        }

        @Override // o.jm1
        public void onRemoved(int i, int i2) {
            if (i2 > 0) {
                AsyncPagingDataDiffer.this.b.onRemoved(i, i2);
            }
        }
    }

    public AsyncPagingDataDiffer(g.f fVar, c44 c44Var, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        cr3.f(fVar, "diffCallback");
        cr3.f(c44Var, "updateCallback");
        cr3.f(coroutineDispatcher, "mainDispatcher");
        cr3.f(coroutineDispatcher2, "workerDispatcher");
        this.a = fVar;
        this.b = c44Var;
        this.c = coroutineDispatcher;
        this.d = coroutineDispatcher2;
        a aVar = new a();
        this.e = aVar;
        AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = new AsyncPagingDataDiffer$differBase$1(this, aVar, coroutineDispatcher);
        this.g = asyncPagingDataDiffer$differBase$1;
        this.h = new AtomicInteger(0);
        this.i = asyncPagingDataDiffer$differBase$1.t();
        this.j = asyncPagingDataDiffer$differBase$1.u();
    }

    public final void f(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.g.o(vu2Var);
    }

    public final jm1 g() {
        return this.e;
    }

    public final boolean h() {
        return this.f;
    }

    public final Object i(int i) {
        try {
            this.f = true;
            return this.g.s(i);
        } finally {
            this.f = false;
        }
    }

    public final int j() {
        return this.g.v();
    }

    public final io2 k() {
        return this.i;
    }

    public final io2 l() {
        return this.j;
    }

    public final void m() {
        this.g.y();
    }

    public final void n(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.g.z(vu2Var);
    }

    public final is3 o() {
        return this.g.A();
    }

    public final void p(Lifecycle lifecycle, kl5 kl5Var) {
        cr3.f(lifecycle, "lifecycle");
        cr3.f(kl5Var, "pagingData");
        zd0.d(g24.a(lifecycle), null, null, new AsyncPagingDataDiffer$submitData$2(this, this.h.incrementAndGet(), kl5Var, null), 3, null);
    }
}
