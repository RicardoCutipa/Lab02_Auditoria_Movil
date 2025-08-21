package com.snaptube.premium.web;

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
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.ui.AdActivity;
import java.lang.ref.WeakReference;
import kotlin.b;
import o.cr3;
import o.dd8;
import o.i14;
import o.tu2;
import o.xz8;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class WeViewClientProxy extends WebViewClient {
    public final i14 a;

    public WeViewClientProxy(final WebViewClient webViewClient) {
        cr3.f(webViewClient, "webViewClient");
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.web.WeViewClientProxy$webViewClientReference$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final WeakReference<WebViewClient> invoke() {
                return new WeakReference<>(webViewClient);
            }
        });
    }

    public final WeakReference a() {
        return (WeakReference) this.a.getValue();
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.doUpdateVisitedHistory(webView, str, z);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onFormResubmission(webView, message, message2);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onFormResubmission(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onLoadResource(webView, str);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        WebViewClient webViewClient;
        WeakReference a = a();
        WebViewClient webViewClient2 = null;
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            if (Build.VERSION.SDK_INT < 23) {
                webViewClient = null;
            }
            if (webViewClient != null) {
                super.onPageCommitVisible(webView, str);
                webViewClient2 = webViewClient;
            }
        }
        if (webViewClient2 == null) {
            super.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onPageFinished(webView, str);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a == null || (webViewClient = (WebViewClient) a.get()) == null) {
            dd8Var = null;
        } else {
            webViewClient.onReceivedError(webView, i, str, str2);
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebViewClient webViewClient;
        WeakReference a = a();
        WebViewClient webViewClient2 = null;
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            if (Build.VERSION.SDK_INT < 23) {
                webViewClient = null;
            }
            if (webViewClient != null) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                webViewClient2 = webViewClient;
            }
        }
        if (webViewClient2 == null) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        WeakReference a;
        WebViewClient webViewClient;
        cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(renderProcessGoneDetail, "detail");
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 26 && (a = a()) != null && (webViewClient = (WebViewClient) a.get()) != null) {
            z = webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (!z) {
            return xz8.a.a(this, webView, renderProcessGoneDetail);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        WebViewClient webViewClient;
        WeakReference a = a();
        WebViewClient webViewClient2 = null;
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            if (Build.VERSION.SDK_INT < 27) {
                webViewClient = null;
            }
            if (webViewClient != null) {
                webViewClient.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                webViewClient2 = webViewClient;
            }
        }
        if (webViewClient2 == null) {
            super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onScaleChanged(webView, f, f2);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onScaleChanged(webView, f, f2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onTooManyRedirects(webView, message, message2);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        dd8 dd8Var;
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            super.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebViewClient webViewClient;
        WebResourceResponse shouldInterceptRequest;
        WeakReference a = a();
        return (a == null || (webViewClient = (WebViewClient) a.get()) == null || (shouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, str)) == null) ? super.shouldInterceptRequest(webView, str) : shouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        WebViewClient webViewClient;
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient;
        boolean shouldOverrideUrlLoading;
        cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
        WeakReference a = a();
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            shouldOverrideUrlLoading = webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
            return shouldOverrideUrlLoading;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebViewClient webViewClient;
        WeakReference a = a();
        WebViewClient webViewClient2 = null;
        if (a != null && (webViewClient = (WebViewClient) a.get()) != null) {
            if (Build.VERSION.SDK_INT < 23) {
                webViewClient = null;
            }
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
                webViewClient2 = webViewClient;
            }
        }
        if (webViewClient2 == null) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient;
        WebResourceResponse shouldInterceptRequest;
        WeakReference a = a();
        return (a == null || (webViewClient = (WebViewClient) a.get()) == null || (shouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, webResourceRequest)) == null) ? super.shouldInterceptRequest(webView, webResourceRequest) : shouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewClient webViewClient;
        cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(str, "url");
        WeakReference a = a();
        return (a == null || (webViewClient = (WebViewClient) a.get()) == null) ? super.shouldOverrideUrlLoading(webView, str) : webViewClient.shouldOverrideUrlLoading(webView, str);
    }
}
