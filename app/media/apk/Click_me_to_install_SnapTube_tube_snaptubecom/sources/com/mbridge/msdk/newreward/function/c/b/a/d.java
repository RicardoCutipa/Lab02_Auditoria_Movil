package com.mbridge.msdk.newreward.function.c.b.a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.newreward.a.c.a;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import com.mbridge.msdk.newreward.function.d.c.n;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.Map;
import java.util.UUID;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes3.dex */
public final class d implements a.InterfaceC0310a, com.mbridge.msdk.newreward.function.c.b.a {
    com.mbridge.msdk.newreward.function.c.a.a a;
    com.mbridge.msdk.newreward.a.b.b b;
    com.mbridge.msdk.newreward.function.c.c c;
    com.mbridge.msdk.newreward.a.e d;
    com.mbridge.msdk.newreward.function.c.b.b.c e;
    private Map i;
    private String f = UUID.randomUUID().toString();
    private String g = UUID.randomUUID().toString();
    private long h = 10000;
    private volatile boolean j = false;

    /* loaded from: classes3.dex */
    public class b implements com.mbridge.msdk.newreward.a.b.b {
        private b() {
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(Object obj) {
            com.mbridge.msdk.newreward.a.c.a.a().a(d.this.f);
            d dVar = d.this;
            dVar.b.a(dVar.c.a("type", 2, "object", obj));
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(com.mbridge.msdk.foundation.c.b bVar) {
            d dVar = d.this;
            com.mbridge.msdk.newreward.function.c.b.b.e eVar = new com.mbridge.msdk.newreward.function.c.b.b.e(bVar, dVar.d, dVar.c, 2);
            com.mbridge.msdk.newreward.function.c.b.b.c cVar = d.this.e;
            if (cVar == null || !cVar.a(eVar)) {
                com.mbridge.msdk.newreward.a.c.a.a().a(d.this.f);
                com.mbridge.msdk.newreward.function.e.c.a().b().a(d.this.d.n(), d.this.d.u(), d.this.d.y(), d.this.d.x(), 404);
                d.this.b.a(bVar);
                return;
            }
            d.this.e.a(eVar, this);
        }
    }

    private int b() {
        com.mbridge.msdk.newreward.function.f.e p;
        com.mbridge.msdk.videocommon.d.c b2;
        try {
            com.mbridge.msdk.newreward.a.e eVar = this.d;
            return (eVar == null || (p = eVar.p()) == null || (b2 = p.b()) == null) ? MBridgeCommon.DEFAULT_LOAD_TIMEOUT : b2.F() * 1000;
        } catch (Exception unused) {
            return MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        }
    }

    public final void a(com.mbridge.msdk.newreward.function.c.a.a aVar) {
        this.a = aVar;
        this.e = new com.mbridge.msdk.newreward.function.c.b.b.c(aVar);
    }

    @Override // com.mbridge.msdk.newreward.function.c.b.a
    public final void a(com.mbridge.msdk.newreward.function.c.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
        try {
            this.b = bVar2;
            int b2 = b();
            com.mbridge.msdk.newreward.a.c.a.a().a(this.f, b2, this);
            bVar.a(com.mbridge.msdk.newreward.function.c.e.REQ_CAMPAIGN);
            Map map = (Map) bVar.b();
            this.i = map;
            this.c = (com.mbridge.msdk.newreward.function.c.c) map.get("command_manager");
            com.mbridge.msdk.newreward.a.e eVar = (com.mbridge.msdk.newreward.a.e) this.i.get("adapter_model");
            this.d = eVar;
            eVar.f(b2);
            com.mbridge.msdk.newreward.function.c.c cVar = this.c;
            com.mbridge.msdk.newreward.a.e eVar2 = this.d;
            cVar.a(eVar2, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_V3_START, cVar.a("auto_load", Integer.valueOf(eVar2.z() ? 2 : 1), "hst", com.mbridge.msdk.foundation.same.net.g.d.f().a(this.d.A())));
            this.a.a(bVar, new a(bVar, this.i));
            long a2 = af.a().a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_CAMPAIGN_RETRY_TIMEOUT, 10000);
            this.h = a2;
            if (a2 > 0) {
                com.mbridge.msdk.newreward.a.c.a.a().a(this.g, this.h, this);
            }
            com.mbridge.msdk.newreward.function.e.c.a().b().a(this.d.n(), this.d.u(), this.d.y(), this.d.x(), !TextUtils.isEmpty(this.d.A()), this.d.A(), this.d.J());
        } catch (Exception e) {
            ad.a("LoadControllerReceiver", "action", e);
            if (this.d != null) {
                com.mbridge.msdk.newreward.function.e.c.a().b().a(this.d.n(), this.d.u(), this.d.y(), this.d.x(), 8);
            }
            com.mbridge.msdk.newreward.a.c.a.a().a(this.g);
            com.mbridge.msdk.newreward.a.c.a.a().a(this.f);
            if (bVar2 != null) {
                bVar2.a(new com.mbridge.msdk.foundation.c.b(880020, e.getMessage()));
            }
        }
    }

