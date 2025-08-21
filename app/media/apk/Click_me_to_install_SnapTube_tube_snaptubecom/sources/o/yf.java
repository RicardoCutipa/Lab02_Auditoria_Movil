package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.NavigationManager;
import java.net.URISyntaxException;
/* loaded from: classes4.dex */
public class yf extends v70 {
    @Override // o.v70, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Log.d("AlertWebView", "shouldOverrideUrlLoading: " + str);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Context context = webView.getContext();
        if (!str.startsWith(Format.DOWNLOAD_HTTP) && !str.startsWith(Format.DOWNLOAD_HTTPS)) {
            if (str.startsWith("intent://")) {
                try {
                    NavigationManager.q1(context, NavigationManager.m1(webView.getContext(), str));
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            NavigationManager.W0(context, str, null, false, null);
        }
        return true;
    }
}
