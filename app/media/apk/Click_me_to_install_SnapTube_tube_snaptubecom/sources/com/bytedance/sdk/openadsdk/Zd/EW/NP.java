package com.bytedance.sdk.openadsdk.Zd.EW;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public int Zd;
    public AtomicInteger EW = new AtomicInteger(0);
    public AtomicInteger NP = new AtomicInteger(0);
    public AtomicLong lc = new AtomicLong(0);
    public AtomicInteger oA = new AtomicInteger(0);
    public Map<Integer, Integer> bTk = new HashMap();
    public AtomicBoolean oIF = new AtomicBoolean(false);

    public NP(int i) {
        this.Zd = i;
    }

    public JSONObject EW() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.EW.get());
            jSONObject.put("fail", this.NP.get());
            jSONObject.put("type", this.Zd);
            jSONObject.put(IntentUtil.DURATION, this.lc.get() / this.EW.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.bTk.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.bTk.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject NP() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.EW.get());
            jSONObject.put("fail", this.NP.get());
            jSONObject.put("type", this.Zd);
            jSONObject.put(SiteExtractLog.INFO_TIME, this.oA.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
