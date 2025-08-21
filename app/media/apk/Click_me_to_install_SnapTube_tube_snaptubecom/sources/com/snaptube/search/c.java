package com.snaptube.search;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.plugin.HostConfigType;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.http.HttpProfile;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Result;
import kotlin.text.Regex;
import o.av3;
import o.cr3;
import o.d89;
import o.dd8;
import o.fx6;
import o.gb9;
import o.nv3;
import o.nw3;
import o.ou3;
import o.q63;
import o.rz6;
import o.y59;
/* loaded from: classes4.dex */
public final class c {
    public static final c a = new c();
    public static String b;

    public final void a(String str, nv3 nv3Var) {
        if (!TextUtils.isEmpty(str) && nv3Var != null) {
            cr3.c(str);
            String[] strArr = (String[]) new Regex("#").split(str, 0).toArray(new String[0]);
            if (strArr.length > 1) {
                str = Uri.decode(strArr[1]);
            }
            if (str != null) {
                nv3Var.t("continuation", str);
            }
        }
    }

    public final HttpGetRequest b(String str, String str2, String str3, a aVar) {
        cr3.f(aVar, "listYoutubeWebApiConfig");
        return q63.d(h(str2, str3, aVar), Uri.parse(aVar.g()).buildUpon().appendQueryParameter("key", aVar.c()).appendQueryParameter("prettyPrint", "false"));
    }

    public final HttpGetRequest c(String str, String str2, String str3, String str4, String str5) {
        Pair a2 = y59.a(str3, str4);
        if (TextUtils.isEmpty(str)) {
            str = "search_videos";
        }
        String e = e(str, (String) a2.second, (String) a2.first);
        a b2 = a.h.b();
        return q63.d(i(str2, e, str5, b2), Uri.parse(b2.g()).buildUpon().appendQueryParameter("key", b2.c()).appendQueryParameter("prettyPrint", "false"));
    }

    public final String d(String str) {
        String str2 = null;
        if (!gb9.h(str) || HttpProfile.c() != null) {
            return null;
        }
        String str3 = b;
        if (str3 != null && str3.length() > 0) {
            return b;
        }
        String h = q63.h(new HttpGetRequest.a().d("https://www.youtube.com/youtubei/v1/visitor_id?prettyPrint=false").c(f(a.h.a()).toString()).a(Headers.USER_AGENT, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36").a("origin", "https://www.youtube.com").a("referer", "https://www.youtube.com").a(SiteExtractLog.INFO_COOKIE, "SOCS=CAE=").b(), Integer.MAX_VALUE, true);
        if (h != null) {
            nv3 g = nw3.d(h).g();
            cr3.e(g, "parseJson(response).asJsonObject");
            av3 o2 = d89.o(g, "responseContext", "visitorData");
            if (o2 != null) {
                str2 = d89.D(o2);
            }
        }
        b = str2;
        return str2;
    }

    public final String e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case -710149494:
                if (!str.equals("search_all")) {
                    return "";
                }
                return fx6.e(str2);
            case 464812209:
                if (!str.equals("search_users")) {
                    return "";
                }
                return "EgIQAg==";
            case 1109403402:
                if (!str.equals("search_playlists")) {
                    return "";
                }
                return "EgIQAw==";
            case 1543628239:
                if (!str.equals("search_videos")) {
                    return "";
                }
                return rz6.a[rz6.d(str3)][rz6.c(str2)];
            default:
                return "";
        }
    }

    public final nv3 f(a aVar) {
        return g(aVar, null);
    }

    public final nv3 g(a aVar, String str) {
        nv3 nv3Var = new nv3();
        nv3 nv3Var2 = new nv3();
        nv3 nv3Var3 = new nv3();
        nv3Var3.t("clientName", aVar.a());
        nv3Var3.t("clientVersion", aVar.b());
        nv3Var3.t("originalUrl", aVar.e());
        nv3Var3.t("platform", aVar.f());
        if (!TextUtils.isEmpty(str)) {
            nv3Var3.t("visitorData", str);
        }
        nv3 nv3Var4 = new nv3();
        nv3Var4.q("lockedSafetyMode", aVar.d());
        nv3Var2.p(HostConfigType.CLIENT, nv3Var3);
        nv3Var2.p("user", nv3Var4);
        nv3 nv3Var5 = new nv3();
        nv3Var5.p("internalExperimentFlags", new ou3());
        nv3Var5.q("useSsl", Boolean.TRUE);
        dd8 dd8Var = dd8.a;
        nv3Var2.p(AdActivity.REQUEST_KEY_EXTRA, nv3Var5);
        nv3Var.p("context", nv3Var2);
        return nv3Var;
    }

    public final nv3 h(String str, String str2, a aVar) {
        Object m508constructorimpl;
        try {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(d(str));
        } catch (Throwable th) {
            Result.a aVar3 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = null;
        }
        nv3 g = g(aVar, (String) m508constructorimpl);
        if (TextUtils.isEmpty(str2)) {
            String queryParameter = Uri.parse(str).getQueryParameter("list");
            g.t("browseId", "VL" + queryParameter);
        } else {
            a(str2, g);
        }
        return g;
    }

    public final nv3 i(String str, String str2, String str3, a aVar) {
        nv3 f = f(aVar);
        if (TextUtils.isEmpty(str3)) {
            f.t("query", str);
            if (!TextUtils.isEmpty(str2)) {
                f.t(SnapAdConstants.KEY_PARAMS, str2);
            }
        } else {
            a(str3, f);
        }
        return f;
    }
}
