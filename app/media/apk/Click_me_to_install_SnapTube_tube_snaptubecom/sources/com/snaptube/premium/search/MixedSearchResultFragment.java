package com.snaptube.premium.search;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.d;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.search.ActionBarSearchView;
import com.snaptube.premium.search.MixedSearchResultFragment;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.SearchSuggestionTextView;
import com.snaptube.premium.search.c;
import com.snaptube.search.MixedSearchFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.cx6;
import o.e7;
import o.ef5;
import o.el;
import o.fb1;
import o.fr2;
import o.fz8;
import o.io7;
import o.jf5;
import o.nf1;
import o.sg3;
import o.ss7;
import o.ts7;
import o.uf7;
import o.vc3;
import o.wc3;
import o.xm3;
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0093\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010#\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$JG\u0010'\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001b2\b\u0010&\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u0004\u0018\u00010\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\bJ\u0019\u00100\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b0\u00101J)\u00104\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b4\u00105J1\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u0002062\b\u00102\u001a\u0004\u0018\u00010\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\bJ\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\bJ\u0019\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ-\u0010H\u001a\u0004\u0018\u00010\u000e2\u0006\u0010E\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\bJ\u000f\u0010K\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010\bJ\u000f\u0010L\u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\bJ\u000f\u0010M\u001a\u00020\u000bH\u0016¢\u0006\u0004\bM\u0010\bJ\u0019\u0010P\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\tH\u0016¢\u0006\u0004\bS\u0010\rJ\u0011\u0010T\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\t2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\tH\u0016¢\u0006\u0004\bZ\u0010\u0014J)\u0010_\u001a\u00020\t2\u0006\u0010A\u001a\u00020@2\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u000bH\u0016¢\u0006\u0004\ba\u0010\bR\u0018\u0010d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010x\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010wR\u0018\u0010{\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010wR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/snaptube/premium/search/MixedSearchResultFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/vc3;", "Lo/jf5;", "Lo/ef5;", "", "Lcom/snaptube/premium/fragment/VideoWebViewFragment$y;", "<init>", "()V", "", "isFullscreen", "Lo/dd8;", "g3", "(Z)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "c3", "(Landroid/view/View;)V", "f3", "e3", "()Z", "a3", "d3", "", "title", "l3", "(Ljava/lang/CharSequence;)V", "", "X2", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "query", "guessUrl", "youtubeSearchType", "h3", "(Landroid/net/Uri;Ljava/lang/String;ZLjava/lang/String;)V", "jumpType", "contentUrl", "i3", "(Landroid/net/Uri;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "W2", "(Ljava/lang/String;)Ljava/lang/String;", "searchType", "Y2", "S2", "R2", "b3", "k3", "(Ljava/lang/String;)V", "url", "queryStr", "m3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/snaptube/search/MixedSearchFragment;", "fragment", "n3", "(Lcom/snaptube/search/MixedSearchFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a0", "k0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStop", "onDestroyView", "a1", "d1", "Landroid/view/MenuItem$OnMenuItemClickListener;", "clickListener", "l1", "(Landroid/view/MenuItem$OnMenuItemClickListener;)V", "isHighlight", "H1", "getAnchorView", "()Landroid/view/View;", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "Landroid/content/Intent;", "intent", "g0", "(Landroid/content/Context;Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)Z", "j3", f.c, "Landroid/view/View;", "rootView", "g", "statusBarView", "Lcom/snaptube/premium/search/ActionBarSearchNewView;", h.a, "Lcom/snaptube/premium/search/ActionBarSearchNewView;", "searchView", "Lo/wc3;", "i", "Lo/wc3;", "mixedListDelegate", "Lcom/snaptube/premium/ads/a;", "j", "Lcom/snaptube/premium/ads/a;", "adPreloadAgent", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/search/MixedSearchFragment;", "mixedSearchFragment", "l", "Ljava/lang/String;", "from", "m", "n", "queryFrom", "Lcom/snaptube/premium/search/SearchQuery$FileType;", o.a, "Lcom/snaptube/premium/search/SearchQuery$FileType;", "fileType", TtmlNode.TAG_P, "Landroid/view/MenuItem$OnMenuItemClickListener;", "filterClickListener", "Lcom/snaptube/premium/search/FullscreenStubController;", "q", "Lcom/snaptube/premium/search/FullscreenStubController;", "fullscreenStubController", CampaignEx.JSON_KEY_AD_R, "Z", "isFromHotQueries", "s", "canShowSuggestion", "t", "isMenuCreated", "Lo/sg3;", "u", "Lo/sg3;", "suggestionRepo", "v", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMixedSearchResultFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixedSearchResultFragment.kt\ncom/snaptube/premium/search/MixedSearchResultFragment\n+ 2 Utils.kt\ncom/snaptube/ktx/UtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,460:1\n25#2,4:461\n1#3:465\n*S KotlinDebug\n*F\n+ 1 MixedSearchResultFragment.kt\ncom/snaptube/premium/search/MixedSearchResultFragment\n*L\n303#1:461,4\n*E\n"})
/* loaded from: classes4.dex */
public final class MixedSearchResultFragment extends BaseFragment implements vc3, jf5, ef5, VideoWebViewFragment.y {
    public static final a v = new a(null);
    public View f;
    public View g;
    public ActionBarSearchNewView h;
    public wc3 i;
    public com.snaptube.premium.ads.a j;
    public MixedSearchFragment k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public SearchQuery$FileType f461o;
    public MenuItem.OnMenuItemClickListener p;
    public FullscreenStubController q;
    public boolean r;
    public boolean s;
    public boolean t;
    public sg3 u;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a(String str) {
            boolean a;
            boolean a2;
            boolean a3;
            boolean a4;
            SearchConst$SearchFrom searchConst$SearchFrom = SearchConst$SearchFrom.MANUAL;
            boolean z = true;
            if (cr3.a(str, searchConst$SearchFrom.getFromKey())) {
                a = true;
            } else {
                a = cr3.a(str, SearchConst$SearchFrom.YOUTUBE_MANUAL.getFromKey());
            }
            if (a) {
                String fromKey = searchConst$SearchFrom.getFromKey();
                cr3.e(fromKey, "MANUAL.fromKey");
                return fromKey;
            }
            if (cr3.a(str, SearchConst$SearchFrom.YOUTUBE_HISTORY.getFromKey())) {
                a2 = true;
            } else {
                a2 = cr3.a(str, SearchConst$SearchFrom.HISTORY.getFromKey());
            }
            if (a2) {
                String fromKey2 = SearchConst$SearchFrom.HISTORY.getFromKey();
                cr3.e(fromKey2, "HISTORY.fromKey");
                return fromKey2;
            }
            if (cr3.a(str, SearchConst$SearchFrom.SUGGESTION.getFromKey())) {
                a3 = true;
            } else {
                a3 = cr3.a(str, SearchConst$SearchFrom.HISTORY_SUGGESTION.getFromKey());
            }
            if (a3) {
                a4 = true;
            } else {
                a4 = cr3.a(str, SearchConst$SearchFrom.TRASH.getFromKey());
            }
            if (!a4) {
                z = cr3.a(str, SearchConst$SearchFrom.VAULT_TRASH.getFromKey());
            }
            if (z) {
                if (str != null) {
                    return str;
                }
            } else if (cr3.a(str, SearchConst$SearchFrom.YOUTUBE_HOT.getFromKey())) {
                return "reco_SEARCH_HOT";
            } else {
                if (cr3.a(str, SearchConst$SearchFrom.VIDEO_DETAIL.getFromKey())) {
                    return "video_detail";
                }
                if (cr3.a(str, SearchConst$SearchFrom.BGM_DETAIL_PAGE.getFromKey())) {
                    return "video_detail_bgm_title";
                }
                if (str != null) {
                    return str;
                }
            }
            return "";
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements SearchSuggestionTextView.d {
        public b() {
        }

        @Override // com.snaptube.premium.search.SearchSuggestionTextView.d
        public List a(String str) {
            List a;
            cr3.f(str, "query");
            if (TextUtils.isEmpty(str)) {
                List emptyList = Collections.emptyList();
                cr3.e(emptyList, "emptyList()");
                return emptyList;
            } else if (!MixedSearchResultFragment.this.s) {
                MixedSearchResultFragment.this.s = true;
                List emptyList2 = Collections.emptyList();
                cr3.e(emptyList2, "emptyList()");
                return emptyList2;
            } else {
                sg3 sg3Var = MixedSearchResultFragment.this.u;
                if (sg3Var == null || (a = sg3Var.a(str, true)) == null) {
                    List emptyList3 = Collections.emptyList();
                    cr3.e(emptyList3, "emptyList()");
                    return emptyList3;
                }
                return a;
            }
        }
    }

    private final void S2() {
        e7.k(this);
        ActionBarSearchNewView actionBarSearchNewView = this.h;
        ActionBarSearchNewView actionBarSearchNewView2 = null;
        if (actionBarSearchNewView == null) {
            cr3.w("searchView");
            actionBarSearchNewView = null;
        }
        actionBarSearchNewView.setupLeftButton(R.drawable.ic_left, new View.OnClickListener() { // from class: o.tu4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MixedSearchResultFragment.T2(MixedSearchResultFragment.this, view);
            }
        }, R.color.content_main);
        ActionBarSearchNewView actionBarSearchNewView3 = this.h;
        if (actionBarSearchNewView3 == null) {
            cr3.w("searchView");
            actionBarSearchNewView3 = null;
        }
        SearchSuggestionTextView searchTextView = actionBarSearchNewView3.getSearchTextView();
        searchTextView.setHint(getString(R.string.search_to_download));
        if (!TextUtils.isEmpty(this.m)) {
            searchTextView.setText(this.m);
        }
        searchTextView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: o.uu4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                MixedSearchResultFragment.U2(MixedSearchResultFragment.this, view, z);
            }
        });
        ActionBarSearchNewView actionBarSearchNewView4 = this.h;
        if (actionBarSearchNewView4 == null) {
            cr3.w("searchView");
            actionBarSearchNewView4 = null;
        }
        actionBarSearchNewView4.setOnSearchListener(new ActionBarSearchView.f() { // from class: o.vu4
            @Override // com.snaptube.premium.search.ActionBarSearchView.f
            public final void a(String str, SearchConst$SearchFrom searchConst$SearchFrom) {
                MixedSearchResultFragment.V2(MixedSearchResultFragment.this, str, searchConst$SearchFrom);
            }
        });
        ActionBarSearchNewView actionBarSearchNewView5 = this.h;
        if (actionBarSearchNewView5 == null) {
            cr3.w("searchView");
        } else {
            actionBarSearchNewView2 = actionBarSearchNewView5;
        }
        actionBarSearchNewView2.setRequestSuggestionListener(new b());
    }

    public static final void T2(MixedSearchResultFragment mixedSearchResultFragment, View view) {
        cr3.f(mixedSearchResultFragment, "this$0");
        mixedSearchResultFragment.onBackPressed();
    }

    public static final void U2(MixedSearchResultFragment mixedSearchResultFragment, View view, boolean z) {
        cr3.f(mixedSearchResultFragment, "this$0");
        if (!z) {
            mixedSearchResultFragment.b3();
        }
    }

    public static final void V2(MixedSearchResultFragment mixedSearchResultFragment, String str, SearchConst$SearchFrom searchConst$SearchFrom) {
        cr3.f(mixedSearchResultFragment, "this$0");
        cr3.f(str, "key");
        cr3.f(searchConst$SearchFrom, "from");
        mixedSearchResultFragment.b3();
        mixedSearchResultFragment.n = v.a(searchConst$SearchFrom.getFromKey());
        boolean d3 = mixedSearchResultFragment.d3();
        String fromKey = searchConst$SearchFrom.getFromKey();
        cr3.e(fromKey, "from.fromKey");
        mixedSearchResultFragment.h3(null, str, d3, fromKey);
        mixedSearchResultFragment.R2();
    }

    public static final String Z2(String str) {
        return v.a(str);
    }

    private final void a3() {
        String str;
        String str2;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        this.s = false;
        this.r = arguments.getBoolean("key_intent_from_hot_queries", false);
        this.f461o = (SearchQuery$FileType) arguments.getSerializable("phoenix.intent.extra.FILE_TYPE");
        String string = arguments.getString("action");
        String string2 = arguments.getString("phoenix.intent.extra.JUMP_TYPE");
        String string3 = arguments.getString("phoenix.intent.extra.CONTENT_URL");
        if (cr3.a("android.intent.action.VIEW", string)) {
            this.l = arguments.getString(IntentUtil.POS);
            String string4 = arguments.getString("phoenix.intent.extra.SEARCH_TYPE");
            if (string4 == null) {
                str2 = "";
            } else {
                str2 = string4;
            }
            this.n = v.a(this.l);
            i3(Uri.parse(arguments.getString("url")), null, d3(), str2, string2, string3);
        } else if (cr3.a("android.intent.action.SEARCH", string)) {
            this.l = arguments.getString("phoenix.intent.extra.SEARCH_FROM");
            this.m = arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
            String string5 = arguments.getString("search_type");
            if (string5 == null) {
                str = "";
            } else {
                str = string5;
            }
            this.n = v.a(this.l);
            i3(null, this.m, d3(), str, string2, string3);
        }
        if (!TextUtils.isEmpty(this.n)) {
            arguments.putString("query_from", this.n);
        }
        j3();
    }

    private final void c3(View view) {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(3);
        }
        View findViewById = view.findViewById(R.id.search_view);
        cr3.e(findViewById, "view.findViewById(R.id.search_view)");
        this.h = (ActionBarSearchNewView) findViewById;
        this.g = view.findViewById(R.id.status_bar_view);
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        this.u = new ss7(requireContext);
        S2();
        R2();
        b3();
        f3();
        a3();
        if (e3()) {
            View view2 = this.g;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.g;
        if (view3 != null) {
            io7.m(view3, 0, 1, null);
        }
    }

    private final void g3(boolean z) {
        if (this.q == null) {
            this.q = new FullscreenStubController((AppCompatActivity) getActivity());
        }
        FullscreenStubController fullscreenStubController = this.q;
        if (fullscreenStubController != null) {
            fullscreenStubController.a(z);
        }
    }

    private final void l3(CharSequence charSequence) {
        this.m = String.valueOf(charSequence);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle(charSequence);
        }
    }

    @Override // o.jf5
    public void H1(boolean z) {
    }

    public final void R2() {
        ActionBarSearchNewView actionBarSearchNewView = this.h;
        if (actionBarSearchNewView == null) {
            cr3.w("searchView");
            actionBarSearchNewView = null;
        }
        actionBarSearchNewView.s();
    }

    public final String W2(String str) {
        return Uri.parse("tab/search").buildUpon().appendQueryParameter("q", str).appendQueryParameter(IntentUtil.POS, this.l).build().toString();
    }

    public final String X2() {
        return uf7.d(R.string.p4_search_default_title, getContext());
    }

    public final String Y2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -710149494:
                    if (str.equals("search_all")) {
                        return "/search/youtube";
                    }
                    break;
                case 464812209:
                    if (str.equals("search_users")) {
                        return "/search/client_channel";
                    }
                    break;
                case 1109403402:
                    if (str.equals("search_playlists")) {
                        return "/search/client_playlist";
                    }
                    break;
                case 1292046778:
                    if (str.equals("search_movies")) {
                        return "/search/movie";
                    }
                    break;
            }
        }
        return "";
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment.y
    public void a0() {
        g3(true);
    }

    @Override // o.jf5
    public void a1() {
    }

    public final void b3() {
        ActionBarSearchNewView actionBarSearchNewView = this.h;
        if (actionBarSearchNewView == null) {
            cr3.w("searchView");
            actionBarSearchNewView = null;
        }
        xm3.c(actionBarSearchNewView.getSearchTextView());
    }

    @Override // o.jf5
    public void d1() {
        ActionBarSearchNewView actionBarSearchNewView = this.h;
        if (actionBarSearchNewView == null) {
            cr3.w("searchView");
            actionBarSearchNewView = null;
        }
        actionBarSearchNewView.w();
    }

    public final boolean d3() {
        return Config.c4();
    }

    public final boolean e3() {
        return getActivity() instanceof MixedSearchActivity;
    }

    public final void f3() {
        ProductionEnv.d("MixedSearchResultFragment", "onCreateOptionsMenu");
        this.t = true;
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        Uri data;
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        String action = intent.getAction();
        intent.putExtra("query", this.m);
        intent.putExtra("query_from", this.n);
        if (cr3.a("snaptube.intent.action.DOWNLOAD", action) && (data = intent.getData()) != null) {
            intent.setData(data.buildUpon().appendQueryParameter("query_from", this.n).build());
        }
        wc3 wc3Var = this.i;
        if (wc3Var != null) {
            return wc3Var.g0(context, card, intent);
        }
        return false;
    }

    @Override // o.jf5
    public View getAnchorView() {
        return null;
    }

    public final void h3(Uri uri, String str, boolean z, String str2) {
        if (cx6.d(getContext(), str)) {
            return;
        }
        i3(uri, str, z, str2, null, null);
    }

    public final void i3(Uri uri, String str, boolean z, String str2, String str3, String str4) {
        String W2;
        String str5;
        Boolean bool;
        String queryParameter;
        if (uri != null && (queryParameter = uri.getQueryParameter("q")) != null) {
            str = queryParameter;
        } else if (str == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            ts7.a aVar = ts7.a;
            String e = aVar.e(str);
            if (!TextUtils.isEmpty(e) && !cr3.a(SearchConst$SearchFrom.SUGGESTION.getFromKey(), str2)) {
                if (aVar.b(str2)) {
                    c.a.h(str, str2, str3, str4, this.f461o);
                } else {
                    SearchHistoryManager.d().a(e);
                }
                try {
                    fr2.a(this).Q();
                } catch (Throwable unused) {
                }
                Context context = getContext();
                if (context != null) {
                    bool = Boolean.valueOf(fz8.a.b(context, e, this.l));
                } else {
                    bool = null;
                }
                if (!cr3.a(bool, Boolean.TRUE)) {
                    NavigationManager.W0(getContext(), e, str, false, this.l);
                    return;
                }
                return;
            }
        }
        SearchHistoryManager.d().a(str);
        l3(str);
        k3(str);
        cr3.e(getChildFragmentManager(), "childFragmentManager");
        if (uri != null) {
            W2 = el.a(uri);
        } else {
            W2 = W2(str);
        }
        m3(W2, str, str2);
        c.a aVar2 = c.a;
        String str6 = this.l;
        if (str6 == null) {
            str5 = "";
        } else {
            str5 = str6;
        }
        aVar2.h(str, str5, str3, str4, this.f461o);
    }

    public void j3() {
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment.y
    public void k0() {
        g3(false);
    }

    public final void k3(String str) {
        ActionBarSearchNewView actionBarSearchNewView = this.h;
        if (actionBarSearchNewView == null) {
            cr3.w("searchView");
            actionBarSearchNewView = null;
        }
        actionBarSearchNewView.getSearchTextView().setText((CharSequence) str, false);
    }

    @Override // o.jf5
    public void l1(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.p = onMenuItemClickListener;
    }

    public final void m3(String str, String str2, String str3) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        Fragment findFragmentByTag = childFragmentManager.findFragmentByTag("search_result_fragment");
        if (findFragmentByTag != null && (findFragmentByTag instanceof MixedSearchFragment)) {
            n3((MixedSearchFragment) findFragmentByTag, str, str2, str3);
            childFragmentManager.beginTransaction().show(findFragmentByTag).commitAllowingStateLoss();
            return;
        }
        MixedSearchFragment mixedSearchFragment = new MixedSearchFragment();
        mixedSearchFragment.setArguments(getArguments());
        n3(mixedSearchFragment, str, str2, str3);
        childFragmentManager.beginTransaction().replace(R.id.content_frame, mixedSearchFragment, "search_result_fragment").commitAllowingStateLoss();
    }

    public final void n3(MixedSearchFragment mixedSearchFragment, String str, String str2, String str3) {
        mixedSearchFragment.H3(str);
        mixedSearchFragment.T3(str2);
        mixedSearchFragment.U3(str3);
        mixedSearchFragment.E3(Y2(str3));
        this.k = mixedSearchFragment;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        this.i = ((d) fb1.c(context)).b();
        this.j = ((com.snaptube.premium.app.a) fb1.b(context.getApplicationContext())).i();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (this.r) {
            RxBus.d().g(1080, this.m);
        }
        if (e3()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            return true;
        } else if (!FragmentKt.d(this) || getFragmentManager() == null) {
            return true;
        } else {
            return fr2.a(this).O();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l3(X2());
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewParent viewParent;
        cr3.f(layoutInflater, "inflater");
        View view = this.f;
        if (view != null) {
            ViewGroup viewGroup2 = null;
            if (view != null) {
                viewParent = view.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewParent;
            }
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f);
            }
        } else {
            View inflate = layoutInflater.inflate(R.layout.fragment_mixed_search_result, viewGroup, false);
            this.f = inflate;
            if (inflate != null) {
                c3(inflate);
            }
        }
        return this.f;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        R2();
        requireView().clearFocus();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        cr3.f(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            if (itemId == R.id.menu_filter && (onMenuItemClickListener = this.p) != null) {
                onMenuItemClickListener.onMenuItemClick(menuItem);
            }
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        b3();
        super.onStop();
    }
}
