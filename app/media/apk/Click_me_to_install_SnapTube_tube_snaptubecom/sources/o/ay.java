package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import o.td3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class ay extends PlayableViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, false, 8, null);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder
    public void a2(boolean z) {
        if ((this.d.get() instanceof td3) && K1() > 0 && !z) {
            Object obj = this.d.get();
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.mixed_list.player.feed.IPlayNextVideoAutomator");
            td3.a.a((td3) obj, K1() - 1, false, 2, null);
            return;
        }
        super.a2(z);
    }
}
