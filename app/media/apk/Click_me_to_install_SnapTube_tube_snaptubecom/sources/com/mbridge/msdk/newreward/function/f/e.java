package com.mbridge.msdk.newreward.function.f;

import com.mbridge.msdk.c.g;
import com.mbridge.msdk.foundation.tools.ad;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
/* loaded from: classes3.dex */
public final class e {
    private String a = com.mbridge.msdk.foundation.controller.c.m().k();
    private String b;
    private int c;
    private g d;
    private com.mbridge.msdk.videocommon.d.a e;
    private com.mbridge.msdk.videocommon.d.c f;

    public final com.mbridge.msdk.videocommon.d.c b() {
        return this.f;
    }

    public final com.mbridge.msdk.videocommon.d.a a() {
        return this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
        if ((r8.e.i() + r10.d()) <= java.lang.System.currentTimeMillis()) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Object r9, com.mbridge.msdk.newreward.a.b.b r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.newreward.function.f.e.a(java.lang.Object, com.mbridge.msdk.newreward.a.b.b):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.newreward.function.c.e eVar, int i, String str) {
        int i2;
        try {
            com.mbridge.msdk.foundation.same.report.d.b bVar = new com.mbridge.msdk.foundation.same.report.d.b();
            com.mbridge.msdk.foundation.same.report.d.d dVar = new com.mbridge.msdk.foundation.same.report.d.d();
            dVar.a("key", "2000112");
            dVar.a("st_net", Integer.valueOf(com.mbridge.msdk.foundation.same.net.g.d.f().s));
            if (eVar == com.mbridge.msdk.newreward.function.c.e.REPORT_SETTING_REQUEST_START) {
                i2 = 3;
            } else if (eVar == com.mbridge.msdk.newreward.function.c.e.REPORT_SETTING_REQUEST_SUCCESS) {
                i2 = 1;
            } else {
                i2 = eVar == com.mbridge.msdk.newreward.function.c.e.REPORT_SETTING_REQUEST_FAIL ? 2 : 0;
            }
            dVar.a(DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(i2));
            dVar.a("type", Integer.valueOf(i));
            dVar.a("url", com.mbridge.msdk.foundation.same.net.g.d.f().r ? com.mbridge.msdk.foundation.same.net.g.d.f().J : com.mbridge.msdk.foundation.same.net.g.d.f().I);
            dVar.a("reason", str);
            bVar.a("2000112", dVar);
            com.mbridge.msdk.foundation.same.report.d.c.a().a("2000112", bVar);
        } catch (Throwable th) {
            ad.b("SettingModel", th.getMessage());
        }
    }
}
