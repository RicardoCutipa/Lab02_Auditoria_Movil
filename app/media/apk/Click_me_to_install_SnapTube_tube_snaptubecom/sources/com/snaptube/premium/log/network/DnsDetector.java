package com.snaptube.premium.log.network;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.premium.log.network.DnsDetector;
import com.snaptube.premium.log.network.OnlineDnsDetectConfig;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.dd8;
import o.di6;
import o.ee5;
import o.he5;
import o.hk6;
import o.i14;
import o.m73;
import o.nf1;
import o.pd1;
import o.pu2;
import o.q18;
import o.tu2;
import o.vu2;
import o.z35;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class DnsDetector {
    public static final a f = new a(null);
    public static volatile DnsDetector g;
    public final Map a;
    public final String b;
    public boolean c;
    public final i14 d;
    public final i14 e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final DnsDetector a(Map map) {
            cr3.f(map, SnapAdConstants.KEY_PARAMS);
            if (DnsDetector.g == null) {
                synchronized (this) {
                    try {
                        if (DnsDetector.g == null) {
                            DnsDetector.g = new DnsDetector(map);
                        }
                        dd8 dd8Var = dd8.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            DnsDetector dnsDetector = DnsDetector.g;
            cr3.c(dnsDetector);
            return dnsDetector;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public DnsDetector(Map map) {
        cr3.f(map, "pramas");
        this.a = map;
        this.b = "DnsDetect";
        this.d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.log.network.DnsDetector$httpClient$2
            @Override // o.tu2
            @NotNull
            public final ee5 invoke() {
                return new ee5.a().j(new he5(OkHttpEventCategory.DNS_DETECT)).c();
            }
        });
        this.e = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.log.network.DnsDetector$httpClientWithHttpDns$2
            @Override // o.tu2
            @NotNull
            public final ee5 invoke() {
                ee5.a j = new ee5.a().j(new he5(OkHttpEventCategory.DNS_DETECT));
                com.snaptube.base.http.a a2 = com.snaptube.base.http.a.a();
                cr3.e(a2, "getInstance()");
                return j.h(a2).c();
            }
        });
    }

    public static final DnsDetector j(Map map) {
        return f.a(map);
    }

    public static final OnlineDnsDetectConfig m() {
        return DnsDetectConfig.a.f();
    }

    public static final Boolean n(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public final m73 g(String str) {
        m73.a k = m73.k.d(str).k();
        for (Map.Entry entry : this.a.entrySet()) {
            k.N((String) entry.getKey(), (String) entry.getValue());
        }
        return k.f();
    }

    public final ee5 h() {
        return (ee5) this.d.getValue();
    }

    public final ee5 i() {
        return (ee5) this.e.getValue();
    }

    public final void k(Set set) {
        ee5 h;
        ProductionEnv.d(this.b, "startInternal");
        OnlineDnsDetectConfig f2 = DnsDetectConfig.a.f();
        if (f2 != null && f2.isOkHttpDnsEnable()) {
            h = i();
        } else {
            h = h();
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            String str2 = this.b;
            ProductionEnv.d(str2, "start detect: " + str);
            try {
                hk6 a2 = FirebasePerfOkHttpClient.execute(h.a(new di6.a().t(g(str)).d().b())).a();
                if (a2 != null) {
                    a2.close();
                }
            } catch (Throwable th) {
                String str3 = this.b;
                ProductionEnv.d(str3, "detect exception: " + th);
            }
            String str4 = this.b;
            ProductionEnv.d(str4, "finish detect: " + str);
        }
    }

    public final void l() {
        if (!this.c && z35.B(GlobalConfig.getAppContext())) {
            this.c = true;
            ProductionEnv.d(this.b, "start check");
            c K = c.K(new Callable() { // from class: o.ro1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    OnlineDnsDetectConfig m;
                    m = DnsDetector.m();
                    return m;
                }
            });
            final DnsDetector$tryStart$2 dnsDetector$tryStart$2 = new vu2() { // from class: com.snaptube.premium.log.network.DnsDetector$tryStart$2
                @Override // o.vu2
                public final Boolean invoke(@Nullable OnlineDnsDetectConfig onlineDnsDetectConfig) {
                    boolean z = false;
                    if (onlineDnsDetectConfig != null && onlineDnsDetectConfig.getEnable()) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            };
            c q = K.C(new pu2() { // from class: o.so1
                @Override // o.pu2
                public final Object call(Object obj) {
                    Boolean n;
                    n = DnsDetector.n(vu2.this, obj);
                    return n;
                }
            }).x0(q18.c).q(5L, TimeUnit.SECONDS);
            cr3.e(q, "fromCallable { DnsDetect…elay(5, TimeUnit.SECONDS)");
            ObservableKt.i(q, new vu2() { // from class: com.snaptube.premium.log.network.DnsDetector$tryStart$3
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OnlineDnsDetectConfig) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable OnlineDnsDetectConfig onlineDnsDetectConfig) {
                    String str;
                    String str2;
                    String str3;
                    if (onlineDnsDetectConfig == null) {
                        return;
                    }
                    if (onlineDnsDetectConfig.getUrls().isEmpty()) {
                        str3 = DnsDetector.this.b;
                        ProductionEnv.d(str3, "urlEmpty");
                        return;
                    }
                    String l = pd1.l(System.currentTimeMillis());
                    DnsDetectConfig dnsDetectConfig = DnsDetectConfig.a;
                    if (!cr3.a(l, dnsDetectConfig.b())) {
                        dnsDetectConfig.h();
                    }
                    long interval = onlineDnsDetectConfig.getInterval();
                    if (System.currentTimeMillis() - dnsDetectConfig.c() < interval * 1000) {
                        str2 = DnsDetector.this.b;
                        ProductionEnv.d(str2, "Interval limit");
                    } else if (dnsDetectConfig.a() > onlineDnsDetectConfig.getMaxTimesInDay()) {
                        str = DnsDetector.this.b;
                        ProductionEnv.d(str, "MaxTimes limit");
                    } else {
                        dnsDetectConfig.g();
                        DnsDetector.this.k(onlineDnsDetectConfig.getUrls());
                    }
                }
            });
        }
    }
}
