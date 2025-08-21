package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private float NP;
    private long Zd;
    private String bTk;
    private List<C0092EW> lc;
    private long oA;

    /* renamed from: com.bytedance.adsdk.ugeno.core.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0092EW {
        private String AJB;
        private long EW;
        private float NP;
        private long Zd;
        private float bTk;
        private float[] dZO;
        private String lc;
        private String oA;
        private float oIF;
        private String seu;

        public String AJB() {
            return this.AJB;
        }

        public long EW() {
            return this.EW;
        }

        public float NP() {
            return this.NP;
        }

        public long Zd() {
            return this.Zd;
        }

        public float bTk() {
            return this.bTk;
        }

        public float[] dZO() {
            return this.dZO;
        }

        public String lc() {
            return this.lc;
        }

        public String oA() {
            return this.oA;
        }

        public float oIF() {
            return this.oIF;
        }

        public String seu() {
            return this.seu;
        }

        public void EW(long j) {
            this.EW = j;
        }

        public void NP(long j) {
            this.Zd = j;
        }

        public void Zd(String str) {
            this.seu = str;
        }

        public void lc(float f) {
            this.oIF = f;
        }

        public void EW(float f) {
            this.NP = f;
        }

        public void NP(String str) {
            this.oA = str;
        }

        public void lc(String str) {
            this.AJB = str;
        }

        public void EW(String str) {
            this.lc = str;
        }

        public void NP(float f) {
            this.bTk = f;
        }

        public void EW(float[] fArr) {
            this.dZO = fArr;
        }

        public static C0092EW EW(JSONObject jSONObject, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
            if (jSONObject == null) {
                return null;
            }
            C0092EW c0092ew = new C0092EW();
            c0092ew.EW(jSONObject.optLong(IntentUtil.DURATION));
            String optString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", optString)) {
                c0092ew.EW(-1.0f);
            } else {
                try {
                    c0092ew.EW(Float.parseFloat(optString));
                } catch (NumberFormatException unused) {
                    c0092ew.EW(0.0f);
                }
            }
            c0092ew.EW(jSONObject.optString("loopMode"));
            c0092ew.NP(jSONObject.optString("type"));
            if (TextUtils.equals(c0092ew.oA(), "ripple")) {
                c0092ew.lc(jSONObject.optString("rippleColor"));
            }
            View seu = lcVar.seu();
            Context context = seu != null ? seu.getContext() : null;
            if (TextUtils.equals(c0092ew.oA(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                String EW = com.bytedance.adsdk.ugeno.lc.NP.EW(jSONObject.optString("valueTo"), lcVar.AJB());
                int EW2 = com.bytedance.adsdk.ugeno.oIF.EW.EW(jSONObject.optString("valueFrom"));
                int EW3 = com.bytedance.adsdk.ugeno.oIF.EW.EW(EW);
                c0092ew.NP(EW2);
                c0092ew.lc(EW3);
            } else if ((TextUtils.equals(c0092ew.oA(), "translateX") || TextUtils.equals(c0092ew.oA(), "translateY")) && context != null) {
                try {
                    float EW4 = com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, (float) jSONObject.optDouble("valueFrom"));
                    float EW5 = com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, (float) jSONObject.optDouble("valueTo"));
                    c0092ew.NP(EW4);
                    c0092ew.lc(EW5);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c0092ew.NP((float) jSONObject.optDouble("valueFrom"));
                c0092ew.lc((float) jSONObject.optDouble("valueTo"));
            }
            c0092ew.Zd(jSONObject.optString("interpolator"));
            String EW6 = com.bytedance.adsdk.ugeno.lc.NP.EW(jSONObject.optString("startDelay"), lcVar.AJB());
            Log.d("TAG", "createAnimationModel: ");
            c0092ew.NP(com.bytedance.adsdk.ugeno.oIF.lc.EW(EW6, 0L));
            JSONArray optJSONArray = jSONObject.optJSONArray("values");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                float[] fArr = new float[optJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0092ew.oA(), "translateX") || TextUtils.equals(c0092ew.oA(), "translateY")) && context != null) {
                    while (i < optJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, (float) EW.EW(optJSONArray.optString(i), lcVar.AJB()));
                        i++;
                    }
                } else {
                    while (i < optJSONArray.length()) {
                        fArr[i] = (float) EW.EW(optJSONArray.optString(i), lcVar.AJB());
                        i++;
                    }
                }
                c0092ew.EW(fArr);
            }
            return c0092ew;
        }
    }

    public String EW() {
        return this.EW;
    }

    public float NP() {
        return this.NP;
    }

    public long Zd() {
        return this.Zd;
    }

    public String bTk() {
        return this.bTk;
    }

    public List<C0092EW> lc() {
        return this.lc;
    }

    public long oA() {
        return this.oA;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(long j) {
        this.oA = j;
    }

    public void EW(float f) {
        this.NP = f;
    }

    public void NP(String str) {
        this.bTk = str;
    }

    public void EW(List<C0092EW> list) {
        this.lc = list;
    }

    public void EW(long j) {
        this.Zd = j;
    }

    public static EW EW(String str, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return EW(new JSONObject(str), lcVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static EW EW(JSONObject jSONObject, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        return EW(jSONObject, null, lcVar);
    }

    public static EW EW(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        if (jSONObject == null) {
            return null;
        }
        EW ew = new EW();
        ew.EW(jSONObject.optString("ordering"));
        String optString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", optString)) {
            ew.EW(-1.0f);
        } else {
            try {
                ew.EW(Float.parseFloat(optString));
            } catch (NumberFormatException unused) {
                ew.EW(0.0f);
            }
        }
        ew.EW(jSONObject.optLong(IntentUtil.DURATION, 0L));
        ew.NP(com.bytedance.adsdk.ugeno.oIF.lc.EW(com.bytedance.adsdk.ugeno.lc.NP.EW(jSONObject.optString("startDelay"), lcVar.AJB()), 0L));
        ew.NP(jSONObject.optString("loopMode"));
        JSONArray optJSONArray = jSONObject.optJSONArray("animators");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.oIF.NP.EW(jSONObject2, optJSONObject);
                }
                arrayList.add(C0092EW.EW(optJSONObject, lcVar));
            }
            ew.EW(arrayList);
        }
        return ew;
    }

    public static double EW(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.oIF.lc.EW(com.bytedance.adsdk.ugeno.lc.NP.EW((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
