package o;

import android.webkit.WebView;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
/* loaded from: classes2.dex */
public class we9 extends AdSessionStatePublisher {
    public we9(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        c(webView);
    }
}
