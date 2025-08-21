package o;

import android.view.View;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class wv0 extends wu4 {
    public wv0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        ((TextView) view.findViewById(R.id.text)).setText(R.string.tip_comments_closed);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
    }
}
