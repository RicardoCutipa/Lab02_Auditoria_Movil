package com.snaptube.search.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.BaseWebViewFragment;
import com.snaptube.premium.fragment.moweb.BaseMoWebFragment;
import com.snaptube.premium.search.SearchConst$YoutubeContentType;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.premium.web.BaseWebChromeClient;
import com.snaptube.premium.web.NoCrashWebView;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchResultListFragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import o.ax0;
import o.db3;
import o.fb1;
import o.fz8;
import o.gu4;
import o.jk1;
import o.ju4;
import o.lz8;
import o.o18;
import o.pu2;
import o.q18;
import o.qr7;
import o.ri0;
import o.ru0;
import o.sq8;
import o.th3;
import o.v70;
import o.w3;
import o.wf3;
import o.y83;
import o.yh;
/* loaded from: classes4.dex */
public abstract class SearchResultListFragment extends MixedListFragment implements db3, y83 {
    public static String C0 = "";
    public c B0;
    public wf3 N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public qr7 T;
    public sq8 V;
    public WebView W;
    public ViewGroup X;
    public String Y;
    public String f0;
    @Inject
    th3 z0;
    public boolean U = true;
    public boolean Z = false;
    public boolean v0 = false;
    public boolean w0 = false;
    public boolean x0 = false;
    public boolean y0 = true;
    public ju4 A0 = new ju4();

