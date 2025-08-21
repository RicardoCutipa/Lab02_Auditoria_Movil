package com.snaptube.premium.hybrid;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ef5;
import o.tu2;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/snaptube/premium/hybrid/HybridWebViewNoCrashFragment;", "Lcom/snaptube/premium/hybrid/BaseHybridWebViewFragment;", "Lo/ef5;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "initViews", "Landroid/webkit/WebView;", "R2", "()Landroid/webkit/WebView;", "webView", "W2", "(Landroid/webkit/WebView;)V", "Y2", "Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "X2", "()Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "Lkotlin/Function0;", "j", "Lo/tu2;", "getOnWebViewLoadFailure", "()Lo/tu2;", "setOnWebViewLoadFailure", "(Lo/tu2;)V", "onWebViewLoadFailure", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "compatContent", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHybridWebViewNoCrashFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridWebViewNoCrashFragment.kt\ncom/snaptube/premium/hybrid/HybridWebViewNoCrashFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
/* loaded from: classes4.dex */
public abstract class HybridWebViewNoCrashFragment extends BaseHybridWebViewFragment implements ef5 {
    public tu2 j;
    public BaseWebViewCompatContent k;

    @Override // com.snaptube.premium.hybrid.BaseHybridWebViewFragment
    public WebView R2() {
        WebView webView;
        BaseWebViewCompatContent baseWebViewCompatContent = this.k;
        if (baseWebViewCompatContent != null) {
            baseWebViewCompatContent.c();
        }
        BaseWebViewCompatContent baseWebViewCompatContent2 = this.k;
        if (baseWebViewCompatContent2 != null && (webView = baseWebViewCompatContent2.getMWebView()) != null) {
            W2(webView);
        } else {
            webView = null;
        }
        if (webView == null) {
            Y2();
        }
        return webView;
    }

    public void W2(WebView webView) {
        cr3.f(webView, "webView");
    }

    public abstract BaseWebViewCompatContent X2();

    public void Y2() {
        tu2 tu2Var = this.j;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    @Override // com.snaptube.premium.hybrid.BaseHybridWebViewFragment
    public void initViews() {
        super.initViews();
        this.k = X2();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        return layoutInflater.inflate(F2(), (ViewGroup) null);
    }
}
