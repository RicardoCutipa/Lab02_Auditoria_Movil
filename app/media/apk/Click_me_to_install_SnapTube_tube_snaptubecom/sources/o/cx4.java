package o;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.snaptube.multiselect.MultiSelectDownloadFragment;
import com.snaptube.multiselect.pojo.SelectAllStatus;
import com.snaptube.multiselect.pojo.SelectCardWrap;
import com.snaptube.multiselect.viewholder.SelectAllViewHolder;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public final class cx4 extends BaseBinderAdapter {
    public static final a c = new a(null);
    public final MultiSelectDownloadFragment a;
    public final MultiSelectDownloadFragment b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx4(MultiSelectDownloadFragment multiSelectDownloadFragment) {
        super(null, 1, null);
        cr3.f(multiSelectDownloadFragment, "fragment");
        this.a = multiSelectDownloadFragment;
        this.b = multiSelectDownloadFragment;
        addItemBinder(1, SelectAllStatus.class, new s17(new View.OnClickListener() { // from class: o.bx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cx4.r(cx4.this, view);
            }
        }), null);
        addItemBinder(9, SelectCardWrap.class, new l07(multiSelectDownloadFragment, multiSelectDownloadFragment), null);
    }

    public static final void r(cx4 cx4Var, View view) {
        cr3.f(cx4Var, "this$0");
        cx4Var.w();
    }

    private final void w() {
        km7 S = this.b.S();
        if (S.getSelectedPositions().size() < getData().size() - 1) {
            int size = getData().size();
            for (int i = 1; i < size; i++) {
                S.setSelected(i, getItemId(i), true);
            }
            return;
        }
        S.clearSelections();
    }

    @Override // com.chad.library.adapter.base.BaseBinderAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        Object obj = getData().get(i);
        cr3.d(obj, "null cannot be cast to non-null type com.chad.library.adapter.base.entity.MultiItemEntity");
        return ((MultiItemEntity) obj).getItemType();
    }

    public final SelectAllViewHolder s() {
        RecyclerView recyclerView = getWeakRecyclerView().get();
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                cr3.e(childAt, "getChildAt(index)");
                RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(childAt);
                cr3.e(childViewHolder, "getChildViewHolder(it)");
                if (!(childViewHolder instanceof SelectAllViewHolder)) {
                    childViewHolder = null;
                }
                SelectAllViewHolder selectAllViewHolder = (SelectAllViewHolder) childViewHolder;
                if (selectAllViewHolder != null) {
                    return selectAllViewHolder;
                }
            }
        }
        return null;
    }

    public final List t() {
        ArrayList arrayList = new ArrayList();
        List<Integer> selectedPositions = this.b.S().getSelectedPositions();
        cr3.e(selectedPositions, "multiSelectorOwner.getMu…ector().selectedPositions");
        for (Integer num : selectedPositions) {
            List<Object> data = getData();
            cr3.e(num, "index");
            Object obj = data.get(num.intValue());
            if (!(obj instanceof SelectCardWrap)) {
                obj = null;
            }
            SelectCardWrap selectCardWrap = (SelectCardWrap) obj;
            if (selectCardWrap != null) {
                arrayList.add(selectCardWrap.getCard());
            }
        }
        return arrayList;
    }

    public final boolean u() {
        SelectAllViewHolder s = s();
        if (s == null || !s.S()) {
            return false;
        }
        return true;
    }

    public final void v() {
        if (u()) {
            notifyItemChanged(0);
        }
    }

    public final void x(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Card card = (Card) it2.next();
            int i = 0;
            for (Object obj : getData()) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                if (!(obj instanceof SelectCardWrap)) {
                    obj = null;
                }
                SelectCardWrap selectCardWrap = (SelectCardWrap) obj;
                if (selectCardWrap != null && cr3.a(selectCardWrap.getCard(), card)) {
                    this.b.S().setSelected(i, 0L, true);
                }
                i = i2;
            }
        }
    }

    public final void y(List list, List list2) {
        cr3.f(list, "cardList");
        cr3.f(list2, "selectedCard");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SelectAllStatus(this.b.S(), list.size(), 1));
        ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new SelectCardWrap((Card) it2.next(), 9));
        }
        arrayList.addAll(arrayList2);
        setList(arrayList);
        x(list2);
    }
}