    /* loaded from: classes4.dex */
    public class a extends v70 {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            String path;
            if (TextUtils.isEmpty(SearchResultListFragment.this.f0) || !TextUtils.equals(SearchResultListFragment.this.f0, webView.getUrl())) {
                SearchResultListFragment.this.f0 = webView.getUrl();
                if (!TextUtils.equals(SearchResultListFragment.this.f0, SearchResultListFragment.this.Y)) {
                    SearchResultListFragment searchResultListFragment = SearchResultListFragment.this;
                    sq8.i("web_search_next_visit", searchResultListFragment.P, searchResultListFragment.f0);
                }
            }
            if (str != null && (path = Uri.parse(str).getPath()) != null && str.contains("&pbj=1")) {
                String replace = str.replace("&pbj=1", "");
                if (path.startsWith("/watch")) {
                    if (SearchResultListFragment.this.getContext() != null) {
                        NavigationManager.X0(SearchResultListFragment.this.getContext(), replace, "search", false, null, null, true);
                    }
                } else if (path.startsWith("/playlist")) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/list/youtube/playlist").appendQueryParameter("url", replace).build());
                    SearchResultListFragment.this.g0(webView.getContext(), null, intent);
                }
            }
            ProductionEnv.d("loadResource_", str);
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!SearchResultListFragment.this.v0) {
                if (SearchResultListFragment.this.Z) {
                    sq8.i("web_search_fail", SearchResultListFragment.this.P, str);
                } else {
                    sq8.i("web_search_success", SearchResultListFragment.this.P, str);
                }
            }
            if (Config.J3()) {
                webView.evaluateJavascript(SearchResultListFragment.this.p5(), null);
            }
        }

        @Override // o.v70, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            SearchResultListFragment.this.Z = false;
            if (!SearchResultListFragment.this.v0) {
                sq8.i("web_search_start", SearchResultListFragment.this.P, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            SearchResultListFragment.this.Z = true;
            if (SearchResultListFragment.this.isAdded()) {
                SearchResultListFragment.this.K5("about:blank");
                SearchResultListFragment.this.Q5(8);
                SearchResultListFragment.this.Z3(new Exception(webResourceError.toString()));
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (SearchResultListFragment.this.T5(webView, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnKeyListener {
        public final /* synthetic */ WebView a;

        public b(WebView webView) {
            this.a = webView;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                SearchResultListFragment.this.v0 = false;
                if (i == 4 && this.a.canGoBack()) {
                    this.a.goBack();
                    SearchResultListFragment.this.v0 = true;
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.l {
        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.top = jk1.b(GlobalConfig.getAppContext(), 4);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void s(SearchResultListFragment searchResultListFragment);
    }

    /* loaded from: classes4.dex */
    public class e {
        public final /* synthetic */ void b(String str) {
            if (FragmentKt.d(SearchResultListFragment.this) && SearchResultListFragment.this.getContext() != null && !fz8.a.b(SearchResultListFragment.this.getContext(), str, "search_web")) {
                SearchResultListFragment.this.K5(str);
            }
        }

        @JavascriptInterface
        public void onYoutubeLinkIntercepted(final String str) {
            o18.k(new Runnable() { // from class: o.nz6
                @Override // java.lang.Runnable
                public final void run() {
                    SearchResultListFragment.e.this.b(str);
                }
            });
        }

        public e() {
        }
    }

    public static boolean A5(String str) {
        return SearchConst$YoutubeContentType.YOUTUBE.getTypeName().equals(str);
    }

    public static /* synthetic */ Boolean H5(RxBus.d dVar) {
        boolean z;
        Object obj = dVar.d;
        if ((obj instanceof String) && TextUtils.equals((String) obj, PluginId.VIDEO_SEARCH_ENGINE.getName())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private void R5() {
        RxBus.d().c(1110).C(new pu2() { // from class: o.fz6
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean H5;
                H5 = SearchResultListFragment.H5((RxBus.d) obj);
                return H5;
            }
        }).g(A2()).g(RxBus.f).s0(new w3() { // from class: o.gz6
            @Override // o.w3
            public final void call(Object obj) {
                SearchResultListFragment.this.I5((RxBus.d) obj);
            }
        }, new w3() { // from class: o.hz6
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
            }
        });
    }

    public static String r5(String str) {
        if (TextUtils.isEmpty(str)) {
            return C0;
        }
        return str;
    }

    public static String u5(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toUri(1);
    }

    public static boolean y5(String str) {
        return SearchConst$YoutubeContentType.CHANNEL.getTypeName().equals(str);
    }

    public static boolean z5(String str) {
        return SearchConst$YoutubeContentType.PLAYLIST.getTypeName().equals(str);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void A3(Throwable th) {
    }

    public final /* synthetic */ Pair B5(SearchResult searchResult) {
        L5(searchResult);
        return new Pair(searchResult, j5(searchResult));
    }

    public final /* synthetic */ void C5(Pair pair) {
        List list = (List) pair.second;
        SearchResult searchResult = (SearchResult) pair.first;
        boolean v5 = v5();
        this.R = searchResult.getNextOffset();
        this.U = true;
        Q5(8);
        X3(list, l5(list, searchResult), v5, 1);
    }

    public final /* synthetic */ void D5(Throwable th) {
        try {
            ProductionEnv.printStacktrace(th);
            Z3(th);
            this.U = true;
            if ((th instanceof SearchException) && ((SearchException) th).getError() != SearchError.NETWORK_ERROR && GlobalConfig.shouldCheckPluginUpdateWhenError()) {
                RxBus.d().h(1107, PluginId.VIDEO_SEARCH_ENGINE.getName(), Boolean.FALSE);
            }
        } catch (Throwable th2) {
            ProductionEnv.logException("RxOnError", th2);
        }
    }

    public final /* synthetic */ void E5() {
        this.U = true;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_search_result;
    }

    public final /* synthetic */ void F5(RxBus.d dVar) {
        c4(false);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        if (!w5()) {
            t5(view);
        }
        p4(false);
        h5(view, w3(), o3());
    }

    public final /* synthetic */ void I5(RxBus.d dVar) {
        if (N3()) {
            c4(false);
        }
    }

    public void K5(String str) {
        if (this.W == null) {
            return;
        }
        lz8.f().k(this.W, str);
    }

    public void L5(SearchResult searchResult) {
    }

    public final void M5() {
        RxBus.d().c(1050).g(RxBus.f).g(B2(FragmentEvent.DESTROY)).s0(new w3() { // from class: o.lz6
            @Override // o.w3
            public final void call(Object obj) {
                SearchResultListFragment.this.F5((RxBus.d) obj);
            }
        }, new w3() { // from class: o.mz6
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
            }
        });
    }

    public final void N5(SearchResult.Entity entity) {
        if (entity.getUnknownCard() == null) {
            return;
        }
        String str = entity.getUnknownCard().itemType;
        String str2 = entity.getUnknownCard().errorJson;
        sq8 sq8Var = this.V;
        String str3 = this.P;
        SearchError searchError = SearchError.LOGGER;
        sq8Var.f(str3, searchError, "found unknown item_type: " + str, null, q5(this.S), this.z0.getName(), str2);
    }

    public void O5() {
        this.R = null;
    }

    public void P5(boolean z) {
        this.U = z;
    }

    public void Q5(int i) {
        WebView webView = this.W;
        if (webView != null) {
            webView.setVisibility(i);
        }
        ViewGroup viewGroup = this.X;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
    }

    public final void S5(WebView webView, long j) {
        BaseWebViewFragment.P2(getContext());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.addJavascriptInterface(new e(), "Android");
        webView.setWebChromeClient(new BaseWebChromeClient());
        webView.setWebViewClient(new a());
        webView.setOnKeyListener(new b(webView));
    }

    public boolean T5(WebView webView, String str) {
        return lz8.f().m(webView, str);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        if (w3() != null) {
            this.B0 = new c();
            w3().addItemDecoration(this.B0);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        this.R = null;
        onLoadMore();
    }

    public void h5(View view, RecyclerView recyclerView, gu4 gu4Var) {
        wf3 wf3Var = this.N;
        if (wf3Var != null) {
            wf3Var.c(view, recyclerView, gu4Var);
        }
    }

    public abstract Card i5(SearchResult.Entity entity);

    public final List j5(SearchResult searchResult) {
        if (searchResult != null) {
            if (searchResult.getEntities() == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList(searchResult.getEntities().size());
            for (SearchResult.Entity entity : searchResult.getEntities()) {
                if (entity.isUnknownCard()) {
                    N5(entity);
                } else {
                    try {
                        arrayList.add(i5(entity));
                    } catch (Throwable th) {
                        ProductionEnv.throwExceptForDebugging(th);
                    }
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("searchResult is null");
    }

    public void k5() {
        qr7 qr7Var = this.T;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.T.unsubscribe();
        }
        this.T = null;
    }

    public boolean l5(List list, SearchResult searchResult) {
        return !TextUtils.isEmpty(this.R);
    }

    @Override // o.db3
    public String m() {
        return this.O;
    }

    public rx.c m5() {
        return th3.a.c(this.z0, q5(this.S), this.P, null, this.R, null, C0, o5());
    }

    public boolean n2() {
        return false;
    }

    public int n5(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 9) {
            if (i != 10) {
                if (i != 2033) {
                    if (i != 2034) {
                        if (i != 2039) {
                            switch (i) {
                                case AD_PUBLISHER_MISMATCH_VALUE:
                                    return R.layout.item_search_movie;
                                case AD_INTERNAL_INTEGRATION_ERROR_VALUE:
                                    return R.layout.network_state_item;
                                case CONFIG_NOT_FOUND_ERROR_VALUE:
                                    return R.layout.card_search_title;
                                case 30004:
                                    return R.layout.layout_search_condition;
                                default:
                                    return ax0.a(i);
                            }
                        }
                        return R.layout.card_search_playlist_hero;
                    }
                    return R.layout.card_search_channel_new;
                }
                return R.layout.card_search_hero;
            }
            return R.layout.card_search_playlist_new;
        }
        return R.layout.card_search_video;
    }

    public String o5() {
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((d) fb1.a(context)).s(this);
        this.V = new sq8(context);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O = arguments.getString("url");
            this.P = arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
            this.Q = arguments.getString("query_from");
            this.S = arguments.getString("phoenix.intent.extra.CONTENT_TYPE");
            C0 = r5(arguments.getString("phoenix.intent.extra.SEARCH_FROM"));
            this.Y = BaseMoWebFragment.c1.b(Config.u2(), "search_query=$" + this.P + "&from=$" + C0 + "&ytb=${true}");
        }
        this.N = s5();
        R5();
        M5();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        k5();
        super.onDestroy();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.A0.a(w3());
        this.U = false;
        if (w3() != null) {
            w3().setAdapter(null);
        }
        WebView webView = this.W;
        if (webView != null) {
            webView.removeJavascriptInterface("Android");
        }
        super.onDestroyView();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        if (!this.x0) {
            return;
        }
        d4();
        this.U = false;
        this.T = m5().x0(q18.c).g(B2(FragmentEvent.DESTROY)).S(new pu2() { // from class: o.iz6
            @Override // o.pu2
            public final Object call(Object obj) {
                Pair B5;
                B5 = SearchResultListFragment.this.B5((SearchResult) obj);
                return B5;
            }
        }).W(yh.c()).s0(new w3() { // from class: o.jz6
            @Override // o.w3
            public final void call(Object obj) {
                SearchResultListFragment.this.C5((Pair) obj);
            }
        }, new w3() { // from class: o.kz6
            @Override // o.w3
            public final void call(Object obj) {
                SearchResultListFragment.this.D5((Throwable) obj);
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.w0 = true;
        if (o3() != null) {
            this.A0.c(w3(), o3());
        }
        WebView webView = this.W;
        if (webView != null) {
            webView.addJavascriptInterface(new e(), "Android");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        q18.a.post(new Runnable() { // from class: o.ez6
            @Override // java.lang.Runnable
            public final void run() {
                SearchResultListFragment.this.E5();
            }
        });
    }

    public final String p5() {
        return "document.addEventListener(\"click\",function(t){const n=t.target.closest(\"a\");if(!n)return;const e=n.getAttribute(\"href\");if(e&&function(t){try{const n=new URL(t,location.origin);return\"/watch\"===n.pathname&&n.searchParams.has(\"v\")||\"/playlist\"===n.pathname&&n.searchParams.has(\"list\")}catch(t){return!1}}(e)){t.stopPropagation(),t.preventDefault();const n=new URL(e,location.origin).toString();window.Android&&\"function\"==typeof window.Android.onYoutubeLinkIntercepted&&window.Android.onYoutubeLinkIntercepted(n)}},!0);";
    }

    public final String q5(String str) {
        if (z5(str)) {
            return "playlists";
        }
        if (y5(str)) {
            return "channels";
        }
        if (A5(str)) {
            return "videos";
        }
        return "all";
    }

    public wf3 s5() {
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.x0 = z;
        if (z && this.w0 && !x5() && this.U) {
            D4();
            onLoadMore();
        }
    }

    public void t5(View view) {
        this.X = (ViewGroup) view.findViewById(R.id.webview_container);
        long currentTimeMillis = System.currentTimeMillis();
        if (this.X != null) {
            this.W = com.snaptube.premium.web.a.a(getActivity(), this.X, NoCrashWebView.class);
        }
        WebView webView = this.W;
        if (webView != null) {
            S5(webView, currentTimeMillis);
        }
    }

    public boolean v5() {
        return ru0.c(this.w.t());
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean w4() {
        if (super.w4() && !O3() && this.U) {
            return true;
        }
        return false;
    }

    public abstract boolean w5();

    public final boolean x5() {
        qr7 qr7Var = this.T;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            return true;
        }
        return false;
    }
}
