package net.pubnative.mediation.adapter.model;

import android.os.Build;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.premium.web.WebChromeClientProxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.pubnative.mediation.adapter.model.VungleWebViewExKt;
import net.pubnative.mediation.utils.CloseAdListener;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/webkit/WebView;", "Lnet/pubnative/mediation/utils/CloseAdListener;", "closeAdListener", "Lo/dd8;", "tryAddVungleCloseListener", "(Landroid/webkit/WebView;Lnet/pubnative/mediation/utils/CloseAdListener;)V", "", "VUNGLE_AD_CLOSE_JS", "Ljava/lang/String;", "ads_vungle_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class VungleWebViewExKt {
    @NotNull
    private static final String VUNGLE_AD_CLOSE_JS = "\njavascript:(function() {\n  const observer = new MutationObserver(function(mutations) {\n    var button = document.getElementById(\"close-or-skip-button\");\n    if (button) {\n      button.addEventListener('click', function(event) {\n        VungleWebViewAdCloseCallback.onCloseClick();\n      });\n    }\n  });\n  observer.observe(document.body, { childList: true, subtree: true });\n})();\n";

    public static final void tryAddVungleCloseListener(@NotNull final WebView webView, @NotNull CloseAdListener closeAdListener) {
        long j;
        final WebChromeClient webChromeClient;
        cr3.f(webView, "<this>");
        cr3.f(closeAdListener, "closeAdListener");
        webView.addJavascriptInterface(new VungleWebViewAdCloseCallback(closeAdListener), "VungleWebViewAdCloseCallback");
        final Runnable runnable = new Runnable() { // from class: o.ax8
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebViewExKt.tryAddVungleCloseListener$lambda$0(webView);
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
            webView.setWebChromeClient(new WebChromeClientProxy(webChromeClient) { // from class: net.pubnative.mediation.adapter.model.VungleWebViewExKt$tryAddVungleCloseListener$1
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryAddVungleCloseListener$lambda$0(WebView webView) {
        cr3.f(webView, "$this_tryAddVungleCloseListener");
        webView.evaluateJavascript(VUNGLE_AD_CLOSE_JS, null);
    }
}
