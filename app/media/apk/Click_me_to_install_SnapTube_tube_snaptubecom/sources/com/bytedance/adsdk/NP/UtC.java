package com.bytedance.adsdk.NP;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class UtC {
    private boolean EW = false;
    private final Set<Object> NP = new EW();
    private final Map<String, com.bytedance.adsdk.NP.bTk.Zd> lc = new HashMap();
    private final Comparator<Pair<String, Float>> Zd = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.NP.UtC.1
        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = ((Float) pair.second).floatValue();
            float floatValue2 = ((Float) pair2.second).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            if (floatValue > floatValue2) {
                return -1;
            }
            return 0;
        }
    };

    public void EW(boolean z) {
        this.EW = z;
    }

    public void EW(String str, float f) {
        if (this.EW) {
            com.bytedance.adsdk.NP.bTk.Zd zd = this.lc.get(str);
            if (zd == null) {
                zd = new com.bytedance.adsdk.NP.bTk.Zd();
                this.lc.put(str, zd);
            }
            zd.EW(f);
            if (str.equals("__container")) {
                Iterator<Object> it2 = this.NP.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }
}
