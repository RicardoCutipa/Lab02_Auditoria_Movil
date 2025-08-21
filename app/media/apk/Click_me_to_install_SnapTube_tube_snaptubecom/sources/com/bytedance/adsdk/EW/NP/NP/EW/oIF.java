package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF implements com.bytedance.adsdk.EW.NP.NP.EW {
    private final Object EW;

    public oIF(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.EW = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.EW = Boolean.FALSE;
        } else if (str.equalsIgnoreCase("null")) {
            this.EW = null;
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        return this.EW;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        Object obj = this.EW;
        if (obj != null) {
            return obj.toString();
        }
        return "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.EW + "]";
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.CONSTANT;
    }
}
