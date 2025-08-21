package com.snaptube.premium.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.snaptube.premium.LogWebChromeClient;
import java.lang.ref.WeakReference;
import o.sr8;
/* loaded from: classes4.dex */
public class BaseWebChromeClient extends LogWebChromeClient {
    private static final boolean DEBUG = false;
    private static final String TAG = "WebView";
    private Context context;
    protected WeakReference<sr8.b> delegate;
    private boolean isVideoFullscreen;

    public BaseWebChromeClient(Context context, sr8.b bVar, long j, String str) {
        super(j, str);
        this.context = context;
        this.delegate = new WeakReference<>(bVar);
        this.isVideoFullscreen = false;
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        FrameLayout frameLayout = new FrameLayout(this.context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    public boolean isVideoFullscreen() {
        return this.isVideoFullscreen;
    }

    public boolean onBackPressed() {
        if (this.isVideoFullscreen) {
            onHideCustomView();
            return true;
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        super.onCloseWindow(webView);
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.I1(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            return bVar.e2(webView, z, z2, message);
        }
        return super.onCreateWindow(webView, z, z2, message);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.isVideoFullscreen = false;
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.U1();
        }
    }

    @Override // com.snaptube.premium.LogWebChromeClient, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null && bVar.o(webView, str, str2, str3, jsPromptResult)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.u(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.T1(webView, bitmap);
        }
    }

    @Override // com.snaptube.premium.LogWebChromeClient, android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.i(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.isVideoFullscreen = true;
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.U(view, customViewCallback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            return bVar.O1(valueCallback, fileChooserParams);
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    public void openFileChooser(ValueCallback valueCallback, String str) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.d0(valueCallback, str, null);
        }
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        sr8.b bVar = this.delegate.get();
        if (bVar != null) {
            bVar.d0(valueCallback, str, str2);
        }
    }
}
