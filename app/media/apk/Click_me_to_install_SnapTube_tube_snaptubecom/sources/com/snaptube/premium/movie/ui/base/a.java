package com.snaptube.premium.movie.ui.base;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.movie.ui.base.b;
import com.snaptube.util.ProductionEnv;
import o.cr3;
import o.cz4;
import o.ee6;
import o.j24;
import o.nf1;
import o.q18;
import o.rd5;
import o.s35;
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter {
    public static final C0422a f = new C0422a(null);
    public final j24 a;
    public final cz4 b;
    public boolean c;
    public s35 d;
    public final rd5 e;

    /* renamed from: com.snaptube.premium.movie.ui.base.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0422a {
        public C0422a() {
        }

        public /* synthetic */ C0422a(nf1 nf1Var) {
            this();
        }
    }

    public a(j24 j24Var, cz4 cz4Var, ee6 ee6Var) {
        cr3.f(j24Var, "owner");
        cr3.f(cz4Var, "loadMoreState");
        cr3.f(ee6Var, "adapterDelegate");
        this.a = j24Var;
        this.b = cz4Var;
        this.e = new rd5() { // from class: o.w44
            @Override // o.rd5
            public final void onChanged(Object obj) {
                com.snaptube.premium.movie.ui.base.a.n(com.snaptube.premium.movie.ui.base.a.this, (s35) obj);
            }
        };
    }

    public static final void n(final a aVar, s35 s35Var) {
        cr3.f(aVar, "this$0");
        cr3.f(s35Var, "it");
        boolean m = aVar.m();
        boolean z = aVar.c;
        if (z != m) {
            if (z) {
                q18.c(new Runnable() { // from class: o.x44
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.snaptube.premium.movie.ui.base.a.o(com.snaptube.premium.movie.ui.base.a.this);
                    }
                });
            } else {
                q18.c(new Runnable() { // from class: o.y44
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.snaptube.premium.movie.ui.base.a.p(com.snaptube.premium.movie.ui.base.a.this);
                    }
                });
            }
        } else if (m) {
            s35 s35Var2 = aVar.d;
            if (s35Var2 != null) {
                s35Var2.d(s35Var);
            }
            q18.c(new Runnable() { // from class: o.z44
                @Override // java.lang.Runnable
                public final void run() {
                    com.snaptube.premium.movie.ui.base.a.q(com.snaptube.premium.movie.ui.base.a.this);
                }
            });
        }
        aVar.c = m;
        aVar.d = s35Var;
    }

    public static final void o(a aVar) {
        cr3.f(aVar, "this$0");
        aVar.notifyItemRemoved(aVar.getItemCount());
    }

    public static final void p(a aVar) {
        cr3.f(aVar, "this$0");
        aVar.notifyItemInserted(aVar.getItemCount());
    }

    public static final void q(a aVar) {
        cr3.f(aVar, "this$0");
        aVar.notifyItemChanged(aVar.getItemCount() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m() && i == getItemCount() - 1) {
            return 1000;
        }
        throw null;
    }

    public final boolean m() {
        if (this.b.f() != null && !cr3.a(this.b.f(), s35.c.a())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        cr3.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.b.i(this.a, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        if (getItemViewType(i) == 1000) {
            b bVar = (b) a0Var;
            bVar.P(r());
            bVar.O((s35) this.b.f());
            return;
        }
        try {
            throw null;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 1000) {
            b.a aVar = b.a;
            throw null;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        cr3.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.b.n(this.e);
    }

    public boolean r() {
        return false;
    }
}
