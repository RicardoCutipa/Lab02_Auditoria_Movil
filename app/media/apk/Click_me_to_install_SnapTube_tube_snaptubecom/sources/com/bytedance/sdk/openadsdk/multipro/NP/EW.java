package com.bytedance.sdk.openadsdk.multipro.NP;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public boolean EW;
    public boolean NP;
    public boolean Zd;
    public long bTk;
    public boolean lc;
    public long oA;
    public long oIF;

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0187EW {
        EW bTk();
    }

    public EW EW(boolean z) {
        this.Zd = z;
        return this;
    }

    public EW NP(boolean z) {
        this.EW = z;
        return this;
    }

    public EW Zd(boolean z) {
        this.lc = z;
        return this;
    }

    public EW lc(boolean z) {
        this.NP = z;
        return this;
    }

    public EW EW(long j) {
        this.oA = j;
        return this;
    }

    public EW NP(long j) {
        this.bTk = j;
        return this;
    }

    public EW lc(long j) {
        this.oIF = j;
        return this;
    }

    public JSONObject EW() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.EW);
            jSONObject.put("isFromVideoDetailPage", this.NP);
            jSONObject.put("isFromDetailPage", this.lc);
            jSONObject.put(IntentUtil.DURATION, this.oA);
            jSONObject.put("totalPlayDuration", this.bTk);
            jSONObject.put("currentPlayPosition", this.oIF);
            jSONObject.put("isAutoPlay", this.Zd);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static EW EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        EW ew = new EW();
        ew.NP(jSONObject.optBoolean("isCompleted"));
        ew.lc(jSONObject.optBoolean("isFromVideoDetailPage"));
        ew.Zd(jSONObject.optBoolean("isFromDetailPage"));
        ew.EW(jSONObject.optLong(IntentUtil.DURATION));
        ew.NP(jSONObject.optLong("totalPlayDuration"));
        ew.lc(jSONObject.optLong("currentPlayPosition"));
        ew.EW(jSONObject.optBoolean("isAutoPlay"));
        return ew;
    }
}
