package com.snaptube.search.view;

import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.protomodel.Card;
import o.bo6;
import o.nw6;
import o.wf3;
import o.yv6;
/* loaded from: classes4.dex */
public class SearchChannelFragment extends SearchResultListFragment implements yv6 {
    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/search/channels", null);
        super.T0();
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
        return "search_channels";
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public wf3 s5() {
        return new nw6(this.P, this.Q, "search_channels");
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean w5() {
        return true;
    }
}
