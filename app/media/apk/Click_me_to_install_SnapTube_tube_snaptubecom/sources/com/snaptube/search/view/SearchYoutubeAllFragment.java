package com.snaptube.search.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.search.SearchQuery$FileType;
import com.snaptube.premium.search.model.FilterData;
import com.snaptube.premium.search.model.FilterOption;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchYoutubeAllFragment;
import com.snaptube.search.view.a;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ax0;
import o.bo6;
import o.ee1;
import o.gi0;
import o.gu4;
import o.h07;
import o.hm6;
import o.iu4;
import o.jf5;
import o.kx4;
import o.lw6;
import o.nv3;
import o.ox6;
import o.pf3;
import o.pw6;
import o.q48;
import o.r25;
import o.ri0;
import o.ru0;
import o.sq8;
import o.v7;
import o.vv7;
import o.wf3;
import o.wu4;
import o.x7;
import o.xa3;
import o.yv6;
import o.yy6;
import o.z35;
/* loaded from: classes4.dex */
public class SearchYoutubeAllFragment extends SearchResultListFragment implements yv6, hm6, xa3, com.snaptube.premium.batch_download.a, pf3, gi0 {
    public Context D0;
    public WeakReference E0;
    public FilterData F0;
    public String G0;
    public ax0 I0;
    public final Map H0 = new HashMap();
    public BatchVideoSelectManager J0 = new BatchVideoSelectManager();
    public boolean K0 = true;

