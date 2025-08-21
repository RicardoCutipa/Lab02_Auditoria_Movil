package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
/* loaded from: classes2.dex */
final class acz extends WebViewClient {
    private final /* synthetic */ acy a;

    public acz(acy acyVar) {
        this.a = acyVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.a.a.c(str);
        for (CompanionAdSlot.ClickListener clickListener : this.a.b) {
            clickListener.onCompanionAdClick();
        }
        return true;
    }
}
