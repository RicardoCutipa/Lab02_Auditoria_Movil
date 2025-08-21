package o;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class z22 extends wu4 {
    public final int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z22(@NotNull RxFragment rxFragment, @NotNull View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        this.m = pn2.a(80.0f);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        Card card;
        Integer num;
        int i2;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            List list = null;
            if (!(rxFragment instanceof MixedListFragment)) {
                rxFragment = null;
            }
            MixedListFragment mixedListFragment = (MixedListFragment) rxFragment;
            if (mixedListFragment != null) {
                gu4 o3 = mixedListFragment.o3();
                if (o3 != null) {
                    list = o3.t();
                }
                if (list != null && (card = (Card) CollectionsKt___CollectionsKt.b0(list, 0)) != null && (num = card.cardId) != null && num.intValue() == 1187) {
                    View view2 = this.itemView;
                    cr3.e(view2, "itemView");
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
                        RecyclerView w3 = mixedListFragment.w3();
                        if (w3 != null) {
                            i2 = Integer.valueOf(w3.getMeasuredHeight() - (this.m * 2)).intValue();
                        } else {
                            i2 = -1;
                        }
                        ((ViewGroup.MarginLayoutParams) mVar).height = i2;
                        view2.setLayoutParams(mVar);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                }
            }
        }
    }
}
