package com.mbridge.msdk.newreward.a.a;

import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.a.e;
import com.mbridge.msdk.newreward.function.c.c;
import com.mbridge.msdk.out.MBridgeIds;
/* loaded from: classes3.dex */
public abstract class a implements com.mbridge.msdk.newreward.a.b.b {
    private static String d = "LoadController";
    protected c a;
    protected MBridgeIds b;
    protected e c;
    private RewardVideoListener e;

    public a(c cVar) {
        this.a = cVar;
    }

    public final void a(int i, Object obj) {
        if (i == 1) {
            if (this.c.f()) {
                return;
            }
            c cVar = this.a;
            e eVar = this.c;
            cVar.a(eVar, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_V3_CAMPAIGN_SUCCESS, cVar.a("metrics_data", obj, "auto_load", Integer.valueOf(eVar.z() ? 2 : 1), "cache", 2));
            if (this.e != null) {
                this.c.b(true);
                this.e.onLoadSuccess(this.b);
            }
        } else if (i != 2) {
        } else {
            this.c.b(2);
            if (this.c.g()) {
                return;
            }
            c cVar2 = this.a;
            cVar2.a(this.c, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_VIDEO_CAMPAIGN_SUCCESS, cVar2.a("cache", 2));
            if (this.e != null) {
                this.c.c(true);
                this.e.onVideoLoadSuccess(this.b);
            }
        }
    }

    public final void b(final com.mbridge.msdk.foundation.c.b bVar) {
        c cVar = this.a;
        cVar.b(cVar.a("adapter_model", this.c, "command_manager", cVar, "scene", 2, "reason", bVar), new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.a.a.a.2
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
                a.this.a(1, obj);
                a.this.a(2, obj);
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar2) {
                a aVar = a.this;
                aVar.a(aVar.b, bVar);
            }
        });
    }

    public final void a(MBridgeIds mBridgeIds, com.mbridge.msdk.foundation.c.b bVar) {
        this.c.b(2);
        if (this.c.g()) {
            return;
        }
        c cVar = this.a;
        cVar.a(this.c, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_FAILED, cVar.a("metrics_data", bVar));
        if (this.e != null) {
            this.c.c(true);
            RewardVideoListener rewardVideoListener = this.e;
            if (rewardVideoListener != null) {
                rewardVideoListener.onVideoLoadFail(mBridgeIds, bVar.b());
            }
        }
    }

    public final void a(e eVar) {
        eVar.b(1);
        this.c = eVar;
        this.e = eVar.B();
        MBridgeIds mBridgeIds = (MBridgeIds) this.a.a((Object) null, com.mbridge.msdk.newreward.function.c.e.CREATE_BIDS);
        this.b = mBridgeIds;
        mBridgeIds.setLocalRequestId(this.c.x());
        this.b.setBidToken(this.c.A());
        c cVar = this.a;
        cVar.c(cVar.a("command_type", com.mbridge.msdk.newreward.function.c.e.PRE_HANDLE_LOAD, "command_manager", cVar, "adapter_model", this.c), new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.a.a.a.1
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
                a aVar = a.this;
                c cVar2 = aVar.a;
                cVar2.a(cVar2.a("command_manager", cVar2, "adapter_model", aVar.c), a.this);
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar) {
                a aVar = a.this;
                aVar.a(aVar.b, bVar);
            }
        });
    }
}
