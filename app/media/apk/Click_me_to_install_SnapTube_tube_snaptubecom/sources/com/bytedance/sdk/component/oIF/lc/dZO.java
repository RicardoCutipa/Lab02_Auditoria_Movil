package com.bytedance.sdk.component.oIF.lc;

import android.content.Context;
import java.util.HashMap;
/* loaded from: classes.dex */
public class dZO {
    private static volatile dZO EW;
    private static HashMap<Integer, bTk> NP;
    private static HashMap<Integer, EW> lc;

    private dZO() {
        NP = new HashMap<>();
        lc = new HashMap<>();
    }

    public static synchronized dZO EW() {
        dZO dzo;
        synchronized (dZO.class) {
            try {
                if (EW == null) {
                    synchronized (dZO.class) {
                        if (EW == null) {
                            EW = new dZO();
                        }
                    }
                }
                dzo = EW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dzo;
    }

    public bTk EW(int i) {
        bTk btk = NP.get(Integer.valueOf(i));
        if (btk == null) {
            bTk btk2 = new bTk(i);
            NP.put(Integer.valueOf(i), btk2);
            return btk2;
        }
        return btk;
    }

    public EW EW(int i, Context context) {
        EW ew = lc.get(Integer.valueOf(i));
        if (ew == null) {
            EW ew2 = new EW(context, i);
            lc.put(Integer.valueOf(i), ew2);
            return ew2;
        }
        return ew;
    }
}
