package o;

import androidx.lifecycle.Lifecycle;
import androidx.paging.AsyncPagingDataDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c54;
/* loaded from: classes.dex */
public abstract class ll5 extends RecyclerView.Adapter {
    public boolean a;
    public final AsyncPagingDataDiffer b;
    public final io2 c;
    public final io2 d;

    /* loaded from: classes.dex */
    public static final class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            ll5.i(ll5.this);
            ll5.this.unregisterAdapterDataObserver(this);
            super.d(i, i2);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements vu2 {
        public boolean a = true;

        public b() {
        }

        public void a(mv0 mv0Var) {
            cr3.f(mv0Var, "loadStates");
            if (this.a) {
                this.a = false;
            } else if (mv0Var.d().g() instanceof c54.c) {
                ll5.i(ll5.this);
                ll5.this.m(this);
            }
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mv0) obj);
            return dd8.a;
        }
    }

    public /* synthetic */ ll5(g.f fVar, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, int i, nf1 nf1Var) {
        this(fVar, (i & 2) != 0 ? nn1.c() : coroutineDispatcher, (i & 4) != 0 ? nn1.a() : coroutineDispatcher2);
    }

    public static final void i(ll5 ll5Var) {
        if (ll5Var.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT && !ll5Var.a) {
            ll5Var.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.ALLOW);
        }
    }

    public final Object getItem(int i) {
        return this.b.i(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return super.getItemId(i);
    }

    public final void k(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b.f(vu2Var);
    }

    public final void l() {
        this.b.m();
    }

    public final void m(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b.n(vu2Var);
    }

    public final is3 n() {
        return this.b.o();
    }

    public final void o(Lifecycle lifecycle, kl5 kl5Var) {
        cr3.f(lifecycle, "lifecycle");
        cr3.f(kl5Var, "pagingData");
        this.b.p(lifecycle, kl5Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable ids are unsupported on PagingDataAdapter.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        cr3.f(stateRestorationPolicy, "strategy");
        this.a = true;
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    public ll5(g.f fVar, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        cr3.f(fVar, "diffCallback");
        cr3.f(coroutineDispatcher, "mainDispatcher");
        cr3.f(coroutineDispatcher2, "workerDispatcher");
        AsyncPagingDataDiffer asyncPagingDataDiffer = new AsyncPagingDataDiffer(fVar, new androidx.recyclerview.widget.b(this), coroutineDispatcher, coroutineDispatcher2);
        this.b = asyncPagingDataDiffer;
        super.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT);
        registerAdapterDataObserver(new a());
        k(new b());
        this.c = asyncPagingDataDiffer.k();
        this.d = asyncPagingDataDiffer.l();
    }
}
