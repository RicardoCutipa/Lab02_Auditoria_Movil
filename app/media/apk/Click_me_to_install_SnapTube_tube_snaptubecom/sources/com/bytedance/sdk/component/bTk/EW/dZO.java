package com.bytedance.sdk.component.bTk.EW;

import android.content.Context;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class dZO {
    private static volatile com.bytedance.sdk.component.bTk.EW.oA.EW AJB;
    private static dZO dms;
    private volatile Context EW;
    private long Jjt;
    private volatile com.bytedance.sdk.component.bTk.EW.Zd.NP.EW NP;
    private final AtomicBoolean Wd = new AtomicBoolean(false);
    private volatile com.bytedance.sdk.component.bTk.EW.NP.lc YB;
    private volatile com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Zd;
    private volatile com.bytedance.sdk.component.bTk.EW.Zd.NP.EW bTk;
    private volatile boolean dZO;
    private volatile com.bytedance.sdk.component.bTk.EW.Zd.NP.EW lc;
    private volatile com.bytedance.sdk.component.bTk.EW.Zd.NP.EW oA;
    private volatile com.bytedance.sdk.component.bTk.EW.EW.oA oIF;
    private volatile oA seu;
    private volatile Map<Integer, com.bytedance.sdk.component.bTk.EW.NP.lc> ypP;

    private dZO() {
    }

    public static com.bytedance.sdk.component.bTk.EW.oA.EW oA() {
        if (AJB == null) {
            synchronized (dZO.class) {
                try {
                    if (AJB == null) {
                        AJB = new com.bytedance.sdk.component.bTk.EW.oA.NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return AJB;
    }

    public static synchronized dZO oIF() {
        dZO dzo;
        synchronized (dZO.class) {
            try {
                if (dms == null) {
                    dms = new dZO();
                }
                dzo = dms;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dzo;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW AJB() {
        return this.bTk;
    }

    public boolean EW() {
        return this.Wd.get();
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Jjt() {
        return this.Zd;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Mw() {
        return this.oA;
    }

    public boolean NP() {
        return this.dZO;
    }

    public oA PS() {
        return this.seu;
    }

    public long UtC() {
        return this.Jjt * SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Wd() {
        return this.lc;
    }

    public void YB() {
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.lc();
    }

    public com.bytedance.sdk.component.bTk.EW.EW.oA Zd() {
        return this.oIF;
    }

    public Context bTk() {
        return this.EW;
    }

    public com.bytedance.sdk.component.bTk.EW.NP.lc dZO() {
        return this.YB;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW dms() {
        return this.NP;
    }

    public Map<Integer, com.bytedance.sdk.component.bTk.EW.NP.lc> lc() {
        return this.ypP;
    }

    public void seu() {
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.NP();
    }

    public void ypP() {
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.oA();
    }

    public void EW(boolean z) {
        this.Wd.set(z);
    }

    public void NP(boolean z) {
        this.dZO = z;
    }

    public void Zd(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
        this.Zd = ew;
    }

    public void lc(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
        this.lc = ew;
    }

    public void EW(Map<Integer, com.bytedance.sdk.component.bTk.EW.NP.lc> map) {
        this.ypP = map;
    }

    public void NP(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
        this.NP = ew;
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.EW.oA oAVar) {
        this.oIF = oAVar;
    }

    public void EW(Context context) {
        this.EW = context;
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.NP.lc lcVar) {
        this.YB = lcVar;
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
        this.bTk = ew;
    }

    public void oA(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
        this.oA = ew;
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        ew.EW(System.currentTimeMillis());
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.EW(ew, ew.Zd());
    }

    public void EW(String str, boolean z) {
        com.bytedance.sdk.component.bTk.EW.bTk.EW.EW().EW(str, z);
    }

    public void EW(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.bTk.EW.bTk.EW.EW().EW(str, list, z, map, i, str2);
    }

    public void EW(oA oAVar) {
        this.seu = oAVar;
    }

    public void EW(long j) {
        this.Jjt = j;
    }
}
