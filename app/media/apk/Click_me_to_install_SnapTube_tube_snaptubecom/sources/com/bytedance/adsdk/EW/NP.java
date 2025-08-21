package com.bytedance.adsdk.EW;

import android.text.TextUtils;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP implements oA {
    @Override // com.bytedance.adsdk.EW.oA
    public Object EW(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                String valueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(valueOf) && !TextUtils.equals(valueOf, "null")) {
                    return valueOf;
                }
            }
        }
        return null;
    }
}
