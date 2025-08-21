package o;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.util.AdapterUtilsKt;
import com.snaptube.multiselect.pojo.SelectCardWrap;
import com.snaptube.multiselect.viewholder.SearchVideoSelectViewHolder;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import o.km7;
/* loaded from: classes3.dex */
public final class l07 extends BaseItemBinder {
    public final RxFragment a;
    public final km7.b b;

    public l07(RxFragment rxFragment, km7.b bVar) {
        cr3.f(rxFragment, "fragment");
        cr3.f(bVar, "multiSelectorOwner");
        this.a = rxFragment;
        this.b = bVar;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(SearchVideoSelectViewHolder searchVideoSelectViewHolder, SelectCardWrap selectCardWrap) {
        cr3.f(searchVideoSelectViewHolder, "holder");
        cr3.f(selectCardWrap, "data");
        searchVideoSelectViewHolder.R(selectCardWrap.getCard());
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public SearchVideoSelectViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View itemView = AdapterUtilsKt.getItemView(viewGroup, R.layout.card_search_video_select);
        RxFragment rxFragment = this.a;
        pi0 a = pi0.a(itemView);
        cr3.e(a, "bind(view)");
        return new SearchVideoSelectViewHolder(rxFragment, a, this.b.S());
    }
}
