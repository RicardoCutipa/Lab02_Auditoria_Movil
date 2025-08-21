package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.view.card.GridContainerViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class pm2 extends GridContainerViewHolder implements la3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm2(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, 3, Integer.MAX_VALUE, 8);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // o.la3
    public boolean D() {
        iw0 iw0Var = this.n;
        cr3.e(iw0Var, "mAdapter");
        iu4.Y(iw0Var, 0L, 1, null);
        return true;
    }

    @Override // o.f0
    public int g0() {
        return R$id.recycler_view;
    }
}
