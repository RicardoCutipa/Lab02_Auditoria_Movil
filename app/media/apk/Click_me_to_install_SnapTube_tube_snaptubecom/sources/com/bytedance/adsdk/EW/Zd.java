package com.bytedance.adsdk.EW;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd implements oA {
    @Override // com.bytedance.adsdk.EW.oA
    /* renamed from: NP */
    public Boolean EW(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            try {
                Double.parseDouble(String.valueOf(objArr[0]));
                return Boolean.TRUE;
            } catch (NumberFormatException unused) {
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }
}
