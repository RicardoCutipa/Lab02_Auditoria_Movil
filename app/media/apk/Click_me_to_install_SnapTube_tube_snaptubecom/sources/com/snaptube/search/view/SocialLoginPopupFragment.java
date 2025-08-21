package com.snaptube.search.view;

import android.app.Activity;
import android.content.Context;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.premium.web.RoundCornerWebView;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.ByteArrayInputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c09;
import o.cr3;
import o.dd8;
import o.di6;
import o.g6;
import o.gk6;
import o.gl0;
import o.hk6;
import o.i14;
import o.ib8;
import o.id7;
import o.lz8;
import o.mt8;
import o.nf1;
import o.nh7;
import o.o54;
import o.ph7;
import o.pn2;
import o.qs2;
import o.tu2;
import o.tz6;
import o.v70;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 W2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010+\u001a\u00020*2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\u00042\u0006\u0010!\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001dH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b4\u0010\u0015J\u000f\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\u0003R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001d\u0010E\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00108\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00108\u001a\u0004\bG\u00100R\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00108\u001a\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010?R\u0016\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010V\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010Q¨\u0006Y"}, d2 = {"Lcom/snaptube/search/view/SocialLoginPopupFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Lo/dd8;", "p3", "v3", "q3", "Lcom/snaptube/premium/web/RoundCornerWebView;", "webView", "", "startTime", "w3", "(Lcom/snaptube/premium/web/RoundCornerWebView;J)V", "", "url", "k3", "(Ljava/lang/String;)V", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "z3", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "u3", "s3", "y3", "m3", "()Ljava/lang/String;", "Landroid/webkit/WebResourceRequest;", AdActivity.REQUEST_KEY_EXTRA, "", "t3", "(Landroid/webkit/WebResourceRequest;)Z", "Landroid/webkit/WebView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "n", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M2", "()Z", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", "H0", "onDestroyView", "Lo/qs2;", "q", "Lo/i14;", "l3", "()Lo/qs2;", "binding", CampaignEx.JSON_KEY_AD_R, "Lcom/snaptube/premium/web/RoundCornerWebView;", "s", "Ljava/lang/String;", "lastLoadUrl", "Lo/nh7;", "t", "o3", "()Lo/nh7;", "socialSite", "u", "r3", "isSiteLoginGuide", "Lo/tz6;", "v", "n3", "()Lo/tz6;", "searchSiteViewModel", "w", "errorMsg", SnapAdConstants.KEY_X, "Z", "hasError", SnapAdConstants.KEY_Y, "isUserCheck", "z", "relogin", "A", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSocialLoginPopupFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialLoginPopupFragment.kt\ncom/snaptube/search/view/SocialLoginPopupFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,350:1\n24#2:351\n84#3,6:352\n262#4,2:358\n262#4,2:360\n1#5:362\n*S KotlinDebug\n*F\n+ 1 SocialLoginPopupFragment.kt\ncom/snaptube/search/view/SocialLoginPopupFragment\n*L\n57#1:351\n67#1:352,6\n103#1:358,2\n104#1:360,2\n*E\n"})
/* loaded from: classes4.dex */
public class SocialLoginPopupFragment extends PopupFragment {
    public static final a A = new a(null);
    public RoundCornerWebView r;
    public String s;
    public String w;
    public boolean x;
    public boolean y;
    public volatile boolean z;
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final qs2 invoke() {
            Object invoke = qs2.class.getDeclaredMethod(com.snaptube.player_guide.c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (qs2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentSocialLoginBinding");
        }
    });
    public final i14 t = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$socialSite$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final nh7 invoke() {
            String string;
            Bundle arguments = SocialLoginPopupFragment.this.getArguments();
            if (arguments == null || (string = arguments.getString("search_site")) == null) {
                return null;
            }
            return nh7.g.b(string);
        }
    });
    public final i14 u = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$isSiteLoginGuide$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            Bundle arguments = SocialLoginPopupFragment.this.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("site_login_guide") : false);
        }
    });
    public final i14 v = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(tz6.class), new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
            cr3.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void c(a aVar, FragmentManager fragmentManager, Bundle bundle, boolean z, CommonPopupView.g gVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                gVar = null;
            }
            aVar.b(fragmentManager, bundle, z, gVar);
        }

        public final boolean a() {
            FragmentManager supportFragmentManager;
            Fragment findFragmentByTag;
            Activity d = g6.d();
            if (d != null) {
                if (!(d instanceof FragmentActivity)) {
                    d = null;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) d;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (findFragmentByTag = supportFragmentManager.findFragmentByTag("SocialLoginPopup")) != null) {
                    return findFragmentByTag.isVisible();
                }
            }
            return false;
        }

        public final void b(FragmentManager fragmentManager, Bundle bundle, boolean z, CommonPopupView.g gVar) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("SocialLoginPopup");
            if (findFragmentByTag != null && findFragmentByTag.isVisible()) {
                return;
            }
            if (findFragmentByTag != null) {
                fragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
            }
            SocialLoginPopupFragment socialLoginPopupFragment = new SocialLoginPopupFragment();
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            bundle2.putBoolean("args_re_login", z);
            socialLoginPopupFragment.setArguments(bundle2);
            socialLoginPopupFragment.U2(gVar);
            socialLoginPopupFragment.show(fragmentManager, "SocialLoginPopup");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ChooseFormatLoadingView.b {
        public b() {
        }

        @Override // com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView.b
        public void a(o54.b bVar) {
            RoundCornerWebView roundCornerWebView = SocialLoginPopupFragment.this.r;
            if (roundCornerWebView != null) {
                roundCornerWebView.reload();
            }
            SocialLoginPopupFragment.this.y3();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends v70 {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!SocialLoginPopupFragment.this.x) {
                ChooseFormatLoadingView chooseFormatLoadingView = SocialLoginPopupFragment.this.l3().c;
                cr3.e(chooseFormatLoadingView, "binding.lvLoading");
                ChooseFormatLoadingView.f(chooseFormatLoadingView, false, 1, null);
            }
            SocialLoginPopupFragment.this.k3(str);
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
            SocialLoginPopupFragment socialLoginPopupFragment = SocialLoginPopupFragment.this;
            if (Build.VERSION.SDK_INT >= 23) {
                errorCode = webResourceError.getErrorCode();
                description = webResourceError.getDescription();
                str = "web error: " + errorCode + ", " + ((Object) description);
            } else {
                str = "web error";
            }
            socialLoginPopupFragment.w = str;
            SocialLoginPopupFragment.this.x = true;
            if (SocialLoginPopupFragment.this.t3(webResourceRequest)) {
                SocialLoginPopupFragment.this.u3();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            String str;
            Integer num;
            SocialLoginPopupFragment socialLoginPopupFragment = SocialLoginPopupFragment.this;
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
            socialLoginPopupFragment.w = str;
            SocialLoginPopupFragment.this.x = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sslErrorHandler, "handler");
            cr3.f(sslError, "error");
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            String str;
            ByteArrayInputStream byteArrayInputStream;
            String string;
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
            if (webResourceRequest.isForMainFrame() && SocialLoginPopupFragment.this.z) {
                String uri = webResourceRequest.getUrl().toString();
                nh7 o3 = SocialLoginPopupFragment.this.o3();
                if (o3 != null) {
                    str = o3.c();
                } else {
                    str = null;
                }
                if (cr3.a(uri, str)) {
                    di6.a aVar = new di6.a();
                    Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                    cr3.e(requestHeaders, "request.requestHeaders");
                    for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            String key = entry.getKey();
                            cr3.e(key, "entry.key");
                            String value = entry.getValue();
                            cr3.e(value, "entry.value");
                            aVar.a(key, value);
                        }
                    }
                    aVar.a("sec-fetch-site", "none");
                    aVar.a("sec-fetch-mode", "navigate");
                    aVar.a("sec-fetch-user", "?1");
                    aVar.a("sec-fetch-dest", "document");
                    String uri2 = webResourceRequest.getUrl().toString();
                    cr3.e(uri2, "request.url.toString()");
                    di6.a s = aVar.s(uri2);
                    String method = webResourceRequest.getMethod();
                    cr3.e(method, "request.method");
                    try {
                        try {
                            gk6 execute = FirebasePerfOkHttpClient.execute(PhoenixApplication.B().E().a(s.j(method, null).b()));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Pair pair : execute.t()) {
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            String m = execute.m("content-encoding", "utf-8");
                            int f = execute.f();
                            String v = execute.v();
                            if (v.length() == 0) {
                                v = "OK";
                            }
                            String str2 = v;
                            hk6 a = execute.a();
                            if (a != null && (string = a.string()) != null) {
                                byte[] bytes = string.getBytes(gl0.b);
                                cr3.e(bytes, "getBytes(...)");
                                byteArrayInputStream = new ByteArrayInputStream(bytes);
                            } else {
                                byteArrayInputStream = null;
                            }
                            WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", m, f, str2, linkedHashMap, byteArrayInputStream);
                            SocialLoginPopupFragment.this.z = false;
                            return webResourceResponse;
                        } catch (Exception e) {
                            ProductionEnv.errorLog("SocialLoginPopup", e);
                            SocialLoginPopupFragment.this.z = false;
                        }
                    } catch (Throwable th) {
                        SocialLoginPopupFragment.this.z = false;
                        throw th;
                    }
                }
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(str, "url");
            SocialLoginPopupFragment.this.k3(str);
            if (SocialLoginPopupFragment.this.n(webView, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n(WebView webView, String str) {
        return lz8.f().m(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nh7 o3() {
        return (nh7) this.t.getValue();
    }

    private final void s3(String str) {
        if (this.r == null) {
            return;
        }
        if (!TextUtils.equals(str, "about:blank")) {
            this.s = str;
        }
        lz8.f().k(this.r, str);
        this.x = false;
        l3().c.bringToFront();
        y3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u3() {
        l3().c.k();
    }

    public static final boolean x3(SocialLoginPopupFragment socialLoginPopupFragment, View view, int i, KeyEvent keyEvent) {
        cr3.f(socialLoginPopupFragment, "this$0");
        if (keyEvent.getAction() == 0) {
            socialLoginPopupFragment.N2(DismissReason.BACK_PRESSED);
            return true;
        }
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        super.H0(dismissReason);
        z3(dismissReason);
        nh7 o3 = o3();
        if (o3 != null) {
            n3().y(o3, o3.g());
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, (int) (ib8.c(requireContext()) * 0.85f));
    }

    public final void k3(String str) {
        nh7 o3 = o3();
        if (o3 != null && o3.g() && !this.y) {
            id7 id7Var = id7.a;
            nh7 o32 = o3();
            if (str == null) {
                str = "";
            }
            if (id7Var.f(o32, str)) {
                N2(DismissReason.GUIDE);
            }
        }
    }

    public final qs2 l3() {
        return (qs2) this.q.getValue();
    }

    public final String m3() {
        if (r3()) {
            return "retry_";
        }
        return "search_";
    }

    public final tz6 n3() {
        return (tz6) this.v.getValue();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = l3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        RoundCornerWebView roundCornerWebView = this.r;
        if (roundCornerWebView != null) {
            roundCornerWebView.destroy();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003f, code lost:
        if (r9.g() == true) goto L5;
     */
    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(@org.jetbrains.annotations.NotNull android.view.View r8, @org.jetbrains.annotations.Nullable android.os.Bundle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            o.cr3.f(r8, r0)
            super.onViewCreated(r8, r9)
            com.snaptube.premium.views.CommonPopupView r1 = r7.Q2()
            java.lang.String r8 = "popupView"
            o.cr3.e(r1, r8)
            r5 = 1
            r6 = 0
            r2 = 0
            r3 = 1
            r4 = 1
            o.io7.f(r1, r2, r3, r4, r5, r6)
            r8 = 0
            r7.T2(r8)
            r7.p3()
            r7.q3()
            r7.v3()
            com.snaptube.premium.views.CommonPopupView r9 = r7.Q2()
            r9.setIsContentViewNeedBackground(r8)
            o.tz6 r9 = r7.n3()
            r9.t()
            o.nh7 r9 = r7.o3()
            if (r9 == 0) goto L42
            boolean r9 = r9.g()
            r0 = 1
            if (r9 != r0) goto L42
            goto L43
        L42:
            r0 = 0
        L43:
            r7.y = r0
            android.os.Bundle r9 = r7.getArguments()
            if (r9 == 0) goto L51
            java.lang.String r8 = "args_re_login"
            boolean r8 = r9.getBoolean(r8)
        L51:
            r7.z = r8
            o.nh7 r8 = r7.o3()
            if (r8 == 0) goto L73
            boolean r9 = r8.g()
            if (r9 == 0) goto L6c
            boolean r9 = r7.z
            if (r9 == 0) goto L64
            goto L6c
        L64:
            java.lang.String r8 = r8.a()
            r7.s3(r8)
            goto L73
        L6c:
            java.lang.String r8 = r8.c()
            r7.s3(r8)
        L73:
            o.ph7 r0 = o.ph7.a
            o.nh7 r8 = r7.o3()
            r9 = 0
            if (r8 == 0) goto L82
            java.lang.String r8 = r8.d()
            r2 = r8
            goto L83
        L82:
            r2 = r9
        L83:
            java.lang.String r8 = r7.m3()
            o.nh7 r1 = r7.o3()
            if (r1 == 0) goto L91
            java.lang.String r9 = r1.d()
        L91:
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
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.SocialLoginPopupFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void p3() {
        int i;
        int i2;
        View view = l3().e;
        cr3.e(view, "binding.topDragBar");
        int i3 = 8;
        if (!r3()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        TextView textView = l3().f;
        cr3.e(textView, "binding.tvTips");
        if (r3()) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        FrameLayout frameLayout = l3().g;
        if (r3()) {
            i2 = R.color.positive_bg;
        } else {
            i2 = R.color.transparent;
        }
        frameLayout.setBackgroundResource(i2);
    }

    public final void q3() {
        long currentTimeMillis = System.currentTimeMillis();
        RoundCornerWebView roundCornerWebView = l3().d;
        cr3.e(roundCornerWebView, "it");
        w3(roundCornerWebView, currentTimeMillis);
        Context context = getContext();
        if (context != null) {
            cr3.e(context, "context");
            c09.a(context, roundCornerWebView);
        }
        this.r = roundCornerWebView;
    }

    public final boolean r3() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final boolean t3(WebResourceRequest webResourceRequest) {
        if (!isAdded() || !webResourceRequest.isForMainFrame() || webResourceRequest.getUrl() == null) {
            return false;
        }
        return true;
    }

    public final void v3() {
        l3().c.setBackgroundResource(R.drawable.shape_corner_top_16dp_bg);
        l3().c.setOnRetryClickListener(new b());
        l3().c.setTimeoutCallback(new tu2() { // from class: com.snaptube.search.view.SocialLoginPopupFragment$setupTipsView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m208invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m208invoke() {
                SocialLoginPopupFragment.this.w = "loading timeout";
                SocialLoginPopupFragment.this.u3();
            }
        });
    }

    public final void w3(RoundCornerWebView roundCornerWebView, long j) {
        roundCornerWebView.setTopRadius(pn2.a(16.0f));
        roundCornerWebView.getSettings().setJavaScriptEnabled(true);
        roundCornerWebView.getSettings().setDomStorageEnabled(true);
        roundCornerWebView.getSettings().setDatabaseEnabled(true);
        roundCornerWebView.setWebViewClient(new c());
        roundCornerWebView.setOnKeyListener(new View.OnKeyListener() { // from class: o.hh7
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                boolean x3;
                x3 = SocialLoginPopupFragment.x3(SocialLoginPopupFragment.this, view, i, keyEvent);
                return x3;
            }
        });
    }

    public final void y3() {
        int i;
        ChooseFormatLoadingView chooseFormatLoadingView = l3().c;
        cr3.e(chooseFormatLoadingView, "binding.lvLoading");
        ChooseFormatLoadingView.j(chooseFormatLoadingView, false, 1, null);
        ChooseFormatLoadingView chooseFormatLoadingView2 = l3().c;
        if (r3()) {
            i = R.string.preparing_to_log_in;
        } else {
            i = R.string.loading;
        }
        String string = getString(i);
        cr3.e(string, "if (isSiteLoginGuide) ge…ia.base.R.string.loading)");
        chooseFormatLoadingView2.setLoadingText(string);
    }

    public final void z3(DismissReason dismissReason) {
        String str;
        String str2;
        String str3;
        nh7 o3 = o3();
        boolean z = false;
        if (o3 != null && o3.g()) {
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
            String str5 = this.w;
            if (str5 != null && str5.length() != 0) {
                str2 = this.w;
            } else if (dismissReason != null && dismissReason.isUserCancel()) {
                str2 = "user cancel";
            } else {
                str2 = "unknown";
            }
        }
        ph7 ph7Var = ph7.a;
        nh7 o32 = o3();
        if (o32 != null) {
            str3 = o32.d();
        } else {
            str3 = null;
        }
        String m3 = m3();
        nh7 o33 = o3();
        if (o33 != null) {
            str4 = o33.d();
        }
        ph7Var.c(str, str3, m3 + str4, str2);
    }
}
