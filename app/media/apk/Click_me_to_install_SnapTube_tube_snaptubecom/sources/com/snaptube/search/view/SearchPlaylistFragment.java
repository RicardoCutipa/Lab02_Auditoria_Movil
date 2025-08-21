package com.snaptube.search.view;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import o.bo6;
import o.gu4;
import o.wf3;
import o.wy6;
import o.yv6;
/* loaded from: classes4.dex */
public class SearchPlaylistFragment extends SearchResultListFragment implements yv6 {
    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/search/playlist", null);
        super.T0();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        return this.N.a(context);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        this.N.f(list, z, z2, i);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public void h5(View view, RecyclerView recyclerView, gu4 gu4Var) {
        this.N.c(view, recyclerView, gu4Var);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public Card i5(SearchResult.Entity entity) {
        return this.N.b(entity);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public rx.c m5() {
        return this.N.e(this.z0, this.R, null, null);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, o.y83
    public boolean n2() {
        return true;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public String o5() {
        return "search_playlist";
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        super.onLoadMore();
        this.N.d(v5());
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public wf3 s5() {
        return new wy6(this, this.P, this.Q, "search_playlist");
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean w5() {
        return true;
    }
}
