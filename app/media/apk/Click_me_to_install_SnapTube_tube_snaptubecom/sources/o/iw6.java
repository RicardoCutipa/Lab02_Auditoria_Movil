package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class iw6 extends kw6 {
    public final int L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.L = jk1.a(V(), 8.0f);
    }

    @Override // o.h53, o.bw0, o.wu4, o.ln6
    public void P() {
        super.P();
        u1();
    }

    @Override // o.kw6
    public int s1() {
        return this.L;
    }

    @Override // o.kw6
    public int t1() {
        return this.L;
    }

    public final void u1() {
        Integer num;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        nf3 property = reportPropertyBuilder.setEventName("Exposure").setProperty("action", "speeddial_exposure");
        Card card = this.r;
        List<Card> list = null;
        if (card != null) {
            num = card.cardId;
        } else {
            num = null;
        }
        property.setProperty("card_id", num).setProperty("position_source", "search_adult_site");
        Card card2 = this.r;
        if (card2 != null) {
            list = card2.subcard;
        }
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (Card card3 : this.r.subcard) {
                sb.append("<" + ri0.h(card3, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE) + ">");
            }
            reportPropertyBuilder.setProperty("title", sb.toString());
        }
        reportPropertyBuilder.reportEvent();
    }
}
