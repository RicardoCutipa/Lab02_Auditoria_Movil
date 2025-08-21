package com.snaptube.search.api.facebook;

import android.webkit.CookieManager;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.api.facebook.FacebookSessionStore;
import com.snaptube.search.http.HttpProfile;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.ProtocolException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.b;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.di6;
import o.ee5;
import o.gk6;
import o.hk6;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes4.dex */
public final class FacebookSessionStore {
    public static final FacebookSessionStore a = new FacebookSessionStore();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookSessionStore$sessionMap$2
        @Override // o.tu2
        @NotNull
        public final HashMap<String, String> invoke() {
            return new HashMap<>();
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookSessionStore$okHttpClient$2
        @Override // o.tu2
        public final ee5 invoke() {
            return PhoenixApplication.B().E();
        }
    });

    public static final Map c(boolean z) {
        if (z) {
            return a.j();
        }
        FacebookSessionStore facebookSessionStore = a;
        String i = facebookSessionStore.i();
        if (i == null) {
            return null;
        }
        String f = facebookSessionStore.f();
        if (cr3.a((String) facebookSessionStore.h().get("c_user"), i) && f != null) {
            ProductionEnv.d("FacebookSessionStore", "checkSession currentUserId = lastUserId not update");
            return facebookSessionStore.h();
        }
        return facebookSessionStore.j();
    }

    public final c b(final boolean z) {
        c K = c.K(new Callable() { // from class: o.bd2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map c2;
                c2 = FacebookSessionStore.c(z);
                return c2;
            }
        });
        cr3.e(K, "fromCallable {\n      if …    updateSession()\n    }");
        return K;
    }

    public final void d() {
        h().clear();
    }

    public final String e(String str) {
        Matcher matcher = Pattern.compile("\\\"DTSGInitData\\\"\\s*,\\s*\\[\\]\\s*,\\s*\\{\\s*\\\"token\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"").matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            ProductionEnv.d("FacebookSessionStore", "findDtsg matcher fbDtsg = " + group);
            return group;
        }
        int c0 = StringsKt__StringsKt.c0(StringsKt__StringsKt.a1(str).toString(), "\"DTSGInitialData\":{\"token\":\"", 0, false, 6, null);
        if (c0 != -1) {
            String substring = str.substring(c0 + 28);
            cr3.e(substring, "substring(...)");
            int c02 = StringsKt__StringsKt.c0(substring, "\"", 0, false, 6, null);
            if (c02 != -1) {
                String substring2 = substring.substring(0, c02);
                cr3.e(substring2, "substring(...)");
                ProductionEnv.d("FacebookSessionStore", "findDtsg substring fbDtsg = " + substring2);
                return substring2;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        return (String) h().get("fb_dtsg");
    }

    public final ee5 g() {
        return (ee5) c.getValue();
    }

    public final HashMap h() {
        return (HashMap) b.getValue();
    }

    public final String i() {
        String str = (String) HttpProfile.j(CookieManager.getInstance().getCookie("https://www.facebook.com")).get("c_user");
        ProductionEnv.d("FacebookSessionStore", "getUserIdFromCookie =  " + str);
        return str;
    }

    public final Map j() {
        String cookie = CookieManager.getInstance().getCookie("https://www.facebook.com");
        di6.a a2 = new di6.a().s("https://www.facebook.com").a("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36").a("sec-fetch-mode", "navigate").a("sec-fetch-dest", "document");
        cr3.e(cookie, SiteExtractLog.INFO_COOKIE);
        di6.a a3 = a2.a(HttpHeader.KEY_COOKIE, cookie);
        ProductionEnv.d("FacebookSessionStore", "updateSession requestBuilder cookie = " + cookie);
        try {
            gk6 execute = FirebasePerfOkHttpClient.execute(g().a(a3.b()));
            String str = null;
            if (execute.isSuccessful()) {
                hk6 a4 = execute.a();
                if (a4 != null) {
                    str = a4.string();
                }
                ProductionEnv.d("FacebookSessionStore", "updateSession responseBody =  " + str);
                if (str != null) {
                    FacebookSessionStore facebookSessionStore = a;
                    facebookSessionStore.h().put("fb_dtsg", facebookSessionStore.e(str));
                    facebookSessionStore.h().put("c_user", (String) HttpProfile.j(cookie).get("c_user"));
                    HashMap h = facebookSessionStore.h();
                    ProductionEnv.d("FacebookSessionStore", "updateSession sessionMap = " + h);
                }
                return h();
            }
            ProductionEnv.d("FacebookSessionStore", "updateSession response isSuccessful false");
            return null;
        } catch (Exception e) {
            if ((e instanceof ProtocolException) && cr3.a(e.getMessage(), "Too many follow-up requests: 21")) {
                throw new SearchException(SearchError.LOGIN_ACCOUNT_ERROR);
            }
            throw e;
        }
    }
}
