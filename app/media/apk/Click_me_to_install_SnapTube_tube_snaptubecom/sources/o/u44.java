package o;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class u44 extends wu4 {

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u44.this.R(view.getContext(), u44.this, null, new Intent("phoenix.mixed_list.intent.action.LOAD_MORE"));
        }
    }

    public u44(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        View findViewById = view.findViewById(R$id.load_failed_view);
        if (findViewById != null) {
            findViewById.setOnClickListener(new a());
            TextView textView = (TextView) findViewById.findViewById(R$id.tv_error_tip);
            if (z35.B(V())) {
                textView.setText(R$string.other_error_tap_to_retry);
            } else {
                textView.setText(R$string.net_error_tap_to_retry);
            }
        }
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
    }
}
