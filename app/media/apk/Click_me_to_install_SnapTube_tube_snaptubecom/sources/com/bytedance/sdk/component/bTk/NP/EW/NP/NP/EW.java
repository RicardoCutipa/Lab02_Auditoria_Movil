package com.bytedance.sdk.component.bTk.NP.EW.NP.NP;

import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.sdk.component.bTk.NP.EW.EW.EW.bTk;
import com.bytedance.sdk.component.bTk.NP.EW.EW.EW.oIF;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.bytedance.sdk.component.bTk.NP.EW.lc.lc;
/* loaded from: classes.dex */
public class EW {
    public static void EW() {
        lc.EW("start()");
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            ContentResolver NP = NP();
            if (NP != null) {
                NP.getType(Uri.parse(lc() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    private static ContentResolver NP() {
        try {
            if (dZO.oIF().bTk() != null) {
                return dZO.oIF().bTk().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String lc() {
        return oIF.NP + "/ad_log_event/";
    }

    public static void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        try {
            ContentResolver NP = NP();
            if (NP != null) {
                String EW = bTk.EW(ew.bTk());
                NP.getType(Uri.parse(lc() + "adLogDispatch?event=" + EW));
                lc.EW("dispatch event getType end ");
            }
        } catch (Throwable th) {
            lc.Zd("dispatch event Throwable:" + th.toString());
        }
    }
}
