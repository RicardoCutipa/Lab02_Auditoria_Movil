package com.bytedance.sdk.openadsdk.core.ypP.lc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.dms;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.xW;
import com.bytedance.sdk.openadsdk.core.ypP.EW.NP;
import com.bytedance.sdk.openadsdk.core.ypP.lc.EW;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP implements dms, EW.InterfaceC0170EW {
    protected static int EW = 8;
    private final com.bytedance.sdk.openadsdk.core.ypP.oA.NP AJB;
    private float Jjt;
    private float Mw;
    private EW NP;
    private float PS;
    private long UtC;
    private float Wd;
    private com.bytedance.sdk.openadsdk.core.ypP.oA.EW YB;
    private final UtC Zd;
    private String bTk;
    private String dZO;
    private View dms;
    private long du;
    private boolean fg = true;
    private final Activity lc;
    private final com.bytedance.sdk.openadsdk.core.ypP.bTk.EW oA;
    private String oIF;
    private JSONObject seu;
    private String ypP;

    public NP(Activity activity, UtC utC, com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew, String str, com.bytedance.sdk.openadsdk.core.ypP.oA.NP np) {
        this.lc = activity;
        this.ypP = str;
        this.Zd = utC;
        this.AJB = np;
        this.oA = ew;
    }

    private void NP() {
        int ktR = this.Zd.ktR();
        if (ktR != 2 && ktR != 3) {
            if (ktR == 4) {
                oIF.EW(this.lc, this.Zd, this.ypP).Zd();
                return;
            } else if (ktR != 5) {
                return;
            } else {
                WDI.lc(this.lc, this.Zd.Jd());
                return;
            }
        }
        if (ktR == 3) {
            String eZ = this.Zd.eZ();
            if (!TextUtils.isEmpty(eZ) && eZ.contains("play.google.com/store")) {
                if (Zd.EW(this.lc, eZ, eZ.substring(eZ.indexOf("?id=") + 4), this.ypP, this.Zd)) {
                    return;
                }
            }
        }
        Activity activity = this.lc;
        UtC utC = this.Zd;
        int EW2 = WDI.EW(this.ypP);
        String str = this.ypP;
        xW.EW((Context) activity, utC, EW2, (PAGNativeAd) null, (PangleAd) null, str, oIF.EW(this.lc, this.Zd, str), true, 0);
    }

    public void EW() {
        if (this.Zd == null) {
            this.AJB.EW(1, "material is null", "net");
        } else if (this.oA == null) {
            this.AJB.EW(1, "material ugen template is null", "net");
        } else {
            this.NP = new EW(this.lc);
            this.dZO = this.oA.lc();
            this.bTk = this.oA.EW();
            this.oIF = this.oA.NP();
            this.seu = this.Zd.Xlf();
            this.AJB.EW(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
            com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.dZO, this.bTk, this.oIF, "", new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.ypP.lc.NP.1
                @Override // com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW
                public void EW(JSONObject jSONObject, String str) {
                    NP np = NP.this;
                    np.EW(jSONObject, np.seu);
                    NP.this.AJB.NP(str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW
                public void EW(int i, String str, String str2) {
                    NP.this.AJB.EW(i, str, str2);
                }
            });
        }
    }

    public void EW(View view) {
        this.dms = view;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.ypP.oA.EW ew) {
        this.YB = ew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONObject jSONObject, JSONObject jSONObject2) {
        this.NP.EW((EW.InterfaceC0170EW) this);
        this.NP.EW((dms) this);
        this.AJB.EW();
        this.NP.EW(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.ypP.oA.Zd() { // from class: com.bytedance.sdk.openadsdk.core.ypP.lc.NP.2
            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.Zd
            public void EW(int i, String str) {
                if (NP.this.AJB != null) {
                    NP.this.AJB.EW(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.Zd
            public void EW(lc<View> lcVar) {
                if (NP.this.AJB != null) {
                    NP.this.AJB.EW(lcVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.lc.EW.InterfaceC0170EW
    public void EW(AJB ajb) {
        String optString = ajb.lc().optString("type");
        optString.hashCode();
        char c = 65535;
        switch (optString.hashCode()) {
            case -314498168:
                if (optString.equals("privacy")) {
                    c = 0;
                    break;
                }
                break;
            case 94756344:
                if (optString.equals("close")) {
                    c = 1;
                    break;
                }
                break;
            case 1820422063:
                if (optString.equals("creative")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.lc == null || TextUtils.isEmpty(PS.Zd().xW())) {
                    return;
                }
                TTWebsiteActivity.EW(this.lc, this.Zd, this.ypP);
                return;
            case 1:
                com.bytedance.sdk.openadsdk.core.ypP.oA.EW ew = this.YB;
                if (ew != null) {
                    ew.NP();
                    return;
                }
                return;
            case 2:
                if (this.lc == null || this.Zd == null) {
                    return;
                }
                NP();
                Activity activity = this.lc;
                if (activity instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.NP) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.Zd.NP) activity).Zd();
                }
                EW(ajb, this.Zd);
                return;
            default:
                return;
        }
    }

    private void EW(AJB ajb, UtC utC) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.Wd);
            jSONObject.put("down_y", this.Jjt);
            jSONObject.put("down_time", this.UtC);
            jSONObject.put("up_x", this.Mw);
            jSONObject.put("up_y", this.PS);
            jSONObject.put("up_time", this.du);
            View seu = ajb.EW().seu();
            int i = 1;
            if (seu != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                seu.getLocationOnScreen(iArr);
                jSONObject2.put("width", seu.getWidth());
                jSONObject2.put("height", seu.getHeight());
                jSONObject2.put("left", iArr[0]);
                jSONObject2.put(VerticalAlignment.TOP, iArr[1]);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.dms;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.dms.getWidth());
                jSONObject.put("button_height", this.dms.getHeight());
            }
            View findViewById = this.lc.findViewById(16908290);
            if (findViewById != null) {
                int[] iArr3 = new int[2];
                findViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", findViewById.getWidth());
                jSONObject.put("height", findViewById.getHeight());
            }
            jSONObject.put("click_area_type", ajb.EW().DF());
            jSONObject.put("brick_id", ajb.EW().nY());
            jSONObject.put("endcard_id", this.bTk);
            jSONObject.put("click_scence", 2);
            if (!this.fg) {
                i = 2;
            }
            jSONObject.put("user_behavior_type", i);
            com.bytedance.sdk.openadsdk.core.ypP.oA.EW ew = this.YB;
            if (ew != null) {
                jSONObject.put("endcard_type", ew.EW());
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, this.ypP, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.dms
    public void EW(lc lcVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.UtC = System.currentTimeMillis();
            this.Wd = motionEvent.getRawX();
            this.Jjt = motionEvent.getRawY();
            this.fg = true;
        } else if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.Wd) >= EW || Math.abs(motionEvent.getRawY() - this.Jjt) >= EW) {
                this.fg = false;
            }
        } else {
            this.Mw = motionEvent.getRawX();
            this.PS = motionEvent.getRawY();
            if (Math.abs(this.Mw - this.Wd) >= EW || Math.abs(this.PS - this.Jjt) >= EW) {
                this.fg = false;
            }
            this.du = System.currentTimeMillis();
        }
    }
}
