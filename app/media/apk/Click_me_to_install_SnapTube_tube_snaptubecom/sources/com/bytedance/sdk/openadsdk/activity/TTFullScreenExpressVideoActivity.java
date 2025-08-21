package com.bytedance.sdk.openadsdk.activity;
/* loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean EW(long r10, boolean r12) {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.view.dZO r0 = r0.XiW
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.view.NP r0 = r0.EW()
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.view.dZO r0 = r0.XiW
            com.bytedance.sdk.openadsdk.component.reward.view.NP r0 = r0.EW()
            com.bytedance.sdk.openadsdk.Zd.oIF r0 = r0.getAdShowTime()
            goto L1e
        L19:
            com.bytedance.sdk.openadsdk.Zd.oIF r0 = new com.bytedance.sdk.openadsdk.Zd.oIF
            r0.<init>()
        L1e:
            com.bytedance.sdk.openadsdk.component.reward.NP.NP r1 = r9.lc
            if (r1 == 0) goto L38
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.NP.dZO
            if (r2 == 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r2 = r9.NP
            boolean r3 = r2.Zw
            if (r3 != 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r2 = r2.rHn
            com.bytedance.sdk.openadsdk.component.reward.NP.dZO r1 = (com.bytedance.sdk.openadsdk.component.reward.NP.dZO) r1
            android.widget.FrameLayout r1 = r1.KW()
            r2.EW(r1, r0)
            goto L45
        L38:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r2 = r1.rHn
            com.bytedance.sdk.openadsdk.component.reward.view.dZO r1 = r1.XiW
            android.widget.FrameLayout r1 = r1.NP()
            r2.EW(r1, r0)
        L45:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.view.dZO r0 = r0.XiW
            if (r0 == 0) goto L82
            int r0 = r0.seu()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "dynamic_show_type"
            r7.put(r1, r0)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.view.dZO r0 = r0.XiW
            r1 = 0
            org.json.JSONObject r0 = r0.EW(r1)
            if (r0 == 0) goto L82
            java.util.Iterator r1 = r0.keys()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L82
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)     // Catch: org.json.JSONException -> L80
            r7.put(r2, r3)     // Catch: org.json.JSONException -> L80
            goto L6c
        L80:
            goto L6c
        L82:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r0 = r0.rHn
            com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1 r1 = new com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1
            r1.<init>()
            r0.EW(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r3 = r0.rHn
            com.bytedance.sdk.openadsdk.component.reward.NP.NP r8 = r9.lc
            r4 = r10
            r6 = r12
            boolean r10 = r3.EW(r4, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.EW(long, boolean):boolean");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean UtC() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void lc() {
    }
}
