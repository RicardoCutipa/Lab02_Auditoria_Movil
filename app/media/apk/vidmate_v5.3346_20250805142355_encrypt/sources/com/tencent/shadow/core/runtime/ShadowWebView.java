package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.util.AttributeSet;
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
import java.io.IOException;
/* loaded from: classes.dex */
public class ShadowWebView extends WebView {
    private final String ANDROID_ASSET_PREFIX;
    private final String REPLACE_ASSET_PREFIX;
    private Context mContext;

    public ShadowWebView(Context context) {
        super(context);
        this.ANDROID_ASSET_PREFIX = "file:///android_asset/";
        this.REPLACE_ASSET_PREFIX = "http://android.asset/";
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        setWebViewClient(new WebViewClient());
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (str.startsWith("file:///android_asset/")) {
            str = str.replace("file:///android_asset/", "http://android.asset/");
        }
        super.loadUrl(str);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null) {
            super.setWebViewClient(null);
        } else {
            super.setWebViewClient(new WarpWebViewClient(webViewClient, this.mContext));
        }
    }

    /* loaded from: classes.dex */
    public class WarpWebViewClient extends WebViewClient {
        private Context mContext;
        private WebViewClient mWebViewClient;

        public WarpWebViewClient(WebViewClient webViewClient, Context context) {
            this.mWebViewClient = webViewClient;
            this.mContext = context;
        }

        private WebResourceResponse getInterceptResponse(String str) {
            String str2;
            if (str.startsWith("http://android.asset/")) {
                int indexOf = str.indexOf("?");
                if (indexOf == -1) {
                    indexOf = str.length();
                }
                String substring = str.substring(21, indexOf);
                if (substring.contains(".css")) {
                    str2 = "text/css";
                } else if (substring.contains(".js")) {
                    str2 = "application/x-javascript";
                } else if (!substring.contains(".jpg") && !substring.contains(".gif") && !substring.contains(".png") && !substring.contains(".jpeg")) {
                    str2 = "text/html";
                } else {
                    str2 = "image/*";
                }
                try {
                    return new WebResourceResponse(str2, "utf-8", this.mContext.getAssets().open(substring));
                } catch (IOException unused) {
                    return null;
                }
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z5) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.doUpdateVisitedHistory(webView, str, z5);
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onFormResubmission(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onPageCommitVisible(WebView webView, String str) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onPageCommitVisible(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i6, String str, String str2) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedError(webView, i6, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient != null) {
                webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
                return true;
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(27)
        public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i6, SafeBrowsingResponse safeBrowsingResponse) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onSafeBrowsingHit(webView, webResourceRequest, i6, safeBrowsingResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f6, float f7) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onScaleChanged(webView, f6, f7);
        }

        @Override // android.webkit.WebViewClient
        public void onTooManyRedirects(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onTooManyRedirects(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebResourceResponse interceptResponse = getInterceptResponse(str);
            if (interceptResponse != null) {
                return interceptResponse;
            }
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return null;
            }
            return webViewClient.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return false;
            }
            return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return false;
            }
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return;
            }
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return false;
            }
            return webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse interceptResponse = getInterceptResponse(webResourceRequest.getUrl().toString());
            if (interceptResponse != null) {
                return interceptResponse;
            }
            WebViewClient webViewClient = this.mWebViewClient;
            if (webViewClient == null) {
                return null;
            }
            return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    public ShadowWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ANDROID_ASSET_PREFIX = "file:///android_asset/";
        this.REPLACE_ASSET_PREFIX = "http://android.asset/";
        init(context);
    }

    public ShadowWebView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.ANDROID_ASSET_PREFIX = "file:///android_asset/";
        this.REPLACE_ASSET_PREFIX = "http://android.asset/";
        init(context);
    }

    @TargetApi(21)
    public ShadowWebView(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.ANDROID_ASSET_PREFIX = "file:///android_asset/";
        this.REPLACE_ASSET_PREFIX = "http://android.asset/";
        init(context);
    }

    public ShadowWebView(Context context, AttributeSet attributeSet, int i6, boolean z5) {
        super(context, attributeSet, i6, z5);
        this.ANDROID_ASSET_PREFIX = "file:///android_asset/";
        this.REPLACE_ASSET_PREFIX = "http://android.asset/";
        init(context);
    }
}
