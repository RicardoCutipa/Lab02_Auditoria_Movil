package o;

import com.snaptube.premium.search.plugin.YouTubeProtocol$Continuation;
import com.snaptube.search.SearchResult;
import java.util.Iterator;
/* loaded from: classes4.dex */
public abstract class pk0 {
    public static final /* synthetic */ nv3 a(ou3 ou3Var) {
        return c(ou3Var);
    }

    public static final void b(ou3 ou3Var, SearchResult.a aVar) {
        SearchResult.Entity entity;
        nv3 g;
        av3 v;
        nv3 g2;
        YouTubeProtocol$Continuation N;
        String X;
        cr3.f(ou3Var, "<this>");
        cr3.f(aVar, "builder");
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            av3 av3Var = (av3) it2.next();
            cr3.e(av3Var, "item");
            nv3 g3 = d89.g(av3Var);
            if (g3 != null) {
                entity = d89.O(g3, "search_videos");
            } else {
                entity = null;
            }
            if (entity != null) {
                aVar.f(entity);
            } else if (aVar.i() && (g = d89.g(av3Var)) != null && (v = g.v("continuationItemRenderer")) != null && (g2 = d89.g(v)) != null && (N = d89.N(g2, "compact_video")) != null && (X = d89.X(N)) != null) {
                aVar.m(X);
            }
        }
    }

    public static final nv3 c(ou3 ou3Var) {
        av3 v;
        nv3 g;
        String str;
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "this");
            nv3 g2 = d89.g((av3) next);
            if (g2 != null && (v = g2.v("tabRenderer")) != null && (g = d89.g(v)) != null) {
                av3 o2 = d89.o(g, "endpoint", "commandMetadata", "webCommandMetadata", "url");
                if (o2 != null) {
                    str = o2.k();
                } else {
                    str = null;
                }
                if (str != null && wq7.w(str, "videos", false, 2, null)) {
                    return g;
                }
            }
        }
        return null;
    }
}
