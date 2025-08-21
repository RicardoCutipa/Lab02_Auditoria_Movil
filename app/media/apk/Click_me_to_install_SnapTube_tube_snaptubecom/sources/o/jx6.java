package o;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.base.ui.R$color;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$bool;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class jx6 extends wu4 {
    public iw0 m;
    public ImageView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f590o;
    public Card p;
    public int q;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (jx6.this.p != null && jx6.this.p.action != null) {
                jx6 jx6Var = jx6.this;
                Context context = view.getContext();
                jx6 jx6Var2 = jx6.this;
                jx6Var.S(context, jx6Var2, jx6Var2.p, jx6.this.p.action);
            }
        }
    }

    public jx6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.q = 2;
    }

    public void h0(int i) {
        this.q = i;
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        CardAnnotation c;
        CardAnnotation c2;
        if (card == null) {
            return;
        }
        this.p = card;
        this.m.I(card.subcard);
        if (this.n != null && (c2 = ri0.c(card, 20006)) != null) {
            this.f.d(W()).o(c2.stringValue).j(R$drawable.bg_layer).g(this.n);
        }
        if (this.f590o != null && (c = ri0.c(card, 20005)) != null) {
            this.f590o.setText(c.stringValue);
        }
    }

    @Override // o.xc3
    public void s(int i, View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.grid_list_card);
        recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), this.q));
        iw0 iw0Var = new iw0(W(), view.getContext(), U());
        this.m = iw0Var;
        recyclerView.setAdapter(iw0Var);
        if (this.q == 2) {
            recyclerView.addItemDecoration(new gi7(2, jk1.b(view.getContext(), 1), true, true, view.getContext().getResources().getBoolean(R$bool.is_right_to_left)));
        } else {
            Context context = recyclerView.getContext();
            int b = jk1.b(context, 12);
            int b2 = jk1.b(context, -4);
            recyclerView.setBackgroundColor(recyclerView.getResources().getColor(R$color.background_block_normal_color));
            recyclerView.setPadding(b, b2, b, b);
        }
        this.n = (ImageView) view.findViewById(R$id.icon);
        this.f590o = (TextView) view.findViewById(R$id.name);
        view.setOnClickListener(new a());
    }
}
