package o;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import java.lang.reflect.InvocationHandler;
import o.hz8;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
/* loaded from: classes.dex */
public class my8 implements WebMessageListenerBoundaryInterface {
    public hz8.a a;

    public my8(hz8.a aVar) {
        this.a = aVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        WebMessageCompat b = ly8.b((WebMessageBoundaryInterface) lc0.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (b != null) {
            this.a.onPostMessage(webView, b, uri, z, dt3.a(invocationHandler2));
        }
    }
}
