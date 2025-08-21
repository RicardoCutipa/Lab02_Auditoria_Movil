package com.bytedance.adsdk.ugeno.EW;

import android.text.TextUtils;
import android.util.Pair;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    public static int EW(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return 1;
        }
        return i - 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Interpolator NP(String str) {
        char c;
        switch (str.hashCode()) {
            case -1965072618:
                if (str.equals("ease_in")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return new LinearInterpolator();
                }
                return new DecelerateInterpolator();
            }
            return new AccelerateDecelerateInterpolator();
        }
        return new AccelerateInterpolator();
    }

    public static float[] lc(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray EW = com.bytedance.adsdk.ugeno.oIF.NP.EW(str, (JSONArray) null);
        if (EW != null && EW.length() == 2) {
            fArr[0] = (float) EW.optDouble(0);
            fArr[1] = (float) EW.optDouble(1);
        }
        return fArr;
    }

    public static NP EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        NP np = new NP();
        np.NP(jSONObject.optLong("delay"));
        np.EW(jSONObject.optLong(IntentUtil.DURATION));
        np.EW(jSONObject.optInt("playCount", 1));
        np.EW(jSONObject.optString("playDirection"));
        np.NP(jSONObject.optString("transformOrigin"));
        np.lc(jSONObject.optString("timingFunction", "linear"));
        np.EW(jSONObject.optJSONObject("effect"));
        np.EW(EW(jSONObject.optJSONArray("keyframes")));
        return np;
    }

    public static Map<String, TreeMap<Float, String>> EW(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                float optDouble = (float) optJSONObject.optDouble("offset");
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    TreeMap treeMap = (TreeMap) hashMap.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (hashMap.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(optDouble), optJSONObject.optString(next));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            new Pair(Float.valueOf(optDouble), optJSONObject.optString(next));
                            treeMap2.put(Float.valueOf(optDouble), optJSONObject.optString(next));
                            hashMap.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public static int EW(String str) {
        int hashCode = str.hashCode();
        if (hashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        } else if (hashCode != -1039745817) {
            return 1;
        } else {
            str.equals("normal");
            return 1;
        }
    }
}
