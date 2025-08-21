package o;

import android.view.View;
import com.ms.square.android.expandabletextview.ExpandableTextView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class u82 extends wu4 {
    public ExpandableTextView m;

    public u82(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        if (card == null) {
            return;
        }
        this.m.setText(ri0.z(card));
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.m = (ExpandableTextView) view.findViewById(R$id.expand_text_view);
    }
}
