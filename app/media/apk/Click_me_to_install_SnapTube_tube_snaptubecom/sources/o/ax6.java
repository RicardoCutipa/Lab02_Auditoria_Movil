package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.search.view.viewholder.SearchFacebookPostViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ax6 extends SearchFacebookPostViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "rxFragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // com.snaptube.search.view.viewholder.SearchFacebookPostViewHolder
    public List l1(Card card) {
        cr3.f(card, "card");
        ArrayList arrayList = new ArrayList();
        arrayList.add(ri0.n(card));
        return arrayList;
    }
}
