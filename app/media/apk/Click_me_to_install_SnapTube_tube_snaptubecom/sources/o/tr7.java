package o;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class tr7 extends wu4 {
    public final RecyclerView m;
    public gu4 n;

    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.l {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public a(Context context) {
            int b = jk1.b(context, 8);
            this.a = b;
            this.b = b;
            this.c = b * 2;
            this.d = b * 6;
        }

        private boolean f() {
            if (j08.a(rz3.b(rz3.a())) == 1) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            rect.left = this.a;
            rect.right = this.b;
            if (f()) {
                if (childAdapterPosition == 0) {
                    rect.left = this.a;
                    rect.right = this.c;
                } else if (childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
                    rect.left = this.d;
                    rect.right = this.b;
                }
            } else if (childAdapterPosition == 0) {
                rect.left = this.c;
                rect.right = this.b;
            } else if (childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
                rect.left = this.a;
                rect.right = this.d;
            }
        }
    }

    public tr7(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.m = (RecyclerView) this.itemView.findViewById(R.id.sub_author_recyclerview);
    }

    public final Card f0() {
        return ei0.x().w(1188).i(20071, true).k();
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        if (card != null) {
            ArrayList arrayList = new ArrayList();
            if (card.subcard.size() > 10) {
                arrayList.addAll(card.subcard.subList(0, 10));
                arrayList.add(f0());
            } else {
                arrayList.addAll(card.subcard);
            }
            this.n.q(arrayList);
            return;
        }
        this.n.q(new ArrayList());
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.m.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        iw0 iw0Var = new iw0(W(), V(), U());
        this.n = iw0Var;
        this.m.setAdapter(iw0Var);
        this.m.addItemDecoration(new a(view.getContext()));
        this.m.addOnItemTouchListener(new nx0(true));
    }
}
