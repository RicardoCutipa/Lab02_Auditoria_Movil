package com.bytedance.sdk.openadsdk.rHn.EW;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class oA {
    private static final Map<Integer, NP> EW = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public int NP = -1;

        public EW(int i) {
            this.EW = i;
        }
    }

    public static void EW(View view, UtC utC, EW ew) {
        if (view == null || utC == null || utC.HYR()) {
            return;
        }
        boolean lc = lc(utC);
        if (rHn.NP(utC) && ew != null) {
            ew.EW = -1;
        }
        EW(EW(view, utC, lc, ew));
    }

    public static void NP(Integer num) {
        EW.remove(num);
    }

    private static boolean lc(UtC utC) {
        if (utC == null) {
            return false;
        }
        String EW2 = WDI.EW(utC);
        if ((!"open_ad".equals(EW2) && !"fullscreen_interstitial_ad".equals(EW2) && !"rewarded_video".equals(EW2)) || rHn.NP(utC) || utC.Mw() == 5 || utC.Mw() == 33 || !UtC.oA(utC) || utC.kso() == null) {
            return false;
        }
        return true;
    }

    public static Integer NP(UtC utC) {
        return Integer.valueOf((utC.xU() + utC.QK()).hashCode());
    }

    private static NP EW(View view, UtC utC, boolean z, EW ew) {
        if (view == null || utC == null || utC.QK() == null) {
            return null;
        }
        Integer NP = NP(utC);
        Map<Integer, NP> map = EW;
        if (map.containsKey(NP)) {
            NP np = map.get(NP);
            if (np != null) {
                np.EW(view);
            }
            return np;
        }
        NP EW2 = NP.EW(z, NP, view, utC, ew);
        map.put(NP, EW2);
        return EW2;
    }

    private static void EW(NP np) {
        if (np == null) {
            return;
        }
        np.EW();
    }

    public static void EW(UtC utC, int i) {
        if (utC == null || utC.QK() == null) {
            return;
        }
        EW(EW.get(NP(utC)), i);
    }

    public static void EW(NP np, int i) {
        if (np == null) {
            return;
        }
        np.EW(i);
    }

    public static void EW(UtC utC) {
        if (utC == null || utC.QK() == null) {
            return;
        }
        Integer NP = NP(utC);
        Map<Integer, NP> map = EW;
        NP np = map.get(NP);
        if (np != null) {
            np.AJB();
        }
        NP(NP);
        if (map.size() <= 0) {
            oIF.EW();
        }
    }

    public static NP EW(Integer num) {
        return EW.get(num);
    }
}
