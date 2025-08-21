package o;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class ik0 extends ak0 {
    public ImageView E;

    public ik0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.ak0, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        CardAnnotation c = ri0.c(card, 20060);
        if (c != null && !TextUtils.isEmpty(c.stringValue)) {
            this.E.setVisibility(0);
        } else {
            this.E.setVisibility(8);
        }
    }

    @Override // o.ak0, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.E = (ImageView) view.findViewById(R$id.author_banner);
    }
}
