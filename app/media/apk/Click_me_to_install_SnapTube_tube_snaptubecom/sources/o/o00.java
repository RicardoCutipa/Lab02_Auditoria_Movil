package o;

import android.content.Intent;
import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class o00 extends aj0 {
    public p00 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, "actionListener");
        p00 p0 = ((com.snaptube.premium.app.a) fb1.b(view.getContext())).p0();
        cr3.e(p0, "getAppComponent<AppCompo…text).bannerExposureDao()");
        this.q = p0;
    }

    @Override // o.aj0
    public ql5 i0(boolean z) {
        return new ql5(336, 60);
    }

    @Override // o.aj0
    public void k0(Card card, Intent intent) {
        cr3.f(card, "card");
        cr3.f(intent, "intent");
        if (card.data != null) {
            j58.a(null);
        }
    }
}
