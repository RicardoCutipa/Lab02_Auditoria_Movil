package com.bytedance.sdk.openadsdk.mediation.Zd.NP;

import com.bytedance.sdk.openadsdk.mediation.YB.XiW;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class lc {
    public static Map<Integer, List<Jjt>> EW(List<Jjt> list) {
        int i;
        List list2;
        if (list != null && list.size() != 0) {
            XiW.EW(list);
            HashMap hashMap = new HashMap();
            int i2 = -1000;
            for (int i3 = 0; i3 < list.size(); i3++) {
                Jjt jjt = list.get(i3);
                if (jjt != null) {
                    if (jjt.Ps() != i2) {
                        list2 = new ArrayList();
                        i = jjt.Ps();
                    } else {
                        i = i2;
                        list2 = (List) hashMap.get(Integer.valueOf(i2));
                    }
                    if (list2 != null) {
                        list2.add(jjt);
                        hashMap.put(Integer.valueOf(i), list2);
                    }
                    i2 = i;
                }
            }
            return hashMap;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
    public static Map<Integer, List<Jjt>> NP(List<Jjt> list) {
        ArrayList arrayList;
        int rHn;
        if (list != null && list.size() != 0) {
            XiW.EW(list);
            HashMap hashMap = new HashMap();
            int i = -1000;
            for (int i2 = 0; i2 < list.size(); i2++) {
                Jjt jjt = list.get(i2);
                if (jjt != null) {
                    if (jjt.PS() != 100 && jjt.PS() != 0) {
                        if (jjt.Ps() != i) {
                            arrayList = new ArrayList();
                            rHn = jjt.Ps();
                        } else {
                            rHn = i;
                            arrayList = (List) hashMap.get(Integer.valueOf(i));
                        }
                    } else {
                        arrayList = new ArrayList();
                        rHn = jjt.rHn();
                    }
                    if (arrayList != null) {
                        arrayList.add(jjt);
                        hashMap.put(Integer.valueOf(rHn), arrayList);
                    }
                    i = rHn;
                }
            }
            return hashMap;
        }
        return null;
    }
}
