package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB {
    private final long AJB;
    private final int[] EW;
    private final SparseArray<lc.EW> Jjt;
    private final int Mw;
    private final int[] NP;
    private final JSONObject PS;
    private final String UtC;
    private final int Wd;
    private final int YB;
    private final int[] Zd;
    private final float bTk;
    private final float dZO;
    private final int dms;
    private final JSONObject du;
    private final int[] lc;
    private final float oA;
    private final float oIF;
    private final long seu;
    private final int ypP;

    /* loaded from: classes.dex */
    public static class EW {
        private int[] AJB;
        float EW;
        private int Jjt;
        private int Mw;
        int NP;
        private SparseArray<lc.EW> PS;
        private JSONObject Ps;
        private int UtC;
        private int Wd;
        private int[] YB;
        private long Zd;
        private float bTk;
        private float dZO;
        private int[] dms;
        private String du;
        private int fg;
        float lc;
        private long oA;
        private float oIF;
        private JSONObject phC;
        private float seu;
        private int[] ypP;

        public EW EW(int i) {
            this.fg = i;
            return this;
        }

        public EW NP(JSONObject jSONObject) {
            this.Ps = jSONObject;
            return this;
        }

        public EW Zd(float f) {
            this.oIF = f;
            return this;
        }

        public EW bTk(float f) {
            this.seu = f;
            return this;
        }

        public EW lc(int i) {
            this.NP = i;
            return this;
        }

        public EW oA(float f) {
            this.dZO = f;
            return this;
        }

        public EW EW(JSONObject jSONObject) {
            this.phC = jSONObject;
            return this;
        }

        public EW NP(int i) {
            this.UtC = i;
            return this;
        }

        public EW Zd(int[] iArr) {
            this.dms = iArr;
            return this;
        }

        public EW bTk(int i) {
            this.Mw = i;
            return this;
        }

        public EW lc(float f) {
            this.bTk = f;
            return this;
        }

        public EW oA(int i) {
            this.Jjt = i;
            return this;
        }

        public EW EW(SparseArray<lc.EW> sparseArray) {
            this.PS = sparseArray;
            return this;
        }

        public EW NP(float f) {
            this.lc = f;
            return this;
        }

        public EW Zd(int i) {
            this.Wd = i;
            return this;
        }

        public EW lc(int[] iArr) {
            this.ypP = iArr;
            return this;
        }

        public EW EW(float f) {
            this.EW = f;
            return this;
        }

        public EW NP(long j) {
            this.oA = j;
            return this;
        }

        public EW EW(long j) {
            this.Zd = j;
            return this;
        }

        public EW NP(int[] iArr) {
            this.YB = iArr;
            return this;
        }

        public EW EW(int[] iArr) {
            this.AJB = iArr;
            return this;
        }

        public EW EW(String str) {
            this.du = str;
            return this;
        }

        public AJB EW() {
            return new AJB(this);
        }
    }

    public JSONObject EW() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.du;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.putOpt(next, this.du.opt(next));
                    }
                } catch (Exception unused) {
                }
            }
            int[] iArr = this.EW;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.EW[1]));
            }
            int[] iArr2 = this.NP;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.NP[1]));
            }
            int[] iArr3 = this.lc;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.lc[1]));
            }
            int[] iArr4 = this.Zd;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.Zd[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.oA)).putOpt("down_y", Float.toString(this.bTk)).putOpt("up_x", Float.toString(this.oIF)).putOpt("up_y", Float.toString(this.dZO)).putOpt("down_time", Long.valueOf(this.seu)).putOpt("up_time", Long.valueOf(this.AJB)).putOpt("toolType", Integer.valueOf(this.YB)).putOpt("deviceId", Integer.valueOf(this.ypP)).putOpt("source", Integer.valueOf(this.dms)).putOpt("ft", EW(this.Jjt, this.Wd)).putOpt("click_area_type", this.UtC);
            int i = this.Mw;
            if (i > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i));
            }
            JSONObject jSONObject3 = this.PS;
            if (jSONObject3 != null) {
                jSONObject.putOpt("rectInfo", jSONObject3);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private AJB(@NonNull EW ew) {
        this.EW = ew.YB;
        this.NP = ew.ypP;
        this.Zd = ew.dms;
        this.lc = ew.AJB;
        this.oA = ew.seu;
        this.bTk = ew.dZO;
        this.oIF = ew.oIF;
        this.dZO = ew.bTk;
        this.seu = ew.oA;
        this.AJB = ew.Zd;
        this.YB = ew.Wd;
        this.ypP = ew.Jjt;
        this.dms = ew.Mw;
        this.Wd = ew.UtC;
        this.Jjt = ew.PS;
        this.UtC = ew.du;
        this.Mw = ew.fg;
        this.PS = ew.phC;
        this.du = ew.Ps;
    }

    public static JSONObject EW(SparseArray<lc.EW> sparseArray, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    lc.EW valueAt = sparseArray.valueAt(i2);
                    if (valueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(valueAt.lc)).putOpt("mr", Double.valueOf(valueAt.NP)).putOpt("phase", Integer.valueOf(valueAt.EW)).putOpt(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(valueAt.Zd));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
