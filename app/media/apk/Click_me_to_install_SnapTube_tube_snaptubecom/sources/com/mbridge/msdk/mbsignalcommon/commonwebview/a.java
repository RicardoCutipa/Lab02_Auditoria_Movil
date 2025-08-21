package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.ad;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes3.dex */
public final class a extends WebChromeClient {
    private CopyOnWriteArrayList<WebChromeClient> a = new CopyOnWriteArrayList<>();

    public final void a(WebChromeClient webChromeClient) {
        this.a.add(webChromeClient);
    }

    public final void b(WebChromeClient webChromeClient) {
        this.a.remove(webChromeClient);
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        super.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onCloseWindow(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onConsoleMessage(str, i, str2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z3 = false;
        while (it2.hasNext()) {
            z3 = it2.next().onCreateWindow(webView, z, z2, message);
        }
        return z3;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onGeolocationPermissionsHidePrompt();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onHideCustomView();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsAlert(webView, str, str2, jsResult);
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsBeforeUnload(webView, str, str2, jsResult);
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsConfirm(webView, str, str2, jsResult);
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsTimeout() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsTimeout();
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPermissionRequest(permissionRequest);
            }
        } catch (Exception e) {
            ad.b("CommonWebChromeClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPermissionRequestCanceled(permissionRequest);
            }
        } catch (Exception e) {
            ad.b("CommonWebChromeClient", e.getMessage());
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onProgressChanged(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReachedMaxAppCacheSize(j, j2, quotaUpdater);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedIcon(webView, bitmap);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedTitle(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedTouchIconUrl(webView, str, z);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(WebView webView) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onRequestFocus(webView);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onShowCustomView(view, customViewCallback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z = false;
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                z = it2.next().onShowFileChooser(webView, valueCallback, fileChooserParams);
            }
        } catch (Exception e) {
            ad.b("CommonWebChromeClient", e.getMessage());
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onConsoleMessage(consoleMessage);
        }
        return z;
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onShowCustomView(view, i, customViewCallback);
        }
    }
}
