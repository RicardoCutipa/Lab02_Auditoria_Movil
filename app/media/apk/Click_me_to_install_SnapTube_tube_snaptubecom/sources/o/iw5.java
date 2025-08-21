package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.playerv2.views.DefaultPlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class iw5 extends PlayableViewHolder {
    public x17 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw5(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, false, 8, null);
        BatchVideoSelectManager batchVideoSelectManager;
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (rxFragment instanceof com.snaptube.premium.batch_download.a) {
            batchVideoSelectManager = ((com.snaptube.premium.batch_download.a) rxFragment).V1();
        } else {
            batchVideoSelectManager = null;
        }
        this.B0 = new s90(batchVideoSelectManager, this);
        sa3 R1 = R1();
        if (R1 != null) {
            R1.j(true);
        }
        sa3 R12 = R1();
        if (R12 != null) {
            R12.R(false);
        }
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder
    public void a2(boolean z) {
        super.a2(z);
        DefaultPlaybackView defaultPlaybackView = (DefaultPlaybackView) getView().findViewById(R.id.player_view);
        if (defaultPlaybackView != null) {
            defaultPlaybackView.setPlayControlEnable(false);
        }
        View findViewById = getView().findViewById(R.id.player_view);
        if (findViewById != null) {
            findViewById.setClickable(false);
        }
        View findViewById2 = getView().findViewById(R.id.playerContainer);
        if (findViewById2 != null) {
            findViewById2.setClickable(false);
        }
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.vz3, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        x17 x17Var = this.B0;
        if (x17Var != null) {
            x17Var.c(card);
        }
        ImageView y1 = y1();
        if (y1 != null) {
            ik3.b(y1, R.drawable.ic_share, R.color.content_main);
        }
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        x17 x17Var = this.B0;
        if (x17Var != null) {
            x17Var.h(view);
        }
        ImageView S1 = S1();
        if (S1 != null) {
            S1.setVisibility(8);
        }
        h2(null);
        TextView Q1 = Q1();
        if (Q1 != null) {
            Q1.setVisibility(0);
        }
        f2(null);
        x1().setClickable(false);
    }
}
