package o;

import android.view.View;
import android.widget.TextView;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class b32 extends wu4 {
    public TextView m;

    public b32(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText("Unknown cardId: " + card.cardId);
        }
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.m = (TextView) this.itemView.findViewById(16908308);
    }
}
