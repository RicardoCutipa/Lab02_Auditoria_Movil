package com.dywx.hybrid.handler;

import android.webkit.WebView;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.de1;
/* loaded from: classes2.dex */
public class DebugHandler extends BaseUrlHandler {
    @HandlerMethod
    public void toggleDebug(@Parameter("debug") int i) {
        boolean z;
        WebView webView = this.b;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        de1.g(webView, z);
    }
}
