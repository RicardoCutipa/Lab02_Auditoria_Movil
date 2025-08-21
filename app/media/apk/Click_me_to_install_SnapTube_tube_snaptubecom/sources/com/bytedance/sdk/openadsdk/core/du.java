package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.fg;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public interface du<T> {

    /* loaded from: classes.dex */
    public interface EW {
        void EW(int i, String str);

        void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np);
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW(int i, String str);

        void EW(fg.NP np);
    }

    com.bytedance.sdk.component.adexpress.EW.lc.EW EW();

    com.bytedance.sdk.openadsdk.Zd.oA EW(JSONObject jSONObject, String str, boolean z);

    JSONObject EW(JSONObject jSONObject);

    void EW(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fg fgVar, int i, EW ew);

    void EW(String str);

    void EW(String str, List<FilterWord> list, String str2, String str3, String str4);

    void EW(JSONObject jSONObject, NP np);

    void EW(JSONObject jSONObject, String str);

    com.bytedance.sdk.openadsdk.Zd.oA NP(JSONObject jSONObject);
}