    private boolean a6() {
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

    private void b6() {
        if (this.E0 == null && (getParentFragment() instanceof jf5)) {
            this.E0 = new WeakReference((jf5) getParentFragment());
        }
        WeakReference weakReference = this.E0;
        if (weakReference != null && weakReference.get() != null) {
            ((jf5) this.E0.get()).l1(new MenuItem.OnMenuItemClickListener() { // from class: o.u07
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean d6;
                    d6 = SearchYoutubeAllFragment.this.d6(menuItem);
                    return d6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d6(MenuItem menuItem) {
        if (!isAdded()) {
            Context context = this.D0;
            if (context != null) {
                q48.l(context, R.string.wait_loading);
            }
            return false;
        } else if (!vv7.U(this.D0) || this.F0 == null) {
            return false;
        } else {
            com.snaptube.premium.search.c.c();
            h6();
            return true;
        }
    }

    private void g6() {
        if (this.W == null && getView() != null) {
            t5(getView());
        }
        Q5(0);
        K5(this.Y);
    }

    private void i6() {
        String pos = AdsPos.SEARCH_VIDEO_RESULT.pos();
        v7.h(o3(), pos, PhoenixApplication.B().x().Z(pos), 12, false);
    }

    @Override // o.pf3
    public String C() {
        return "feed";
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public void L5(SearchResult searchResult) {
        if (searchResult != null && !searchResult.isResultEmpty()) {
            int i = 0;
            while (true) {
                if (i < searchResult.getEntities().size()) {
                    SearchResult.Entity entity = searchResult.getEntities().get(i);
                    if (entity.isFilterData()) {
                        this.F0 = entity.getFilterData();
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                searchResult.getEntities().remove(i);
            }
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/search/all", null);
        super.T0();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        return this.N.a(context);
    }

    @Override // com.snaptube.premium.batch_download.a
    public BatchVideoSelectManager V1() {
        return this.J0;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public iu4 V3() {
        return new r25(this, requireContext(), this.v);
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 yy6Var;
        int n5 = n5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(n5, viewGroup, false);
        ee1.f(inflate, n5);
        if (ri0.G(i)) {
            yy6Var = new x7(this, inflate, this);
            if (w3() != null) {
                w3().getRecycledViewPool().k(i, 0);
            }
        } else if (i != 10) {
            if (i != 2033 && i != 2034) {
                if (i != 30003) {
                    if (i != 30004) {
                        yy6Var = null;
                    } else {
                        kx4 kx4Var = (kx4) this.N;
                        yy6Var = new pw6(this, inflate, kx4Var.m(), kx4Var.n(), kx4Var.k(), null);
                    }
                } else {
                    yy6Var = new h07(inflate, this, this);
                }
            } else {
                yy6Var = new ox6(o3(), this, inflate, this);
            }
        } else {
            yy6Var = new yy6(this, inflate, this);
        }
        if (yy6Var != null) {
            yy6Var.s(i, inflate);
            return yy6Var;
        }
        return this.I0.W1(this, viewGroup, i, gu4Var);
    }

    public void W5(com.snaptube.premium.batch_download.a aVar) {
        this.J0.y(getActivity(), aVar);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(this.N.g(list, z2), z, z2, i);
        i6();
        this.N.f(list, z, z2, i);
        if (list != null && list.size() > 0) {
            f6();
        }
    }

    public final String X5() {
        if (c6()) {
            return Y5();
        }
        return Z5();
    }

    public final String Y5() {
        String str;
        nv3 nv3Var = new nv3();
        if (TextUtils.isEmpty(this.G0)) {
            str = "none";
        } else {
            str = this.G0;
        }
        nv3Var.t("sp", str);
        return nv3Var.toString();
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        super.Z2();
        ((s) w3().getItemAnimator()).W(false);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        if ((th instanceof SearchException) && !((SearchException) th).isLoadMore() && z35.B(PhoenixApplication.y())) {
            ((jf5) this.E0.get()).d1();
            g6();
            sq8.c();
            return;
        }
        super.Z3(th);
    }

    public final String Z5() {
        String join;
        nv3 nv3Var = new nv3();
        if (this.H0.isEmpty()) {
            join = "none";
        } else {
            join = TextUtils.join(RequestTimeModel.DELIMITER, this.H0.values());
        }
        nv3Var.t("filter", join);
        return nv3Var.toString();
    }

    public final boolean c6() {
        FilterData filterData = this.F0;
        if (filterData == null || filterData.getFrom() == 1) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void e6(FilterOption filterOption, String str) {
        String params = filterOption.getParams();
        if (c6()) {
            ((jf5) this.E0.get()).H1(!TextUtils.isEmpty(params));
            this.G0 = params;
        } else {
            if (TextUtils.equals(params, (CharSequence) this.H0.get(str))) {
                this.H0.remove(str);
            } else {
                this.H0.put(str, params);
            }
            ((jf5) this.E0.get()).H1(!this.H0.isEmpty());
        }
        sq8.j(this.F0.getSelectedFilter(str, filterOption));
        E0();
    }

    public final void f6() {
        String str;
        SearchQuery$FileType searchQuery$FileType;
        String str2;
        Intent intent;
        if (this.K0) {
            this.K0 = false;
            SearchQuery$FileType searchQuery$FileType2 = SearchQuery$FileType.NONE;
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                str2 = intent.getStringExtra("phoenix.intent.extra.JUMP_TYPE");
                str = intent.getStringExtra("phoenix.intent.extra.CONTENT_URL");
                searchQuery$FileType = (SearchQuery$FileType) intent.getSerializableExtra("phoenix.intent.extra.FILE_TYPE");
            } else {
                str = null;
                searchQuery$FileType = searchQuery$FileType2;
                str2 = null;
            }
            com.snaptube.premium.search.c.d(this.P, SearchResultListFragment.C0, str2, str, searchQuery$FileType);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String action;
        if (intent == null) {
            action = "";
        } else {
            action = intent.getAction();
        }
        if ("android.intent.action.SEARCH".equals(action)) {
            intent.putExtra("action", "android.intent.action.SEARCH");
            STNavigator.a.a(requireContext(), "/search_mixed_result", intent.getExtras(), LaunchFlag.STANDARD);
            return true;
        }
        return super.g0(context, card, intent);
    }

    public final void h6() {
        a aVar = new a(this.D0);
        aVar.f(this.F0);
        aVar.g(new a.b() { // from class: o.v07
            @Override // com.snaptube.search.view.a.b
            public final void a(FilterOption filterOption, String str) {
                SearchYoutubeAllFragment.this.e6(filterOption, str);
            }
        });
        aVar.show();
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public Card i5(SearchResult.Entity entity) {
        return this.N.b(entity);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean l5(List list, SearchResult searchResult) {
        if (a6()) {
            if (!TextUtils.isEmpty(this.R) && !ru0.c(list)) {
                return true;
            }
            return false;
        }
        return super.l5(list, searchResult);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public rx.c m5() {
        return this.N.e(this.z0, this.R, null, X5());
    }

    @Override // o.gi0
    public boolean o1(Card card) {
        if (card.cardId.intValue() != 2044) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public String o5() {
        return "search_all";
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null && (getActivity() instanceof jf5)) {
            this.E0 = new WeakReference((jf5) getActivity());
        }
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.D0 = context;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I0 = new ax0(getContext(), this);
        if ((this.B && getUserVisibleHint()) || !this.B) {
            W5(this);
        }
        Intent intent = getActivity().getIntent();
        if (intent != null) {
            this.J0.B0(intent.getStringExtra("query"), intent.getStringExtra("query_from"));
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.f;
        if (view != null) {
            return view;
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.D0 = null;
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
            b6();
        }
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        iu4 iu4Var = this.w;
        if (iu4Var != null && !iu4Var.u()) {
            ((r25) this.w).k0();
        }
        super.onViewStateRestored(bundle);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R.layout.lay_search_result_empty;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public wf3 s5() {
        return lw6.h(this, this.P, this.Q, "search_all");
    }

    @Override // com.snaptube.search.view.SearchResultListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        com.snaptube.premium.batch_download.a aVar;
        super.setUserVisibleHint(z);
        if (z) {
            aVar = this;
        } else {
            aVar = null;
        }
        W5(aVar);
        BatchVideoSelectManager batchVideoSelectManager = this.J0;
        if (batchVideoSelectManager != null) {
            batchVideoSelectManager.v0();
        }
    }

    @Override // o.xa3
    public boolean u1() {
        return true;
    }

    @Override // com.snaptube.search.view.SearchResultListFragment
    public boolean v5() {
        if (a6()) {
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
