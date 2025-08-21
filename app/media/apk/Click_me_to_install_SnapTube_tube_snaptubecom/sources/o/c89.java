package o;

import com.snaptube.premium.search.plugin.YouTubeProtocol$Continuation;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.proto.PlaylistRichHeader;
import com.wandoujia.em.common.proto.SingleHeroMix;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class c89 {
    public static final c89 a;
    public static final String b;

    static {
        c89 c89Var = new c89();
        a = c89Var;
        String simpleName = c89Var.getClass().getSimpleName();
        cr3.e(simpleName, "this::class.java.simpleName");
        b = simpleName;
    }

    public static final SearchResult n(String str, String str2, String str3) {
        SearchResult searchResult;
        cr3.f(str, "type");
        cr3.f(str2, "data");
        if (cr3.a(str, "search_all")) {
            return a.i(str, str2);
        }
        try {
            nv3 g = nw3.d(str2).g();
            c89 c89Var = a;
            SearchResult m = c89Var.m(str, g, c89Var.e(g));
            if (cr3.a(str, "search_videos") && str3 != null && str3.length() != 0) {
                if (m != null) {
                    searchResult = dz6.a(m, str3);
                } else {
                    searchResult = null;
                }
                m = searchResult;
            }
            if (m == null) {
                return SearchResult.EMPTY;
            }
            return m;
        } catch (Throwable th) {
            throw new RuntimeException("parse response data failed. data: " + str2, th);
        }
    }

    public final void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new SearchException(SearchError.PARSE_ERROR, str);
    }

    public final av3 b(nv3 nv3Var) {
        av3 o2 = d89.o(nv3Var, "response", "continuationContents", "itemSectionContinuation", "contents");
        if (o2 == null) {
            av3 t = d89.t(d89.u(nv3Var), "contents", "itemSectionRenderer", "contents");
            if (t == null) {
                return d89.t(d89.u(nv3Var), "onResponseReceivedCommands", "continuationItems", "itemSectionRenderer", "contents");
            }
            return t;
        }
        return o2;
    }

    public final av3 c(nv3 nv3Var) {
        av3 o2 = d89.o(nv3Var, "response", "continuationContents", "itemSectionContinuation", "continuations");
        if (o2 == null) {
            return d89.t(d89.u(nv3Var), "contents", "itemSectionRenderer", "continuations");
        }
        return o2;
    }

    public final boolean d(av3 av3Var) {
        if (d89.t(d89.u(av3Var), "contents", "primaryContents") != null) {
            return true;
        }
        return false;
    }

    public final boolean e(av3 av3Var) {
        av3 av3Var2;
        nv3 g = d89.g(av3Var);
        if (g == null || (av3Var2 = d89.o(g, "response", "contents")) == null) {
            nv3 g2 = d89.g(av3Var);
            if (g2 != null) {
                av3Var2 = d89.o(g2, "contents");
            } else {
                av3Var2 = null;
            }
        }
        if (av3Var2 != null) {
            return true;
        }
        return false;
    }

    public final SearchResult f(String str, nv3 nv3Var) {
        nv3 nv3Var2;
        av3 av3Var;
        ou3<av3> ou3Var;
        String str2;
        nv3 nv3Var3;
        av3 av3Var2;
        SearchResult.Entity Q;
        av3 o2;
        av3 t;
        av3 o3;
        nv3 q;
        YouTubeProtocol$Continuation N;
        av3 v;
        nv3 g;
        av3 v2;
        ou3<av3> f;
        SearchResult.Entity O;
        SearchResult.a aVar = new SearchResult.a();
        ArrayList arrayList = new ArrayList();
        av3 t2 = d89.t(d89.u(nv3Var), "contents", "secondaryContents");
        c89 c89Var = a;
        c89Var.l(t2, arrayList);
        av3 t3 = d89.t(d89.u(nv3Var), "contents", "primaryContents", "sectionListRenderer");
        c89Var.a(t3, "sectionListRenderer is null");
        if (t3 != null) {
            nv3Var2 = d89.g(t3);
        } else {
            nv3Var2 = null;
        }
        c89Var.a(nv3Var2, "sectionListRenderer is not object");
        if (nv3Var2 != null) {
            av3Var = nv3Var2.v("contents");
        } else {
            av3Var = null;
        }
        c89Var.a(av3Var, "contents is null");
        if (av3Var != null) {
            ou3Var = d89.f(av3Var);
        } else {
            ou3Var = null;
        }
        int i = 0;
        if (ou3Var != null) {
            for (av3 av3Var3 : ou3Var) {
                cr3.e(av3Var3, "e");
                nv3 g2 = d89.g(av3Var3);
                if (g2 != null && (v = g2.v("itemSectionRenderer")) != null && (g = d89.g(v)) != null && (v2 = g.v("contents")) != null && (f = d89.f(v2)) != null) {
                    for (av3 av3Var4 : f) {
                        cr3.e(av3Var4, "it");
                        nv3 g3 = d89.g(av3Var4);
                        if (g3 != null && (O = d89.O(g3, str)) != null) {
                            arrayList.add(O);
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        if (ou3Var != null && (q = d89.q(ou3Var, "continuationItemRenderer")) != null && (N = d89.N(q, str)) != null) {
            str2 = d89.X(N);
        } else {
            str2 = null;
        }
        if (nv3Var2 != null && (o3 = d89.o(nv3Var2, "subMenu", "searchSubMenuRenderer")) != null) {
            nv3Var3 = d89.g(o3);
        } else {
            nv3Var3 = null;
        }
        if (nv3Var3 != null) {
            av3Var2 = nv3Var3.v("groups");
        } else {
            av3Var2 = null;
        }
        if (av3Var2 == null) {
            nv3 g4 = d89.g(d89.u(nv3Var));
            if (g4 != null && (o2 = d89.o(g4, "header", "searchHeaderRenderer", "searchFilterButton")) != null && (t = d89.t(o2, "popup", "searchFilterOptionsDialogRenderer")) != null) {
                nv3Var3 = d89.g(t);
            } else {
                nv3Var3 = null;
            }
        }
        if (nv3Var3 != null && (Q = d89.Q(nv3Var3)) != null) {
            arrayList.add(Q);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return aVar.k(arrayList).m(str2).l(i).g();
    }

    public final SearchResult g(String str, nv3 nv3Var) {
        ou3 ou3Var;
        String str2;
        av3 o2;
        ou3<av3> f;
        SearchResult.Entity O;
        YouTubeProtocol$Continuation N;
        SearchResult.a aVar = new SearchResult.a();
        ArrayList arrayList = new ArrayList();
        av3 t = d89.t(d89.u(nv3Var), "onResponseReceivedCommands", "continuationItems");
        c89 c89Var = a;
        c89Var.a(t, "continuationItems is null");
        if (t != null) {
            ou3Var = d89.f(t);
        } else {
            ou3Var = null;
        }
        c89Var.a(ou3Var, "continuationItems is not jsonArray");
        if (ou3Var != null) {
            nv3 q = d89.q(ou3Var, "continuationItemRenderer");
            if (q != null && (N = d89.N(q, str)) != null) {
                str2 = d89.X(N);
            } else {
                str2 = null;
            }
            nv3 q2 = d89.q(ou3Var, "itemSectionRenderer");
            if (q2 != null && (o2 = d89.o(q2, "contents")) != null && (f = d89.f(o2)) != null) {
                for (av3 av3Var : f) {
                    cr3.e(av3Var, "it");
                    nv3 g = d89.g(av3Var);
                    if (g != null && (O = d89.O(g, str)) != null) {
                        arrayList.add(O);
                    }
                }
            }
        } else {
            str2 = null;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return aVar.k(arrayList).m(str2).g();
    }

    public final SearchResult h(String str, nv3 nv3Var, boolean z) {
        if (z) {
            try {
                return f(str, nv3Var);
            } catch (Exception e) {
                try {
                    return g(str, nv3Var);
                } catch (Exception e2) {
                    throw new SearchException(SearchError.PARSE_ERROR, t18.a(e2.getMessage(), e));
                }
            }
        }
        try {
            return g(str, nv3Var);
        } catch (Exception e3) {
            try {
                return f(str, nv3Var);
            } catch (Exception e4) {
                throw new SearchException(SearchError.PARSE_ERROR, t18.a(e4.getMessage(), e3));
            }
        }
    }

    public final SearchResult i(String str, String str2) {
        nv3 g;
        try {
            av3 d = nw3.d(str2);
            if (d.l()) {
                g = d.f().r(1).g();
            } else {
                g = d.g();
            }
            cr3.e(g, "element");
            SearchResult h = h(str, g, d(g));
            if (h == null) {
                SearchResult searchResult = SearchResult.EMPTY;
                cr3.e(searchResult, "EMPTY");
                return searchResult;
            }
            return h;
        } catch (Throwable th) {
            throw new RuntimeException("parse response data failed. data: " + str2, th);
        }
    }

    public final SearchResult j(String str, nv3 nv3Var) {
        ou3 ou3Var;
        String str2;
        nv3 q;
        YouTubeProtocol$Continuation N;
        List<nv3> p;
        String str3;
        ou3 f;
        YouTubeProtocol$Continuation M;
        ou3<av3> f2;
        SearchResult.Entity O;
        nv3 q2;
        ou3 f3;
        List<nv3> p2;
        ou3<av3> f4;
        SearchResult.Entity O2;
        ou3 f5;
        YouTubeProtocol$Continuation M2;
        SearchResult.a aVar = new SearchResult.a();
        ArrayList arrayList = new ArrayList();
        av3 o2 = d89.o(nv3Var, "response", "contents", "sectionListRenderer", "contents");
        if (o2 == null && (o2 = d89.o(nv3Var, "contents", "sectionListRenderer", "contents")) == null) {
            av3 o3 = d89.o(nv3Var, "response", "contents", "sectionRenderer", "contents");
            if (o3 == null) {
                o2 = d89.o(nv3Var, "contents", "sectionRenderer", "contents");
                if (o2 == null) {
                    o2 = d89.t(d89.u(nv3Var), "contents", "sectionListRenderer", "contents");
                }
            } else {
                o2 = o3;
            }
        }
        c89 c89Var = a;
        c89Var.a(o2, "sectionListRenderer is null");
        if (o2 != null) {
            ou3Var = d89.f(o2);
        } else {
            ou3Var = null;
        }
        c89Var.a(ou3Var, " sectionListRenderer is not array");
        if (cr3.a("search_videos", str) && ou3Var != null && (q2 = d89.q(ou3Var, "itemSectionRenderer")) != null) {
            av3 o4 = d89.o(q2, "continuations");
            if (o4 != null && (f5 = d89.f(o4)) != null && (M2 = d89.M(f5, str)) != null) {
                str2 = d89.X(M2);
            } else {
                str2 = null;
            }
            av3 o5 = d89.o(q2, "contents");
            if (o5 != null && (f3 = d89.f(o5)) != null && (p2 = d89.p(f3, "shelfRenderer")) != null) {
                for (nv3 nv3Var2 : p2) {
                    av3 o6 = d89.o(nv3Var2, "content", "verticalListRenderer", "items");
                    if (o6 != null && (f4 = d89.f(o6)) != null) {
                        for (av3 av3Var : f4) {
                            cr3.e(av3Var, "item");
                            nv3 g = d89.g(av3Var);
                            if (g != null && (O2 = d89.O(g, str)) != null) {
                                arrayList.add(O2);
                            }
                        }
                    }
                }
            }
        } else {
            str2 = null;
        }
        boolean z = false;
        if (arrayList.size() <= 0 && ou3Var != null && (p = d89.p(ou3Var, "itemSectionRenderer")) != null) {
            for (nv3 nv3Var3 : p) {
                ArrayList arrayList2 = new ArrayList();
                av3 o7 = d89.o(nv3Var3, "contents");
                if (o7 != null && (f2 = d89.f(o7)) != null) {
                    for (av3 av3Var2 : f2) {
                        cr3.e(av3Var2, "item");
                        nv3 g2 = d89.g(av3Var2);
                        if (g2 != null && g2.z("messageRenderer")) {
                            z = true;
                        } else if (g2 != null && (O = d89.O(g2, str)) != null) {
                            arrayList2.add(O);
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    av3 o8 = d89.o(nv3Var3, "continuations");
                    if (o8 != null && (f = d89.f(o8)) != null && (M = d89.M(f, str)) != null) {
                        str3 = d89.X(M);
                    } else {
                        str3 = null;
                    }
                    str2 = str3;
                }
            }
        }
        if (str2 == null || str2.length() == 0) {
            if (ou3Var != null && (q = d89.q(ou3Var, "continuationItemRenderer")) != null && (N = d89.N(q, str)) != null) {
                str2 = d89.X(N);
            } else {
                str2 = null;
            }
        }
        if (arrayList.size() <= 0) {
            if (z) {
                return null;
            }
            throw new SearchException(SearchError.PARSE_ERROR, "entities is empty, extract failed");
        }
        return aVar.k(arrayList).m(str2).g();
    }

    public final SearchResult k(String str, nv3 nv3Var) {
        ou3<av3> ou3Var;
        String str2;
        nv3 g;
        YouTubeProtocol$Continuation N;
        ou3 f;
        YouTubeProtocol$Continuation M;
        SearchResult.Entity O;
        SearchResult.a aVar = new SearchResult.a();
        av3 b2 = b(nv3Var);
        c89 c89Var = a;
        c89Var.a(b2, "sectionListRenderer is null");
        String str3 = null;
        if (b2 != null) {
            ou3Var = d89.f(b2);
        } else {
            ou3Var = null;
        }
        c89Var.a(ou3Var, "sectionListRenderer is not array");
        if (ou3Var == null) {
            return null;
        }
        if (ou3Var.size() > 0) {
            boolean z = false;
            for (av3 av3Var : ou3Var) {
                cr3.e(av3Var, "item");
                nv3 g2 = d89.g(av3Var);
                if (g2 != null && g2.z("messageRenderer")) {
                    z = true;
                } else if (g2 != null && (O = d89.O(g2, str)) != null) {
                    aVar.f(O);
                }
            }
            if (z) {
                return null;
            }
            av3 c = c(nv3Var);
            if (c != null && (f = d89.f(c)) != null && (M = d89.M(f, "compact_video")) != null) {
                str2 = d89.X(M);
            } else {
                str2 = null;
            }
            if (str2 == null || str2.length() == 0) {
                av3 t = d89.t(d89.u(nv3Var), "onResponseReceivedCommands", "continuationItems", "continuationItemRenderer");
                if (t != null && (g = d89.g(t)) != null && (N = d89.N(g, str)) != null) {
                    str3 = d89.X(N);
                }
                str2 = str3;
            }
            aVar.m(str2);
            return aVar.g();
        }
        throw new SearchException(SearchError.PARSE_ERROR, "contents of sectionListRenderer is empty");
    }

    public final void l(av3 av3Var, ArrayList arrayList) {
        SearchResult.Entity entity;
        ou3 ou3Var;
        SearchResult.Entity entity2;
        av3 t;
        nv3 g;
        SearchResult.Entity K;
        int i;
        SearchResult.Entity i2;
        av3 t2;
        nv3 g2;
        av3 t3;
        av3 t4;
        nv3 g3;
        SingleHeroMix singleHeroMix = null;
        if (av3Var != null && (t4 = d89.t(av3Var, "contents", "header", "watchCardRichHeaderRenderer")) != null && (g3 = d89.g(t4)) != null) {
            entity = d89.c0(g3);
        } else {
            entity = null;
        }
        if (av3Var != null && (t3 = d89.t(av3Var, "contents", "sections", "items")) != null) {
            ou3Var = d89.f(t3);
        } else {
            ou3Var = null;
        }
        if (av3Var != null && (t2 = d89.t(av3Var, "contents", "callToAction", "watchCardHeroVideoRenderer")) != null && (g2 = d89.g(t2)) != null) {
            entity2 = d89.S(g2);
        } else {
            entity2 = null;
        }
        if (entity != null && entity.isPlaylistRichHeader()) {
            PlaylistRichHeader playlistRichHeader = entity.getPlaylistRichHeader();
            if (entity2 != null) {
                singleHeroMix = entity2.getSingleHeroMix();
            }
            if (ou3Var != null) {
                i = ou3Var.size();
            } else {
                i = 0;
            }
            i2 = d89.i(playlistRichHeader, singleHeroMix, i);
            if (i2 != null) {
                arrayList.add(i2);
            }
        } else {
            if (entity != null) {
                arrayList.add(entity);
            }
            if (entity2 != null) {
                arrayList.add(entity2);
            }
        }
        if (av3Var != null && (t = d89.t(av3Var, "contents", "sections", "horizontalCardListRenderer")) != null && (g = d89.g(t)) != null && (K = d89.K(g)) != null) {
            arrayList.add(K);
        }
    }

    public final SearchResult m(String str, nv3 nv3Var, boolean z) {
        if (z) {
            try {
                return j(str, nv3Var);
            } catch (Exception unused) {
                return k(str, nv3Var);
            }
        }
        try {
            return k(str, nv3Var);
        } catch (Exception unused2) {
            return j(str, nv3Var);
        }
    }
}
