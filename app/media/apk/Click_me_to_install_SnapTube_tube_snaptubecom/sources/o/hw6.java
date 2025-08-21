package o;

import android.content.Context;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class hw6 extends bw0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public static final void a1(hw6 hw6Var, View view, View view2) {
        String str;
        cr3.f(hw6Var, "this$0");
        Card card = hw6Var.r;
        if (card != null) {
            str = card.action;
        } else {
            str = null;
        }
        if (str != null && !wq7.A(str)) {
            Context context = view.getContext();
            Card card2 = hw6Var.r;
            hw6Var.S(context, hw6Var, card2, card2.action);
            hw6Var.b1();
        }
    }

    private final void b1() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click").setProperty("action", "speed_dial_click").setProperty("position_source", "search_adult_site").setProperty("query", ri0.h(this.r, 20051)).setProperty("title", ri0.h(this.r, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE));
        reportPropertyBuilder.reportEvent();
    }

    @Override // o.bw0, o.xc3
    public void s(int i, final View view) {
        super.s(i, view);
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.gw6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    hw6.a1(hw6.this, view, view2);
                }
            });
        }
    }
}
