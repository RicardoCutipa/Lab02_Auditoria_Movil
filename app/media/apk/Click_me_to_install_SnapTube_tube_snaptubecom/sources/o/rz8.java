package o;

import o.hz8;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
/* loaded from: classes.dex */
public class rz8 {
    public WebViewProviderBoundaryInterface a;

    public rz8(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, hz8.a aVar) {
        this.a.addWebMessageListener(str, strArr, lc0.c(new my8(aVar)));
    }

    public void b(String str) {
        this.a.removeWebMessageListener(str);
    }
}
