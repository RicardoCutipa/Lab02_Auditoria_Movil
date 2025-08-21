package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
/* loaded from: classes.dex */
public class Zd {
    private static volatile String EW = "";
    private static volatile String NP = "";
    private static volatile int Zd;
    private static String lc;

    public static String Zd() {
        if (TextUtils.isEmpty(lc)) {
            lc = PS.EW().getPackageManager().getInstallerPackageName(WDI.oA());
        }
        if (lc == null) {
            lc = "";
        }
        return lc;
    }

    public static String lc() {
        if (Zd != 0) {
            return NP;
        }
        EW();
        return NP;
    }

    public static String NP() {
        if (Zd != 0) {
            return EW;
        }
        EW();
        return EW;
    }

    public static void EW() {
        try {
            AppSet.getClient(PS.EW()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = Zd.EW = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = Zd.NP = appSetIdInfo.getId();
                    int unused3 = Zd.Zd = 1;
                }
            });
        } catch (Throwable unused) {
            Zd = 2;
        }
    }
}
