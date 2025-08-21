package com.snaptube.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mopub.mobileads.BaseWebView;
import javax.inject.Inject;
import o.fb1;
import o.o7;
import o.v70;
/* loaded from: classes3.dex */
public class AdVastWebView extends BaseWebView {
    @Inject
    o7 mAdCache;
    private WebViewClient mOriginWebViewClient;

    /* loaded from: classes3.dex */
    public class a extends v70 {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            AdVastWebView.this.mOriginWebViewClient.onPageFinished(webView, str);
        }

        @Override // o.v70, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            AdVastWebView.this.mOriginWebViewClient.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            AdVastWebView.this.mOriginWebViewClient.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebResourceResponse cacheInputStream = AdVastWebView.this.getCacheInputStream(webView.getContext(), str);
            if (cacheInputStream == null) {
                return super.shouldInterceptRequest(webView, str);
            }
            return cacheInputStream;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return AdVastWebView.this.mOriginWebViewClient.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void u0(AdVastWebView adVastWebView);
    }

    public AdVastWebView(Context context) {
        super(context);
        ((b) fb1.a(context.getApplicationContext())).u0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:4:0x0009, B:6:0x0025, B:8:0x002b, B:10:0x0031, B:16:0x003d, B:17:0x0041, B:19:0x0047), top: B:23:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:4:0x0009, B:6:0x0025, B:8:0x002b, B:10:0x0031, B:16:0x003d, B:17:0x0041, B:19:0x0047), top: B:23:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebResourceResponse getCacheInputStream(android.content.Context r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r9 = "http://ad.vastvideo.com"
            boolean r9 = r10.startsWith(r9)
            r0 = 0
            if (r9 == 0) goto L6e
            android.net.Uri r9 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L36
            java.lang.String r10 = "ad_hashcode"
            java.lang.String r10 = r9.getQueryParameter(r10)     // Catch: java.lang.Exception -> L36
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Exception -> L36
            java.lang.String r1 = "ad_placement"
            java.lang.String r9 = r9.getQueryParameter(r1)     // Catch: java.lang.Exception -> L36
            o.o7 r1 = r8.mAdCache     // Catch: java.lang.Exception -> L36
            o.u9 r9 = r1.a(r9)     // Catch: java.lang.Exception -> L36
            if (r9 == 0) goto L38
            net.pubnative.mediation.request.model.PubnativeAdModel r1 = r9.c     // Catch: java.lang.Exception -> L36
            boolean r2 = r1 instanceof net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel     // Catch: java.lang.Exception -> L36
            if (r2 == 0) goto L38
            int r1 = r1.hashCode()     // Catch: java.lang.Exception -> L36
            if (r1 != r10) goto L38
            net.pubnative.mediation.request.model.PubnativeAdModel r9 = r9.c     // Catch: java.lang.Exception -> L36
            net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel r9 = (net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel) r9     // Catch: java.lang.Exception -> L36
            goto L39
        L36:
            r9 = move-exception
            goto L6b
        L38:
            r9 = r0
        L39:
            java.lang.String r10 = ""
            if (r9 == 0) goto L41
            java.lang.String r10 = r9.getAdVastFile()     // Catch: java.lang.Exception -> L36
        L41:
            boolean r9 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Exception -> L36
            if (r9 != 0) goto L6e
            java.io.ByteArrayInputStream r7 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L36
            byte[] r9 = r10.getBytes()     // Catch: java.lang.Exception -> L36
            r7.<init>(r9)     // Catch: java.lang.Exception -> L36
            java.lang.String r5 = "OK"
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.lang.Exception -> L36
            r6.<init>()     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = "Access-Control-Allow-Origin"
            java.lang.String r10 = "*"
            r6.put(r9, r10)     // Catch: java.lang.Exception -> L36
            android.webkit.WebResourceResponse r9 = new android.webkit.WebResourceResponse     // Catch: java.lang.Exception -> L36
            java.lang.String r2 = ""
            java.lang.String r3 = "UTF-8"
            r4 = 200(0xc8, float:2.8E-43)
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L36
            return r9
        L6b:
            r9.printStackTrace()
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.AdVastWebView.getCacheInputStream(android.content.Context, java.lang.String):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.setLocation(getWidth() - 50, 50.0f);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.mOriginWebViewClient = webViewClient;
        super.setWebViewClient(new a());
    }
}
