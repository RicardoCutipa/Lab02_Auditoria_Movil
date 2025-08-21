package com.snaptube.premium.search;

import android.net.Uri;
import android.os.SystemClock;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import o.dd8;
import o.i14;
import o.p34;
import o.pu6;
import o.tu2;
import o.vu2;
import o.yh;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class SearchHelper {
    public static ListPageResponse b;
    public static long c;
    public static final SearchHelper a = new SearchHelper();
    public static final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.search.SearchHelper$requestUrl$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            return Uri.parse("list/hotQuery").buildUpon().appendQueryParameter("showSearchHistory", "true").appendQueryParameter("showMusicChart", "true").build().toString();
        }
    });

    public static final void e() {
        p34 p34Var;
        rx.c d2;
        rx.c x0;
        rx.c W;
        d b2 = PhoenixApplication.B().b();
        if (b2 != null) {
            p34Var = b2.o();
        } else {
            p34Var = null;
        }
        p34 p34Var2 = p34Var;
        if (p34Var2 != null && (d2 = p34Var2.d(a.d(), null, 5, true, CacheControl.NO_CACHE)) != null && (x0 = d2.x0(pu6.d())) != null && (W = x0.W(yh.c())) != null) {
            ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.search.SearchHelper$requestSearchQueryCache$1
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ListPageResponse) obj);
                    return dd8.a;
                }

                public final void invoke(ListPageResponse listPageResponse) {
                    SearchHelper.a.f(listPageResponse);
                }
            });
        }
    }

    public final boolean b() {
        if (SystemClock.elapsedRealtime() - c <= 43200000) {
            return true;
        }
        return false;
    }

    public final ListPageResponse c() {
        if (b()) {
            return b;
        }
        return null;
    }

    public final String d() {
        return (String) d.getValue();
    }

    public final void f(ListPageResponse listPageResponse) {
        c = SystemClock.elapsedRealtime();
        b = listPageResponse;
    }
}
