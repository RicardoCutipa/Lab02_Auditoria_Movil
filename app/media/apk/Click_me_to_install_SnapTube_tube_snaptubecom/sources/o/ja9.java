package o;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ja9 extends wu4 {
    public RecyclerView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja9(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (rxFragment instanceof MixedListFragment) {
            this.m = ((MixedListFragment) rxFragment).w3();
        }
    }

    public static final void h0(ja9 ja9Var, View view) {
        FragmentActivity activity;
        cr3.f(ja9Var, "this$0");
        RxFragment rxFragment = (RxFragment) ja9Var.d.get();
        if (rxFragment != null && (activity = rxFragment.getActivity()) != null) {
            ga9.f(activity, "home_feed_login_entrance", null, null, 12, null);
        }
    }

    public static final void i0(ja9 ja9Var, View view) {
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        cr3.f(ja9Var, "this$0");
        RecyclerView recyclerView = ja9Var.m;
        Object obj = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof gu4) {
            RecyclerView recyclerView2 = ja9Var.m;
            if (recyclerView2 != null) {
                adapter2 = recyclerView2.getAdapter();
            } else {
                adapter2 = null;
            }
            cr3.d(adapter2, "null cannot be cast to non-null type com.snaptube.mixed_list.view.list.MixedAdapter");
            gu4 gu4Var = (gu4) adapter2;
            List t = gu4Var.t();
            cr3.e(t, "mixedAdapter.cards");
            Iterator it2 = t.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Integer num = ((Card) next).cardId;
                if (num != null && num.intValue() == 2040) {
                    obj = next;
                    break;
                }
            }
            Card card = (Card) obj;
            if (card != null) {
                gu4Var.z(card);
                Config.g();
            }
        }
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        k3.c("home_feed_login_entrance");
    }

    @Override // o.xc3
    public void s(int i, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        view.findViewById(R.id.sign_in).setOnClickListener(new View.OnClickListener() { // from class: o.ha9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ja9.h0(ja9.this, view2);
            }
        });
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: o.ia9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ja9.i0(ja9.this, view2);
            }
        });
    }
}
