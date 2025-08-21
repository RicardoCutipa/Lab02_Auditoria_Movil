package com.snaptube.search.api.facebook;

import android.webkit.CookieManager;
import com.snaptube.base.http.exception.ServerException;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.search.api.facebook.FacebookRequester;
import com.snaptube.search.api.facebook.pojo.Variables;
import com.snaptube.search.api.facebook.pojo.a;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.b;
import o.cr3;
import o.ee5;
import o.g03;
import o.hk6;
import o.i14;
import o.nf1;
import o.pu2;
import o.pu6;
import o.qp2;
import o.rz3;
import o.tu2;
import o.vc2;
import o.vu2;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import rx.c;
/* loaded from: classes4.dex */
public final class FacebookRequester {
    public static final a b = new a(null);
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookRequester$apiService$2
        @Override // o.tu2
        public final vc2 invoke() {
            Retrofit b2;
            FacebookRequester.a aVar = FacebookRequester.b;
            ee5 E = PhoenixApplication.B().E();
            cr3.e(E, "getInstance().okHttpClient");
            b2 = aVar.b(E);
            return (vc2) b2.create(vc2.class);
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Retrofit b(ee5 ee5Var) {
            Retrofit build = new Retrofit.Builder().baseUrl("https://www.facebook.com").addConverterFactory(GsonConverterFactory.create()).client(ee5Var).build();
            cr3.e(build, "Builder()\n        .baseU…pClient)\n        .build()");
            return build;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final com.snaptube.search.api.facebook.pojo.a g(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (com.snaptube.search.api.facebook.pojo.a) vu2Var.invoke(obj);
    }

    public final HashMap c() {
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
        hashMap.put(HttpHeader.KEY_COOKIE, CookieManager.getInstance().getCookie("https://www.facebook.com"));
        hashMap.put("Sec-Fetch-Site", "same-origin");
        String format = String.format("%s,en;q=0.9", Arrays.copyOf(new Object[]{rz3.a()}, 1));
        cr3.e(format, "format(...)");
        hashMap.put(HttpHeader.KEY_ACCEPT_LANGUAGE, format);
        return hashMap;
    }

    public final vc2 d() {
        return (vc2) this.a.getValue();
    }

    public final com.snaptube.search.api.facebook.pojo.a e(String str, String str2, String str3) {
        HashMap c = c();
        String e = g03.e(Variables.Companion.a(str, str3));
        String str4 = null;
        qp2.a a2 = new qp2.a(null, 1, null).a("__a", "1").a("fb_dtsg", str2).a("doc_id", "6922557867871940");
        cr3.e(e, "variablesJson");
        qp2 c2 = a2.a("variables", e).c();
        ProductionEnv.d("FacebookRequester", ">> variables = " + e);
        Response<hk6> execute = d().a(c, c2).execute();
        if (execute.isSuccessful()) {
            hk6 body = execute.body();
            if (body != null) {
                str4 = body.string();
            }
            ProductionEnv.d("FacebookRequester", ">> response = " + str4);
            return FacebookParseUtil.a.h(str4);
        }
        throw new ServerException(execute.code(), execute.message());
    }

    public final c f(final String str, final String str2, boolean z) {
        c b2 = FacebookSessionStore.a.b(z);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.search.api.facebook.FacebookRequester$requestSearch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final a invoke(@Nullable Map<String, String> map) {
                a e;
                String f = FacebookSessionStore.a.f();
                if (map != null && f != null) {
                    e = FacebookRequester.this.e(str, f, str2);
                    return e;
                }
                return a.d.a();
            }
        };
        c x0 = b2.S(new pu2() { // from class: o.ad2
            @Override // o.pu2
            public final Object call(Object obj) {
                com.snaptube.search.api.facebook.pojo.a g;
                g = FacebookRequester.g(vu2.this, obj);
                return g;
            }
        }).x0(pu6.d());
        cr3.e(x0, "fun requestSearch(\n    k…beOn(Schedulers.io())\n  }");
        return x0;
    }
}
