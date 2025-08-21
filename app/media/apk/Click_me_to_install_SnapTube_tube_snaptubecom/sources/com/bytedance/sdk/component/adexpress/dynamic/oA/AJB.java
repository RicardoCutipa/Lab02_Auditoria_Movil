package com.bytedance.sdk.component.adexpress.dynamic.oA;

import com.bytedance.sdk.component.adexpress.dynamic.oA.NP;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class AJB {
    public static float EW(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<NP.EW> EW(float f, List<NP.EW> list) {
        ArrayList<NP.EW> arrayList = new ArrayList();
        for (NP.EW ew : list) {
            arrayList.add((NP.EW) ew.clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (NP.EW ew2 : arrayList) {
            if (ew2.NP) {
                i = (int) (i + ew2.EW);
            } else {
                i2 = (int) (i2 + ew2.EW);
                z = false;
            }
        }
        if (!z || f <= i) {
            float f2 = i;
            int i3 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
            float f3 = i3 < 0 ? f / f2 : 1.0f;
            int i4 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
            float f4 = i4 > 0 ? (f - f2) / i2 : 0.0f;
            if (f4 > 1.0f) {
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                for (NP.EW ew3 : arrayList) {
                    if (!ew3.NP) {
                        float f5 = ew3.lc;
                        if (f5 != 0.0f && ew3.EW * f4 > f5) {
                            ew3.EW = f5;
                            ew3.NP = true;
                            z2 = true;
                        }
                    }
                    arrayList2.add(ew3);
                }
                if (z2) {
                    return EW(f, arrayList2);
                }
            }
            int i5 = 0;
            for (NP.EW ew4 : arrayList) {
                if (ew4.NP) {
                    ew4.EW = EW(ew4.EW * f3);
                } else {
                    ew4.EW = EW(ew4.EW * f4);
                }
                i5 = (int) (i5 + ew4.EW);
            }
            float f6 = i5;
            if (f6 < f) {
                float f7 = f - f6;
                for (int i6 = 0; i6 < arrayList.size() && f7 > 0.0f; i6 = (i6 + 1) % arrayList.size()) {
                    NP.EW ew5 = (NP.EW) arrayList.get(i6);
                    if ((i3 < 0 && ew5.NP) || (i4 > 0 && !ew5.NP)) {
                        ew5.EW += 0.0625f;
                        f7 -= 0.0625f;
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }
}
