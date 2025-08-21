package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.seu;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends com.bytedance.adsdk.ugeno.NP.EW<com.bytedance.adsdk.ugeno.bTk.NP> {
    private boolean Do;
    private float Ig;
    private float JWZ;
    private com.bytedance.adsdk.ugeno.NP.lc Me;
    private String NP;
    private int Pfm;
    private float Qz;
    private float TTc;
    private float TgP;
    private boolean Ws;
    private float YeO;
    private int ZdT;
    private boolean aKF;
    private JSONArray tKy;
    private String xPu;

    public NP(Context context) {
        super(context);
        this.Do = true;
        this.aKF = true;
        this.TTc = 0.0f;
        this.JWZ = 2000.0f;
        this.xPu = "normal";
        this.Ws = true;
        this.ZdT = Color.parseColor("#666666");
        this.Pfm = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        JSONArray jSONArray = this.tKy;
        if (jSONArray != null && jSONArray.length() > 0) {
            ((com.bytedance.adsdk.ugeno.bTk.NP) this.bTk).Zd((int) this.Ig).oA((int) this.YeO).bTk((int) this.Qz).NP(this.Ws).NP(this.Pfm).lc(this.ZdT).EW(this.xPu).lc(this.Do).EW(this.TgP).EW(this.aKF).EW((int) this.JWZ).NP(this.Ws);
            for (int i = 0; i < this.tKy.length(); i++) {
                seu seuVar = new seu(this.lc);
                seuVar.EW(this.Prr);
                com.bytedance.adsdk.ugeno.NP.lc<View> NP = seuVar.NP(this.Me.PVN(), null);
                seuVar.NP(this.tKy.optJSONObject(i));
                ((com.bytedance.adsdk.ugeno.bTk.NP) this.bTk).EW((com.bytedance.adsdk.ugeno.bTk.NP) NP);
            }
            if (this.aKF) {
                ((com.bytedance.adsdk.ugeno.bTk.NP) this.bTk).EW();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public View Zd() {
        com.bytedance.adsdk.ugeno.bTk.NP np = new com.bytedance.adsdk.ugeno.bTk.NP(this.lc);
        this.bTk = np;
        np.EW((lc) this);
        return this.bTk;
    }

    public void EW(com.bytedance.adsdk.ugeno.bTk.lc lcVar) {
        T t = this.bTk;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.bTk.NP) t).setOnPageChangeListener(lcVar);
        }
    }

    public void EW(int i) {
        T t = this.bTk;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.bTk.NP) t).seu(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.Me = lcVar;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1657957217:
                if (str.equals("delayStart")) {
                    c = 0;
                    break;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    c = 1;
                    break;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    c = 2;
                    break;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    c = 3;
                    break;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    c = 4;
                    break;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    c = 5;
                    break;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    c = 6;
                    break;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c = 7;
                    break;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    c = '\b';
                    break;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    c = '\t';
                    break;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    c = '\n';
                    break;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    c = 11;
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = '\f';
                    break;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.TTc = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 1:
                this.ZdT = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case 2:
                this.Qz = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 3:
                this.xPu = str2;
                return;
            case 4:
                this.NP = str2;
                return;
            case 5:
                this.Ws = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, true);
                return;
            case 6:
                this.YeO = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 7:
                this.Do = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, true);
                return;
            case '\b':
                this.JWZ = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 500.0f);
                return;
            case '\t':
                this.TgP = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 1.0f);
                return;
            case '\n':
                this.Ig = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 11:
                this.Pfm = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case '\f':
                this.aKF = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, true);
                return;
            case '\r':
                this.tKy = com.bytedance.adsdk.ugeno.oIF.NP.EW(str2, (JSONArray) null);
                return;
            default:
                return;
        }
    }
}
