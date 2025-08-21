package com.snaptube.premium.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.snaptube.base.BaseFragment;
import com.snaptube.premium.LogWebChromeClient;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.BaseWebViewFragment;
import com.snaptube.premium.web.NoCrashWebView;
import o.c09;
import o.ef5;
import o.lz8;
import o.uj;
import o.v70;
/* loaded from: classes4.dex */
public class BaseWebViewFragment extends BaseFragment implements ef5 {
    public Context f;
    public WebView g;
    public ProgressBar h;
    public View i;
    public FrameLayout j;
    public String k;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(BaseWebViewFragment.this.k)) {
                BaseWebViewFragment baseWebViewFragment = BaseWebViewFragment.this;
                baseWebViewFragment.W2(baseWebViewFragment.k);
            }
            BaseWebViewFragment.this.c3(false);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends v70 {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!TextUtils.equals(str, "about:blank")) {
                BaseWebViewFragment.this.b3(false);
                BaseWebViewFragment.this.Z2();
            }
        }

        @Override // o.v70, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (!TextUtils.equals(str, "about:blank")) {
                BaseWebViewFragment.this.b3(true);
                BaseWebViewFragment.this.a3();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (BaseWebViewFragment.this.X2(webResourceRequest)) {
                BaseWebViewFragment.this.W2("about:blank");
                BaseWebViewFragment.this.Y2();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (BaseWebViewFragment.this.n(webView, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public static void P2(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X2(WebResourceRequest webResourceRequest) {
        if (!isAdded()) {
            return false;
        }
        if (webResourceRequest != null) {
            if (!webResourceRequest.isForMainFrame()) {
                return false;
            }
            Uri url = webResourceRequest.getUrl();
            if (url != null && !TextUtils.equals(url.toString(), this.k)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3(boolean z) {
        int i;
        ProgressBar progressBar = this.h;
        if (progressBar == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        progressBar.setVisibility(i);
    }

    private void f3(WebView webView, long j) {
        P2(getContext());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.setWebViewClient(new b());
        webView.setWebChromeClient(new LogWebChromeClient(j, webView.getClass().getSimpleName()) { // from class: com.snaptube.premium.fragment.BaseWebViewFragment.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
                BaseWebViewFragment.this.u(webView2, i);
            }
        });
    }

    public WebView Q2() {
        return this.g;
    }

    public int R2() {
        return R.layout.webview;
    }

    public Class S2() {
        return NoCrashWebView.class;
    }

    public void T2() {
    }

    public final /* synthetic */ void U2() {
        WebView webView = this.g;
        if (webView != null) {
            webView.stopLoading();
            this.g.setWebChromeClient(null);
            ViewGroup viewGroup = (ViewGroup) this.g.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.g);
            }
            this.g.removeAllViews();
            this.g.destroy();
            this.g = null;
            this.i = null;
            this.h = null;
            this.j = null;
        }
    }

    public void V2(Uri uri) {
        if (uri != null) {
            W2(uri.toString());
        }
    }

    public void W2(String str) {
        if (this.g == null) {
            return;
        }
        if (!TextUtils.equals(str, "about:blank")) {
            this.k = str;
        }
        lz8.f().k(this.g, str);
    }

    public void Y2() {
        b3(false);
        c3(true);
        T2();
    }

    public void Z2() {
    }

    public void a3() {
    }

    public void c3(boolean z) {
        if (z) {
            d3(false);
            View view = this.i;
            if (view != null) {
                uj.a(view);
                return;
            }
            return;
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        d3(true);
    }

    public final void d3(boolean z) {
        int i;
        WebView webView = this.g;
        if (webView == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        webView.setVisibility(i);
    }

    public final void e3(View view) {
        View findViewById = view.findViewById(R.id.list_no_network_tips_view);
        this.i = findViewById;
        findViewById.setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        return this.f;
    }

    public boolean n(WebView webView, String str) {
        return lz8.f().m(webView, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f = activity.getApplicationContext();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        WebView webView = this.g;
        if (webView != null && webView.canGoBack()) {
            this.g.goBack();
            return true;
        }
        return false;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R2(), viewGroup, false);
        this.h = (ProgressBar) inflate.findViewById(R.id.progress);
        long currentTimeMillis = System.currentTimeMillis();
        this.j = (FrameLayout) inflate.findViewById(R.id.webview_container);
        WebView a2 = com.snaptube.premium.web.a.a(getActivity(), this.j, S2());
        this.g = a2;
        if (a2 != null) {
            f3(a2, currentTimeMillis);
            c09.a(this.f, this.g);
        }
        e3(inflate);
        return inflate;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        PhoenixApplication.L().post(new Runnable() { // from class: o.w70
            @Override // java.lang.Runnable
            public final void run() {
                BaseWebViewFragment.this.U2();
            }
        });
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        WebView webView = this.g;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        WebView webView = this.g;
        if (webView != null) {
            webView.onResume();
        }
    }

    public void u(WebView webView, int i) {
        if (this.h == null) {
            return;
        }
        b3(true);
        this.h.bringToFront();
        if (i >= 100) {
            b3(false);
        }
    }
}
