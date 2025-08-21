package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Wd;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class YB {
    private static volatile YB EW;
    private final Map<String, ArrayList<Wd>> lc = new ConcurrentHashMap();
    private final com.bytedance.sdk.openadsdk.mediation.oA.lc.EW NP = com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().oA();

    private YB() {
    }

    public static YB EW() {
        if (EW == null) {
            synchronized (YB.class) {
                try {
                    if (EW == null) {
                        EW = new YB();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public double EW(String str, int i, int i2) {
        int size;
        double d;
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        ArrayList<Wd> EW2 = EW(str, i);
        if (EW2.size() < i2) {
            return -1.0d;
        }
        synchronized (EW2) {
            size = EW2.size();
            Iterator<Wd> it2 = EW2.iterator();
            d = 0.0d;
            while (it2.hasNext()) {
                try {
                    d += Double.parseDouble(it2.next().NP());
                } catch (Throwable unused) {
                    size--;
                }
            }
        }
        if (size > 0) {
            return d / size;
        }
        return -1.0d;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, String str, int i) {
        Wd wd = new Wd(str, String.valueOf(lcVar.MsH()), lcVar.du(), lcVar.rkJ(), System.currentTimeMillis());
        ArrayList<Wd> EW2 = EW(str, i);
        synchronized (EW2) {
            EW2.add(wd);
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis() - (i * SignalManager.TWENTY_FOUR_HOURS_MILLIS);
            Iterator<Wd> it2 = EW2.iterator();
            while (it2.hasNext()) {
                Wd next = it2.next();
                if (next.oA() >= currentTimeMillis2 && next.oA() <= currentTimeMillis) {
                }
                it2.remove();
            }
        }
        this.NP.EW(wd);
    }

    private ArrayList<Wd> EW(String str, int i) {
        ArrayList<Wd> arrayList = this.lc.get(str);
        if (arrayList == null) {
            synchronized (this.lc) {
                if (arrayList == null) {
                    try {
                        List<Wd> EW2 = this.NP.EW(str, i);
                        if (EW2 != null) {
                            arrayList = new ArrayList<>(EW2);
                        } else {
                            arrayList = new ArrayList<>();
                        }
                        this.lc.put(str, arrayList);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return arrayList;
    }
}
