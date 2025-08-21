package com.bytedance.sdk.component.adexpress.dynamic.oA;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private int bTk;
    private String dZO;
    private double oA;
    private double oIF;
    private dms seu;
    public Map<String, lc> EW = new HashMap();
    public Map<String, lc> NP = new HashMap();
    public Map<String, lc> lc = new HashMap();
    private double Zd = Math.random();

    /* loaded from: classes.dex */
    public static class EW implements Cloneable {
        float EW;
        boolean NP;
        float lc;

        public Object clone() {
            try {
                return (EW) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.oA.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0112NP {
        float EW;
        int NP;
        double Zd;
        int lc;
        float oA;

        public static JSONObject EW(C0112NP c0112np) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, c0112np.EW);
                jSONObject.put("letterSpacing", c0112np.NP);
                jSONObject.put("lineHeight", c0112np.Zd);
                jSONObject.put("maxWidth", c0112np.oA);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, c0112np.lc);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* loaded from: classes.dex */
    public static class lc {
        float EW;
        float NP;

        public lc() {
        }

        public String toString() {
            return "UnitSize{width=" + this.EW + ", height=" + this.NP + '}';
        }

        public lc(float f, float f2) {
            this.EW = f;
            this.NP = f2;
        }
    }

    public NP(double d, int i, double d2, String str, dms dmsVar) {
        this.oA = d;
        this.bTk = i;
        this.oIF = d2;
        this.dZO = str;
        this.seu = dmsVar;
    }

    private lc bTk(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, float f, float f2) {
        new lc();
        com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = dzo.AJB().oA();
        dzo.AJB().lc();
        oA.FEW();
        float UtC = oA.UtC();
        int eZ = oA.eZ();
        double Zw = oA.Zw();
        int Jd = oA.Jd();
        boolean pi = oA.pi();
        boolean ltG = oA.ltG();
        int ktR = oA.ktR();
        C0112NP c0112np = new C0112NP();
        c0112np.EW = UtC;
        c0112np.NP = eZ;
        c0112np.lc = Jd;
        c0112np.Zd = Zw;
        c0112np.oA = f;
        return EW(dzo.AJB().lc(), c0112np, pi, ltG, ktR, dzo);
    }

    private lc oA(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, float f, float f2) {
        String str = dzo.lc() + "_" + f + "_" + f2;
        if (this.lc.containsKey(str)) {
            return this.lc.get(str);
        }
        lc bTk = bTk(dzo, f, f2);
        this.lc.put(str, bTk);
        return bTk;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.oA.NP.lc EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO r13, float r14, float r15) {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.dynamic.Zd.oA r0 = r13.AJB()
            java.lang.String r0 = r0.lc()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.Zd.oA r0 = r13.AJB()
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk r0 = r0.oA()
            java.lang.String r0 = r0.gJT()
            if (r0 != 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = new com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc
            r13.<init>(r1, r1)
            return r13
        L23:
            com.bytedance.sdk.component.adexpress.dynamic.Zd.oA r0 = r13.AJB()
            java.lang.String r0 = r0.NP()
            java.lang.String r2 = "creative-playable-bait"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L39
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = new com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc
            r13.<init>(r1, r1)
            return r13
        L39:
            float r0 = r13.dZO()
            float r1 = r13.seu()
            com.bytedance.sdk.component.adexpress.dynamic.Zd.oA r2 = r13.AJB()
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk r2 = r2.oA()
            java.lang.String r3 = r2.MsH()
            java.lang.String r2 = r2.PVN()
            int r4 = r13.dms()
            float r4 = (float) r4
            int r5 = r13.Wd()
            float r5 = (float) r5
            float r6 = r13.Jjt()
            float r7 = r13.Mw()
            java.lang.String r8 = "fixed"
            boolean r9 = android.text.TextUtils.equals(r3, r8)
            java.lang.String r10 = "flex"
            java.lang.String r11 = "auto"
            if (r9 == 0) goto L86
            float r14 = java.lang.Math.min(r0, r14)
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = r12.NP(r13, r0, r1)
            float r13 = r13.NP
        L83:
            float r1 = r13 + r7
            goto Lb7
        L86:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L9f
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = r12.NP(r13, r14, r0)
            float r14 = r13.EW
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r13 = r13.NP
            goto L83
        L9f:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto Lb6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = r12.NP(r13, r0, r1)
            float r13 = r13.NP
            goto L83
        Lb6:
            r14 = r0
        Lb7:
            java.lang.String r13 = "scale"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto Lda
            float r13 = r14 - r4
            float r13 = r13 / r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r13 = r13 + r5
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto Ld8
            float r13 = r15 - r5
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r14 = r13 + r4
            goto Lee
        Ld8:
            r15 = r13
            goto Lee
        Lda:
            boolean r13 = android.text.TextUtils.equals(r2, r8)
            if (r13 == 0) goto Le6
            float r1 = r1 + r5
            float r15 = java.lang.Math.min(r1, r15)
            goto Lee
        Le6:
            boolean r13 = android.text.TextUtils.equals(r2, r10)
            if (r13 == 0) goto Led
            goto Lee
        Led:
            r15 = r1
        Lee:
            com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc r13 = new com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc
            r13.<init>()
            r13.EW = r14
            r13.NP = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.oA.NP.EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO, float, float):com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc");
    }

    public lc NP(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, float f, float f2) {
        lc lcVar = new lc();
        if (dzo.AJB().oA() == null) {
            return lcVar;
        }
        lc oA = oA(dzo, f, f2);
        float f3 = oA.EW;
        float f4 = oA.NP;
        lcVar.EW = Math.min(f3, f);
        lcVar.NP = Math.min(f4, f2);
        return lcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.oA.NP.lc Zd(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.oA.NP.Zd(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO, float, float):com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc");
    }

    public lc lc(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, float f, float f2) {
        if (dzo == null) {
            return null;
        }
        lc EW2 = EW(dzo);
        if (EW2 == null || (EW2.EW == 0.0f && EW2.NP == 0.0f)) {
            lc Zd = Zd(dzo, f, f2);
            EW(dzo, Zd);
            return Zd;
        }
        return EW2;
    }

    private lc lc(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list, float f, float f2) {
        float f3;
        Zd(list);
        lc lcVar = new lc();
        ArrayList<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> arrayList = new ArrayList();
        ArrayList<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo : list) {
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = dzo.AJB().oA();
            if (oA.ob() == 1 || oA.ob() == 2) {
                arrayList.add(dzo);
            }
            if (oA.ob() != 1 && oA.ob() != 2) {
                arrayList2.add(dzo);
            }
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : arrayList) {
            lc(dzo2, f, f2);
        }
        if (arrayList2.size() <= 0) {
            return lcVar;
        }
        ArrayList arrayList3 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo3 : arrayList2) {
            arrayList3.add(Float.valueOf(lc(dzo3, f, f2).EW));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo4 = arrayList2.get(i);
            String MsH = dzo4.AJB().oA().MsH();
            float dZO = dzo4.dZO();
            boolean equals = TextUtils.equals(MsH, "flex");
            if (TextUtils.equals(MsH, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>> PS = dzo4.PS();
                if (PS != null && PS.size() > 0) {
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list2 : PS) {
                        if (NP(list2)) {
                            equals = true;
                            break;
                        }
                    }
                }
                equals = false;
            }
            EW ew = new EW();
            if (!equals) {
                dZO = ((Float) arrayList3.get(i)).floatValue();
            }
            ew.EW = dZO;
            ew.NP = !equals;
            if (equals) {
                f3 = ((Float) arrayList3.get(i)).floatValue();
            }
            ew.lc = f3;
            arrayList4.add(ew);
            i++;
        }
        EW(arrayList4, f, arrayList2);
        List<EW> EW2 = AJB.EW(f, arrayList4);
        float f4 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f4 += EW2.get(i2).EW;
            if (((Float) arrayList3.get(i2)).floatValue() != EW2.get(i2).EW) {
                Zd(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> it2 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            i3++;
            if (!NP(it2.next())) {
                z = false;
                break;
            } else if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        f3 = z ? f2 : 0.0f;
        ArrayList<lc> arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo5 = arrayList2.get(i4);
            lc lc2 = lc(dzo5, EW2.get(i4).EW, f2);
            if (!NP(dzo5)) {
                f3 = Math.max(f3, lc2.NP);
            }
            arrayList5.add(lc2);
        }
        ArrayList arrayList6 = new ArrayList();
        for (lc lcVar2 : arrayList5) {
            arrayList6.add(Float.valueOf(lcVar2.NP));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo6 = arrayList2.get(i5);
                if (NP(dzo6) && ((Float) arrayList6.get(i5)).floatValue() != f3) {
                    Zd(dzo6);
                    lc(dzo6, EW2.get(i5).EW, f3);
                }
            }
        }
        lcVar.EW = f4;
        lcVar.NP = f3;
        return lcVar;
    }

    private boolean NP(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>> PS;
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo : list) {
            if (TextUtils.equals(dzo.AJB().oA().MsH(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : list) {
                if (TextUtils.equals(dzo2.AJB().oA().MsH(), "auto") && (PS = dzo2.PS()) != null) {
                    int i = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list2 : PS) {
                        i++;
                        if (!NP(list2)) {
                            break;
                        } else if (i == list2.size()) {
                            z = true;
                        }
                    }
                    continue;
                }
            }
            return z;
        }
    }

    private String oA(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        return dzo.lc();
    }

    private lc NP(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list, float f, float f2) {
        lc EW2 = EW(list);
        if (EW2 == null || (EW2.EW == 0.0f && EW2.NP == 0.0f)) {
            lc lc2 = lc(list, f, f2);
            EW(list, lc2);
            return lc2;
        }
        return EW2;
    }

    private boolean NP(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        if (dzo == null) {
            return false;
        }
        if (TextUtils.equals(dzo.AJB().oA().PVN(), "flex")) {
            return true;
        }
        return lc(dzo);
    }

    private lc EW(String str, C0112NP c0112np, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        return YB.EW(str, dzo.AJB().NP(), C0112NP.EW(c0112np).toString(), z, z2, i, dzo, this.oA, this.bTk, this.oIF, this.dZO, this.seu);
    }

    private void EW(List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        boolean z = false;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list2 : list) {
            if (EW(list2, false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list3 : list) {
            EW ew = new EW();
            boolean EW2 = EW(list3, !z);
            ew.EW = EW2 ? 1.0f : NP(list3, f, f2).NP;
            ew.NP = !EW2;
            arrayList.add(ew);
        }
        List<EW> EW3 = AJB.EW(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((EW) arrayList.get(i)).EW != EW3.get(i).EW) {
                List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list4 = list.get(i);
                lc(list4);
                NP(list4, f, EW3.get(i).EW);
            }
        }
    }

    private void Zd(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        this.EW.remove(oA(dzo));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>> PS = dzo.PS();
        if (PS == null || PS.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list : PS) {
            lc(list);
        }
    }

    private String Zd(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String lc2 = list.get(i).lc();
            if (i < list.size() - 1) {
                sb.append(lc2);
                sb.append("-");
            } else {
                sb.append(lc2);
            }
        }
        return sb.toString();
    }

    private boolean EW(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list, boolean z) {
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo : list) {
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = dzo.AJB().oA();
            String PVN = oA.PVN();
            if (TextUtils.equals(PVN, "flex") || (z && ((TextUtils.equals(oA.MsH(), "flex") && TextUtils.equals(oA.PVN(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.Zd.oA.EW.get(dzo.AJB().NP()).intValue() == 7) || TextUtils.equals(PVN, "flex")))) {
                return true;
            }
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : list) {
            if (lc(dzo2)) {
                return true;
            }
        }
        return false;
    }

    private boolean lc(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>> PS;
        if (!dzo.UtC() && TextUtils.equals(dzo.AJB().oA().PVN(), "auto") && (PS = dzo.PS()) != null && PS.size() > 0) {
            if (PS.size() == 1) {
                for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : PS.get(0)) {
                    if (!NP(dzo2)) {
                        return false;
                    }
                }
                return true;
            }
            for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list : PS) {
                if (EW(list, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void EW(List<EW> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list2) {
        float f2 = 0.0f;
        for (EW ew : list) {
            if (ew.NP) {
                f2 += ew.EW;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).NP && list2.get(i2).Ps()) {
                    i++;
                }
            }
            if (i > 0) {
                float ceil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    EW ew2 = list.get(i3);
                    if (ew2.NP && list2.get(i3).Ps()) {
                        ew2.EW -= ceil;
                    }
                }
            }
        }
    }

    private void lc(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.NP.remove(Zd(list));
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo : list) {
            Zd(dzo);
        }
    }

    public void EW() {
        this.lc.clear();
        this.EW.clear();
        this.NP.clear();
    }

    public lc EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        return this.EW.get(oA(dzo));
    }

    public lc EW(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list) {
        return this.NP.get(Zd(list));
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, lc lcVar) {
        this.EW.put(oA(dzo), lcVar);
    }

    private void EW(List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> list, lc lcVar) {
        this.NP.put(Zd(list), lcVar);
    }
}
