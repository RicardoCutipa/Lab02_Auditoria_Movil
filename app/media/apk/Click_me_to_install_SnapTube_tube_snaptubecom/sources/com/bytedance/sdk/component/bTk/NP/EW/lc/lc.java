package com.bytedance.sdk.component.bTk.NP.EW.lc;

import android.util.Log;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.bytedance.sdk.component.bTk.NP.EW.oA;
/* loaded from: classes.dex */
public class lc {
    public static void EW(String str) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.d(lc + "-log", str);
        } catch (Exception unused) {
        }
    }

    public static void NP(String str) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.i(lc + "-log", str);
        } catch (Exception unused) {
        }
    }

    public static void Zd(String str) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw != null && Mw.NP()) {
                String lc = Mw.lc();
                if (lc == null) {
                    lc = "";
                }
                Log.e(lc + "-log", str);
            }
        } catch (Exception unused) {
        }
    }

    public static void lc(String str) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.w(lc + "-log", str);
        } catch (Exception unused) {
        }
    }

    public static void EW(String str, String str2) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.d((lc + "-log") + str, str2);
        } catch (Exception unused) {
        }
    }

    public static void NP(String str, String str2) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.i((lc + "-log") + str, str2);
        } catch (Exception unused) {
        }
    }

    public static void lc(String str, String str2) {
        try {
            oA Mw = dZO.oIF().Mw();
            if (Mw == null || !Mw.NP()) {
                return;
            }
            String lc = Mw.lc();
            if (lc == null) {
                lc = "";
            }
            Log.w((lc + "-log") + str, str2);
        } catch (Exception unused) {
        }
    }
}
