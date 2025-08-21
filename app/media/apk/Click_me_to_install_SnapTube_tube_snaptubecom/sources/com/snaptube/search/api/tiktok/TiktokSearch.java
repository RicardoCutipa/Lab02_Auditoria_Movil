package com.snaptube.search.api.tiktok;

import android.webkit.CookieManager;
import com.snaptube.base.http.exception.ResponseException;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.search.api.tiktok.TiktokSearch;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.b;
import o.cr3;
import o.ee5;
import o.hk6;
import o.i14;
import o.m28;
import o.nf1;
import o.nh7;
import o.pu6;
import o.s28;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.Retrofit;
import rx.c;
/* loaded from: classes4.dex */
public final class TiktokSearch {
    public static final a b = new a(null);
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.search.api.tiktok.TiktokSearch$apiService$2
        @Override // o.tu2
        public final m28 invoke() {
            Retrofit b2;
            TiktokSearch.a aVar = TiktokSearch.b;
            ee5 E = PhoenixApplication.B().E();
            cr3.e(E, "getInstance().okHttpClient");
            b2 = aVar.b(E);
            return (m28) b2.create(m28.class);
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Retrofit b(ee5 ee5Var) {
            Retrofit build = new Retrofit.Builder().baseUrl(nh7.d.h.a()).client(ee5Var).build();
            cr3.e(build, "Builder()\n        .baseU…pClient)\n        .build()");
            return build;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final SearchResult e(String str, TiktokSearch tiktokSearch, String str2, String str3, String str4) {
        String string;
        SearchResult i;
        cr3.f(str, "$offset");
        cr3.f(tiktokSearch, "this$0");
        cr3.f(str3, "$searchId");
        cr3.f(str4, "$language");
        if (cr3.a(str, "-1")) {
            return SearchResult.EMPTY;
        }
        m28 c = tiktokSearch.c();
        cr3.c(str2);
        Response<hk6> execute = c.a(str2, tiktokSearch.b(), str, str3, str4).execute();
        if (execute.isSuccessful()) {
            hk6 body = execute.body();
            if (body == null || (string = body.string()) == null || (i = new s28().i(str2, string)) == null) {
                return SearchResult.EMPTY;
            }
            return i;
        }
        throw new ResponseException(new Throwable(execute.message()), execute.code(), execute.message());
    }

    public final Map b() {
        HashMap hashMap = new HashMap();
        hashMap.put(Headers.USER_AGENT, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
        String cookie = CookieManager.getInstance().getCookie(nh7.d.h.a());
        if (cookie != null) {
            hashMap.put(SiteExtractLog.INFO_COOKIE, cookie);
        } else {
            TiktokSearch$buildHeadMap$2 tiktokSearch$buildHeadMap$2 = new tu2() { // from class: com.snaptube.search.api.tiktok.TiktokSearch$buildHeadMap$2
                @Override // o.tu2
                @NotNull
                public final Void invoke() {
                    throw new SearchException(SearchError.LOGGER, "cookie is empty");
                }
            };
        }
        return hashMap;
    }

    public final m28 c() {
        return (m28) this.a.getValue();
    }

    public final c d(final String str, final String str2, final String str3, final String str4) {
        cr3.f(str2, "offset");
        cr3.f(str3, "searchId");
        cr3.f(str4, "language");
        c x0 = c.K(new Callable() { // from class: o.v28
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SearchResult e;
                e = TiktokSearch.e(str2, this, str, str3, str4);
                return e;
            }
        }).x0(pu6.d());
        cr3.e(x0, "fromCallable {\n      if …scribeOn(Schedulers.io())");
        return x0;
    }
}
