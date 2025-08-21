package com.bytedance.sdk.openadsdk.core.settings;

import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public interface oA {
    public static final NP<JSONObject> EW = new NP<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.oA.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
        /* renamed from: EW */
        public JSONObject NP(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("ISettingsDataRepository", "", e);
                return null;
            }
        }
    };
    public static final NP<Set<String>> NP = new NP<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.oA.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
        /* renamed from: EW */
        public Set<String> NP(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArray.getString(i));
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("ISettingsDataRepository", "", e);
            }
            return hashSet;
        }
    };

    /* loaded from: classes.dex */
    public interface EW {
        EW EW(String str);

        EW EW(String str, float f);

        EW EW(String str, int i);

        EW EW(String str, long j);

        EW EW(String str, String str2);

        EW EW(String str, boolean z);

        void EW();
    }

    /* loaded from: classes.dex */
    public interface NP<T> {
        T NP(String str);
    }

    void EW(JSONObject jSONObject);
}
