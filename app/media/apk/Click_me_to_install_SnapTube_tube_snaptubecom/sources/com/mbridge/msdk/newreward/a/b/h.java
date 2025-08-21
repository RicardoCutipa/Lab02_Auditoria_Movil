package com.mbridge.msdk.newreward.a.b;

import android.content.Context;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.List;
/* loaded from: classes3.dex */
public final class h implements com.mbridge.msdk.newreward.a.b.a {

    /* loaded from: classes3.dex */
    public static final class a implements com.mbridge.msdk.foundation.same.c.c {
        private final com.mbridge.msdk.newreward.function.d.a.a a;
        private final b b;

        public a(com.mbridge.msdk.newreward.function.d.a.a aVar, b bVar) {
            this.a = aVar;
            this.b = bVar;
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onFailedLoad(String str, String str2) {
            b bVar = this.b;
            if (bVar == null) {
                return;
            }
            bVar.a(this.a);
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            b bVar = this.b;
            if (bVar == null) {
                return;
            }
            bVar.a(this.a);
        }
    }

    @Override // com.mbridge.msdk.newreward.a.b.a
    public final void a(Object obj, b bVar) throws IOException {
        List<CampaignEx.c.a> a2;
        com.mbridge.msdk.newreward.function.d.a.a aVar = (com.mbridge.msdk.newreward.function.d.a.a) obj;
        CampaignEx g = aVar.g();
        String imageUrl = g.getImageUrl();
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        com.mbridge.msdk.foundation.same.c.b.a(c).a(imageUrl, new a(aVar, bVar));
        com.mbridge.msdk.foundation.same.c.b.a(c).a(g.getIconUrl(), new a(aVar, bVar));
        CampaignEx.c rewardTemplateMode = g.getRewardTemplateMode();
        if (rewardTemplateMode == null || (a2 = rewardTemplateMode.a()) == null) {
            return;
        }
        for (CampaignEx.c.a aVar2 : a2) {
            List<String> list = aVar2.a;
            if (list != null) {
                for (String str : list) {
                    com.mbridge.msdk.foundation.same.c.b.a(c).a(str, new a(aVar, bVar));
                }
            }
        }
    }
}
