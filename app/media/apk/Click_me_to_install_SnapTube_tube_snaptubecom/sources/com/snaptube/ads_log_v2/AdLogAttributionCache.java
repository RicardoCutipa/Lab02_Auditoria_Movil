package com.snaptube.ads_log_v2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.reflect.TypeToken;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.base.BaseApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import o.d03;
import o.da;
import o.nc;
/* loaded from: classes3.dex */
public class AdLogAttributionCache {
    public static volatile AdLogAttributionCache e;
    public Context a;
    public final Map b = new ConcurrentHashMap();
    public final Set c = new HashSet();
    public final Handler d = new Handler(Looper.getMainLooper());

    @Keep
    /* loaded from: classes3.dex */
    public static class CacheItem implements Serializable {
        private AdLogV2Event event;
        private long eventLogTimeMillis;
        private boolean installed;

        private CacheItem(AdLogV2Event adLogV2Event, boolean z, long j) {
            this.event = adLogV2Event;
            this.eventLogTimeMillis = j;
            this.installed = z;
        }
    }

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;

        public a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLogV2Event l = AdLogAttributionCache.j().l(this.a);
            if (l == null) {
                com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_INSTALL_END).H(this.a).a());
            } else {
                AdLogV2Action adLogV2Action = AdLogV2Action.AD_INSTALL_END;
                if (!adLogV2Action.equals(l.getAction())) {
                    l.setAction(adLogV2Action);
                    com.snaptube.ads_log_v2.b.g().j(l);
                }
            }
            synchronized (AdLogAttributionCache.this) {
                try {
                    CacheItem cacheItem = (CacheItem) AdLogAttributionCache.this.b.get(this.a);
                    if (cacheItem != null && !cacheItem.installed) {
                        cacheItem.installed = true;
                        AdLogAttributionCache.this.q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (c cVar : AdLogAttributionCache.this.c) {
                if (cVar != null) {
                    cVar.onAppInstalled(this.a, this.b);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (AdLogAttributionCache.this) {
                try {
                    AdLogAttributionCache.this.k().edit().putString("key.cached_set", d03.h(AdLogAttributionCache.this.b)).apply();
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging("ToJsonException", e);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void onAppInstalled(String str, boolean z);
    }

    public AdLogAttributionCache(Context context) {
        this.a = context;
        n();
    }

    public static AdLogAttributionCache j() {
        if (e == null) {
            synchronized (AdLogAttributionCache.class) {
                try {
                    if (e == null) {
                        e = new AdLogAttributionCache(BaseApplication.d());
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void g(c cVar) {
        if (cVar != null) {
            this.c.add(cVar);
        }
    }

    public final void h() {
        boolean z = false;
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            CacheItem cacheItem = (CacheItem) entry.getValue();
            if (cacheItem != null && !cacheItem.installed && com.snaptube.ads_log_v2.a.b(this.a, str)) {
                z = true;
                cacheItem.installed = true;
                m(str, true);
            }
        }
        if (z) {
            q();
        }
    }

    public Set i() {
        return new HashSet(this.b.keySet());
    }

    public final SharedPreferences k() {
        return this.a.getSharedPreferences("pref.ad_log_attribution_cache", 0);
    }

    public AdLogV2Event l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            try {
                if (o()) {
                    q();
                }
                CacheItem cacheItem = (CacheItem) this.b.get(str);
                if (cacheItem == null || cacheItem.event == null) {
                    return null;
                }
                return cacheItem.event.m57clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(String str, boolean z) {
        this.d.post(new a(str, z));
    }

    public final void n() {
        ThreadPool.a(new Runnable() { // from class: com.snaptube.ads_log_v2.AdLogAttributionCache.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AdLogAttributionCache.this) {
                    try {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        String string = AdLogAttributionCache.this.k().getString("key.cached_set", null);
                        try {
                            Map map = (Map) d03.c(string, new TypeToken<Map<String, CacheItem>>() { // from class: com.snaptube.ads_log_v2.AdLogAttributionCache.2.1
                            }.getType());
                            if (map != null) {
                                AdLogAttributionCache.this.b.putAll(map);
                                AdLogAttributionCache.this.h();
                            }
                            AdLogAttributionCache.this.p(SystemClock.elapsedRealtime() - elapsedRealtime);
                        } catch (Throwable th) {
                            ProductionEnv.throwExceptForDebugging("ParseJsonException", new IllegalArgumentException(string, th));
                        }
                    } catch (Exception e2) {
                        ProductionEnv.throwExceptForDebugging("ToJsonException", e2);
                    }
                }
            }
        });
    }

    public final boolean o() {
        Iterator it2 = this.b.entrySet().iterator();
        boolean z = false;
        while (it2.hasNext()) {
            if (System.currentTimeMillis() - ((CacheItem) ((Map.Entry) it2.next()).getValue()).eventLogTimeMillis > da.a(this.a)) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public final void p(long j) {
        nc.a.d().b("ad_attribution_init", j);
    }

    public final void q() {
        ThreadPool.a(new b());
    }

    public void r(String str, AdLogV2Event adLogV2Event) {
        long j;
        if (!TextUtils.isEmpty(str) && adLogV2Event != null && !TextUtils.equals(str, this.a.getApplicationContext().getPackageName())) {
            synchronized (this) {
                try {
                    CacheItem cacheItem = (CacheItem) this.b.remove(str);
                    Map map = this.b;
                    boolean b2 = com.snaptube.ads_log_v2.a.b(this.a, str);
                    if (cacheItem != null) {
                        j = cacheItem.eventLogTimeMillis;
                    } else {
                        j = System.currentTimeMillis();
                    }
                    map.put(str, new CacheItem(adLogV2Event, b2, j));
                } catch (Throwable th) {
                    throw th;
                }
            }
            q();
        }
    }
}
