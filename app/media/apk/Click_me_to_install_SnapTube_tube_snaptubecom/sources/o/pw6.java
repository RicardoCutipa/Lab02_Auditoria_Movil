package o;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.search.SearchConst$YoutubeFilterType;
import com.snaptube.search.view.SearchFilterView;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class pw6 extends wu4 {
    public final View m;
    public final cz4 n;

    /* renamed from: o  reason: collision with root package name */
    public final cz4 f635o;
    public final cz4 p;
    public SearchFilterView q;
    public SearchFilterView r;
    public SearchFilterView s;

    /* loaded from: classes4.dex */
    public static final class a implements SearchFilterView.b {
        public a() {
        }

        @Override // com.snaptube.search.view.SearchFilterView.b
        public void a(hj2 hj2Var) {
            int i;
            cr3.f(hj2Var, "curSelected");
            pw6.this.j0().m(hj2Var.c);
            if (!cr3.a(hj2Var.c, "search_video")) {
                i = 8;
            } else {
                i = 0;
            }
            SearchFilterView searchFilterView = pw6.this.r;
            SearchFilterView searchFilterView2 = null;
            if (searchFilterView == null) {
                cr3.w("chooseTimeView");
                searchFilterView = null;
            }
            searchFilterView.setVisibility(i);
            SearchFilterView searchFilterView3 = pw6.this.s;
            if (searchFilterView3 == null) {
                cr3.w("chooseDurationView");
            } else {
                searchFilterView2 = searchFilterView3;
            }
            searchFilterView2.setVisibility(i);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements SearchFilterView.b {
        public b() {
        }

        @Override // com.snaptube.search.view.SearchFilterView.b
        public void a(hj2 hj2Var) {
            cr3.f(hj2Var, "curSelected");
            pw6.this.k0().m(hj2Var.c);
            pw6 pw6Var = pw6.this;
            pw6Var.n0(hj2Var.c, (String) pw6Var.i0().f());
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements SearchFilterView.b {
        public c() {
        }

        @Override // com.snaptube.search.view.SearchFilterView.b
        public void a(hj2 hj2Var) {
            cr3.f(hj2Var, "curSelected");
            pw6.this.i0().m(hj2Var.c);
            pw6 pw6Var = pw6.this;
            pw6Var.n0((String) pw6Var.k0().f(), hj2Var.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw6(RxFragment rxFragment, View view, cz4 cz4Var, cz4 cz4Var2, cz4 cz4Var3, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(cz4Var, "selectedSearchType");
        cr3.f(cz4Var2, "selectedUploadTime");
        cr3.f(cz4Var3, "selectedDuration");
        this.m = view;
        this.n = cz4Var;
        this.f635o = cz4Var2;
        this.p = cz4Var3;
    }

    private final String l0(int i) {
        String string = this.m.getContext().getString(i);
        cr3.e(string, "view.context.getString(id)");
        return string;
    }

    public final cz4 i0() {
        return this.p;
    }

    public final cz4 j0() {
        return this.n;
    }

    public final cz4 k0() {
        return this.f635o;
    }

    public final void m0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hj2(l0(R.string.all), "search_video", l0(R.string.all)));
        arrayList.add(new hj2(l0(R.string.channels), "search_channel", l0(R.string.channels)));
        arrayList.add(new hj2(l0(R.string.playlist), "search_playlist", l0(R.string.playlist)));
        SearchFilterView searchFilterView = this.q;
        SearchFilterView searchFilterView2 = null;
        if (searchFilterView == null) {
            cr3.w("chooseSearchTypeView");
            searchFilterView = null;
        }
        searchFilterView.setFilters(arrayList);
        SearchFilterView searchFilterView3 = this.q;
        if (searchFilterView3 == null) {
            cr3.w("chooseSearchTypeView");
            searchFilterView3 = null;
        }
        searchFilterView3.setOnItemClickListener(new a());
        arrayList.clear();
        arrayList.add(new hj2(l0(R.string.anytime), "", l0(R.string.anytime)));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType = SearchConst$YoutubeFilterType.UPLOADTIME_TODAY;
        arrayList.add(new hj2(l0(searchConst$YoutubeFilterType.getFilterNameId()), searchConst$YoutubeFilterType.getFilterValue(), l0(searchConst$YoutubeFilterType.getFilterNameId())));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType2 = SearchConst$YoutubeFilterType.UPLOADTIME_WEEK;
        arrayList.add(new hj2(l0(searchConst$YoutubeFilterType2.getFilterNameId()), searchConst$YoutubeFilterType2.getFilterValue(), l0(searchConst$YoutubeFilterType2.getFilterNameId())));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType3 = SearchConst$YoutubeFilterType.UPLOADTIME_MONTH;
        arrayList.add(new hj2(l0(searchConst$YoutubeFilterType3.getFilterNameId()), searchConst$YoutubeFilterType3.getFilterValue(), l0(searchConst$YoutubeFilterType3.getFilterNameId())));
        SearchFilterView searchFilterView4 = this.r;
        if (searchFilterView4 == null) {
            cr3.w("chooseTimeView");
            searchFilterView4 = null;
        }
        searchFilterView4.setFilters(arrayList);
        SearchFilterView searchFilterView5 = this.r;
        if (searchFilterView5 == null) {
            cr3.w("chooseTimeView");
            searchFilterView5 = null;
        }
        searchFilterView5.setOnItemClickListener(new b());
        arrayList.clear();
        arrayList.add(new hj2(l0(R.string.video_filter_duration), "", l0(R.string.video_filter_duration)));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType4 = SearchConst$YoutubeFilterType.DURATION_SHORT;
        String l0 = l0(searchConst$YoutubeFilterType4.getFilterNameId());
        String filterValue = searchConst$YoutubeFilterType4.getFilterValue();
        String filterValue2 = searchConst$YoutubeFilterType4.getFilterValue();
        cr3.e(filterValue2, "DURATION_SHORT.filterValue");
        arrayList.add(new hj2(l0, filterValue, wq7.q(filterValue2)));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType5 = SearchConst$YoutubeFilterType.DURATION_MEDIUM;
        String l02 = l0(searchConst$YoutubeFilterType5.getFilterNameId());
        String filterValue3 = searchConst$YoutubeFilterType5.getFilterValue();
        String filterValue4 = searchConst$YoutubeFilterType5.getFilterValue();
        cr3.e(filterValue4, "DURATION_MEDIUM.filterValue");
        arrayList.add(new hj2(l02, filterValue3, wq7.q(filterValue4)));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType6 = SearchConst$YoutubeFilterType.DURATION_LONG;
        String l03 = l0(searchConst$YoutubeFilterType6.getFilterNameId());
        String filterValue5 = searchConst$YoutubeFilterType6.getFilterValue();
        String filterValue6 = searchConst$YoutubeFilterType6.getFilterValue();
        cr3.e(filterValue6, "DURATION_LONG.filterValue");
        arrayList.add(new hj2(l03, filterValue5, wq7.q(filterValue6)));
        SearchFilterView searchFilterView6 = this.s;
        if (searchFilterView6 == null) {
            cr3.w("chooseDurationView");
            searchFilterView6 = null;
        }
        searchFilterView6.setFilters(arrayList);
        SearchFilterView searchFilterView7 = this.s;
        if (searchFilterView7 == null) {
            cr3.w("chooseDurationView");
        } else {
            searchFilterView2 = searchFilterView7;
        }
        searchFilterView2.setOnItemClickListener(new c());
    }

    public final void n0(String str, String str2) {
        int i;
        SearchFilterView searchFilterView = this.q;
        if (searchFilterView == null) {
            cr3.w("chooseSearchTypeView");
            searchFilterView = null;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            i = 0;
        } else {
            i = 8;
        }
        searchFilterView.setVisibility(i);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        View findViewById = view.findViewById(R.id.choose_type);
        cr3.e(findViewById, "view.findViewById(R.id.choose_type)");
        this.q = (SearchFilterView) findViewById;
        View findViewById2 = view.findViewById(R.id.choose_time);
        cr3.e(findViewById2, "view.findViewById(R.id.choose_time)");
        this.r = (SearchFilterView) findViewById2;
        View findViewById3 = view.findViewById(R.id.choose_duration);
        cr3.e(findViewById3, "view.findViewById(R.id.choose_duration)");
        this.s = (SearchFilterView) findViewById3;
        m0();
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
    }
}
