package com.mbridge.msdk.mbnative.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class a extends b<String, List<Campaign>> {
    private f a = f.a(h.a(com.mbridge.msdk.foundation.controller.c.m().c()));
    private int b;

    public a(int i) {
        this.b = i;
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ List<Campaign> b(String str, int i) {
        String str2 = str;
        List<CampaignEx> a = this.a.a(str2, i, 1, this.b);
        if (a == null) {
            return null;
        }
        if (a(a, 1)) {
            for (int i2 = 0; i2 < a.size(); i2++) {
                CampaignEx campaignEx = a.get(i2);
                campaignEx.setCacheLevel(2);
                this.a.a(campaignEx, str2, 1);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a);
        return arrayList;
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ List<Campaign> a(String str, int i) {
        String str2 = str;
        List<CampaignEx> a = this.a.a(str2, i, 2, this.b);
        if (a == null) {
            return null;
        }
        if (a(a, 2)) {
            this.a.a(str2, 2, this.b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a);
        return arrayList;
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ void a(String str, List<Campaign> list) {
        String str2 = str;
        List<Campaign> list2 = list;
        if (TextUtils.isEmpty(str2) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.a.a(str2, 1, this.b, false);
        this.a.a(str2, 2, this.b, false);
        for (int i = 0; i < list2.size(); i++) {
            CampaignEx campaignEx = (CampaignEx) list2.get(i);
            campaignEx.setCacheLevel(1);
            this.a.a(campaignEx, str2, 1);
        }
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ void a(String str, List<Campaign> list, String str2) {
        final String str3 = str;
        final List<Campaign> list2 = list;
        boolean z = !TextUtils.isEmpty(str2);
        if (TextUtils.isEmpty(str3) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.a.a(str3, 1, this.b, z);
        this.a.a(str3, 2, this.b, z);
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                for (int i = 0; i < list2.size(); i++) {
                    CampaignEx campaignEx = (CampaignEx) list2.get(i);
                    campaignEx.setCacheLevel(1);
                    a.this.a.a(campaignEx, str3, 1);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r10, int r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L66
            int r1 = r10.size()
            if (r1 <= 0) goto L66
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Object r10 = r10.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10
            long r3 = r10.getTimestamp()
            r5 = 1000(0x3e8, double:4.94E-321)
            r10 = 1
            if (r11 == r10) goto L42
            r7 = 2
            if (r11 == r7) goto L22
            r5 = 0
            goto L60
        L22:
            com.mbridge.msdk.c.h r11 = com.mbridge.msdk.c.h.a()
            com.mbridge.msdk.foundation.controller.c r7 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r7 = r7.k()
            com.mbridge.msdk.c.g r11 = r11.b(r7)
            if (r11 != 0) goto L3b
            com.mbridge.msdk.c.h.a()
            com.mbridge.msdk.c.g r11 = com.mbridge.msdk.c.i.a()
        L3b:
            long r7 = r11.ac()
        L3f:
            long r5 = r5 * r7
            goto L60
        L42:
            com.mbridge.msdk.c.h r11 = com.mbridge.msdk.c.h.a()
            com.mbridge.msdk.foundation.controller.c r7 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r7 = r7.k()
            com.mbridge.msdk.c.g r11 = r11.b(r7)
            if (r11 != 0) goto L5b
            com.mbridge.msdk.c.h.a()
            com.mbridge.msdk.c.g r11 = com.mbridge.msdk.c.i.a()
        L5b:
            long r7 = r11.ab()
            goto L3f
        L60:
            long r1 = r1 - r3
            int r11 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r11 <= 0) goto L66
            return r10
        L66:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.a.a.a(java.util.List, int):boolean");
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final void a(String str, Campaign campaign, String str2) {
        boolean z = !TextUtils.isEmpty(str2);
        if (campaign == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (this.a.a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType(), z)) {
                this.a.a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.b, z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
