package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class zw6 extends bw0 {
    public View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "rxFragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // o.bw0
    public void J0(int i) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_search_result").setProperty("content_type", "people").setProperty("position_source", ri0.u(this.r)).reportEvent();
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        View view = this.y;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        View view2;
        super.s(i, view);
        if (view != null) {
            view2 = view.findViewById(R.id.subscribe_layout);
        } else {
            view2 = null;
        }
        this.y = view2;
    }
}
