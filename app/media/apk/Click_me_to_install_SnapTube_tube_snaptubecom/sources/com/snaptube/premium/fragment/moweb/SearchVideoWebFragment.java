package com.snaptube.premium.fragment.moweb;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.filter.model.FilterInfo;
import com.snaptube.premium.fragment.moweb.SearchVideoWebFragment;
import com.snaptube.premium.search.SearchConst$YoutubeFilterType;
import com.snaptube.search.view.SearchResultListFragment;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import o.cj2;
import o.cr3;
import o.hj2;
import o.jf5;
import o.jk1;
import o.q48;
import o.xa3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u001d\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R$\u00104\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/SearchVideoWebFragment;", "Lcom/snaptube/premium/fragment/moweb/BaseMoWebFragment;", "Lo/xa3;", "<init>", "()V", "Landroid/os/Bundle;", "arg", "", "D3", "(Landroid/os/Bundle;)Ljava/lang/String;", "savedInstanceState", "Lo/dd8;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "u1", "()Z", "s5", "", "Lcom/snaptube/premium/filter/model/FilterInfo;", "filterInfos", "x5", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "v5", "(Ljava/util/List;)Landroidx/recyclerview/widget/RecyclerView;", "r5", "()Ljava/util/List;", "d1", "Ljava/lang/String;", IntentUtil.DURATION, "e1", "uploadTime", "Landroid/widget/PopupWindow;", "f1", "Landroid/widget/PopupWindow;", "filterPopupWindow", "g1", "lastDuration", "h1", "lastUploadTime", "Lo/jf5;", "i1", "Lo/jf5;", "getFilterCallback", "()Lo/jf5;", "setFilterCallback", "(Lo/jf5;)V", "filterCallback", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SearchVideoWebFragment extends BaseMoWebFragment implements xa3 {
    public String d1;
    public String e1;
    public PopupWindow f1;
    public String g1;
    public String h1;
    public jf5 i1;

    public static final void t5(SearchVideoWebFragment searchVideoWebFragment, List list) {
        boolean z;
        cr3.f(searchVideoWebFragment, "this$0");
        cr3.f(list, "$filterInfos");
        searchVideoWebFragment.x5(list);
        jf5 jf5Var = searchVideoWebFragment.i1;
        if (jf5Var != null) {
            if (searchVideoWebFragment.d1 == null && searchVideoWebFragment.e1 == null) {
                z = false;
            } else {
                z = true;
            }
            jf5Var.H1(z);
        }
    }

    public static final boolean u5(SearchVideoWebFragment searchVideoWebFragment, MenuItem menuItem) {
        View anchorView;
        cr3.f(searchVideoWebFragment, "this$0");
        cr3.f(menuItem, "it");
        if (!searchVideoWebFragment.isAdded()) {
            if (searchVideoWebFragment.getContext() != null) {
                q48.l(searchVideoWebFragment.getContext(), R.string.wait_loading);
            }
            return false;
        }
        jf5 jf5Var = searchVideoWebFragment.i1;
        if (jf5Var == null || (anchorView = jf5Var.getAnchorView()) == null) {
            return false;
        }
        jf5 jf5Var2 = searchVideoWebFragment.i1;
        if (jf5Var2 != null) {
            jf5Var2.H1(true);
        }
        int b = jk1.b(PhoenixApplication.y(), 12);
        PopupWindow popupWindow = searchVideoWebFragment.f1;
        if (popupWindow != null) {
            cr3.c(popupWindow);
            popupWindow.showAsDropDown(anchorView, (b * 3) - popupWindow.getWidth(), b - anchorView.getHeight());
        }
        return true;
    }

    public static final void w5(SearchVideoWebFragment searchVideoWebFragment, View view) {
        PopupWindow popupWindow;
        cr3.f(searchVideoWebFragment, "this$0");
        PopupWindow popupWindow2 = searchVideoWebFragment.f1;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = searchVideoWebFragment.f1) != null) {
            popupWindow.dismiss();
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public String D3(Bundle bundle) {
        String str;
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("phoenix.intent.extra.SEARCH_QUERY", "");
        } else {
            str = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("phoenix.intent.extra.SEARCH_FROM", "");
        }
        SearchResultListFragment.C0 = SearchResultListFragment.r5(str2);
        return BaseMoWebFragment.c1.b(Config.H1(), "query=" + str + "&from=" + str2 + "&ytb=true");
    }

    @Override // com.snaptube.premium.fragment.moweb.BaseMoWebFragment, com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() instanceof jf5) {
            this.i1 = (jf5) getActivity();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        if (u1()) {
            s5();
        }
    }

    public final List r5() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType = SearchConst$YoutubeFilterType.DURATION_SHORT;
        hj2 hj2Var = new hj2(getString(searchConst$YoutubeFilterType.getFilterNameId()), searchConst$YoutubeFilterType.getFilterValue());
        hj2Var.a(getString(R.string.video_filter_duration_short));
        arrayList2.add(hj2Var);
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType2 = SearchConst$YoutubeFilterType.DURATION_MEDIUM;
        hj2 hj2Var2 = new hj2(getString(searchConst$YoutubeFilterType2.getFilterNameId()), searchConst$YoutubeFilterType2.getFilterValue());
        hj2Var2.a(getString(R.string.video_filter_duration_medium));
        arrayList2.add(hj2Var2);
        arrayList.add(new FilterInfo(getString(R.string.video_filter_duration), null, arrayList2));
        ArrayList arrayList3 = new ArrayList();
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType3 = SearchConst$YoutubeFilterType.UPLOADTIME_TODAY;
        arrayList3.add(new hj2(getString(searchConst$YoutubeFilterType3.getFilterNameId()), searchConst$YoutubeFilterType3.getFilterValue()));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType4 = SearchConst$YoutubeFilterType.UPLOADTIME_WEEK;
        arrayList3.add(new hj2(getString(searchConst$YoutubeFilterType4.getFilterNameId()), searchConst$YoutubeFilterType4.getFilterValue()));
        SearchConst$YoutubeFilterType searchConst$YoutubeFilterType5 = SearchConst$YoutubeFilterType.UPLOADTIME_MONTH;
        arrayList3.add(new hj2(getString(searchConst$YoutubeFilterType5.getFilterNameId()), searchConst$YoutubeFilterType5.getFilterValue()));
        arrayList.add(new FilterInfo(getString(R.string.video_filter_upload_time), null, arrayList3).setColumnNum(1));
        return arrayList;
    }

    public final void s5() {
        jf5 jf5Var;
        if (this.i1 == null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof jf5) {
                jf5Var = (jf5) parentFragment;
            } else {
                jf5Var = null;
            }
            this.i1 = jf5Var;
        }
        if (this.i1 == null) {
            return;
        }
        final List r5 = r5();
        RecyclerView v5 = v5(r5);
        PopupWindow popupWindow = new PopupWindow((View) v5, jk1.b(PhoenixApplication.y(), Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE), -2, true);
        this.f1 = popupWindow;
        popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(PhoenixApplication.y(), R.color.transparent));
        PopupWindow popupWindow2 = this.f1;
        if (popupWindow2 != null) {
            popupWindow2.setOutsideTouchable(true);
        }
        v5.setZ(jk1.b(PhoenixApplication.y(), 5));
        PopupWindow popupWindow3 = this.f1;
        if (popupWindow3 != null) {
            popupWindow3.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: o.o07
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    SearchVideoWebFragment.t5(SearchVideoWebFragment.this, r5);
                }
            });
        }
        jf5 jf5Var2 = this.i1;
        if (jf5Var2 != null) {
            jf5Var2.l1(new MenuItem.OnMenuItemClickListener() { // from class: o.p07
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean u5;
                    u5 = SearchVideoWebFragment.u5(SearchVideoWebFragment.this, menuItem);
                    return u5;
                }
            });
        }
    }

    @Override // o.xa3
    public boolean u1() {
        return true;
    }

    public final RecyclerView v5(List list) {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.filter_recycler, (ViewGroup) null);
        cr3.d(inflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) inflate;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new cj2(list, new View.OnClickListener() { // from class: o.q07
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchVideoWebFragment.w5(SearchVideoWebFragment.this, view);
            }
        }));
        return recyclerView;
    }

    public final void x5(List list) {
        if (!isAdded()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            FilterInfo filterInfo = (FilterInfo) it2.next();
            if (TextUtils.equals(filterInfo.name, getString(R.string.video_filter_duration))) {
                this.d1 = filterInfo.selectedItemInfo.c;
            } else if (TextUtils.equals(filterInfo.name, getString(R.string.video_filter_upload_time))) {
                this.e1 = filterInfo.selectedItemInfo.c;
            }
        }
        if (TextUtils.equals(this.g1, this.d1) && TextUtils.equals(this.h1, this.e1)) {
            return;
        }
        this.g1 = this.d1;
        this.h1 = this.e1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uploadTime", this.e1).put(IntentUtil.DURATION, this.d1);
        this.j.l("search.filter", jSONObject.toString());
    }
}
