package o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class pd6 extends h53 {
    public static int L = 10;
    public View J;
    public Card K;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (pd6.this.K != null && !TextUtils.isEmpty(pd6.this.K.action)) {
                pd6 pd6Var = pd6.this;
                Context context = this.a.getContext();
                pd6 pd6Var2 = pd6.this;
                pd6Var.S(context, pd6Var2, pd6Var2.K, pd6.this.K.action);
                Card card = pd6.this.K;
                pd6 pd6Var3 = pd6.this;
                mi0.j(card, pd6Var3.h, pd6Var3.Y(pd6Var3.K));
            }
        }
    }

    public pd6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var, L);
    }

    @Override // o.h53, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        CardAnnotation c;
        if (card != null && this.K != card) {
            this.K = card;
            super.m(card);
            if (this.J != null && (c = ri0.c(card, 20005)) != null) {
                ((TextView) this.J).setText(c.stringValue);
            }
        }
    }

    @Override // o.h53, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.J = view.findViewById(R$id.name);
        view.setOnClickListener(new a(view));
    }
}
