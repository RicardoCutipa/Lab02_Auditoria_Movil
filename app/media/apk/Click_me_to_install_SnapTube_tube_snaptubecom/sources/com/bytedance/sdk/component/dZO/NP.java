package com.bytedance.sdk.component.dZO;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.ypP;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes.dex */
class NP implements Comparable, Runnable {
    private dZO EW;
    private EW NP;
    private Thread Zd = null;
    private long lc;

    public NP(dZO dzo, EW ew) {
        this.lc = 0L;
        this.EW = dzo;
        this.NP = ew;
        this.lc = SystemClock.uptimeMillis();
    }

    private void EW(String str, String str2, long j) {
        ypP.EW("DelegateRunnable", "pool is " + str + "  name is " + str2 + "is timeout,cost " + j);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof NP) {
            return this.EW.compareTo(((NP) obj).EW());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        dZO dzo;
        if ((obj instanceof NP) && (dzo = this.EW) != null && dzo.equals(((NP) obj).EW())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.EW.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        String str4;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.Zd = Thread.currentThread();
        dZO dzo = this.EW;
        if (dzo != null) {
            dzo.run();
        }
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        if (this.NP != null) {
            Zd.EW();
        }
        if (ypP.EW()) {
            EW ew = this.NP;
            if (ew != null) {
                ew.EW();
            }
            dZO dzo2 = this.EW;
            if (dzo2 != null) {
                dzo2.getName();
            }
            String EW = this.NP.EW();
            EW.hashCode();
            String str5 = "null";
            char c = 65535;
            switch (EW.hashCode()) {
                case 3107:
                    if (EW.equals("ad")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3366:
                    if (EW.equals("io")) {
                        c = 1;
                        break;
                    }
                    break;
                case 107332:
                    if (EW.equals("log")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3237136:
                    if (EW.equals("init")) {
                        c = 3;
                        break;
                    }
                    break;
                case 212371911:
                    if (EW.equals("computation")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 3:
                    if (uptimeMillis2 > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                        EW ew2 = this.NP;
                        if (ew2 == null) {
                            str = "null";
                        } else {
                            str = ew2.EW();
                        }
                        dZO dzo3 = this.EW;
                        if (dzo3 != null) {
                            str5 = dzo3.getName();
                        }
                        EW(str, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 1:
                    if (uptimeMillis2 > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                        EW ew3 = this.NP;
                        if (ew3 == null) {
                            str2 = "null";
                        } else {
                            str2 = ew3.EW();
                        }
                        dZO dzo4 = this.EW;
                        if (dzo4 != null) {
                            str5 = dzo4.getName();
                        }
                        EW(str2, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 2:
                    if (uptimeMillis2 > 3000) {
                        EW ew4 = this.NP;
                        if (ew4 == null) {
                            str3 = "null";
                        } else {
                            str3 = ew4.EW();
                        }
                        dZO dzo5 = this.EW;
                        if (dzo5 != null) {
                            str5 = dzo5.getName();
                        }
                        EW(str3, str5, uptimeMillis2);
                        return;
                    }
                    return;
                case 4:
                    if (uptimeMillis2 > 1000) {
                        EW ew5 = this.NP;
                        if (ew5 == null) {
                            str4 = "null";
                        } else {
                            str4 = ew5.EW();
                        }
                        dZO dzo6 = this.EW;
                        if (dzo6 != null) {
                            str5 = dzo6.getName();
                        }
                        EW(str4, str5, uptimeMillis2);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public dZO EW() {
        return this.EW;
    }
}
