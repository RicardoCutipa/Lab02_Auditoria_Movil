package com.snaptube.premium.webview;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.webview.f;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class b extends f.a {
    public static final Set c = new HashSet(Arrays.asList("www.snaptube.in", "mp.getsnap.link", "origin.mp.getsnap.link"));

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public String y(WebView webView, String str) {
        if (TextUtils.isEmpty(str) || str.contains("pn=")) {
            return null;
        }
        if (!c.contains(Uri.parse(str).getHost()) && !str.contains("needClientParams=true")) {
            return null;
        }
        return PhoenixApplication.B().F().f(str);
    }
}
