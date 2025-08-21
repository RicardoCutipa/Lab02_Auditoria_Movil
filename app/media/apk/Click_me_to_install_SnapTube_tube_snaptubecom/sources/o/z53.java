package o;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class z53 extends bw0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z53(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // o.bw0
    public Intent y0(Intent intent) {
        cr3.f(intent, "intent");
        Intent intent2 = new Intent("send_rxbus_event");
        bq3.c(intent2, 1045);
        bq3.f(intent2);
        bq3.b(intent, intent2);
        Intent y0 = super.y0(intent);
        cr3.e(y0, "super.interceptIntent(intent)");
        return y0;
    }
}
