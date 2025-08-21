package com.bytedance.sdk.openadsdk.phC;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private SharedPreferences EW;
    private final Context NP;
    private final String lc;

    public NP(Context context, String str) {
        this.NP = context;
        this.lc = str;
    }

    private SharedPreferences NP() {
        Context context;
        SharedPreferences sharedPreferences = this.EW;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.lc) || (context = this.NP) == null) {
            return null;
        }
        try {
            this.EW = context.getSharedPreferences(this.lc, 0);
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
        return this.EW;
    }

    public void EW(JSONObject jSONObject) {
        try {
            SharedPreferences NP = NP();
            if (NP != null) {
                SharedPreferences.Editor edit = NP.edit();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof Integer) {
                            edit.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            edit.putLong(next, ((Long) obj).longValue());
                        } else if (obj instanceof String) {
                            edit.putString(next, (String) obj);
                        } else if (obj instanceof Boolean) {
                            edit.putBoolean(next, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Float) {
                            edit.putFloat(next, ((Float) obj).floatValue());
                        } else if (obj instanceof Double) {
                            Double d = (Double) obj;
                            d.doubleValue();
                            edit.putFloat(next, d.floatValue());
                        }
                    }
                }
                edit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public long NP(String str, long j) {
        try {
            SharedPreferences NP = NP();
            if (NP != null && NP.contains(str)) {
                return NP.getLong(str, j);
            }
            return j;
        } catch (Throwable th) {
            Log.i("SPUnit", this.lc + th.getMessage());
            return j;
        }
    }

    public void EW(String str, long j) {
        try {
            SharedPreferences NP = NP();
            if (NP != null) {
                SharedPreferences.Editor edit = NP.edit();
                edit.putLong(str, j);
                edit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public int EW(String str, int i) {
        try {
            SharedPreferences NP = NP();
            if (NP != null && NP.contains(str)) {
                return NP.getInt(str, i);
            }
            return i;
        } catch (Throwable th) {
            Log.i("SPUnit", this.lc + th.getMessage());
            return i;
        }
    }

    public String EW(String str, String str2) {
        try {
            SharedPreferences NP = NP();
            if (NP != null && NP.contains(str)) {
                return NP.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.lc + th.getMessage());
            return str2;
        }
    }

    public boolean EW(String str, boolean z) {
        try {
            SharedPreferences NP = NP();
            if (NP != null && NP.contains(str)) {
                return NP.getBoolean(str, z);
            }
            return z;
        } catch (Throwable th) {
            Log.i("SPUnit", this.lc + th.getMessage());
            return z;
        }
    }

    public void EW() {
        SharedPreferences NP = NP();
        if (NP != null) {
            SharedPreferences.Editor edit = NP.edit();
            edit.clear();
            edit.commit();
        }
    }
}
