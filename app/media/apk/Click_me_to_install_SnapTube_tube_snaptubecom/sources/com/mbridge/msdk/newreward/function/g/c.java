package com.mbridge.msdk.newreward.function.g;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.net.h.e;
import com.mbridge.msdk.foundation.same.net.h.f;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newreward.function.d.b.g;
import java.net.URLEncoder;
import java.util.Map;
/* loaded from: classes3.dex */
public final class c extends a {
    private String a;
    private int b;
    private String c;
    private int d;

    public final void a(String str) {
        this.a = str;
    }

    public final String b() {
        return this.a;
    }

    public final Map<String, String> c() {
        String str;
        e eVar = new e(a());
        if (this.d == g.b && !TextUtils.isEmpty(this.a)) {
            eVar.a("unit_ids", String.format("[%s]", this.a));
        }
        if (TextUtils.isEmpty(this.c)) {
            str = "";
        } else {
            str = this.c;
        }
        eVar.a("vtag", str);
        if (com.mbridge.msdk.f.b.a()) {
            String b = Aa.b();
            if (!TextUtils.isEmpty(b)) {
                eVar.a("keyword", b);
            }
        }
        com.mbridge.msdk.c.a.d.a(com.mbridge.msdk.foundation.controller.c.m().c(), eVar);
        f.d(eVar);
        f.f(eVar);
        return eVar.a();
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : c().entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        } catch (Throwable th) {
            ad.b("RewardSettingReqParameters", th.getMessage());
        }
        return sb.toString();
    }

    public final void a(int i) {
        this.b = i;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void b(int i) {
        this.d = i;
    }
}
