package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.premium.search.plugin.YouTubeProtocol$Continuation;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import com.snaptube.search.http.HttpProfile;
import com.wandoujia.em.common.proto.PlayInfo;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class kw5 {
    public static final kw5 a = new kw5();

    public static final HttpGetRequest a(String str, String str2) {
        String str3;
        cr3.f(str, "url");
        Uri parse = Uri.parse(str);
        Uri.Builder buildUpon = parse.buildUpon();
        if (TextUtils.equals(parse.getPath(), "/playlist")) {
            buildUpon.query(null).appendQueryParameter("list", parse.getQueryParameter("list"));
        }
        if (!TextUtils.isEmpty(parse.getQueryParameter("playnext"))) {
            buildUpon.appendQueryParameter("playnext", "1");
        }
        buildUpon.appendQueryParameter("pbj", "1");
        if (str2 != null) {
            List f = rz6.f(str2);
            if (f == null || f.size() != 2) {
                return null;
            }
            buildUpon.appendQueryParameter("continuation", (String) f.get(1)).appendQueryParameter("itct", (String) f.get(0)).appendQueryParameter("ctoken", (String) f.get(1));
        }
        kw5 kw5Var = a;
        cr3.e(parse, "uri");
        if (kw5Var.d(parse)) {
            str3 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36";
        } else {
            str3 = "Mozilla/5.0 (Linux; Android 6.0; en-us; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36";
        }
        HttpProfile g = HttpProfile.g(str3);
        HttpGetRequest.a aVar = new HttpGetRequest.a();
        aVar.d(buildUpon.build().toString());
        aVar.a("User-Agent", str3);
        if (g.i()) {
            aVar.a(SiteExtractLog.INFO_COOKIE, CookieManager.getInstance().getCookie("https://youtube.com"));
        }
        HttpGetRequest b = aVar.b();
        g.b(b);
        return b;
    }

    public static final SearchResult h(String str) {
        SearchResult g;
        ou3 f;
        nv3 n;
        av3 v;
        nv3 g2;
        String str2;
        cr3.f(str, "data");
        try {
            nv3 g3 = nw3.d(str).g();
            kw5 kw5Var = a;
            if (kw5Var.c(g3)) {
                g = kw5Var.f(g3);
            } else {
                g = kw5Var.g(g3);
            }
            if (g == null) {
                g = kw5Var.e(str);
            }
            if (g != null && g.isResultEmpty()) {
                av3 o2 = d89.o(g3, "alerts");
                String str3 = null;
                if (o2 != null && (f = d89.f(o2)) != null && (n = d89.n(f, "alertRenderer")) != null && (v = n.v("alertRenderer")) != null && (g2 = d89.g(v)) != null) {
                    av3 v2 = g2.v("type");
                    if (v2 != null) {
                        cr3.e(v2, "get(\"type\")");
                        str2 = d89.D(v2);
                    } else {
                        str2 = null;
                    }
                    if (cr3.a(str2, "ERROR")) {
                        SearchError searchError = SearchError.PARSE_ERROR;
                        av3 v3 = g2.v("text");
                        if (v3 != null) {
                            cr3.e(v3, "get(\"text\")");
                            str3 = d89.D(v3);
                        }
                        throw new SearchException(searchError, "alert error: " + str3);
                    }
                }
                if (!TextUtils.isEmpty(g.getNextOffset())) {
                    g = g.buildUpon().m(null).g();
                }
            }
            if (g == null) {
                return SearchResult.EMPTY;
            }
            return g;
        } catch (Throwable unused) {
            return a.e(str);
        }
    }

    public final nv3 b(String str) {
        av3 d = nw3.d(str);
        nv3 nv3Var = null;
        if (d.n()) {
            if (d.g().z("response")) {
                nv3Var = d.g();
            }
        } else if (d.l()) {
            ou3<av3> f = d.f();
            cr3.e(f, "root.asJsonArray");
            for (av3 av3Var : f) {
                if (av3Var.g().z("response")) {
                    nv3Var = av3Var.g();
                }
            }
        }
        if (nv3Var == null) {
            nv3 g = d.g();
            cr3.e(g, "root.asJsonObject");
            return g;
        }
        return nv3Var;
    }

    public final boolean c(av3 av3Var) {
        av3 av3Var2;
        av3 av3Var3;
        nv3 g = d89.g(av3Var);
        av3 av3Var4 = null;
        if (g != null) {
            av3Var2 = d89.o(g, "response", "onResponseReceivedActions");
        } else {
            av3Var2 = null;
        }
        if (av3Var2 == null) {
            nv3 g2 = d89.g(av3Var);
            if (g2 != null) {
                av3Var3 = d89.o(g2, "response", "continuationContents");
            } else {
                av3Var3 = null;
            }
            if (av3Var3 == null) {
                nv3 g3 = d89.g(av3Var);
                if (g3 != null) {
                    av3Var4 = d89.o(g3, "onResponseReceivedActions");
                }
                if (av3Var4 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d(Uri uri) {
        String host = uri.getHost();
        if (host == null || host.length() == 0) {
            return false;
        }
        return StringsKt__StringsKt.R("https://www.youtube.com", host, false, 2, null);
    }

    public final SearchResult e(String str) {
        int i;
        boolean z;
        String str2;
        Video video;
        List<VideoEpisode> videoEpisodesList;
        VideoEpisode videoEpisode;
        List<PlayInfo> playInfosList;
        PlayInfo playInfo;
        ou3<av3> f;
        ou3<av3> f2;
        av3 v;
        nv3 g;
        SearchResult.Entity j0;
        ou3<av3> f3;
        av3 v2;
        nv3 g2;
        SearchResult.Entity j02;
        ou3<av3> f4;
        av3 v3;
        nv3 g3;
        YouTubeProtocol$Continuation N;
        String X;
        av3 v4;
        nv3 g4;
        SearchResult.Entity j03;
        nv3 g5;
        SearchResult.Entity a0;
        nv3 b = b(str);
        SearchResult.a aVar = new SearchResult.a();
        av3 t = d89.t(d89.u(b), "sidebar", "playlistSidebarPrimaryInfoRenderer");
        if (t != null && (g5 = d89.g(t)) != null && (a0 = d89.a0(g5)) != null) {
            aVar.f(a0);
        }
        av3 t2 = d89.t(d89.u(b), "contents", "tabRenderer", "sectionListRenderer", "itemSectionRenderer", "playlistVideoListRenderer", "contents");
        if (t2 == null) {
            t2 = d89.t(d89.u(b), "onResponseReceivedActions", "continuationItems");
        }
        if (t2 != null && (f4 = d89.f(t2)) != null) {
            for (av3 av3Var : f4) {
                cr3.e(av3Var, "e");
                nv3 g6 = d89.g(av3Var);
                if (g6 != null && (v4 = g6.v("playlistVideoRenderer")) != null && (g4 = d89.g(v4)) != null && (j03 = d89.j0(g4)) != null) {
                    aVar.f(j03);
                }
                nv3 g7 = d89.g(av3Var);
                if (g7 != null && (v3 = g7.v("continuationItemRenderer")) != null && (g3 = d89.g(v3)) != null && (N = d89.N(g3, "compact_video")) != null && (X = d89.X(N)) != null) {
                    aVar.m(X);
                }
            }
        }
        av3 t3 = d89.t(d89.u(b), "playlist", "contents");
        if (t3 != null && (f3 = d89.f(t3)) != null) {
            for (av3 av3Var2 : f3) {
                cr3.e(av3Var2, "e");
                nv3 g8 = d89.g(av3Var2);
                if (g8 != null && (v2 = g8.v("playlistPanelVideoRenderer")) != null && (g2 = d89.g(v2)) != null && (j02 = d89.j0(g2)) != null) {
                    aVar.f(j02);
                }
            }
        }
        av3 t4 = d89.t(d89.u(b), "tabs", "sectionListRenderer", "contents");
        if (t4 != null && (f = d89.f(t4)) != null) {
            for (av3 av3Var3 : f) {
                cr3.e(av3Var3, "e");
                av3 t5 = d89.t(av3Var3, "contents");
                if (t5 != null && (f2 = d89.f(t5)) != null) {
                    for (av3 av3Var4 : f2) {
                        cr3.e(av3Var4, "v");
                        nv3 g9 = d89.g(av3Var4);
                        if (g9 != null && (v = g9.v("videoRenderer")) != null && (g = d89.g(v)) != null && (j0 = d89.j0(g)) != null) {
                            aVar.f(j0);
                        }
                    }
                }
            }
        }
        List h = aVar.h();
        boolean z2 = false;
        if (h != null) {
            i = h.size();
        } else {
            i = 0;
        }
        if (i >= 2) {
            List h2 = aVar.h();
            cr3.e(h2, "builder.entities");
            SearchResult.Entity entity = (SearchResult.Entity) CollectionsKt___CollectionsKt.a0(h2);
            List h3 = aVar.h();
            cr3.e(h3, "builder.entities");
            SearchResult.Entity entity2 = (SearchResult.Entity) CollectionsKt___CollectionsKt.l0(h3);
            if (entity != null && entity.isPlaylistInfo()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String author = entity.getPlaylistInfo().getAuthor();
                if ((author == null || author.length() == 0) ? true : true) {
                    PlaylistInfo playlistInfo = entity.getPlaylistInfo();
                    if (entity2 != null && (video = entity2.getVideo()) != null && (videoEpisodesList = video.getVideoEpisodesList()) != null && (videoEpisode = (VideoEpisode) CollectionsKt___CollectionsKt.a0(videoEpisodesList)) != null && (playInfosList = videoEpisode.getPlayInfosList()) != null && (playInfo = (PlayInfo) CollectionsKt___CollectionsKt.a0(playInfosList)) != null) {
                        str2 = playInfo.getProvider();
                    } else {
                        str2 = null;
                    }
                    playlistInfo.setAuthor(str2);
                }
            }
        }
        return aVar.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
        if (r6 != null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.search.SearchResult f(o.nv3 r9) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.kw5.f(o.nv3):com.snaptube.search.SearchResult");
    }

    public final SearchResult g(nv3 nv3Var) {
        ou3 ou3Var;
        ou3 f;
        av3 r;
        nv3 g;
        av3 o2;
        av3 o3;
        ou3 f2;
        YouTubeProtocol$Continuation M;
        String X;
        SearchResult.a aVar = new SearchResult.a();
        av3 o4 = d89.o(nv3Var, "response", "continuationContents", "playlistVideoListContinuation", "contents");
        if (o4 == null) {
            o4 = d89.o(nv3Var, "continuationContents", "playlistVideoListContinuation", "contents");
        }
        if (o4 == null || (ou3Var = d89.f(o4)) == null) {
            av3 o5 = d89.o(nv3Var, "response", "onResponseReceivedActions");
            if (o5 == null) {
                o5 = d89.o(nv3Var, "onResponseReceivedActions");
            }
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
        pk0.b(ou3Var, aVar);
        if (aVar.i() && d89.o(nv3Var, "response", "continuationContents", "playlistVideoListContinuation", "continuations") == null && (o3 = d89.o(nv3Var, "continuationContents", "playlistVideoListContinuation", "continuations")) != null && (f2 = d89.f(o3)) != null && (M = d89.M(f2, "compact_video")) != null && (X = d89.X(M)) != null) {
            aVar.m(X);
        }
        return aVar.g();
    }
}