    /* loaded from: classes3.dex */
    public final class a implements com.mbridge.msdk.newreward.a.b.b {
        private final com.mbridge.msdk.newreward.function.c.b b;
        private final Map c;

        public a(com.mbridge.msdk.newreward.function.c.b bVar, Map map) {
            this.b = bVar;
            this.c = map;
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(Object obj) {
            com.mbridge.msdk.foundation.c.b a;
            if (d.this.j) {
                return;
            }
            d.this.j = true;
            com.mbridge.msdk.newreward.a.c.a.a().a(d.this.g);
            com.mbridge.msdk.newreward.function.d.a.b bVar = (com.mbridge.msdk.newreward.function.d.a.b) obj;
            d dVar = d.this;
            com.mbridge.msdk.newreward.function.c.c cVar = dVar.c;
            com.mbridge.msdk.newreward.a.e eVar = dVar.d;
            cVar.a(eVar, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_V3_RES_SUCCESS, cVar.a("metrics_data", bVar, "auto_load", Integer.valueOf(eVar.z() ? 2 : 1), DbParams.KEY_CHANNEL_RESULT, 1, "cache", 2, PubnativeInsightCrashModel.ERROR_TIMEOUT, Integer.valueOf(d.this.d.G()), "hst", bVar != null ? bVar.H() : ""));
            d dVar2 = d.this;
            dVar2.b.a(dVar2.c.a("type", 1, "object", bVar));
            ((MBridgeOffsetManager) d.this.c.a((Object) null, com.mbridge.msdk.newreward.function.c.e.CREATE_OFFSET)).increaseOffset(bVar.s().size());
            d dVar3 = d.this;
            com.mbridge.msdk.newreward.function.c.c cVar2 = dVar3.c;
            cVar2.d(cVar2.a("adapter_model", dVar3.d, "campaign", bVar));
            try {
                d dVar4 = d.this;
                com.mbridge.msdk.newreward.function.c.c cVar3 = dVar4.c;
                cVar3.c(cVar3.a("adapter_model", dVar4.d, "campaign", bVar));
                this.b.a(com.mbridge.msdk.newreward.function.c.e.REQ_DOWN_CAMPAIGN);
                this.c.put("campaign", bVar);
                this.b.a(this.c);
                d dVar5 = d.this;
                dVar5.a.a(this.b, new b());
            } catch (MBridgeError e) {
                com.mbridge.msdk.newreward.a.c.a.a().a(d.this.f);
                com.mbridge.msdk.newreward.function.e.c.a().b().a(bVar.a(), bVar.b(), bVar.c(), bVar.e(), 403);
                if (e.getErrorMessage().contains("APP ALREADY INSTALLED")) {
                    int errorCode = e.getErrorCode();
                    a = com.mbridge.msdk.foundation.c.a.a(errorCode, 880021, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e.getErrorMessage());
                } else {
                    int errorCode2 = e.getErrorCode();
                    a = com.mbridge.msdk.foundation.c.a.a(errorCode2, 880003, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e.getErrorMessage());
                }
                d.this.b.a(a);
            }
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(com.mbridge.msdk.foundation.c.b bVar) {
            d dVar = d.this;
            com.mbridge.msdk.newreward.function.c.b.b.e eVar = new com.mbridge.msdk.newreward.function.c.b.b.e(bVar, dVar.d, dVar.c, 1);
            if (!d.this.e.a(eVar)) {
                if (d.this.j) {
                    return;
                }
                d.this.j = true;
                com.mbridge.msdk.newreward.a.c.a.a().a(d.this.g);
                com.mbridge.msdk.newreward.a.c.a.a().a(d.this.f);
                try {
                    d dVar2 = d.this;
                    com.mbridge.msdk.newreward.function.c.c cVar = dVar2.c;
                    com.mbridge.msdk.newreward.a.e eVar2 = dVar2.d;
                    cVar.a(eVar2, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_V3_RES_FAIL, cVar.a("auto_load", Integer.valueOf(eVar2.z() ? 2 : 1), DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(bVar.m() ? 1 : 2), "code", Integer.valueOf(bVar.i()), "reason", bVar.b(), PubnativeInsightCrashModel.ERROR_TIMEOUT, Integer.valueOf(d.this.d.G()), "hst", bVar.j(), "err_desc", bVar.l()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ((MBridgeOffsetManager) d.this.c.a((Object) null, com.mbridge.msdk.newreward.function.c.e.CREATE_OFFSET)).resetOffset();
                if (bVar != null) {
                    try {
                        if (bVar.a("campaign_request_error_type") != null) {
                            com.mbridge.msdk.newreward.function.e.c.a().b().a(d.this.d.n(), d.this.d.u(), d.this.d.y(), d.this.d.x(), ((Integer) bVar.a("campaign_request_error_type")).intValue());
                        }
                    } catch (Exception unused) {
                    }
                }
                d.this.b.a(bVar);
                return;
            }
            d.this.e.a(eVar, this);
        }
    }

    @Override // com.mbridge.msdk.newreward.a.c.a.InterfaceC0310a
    public final void a(String str, long j) {
        if (TextUtils.equals(str, this.f)) {
            com.mbridge.msdk.newreward.function.e.c.a().b().a(this.d.n(), this.d.u(), this.d.y(), this.d.x(), 405);
            String a2 = a();
            com.mbridge.msdk.newreward.a.b.b bVar = this.b;
            bVar.a(new com.mbridge.msdk.foundation.c.b(880010, "errorCode: 3401 errorMessage: " + a2));
        } else if (!TextUtils.equals(str, this.g) || this.e == null) {
        } else {
            com.mbridge.msdk.newreward.function.c.b.b.e eVar = new com.mbridge.msdk.newreward.function.c.b.b.e(null, this.d, this.c, 3);
            if (this.e.a(eVar)) {
                com.mbridge.msdk.newreward.function.c.b bVar2 = new com.mbridge.msdk.newreward.function.c.b();
                bVar2.a(com.mbridge.msdk.newreward.function.c.e.REQ_CAMPAIGN);
                com.mbridge.msdk.newreward.function.c.c cVar = this.c;
                bVar2.a(cVar.a("adapter_model", this.d, "command_manager", cVar));
                this.e.a(eVar, new a(bVar2, this.i));
            }
        }
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        try {
            com.mbridge.msdk.newreward.a.e eVar = this.d;
            if (eVar != null && eVar.v() != null) {
                com.mbridge.msdk.newreward.function.d.a.b b2 = this.d.v().b();
                if (b2 != null && b2.s() != null && b2.s().size() > 0) {
                    for (com.mbridge.msdk.newreward.function.d.a.a aVar : b2.s()) {
                        if (aVar != null) {
                            n d = aVar.d();
                            if (d != null && !d.c()) {
                                sb.append(" video timeout ");
                            }
                            com.mbridge.msdk.newreward.function.d.c.d<?> c = aVar.c();
                            if (c != null && !c.c()) {
                                sb.append(" video_template timeout ");
                            }
                            com.mbridge.msdk.newreward.function.d.c.d<?> f = aVar.f();
                            if (f != null && !f.c()) {
                                sb.append(" ec_template timeout ");
                            }
                        }
                    }
                } else {
                    sb.append(" load timeout ");
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }
}
