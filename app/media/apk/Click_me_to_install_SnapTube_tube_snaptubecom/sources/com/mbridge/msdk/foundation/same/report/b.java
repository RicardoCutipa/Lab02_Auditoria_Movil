package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* loaded from: classes3.dex */
public final class b implements Serializable {
    private final String a;
    private final String b;
    private final a c;
    private final CampaignEx d;
    private final Context e;
    private final c f;
    private final long g;
    private final ConcurrentHashMap<String, Object> h;
    private final Executor i;
    private final boolean j;
    private final String k;
    private final ConcurrentHashMap<String, String> l;
    private final String m;
    private final n n;

    /* renamed from: o  reason: collision with root package name */
    private final String f296o;
    private final String p;
    private final boolean q;
    private final com.mbridge.msdk.foundation.same.net.l r;
    private final long s;
    private final String t;
    private String u;
    private boolean v;
    private String w;

    /* loaded from: classes3.dex */
    public static class a {
        private final ConcurrentHashMap<String, Object> a;
        private final String b;
        private final ConcurrentHashMap<String, String> c;
        private final String d;
        private final String e;
        private CampaignEx h;
        private Context i;
        private c j;
        private long k;
        private Executor l;
        private n q;
        private String r;
        private com.mbridge.msdk.foundation.same.net.l t;
        private long u;
        private String f = "";
        private String g = "";
        private boolean m = false;
        private boolean n = false;

        /* renamed from: o  reason: collision with root package name */
        private String f297o = "";
        private String p = "";
        private boolean s = false;
        private String v = "";

        public a(String str, String str2, String str3, int i, int i2) {
            this.r = str;
            this.d = str2;
            if (TextUtils.isEmpty(str3)) {
                this.b = UUID.randomUUID().toString();
            } else {
                this.b = str3;
            }
            this.u = System.currentTimeMillis();
            this.e = UUID.randomUUID().toString();
            this.a = new ConcurrentHashMap<>(v.a(i));
            this.c = new ConcurrentHashMap<>(v.a(i2));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                try {
                    a aVar = (a) obj;
                    if (Objects.equals(this.b, aVar.b)) {
                        if (Objects.equals(this.e, aVar.e)) {
                            return true;
                        }
                    }
                    return false;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.b, this.e);
        }

        public final a a(Map<String, String> map) {
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        if (entry.getKey().equals("b")) {
                            ad.b("CommonReport", entry.getValue());
                        }
                        this.c.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return this;
        }

        public final a b(String str) {
            this.g = str;
            return this;
        }

        public final a c(String str) {
            this.v = str;
            return this;
        }

        public final b a() {
            if (this.l == null) {
                this.l = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.b.a.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return new Thread(runnable, "mb-common-report-thread");
                    }
                });
            }
            if (this.i == null) {
                this.i = com.mbridge.msdk.foundation.controller.c.m().c();
            }
            if (this.j == null) {
                this.j = new d();
            }
            if (this.q == null) {
                if (af.a().a("metrics", "e_t_l", af.a().a("e_t_l", 1)) == 1) {
                    this.q = new i();
                } else {
                    this.q = new e();
                }
            }
            if (this.t == null) {
                this.t = new com.mbridge.msdk.foundation.same.net.b(30000, 1);
            }
            return new b(this);
        }

        public final a a(String str) {
            this.f = str;
            return this;
        }

        public final a a(Context context) {
            this.i = context;
            return this;
        }

        public final a a(Executor executor) {
            this.l = executor;
            return this;
        }

        public final a a(boolean z) {
            this.s = z;
            return this;
        }

        public final a a(long j) {
            this.u = j;
            return this;
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.same.report.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0298b {
        void a(b bVar);

        void a(b bVar, int i, String str);
    }

    public b(a aVar) {
        this.v = false;
        this.c = aVar;
        this.f296o = aVar.r;
        this.p = aVar.d;
        this.k = aVar.b;
        this.i = aVar.l;
        this.h = aVar.a;
        this.l = aVar.c;
        this.f = aVar.j;
        this.n = aVar.q;
        this.g = aVar.k;
        this.j = aVar.n;
        this.e = aVar.i;
        this.b = aVar.g;
        this.t = aVar.v;
        this.m = aVar.f297o;
        this.a = aVar.f;
        this.q = aVar.s;
        this.r = aVar.t;
        this.d = aVar.h;
        this.s = aVar.u;
        this.v = aVar.m;
        this.w = aVar.p;
    }

    public final String d() {
        return this.u;
    }

    public final long e() {
        return this.g;
    }

    public final ConcurrentHashMap<String, String> f() {
        return this.l;
    }

    public final String g() {
        return this.w;
    }

    public final String h() {
        return this.f296o;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final com.mbridge.msdk.foundation.same.net.l i() {
        return this.r;
    }

    public final long j() {
        return this.s;
    }

    public final String k() {
        return this.t;
    }

    public final boolean l() {
        return this.v;
    }

    public final boolean m() {
        return this.q;
    }

    public final boolean n() {
        return this.j;
    }

    public final void o() {
        this.i.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this;
                if (bVar != null) {
                    c cVar = bVar.f;
                    if (cVar != null) {
                        n nVar = this.n;
                        if (nVar == null) {
                            ad.b("CommonReport", "report is null !!!");
                            return;
                        }
                        try {
                            com.mbridge.msdk.foundation.same.net.h.e a2 = cVar.a(this);
                            if (a2 == null) {
                                if (MBridgeConstans.DEBUG) {
                                    ad.b("CommonReport", "requestParams is null !!!");
                                }
                                InterfaceC0298b interfaceC0298b = r3;
                                if (interfaceC0298b != null) {
                                    interfaceC0298b.a(this, 0, "requestParams is null");
                                    return;
                                }
                                return;
                            }
                            nVar.a(this.e, r3, this, a2);
                            return;
                        } catch (Exception e) {
                            if (MBridgeConstans.DEBUG) {
                                ad.a("CommonReport", "report error", e);
                            }
                            InterfaceC0298b interfaceC0298b2 = r3;
                            if (interfaceC0298b2 != null) {
                                interfaceC0298b2.a(this, 0, e.getMessage());
                                return;
                            }
                            return;
                        }
                    }
                    ad.b("CommonReport", "decorate is null !!!");
                    return;
                }
                ad.b("CommonReport", "reportEvent is null !!!");
            }
        });
    }

    public final Executor p() {
        return this.i;
    }

    public static a a(String str, String str2) {
        return new a(str, str2, "", 1, 1);
    }

    public final String b() {
        return this.b;
    }

    public final Context c() {
        return this.e;
    }

    public final String a() {
        return this.a;
    }

    public final void a(String str) {
        this.u = str;
    }
}
