package com.mbridge.msdk.newreward.function.d.c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
/* loaded from: classes3.dex */
public final class j extends c {
    private final v c;

    public j(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar) {
        super(bVar, aVar);
        this.c = new v(a(), b(), this);
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.c
    public final boolean a_() {
        if (b() == null) {
            return false;
        }
        CampaignEx g = b().g();
        if (g != null && !TextUtils.isEmpty(g.getendcard_url())) {
            ArrayList<Integer> rsIgnoreCheckRule = g.getRsIgnoreCheckRule();
            if (rsIgnoreCheckRule != null && rsIgnoreCheckRule.size() != 0) {
                try {
                    return rsIgnoreCheckRule.contains(2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final int h() {
        return 4;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final String j() {
        CampaignEx g;
        if (b() == null || (g = b().g()) == null || TextUtils.isEmpty(g.getendcard_url())) {
            return "";
        }
        return g.getendcard_url();
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final q k() {
        return this.c;
    }
}
