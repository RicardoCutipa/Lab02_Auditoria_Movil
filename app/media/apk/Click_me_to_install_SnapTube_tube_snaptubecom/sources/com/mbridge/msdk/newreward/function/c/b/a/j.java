package com.mbridge.msdk.newreward.function.c.b.a;

import com.mbridge.msdk.foundation.tools.ad;
import java.util.Map;
/* loaded from: classes3.dex */
public final class j implements com.mbridge.msdk.newreward.function.c.b.a {
    private com.mbridge.msdk.foundation.c.b a;

    @Override // com.mbridge.msdk.newreward.function.c.b.a
    public final void a(com.mbridge.msdk.newreward.function.c.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
        if (bVar != null && bVar.b() != null) {
            try {
                Map map = (Map) bVar.b();
                this.a = (com.mbridge.msdk.foundation.c.b) map.get("reason");
                com.mbridge.msdk.newreward.a.e eVar = (com.mbridge.msdk.newreward.a.e) map.get("adapter_model");
                map.put("candidate_type", 0);
                map.put("scene", 2);
                com.mbridge.msdk.newreward.function.a.b bVar3 = (com.mbridge.msdk.newreward.function.a.b) ((com.mbridge.msdk.newreward.function.c.c) map.get("command_manager")).b(map);
                if (!com.mbridge.msdk.newreward.function.h.a.c(eVar.A())) {
                    a(bVar2, this.a);
                    return;
                }
                eVar.e(true);
                if (bVar3 == null) {
                    a(bVar2, this.a);
                    return;
                } else if (bVar3.h() == com.mbridge.msdk.newreward.function.a.b.d) {
                    eVar.v().a(bVar3.a());
                    if (bVar2 != null) {
                        try {
                            bVar2.a(bVar3.a());
                            return;
                        } catch (Exception e) {
                            ad.a("SmartLoadReceiver", "handlerCandidateSuccess", e);
                            return;
                        }
                    }
                    return;
                } else {
                    a(bVar2, new com.mbridge.msdk.foundation.c.b(bVar3.g(), bVar3.b()));
                    return;
                }
            } catch (Exception e2) {
                ad.a("SmartLoadReceiver", "action", e2);
                if (bVar2 != null) {
                    com.mbridge.msdk.foundation.c.b bVar4 = this.a;
                    if (bVar4 == null) {
                        a(bVar2, new com.mbridge.msdk.foundation.c.b(-1, "SmartLoadReceiver action exception"));
                        return;
                    } else {
                        a(bVar2, bVar4);
                        return;
                    }
                }
                return;
            }
        }
        a(bVar2, new com.mbridge.msdk.foundation.c.b(-1, "command or object is null"));
    }

    private static void a(com.mbridge.msdk.newreward.a.b.b bVar, com.mbridge.msdk.foundation.c.b bVar2) {
        if (bVar != null) {
            try {
                bVar.a(bVar2);
            } catch (Exception e) {
                ad.a("SmartLoadReceiver", "handlerCandidateFailed", e);
            }
        }
    }
}
