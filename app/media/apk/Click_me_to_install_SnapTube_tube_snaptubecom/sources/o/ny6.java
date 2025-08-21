package o;

import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ViewExtKt;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ny6 extends bw0 {
    public ImageView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "rxFragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // o.bw0
    public void J0(int i) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_search_result").setProperty("content_type", Format.Fields.TAG).setProperty("position_source", ri0.u(this.r)).reportEvent();
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            ViewExtKt.e(imageView2, R.drawable.pic_avatar_default_hashtag);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        ImageView imageView;
        super.s(i, view);
        if (view != null) {
            imageView = (ImageView) view.findViewById(R.id.round_icon);
        } else {
            imageView = null;
        }
        this.y = imageView;
    }
}
