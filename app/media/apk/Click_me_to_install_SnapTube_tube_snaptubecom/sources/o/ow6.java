package o;

import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class ow6 extends qz6 {
    public ow6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.qz6
    public List a1() {
        return Collections.emptyList();
    }

    @Override // o.qz6, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        d1(false);
    }
}
