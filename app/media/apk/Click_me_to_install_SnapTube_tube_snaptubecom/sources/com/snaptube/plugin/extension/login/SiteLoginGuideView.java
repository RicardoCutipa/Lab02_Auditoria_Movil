package com.snaptube.plugin.extension.login;

import android.content.Context;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView;
import com.snaptube.premium.R;
import com.snaptube.premium.web.RoundCornerWebView;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c09;
import o.cr3;
import o.dd8;
import o.id7;
import o.jd7;
import o.lz8;
import o.nf1;
import o.nh7;
import o.o54;
import o.ph7;
import o.pn2;
import o.tu2;
import o.v70;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u0019\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u0014J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u0014R\u0014\u0010+\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010*R\u0018\u0010=\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010*R\u0016\u0010@\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010?¨\u0006B"}, d2 = {"Lcom/snaptube/plugin/extension/login/SiteLoginGuideView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/snaptube/premium/web/RoundCornerWebView;", "webView", "Lo/dd8;", "setupWebView", "(Lcom/snaptube/premium/web/RoundCornerWebView;)V", "", "siteKey", "Lkotlin/Function0;", "loginSuccessCallback", TtmlNode.TAG_P, "(Ljava/lang/String;Lo/tu2;)V", "j", "()V", "Landroid/view/View;", "child", "onViewRemoved", "(Landroid/view/View;)V", "onDetachedFromWindow", "loginUrl", "l", "(Ljava/lang/String;)V", "q", o.a, CampaignEx.JSON_KEY_AD_K, "url", "s", "Landroid/webkit/WebResourceRequest;", AdActivity.REQUEST_KEY_EXTRA, "", "m", "(Landroid/webkit/WebResourceRequest;)Z", "n", CampaignEx.JSON_KEY_AD_R, "a", "Ljava/lang/String;", "TAG", "b", "POS_PREFIX", "Lo/jd7;", c.a, "Lo/jd7;", "binding", "d", "Lcom/snaptube/premium/web/RoundCornerWebView;", "e", "Lo/tu2;", "Lo/nh7;", f.c, "Lo/nh7;", "socialSite", "g", "lastLoadUrl", h.a, "errorMsg", "i", "Z", "hasError", "isUserCheck", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSiteLoginGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteLoginGuideView.kt\ncom/snaptube/plugin/extension/login/SiteLoginGuideView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
/* loaded from: classes3.dex */
public final class SiteLoginGuideView extends FrameLayout {
    public final String a;
    public final String b;
    public jd7 c;
    public RoundCornerWebView d;
    public tu2 e;
    public nh7 f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;

    /* loaded from: classes3.dex */
    public static final class a implements ChooseFormatLoadingView.b {
        public a() {
        }

