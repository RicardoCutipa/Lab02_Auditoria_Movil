package o;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Iterator;
/* loaded from: classes4.dex */
public abstract class if2 {
    public static final View b(RecyclerView recyclerView) {
        View view;
        bw0 bw0Var;
        int intValue;
        Card t0;
        Iterator it2 = us8.b(recyclerView).iterator();
        do {
            Integer num = null;
            if (!it2.hasNext()) {
                return null;
            }
            view = (View) it2.next();
            RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(view);
            if (childViewHolder instanceof bw0) {
                bw0Var = (bw0) childViewHolder;
            } else {
                bw0Var = null;
            }
            if (bw0Var != null && (t0 = bw0Var.t0()) != null) {
                num = t0.cardId;
            }
            if (num == null) {
                intValue = 0;
            } else {
                intValue = num.intValue();
            }
        } while (!ki0.c(intValue));
        return view;
    }
}
