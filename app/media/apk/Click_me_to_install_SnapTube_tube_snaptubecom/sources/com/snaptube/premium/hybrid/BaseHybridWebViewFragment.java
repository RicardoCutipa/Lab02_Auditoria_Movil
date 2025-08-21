package com.snaptube.premium.hybrid;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.app.d;
import com.snaptube.premium.hybrid.client.SimpleChromeClient;
import com.snaptube.premium.hybrid.listener.ChooseFileHandler;
import com.snaptube.premium.hybrid.listener.ListenerRegistryImpl;
import com.snaptube.premium.hybrid.listener.b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.library.request.PubnativeAsset;
import o.cr3;
import o.ef5;
import o.fb1;
import o.ih3;
import o.l0;
import o.xb7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100R$\u00106\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010>\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0014\"\u0004\b=\u0010,R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/snaptube/premium/hybrid/BaseHybridWebViewFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/ef5;", "<init>", "()V", "Lo/dd8;", "O2", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "", "url", "Q2", "(Ljava/lang/String;)V", "Landroid/webkit/WebView;", "R2", "()Landroid/webkit/WebView;", "Lcom/snaptube/premium/hybrid/BuildinHybridImpl;", "mHybrid", "S2", "(Lcom/snaptube/premium/hybrid/BuildinHybridImpl;)V", "Lcom/snaptube/premium/hybrid/listener/ListenerRegistryImpl;", "registry", "T2", "(Lcom/snaptube/premium/hybrid/listener/ListenerRegistryImpl;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "", "onBackPressed", "()Z", "webView", "P2", "(Landroid/webkit/WebView;)V", "errorCode", PubnativeAsset.DESCRIPTION, "U2", "(Ljava/lang/String;ILjava/lang/String;)V", f.c, "Ljava/lang/String;", "getMOriginUrl", "()Ljava/lang/String;", "setMOriginUrl", "mOriginUrl", "Lo/l0;", "g", "Lo/l0;", h.a, "Landroid/webkit/WebView;", "N2", "setMWebView", "mWebView", "Lo/ih3;", "i", "Lo/ih3;", "M2", "()Lo/ih3;", "V2", "(Lo/ih3;)V", "mUserManager", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseHybridWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseHybridWebViewFragment.kt\ncom/snaptube/premium/hybrid/BaseHybridWebViewFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseHybridWebViewFragment extends BaseFragment implements ef5 {
    public String f;
    public l0 g;
    public WebView h;
    public ih3 i;

    /* loaded from: classes4.dex */
    public static final class a implements b {
        public a() {
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void e(WebView webView, String str) {
            b.a.a(this, webView, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public boolean n(WebView webView, String str) {
            return b.a.g(this, webView, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void s(WebView webView, int i, String str, String str2) {
            b.a.e(this, webView, i, str, str2);
            BaseHybridWebViewFragment baseHybridWebViewFragment = BaseHybridWebViewFragment.this;
            if (str2 == null) {
                str2 = "";
            }
            if (str == null) {
                str = "";
            }
            baseHybridWebViewFragment.U2(str2, i, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void u(WebView webView, int i) {
            b.a.c(this, webView, i);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void v(WebView webView, String str, Bitmap bitmap) {
            b.a.b(this, webView, str, bitmap);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void w(WebView webView, String str) {
            b.a.d(this, webView, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return b.a.f(this, webView, valueCallback, fileChooserParams);
        }
    }

    private final void O2() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("url");
        } else {
            str = null;
        }
        this.f = str;
    }

    public final ih3 M2() {
        ih3 ih3Var = this.i;
        if (ih3Var != null) {
            return ih3Var;
        }
        cr3.w("mUserManager");
        return null;
    }

    public final WebView N2() {
        return this.h;
    }

    public final void P2(WebView webView) {
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        BuildinHybridImpl buildinHybridImpl = new BuildinHybridImpl(requireActivity, webView);
        S2(buildinHybridImpl);
        ListenerRegistryImpl listenerRegistryImpl = new ListenerRegistryImpl();
        webView.setWebViewClient(new xb7(buildinHybridImpl, listenerRegistryImpl));
        webView.setWebChromeClient(new SimpleChromeClient(buildinHybridImpl, listenerRegistryImpl));
        T2(listenerRegistryImpl);
        listenerRegistryImpl.b(new com.snaptube.premium.hybrid.listener.a());
        listenerRegistryImpl.b(new a());
        listenerRegistryImpl.b(new ChooseFileHandler(this));
        this.g = buildinHybridImpl;
    }

    public void Q2(String str) {
        cr3.f(str, "url");
        this.f = str;
        ih3.b c = M2().c();
        if (c != null) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            String a2 = c.a().a();
            cookieManager.setCookie(str, "user-access-token=" + a2);
            cookieManager.flush();
        }
        WebView webView = this.h;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public abstract WebView R2();

    public void S2(BuildinHybridImpl buildinHybridImpl) {
        cr3.f(buildinHybridImpl, "mHybrid");
    }

    public void T2(ListenerRegistryImpl listenerRegistryImpl) {
        cr3.f(listenerRegistryImpl, "registry");
    }

    public final void U2(String str, int i, String str2) {
    }

    public final void V2(ih3 ih3Var) {
        cr3.f(ih3Var, "<set-?>");
        this.i = ih3Var;
    }

    public void initViews() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        l0 l0Var = this.g;
        if (l0Var != null) {
            l0Var.onActivityResult(i, i2, intent);
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        l0 l0Var = this.g;
        if (l0Var != null && l0Var.onBackPressed()) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        l0 l0Var = this.g;
        if (l0Var != null) {
            l0Var.onDestroy();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        l0 l0Var = this.g;
        if (l0Var != null) {
            l0Var.onPause();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        l0 l0Var = this.g;
        if (l0Var != null) {
            l0Var.onResume();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        ih3 r = ((d) fb1.c(getContext())).r();
        cr3.e(r, "getUserScopeInjector<Use…t>(context).userManager()");
        V2(r);
        O2();
        initViews();
        WebView R2 = R2();
        if (R2 != null) {
            P2(R2);
        } else {
            R2 = null;
        }
        this.h = R2;
        String str = this.f;
        if (str == null) {
            str = "";
        }
        Q2(str);
    }
}
