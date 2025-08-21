package com.mbridge.msdk.reward.c.a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.videocommon.d.c;
import java.util.List;
/* loaded from: classes3.dex */
public class a {
    private static volatile a a;

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public final void a(String str, b bVar) {
        b bVar2;
        List<CampaignEx> h;
        try {
            if (bVar == null) {
                try {
                    bVar2 = new b();
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                    }
                }
            } else {
                bVar2 = bVar;
            }
            com.mbridge.msdk.videocommon.d.a b = com.mbridge.msdk.videocommon.d.b.a().b();
            if (b != null) {
                bVar2.h(b.b());
                bVar2.f(b.c());
            }
            if (bVar != null) {
                try {
                    int j = bVar.j();
                    String i = bVar.i();
                    if (TextUtils.isEmpty(i) && (h = bVar.h()) != null && h.size() > 0 && h.get(0) != null) {
                        i = h.get(0).getCampaignUnitId();
                        j = h.get(0).getAdType();
                        bVar.b(j);
                        bVar.d(i);
                    }
                    c a2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), i, j == 287);
                    if (a2 != null) {
                        bVar.g(a2.l());
                        bVar.n(a2.k());
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            com.mbridge.msdk.foundation.same.report.d.c.a().a(bVar);
            com.mbridge.msdk.foundation.same.report.d.c.a().a(str, bVar, (com.mbridge.msdk.foundation.same.report.d.a.a) null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
