package com.bytedance.sdk.component.bTk.EW.NP.NP;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.EW.EW.bTk;
import com.bytedance.sdk.component.bTk.EW.EW.EW.oIF;
import com.bytedance.sdk.component.bTk.EW.dZO;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class EW {
    public static void EW() {
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            ContentResolver lc = lc();
            if (lc != null) {
                lc.getType(Uri.parse(Zd() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void NP() {
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            ContentResolver lc = lc();
            if (lc != null) {
                lc.getType(Uri.parse(Zd() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String Zd() {
        return oIF.NP + "/ad_log_event/";
    }

    private static ContentResolver lc() {
        try {
            if (dZO.oIF().bTk() != null) {
                return dZO.oIF().bTk().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        try {
            ContentResolver lc = lc();
            if (lc != null) {
                String EW = bTk.EW(ew.bTk());
                lc.getType(Uri.parse(Zd() + "adLogDispatch?event=" + EW));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void EW(String str, List<String> list, boolean z) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String str2 : list) {
                    sb.append(bTk.EW(str2));
                    sb.append(RequestTimeModel.DELIMITER);
                }
                String EW = bTk.EW(sb.toString());
                String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(EW) + "&replace=" + String.valueOf(z);
                ContentResolver lc = lc();
                if (lc == null) {
                    return;
                }
                lc.getType(Uri.parse(Zd() + "trackAdUrl" + str3));
            } catch (Throwable unused) {
            }
        }
    }

    public static void EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver lc = lc();
            if (lc != null) {
                lc.getType(Uri.parse(Zd() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
