package com.mbridge.msdk.foundation.same.net.stack;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.same.net.dns.MBDns;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.net.h.e;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dispatcher;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public final class c {
    private String a;
    private OkHttpClient b;
    private g c;

    /* loaded from: classes3.dex */
    public static final class a {
        private static final c a = new c();

        public static /* synthetic */ c a() {
            return a;
        }
    }

    /* loaded from: classes3.dex */
    public static class b implements Serializable {
        public long a = 0;
        public String b = "";
        public long c = 0;
        public String d = "";
        public long e = 0;
        public long f = 0;
        public String g = "";
        public String h = "";
        public String i = "";
        public String j = "";
        public int k;

        public static b a(b bVar) {
            b bVar2 = new b();
            bVar2.k = bVar.k;
            bVar2.j = bVar.j;
            bVar2.h = bVar.h;
            bVar2.a = bVar.a;
            bVar2.c = bVar.c;
            bVar2.b = bVar.b;
            bVar2.g = bVar.g;
            bVar2.f = bVar.f;
            bVar2.i = bVar.i;
            bVar2.d = bVar.d;
            bVar2.e = bVar.e;
            return bVar2;
        }
    }

    public static c a() {
        return a.a;
    }

    public final synchronized OkHttpClient b() {
        try {
            if (this.b == null) {
                Dispatcher dispatcher = new Dispatcher();
                dispatcher.setMaxRequestsPerHost(50);
                dispatcher.setMaxRequests(256);
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.readTimeout(100L, timeUnit);
                builder.connectTimeout(60L, timeUnit);
                builder.writeTimeout(60L, timeUnit);
                builder.connectionPool(new ConnectionPool(32, 5L, TimeUnit.MINUTES));
                builder.dispatcher(dispatcher);
                builder.eventListener(new EventListener() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.1
                    {
                        c.this = this;
                    }
                });
                builder.dns(new MBDns());
                this.b = builder.build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public final b c() {
        b bVar = new b();
        bVar.h = this.a;
        return bVar;
    }

    private c() {
        this.a = "";
        this.b = null;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (this.c == null) {
                this.c = h.a().a(com.mbridge.msdk.foundation.controller.c.m().k());
            }
            g gVar = this.c;
            if (gVar != null) {
                String H = gVar.H();
                String str2 = d.f().c;
                if (TextUtils.isEmpty(H) || !str.startsWith(H) || TextUtils.equals(H, str2)) {
                    return false;
                }
                this.a = H;
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void a(b bVar) {
        if (bVar == null) {
            return;
        }
        final b a2 = b.a(bVar);
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.2
            {
                c.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StringBuilder sb = new StringBuilder("key=2000102&");
                    sb.append("app_id=");
                    sb.append(com.mbridge.msdk.foundation.controller.c.m().k());
                    sb.append("&");
                    sb.append("status=");
                    sb.append(a2.k);
                    sb.append("&");
                    sb.append("domain=");
                    sb.append(a2.h);
                    sb.append("&");
                    sb.append("method=");
                    sb.append(a2.j);
                    sb.append("&");
                    if (TextUtils.isEmpty(a2.g)) {
                        if (!TextUtils.isEmpty(a2.b)) {
                            sb.append("connect_e=");
                            sb.append(a2.b);
                        } else if (!TextUtils.isEmpty(a2.d)) {
                            sb.append("connect_e=");
                            sb.append(a2.d);
                        }
                    } else {
                        sb.append("dns_r=");
                        sb.append(a2.g);
                        sb.append("&");
                        sb.append("dns_d=");
                        sb.append(a2.f);
                        sb.append("&");
                        sb.append("host=");
                        sb.append(a2.i);
                        sb.append("&");
                        if (TextUtils.isEmpty(a2.d)) {
                            if (TextUtils.isEmpty(a2.b)) {
                                sb.append("call_d=");
                                sb.append(a2.a);
                                sb.append("&");
                                sb.append("connect_d=");
                                sb.append(a2.c);
                                sb.append("&");
                                sb.append("connection_d=");
                                sb.append(a2.e);
                            } else {
                                sb.append("connect_d=");
                                sb.append(a2.c);
                                sb.append("&");
                                sb.append("connection_e=");
                                sb.append(a2.b);
                            }
                        } else if (!TextUtils.isEmpty(a2.d)) {
                            sb.append("connect_e=");
                            sb.append(a2.d);
                        } else if (!TextUtils.isEmpty(a2.b)) {
                            sb.append("connect_e=");
                            sb.append(a2.b);
                        }
                    }
                    if (j.a().b()) {
                        j.a().a(sb.toString());
                        return;
                    }
                    final c cVar = c.this;
                    String sb2 = sb.toString();
                    Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                    com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(c);
                    e a3 = q.a(c);
                    a3.a("data", URLEncoder.encode(sb2, "utf-8"));
                    a3.a("m_sdk", "msdk");
                    aVar.post(0, d.f().c, a3, new com.mbridge.msdk.foundation.same.report.e.b() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.3
                        @Override // com.mbridge.msdk.foundation.same.report.e.b
                        public final void onFailed(String str) {
                            ad.a("OKHTTPClientManager", "report failed");
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.e.b
                        public final void onSuccess(String str) {
                            ad.a("OKHTTPClientManager", "report success");
                        }
                    });
                } catch (Exception e) {
                    ad.b("OKHTTPClientManager", e.getMessage());
                }
            }
        });
    }
}
