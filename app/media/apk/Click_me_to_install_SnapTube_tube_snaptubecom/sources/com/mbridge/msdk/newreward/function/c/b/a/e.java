package com.mbridge.msdk.newreward.function.c.b.a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
/* loaded from: classes3.dex */
public final class e implements com.mbridge.msdk.newreward.function.c.b.a {
    com.mbridge.msdk.newreward.a.e a;
    com.mbridge.msdk.newreward.function.c.c b;

    @Override // com.mbridge.msdk.newreward.function.c.b.a
    public final void a(com.mbridge.msdk.newreward.function.c.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
        com.mbridge.msdk.newreward.function.f.e p;
        com.mbridge.msdk.videocommon.d.c b;
        Queue<Integer> B;
        Integer poll;
        int intValue;
        try {
            Map map = (Map) bVar.b();
            this.a = (com.mbridge.msdk.newreward.a.e) map.get("adapter_model");
            this.b = (com.mbridge.msdk.newreward.function.c.c) map.get("command_manager");
            try {
                Map<String, Long> map2 = com.mbridge.msdk.foundation.same.a.d.k;
                if (map2 != null && map2.size() > 0) {
                    com.mbridge.msdk.foundation.same.a.d.k.clear();
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.c.m().c())).a(this.a.y());
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
            try {
                com.mbridge.msdk.newreward.a.e eVar = this.a;
                if (eVar.s() == 2 && TextUtils.isEmpty(eVar.A())) {
                    com.mbridge.msdk.foundation.c.b b2 = com.mbridge.msdk.foundation.c.a.b(880035, "errorCode: 3507 errorMessage: data load failed, errorMsg is bidToken null");
                    throw new MBridgeError(b2.a(), b2.b());
                }
                if (com.mbridge.msdk.system.a.map != null) {
                    if (((MBridgeDailyPlayModel) this.b.a(new HashMap(), com.mbridge.msdk.newreward.function.c.e.CREATE_DAILY)).isOverDailyCap()) {
                        bVar2.a(new com.mbridge.msdk.foundation.c.b(880019));
                        return;
                    }
                    com.mbridge.msdk.newreward.a.e eVar2 = this.a;
                    if (eVar2 != null && (p = eVar2.p()) != null && (b = p.b()) != null && (B = b.B()) != null && B.size() != 0 && (poll = B.poll()) != null) {
                        intValue = poll.intValue() * 1000;
                        eVar2.e(intValue);
                        bVar2.a((Object) null);
                        return;
                    }
                    intValue = 25000;
                    eVar2.e(intValue);
                    bVar2.a((Object) null);
                    return;
                }
                com.mbridge.msdk.foundation.c.b b3 = com.mbridge.msdk.foundation.c.a.b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is not init sdk");
                throw new MBridgeError(b3.a(), b3.b());
            } catch (MBridgeError e3) {
                bVar2.a(new com.mbridge.msdk.foundation.c.b(e3.getErrorCode(), e3.getErrorMessage()));
            }
        } catch (Exception e4) {
            bVar2.a(new com.mbridge.msdk.foundation.c.b(880020, e4.getMessage()));
        }
    }
}
