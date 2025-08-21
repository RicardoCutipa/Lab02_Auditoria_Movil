package com.bytedance.sdk.openadsdk.core.dZO.NP;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.Map;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.oIF.lc.NP {
    private Context NP;
    String EW = "sp_multi_ttmadnet_config";
    private final fg lc = fg.EW("sp_multi_ttmadnet_config", oIF());

    public EW(Context context) {
        this.NP = context;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public int EW() {
        return 4741;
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
        return Mw.EW(this.NP);
    }

    public Context oIF() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public Address EW(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public String EW(Context context, String str, String str2) {
        return this.lc.NP(str, str2);
    }

    @Override // com.bytedance.sdk.component.oIF.lc.NP
    public void EW(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        this.lc.EW(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        this.lc.EW(entry.getKey(), ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        this.lc.EW(entry.getKey(), ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        this.lc.EW(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        this.lc.EW(entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
