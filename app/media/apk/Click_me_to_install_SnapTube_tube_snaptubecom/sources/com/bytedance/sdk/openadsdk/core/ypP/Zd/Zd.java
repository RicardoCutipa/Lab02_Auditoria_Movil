package com.bytedance.sdk.openadsdk.core.ypP.Zd;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.bTk;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    private bTk AJB;
    private boolean Jjt;
    private JSONArray Mw;
    private boolean Wd;
    private JSONObject YB;
    private com.bytedance.adsdk.ugeno.NP.lc Zd;
    private final UtC dZO;
    private boolean dms;
    private com.bytedance.adsdk.ugeno.NP.lc lc;
    private com.bytedance.adsdk.ugeno.NP.lc oA;
    private final Context oIF;
    private final String seu;
    private final JSONObject ypP;
    private int EW = -1;
    private int NP = -1;
    private final String bTk = "UGenSwiperEvent";

    public Zd(Context context, UtC utC, String str, JSONObject jSONObject) {
        this.oIF = context;
        this.dZO = utC;
        this.seu = str;
        this.ypP = jSONObject;
    }

    public JSONObject Zd() {
        return this.YB;
    }

    public void NP() {
        int i;
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.oA;
        if (!(lcVar instanceof com.bytedance.adsdk.ugeno.NP) || (i = this.EW) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.NP) lcVar).EW(i - 1);
    }

    public void lc() {
        int i;
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.oA;
        if (!(lcVar instanceof com.bytedance.adsdk.ugeno.NP) || (i = this.EW) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.NP) lcVar).EW(i + 1);
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc = lcVar.lc("swiperLayout");
        this.oA = lc;
        if (lc instanceof com.bytedance.adsdk.ugeno.NP) {
            this.Mw = this.ypP.optJSONArray("dpa_data");
            this.lc = lcVar.lc("swiperLeftArrow");
            this.Zd = lcVar.lc("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.NP) this.oA).EW(new com.bytedance.adsdk.ugeno.bTk.lc() { // from class: com.bytedance.sdk.openadsdk.core.ypP.Zd.Zd.1
                @Override // com.bytedance.adsdk.ugeno.bTk.lc
                public void EW(boolean z, int i, int i2, boolean z2, boolean z3) {
                    Zd.this.NP = i;
                    Zd.this.EW = i2;
                    Zd.this.dms = z;
                    Zd.this.Wd = z2;
                    Zd.this.Jjt = z3;
                    Zd.this.EW(z, z2, z3);
                    Zd.this.EW(i);
                }
            });
        }
    }

    public void EW() {
        EW(this.dms, this.Wd, this.Jjt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, boolean z2, boolean z3) {
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.lc;
        if (lcVar == null || this.Zd == null) {
            return;
        }
        View seu = lcVar.seu();
        View seu2 = this.Zd.seu();
        JSONArray jSONArray = this.Mw;
        if (jSONArray != null && jSONArray.length() == 1) {
            seu.setVisibility(8);
            seu2.setVisibility(8);
        } else if (z) {
        } else {
            if (z2) {
                if (seu instanceof TextView) {
                    EW((TextView) seu, 90);
                }
                if (seu2 instanceof TextView) {
                    EW((TextView) seu2, 255);
                }
            } else if (z3) {
                if (seu instanceof TextView) {
                    EW((TextView) seu, 255);
                }
                if (seu2 instanceof TextView) {
                    EW((TextView) seu2, 90);
                }
            } else {
                if (seu instanceof TextView) {
                    EW((TextView) seu, 255);
                }
                if (seu2 instanceof TextView) {
                    EW((TextView) seu2, 255);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", i);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.dZO, this.seu, "carousel_show", jSONObject);
    }

    private void EW(TextView textView, int i) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void EW(bTk btk) {
        this.AJB = btk;
    }

    public boolean EW(AJB ajb) {
        JSONObject optJSONObject;
        this.YB = null;
        int i = this.NP;
        if (i != -1 && i != 0) {
            try {
                JSONObject lc = ajb.lc();
                if (lc != null && (optJSONObject = lc.optJSONObject("related_dpa_click")) != null) {
                    boolean optBoolean = optJSONObject.optBoolean("enableOpenExternalUrl");
                    int optInt = optJSONObject.optInt("landingStyle");
                    if (optBoolean && optInt != -1) {
                        if (this.Mw != null) {
                            String EW = com.bytedance.adsdk.ugeno.lc.NP.EW(optJSONObject.optString("url"), this.Mw.optJSONObject(this.NP));
                            String EW2 = com.bytedance.adsdk.ugeno.lc.NP.EW(optJSONObject.optString("fallback_url"), this.Mw.optJSONObject(this.NP));
                            optJSONObject.put("url", EW);
                            optJSONObject.put("fallback_url", EW2);
                            EW(optJSONObject, this.Mw.optJSONObject(this.NP));
                        }
                        EW(optJSONObject, ajb.EW().seu());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                ypP.EW("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    private void EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
        this.YB = optJSONObject;
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    this.YB.putOpt(next, com.bytedance.adsdk.ugeno.lc.NP.EW((String) this.YB.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.YB);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0008, code lost:
        if (r4 != 3) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean EW(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            goto L27
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.Jjt.EW(r6)
            if (r4 != 0) goto L26
            goto L27
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.Jjt.EW(r5)
            if (r4 != 0) goto L26
            goto L27
        L26:
            r0 = 1
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ypP.Zd.Zd.EW(int, java.lang.String, java.lang.String):boolean");
    }

    private void EW(JSONObject jSONObject, View view) {
        if (EW(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            com.bytedance.sdk.openadsdk.core.UtC.EW(EW(view), this.oIF instanceof Activity, jSONObject, this.dZO, this.seu, WDI.EW(this.seu), null, this.AJB);
        }
    }

    private Context EW(View view) {
        Activity EW = view != null ? com.bytedance.sdk.component.utils.NP.EW(view) : null;
        return EW == null ? this.oIF : EW;
    }
}
