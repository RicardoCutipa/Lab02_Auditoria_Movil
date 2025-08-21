package com.snaptube.premium.web;

import android.content.Context;
import android.os.Build;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.premium.web.WebViewExtKt;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import kotlin.Result;
import kotlin.c;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.ze6;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public abstract class WebViewExtKt {
    public static final void b(File file, boolean z) {
        if (z && !file.exists()) {
            file.createNewFile();
        }
    }

    public static final void c(WebView webView) {
        cr3.f(webView, "<this>");
        WebViewClient d = d(webView);
        if (d != null) {
            if (!(!(d instanceof WeViewClientProxy))) {
                d = null;
            }
            if (d != null) {
                webView.setWebViewClient(new WeViewClientProxy(d));
            }
        }
    }

    public static final WebViewClient d(WebView webView) {
        WebViewClient webViewClient;
        cr3.f(webView, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            webViewClient = webView.getWebViewClient();
            return webViewClient;
        }
        try {
            Result.a aVar = Result.Companion;
            Object a = ze6.a(webView, "mProvider");
            cr3.e(a, "getFieldValue(this, \"mProvider\")");
            Object a2 = ze6.a(ze6.a(a, "mContentsClientAdapter"), "mWebViewClient");
            if (!(a2 instanceof WebViewClient)) {
                return null;
            }
            return (WebViewClient) a2;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(c.a(th));
            return null;
        }
    }

    public static final void e(Context context, String str) {
        File dataDir;
        boolean z;
        dataDir = context.getDataDir();
        String absolutePath = dataDir.getAbsolutePath();
        File file = new File(absolutePath + "/app_webview" + str, "webview_data.lock");
        if (file.exists()) {
            try {
                FileLock tryLock = new RandomAccessFile(file, "rw").getChannel().tryLock();
                if (tryLock != null) {
                    tryLock.close();
                } else {
                    b(file, file.delete());
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (file.exists()) {
                    z = file.delete();
                } else {
                    z = false;
                }
                b(file, z);
            }
        }
    }

    public static final void f(final WebView webView) {
        long j;
        final WebChromeClient webChromeClient;
        cr3.f(webView, "<this>");
        final Runnable runnable = new Runnable() { // from class: o.iz8
            @Override // java.lang.Runnable
            public final void run() {
                WebViewExtKt.g(webView);
            }
        };
        if (webView.getProgress() >= 100) {
            j = 200;
        } else {
            j = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        }
        webView.postDelayed(runnable, j);
        if (Build.VERSION.SDK_INT >= 26) {
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            webChromeClient = webView.getWebChromeClient();
            if (webChromeClient == null) {
                webChromeClient = new WebChromeClient();
            }
            webView.setWebChromeClient(new WebChromeClientProxy(webChromeClient) { // from class: com.snaptube.premium.web.WebViewExtKt$tryMuteVideoAd$1
                @Override // com.snaptube.premium.web.WebChromeClientProxy, android.webkit.WebChromeClient
                public void onProgressChanged(@Nullable WebView webView2, int i) {
                    super.onProgressChanged(webView2, i);
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    if (!ref$BooleanRef2.element && i >= 100 && webView2 != null) {
                        Runnable runnable2 = runnable;
                        ref$BooleanRef2.element = true;
                        webView2.removeCallbacks(runnable2);
                        webView2.postDelayed(runnable2, 200L);
                    }
                }
            });
        }
    }

    public static final void g(WebView webView) {
        cr3.f(webView, "$this_tryMuteVideoAd");
        webView.evaluateJavascript("javascript: (function mutedInWebView() {\n    function realMuted(document) {\n        const elems = document.querySelectorAll(\"video, audio\");\n        [].forEach.call(elems, function (elem) { \n          console.log(\"js_mute\", \"elem=\" + elem);\n          elem.muted = true; \n        });\n        console.log(\"js_mute\", \"elems=\" + elems.length);\n    }\n\n    const bodyElems = document.body;\n    if (bodyElems.dataset.addObserve != \"added\") {\n        const observe = new MutationObserver(function (mutations, observe) {\n            realMuted(document);\n        });\n        observe.observe(bodyElems, { childList: true });\n        bodyElems.dataset.addObserve = \"added\";\n    }\n    realMuted(document);\n})(); ", null);
    }

    public static final void h(Context context, String str, boolean z) {
        cr3.f(context, "context");
        cr3.f(str, "processName");
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        String str2 = "";
        if (!z) {
            try {
                str2 = StringsKt__StringsKt.L0(str, ":", "");
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (!z && str2.length() == 0) {
            ProductionEnv.logException("TmpDebugException", new IllegalArgumentException("processName:" + str + " suffix:" + str2));
        }
        if (!z && str2.length() > 0) {
            WebView.setDataDirectorySuffix(str2);
            str2 = "_" + str2;
        }
        e(context, str2);
    }
}
