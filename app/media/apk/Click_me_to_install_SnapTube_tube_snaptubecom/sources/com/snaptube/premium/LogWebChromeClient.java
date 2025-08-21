package com.snaptube.premium;

import android.webkit.JsPromptResult;
import android.webkit.WebView;
import com.snaptube.premium.web.BaseWebChromeClient;
import o.d09;
import o.g09;
/* loaded from: classes2.dex */
public class LogWebChromeClient extends BaseWebChromeClient {
    private boolean hasInjectJs;
    private final g09 timeLogger;

    public LogWebChromeClient() {
        this.hasInjectJs = false;
        this.timeLogger = new g09();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (d09.c(this.timeLogger, str2)) {
            jsPromptResult.confirm(str3);
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (!this.hasInjectJs) {
            this.hasInjectJs = true;
            this.timeLogger.h(webView.getUrl());
            this.timeLogger.g(System.currentTimeMillis());
            d09.b(webView);
        }
    }

    public LogWebChromeClient(long j) {
        this.hasInjectJs = false;
        this.timeLogger = new g09(j);
    }

    public LogWebChromeClient(long j, String str) {
        this.hasInjectJs = false;
        this.timeLogger = new g09(j, str);
    }
}
