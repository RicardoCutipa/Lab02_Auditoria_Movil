package com.mbridge.msdk.newreward.function.f;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.g;
import com.mbridge.msdk.foundation.same.b;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import java.io.IOException;
import java.util.List;
/* loaded from: classes3.dex */
public final class a {
    private com.mbridge.msdk.newreward.function.d.a.b a;
    private com.mbridge.msdk.newreward.a.e b;

    private boolean a(com.mbridge.msdk.newreward.function.d.a.a aVar) {
        CampaignEx g;
        if (aVar != null && (g = aVar.g()) != null) {
            try {
                if (g.getPlayable_ads_without_video() == 2) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public final com.mbridge.msdk.newreward.function.d.a.b b() {
        return this.a;
    }

    public final boolean c() {
        com.mbridge.msdk.newreward.function.d.a.b bVar = this.a;
        return bVar != null && bVar.y();
    }

    public final void b(com.mbridge.msdk.newreward.function.d.a.b bVar) throws MBridgeError {
        boolean z;
        if (bVar != null && bVar.s() != null) {
            for (com.mbridge.msdk.newreward.function.d.a.a aVar : bVar.s()) {
                CampaignEx g = aVar.g();
                if (g != null && g.getOfferType() != 99) {
                    if (a(aVar)) {
                        z = (an.a(g.getendcard_url()) && TextUtils.isEmpty(g.getMraid())) ? false : true;
                        if (aVar.f() == null && aVar.e() == null) {
                            throw new MBridgeError(880003, "playable offer endcard or mraid is null");
                        }
                    } else {
                        z = !an.a(g.getVideoUrlEncode());
                        if (aVar.d() == null) {
                            throw new MBridgeError(880003, "No video campaign");
                        }
                    }
                    if (z) {
                        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                        if (com.mbridge.msdk.f.b.a() && ai.c(g)) {
                            g.setRtinsType(ai.c(c, g.getPackageName()) ? 1 : 2);
                        }
                        try {
                            com.mbridge.msdk.foundation.same.report.d.b b = com.mbridge.msdk.foundation.same.report.d.c.a().b(g.getLocalRequestId());
                            if (b == null) {
                                b = new com.mbridge.msdk.foundation.same.report.d.b();
                                b.c(g.getLocalRequestId());
                                b.b(g.getAdType());
                                b.d(g.getCampaignUnitId());
                                b.i(g.isBidCampaign() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
                            }
                            b.a(g);
                            com.mbridge.msdk.newreward.a.e eVar = this.b;
                            if (eVar != null && eVar.p() != null) {
                                com.mbridge.msdk.videocommon.d.a a = this.b.p().a();
                                if (a != null) {
                                    b.h(a.b());
                                    b.f(a.c());
                                }
                                com.mbridge.msdk.videocommon.d.c b2 = this.b.p().b();
                                if (b2 != null) {
                                    b.g(b2.l());
                                    b.n(b2.k());
                                }
                            }
                            com.mbridge.msdk.foundation.same.b.a(g, com.mbridge.msdk.foundation.controller.c.m().c(), b, new b.a() { // from class: com.mbridge.msdk.newreward.function.f.a.1
                                @Override // com.mbridge.msdk.foundation.same.b.a
                                public final void a(String str, com.mbridge.msdk.foundation.same.report.d.b bVar2) {
                                    com.mbridge.msdk.foundation.same.report.d.c.a().a(str, bVar2);
                                }
                            });
                        } catch (Exception e) {
                            if (MBridgeConstans.DEBUG) {
                                e.printStackTrace();
                            }
                        }
                        if (!com.mbridge.msdk.foundation.same.b.a(c, g)) {
                            ai.a(bVar.c(), g, com.mbridge.msdk.foundation.same.a.x);
                            throw new MBridgeError(880021, "APP ALREADY INSTALLED");
                        }
                    } else {
                        continue;
                    }
                }
            }
            return;
        }
        throw new MBridgeError(880003, "Need show campaign list is NULL!");
    }

    public final void c(com.mbridge.msdk.newreward.function.d.a.b bVar) {
        if (bVar == null || bVar.s() == null) {
            return;
        }
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        k a = k.a(h.a(c));
        for (com.mbridge.msdk.newreward.function.d.a.a aVar : bVar.s()) {
            CampaignEx g = aVar.g();
            if (g != null) {
                if (com.mbridge.msdk.f.b.a()) {
                    if (!ai.c(c, g.getPackageName())) {
                        a(a, g);
                    }
                } else {
                    a(a, g);
                }
            }
        }
    }

    public final List<CampaignEx> a() {
        com.mbridge.msdk.newreward.function.d.a.b bVar = this.a;
        if (bVar == null) {
            return null;
        }
        return bVar.C();
    }

    public final void a(com.mbridge.msdk.newreward.function.d.a.b bVar) {
        this.a = bVar;
    }

    public final void a(com.mbridge.msdk.newreward.a.e eVar, com.mbridge.msdk.newreward.function.g.a aVar, com.mbridge.msdk.newreward.a.b.b bVar) {
        this.b = eVar;
        try {
            new com.mbridge.msdk.newreward.a.b.c(eVar).a(aVar, new C0315a(eVar, this, bVar));
        } catch (IOException e) {
            if (bVar != null) {
                bVar.a(new com.mbridge.msdk.foundation.c.b(880020, e.getMessage()));
            }
        }
    }

    private void a(k kVar, CampaignEx campaignEx) {
        if (kVar == null || kVar.b(campaignEx.getId())) {
            return;
        }
        g gVar = new g();
        gVar.a(campaignEx.getId());
        gVar.b(campaignEx.getFca());
        gVar.c(campaignEx.getFcb());
        gVar.a(0);
        gVar.d(0);
        gVar.a(System.currentTimeMillis());
        kVar.a(gVar);
    }

    /* renamed from: com.mbridge.msdk.newreward.function.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0315a implements com.mbridge.msdk.newreward.a.b.b {
        private com.mbridge.msdk.newreward.a.e a;
        private a b;
        private com.mbridge.msdk.newreward.a.b.b c;

        public C0315a(com.mbridge.msdk.newreward.a.e eVar, a aVar, com.mbridge.msdk.newreward.a.b.b bVar) {
            this.a = eVar;
            this.b = aVar;
            this.c = bVar;
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(Object obj) {
            try {
                com.mbridge.msdk.newreward.function.d.a.b bVar = (com.mbridge.msdk.newreward.function.d.a.b) obj;
                bVar.b(this.a.x());
                int H = (int) (this.a.H() * 1.2d);
                bVar.d(H);
                bVar.e(H);
                bVar.b(Math.max(this.a.J(), bVar.n()));
                this.b.a(bVar);
                if (!TextUtils.isEmpty(bVar.i())) {
                    MBridgeGlobalCommon.SESSION_ID = bVar.i();
                }
                MBridgeSharedPreferenceModel.getInstance().putInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, bVar.c()), bVar.D());
                com.mbridge.msdk.newreward.function.e.c.a().b().a(bVar);
                com.mbridge.msdk.newreward.a.b.b bVar2 = this.c;
                if (bVar2 == null) {
                    return;
                }
                bVar2.a(obj);
            } catch (Exception e) {
                ad.a("CampaignModel", "reqSuccessful: ", e);
                com.mbridge.msdk.newreward.a.b.b bVar3 = this.c;
                if (bVar3 != null) {
                    bVar3.a(new com.mbridge.msdk.foundation.c.b(880020, e.getMessage()));
                }
            }
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(com.mbridge.msdk.foundation.c.b bVar) {
            com.mbridge.msdk.newreward.a.b.b bVar2 = this.c;
            if (bVar2 == null) {
                return;
            }
            try {
                bVar2.a(bVar);
            } catch (Exception e) {
                ad.a("CampaignModel", "reqFailed: ", e);
            }
        }
    }
}
