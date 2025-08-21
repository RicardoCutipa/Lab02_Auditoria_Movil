package o;

import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public final class h07 extends wu4 {
    public TextView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h07(View view, RxFragment rxFragment, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(ri0.B(card));
        }
    }

    @Override // o.xc3
    public void s(int i, View view) {
        TextView textView;
        if (view != null) {
            textView = (TextView) view.findViewById(R.id.tv_title);
        } else {
            textView = null;
        }
        this.m = textView;
    }
}
