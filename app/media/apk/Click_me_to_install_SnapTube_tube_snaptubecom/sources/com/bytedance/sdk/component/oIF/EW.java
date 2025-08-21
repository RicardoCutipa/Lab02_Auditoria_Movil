package com.bytedance.sdk.component.oIF;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dZO;
import com.bytedance.sdk.component.oIF.NP.Zd;
import com.bytedance.sdk.component.oIF.Zd.lc;
import com.bytedance.sdk.component.oIF.lc.oIF;
import com.bytedance.sdk.component.utils.PS;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes.dex */
public class EW {
    private YB EW;
    private oIF NP;
    private int lc;

    /* renamed from: com.bytedance.sdk.component.oIF.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0122EW {
        private Set<String> bTk;
        private Bundle oIF;
        boolean Zd = true;
        final List<dZO> oA = new ArrayList();
        int EW = 10000;
        int NP = 10000;
        int lc = 10000;

        public C0122EW lc(long j, TimeUnit timeUnit) {
            this.lc = EW(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit);
            return this;
        }

        public C0122EW EW(long j, TimeUnit timeUnit) {
            this.EW = EW(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit);
            return this;
        }

        public C0122EW NP(long j, TimeUnit timeUnit) {
            this.NP = EW(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit);
            return this;
        }

        public C0122EW EW(boolean z) {
            this.Zd = z;
            return this;
        }

        private static int EW(String str, long j, TimeUnit timeUnit) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException(str + " < 0");
            } else if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                } else if (millis != 0 || i <= 0) {
                    return (int) millis;
                } else {
                    throw new IllegalArgumentException(str + " too small.");
                }
            } else {
                throw new NullPointerException("unit == null");
            }
        }

        public EW EW() {
            return new EW(this);
        }
    }

    public void EW(Context context, boolean z, com.bytedance.sdk.component.oIF.lc.NP np) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (np != null) {
            int EW = np.EW();
            this.lc = EW;
            oIF oif = this.NP;
            if (oif != null) {
                oif.EW(EW);
            }
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc).EW(z);
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc).EW(np);
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc).EW(context, PS.EW(context));
            return;
        }
        throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
    }

    public Zd NP() {
        return new Zd(this.EW);
    }

    public com.bytedance.sdk.component.oIF.NP.EW Zd() {
        return new com.bytedance.sdk.component.oIF.NP.EW(this.EW);
    }

    public com.bytedance.sdk.component.oIF.NP.NP lc() {
        return new com.bytedance.sdk.component.oIF.NP.NP(this.EW);
    }

    public YB oA() {
        return this.EW;
    }

    private EW(C0122EW c0122ew) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        YB.EW NP = new YB.EW().EW(c0122ew.EW, timeUnit).lc(c0122ew.lc, timeUnit).NP(c0122ew.NP, timeUnit);
        if (c0122ew.Zd) {
            oIF oif = new oIF();
            this.NP = oif;
            NP.EW(oif);
        }
        List<dZO> list = c0122ew.oA;
        if (list != null && list.size() > 0) {
            for (dZO dzo : c0122ew.oA) {
                NP.EW(dzo);
            }
        }
        if (c0122ew.oIF != null) {
            Bundle unused = c0122ew.oIF;
        }
        Set unused2 = c0122ew.bTk;
        this.EW = NP.EW();
    }

    public void EW(Context context, boolean z) {
        com.bytedance.sdk.component.oIF.lc.EW.NP(true);
        if (EW(context) || (!PS.EW(context) && z)) {
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc, context).Zd();
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc, context).EW();
        }
        if (PS.EW(context)) {
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc, context).Zd();
            com.bytedance.sdk.component.oIF.lc.dZO.EW().EW(this.lc, context).EW();
        }
    }

    public static void EW() {
        lc.EW(lc.EW.DEBUG);
    }

    private static boolean EW(Context context) {
        String NP = PS.NP(context);
        if (NP != null) {
            return NP.endsWith(":push") || NP.endsWith(":pushservice");
        }
        return false;
    }
}
