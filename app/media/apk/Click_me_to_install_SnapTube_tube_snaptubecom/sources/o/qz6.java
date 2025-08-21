package o;

import android.view.View;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class qz6 extends bw0 {
    public SubActionButton y;

    public qz6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    public abstract List a1();

    public final /* synthetic */ void b1(androidx.appcompat.widget.o oVar) {
        k77.a(this.r);
    }

    public void d1(boolean z) {
        int i;
        SubActionButton subActionButton = this.y;
        if (subActionButton != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            subActionButton.setVisibility(i);
        }
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        SubActionButton subActionButton = this.y;
        if (subActionButton != null) {
            subActionButton.setDataWithoutNotifyDataChanged(a1());
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        SubActionButton subActionButton = (SubActionButton) view.findViewById(R.id.sub_action_button);
        this.y = subActionButton;
        subActionButton.setPopupShowListener(new SubActionButton.e() { // from class: o.pz6
            @Override // com.phoenix.view.button.SubActionButton.e
            public final void a(androidx.appcompat.widget.o oVar) {
                qz6.this.b1(oVar);
            }
        });
    }
}
