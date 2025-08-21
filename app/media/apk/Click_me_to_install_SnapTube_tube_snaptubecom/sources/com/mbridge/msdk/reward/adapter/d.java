package com.mbridge.msdk.reward.adapter;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.h.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.mbbid.out.BidResponsed;
/* loaded from: classes3.dex */
public final class d {
    private final String a;
    private final String b;
    private final boolean c;
    private final com.mbridge.msdk.videocommon.d.c d;
    private final String e;

    public d(String str, String str2, boolean z, com.mbridge.msdk.videocommon.d.c cVar, String str3) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = cVar;
        this.e = str3;
    }

    public final e a(boolean z, String str, int i, String str2, String str3, String str4, String str5, boolean z2, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        String str6;
        String str7;
        String str8;
        String str9;
        String k = com.mbridge.msdk.foundation.controller.c.m().k();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.m().k() + com.mbridge.msdk.foundation.controller.c.m().b());
        if (z) {
            i3 = 2;
        } else {
            i3 = 3;
        }
        com.mbridge.msdk.videocommon.d.c cVar = this.d;
        if (cVar != null) {
            i4 = cVar.t();
            i5 = this.d.u();
        } else {
            i4 = 0;
            i5 = 0;
        }
        String a = com.mbridge.msdk.foundation.same.a.d.a(this.b, "reward");
        if (this.c) {
            i6 = 287;
        } else {
            i6 = 94;
        }
        e eVar = new e();
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "app_id", k);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "unit_id", this.b);
        if (!TextUtils.isEmpty(this.a)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, MBridgeConstans.PLACEMENT_ID, this.a);
        }
        String str10 = "";
        if (com.mbridge.msdk.f.b.a()) {
            if (str4 == null) {
                str8 = "";
            } else {
                str8 = str4;
            }
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ttc_ids", str8);
            if (str3 == null) {
                str9 = "";
            } else {
                str9 = str3;
            }
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "install_ids", str9);
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "req_type", String.valueOf(i3));
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ad_num", String.valueOf(i4));
        if (this.c) {
            i5 = 1;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "tnum", String.valueOf(i5));
        String str11 = "1";
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, e.d, a);
        String str12 = e.e;
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, str12, str6);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(1));
        String str13 = e.f;
        if (str2 == null) {
            str7 = "";
        } else {
            str7 = str2;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, str13, str7);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ad_type", String.valueOf(i6));
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "offset", String.valueOf(i));
        if (!TextUtils.isEmpty(str5)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, BidResponsed.KEY_TOKEN, str5);
        }
        if (this.c) {
            if (i2 != com.mbridge.msdk.foundation.same.a.H && i2 != com.mbridge.msdk.foundation.same.a.G) {
                com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ivrwd", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            } else {
                com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ivrwd", "1");
            }
        }
        com.mbridge.msdk.videocommon.d.c cVar2 = this.d;
        if (cVar2 != null && !TextUtils.isEmpty(cVar2.k())) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "u_stid", this.d.k());
        }
        com.mbridge.msdk.videocommon.d.a b = com.mbridge.msdk.videocommon.d.b.a().b();
        if (b != null && !TextUtils.isEmpty(b.b())) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "r_stid", b.b());
        }
        if (!z2) {
            str11 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "rw_plus", str11);
        String d = ai.d(this.b);
        if (!TextUtils.isEmpty(d)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "j", d);
        }
        String str14 = this.e;
        if (str14 != null) {
            str10 = str14;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str10);
        return eVar;
    }
}
