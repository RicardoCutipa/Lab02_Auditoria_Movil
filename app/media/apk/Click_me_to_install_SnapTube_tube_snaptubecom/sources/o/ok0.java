package o;

import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.search.plugin.YouTubeProtocol$Continuation;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import com.snaptube.search.http.HttpProfile;
import java.util.List;
/* loaded from: classes4.dex */
public final class ok0 {
    public static final ok0 a = new ok0();

    public static final HttpGetRequest a(String str, String str2) {
        cr3.f(str, "url");
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().query(null).appendPath("videos").appendQueryParameter("pbj", "1").appendQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, MBridgeConstans.ENDCARD_URL_TYPE_PL).appendQueryParameter("sort", "dd");
        if (str2 != null) {
            List f = rz6.f(str2);
            if (f == null || f.size() != 2) {
                return null;
            }
            appendQueryParameter.appendQueryParameter("continuation", (String) f.get(1)).appendQueryParameter("itct", (String) f.get(0)).appendQueryParameter("ctoken", (String) f.get(1));
        }
        HttpGetRequest b = new HttpGetRequest.a().d(appendQueryParameter.build().toString()).a("User-Agent", "Mozilla/5.0 (Linux; Android 6.0; en-us; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36").b();
        HttpProfile.f().b(b);
        return b;
    }

    public static final SearchResult e(String str) {
        SearchResult d;
        cr3.f(str, "data");
        try {
            nv3 g = nw3.d(str).g();
            ok0 ok0Var = a;
            if (ok0Var.b(g)) {
                d = ok0Var.c(g);
            } else {
                d = ok0Var.d(g);
            }
            if (d == null) {
                return SearchResult.EMPTY;
            }
            return d;
        } catch (Throwable th) {
            throw new RuntimeException("parse response data failed. data: " + str, th);
        }
    }

    public final boolean b(av3 av3Var) {
        av3 av3Var2;
        nv3 g = d89.g(av3Var);
        av3 av3Var3 = null;
        if (g != null) {
            av3Var2 = d89.o(g, "response", "onResponseReceivedActions");
        } else {
            av3Var2 = null;
        }
        if (av3Var2 == null) {
            nv3 g2 = d89.g(av3Var);
            if (g2 != null) {
                av3Var3 = d89.o(g2, "response", "continuationContents");
            }
            if (av3Var3 == null) {
                return true;
            }
        }
        return false;
    }

    public final SearchResult c(nv3 nv3Var) {
        ou3 f;
        nv3 a2;
        av3 o2;
        ou3 f2;
        nv3 n;
        av3 v;
        nv3 g;
        av3 o3;
        ou3 f3;
        av3 o4;
        ou3 f4;
        YouTubeProtocol$Continuation M;
        String X;
        SearchResult.a aVar = new SearchResult.a();
        av3 o5 = d89.o(nv3Var, "response", "contents", "singleColumnBrowseResultsRenderer", "tabs");
        if (o5 == null || (f = d89.f(o5)) == null || (a2 = pk0.a(f)) == null || (o2 = d89.o(a2, "content", "sectionListRenderer", "contents")) == null || (f2 = d89.f(o2)) == null || (n = d89.n(f2, "itemSectionRenderer")) == null || (v = n.v("itemSectionRenderer")) == null || (g = d89.g(v)) == null || (o3 = d89.o(g, "contents")) == null || (f3 = d89.f(o3)) == null || f3.size() <= 0) {
            return null;
        }
        pk0.b(f3, aVar);
        if (aVar.i() && (o4 = d89.o(g, "continuations")) != null && (f4 = d89.f(o4)) != null && (M = d89.M(f4, "compact_video")) != null && (X = d89.X(M)) != null) {
            aVar.m(X);
        }
        return aVar.g();
    }

    public final SearchResult d(nv3 nv3Var) {
        ou3 ou3Var;
        ou3 f;
        av3 r;
        nv3 g;
        av3 o2;
        av3 o3;
        ou3 f2;
        YouTubeProtocol$Continuation M;
        String X;
        av3 o4 = d89.o(nv3Var, "response", "continuationContents", "itemSectionContinuation", "contents");
        if (o4 == null || (ou3Var = d89.f(o4)) == null) {
            av3 o5 = d89.o(nv3Var, "response", "onResponseReceivedActions");
            if (o5 != null && (f = d89.f(o5)) != null && (r = f.r(0)) != null && (g = d89.g(r)) != null && (o2 = d89.o(g, "appendContinuationItemsAction", "continuationItems")) != null) {
                ou3Var = d89.f(o2);
            } else {
                ou3Var = null;
            }
            if (ou3Var == null) {
                return null;
            }
        }
        if (ou3Var.size() <= 0) {
            return null;
        }
        SearchResult.a aVar = new SearchResult.a();
        pk0.b(ou3Var, aVar);
        if (aVar.i() && (o3 = d89.o(nv3Var, "response", "continuationContents", "itemSectionContinuation", "continuations")) != null && (f2 = d89.f(o3)) != null && (M = d89.M(f2, "compact_video")) != null && (X = d89.X(M)) != null) {
            aVar.m(X);
        }
        return aVar.g();
    }
}
