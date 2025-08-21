package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.z;
/* loaded from: classes3.dex */
public final class m {
    private static Handler a = new Handler(Looper.getMainLooper());

    public static void a(CampaignEx campaignEx, String str, String str2, String str3) {
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", TextUtils.isEmpty(campaignEx.getMraid()) ^ true ? 1 : 3, MBridgeConstans.ENDCARD_URL_TYPE_PL, "", campaignEx.getId(), str2, str, String.valueOf(campaignEx.getKeyIaRst()));
        nVar.e(campaignEx.getId());
        nVar.f(campaignEx.getRequestId());
        nVar.s(campaignEx.getCurrentLocalRid());
        nVar.g(campaignEx.getRequestIdNotice());
        nVar.c(campaignEx.getAdSpaceT());
        nVar.d(str3);
        nVar.e(7);
        nVar.a(z.l(com.mbridge.msdk.foundation.controller.c.m().c()));
        nVar.d(campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b);
        com.mbridge.msdk.foundation.same.report.d.c.a().a(nVar, campaignEx);
    }

    public static void b(com.mbridge.msdk.foundation.entity.n nVar, Context context, String str) {
        String b = com.mbridge.msdk.foundation.entity.n.b(nVar);
        if (j.a().b()) {
            j.a().a(b);
        } else {
            a(b, context, str);
        }
    }

    public static void c(com.mbridge.msdk.foundation.entity.n nVar, Context context, String str) {
        String c = com.mbridge.msdk.foundation.entity.n.c(nVar);
        if (j.a().b()) {
            j.a().a(c);
        } else {
            a(c, context, str);
        }
    }

    public static void d(com.mbridge.msdk.foundation.entity.n nVar, Context context, String str) {
        if (nVar != null) {
            nVar.a("2000060");
            nVar.c(str);
            nVar.a(z.l(context));
            String f = com.mbridge.msdk.foundation.entity.n.f(nVar);
            if (j.a().b()) {
                j.a().a(f);
            } else {
                a(f, context, str);
            }
        }
    }

    public static void b(com.mbridge.msdk.foundation.entity.n nVar, String str, CampaignEx campaignEx) {
        if (nVar != null) {
            nVar.a("2000059");
            nVar.c(str);
            nVar.a(z.l(com.mbridge.msdk.foundation.controller.c.m().c()));
            nVar.j(com.mbridge.msdk.foundation.tools.e.c());
            String g = com.mbridge.msdk.foundation.entity.n.g(nVar);
            if (j.a().b()) {
                j.a().a(g);
            } else {
                a(g, com.mbridge.msdk.foundation.controller.c.m().c(), str);
            }
        }
    }

    public static void a(com.mbridge.msdk.foundation.entity.n nVar, String str, CampaignEx campaignEx) {
        int adType;
        if (nVar != null) {
            nVar.j(com.mbridge.msdk.foundation.tools.e.c());
            if (campaignEx != null && ((adType = campaignEx.getAdType()) == 94 || adType == 287)) {
                com.mbridge.msdk.foundation.same.report.d.c.a().a(nVar, campaignEx);
                return;
            }
            String e = com.mbridge.msdk.foundation.entity.n.e(nVar);
            if (j.a().b()) {
                j.a().a(e);
            } else {
                a(e, com.mbridge.msdk.foundation.controller.c.m().c(), str);
            }
        }
    }

    public static void a(String str, Context context, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a(new com.mbridge.msdk.foundation.same.f.a(str, str2));
    }

    private static void a(Runnable runnable) {
        Handler handler = a;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static void a(com.mbridge.msdk.foundation.entity.n nVar, Context context, String str) {
        if (nVar != null) {
            nVar.a("2000063");
            nVar.c(str);
            nVar.a(z.l(context));
            String d = com.mbridge.msdk.foundation.entity.n.d(nVar);
            if (j.a().b()) {
                j.a().a(d);
            } else {
                a(d, context, str);
            }
        }
    }
}
