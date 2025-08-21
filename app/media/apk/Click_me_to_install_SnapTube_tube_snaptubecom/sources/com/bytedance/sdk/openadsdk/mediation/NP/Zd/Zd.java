package com.bytedance.sdk.openadsdk.mediation.NP.Zd;

import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd {
    private Map<String, String> dZO;
    public final String EW = PAGUserInfoForSegment.TAG;
    private String NP = "";
    private String lc = "";
    private String Zd = "";
    private int oA = 0;
    private String bTk = "";
    private String oIF = "";

    public void EW(Map<String, String> map) {
        this.dZO = map;
    }

    public String NP() {
        return this.NP;
    }

    public String Zd() {
        return this.Zd;
    }

    public String bTk() {
        return this.bTk;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
        if (r7 == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto Lba
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L13
            goto Lba
        L13:
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd r7 = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd) r7
            int r2 = r6.oA()
            int r3 = r7.oA()
            if (r2 != r3) goto L67
            java.lang.String r2 = r6.oIF()
            java.lang.String r3 = r7.oIF()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.NP()
            java.lang.String r3 = r7.NP()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.lc()
            java.lang.String r3 = r7.lc()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.Zd()
            java.lang.String r3 = r7.Zd()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.bTk()
            java.lang.String r3 = r7.bTk()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            r2 = 1
            goto L68
        L67:
            r2 = 0
        L68:
            java.util.Map r7 = r7.EW()
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.dZO
            if (r3 == 0) goto Laf
            if (r7 == 0) goto Laf
            int r3 = r3.size()
            int r4 = r7.size()
            if (r3 != r4) goto Lb4
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.dZO
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L86:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L86
            java.util.Map<java.lang.String, java.lang.String> r5 = r6.dZO
            java.lang.Object r5 = r5.get(r4)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r4 = r7.get(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = android.text.TextUtils.equals(r5, r4)
            if (r4 == 0) goto Lb4
            goto L86
        Lad:
            r7 = 1
            goto Lb5
        Laf:
            if (r3 != 0) goto Lb4
            if (r7 != 0) goto Lb4
            goto Lad
        Lb4:
            r7 = 0
        Lb5:
            if (r2 == 0) goto Lba
            if (r7 == 0) goto Lba
            return r0
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd.equals(java.lang.Object):boolean");
    }

    public String lc() {
        return this.lc;
    }

    public int oA() {
        return this.oA;
    }

    public String oIF() {
        return this.oIF;
    }

    public Map<String, String> EW() {
        return this.dZO;
    }

    public void NP(String str) {
        this.lc = str;
    }

    public void Zd(String str) {
        this.bTk = str;
    }

    public void lc(String str) {
        this.Zd = str;
    }

    public void oA(String str) {
        this.oIF = str;
    }

    public void EW(String str) {
        this.NP = str;
    }

    public void EW(int i) {
        this.oA = i;
    }
}
