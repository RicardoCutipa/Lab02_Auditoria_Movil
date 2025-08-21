package o;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public final class wu5 {
    public static final wu5 a = new wu5();

    public final String a(ic3 ic3Var, ic3 ic3Var2) {
        if (!(ic3Var instanceof ra3) || !(ic3Var2 instanceof ra3)) {
            return "others";
        }
        ra3 ra3Var = (ra3) ic3Var;
        ra3 ra3Var2 = (ra3) ic3Var2;
        if (!cr3.a(ra3Var.U0(), ra3Var2.U0()) || ra3Var2.K1() == -1) {
            return "others";
        }
        if (ra3Var.K1() > ra3Var2.K1()) {
            return "swipe_up";
        }
        if (ra3Var.K1() < ra3Var2.K1()) {
            return "swipe_down";
        }
        if (!cr3.a(ic3Var, ic3Var2)) {
            return "others";
        }
        return "replay";
    }

    public final String b(ic3 ic3Var) {
        Fragment U0;
        RecyclerView w3;
        if ((ic3Var instanceof ra3) && (U0 = ((ra3) ic3Var).U0()) != null) {
            Card card = null;
            if (!(U0 instanceof MixedListFragment)) {
                U0 = null;
            }
            MixedListFragment mixedListFragment = (MixedListFragment) U0;
            if (mixedListFragment != null && (w3 = mixedListFragment.w3()) != null) {
                if (!(ic3Var instanceof bw0)) {
                    ic3Var = null;
                }
                bw0 bw0Var = (bw0) ic3Var;
                if (bw0Var == null || w3.getChildCount() <= 1) {
                    return "others";
                }
                RecyclerView.Adapter adapter = w3.getAdapter();
                if (adapter != null) {
                    if (!(adapter instanceof gu4)) {
                        adapter = null;
                    }
                    gu4 gu4Var = (gu4) adapter;
                    if (gu4Var != null) {
                        card = gu4Var.s(bw0Var.getAdapterPosition());
                    }
                }
                if (!cr3.a(card, bw0Var.t0())) {
                    return "others";
                }
                if (cr3.a(w3.getChildAt(0), bw0Var.itemView)) {
                    return "swipe_up";
                }
                if (cr3.a(w3.getChildAt(w3.getChildCount() - 1), bw0Var.itemView)) {
                    return "swipe_down";
                }
            }
        }
        return "others";
    }
}
