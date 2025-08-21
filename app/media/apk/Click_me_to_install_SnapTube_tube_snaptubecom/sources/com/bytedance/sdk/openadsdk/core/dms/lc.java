package com.bytedance.sdk.openadsdk.core.dms;

import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.dms.lc.EW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private String AJB;
    protected int EW;
    protected int NP;
    protected EW.NP Zd;
    protected List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> bTk;
    protected String dZO;
    protected EW.EnumC0159EW lc;
    protected String oA;
    protected List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> oIF;
    private UtC ypP;
    private final AtomicBoolean YB = new AtomicBoolean(false);
    protected String seu = "endcard_click";

    /* renamed from: com.bytedance.sdk.openadsdk.core.dms.lc$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[EW.NP.values().length];
            EW = iArr;
            try {
                iArr[EW.NP.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[EW.NP.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[EW.NP.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public lc(int i, int i2, EW.EnumC0159EW enumC0159EW, EW.NP np, String str, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list2, String str2) {
        this.bTk = new ArrayList();
        this.oIF = new ArrayList();
        this.EW = i;
        this.NP = i2;
        this.lc = enumC0159EW;
        this.Zd = np;
        this.oA = str;
        this.bTk = list;
        this.oIF = list2;
        this.dZO = str2;
    }

    public void EW(long j) {
        com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.bTk, null, j, this.AJB, new lc.NP(this.seu, this.ypP));
    }

    public int NP() {
        return this.EW;
    }

    public String Zd() {
        int i = AnonymousClass1.EW[this.Zd.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.EW + "\" height=\"" + this.NP + "\" src=\"" + this.oA + "\"></iframe>";
                }
                return null;
            }
            return this.oA;
        }
        EW.EnumC0159EW enumC0159EW = this.lc;
        if (enumC0159EW == EW.EnumC0159EW.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.oA + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        } else if (enumC0159EW == EW.EnumC0159EW.JAVASCRIPT) {
            return "<script src=\"" + this.oA + "\"></script>";
        } else {
            return null;
        }
    }

    public String bTk() {
        return this.oA;
    }

    public int lc() {
        return this.NP;
    }

    public String oA() {
        if (this.Zd == EW.NP.STATIC_RESOURCE && this.lc == EW.EnumC0159EW.IMAGE) {
            return this.oA;
        }
        return null;
    }

    public static float EW(int i, int i2, int i3, int i4, EW.NP np, EW.EnumC0159EW enumC0159EW) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = i;
        float f2 = i3;
        return EW(np, enumC0159EW) / ((Math.abs((f / i2) - (f2 / i4)) + Math.abs((f - f2) / f)) + 1.0f);
    }

    public void NP(long j) {
        if (this.YB.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.dms.NP.lc.NP(this.oIF, null, j, this.AJB);
        }
    }

    public static lc NP(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("width");
        int optInt2 = jSONObject.optInt("height");
        String optString = jSONObject.optString("creativeType", EW.EnumC0159EW.NONE.toString());
        String optString2 = jSONObject.optString("resourceType", EW.NP.HTML_RESOURCE.toString());
        String optString3 = jSONObject.optString("contentUrl");
        String optString4 = jSONObject.optString("clickThroughUri");
        JSONArray optJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            arrayList.add(new lc.EW(optJSONArray.optString(i)).EW());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
            arrayList2.add(new lc.EW(optJSONArray2.optString(i2)).EW());
        }
        return new lc(optInt, optInt2, EW.EnumC0159EW.valueOf(optString), EW.NP.valueOf(optString2), optString3, arrayList, arrayList2, optString4);
    }

    private static float EW(EW.NP np, EW.EnumC0159EW enumC0159EW) {
        int i = AnonymousClass1.EW[np.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        } else if (EW.EnumC0159EW.JAVASCRIPT.equals(enumC0159EW)) {
            return 1.0f;
        } else {
            return EW.EnumC0159EW.IMAGE.equals(enumC0159EW) ? 0.8f : 0.0f;
        }
    }

    public void EW(String str) {
        this.AJB = str;
    }

    public JSONObject EW() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.EW);
        jSONObject.put("height", this.NP);
        jSONObject.put("creativeType", this.lc.toString());
        jSONObject.put("resourceType", this.Zd.toString());
        jSONObject.put("contentUrl", this.oA);
        jSONObject.put("clickThroughUri", this.dZO);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.bTk));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.oIF));
        return jSONObject;
    }

    public void EW(UtC utC) {
        this.ypP = utC;
    }
}
