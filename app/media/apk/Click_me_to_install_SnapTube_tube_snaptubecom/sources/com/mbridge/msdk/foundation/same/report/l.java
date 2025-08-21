package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class l {
    private static volatile l a;
    private Executor b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.l.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("mb-common-report-thread");
            return newThread;
        }
    });
    private volatile com.mbridge.msdk.e.m c;

    private boolean a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2) || (!str2.equals(BidResponsed.KEY_BID_ID) && !str2.equals("buyer_id") && !str2.equals("roas") && !str2.equals("InitSDK") && !str2.equals("CronetEnv"))) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                int parseInt = Integer.parseInt(str);
                if (parseInt == 94 || parseInt == 279 || parseInt == 287 || parseInt == 288 || parseInt == 295) {
                    return af.a().a("r_l_b_m_t_r_i", true);
                }
                if (parseInt != 296) {
                    return false;
                }
                return af.a().a("r_l_b_m_t_b", false);
            }
            return true;
        } catch (Exception e) {
            ad.b("MetricsReportUtil", e.getMessage());
            return false;
        }
    }

    private w e() {
        com.mbridge.msdk.e.o oVar;
        int a2 = af.a().a("metrics", "t_m_e_t", af.a().a("t_m_e_t", 604800000));
        int a3 = af.a().a("metrics", "t_m_e_s", af.a().a("t_m_e_s", 50));
        int a4 = af.a().a("metrics", "t_m_r_c", af.a().a("t_m_r_c", 50));
        int a5 = af.a().a("metrics", "t_m_t", af.a().a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS));
        int a6 = af.a().a("metrics", "t_m_r_t_s", af.a().a("t_m_r_t_s", 2));
        int a7 = af.a().a("metrics", "t_r_t", af.a().a("t_r_t", 1));
        if (a7 != 0 && a7 != 1) {
            a7 = 0;
        }
        try {
            w.a a8 = new w.a().e(a2).a(a3).d(a4).b(a5).c(a6).a(new h()).a(g.b()).a(new u());
            if (a7 == 1) {
                oVar = new com.mbridge.msdk.e.o(new t((byte) 2), com.mbridge.msdk.foundation.same.net.g.d.f().i, com.mbridge.msdk.foundation.same.net.g.d.f().m);
            } else {
                oVar = new com.mbridge.msdk.e.o(new com.mbridge.msdk.e.a.a.g(), DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS, 0);
            }
            return a8.a(a7, oVar).a();
        } catch (Exception e) {
            ad.b("EventLibraryReport", "configTrackManager error: " + e.getMessage());
            return null;
        }
    }

    public final void b() {
        if (this.c != null) {
            this.c.e();
        }
    }

    public final void c() {
        if (af.a().a("metrics", "e_t_l", af.a().a("e_t_l", 1)) == 1) {
            d().e();
        }
    }

    public final com.mbridge.msdk.e.m d() {
        if (this.c == null) {
            this.c = com.mbridge.msdk.e.m.a("mtg_sdk", com.mbridge.msdk.foundation.controller.c.m().c(), e());
            this.c.a(g.a());
            this.c.a();
        }
        return this.c;
    }

    public static l a() {
        if (a == null) {
            synchronized (l.class) {
                try {
                    if (a == null) {
                        a = new l();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public final void a(String str, String str2, String str3, String str4, Map<String, String> map) {
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        if (TextUtils.isEmpty(str) || c == null || !a(str4, str2)) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e) {
                ad.a("MetricsReportUtil", e.getMessage());
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        map.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(currentTimeMillis));
        b.a a2 = b.a(str, str2).a(c).c(str3).b(com.mbridge.msdk.foundation.controller.c.m().k()).a(str4).a(false).a(currentTimeMillis).a(this.b);
        if (a2 == null) {
            return;
        }
        a2.a(map);
        b a3 = a2.a();
        if (a3 == null) {
            return;
        }
        a3.o();
    }

    public final void a(Context context, String str, String str2, String str3, String str4, int i) {
        com.mbridge.msdk.e.m d = a().d();
        if (d == null) {
            return;
        }
        if (!d.a("2000105")) {
            ad.a("MetricsReportUtil", "reportClickImpException can not track");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("url", "");
            } else {
                jSONObject.put("url", URLEncoder.encode(str2, "utf-8"));
            }
            jSONObject.put("type", i);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("rid", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("rid_n", str4);
            }
            try {
                long[] g = d.g();
                jSONObject.put("track_time", g[0]);
                jSONObject.put("track_count", g[1]);
                jSONObject.put("session_id", d.b());
            } catch (Exception unused) {
            }
            jSONObject.put("reason", URLEncoder.encode(str, "utf-8"));
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e("2000105");
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
            eVar.a(g.c());
            d.a(eVar);
        } catch (Exception e) {
            ad.b("MetricsReportUtil", e.getMessage());
        }
    }
}
