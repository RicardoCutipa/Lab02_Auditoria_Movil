package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.tools.ad;
/* loaded from: classes3.dex */
public final class e implements n {

    /* loaded from: classes3.dex */
    public static final class a extends com.mbridge.msdk.foundation.same.report.e.b {
        private final Context a;
        private final boolean b;
        private final com.mbridge.msdk.foundation.same.net.h.e c;
        private final b d;
        private final b.InterfaceC0298b e;

        @Override // com.mbridge.msdk.foundation.same.report.e.b
        public final void onFailed(String str) {
            if (MBridgeConstans.DEBUG) {
                ad.b("CommonReport", "report failed: " + str + " and isRetry = " + this.b);
            }
            b bVar = this.d;
            if (bVar != null && this.b && this.a != null) {
                final String d = bVar.d();
                if (TextUtils.isEmpty(d)) {
                    return;
                }
                final long j = this.d.j();
                if (j <= 0) {
                    j = System.currentTimeMillis();
                }
                final Context context = this.a;
                this.d.p().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.e.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!TextUtils.isEmpty(d) && context != null) {
                            try {
                                com.mbridge.msdk.foundation.entity.l lVar = new com.mbridge.msdk.foundation.entity.l();
                                lVar.a(d);
                                lVar.a(j);
                                lVar.a(0);
                                lVar.b(FirebasePerformance.HttpMethod.POST);
                                lVar.c(com.mbridge.msdk.foundation.same.net.g.d.f().c);
                                com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(context)).a(lVar);
                            } catch (Exception e) {
                                if (MBridgeConstans.DEBUG) {
                                    ad.b("CommonReport", "createReportDataThread error: " + e.getMessage());
                                }
                            }
                        }
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.foundation.same.report.e.b
        public final void onSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                ad.a("CommonReport", "report success: " + str);
            }
        }

        private a(Context context, b.InterfaceC0298b interfaceC0298b, b bVar, com.mbridge.msdk.foundation.same.net.h.e eVar) {
            this.a = context;
            this.e = interfaceC0298b;
            this.d = bVar;
            this.c = eVar;
            this.b = bVar.m();
        }
    }

    @Override // com.mbridge.msdk.foundation.same.report.n
    public final void a(Context context, b.InterfaceC0298b interfaceC0298b, b bVar, com.mbridge.msdk.foundation.same.net.h.e eVar) throws Exception {
        if (bVar != null && eVar != null) {
            com.mbridge.msdk.foundation.same.report.e.a aVar = new com.mbridge.msdk.foundation.same.report.e.a(context);
            if (bVar.i() == null) {
                new com.mbridge.msdk.foundation.same.net.b();
            }
            if (bVar.l()) {
                if (j.a().b() && !TextUtils.isEmpty(bVar.d())) {
                    j.a().a(bVar.d());
                } else {
                    aVar.postFocusReport(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, eVar, new a(context, interfaceC0298b, bVar, eVar));
                }
            } else if (j.a().b() && !TextUtils.isEmpty(bVar.d())) {
                j.a().a(bVar.d());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.f().c, eVar, new a(context, interfaceC0298b, bVar, eVar));
            }
            if (MBridgeConstans.DEBUG) {
                ad.a("CommonReport", "report: key = " + bVar.h() + " retry = " + bVar.m() + " isFocusReport = " + bVar.l() + " isTimer = " + bVar.n() + "\ndata = " + bVar.d());
            }
        } else if (MBridgeConstans.DEBUG) {
            ad.b("CommonReport", "reportEvent or params or reportEvent is null");
        }
    }
}
