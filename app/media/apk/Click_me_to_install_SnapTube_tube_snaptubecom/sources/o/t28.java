package o;

import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ViewLifecycleGlide;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import o.o28;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class t28 extends bw0 {
    public final View y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t28(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.y = view;
        View findViewById = view.findViewById(R.id.round_icon);
        cr3.e(findViewById, "view.findViewById(R.id.round_icon)");
        this.z = (ImageView) findViewById;
    }

    @Override // o.bw0
    public void J0(int i) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_search_result").setProperty("content_type", "account").setProperty("position_source", ri0.u(this.r)).reportEvent();
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        String str;
        super.m(card);
        o28.a aVar = o28.a;
        if (card != null) {
            str = li0.d(card);
        } else {
            str = null;
        }
        ey2 b = aVar.b(str);
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            ((hi6) ViewLifecycleGlide.a.a(rxFragment).x(b).f()).H0(this.z);
        }
    }
}