        @Override // com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView.b
        public void a(o54.b bVar) {
            RoundCornerWebView roundCornerWebView = SiteLoginGuideView.this.d;
            if (roundCornerWebView != null) {
                roundCornerWebView.reload();
            }
            SiteLoginGuideView.this.q();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends v70 {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!SiteLoginGuideView.this.i) {
                ChooseFormatLoadingView chooseFormatLoadingView = SiteLoginGuideView.this.c.b;
                cr3.e(chooseFormatLoadingView, "binding.lvLoading");
                ChooseFormatLoadingView.f(chooseFormatLoadingView, false, 1, null);
            }
            SiteLoginGuideView.this.s(str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            String str;
            int errorCode;
            CharSequence description;
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(webResourceError, "error");
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            SiteLoginGuideView siteLoginGuideView = SiteLoginGuideView.this;
            if (Build.VERSION.SDK_INT >= 23) {
                errorCode = webResourceError.getErrorCode();
                description = webResourceError.getDescription();
                str = "web error: " + errorCode + ", " + ((Object) description);
            } else {
                str = "web error";
            }
            siteLoginGuideView.h = str;
            SiteLoginGuideView.this.i = true;
            if (SiteLoginGuideView.this.m(webResourceRequest)) {
                SiteLoginGuideView.this.n();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            String str;
            Integer num;
            SiteLoginGuideView siteLoginGuideView = SiteLoginGuideView.this;
            if (Build.VERSION.SDK_INT >= 23) {
                String str2 = null;
                if (webResourceResponse != null) {
                    num = Integer.valueOf(webResourceResponse.getStatusCode());
                } else {
                    num = null;
                }
                if (webResourceResponse != null) {
                    str2 = webResourceResponse.getReasonPhrase();
                }
                str = "web http error: " + num + ", " + str2;
            } else {
                str = "web http error";
            }
            siteLoginGuideView.h = str;
            SiteLoginGuideView.this.i = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sslErrorHandler, "handler");
            cr3.f(sslError, "error");
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(str, "url");
            SiteLoginGuideView.this.s(str);
            if (lz8.f().m(webView, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SiteLoginGuideView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    private final void setupWebView(RoundCornerWebView roundCornerWebView) {
        roundCornerWebView.setTopRadius(pn2.a(16.0f));
        roundCornerWebView.getSettings().setJavaScriptEnabled(true);
        roundCornerWebView.getSettings().setDomStorageEnabled(true);
        roundCornerWebView.getSettings().setDatabaseEnabled(true);
        roundCornerWebView.setWebViewClient(new b());
    }

    public final void j() {
        setVisibility(8);
    }

    public final void k() {
        RoundCornerWebView roundCornerWebView = this.c.c;
        cr3.e(roundCornerWebView, "it");
        setupWebView(roundCornerWebView);
        Context context = getContext();
        if (context != null) {
            cr3.e(context, "context");
            c09.a(context, roundCornerWebView);
        }
        this.d = roundCornerWebView;
    }

    public final void l(String str) {
        if (this.d == null) {
            return;
        }
        if (!TextUtils.equals(str, "about:blank")) {
            this.g = str;
        }
        lz8.f().k(this.d, str);
        this.i = false;
        this.c.b.bringToFront();
        q();
    }

    public final boolean m(WebResourceRequest webResourceRequest) {
        if (!webResourceRequest.isForMainFrame() || webResourceRequest.getUrl() == null) {
            return false;
        }
        return true;
    }

    public final void n() {
        this.c.b.k();
    }

    public final void o() {
        this.c.b.setBackgroundResource(R.drawable.shape_corner_top_16dp_bg);
        this.c.b.setOnRetryClickListener(new a());
        this.c.b.setTimeoutCallback(new tu2() { // from class: com.snaptube.plugin.extension.login.SiteLoginGuideView$setupTipsView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m117invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m117invoke() {
                SiteLoginGuideView.this.h = "loading timeout";
                SiteLoginGuideView.this.n();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        r();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        this.c.c.destroy();
        super.onViewRemoved(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r8.g() == true) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(java.lang.String r8, o.tu2 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "siteKey"
            o.cr3.f(r8, r0)
            o.nh7$a r0 = o.nh7.g
            o.nh7 r8 = r0.b(r8)
            r7.f = r8
            r0 = 0
            if (r8 == 0) goto L18
            boolean r8 = r8.g()
            r1 = 1
            if (r8 != r1) goto L18
            goto L19
        L18:
            r1 = 0
        L19:
            r7.j = r1
            o.nh7 r8 = r7.f
            if (r8 == 0) goto L4c
            r7.setVisibility(r0)
            r0 = 0
            r7.setAlpha(r0)
            android.view.ViewPropertyAnimator r0 = r7.animate()
            r1 = 300(0x12c, double:1.48E-321)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha(r1)
            r7.e = r9
            boolean r9 = r8.g()
            if (r9 != 0) goto L45
            java.lang.String r8 = r8.c()
            r7.l(r8)
            goto L4c
        L45:
            java.lang.String r8 = r8.a()
            r7.l(r8)
        L4c:
            o.ph7 r0 = o.ph7.a
            o.nh7 r8 = r7.f
            r9 = 0
            if (r8 == 0) goto L59
            java.lang.String r8 = r8.d()
            r2 = r8
            goto L5a
        L59:
            r2 = r9
        L5a:
            java.lang.String r8 = r7.b
            o.nh7 r1 = r7.f
            if (r1 == 0) goto L64
            java.lang.String r9 = r1.d()
        L64:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            r1.append(r9)
            java.lang.String r3 = r1.toString()
            r5 = 8
            r6 = 0
            java.lang.String r1 = "login_page_show"
            r4 = 0
            o.ph7.d(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.login.SiteLoginGuideView.p(java.lang.String, o.tu2):void");
    }

    public final void q() {
        ChooseFormatLoadingView chooseFormatLoadingView = this.c.b;
        cr3.e(chooseFormatLoadingView, "binding.lvLoading");
        ChooseFormatLoadingView.j(chooseFormatLoadingView, false, 1, null);
        ChooseFormatLoadingView chooseFormatLoadingView2 = this.c.b;
        String string = getContext().getString(R.string.preparing_to_log_in);
        cr3.e(string, "context.getString(com.wa…ring.preparing_to_log_in)");
        chooseFormatLoadingView2.setLoadingText(string);
    }

    public final void r() {
        String str;
        String str2;
        String str3;
        nh7 nh7Var = this.f;
        boolean z = false;
        if (nh7Var != null && nh7Var.g()) {
            z = true;
        }
        if (z) {
            str = "login_success";
        } else {
            str = "login_fail";
        }
        String str4 = null;
        if (z) {
            str2 = null;
        } else {
            String str5 = this.h;
            if (str5 != null && str5.length() != 0) {
                str2 = this.h;
            } else {
                str2 = "user cancel";
            }
        }
        ph7 ph7Var = ph7.a;
        nh7 nh7Var2 = this.f;
        if (nh7Var2 != null) {
            str3 = nh7Var2.d();
        } else {
            str3 = null;
        }
        String str6 = this.b;
        nh7 nh7Var3 = this.f;
        if (nh7Var3 != null) {
            str4 = nh7Var3.d();
        }
        ph7Var.c(str, str3, str6 + str4, str2);
    }

    public final void s(String str) {
        tu2 tu2Var;
        nh7 nh7Var = this.f;
        if (nh7Var != null && nh7Var.g() && !this.j) {
            id7 id7Var = id7.a;
            nh7 nh7Var2 = this.f;
            if (str == null) {
                str = "";
            }
            if (id7Var.f(nh7Var2, str) && (tu2Var = this.e) != null) {
                tu2Var.invoke();
            }
        }
    }

    public /* synthetic */ SiteLoginGuideView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SiteLoginGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = "SiteLoginGuideView";
        this.b = "download_";
        jd7 b2 = jd7.b(LayoutInflater.from(context), this, true);
        cr3.e(b2, "inflate(LayoutInflater.from(context), this, true)");
        this.c = b2;
        k();
        o();
    }
}
