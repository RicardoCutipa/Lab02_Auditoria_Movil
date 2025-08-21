package o;

import android.view.View;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
/* loaded from: classes3.dex */
public class m22 extends bw0 {
    public m22(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R$id.button) {
            return;
        }
        super.onClick(view);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        view.findViewById(R$id.button).setOnClickListener(this);
    }
}
