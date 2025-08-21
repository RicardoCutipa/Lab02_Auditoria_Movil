package o;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import o.sr8;
/* loaded from: classes4.dex */
public class wb7 implements sr8.b {
    @Override // o.sr8.b
    public boolean O1(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return false;
    }

    @Override // o.sr8.b
    public boolean e2(WebView webView, boolean z, boolean z2, Message message) {
        return false;
    }

    @Override // o.sr8.b
    public boolean n(WebView webView, String str) {
        return false;
    }

    @Override // o.sr8.b
    public boolean o(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return false;
    }

    @Override // o.sr8.b
    public boolean s2(WebView webView, String str) {
        return false;
    }

    @Override // o.sr8.b
    public WebResourceResponse w(WebView webView, WebResourceRequest webResourceRequest) {
        return null;
    }

    @Override // o.sr8.b
    public WebResourceResponse x(WebView webView, String str) {
        return null;
    }

    @Override // o.sr8.b
    public void U1() {
    }

    @Override // o.sr8.b
    public void I1(WebView webView) {
    }

    @Override // o.sr8.b
    public void F1(WebView webView, String str) {
    }

    @Override // o.sr8.b
    public void T1(WebView webView, Bitmap bitmap) {
    }

    @Override // o.sr8.b
    public void U(View view, WebChromeClient.CustomViewCallback customViewCallback) {
    }

    @Override // o.sr8.b
    public void e(WebView webView, String str) {
    }

    @Override // o.sr8.b
    public void i(WebView webView, String str) {
    }

    @Override // o.sr8.b
    public void j(WebView webView, String str) {
    }

    @Override // o.sr8.b
    public void u(WebView webView, int i) {
    }

    @Override // o.sr8.b
    public void d0(ValueCallback valueCallback, String str, String str2) {
    }

    @Override // o.sr8.b
    public void f2(WebView webView, String str, boolean z) {
    }

    @Override // o.sr8.b
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    @Override // o.sr8.b
    public void v(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
    }

    @Override // o.sr8.b
    public void v2(WebView webView, String str, Intent intent) {
    }

    @Override // o.sr8.b
    public void s(WebView webView, int i, String str, String str2) {
    }

    @Override // o.sr8.b
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
    }
}
