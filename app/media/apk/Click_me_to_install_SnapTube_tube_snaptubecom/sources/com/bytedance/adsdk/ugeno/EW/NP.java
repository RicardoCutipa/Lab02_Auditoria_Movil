package com.bytedance.adsdk.ugeno.EW;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private Map<String, TreeMap<Float, String>> EW;
    private long NP;
    private String Zd;
    private String bTk;
    private JSONObject dZO;
    private int lc;
    private long oA;
    private String oIF;

    public JSONObject EW() {
        return this.dZO;
    }

    public Map<String, TreeMap<Float, String>> NP() {
        return this.EW;
    }

    public int Zd() {
        return this.lc;
    }

    public long bTk() {
        return this.oA;
    }

    public long lc() {
        return this.NP;
    }

    public String oA() {
        return this.Zd;
    }

    public String oIF() {
        return this.oIF;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.EW + ", mDuration=" + this.NP + ", mPlayCount=" + this.lc + ", mPlayDirection=" + this.Zd + ", mDelay=" + this.oA + ", mTransformOrigin='" + this.bTk + "', mTimingFunction='" + this.oIF + "'}";
    }

    public void EW(JSONObject jSONObject) {
        this.dZO = jSONObject;
    }

    public void NP(long j) {
        this.oA = j;
    }

    public void lc(String str) {
        this.oIF = str;
    }

    public void EW(Map<String, TreeMap<Float, String>> map) {
        this.EW = map;
    }

    public void NP(String str) {
        this.bTk = str;
    }

    public void EW(long j) {
        this.NP = j;
    }

    public void EW(int i) {
        this.lc = i;
    }

    public void EW(String str) {
        this.Zd = str;
    }
}
