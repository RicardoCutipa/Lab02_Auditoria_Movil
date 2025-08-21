package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.ad;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes3.dex */
public final class b extends WebViewClient {
    private CopyOnWriteArrayList<WebViewClient> a = new CopyOnWriteArrayList<>();

    public final void a(WebViewClient webViewClient) {
        this.a.add(webViewClient);
    }

    public final void b(WebViewClient webViewClient) {
        this.a.remove(webViewClient);
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onFormResubmission(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().onPageCommitVisible(webView, str);
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onReceivedClientCertRequest(webView, clientCertRequest);
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    z = it2.next().onRenderProcessGone(webView, renderProcessGoneDetail);
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        try {
            if (Build.VERSION.SDK_INT >= 27) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onScaleChanged(webView, f, f2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        WebResourceResponse webResourceResponse = null;
        while (it2.hasNext()) {
            webResourceResponse = it2.next().shouldInterceptRequest(webView, str);
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().shouldOverrideKeyEvent(webView, keyEvent);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            boolean shouldOverrideUrlLoading = it2.next().shouldOverrideUrlLoading(webView, str);
            if (shouldOverrideUrlLoading) {
                z = shouldOverrideUrlLoading;
            }
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponse = null;
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                webResourceResponse = it2.next().shouldInterceptRequest(webView, webResourceRequest);
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean shouldOverrideUrlLoading;
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                Iterator<WebViewClient> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    shouldOverrideUrlLoading = it2.next().shouldOverrideUrlLoading(webView, webResourceRequest);
                    if (shouldOverrideUrlLoading) {
                        z = shouldOverrideUrlLoading;
                    }
                }
            }
        } catch (Exception e) {
            ad.b("CommonWebViewClient", e.getMessage());
        }
        return z;
    }
}
