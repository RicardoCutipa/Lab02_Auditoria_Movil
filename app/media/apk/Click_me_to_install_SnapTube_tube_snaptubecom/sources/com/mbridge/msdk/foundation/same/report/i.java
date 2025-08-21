package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.tools.ad;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class i implements n {
    private com.mbridge.msdk.e.m a;

    @Override // com.mbridge.msdk.foundation.same.report.n
    public final void a(Context context, b.InterfaceC0298b interfaceC0298b, b bVar, com.mbridge.msdk.foundation.same.net.h.e eVar) throws Exception {
        com.mbridge.msdk.c.k d;
        if (this.a == null) {
            this.a = l.a().d();
        }
        if (this.a == null) {
            return;
        }
        if (bVar == null) {
            ad.b("EventLibraryReport", "reportEvent is null, report failed");
            if (interfaceC0298b != null) {
                interfaceC0298b.a(null, 0, "reportEvent is null");
                return;
            }
            return;
        }
        try {
            String d2 = bVar.d();
            com.mbridge.msdk.e.e eVar2 = new com.mbridge.msdk.e.e(bVar.h());
            JSONObject a = a(d2);
            if (a == null) {
                a = new JSONObject();
            }
            try {
                long[] g = this.a.g();
                a.put("track_time", g[0]);
                a.put("track_count", g[1]);
                a.put("session_id", this.a.b());
            } catch (Exception unused) {
            }
            String k = bVar.k();
            if (!TextUtils.isEmpty(k) && (d = com.mbridge.msdk.c.h.a().d(com.mbridge.msdk.foundation.controller.c.m().k(), k)) != null && !TextUtils.isEmpty(d.a())) {
                a.put("u_stid", d.a());
            }
            eVar2.a(a);
            eVar2.b(0);
            eVar2.a(0);
            this.a.a(eVar2);
            if (interfaceC0298b != null) {
                interfaceC0298b.a(bVar);
            }
        } catch (Exception e) {
            ad.b("EventLibraryReport", "report failed, exception: " + e.getMessage());
            if (interfaceC0298b != null) {
                interfaceC0298b.a(bVar, 0, e.getMessage());
            }
        }
    }

    private static JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split("&")) {
                String[] split = str2.split("=");
                if (split.length == 2) {
                    jSONObject.put(split[0], split[1]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
