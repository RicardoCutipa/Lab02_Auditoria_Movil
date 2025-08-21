package o;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$bool;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class tz2 extends bw0 {
    public iw0 y;
    public RecyclerView z;

    public tz2(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        this.y.I(card.subcard);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.z = (RecyclerView) view.findViewById(R$id.grid_list_card);
        int b = jk1.b(view.getContext(), 10);
        int b2 = jk1.b(view.getContext(), 8);
        boolean z = view.getContext().getResources().getBoolean(R$bool.is_right_to_left);
        this.z.setLayoutManager(new GridLayoutManager(view.getContext(), 2));
        iw0 iw0Var = new iw0(W(), view.getContext(), U());
        this.y = iw0Var;
        this.z.setAdapter(iw0Var);
        this.z.addItemDecoration(new gi7(2, b, b2, false, true, z));
        View findViewById = view.findViewById(R$id.layout_more);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
    }
}
