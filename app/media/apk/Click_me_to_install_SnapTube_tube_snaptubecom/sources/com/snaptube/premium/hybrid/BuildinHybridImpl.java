package com.snaptube.premium.hybrid;

import android.app.Activity;
import android.webkit.WebView;
import com.dywx.hybrid.BaseHybrid;
import com.dywx.hybrid.handler.AdHandler;
import com.snaptube.premium.hybrid.handler.AccountHandler;
import kotlin.Metadata;
import o.cr3;
import o.t57;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0015¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snaptube/premium/hybrid/BuildinHybridImpl;", "Lcom/dywx/hybrid/BaseHybrid;", "Landroid/app/Activity;", "activity", "Landroid/webkit/WebView;", "webView", "<init>", "(Landroid/app/Activity;Landroid/webkit/WebView;)V", "Lo/dd8;", "a", "()V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class BuildinHybridImpl extends BaseHybrid {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildinHybridImpl(@NotNull Activity activity, @NotNull WebView webView) {
        super(activity, webView);
        cr3.f(activity, "activity");
        cr3.f(webView, "webView");
    }

    @Override // com.dywx.hybrid.BaseHybrid, o.l0
    public void a() {
        super.a();
        getWebView().getSettings().setJavaScriptEnabled(true);
        getWebView().getSettings().setDomStorageEnabled(true);
        getWebView().getSettings().setDatabaseEnabled(true);
        getWebView().getSettings().setUseWideViewPort(true);
        getWebView().getSettings().setLoadWithOverviewMode(true);
        getWebView().getSettings().setMediaPlaybackRequiresUserGesture(false);
        WebView.setWebContentsDebuggingEnabled(t57.m());
        AdHandler adHandler = new AdHandler();
        registerUrlHandler(adHandler);
        registerUrlHandler(new AccountHandler());
        registerEvent(adHandler.getAdEvent());
    }
}
