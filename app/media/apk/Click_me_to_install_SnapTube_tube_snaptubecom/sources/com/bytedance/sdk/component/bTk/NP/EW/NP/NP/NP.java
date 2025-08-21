package com.bytedance.sdk.component.bTk.NP.EW.NP.NP;

import android.content.Context;
import android.net.Uri;
import com.bytedance.sdk.component.bTk.NP.EW.EW.EW.oIF;
import com.bytedance.sdk.component.bTk.NP.EW.bTk;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.bytedance.sdk.component.bTk.NP.EW.lc.lc;
/* loaded from: classes.dex */
public class NP {
    public static bTk EW;

    public static bTk EW(Context context) {
        try {
            lc.EW("getResolver");
            if (EW == null) {
                EW = dZO.oIF().Mw().dZO();
            }
        } catch (Exception unused) {
        }
        return EW;
    }

    private static String NP() {
        return oIF.NP + "/ad_log_event/";
    }

    public static void EW() {
        lc.EW("EventProviderImpl#start");
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            if (EW(dZO.oIF().bTk()) != null) {
                Uri.parse(NP() + "adLogStart");
                lc.EW("EventProviderImpl#gettype");
            }
        } catch (Throwable unused) {
        }
    }

    public static void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        try {
            lc.EW("dispatch event getResolver before");
            bTk EW2 = EW(dZO.oIF().bTk());
            lc.EW("dispatch event getResolver end");
            if (EW2 != null) {
                String EW3 = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.bTk.EW(ew.bTk());
                Uri.parse(NP() + "adLogDispatch?event=" + EW3);
                lc.EW("dispatch event getType:");
                lc.EW("dispatch event getType end ");
            }
        } catch (Throwable th) {
            lc.Zd("dispatch event Throwable:" + th.toString());
        }
    }
}
