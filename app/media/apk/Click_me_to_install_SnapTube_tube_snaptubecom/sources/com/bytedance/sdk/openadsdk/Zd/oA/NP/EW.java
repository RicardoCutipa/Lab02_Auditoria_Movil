package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import com.bytedance.sdk.openadsdk.Zd.oA.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW<T extends lc> {
    private UtC EW;
    private String NP;
    private T Zd;
    private JSONObject lc;
    private boolean oA = false;

    public EW(UtC utC, String str, JSONObject jSONObject, T t) {
        this.EW = utC;
        this.NP = str;
        this.lc = jSONObject;
        this.Zd = t;
    }

    public UtC EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public T Zd() {
        return this.Zd;
    }

    public JSONObject lc() {
        if (this.lc == null) {
            this.lc = new JSONObject();
        }
        return this.lc;
    }

    public boolean oA() {
        return this.oA;
    }

    public void EW(boolean z) {
        this.oA = z;
    }
}
