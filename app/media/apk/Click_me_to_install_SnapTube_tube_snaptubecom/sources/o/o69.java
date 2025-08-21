package o;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.base.ui.R$drawable;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class o69 extends wu4 {
    public ImageView m;
    public View n;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ Card a;
        public final /* synthetic */ boolean b;

        public a(Card card, boolean z) {
            this.a = card;
            this.b = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            vc3 U = o69.this.U();
            if (U != null) {
                Context V = o69.this.V();
                Card card = this.a;
                if (U.g0(V, card, o69.this.i0(card))) {
                    ImageView imageView = o69.this.m;
                    if (this.b) {
                        i = R$drawable.ic_expand_more;
                    } else {
                        i = R$drawable.ic_expand_less;
                    }
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public o69(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    public final Intent i0(Card card) {
        return new Intent(card.action);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        int i;
        int i2;
        boolean e = ri0.e(card, 20071);
        ImageView imageView = this.m;
        if (e) {
            i = R$drawable.ic_expand_less;
        } else {
            i = R$drawable.ic_expand_more;
        }
        imageView.setImageResource(i);
        this.itemView.setOnClickListener(new a(card, e));
        if (this.n != null) {
            boolean e2 = ri0.e(card, 40005);
            View view = this.n;
            if (e2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.m = (ImageView) view.findViewById(R$id.expand_handle);
        this.n = view.findViewById(R$id.v_divide);
    }
}
