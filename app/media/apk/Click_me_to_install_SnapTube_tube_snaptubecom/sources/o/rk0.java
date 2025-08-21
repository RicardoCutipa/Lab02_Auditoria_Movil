package o;

import android.text.TextUtils;
import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class rk0 extends kq4 {
    public CardAnnotation C;

    public rk0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var, false);
    }

    @Override // o.kq4
    public void f1(View view) {
        F();
    }

    @Override // o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        this.C = s0(30008);
        l1(o1());
    }

    public final boolean o1() {
        CardAnnotation cardAnnotation = this.C;
        if (cardAnnotation != null && !TextUtils.isEmpty(cardAnnotation.stringValue)) {
            return true;
        }
        return false;
    }
}
