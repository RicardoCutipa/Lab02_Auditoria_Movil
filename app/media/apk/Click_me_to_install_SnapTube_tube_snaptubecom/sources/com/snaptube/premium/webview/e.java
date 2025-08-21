package com.snaptube.premium.webview;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.webview.f;
import o.bo6;
import o.hb9;
/* loaded from: classes4.dex */
public class e extends f.a {
    public static String d(String str) {
        if (!hb9.B(str)) {
            return null;
        }
        Uri parse = Uri.parse(str);
        if (!TextUtils.equals(parse.getPath(), "/results")) {
            return null;
        }
        String queryParameter = parse.getQueryParameter("search_query");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = parse.getQueryParameter("q");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return queryParameter;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void a(String str) {
        super.a(str);
        String d = d(str);
        if (d == null) {
            return;
        }
        bo6.K().g(new ReportPropertyBuilder().setEventName("YouTubeWebSearch").setProperty("query", d));
    }
}
