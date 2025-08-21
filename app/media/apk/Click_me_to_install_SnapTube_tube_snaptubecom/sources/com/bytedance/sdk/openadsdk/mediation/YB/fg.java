package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fg {
    private static Map<String, fg> EW = new HashMap();
    private SharedPreferences NP;

    private fg(String str, Context context) {
        if (context != null) {
            try {
                this.NP = context.getApplicationContext().getSharedPreferences(str, 0);
            } catch (Throwable unused) {
            }
        }
    }

    public static void EW(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            String NP = EW("gm_v3_temp", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP("gm_key_v3_bug");
            if (!TextUtils.isEmpty(NP)) {
                jSONArray = new JSONArray(NP);
            } else {
                jSONArray = new JSONArray();
            }
            if (jSONArray.length() >= 100) {
                jSONArray.put(99, jSONObject);
            } else {
                jSONArray.put(jSONObject);
            }
            EW("gm_v3_temp", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).EW("gm_key_v3_bug", jSONArray.toString());
        } catch (Throwable unused) {
        }
    }

    public String NP(@NonNull String str) {
        try {
            return NP(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public long Zd(@NonNull String str) {
        return NP(str, -1L);
    }

    public boolean bTk(@NonNull String str) {
        try {
            return this.NP.contains(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public int lc(@NonNull String str) {
        return NP(str, -1);
    }

    public boolean oA(@NonNull String str) {
        return NP(str, false);
    }

    public void oIF(@NonNull String str) {
        try {
            this.NP.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    public String NP(@NonNull String str, @NonNull String str2) {
        try {
            return this.NP.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public int NP(@NonNull String str, int i) {
        try {
            return this.NP.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public long NP(@NonNull String str, long j) {
        try {
            return this.NP.getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public boolean NP(@NonNull String str, boolean z) {
        try {
            return this.NP.getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public void NP() {
        try {
            this.NP.edit().clear().commit();
        } catch (Throwable unused) {
        }
    }

    public static fg EW(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_mediation_sdk_sp";
        }
        fg fgVar = EW.get(str);
        if (fgVar == null || fgVar.NP == null) {
            fg fgVar2 = new fg(str, context);
            EW.put(str, fgVar2);
            return fgVar2;
        }
        return fgVar;
    }

    public void EW(String str) {
        EW("any_door_id", str);
    }

    public String EW() {
        return NP("any_door_id", (String) null);
    }

    public void EW(@NonNull String str, @NonNull String str2) {
        try {
            this.NP.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public void EW(@NonNull String str, int i) {
        try {
            this.NP.edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
    }

    public void EW(@NonNull String str, long j) {
        try {
            this.NP.edit().putLong(str, j).apply();
        } catch (Throwable unused) {
        }
    }

    public void EW(@NonNull String str, float f) {
        try {
            this.NP.edit().putFloat(str, f).apply();
        } catch (Throwable unused) {
        }
    }

    public void EW(@NonNull String str, boolean z) {
        try {
            this.NP.edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }
}
