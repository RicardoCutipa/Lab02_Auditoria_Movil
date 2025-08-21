package o;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$bool;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.List;
/* loaded from: classes3.dex */
public class h53 extends dw6 {
    public int A;
    public LinearLayoutManager B;
    public he6 C;
    public iw0 D;
    public TextView E;
    public ImageView F;
    public RecyclerView.q G;
    public boolean H;
    public RecyclerView I;
    public int z;

    /* loaded from: classes3.dex */
    public class a extends RecyclerView.q {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            h53.this.D.b0();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends LinearLayoutManager {
        public b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
            super.onLayoutChildren(sVar, xVar);
            h53.this.Z0().z();
        }
    }

    /* loaded from: classes3.dex */
    public class c extends RecyclerView.q {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            h53.this.D.j0(i);
            if (i == 0) {
                h53.this.C.q();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    public h53(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.z = 8;
        this.A = 4;
        this.G = new a();
    }

    public static h53 g1(RxFragment rxFragment, View view, vc3 vc3Var) {
        return new h53(rxFragment, view, vc3Var, Integer.MAX_VALUE);
    }

    @Override // o.bw0, o.wu4, o.ln6
    public void P() {
        f1();
    }

    @Override // o.bw0, o.wu4, o.ln6
    public void Q() {
        m1();
    }

    @Override // o.dw6
    public jf3 Z0() {
        return this.C;
    }

    public final void e1(RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(new c());
    }

    public final void f1() {
        RecyclerView w3;
        if ((this.d.get() instanceof MixedListFragment) && (w3 = ((MixedListFragment) this.d.get()).w3()) != null) {
            w3.addOnScrollListener(this.G);
        }
    }

    public iw0 h1() {
        return this.D;
    }

    public final /* synthetic */ void i1(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.D.c0();
    }

    public iw0 l1() {
        return new iw0(W(), V(), U());
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        if (card != null && this.r != card) {
            this.r = card;
            p1(card.subcard);
        }
    }

    public final void m1() {
        RecyclerView w3;
        if ((this.d.get() instanceof MixedListFragment) && (w3 = ((MixedListFragment) this.d.get()).w3()) != null) {
            w3.removeOnScrollListener(this.G);
        }
    }

    public void n1(int i) {
        this.A = i;
    }

    public void o1(boolean z) {
        this.H = z;
    }

    public void p1(List list) {
        CardAnnotation c2;
        CardAnnotation c3;
        if (list != null) {
            int size = list.size();
            int i = this.z;
            if (size > i) {
                list = list.subList(0, i);
            }
            this.D.I(list);
        }
        if (this.E != null && (c3 = ri0.c(this.r, 20005)) != null) {
            this.E.setText(c3.stringValue);
        }
        if (this.F != null && (c2 = ri0.c(this.r, 20006)) != null) {
            this.f.d(W()).o(c2.stringValue).j(R$drawable.bg_layer).g(this.F);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.horizontal_sliding_card);
        this.I = recyclerView;
        this.C = new he6(recyclerView, this, W());
        b bVar = new b(view.getContext());
        this.B = bVar;
        bVar.setOrientation(0);
        recyclerView.setLayoutManager(this.B);
        iw0 l1 = l1();
        this.D = l1;
        recyclerView.setAdapter(l1);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addOnItemTouchListener(new nx0(this.H));
        this.D.h0(this.C);
        int b2 = jk1.b(view.getContext(), this.A);
        boolean z = view.getContext().getResources().getBoolean(R$bool.is_right_to_left);
        int i2 = this.z;
        if (Integer.MAX_VALUE != i2) {
            recyclerView.addItemDecoration(new gi7(i2, b2, false, false, z));
        }
        e1(recyclerView);
        recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: o.g53
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                h53.this.i1(view2, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
        this.E = (TextView) view.findViewById(R$id.title);
        this.F = (ImageView) view.findViewById(R$id.icon);
    }

    public h53(RxFragment rxFragment, View view, vc3 vc3Var, int i) {
        super(rxFragment, view, vc3Var);
        this.z = 8;
        this.A = 4;
        this.G = new a();
        this.z = i;
    }
}
