package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
/* loaded from: classes2.dex */
public class Mw {
    public static void EW(Uri uri, com.bytedance.sdk.openadsdk.core.DF df) {
        if (df == null || !df.EW(uri)) {
            return;
        }
        try {
            df.NP(uri);
        } catch (Exception e) {
            e.toString();
        }
    }

    public static String EW(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
