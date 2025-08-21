package com.bytedance.sdk.component.bTk.NP.EW;

import android.content.Context;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class dZO {
    private static volatile com.bytedance.sdk.component.bTk.NP.EW.oA.EW AJB;
    private static dZO dms;
    private volatile Context EW;
    private long Jjt;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW NP;
    private final AtomicBoolean Wd = new AtomicBoolean(false);
    private volatile com.bytedance.sdk.component.bTk.NP.EW.NP.lc YB;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Zd;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW bTk;
    private volatile boolean dZO;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW lc;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW oA;
    private volatile com.bytedance.sdk.component.bTk.NP.EW.EW.oA oIF;
    private volatile oA seu;
    private volatile Map<Integer, com.bytedance.sdk.component.bTk.NP.EW.NP.lc> ypP;

    private dZO() {
    }

    public static com.bytedance.sdk.component.bTk.NP.EW.oA.EW oA() {
        if (AJB == null) {
            synchronized (dZO.class) {
                try {
                    if (AJB == null) {
                        AJB = new com.bytedance.sdk.component.bTk.NP.EW.oA.NP();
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

    public com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW AJB() {
        return this.bTk;
    }

    public boolean EW() {
        return this.Wd.get();
    }

    public com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Jjt() {
        return this.oA;
    }

    public oA Mw() {
        return this.seu;
    }

    public boolean NP() {
        return this.dZO;
    }

    public long PS() {
        return this.Jjt * SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Wd() {
        return this.Zd;
    }

    public void YB() {
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.oA();
    }

    public com.bytedance.sdk.component.bTk.NP.EW.EW.oA Zd() {
        return this.oIF;
    }

    public Context bTk() {
        return this.EW;
    }

    public com.bytedance.sdk.component.bTk.NP.EW.NP.lc dZO() {
        return this.YB;
    }

    public com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms() {
        return this.lc;
    }

    public Map<Integer, com.bytedance.sdk.component.bTk.NP.EW.NP.lc> lc() {
        return this.ypP;
    }

    public void seu() {
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.NP();
    }

    public com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ypP() {
        return this.NP;
    }

    public void EW(boolean z) {
        this.Wd.set(z);
    }

    public void NP(boolean z) {
        this.dZO = z;
    }

    public void Zd(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        this.Zd = ew;
    }

    public void lc(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        this.lc = ew;
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.EW.oA oAVar) {
        this.oIF = oAVar;
    }

    public void NP(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        this.NP = ew;
    }

    public void EW(Context context) {
        this.EW = context;
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.NP.lc lcVar) {
        this.YB = lcVar;
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        this.bTk = ew;
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        ew.EW(System.currentTimeMillis());
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.EW(ew, ew.Zd());
    }

    public void oA(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        this.oA = ew;
    }

    public void EW(oA oAVar) {
        this.seu = oAVar;
    }

    public void EW(long j) {
        this.Jjt = j;
    }
}
