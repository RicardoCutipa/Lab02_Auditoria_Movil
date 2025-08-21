package com.mbridge.msdk.newreward.a.a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.a.e;
import com.mbridge.msdk.newreward.function.c.c;
import java.util.Map;
/* loaded from: classes3.dex */
public final class b extends a {
    public b(c cVar) {
        super(cVar);
    }

    @Override // com.mbridge.msdk.newreward.a.b.b
    public final void a(Object obj) {
        Map map = (Map) obj;
        a(((Integer) map.get("type")).intValue(), map.get("object"));
    }

    @Override // com.mbridge.msdk.newreward.a.b.b
    public final void a(com.mbridge.msdk.foundation.c.b bVar) {
        if (bVar != null && this.c != null) {
            try {
                if (bVar.i() == -1) {
                    this.c.c(System.currentTimeMillis());
                }
                e eVar = this.c;
                eVar.a(bVar.i() + "");
                com.mbridge.msdk.foundation.same.net.g.c a = com.mbridge.msdk.foundation.same.net.g.c.a();
                a.a(this.c.t() + "_" + this.c.u() + "_" + this.c.y() + "_" + this.c.n(), bVar.i(), bVar.k(), System.currentTimeMillis());
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
        if (!this.c.j() && !this.c.k() && !this.c.l()) {
            b(bVar);
        } else {
            a(this.b, bVar);
        }
    }
}
