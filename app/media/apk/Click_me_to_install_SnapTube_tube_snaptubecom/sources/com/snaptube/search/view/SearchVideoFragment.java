package com.snaptube.search.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchVideoFragment;
import com.snaptube.search.view.provider.SearchVideoWithTagsProvider;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.HashMap;
import java.util.List;
import o.ax0;
import o.b07;
import o.bo6;
import o.ee1;
import o.gu4;
import o.h07;
import o.hm6;
import o.iu4;
import o.jf5;
import o.kx4;
import o.pw6;
import o.q48;
import o.ri0;
import o.ru0;
import o.v7;
import o.vv7;
import o.wf3;
import o.wu4;
import o.x7;
import o.xa3;
import o.yv6;
import o.z35;
/* loaded from: classes4.dex */
public class SearchVideoFragment extends SearchResultListFragment implements yv6, hm6, xa3 {
    public String D0;
    public String E0;
    public Context H0;
    public Activity I0;
    public jf5 J0;
    public ax0 M0;
    public String F0 = null;
    public String G0 = null;
    public final String K0 = IntentUtil.DURATION;
    public final String L0 = "uploadTime";

    private void X5() {
        if (this.J0 == null && (getParentFragment() instanceof jf5)) {
            this.J0 = (jf5) getParentFragment();
        }
        jf5 jf5Var = this.J0;
        if (jf5Var == null) {
            return;
        }
        jf5Var.l1(new MenuItem.OnMenuItemClickListener() { // from class: o.j07
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean Y5;
                Y5 = SearchVideoFragment.this.Y5(menuItem);
                return Y5;
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/search/youtube", null);
        super.T0();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        return this.N.a(context);
    }

    public final void V5() {
        a aVar = new a(this.H0);
        if (!vv7.U(this.H0)) {
            return;
        }
        aVar.show();
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 h07Var;
        int n5 = n5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(n5, viewGroup, false);
        ee1.f(inflate, n5);
        if (ri0.G(i)) {
            h07Var = new x7(this, inflate, this);
        } else if (i != 30003) {
            if (i != 30004) {
                h07Var = null;
            } else {
                kx4 kx4Var = (kx4) this.N;
                h07Var = new pw6(this, inflate, kx4Var.m(), kx4Var.n(), kx4Var.k(), null);
            }
        } else {
            h07Var = new h07(inflate, this, this);
        }
        if (h07Var != null) {
            h07Var.s(i, inflate);
            return h07Var;
        }
        return this.M0.W1(this, viewGroup, i, gu4Var);
    }

    public final boolean W5() {
        List<Card> t = this.w.t();
        if (t != null && !t.isEmpty()) {
            for (Card card : t) {
                if (card.cardId.intValue() == 30001) {
                    return true;
                }
                if (card.cardId.intValue() == 9) {
                    break;
                }
            }
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(this.N.g(list, z2), z, z2, i);
        a6();
        this.N.f(list, z, z2, i);
    }

    public final /* synthetic */ boolean Y5(MenuItem menuItem) {
        if (!isAdded()) {
            Context context = this.H0;
            if (context != null) {
                q48.l(context, R.string.wait_loading);
            }
            return false;
        } else if (!vv7.U(this.H0)) {
            return false;
        } else {
            com.snaptube.premium.search.c.a();
            V5();
            return true;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        if ((th instanceof SearchException) && !((SearchException) th).isLoadMore() && z35.B(PhoenixApplication.y())) {
            this.J0.d1();
            Z5();
            return;
        }
        super.Z3(th);
    }

    public final void Z5() {
        if (this.W == null && getView() != null) {
            t5(getView());
        }
        Q5(0);
        K5(this.Y);
    }

    public final void a6() {
        new HashMap().put("keyword", this.P);
        String pos = AdsPos.SEARCH_VIDEO_RESULT.pos();
        v7.h(o3(), pos, PhoenixApplication.B().x().Z(pos), 12, false);
        s4(o3(), v7.a, 3);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public Card i5(SearchResult.Entity entity) {
        return this.N.b(entity);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean l5(List list, SearchResult searchResult) {
        if (W5()) {
            if (!TextUtils.isEmpty(this.R) && !ru0.c(list)) {
                return true;
            }
            return false;
        }
        return super.l5(list, searchResult);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public rx.c m5() {
        return this.N.e(this.z0, this.R, this.E0, this.D0);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public int n5(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        switch (i) {
            case 9:
                return R.layout.card_search_video;
            case 10:
            case 11:
                return R.layout.card_empty;
            default:
                switch (i) {
                    case AD_PUBLISHER_MISMATCH_VALUE:
                        return R.layout.item_search_movie;
                    case AD_INTERNAL_INTEGRATION_ERROR_VALUE:
                        return R.layout.network_state_item;
                    case CONFIG_NOT_FOUND_ERROR_VALUE:
                        return R.layout.card_title;
                    case 30004:
                        return R.layout.layout_search_condition;
                    default:
                        return ax0.a(i);
                }
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null && (getActivity() instanceof jf5)) {
            this.J0 = (jf5) getActivity();
        }
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.H0 = context;
        this.I0 = getActivity();
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.M0 = new ax0(getContext(), this);
        Intent intent = this.I0.getIntent();
        if (intent != null) {
            this.D0 = intent.getStringExtra(IntentUtil.DURATION);
            this.E0 = intent.getStringExtra("uploadTime");
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.H0 = null;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        super.onLoadMore();
        this.N.d(v5());
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (u1()) {
            X5();
        }
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public wf3 s5() {
        if (b07.a.d()) {
            return new kx4(this, this.P, this.Q, "search_youtube");
        }
        return SearchVideoWithTagsProvider.o(this, this.P, "search_youtube");
    }

    @Override // o.xa3
    public boolean u1() {
        return false;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean v5() {
        if (W5()) {
            iu4 iu4Var = this.w;
            if (iu4Var != null && !ru0.c(iu4Var.t())) {
                return false;
            }
            return true;
        }
        return TextUtils.isEmpty(this.R);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean w5() {
        return true;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        if (card == null) {
            return -1;
        }
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
