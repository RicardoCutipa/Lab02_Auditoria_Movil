package com.bytedance.sdk.openadsdk.PS;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.Map;
/* loaded from: classes.dex */
public class NP implements com.bytedance.sdk.component.oIF.lc.NP {
    public static String EW = "sp_multi_ttadnet_config";
    private final Context NP;

    public NP(Context context) {
        this.NP = context;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public Address EW(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String NP() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public int Zd() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String[] bTk() {
        String[] strArr = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String Uo = PS.Zd().Uo();
        if (!TextUtils.isEmpty(Uo)) {
            return ("SG".equals(Uo) || "CN".equals(Uo)) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
        }
        int Mw = WDI.Mw();
        return (Mw == 2 || Mw == 1) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String lc() {
        return "android";
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String oA() {
        return ypP.EW(this.NP);
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public int EW() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String EW(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP(EW, str, str2);
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public void EW(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW(EW, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW(EW, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW(EW, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW(EW, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW(EW, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
