package com.bytedance.sdk.openadsdk.mediation.Zd;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.PVN;
import com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TimeZone;
/* loaded from: classes.dex */
public class lc {
    private static final HashSet<String> EW = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));
    private static String NP = null;
    private static String lc = null;

    public static String EW() {
        return PVN.EW(bTk() + "/api/ad/union/mediation/config/");
    }

    public static String NP() {
        String Wd = EW.lc().Wd();
        if (TextUtils.isEmpty(Wd)) {
            if (oA() == 2) {
                Wd = "log.sgsnssdk.com/service/2/app_log/";
            } else {
                Wd = "log-mva.isnssdk.com/service/2/app_log/";
            }
        }
        return PVN.EW(Format.DOWNLOAD_HTTPS.concat(String.valueOf(Wd)));
    }

    public static String Zd() {
        return PVN.EW(bTk() + "/api/ad/union/mediation/reward_video/reward/");
    }

    private static String bTk() {
        String oIF = oIF();
        if (TextUtils.isEmpty(oIF)) {
            oA();
            return "https://mediation-sg.pangle.io";
        }
        return oIF;
    }

    public static String lc() {
        return PVN.EW(bTk() + "/api/ad/union/mediation/exchange/");
    }

    public static int oA() {
        try {
            String id = TimeZone.getDefault().getID();
            if (EW.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id != null) {
                if (id.startsWith("America/")) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private static String oIF() {
        String NP2 = Zd.lc().NP("server_dist_host");
        if (TextUtils.isEmpty(NP2)) {
            return null;
        }
        if (TextUtils.equals(NP2, NP) && !TextUtils.isEmpty(lc)) {
            return lc;
        }
        NP = NP2;
        lc = null;
        if (!TextUtils.isEmpty(NP2)) {
            lc = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(NP);
        }
        if (TextUtils.isEmpty(lc)) {
            return null;
        }
        String str = Format.DOWNLOAD_HTTPS + lc;
        lc = str;
        return str;
    }
}
