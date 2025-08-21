package o;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public class ur7 extends bw0 {
    public View y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur7(@NotNull RxFragment rxFragment, @NotNull View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        int i;
        super.m(card);
        boolean e = ri0.e(card, 20071);
        View view = this.y;
        if (view != null) {
            if (e) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        this.z = e;
    }

    @Override // o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.z) {
            NavigationManager.N0(V());
        } else {
            super.onClick(view);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.s(i, view);
        this.y = view.findViewById(R.id.fl_more_sub);
    }
}
