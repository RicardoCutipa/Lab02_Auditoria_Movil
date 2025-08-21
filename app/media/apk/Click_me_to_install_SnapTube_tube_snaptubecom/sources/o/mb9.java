package o;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.webview.f;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class mb9 extends f.a {
    public static final a e = new a(null);
    public final String c;
    public volatile String d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b {
        public b() {
        }

        @JavascriptInterface
        public final void trackVideoPlay(@Nullable String str) {
            if (!TextUtils.equals(str, mb9.this.d)) {
                mb9.this.d = str;
                new ReportPropertyBuilder().setEventName("VideoPlay").setAction("online_playback.video_start").setProperty("event_url", str).setProperty("position_source", mb9.this.g()).reportEvent();
            }
        }
    }

    public mb9(String str) {
        cr3.f(str, IntentUtil.POS);
        this.c = str;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void e(WebView webView, String str) {
        super.e(webView, str);
        if (hb9.B(str) && webView != null) {
            webView.loadUrl("javascript:(function () { var eleVideo = document.getElementsByTagName('video')[0];if(eleVideo) {eleVideo.addEventListener(\"timeupdate\", function () { VideoPlayTracker.trackVideoPlay(window.location.href); });} })()");
        }
    }

    public final String g() {
        return this.c;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void z(Context context, WebView webView) {
        super.z(context, webView);
        if (webView != null) {
            webView.addJavascriptInterface(new b(), "VideoPlayTracker");
        }
    }
}
