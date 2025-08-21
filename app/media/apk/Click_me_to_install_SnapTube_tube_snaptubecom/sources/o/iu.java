package o;

import android.content.Intent;
import android.view.View;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class iu extends km8 {
    public FixedAspectRatioFrameLayout H;
    public String I;
    public String J;

    public iu(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.bw0
    public void O0(int i, View view) {
        CardAnnotation s0 = s0(10006);
        CardAnnotation s02 = s0(10007);
        if (s0 != null && s02 != null && s0.intValue.intValue() > 0 && s02.intValue.intValue() > 0) {
            int intValue = s0.intValue.intValue();
            int intValue2 = s02.intValue.intValue();
            if (GlobalConfig.isFixedStaggerCoverEnabled()) {
                int i2 = intValue * 16;
                if (i2 / 9 < intValue2) {
                    intValue2 = i2 / 10;
                }
            }
            this.H.c(intValue, intValue2);
        }
    }

    @Override // o.km8, o.bw0, o.uh3
    public void i() {
        if (GlobalConfig.shouldIgnoreDiversionLimitOnPreload()) {
            super.i();
            return;
        }
        if (this.D.l(IntentDecoder.b(this.r), PlayerGuideAdPos.IMMERSIVE_PLAYABLE_PLAY)) {
            return;
        }
        super.i();
    }

    @Override // o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        q1(card);
    }

    public final void q1(Card card) {
        CardAnnotation c = ri0.c(card, 20026);
        CardAnnotation c2 = ri0.c(card, 20024);
        if (c != null && c2 != null) {
            this.I = c.stringValue;
            this.J = c2.stringValue;
        }
    }

    @Override // o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.H = (FixedAspectRatioFrameLayout) this.itemView.findViewById(R$id.cover_layout);
    }

    @Override // o.km8, o.bw0
    public Intent y0(Intent intent) {
        intent.putExtra("video_url_hashcode", ri0.F(this.r));
        intent.putExtra("source_icon", this.I);
        intent.putExtra("source_name", this.J);
        return super.y0(intent);
    }
}
