package com.bytedance.sdk.openadsdk.component.oIF;

import android.content.Context;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.multipro.NP;
import com.bytedance.sdk.openadsdk.utils.AJB;
import java.io.File;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public static File EW(String str) {
        return new File(CacheDirFactory.getICacheDir(0).NP() + File.separator + str);
    }

    public static File NP(String str) {
        return EW(PS.EW(), bTk.EW(PS.EW()).NP(), str);
    }

    public static String EW() {
        return AJB.EW();
    }

    public static File EW(Context context, String str, String str2) {
        return com.bytedance.sdk.component.utils.bTk.EW(context, NP.lc(), str, str2);
    }

    public static void EW(File file) {
        if (file == null) {
            return;
        }
        try {
            com.bytedance.sdk.component.utils.bTk.NP(file);
        } catch (Throwable unused) {
        }
    }

    public static String NP() {
        return com.bytedance.sdk.component.utils.bTk.EW(PS.EW(), NP.lc(), bTk.EW(PS.EW()).NP()).getAbsolutePath();
    }

    public static void EW(Context context) {
        try {
            bTk.EW(context).EW();
        } catch (Throwable unused) {
        }
    }

    public static void EW(JSONObject jSONObject, int i, boolean z) {
        try {
            String bTk = seu.NP().bTk();
            int oIF = seu.NP().oIF();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", bTk);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(oIF)));
            } else if (seu.NP().oIF() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", PS.Zd().rHn(String.valueOf(i)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            ypP.EW("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int EW(UtC utC, int i) {
        return i - utC.ke();
    }
}
