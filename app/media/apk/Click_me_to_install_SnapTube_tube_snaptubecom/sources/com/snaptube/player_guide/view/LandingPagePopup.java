package com.snaptube.player_guide.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.view.LandingPagePopup;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.premium.views.VideoEnabledWebView;
import com.snaptube.premium.webview.c;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import o.ci6;
import o.cr3;
import o.ef5;
import o.nf1;
import o.sr8;
import o.uj;
import o.wb7;
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001;\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001@B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00106\u001a\n 4*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001eR\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/snaptube/player_guide/view/LandingPagePopup;", "Lcom/snaptube/premium/views/PopupFragment;", "Lo/ef5;", "", "url", "<init>", "(Ljava/lang/String;)V", "", "visible", "Lo/dd8;", "b3", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "M2", "()Z", "onBackPressed", "onResume", "()V", "onDestroy", "q", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lcom/snaptube/premium/views/VideoEnabledWebView;", CampaignEx.JSON_KEY_AD_R, "Lcom/snaptube/premium/views/VideoEnabledWebView;", "mWebView", "Landroid/widget/ProgressBar;", "s", "Landroid/widget/ProgressBar;", "mProgressBar", "Lo/sr8;", "t", "Lo/sr8;", "mVideoWebViewHelper", "u", "Landroid/view/View;", "mLayNoNetTips", "Lcom/snaptube/premium/webview/c;", "v", "Lcom/snaptube/premium/webview/c;", "mPlugin", "kotlin.jvm.PlatformType", "w", "loadUrl", "Landroid/os/Handler;", SnapAdConstants.KEY_X, "Landroid/os/Handler;", "handler", "com/snaptube/player_guide/view/LandingPagePopup$b", SnapAdConstants.KEY_Y, "Lcom/snaptube/player_guide/view/LandingPagePopup$b;", "mWebViewDelegate", "z", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class LandingPagePopup extends PopupFragment implements ef5 {
    public static final a z = new a(null);
    public final String q;
    public VideoEnabledWebView r;
    public ProgressBar s;
    public sr8 t;
    public View u;
    public c v;
    public final String w;
    public final Handler x;
    public final b y;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentActivity fragmentActivity, String str) {
            cr3.f(fragmentActivity, "activity");
            cr3.f(str, "url");
            new LandingPagePopup(str).show(fragmentActivity.getSupportFragmentManager().beginTransaction(), "landingPagePopUp");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends wb7 {
        public b() {
        }

        public static final void c(LandingPagePopup landingPagePopup) {
            cr3.f(landingPagePopup, "this$0");
            ProgressBar progressBar = landingPagePopup.s;
            if (progressBar == null) {
                cr3.w("mProgressBar");
                progressBar = null;
            }
            progressBar.setVisibility(8);
        }

        public static final void d(LandingPagePopup landingPagePopup) {
            cr3.f(landingPagePopup, "this$0");
            ProgressBar progressBar = landingPagePopup.s;
            if (progressBar == null) {
                cr3.w("mProgressBar");
                progressBar = null;
            }
            progressBar.setVisibility(8);
        }

        @Override // o.wb7, o.sr8.b
        public void e(WebView webView, String str) {
            super.e(webView, str);
            ProgressBar progressBar = LandingPagePopup.this.s;
            if (progressBar == null) {
                cr3.w("mProgressBar");
                progressBar = null;
            }
            final LandingPagePopup landingPagePopup = LandingPagePopup.this;
            progressBar.postDelayed(new Runnable() { // from class: o.fz3
                @Override // java.lang.Runnable
                public final void run() {
                    LandingPagePopup.b.c(LandingPagePopup.this);
                }
            }, 300L);
            c cVar = LandingPagePopup.this.v;
            if (cVar != null) {
                cVar.e(webView, str);
            }
        }

        @Override // o.wb7, o.sr8.b
        public void i(WebView webView, String str) {
            super.i(webView, str);
            c cVar = LandingPagePopup.this.v;
            if (cVar != null) {
                cVar.i(webView, str);
            }
        }

        @Override // o.wb7, o.sr8.b
        public void j(WebView webView, String str) {
            super.j(webView, str);
            ProgressBar progressBar = LandingPagePopup.this.s;
            if (progressBar == null) {
                cr3.w("mProgressBar");
                progressBar = null;
            }
            progressBar.setVisibility(0);
        }

        @Override // o.wb7, o.sr8.b
        public void s(WebView webView, int i, String str, String str2) {
            LandingPagePopup.this.b3(true);
            VideoEnabledWebView videoEnabledWebView = LandingPagePopup.this.r;
            if (videoEnabledWebView == null) {
                cr3.w("mWebView");
                videoEnabledWebView = null;
            }
            videoEnabledWebView.setVisibility(8);
            super.s(webView, i, str, str2);
        }

        @Override // o.wb7, o.sr8.b
        public void u(WebView webView, int i) {
            super.u(webView, i);
            if (i > 60) {
                ProgressBar progressBar = LandingPagePopup.this.s;
                if (progressBar == null) {
                    cr3.w("mProgressBar");
                    progressBar = null;
                }
                final LandingPagePopup landingPagePopup = LandingPagePopup.this;
                progressBar.postDelayed(new Runnable() { // from class: o.gz3
                    @Override // java.lang.Runnable
                    public final void run() {
                        LandingPagePopup.b.d(LandingPagePopup.this);
                    }
                }, 300L);
            }
        }
    }

    public LandingPagePopup(String str) {
        cr3.f(str, "url");
        this.q = str;
        this.w = ci6.c(str);
        this.x = new Handler();
        this.y = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b3(boolean z2) {
        View view;
        View view2 = null;
        if (z2) {
            View view3 = this.u;
            if (view3 == null) {
                cr3.w("mLayNoNetTips");
                view = null;
            } else {
                view = view3;
            }
            uj.c(view, 0L, 0.0f, 3, null);
            return;
        }
        View view4 = this.u;
        if (view4 == null) {
            cr3.w("mLayNoNetTips");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
    }

    public static final void c3(LandingPagePopup landingPagePopup, View view) {
        cr3.f(landingPagePopup, "this$0");
        VideoEnabledWebView videoEnabledWebView = landingPagePopup.r;
        if (videoEnabledWebView == null) {
            cr3.w("mWebView");
            videoEnabledWebView = null;
        }
        videoEnabledWebView.loadUrl(landingPagePopup.w);
        landingPagePopup.b3(false);
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Context context = getContext();
        if (context != null) {
            c cVar = new c(this.x, PhoenixApplication.B().b().s());
            this.v = cVar;
            VideoEnabledWebView videoEnabledWebView = this.r;
            if (videoEnabledWebView == null) {
                cr3.w("mWebView");
                videoEnabledWebView = null;
            }
            cVar.z(context, videoEnabledWebView);
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        Q2().t();
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_landing_page, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.loading_progress);
        cr3.e(findViewById, "view.findViewById(R.id.loading_progress)");
        this.s = (ProgressBar) findViewById;
        View findViewById2 = inflate.findViewById(R.id.tab_no_network_tips_view);
        cr3.e(findViewById2, "view.findViewById(R.id.tab_no_network_tips_view)");
        this.u = findViewById2;
        long currentTimeMillis = System.currentTimeMillis();
        WebView a2 = com.snaptube.premium.web.a.a(getActivity(), (FrameLayout) inflate.findViewById(R.id.webview_container), VideoEnabledWebView.class);
        cr3.c(a2);
        VideoEnabledWebView videoEnabledWebView = (VideoEnabledWebView) a2;
        this.r = videoEnabledWebView;
        VideoEnabledWebView videoEnabledWebView2 = null;
        if (videoEnabledWebView == null) {
            cr3.w("mWebView");
            videoEnabledWebView = null;
        }
        videoEnabledWebView.loadUrl(this.w);
        View view = this.u;
        if (view == null) {
            cr3.w("mLayNoNetTips");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: o.ez3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LandingPagePopup.c3(LandingPagePopup.this, view2);
            }
        });
        T2(false);
        b bVar = this.y;
        VideoEnabledWebView videoEnabledWebView3 = this.r;
        if (videoEnabledWebView3 == null) {
            cr3.w("mWebView");
        } else {
            videoEnabledWebView2 = videoEnabledWebView3;
        }
        this.t = new sr8(bVar, videoEnabledWebView2, currentTimeMillis);
        cr3.e(inflate, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return inflate;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RxBus.d().f(1067);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RxBus.d().f(1066);
    }
}
