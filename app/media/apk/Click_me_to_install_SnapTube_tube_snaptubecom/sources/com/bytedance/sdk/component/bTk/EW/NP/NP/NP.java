package com.bytedance.sdk.component.bTk.EW.NP.NP;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.EW.EW.oIF;
import com.bytedance.sdk.component.bTk.EW.bTk;
import com.bytedance.sdk.component.bTk.EW.dZO;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class NP {
    public static bTk EW;

    public static void NP() {
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            bTk EW2 = EW(dZO.oIF().bTk());
            if (EW2 != null) {
                EW2.EW(Uri.parse(Zd() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String Zd() {
        return oIF.NP + "/ad_log_event/";
    }

    public int EW(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public String lc() {
        return "ad_log_event";
    }

    public int EW(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor EW(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri EW(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static bTk EW(Context context) {
        try {
            if (EW == null) {
                EW = dZO.oIF().PS().YB();
            }
        } catch (Exception unused) {
        }
        return EW;
    }

    public static void EW() {
        if (dZO.oIF().bTk() == null) {
            return;
        }
        try {
            bTk EW2 = EW(dZO.oIF().bTk());
            if (EW2 != null) {
                EW2.EW(Uri.parse(Zd() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        try {
            bTk EW2 = EW(dZO.oIF().bTk());
            if (EW2 != null) {
                String EW3 = com.bytedance.sdk.component.bTk.EW.EW.EW.bTk.EW(ew.bTk());
                EW2.EW(Uri.parse(Zd() + "adLogDispatch?event=" + EW3));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void EW(String str, List<String> list, boolean z, int i, String str2) {
        if (list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String str3 : list) {
                    sb.append(com.bytedance.sdk.component.bTk.EW.EW.EW.bTk.EW(str3));
                    sb.append(RequestTimeModel.DELIMITER);
                }
                String EW2 = com.bytedance.sdk.component.bTk.EW.EW.EW.bTk.EW(sb.toString());
                String str4 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(EW2) + "&replace=" + String.valueOf(z) + "&urlType=" + String.valueOf(i) + "&adId=" + str2;
                bTk EW3 = EW(dZO.oIF().bTk());
                if (EW3 == null) {
                    return;
                }
                EW3.EW(Uri.parse(Zd() + "trackAdUrl" + str4));
            } catch (Throwable unused) {
            }
        }
    }

    public static void EW(String str, boolean z) {
        if (dZO.oIF().PS().bTk() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            bTk EW2 = EW(dZO.oIF().bTk());
            if (EW2 != null) {
                EW2.EW(Uri.parse(Zd() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        if (r1.equals("adLogStop") == false) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String EW(android.net.Uri r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.EW.NP.NP.NP.EW(android.net.Uri):java.lang.String");
    }
}
