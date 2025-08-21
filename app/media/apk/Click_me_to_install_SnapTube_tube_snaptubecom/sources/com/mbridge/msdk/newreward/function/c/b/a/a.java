package com.mbridge.msdk.newreward.function.c.b.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.ad;
import java.util.Map;
/* loaded from: classes3.dex */
public final class a implements com.mbridge.msdk.newreward.function.c.b.d {
    private com.mbridge.msdk.newreward.function.b.a a;

    public final Object a(Object obj) {
        com.mbridge.msdk.foundation.c.b bVar;
        com.mbridge.msdk.newreward.a.e eVar;
        com.mbridge.msdk.newreward.function.c.c cVar;
        int i;
        if (obj == null) {
            return null;
        }
        Map map = (Map) obj;
        if (map.get("reason") != null) {
            bVar = (com.mbridge.msdk.foundation.c.b) map.get("reason");
        } else {
            bVar = null;
        }
        if (map.get("adapter_model") != null) {
            eVar = (com.mbridge.msdk.newreward.a.e) map.get("adapter_model");
        } else {
            eVar = null;
        }
        if (map.get("command_manager") != null) {
            cVar = (com.mbridge.msdk.newreward.function.c.c) map.get("command_manager");
        } else {
            cVar = null;
        }
        if (eVar != null && cVar != null) {
            boolean z = false;
            if (map.get("candidate_type") != null) {
                i = ((Integer) map.get("candidate_type")).intValue();
            } else {
                i = 0;
            }
            if (this.a == null) {
                String y = eVar.y();
                if (eVar.n() == 287) {
                    z = true;
                }
                this.a = new com.mbridge.msdk.newreward.function.b.a(y, z, cVar);
            }
            com.mbridge.msdk.foundation.same.report.d.b bVar2 = new com.mbridge.msdk.foundation.same.report.d.b();
            bVar2.c(eVar.x());
            if (i == 0) {
                String A = eVar.A();
                if (TextUtils.isEmpty(A)) {
                    return null;
                }
                try {
                    com.mbridge.msdk.newreward.function.a.b a = this.a.a(bVar2, bVar, eVar, 2);
                    this.a.a(bVar2, A, a, null, null, eVar, 3);
                    return a;
                } catch (Exception e) {
                    ad.b("CandidateReceiver", "load error" + e.getMessage());
                    return null;
                }
            } else if (i == 1) {
                String A2 = eVar.A();
                if (TextUtils.isEmpty(A2)) {
                    return Boolean.FALSE;
                }
                try {
                    return Boolean.valueOf(this.a.a(A2));
                } catch (Exception e2) {
                    ad.b("CandidateReceiver", "loadCallBack error" + e2.getMessage());
                    return Boolean.FALSE;
                }
            } else if (i == 2) {
                String A3 = eVar.A();
                if (TextUtils.isEmpty(A3)) {
                    return null;
                }
                try {
                    com.mbridge.msdk.newreward.function.a.b a2 = this.a.a(bVar2, bVar, eVar, 2);
                    com.mbridge.msdk.newreward.function.b.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a(bVar2, A3, a2, null, null, eVar, 1);
                    }
                    return a2;
                } catch (Exception e3) {
                    ad.b("CandidateReceiver", "loadCallBack error" + e3.getMessage());
                    return null;
                }
            } else if (TextUtils.isEmpty(eVar.A())) {
                return null;
            } else {
                try {
                    return this.a.a(bVar2, bVar, eVar, 2);
                } catch (Exception e4) {
                    ad.b("CandidateReceiver", "load error" + e4.getMessage());
                }
            }
        }
        return null;
    }
}
