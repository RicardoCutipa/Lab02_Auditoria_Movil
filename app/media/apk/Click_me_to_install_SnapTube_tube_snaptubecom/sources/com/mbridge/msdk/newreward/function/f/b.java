package com.mbridge.msdk.newreward.function.f;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public final class b {
    private final int a;
    private final String b;
    private final String c;
    private final boolean d;
    private Handler g;
    private com.mbridge.msdk.newreward.function.c.c i;
    private com.mbridge.msdk.newreward.a.d l;
    private volatile boolean j = false;
    private volatile boolean k = false;
    private int e = af.a().a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_CHECK_INTERVAL, 120000);
    private long h = af.a().a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_TOKEN_VALIDITY_PERIOD, 1800000);
    private boolean f = af.a().a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_CHECK_OPTIMIZED, false);

    public b(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public final void a(com.mbridge.msdk.newreward.function.c.c cVar, com.mbridge.msdk.newreward.a.d dVar) {
        if (cVar != null && dVar != null) {
            if (!this.f) {
                a();
                return;
            }
            this.l = dVar;
            this.i = cVar;
            HandlerThread handlerThread = new HandlerThread("load_check_controller");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.g = handler;
            handler.postDelayed(new Runnable() { // from class: com.mbridge.msdk.newreward.function.f.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        b.a(b.this);
                    } catch (Exception e) {
                        ad.a("LoadCheckController", "startCheckTask error: " + e.getMessage());
                    }
                    b.this.g.postDelayed(this, b.this.e);
                }
            }, this.e);
            return;
        }
        a();
    }

    private void a() {
        com.mbridge.msdk.newreward.function.e.c.a().b().b(this.a, this.b, this.c);
    }

    private void a(com.mbridge.msdk.newreward.a.e eVar, com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
        eVar.w().a(bVar, bVar2);
    }

    private com.mbridge.msdk.newreward.a.e a(com.mbridge.msdk.newreward.function.d.a.b bVar) {
        com.mbridge.msdk.newreward.a.e eVar = new com.mbridge.msdk.newreward.a.e(false, this.a, bVar.f(), this.c, bVar.g());
        eVar.d(bVar.e());
        eVar.e(30000);
        eVar.f(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        eVar.c(this.b);
        eVar.d(true);
        eVar.e(false);
        eVar.f(false);
        return eVar;
    }

    public static /* synthetic */ void a(b bVar) {
        if (bVar.l.a() != null) {
            for (com.mbridge.msdk.newreward.a.e eVar : bVar.l.a()) {
                if (eVar.q() == 1) {
                    return;
                }
            }
        }
        if (bVar.j) {
            return;
        }
        bVar.j = true;
        com.mbridge.msdk.newreward.function.e.c.a().b().a(bVar.a, bVar.b, bVar.c, bVar.d, new com.mbridge.msdk.newreward.function.e.b() { // from class: com.mbridge.msdk.newreward.function.f.b.2
            @Override // com.mbridge.msdk.newreward.function.e.b
            public final void a(List<com.mbridge.msdk.newreward.function.d.a.b> list) {
                b.a(b.this, list);
            }

            @Override // com.mbridge.msdk.newreward.function.e.b
            public final void a() {
                b.a(b.this, (com.mbridge.msdk.newreward.a.e) null, (com.mbridge.msdk.newreward.function.d.a.b) null);
            }
        });
    }

    public static /* synthetic */ void a(b bVar, List list) {
        Iterator it2 = list.iterator();
        final com.mbridge.msdk.newreward.function.d.a.b bVar2 = null;
        final com.mbridge.msdk.newreward.function.d.a.b bVar3 = null;
        while (it2.hasNext()) {
            com.mbridge.msdk.newreward.function.d.a.b bVar4 = (com.mbridge.msdk.newreward.function.d.a.b) it2.next();
            if (bVar4.g()) {
                long G = bVar4.G();
                if (G == 0) {
                    com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
                } else if (TextUtils.isEmpty(bVar4.f())) {
                    com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
                } else if (System.currentTimeMillis() - G > bVar.h && bVar4.s() == null) {
                    com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
                } else if (bVar4.q() <= 0.0d && bVar4.E() != 1) {
                    com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
                } else {
                    if (bVar3 != null && bVar4.q() <= bVar3.q()) {
                    }
                    bVar3 = bVar4;
                }
            } else if (bVar4.G() == 0) {
                com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
            } else if (bVar4.C() != null && bVar4.C().size() != 0) {
                if (bVar3 != null && bVar4.G() <= bVar3.G()) {
                }
                bVar3 = bVar4;
            } else {
                com.mbridge.msdk.newreward.function.e.c.a().b().b(bVar4.a(), bVar4.b(), bVar4.c(), bVar4.e(), 8);
            }
        }
        if (list.size() != 0 && !bVar.k) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                com.mbridge.msdk.newreward.function.d.a.b bVar5 = (com.mbridge.msdk.newreward.function.d.a.b) it3.next();
                if (bVar5 != bVar3 && bVar5.s() != null && (bVar2 == null || bVar5.G() > bVar2.G())) {
                    bVar2 = bVar5;
                }
            }
        }
        if (!bVar.k && bVar2 != null) {
            bVar.k = true;
            final com.mbridge.msdk.newreward.a.e a = bVar.a(bVar2);
            try {
                com.mbridge.msdk.newreward.function.c.c cVar = bVar.i;
                cVar.a(a, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, cVar.a("check_type", "download_start_resource", "campaign", bVar2));
            } catch (Exception e) {
                ad.b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e.getMessage());
            }
            bVar.a(a, bVar2, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.f.b.4
                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(Object obj) {
                    b.this.k = false;
                    try {
                        b.this.i.a(a, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, b.this.i.a("check_type", "download_success", "campaign", bVar2));
                    } catch (Exception e2) {
                        ad.b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e2.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(com.mbridge.msdk.foundation.c.b bVar6) {
                    b.this.k = false;
                    try {
                        b.this.i.a(a, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, b.this.i.a("check_type", "download_failed", "campaign", bVar2));
                    } catch (Exception e2) {
                        ad.b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e2.getMessage());
                    }
                }
            });
        }
        if (bVar3 != null) {
            List<CampaignEx> C = bVar3.C();
            final com.mbridge.msdk.newreward.a.e a2 = bVar.a(bVar3);
            if (C == null) {
                try {
                    com.mbridge.msdk.newreward.function.c.c cVar2 = bVar.i;
                    cVar2.a(a2, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, cVar2.a("check_type", "check_start_campaign"));
                } catch (Exception e2) {
                    ad.b("LoadCheckController", "handlerLoadFailedCampaigns error: " + e2.getMessage());
                }
                com.mbridge.msdk.newreward.function.c.c cVar3 = bVar.i;
                cVar3.a(cVar3.a("command_manager", cVar3, "adapter_model", a2), new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.f.b.5
                    @Override // com.mbridge.msdk.newreward.a.b.b
                    public final void a(Object obj) {
                        b.a(b.this, bVar3, a2);
                    }

                    @Override // com.mbridge.msdk.newreward.a.b.b
                    public final void a(com.mbridge.msdk.foundation.c.b bVar6) {
                        b.a(b.this, a2, bVar3);
                    }
                });
                return;
            }
            try {
                com.mbridge.msdk.newreward.function.c.c cVar4 = bVar.i;
                cVar4.a(a2, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, cVar4.a("check_type", "check_start_resource"));
            } catch (Exception e3) {
                ad.b("LoadCheckController", "handlerLoadFailedCampaigns error: " + e3.getMessage());
            }
            bVar.a(a2, bVar3, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.f.b.3
                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(Object obj) {
                    b.a(b.this, bVar3, a2);
                }

                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(com.mbridge.msdk.foundation.c.b bVar6) {
                    b.a(b.this, a2, bVar3);
                }
            });
            return;
        }
        bVar.j = false;
    }

    public static /* synthetic */ void a(b bVar, com.mbridge.msdk.newreward.a.e eVar, com.mbridge.msdk.newreward.function.d.a.b bVar2) {
        Map a;
        bVar.j = false;
        if (eVar == null) {
            return;
        }
        try {
            if (bVar2 == null) {
                a = bVar.i.a("check_type", "check_failed");
            } else {
                a = bVar.i.a("check_type", "check_failed", "campaign", bVar2);
            }
            bVar.i.a(eVar, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, a);
        } catch (Exception e) {
            ad.b("LoadCheckController", "reportLoadCheckFailed error: " + e.getMessage());
        }
    }

    public static /* synthetic */ void a(b bVar, com.mbridge.msdk.newreward.function.d.a.b bVar2, com.mbridge.msdk.newreward.a.e eVar) {
        bVar.j = false;
        if (eVar == null) {
            return;
        }
        com.mbridge.msdk.newreward.function.c.c cVar = bVar.i;
        cVar.a(eVar, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_CHECK, cVar.a("check_type", "check_success", "campaign", bVar2));
        eVar.c(true);
        if (!bVar2.g() || bVar2.q() <= 0.0d) {
            bVar.l.a(eVar);
        }
    }
}
