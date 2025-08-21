package com.bytedance.adsdk.ugeno.seu.oA;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public class NP extends lc<EW> {
    private static final int JWZ = Color.parseColor("#FFC642");
    private static final int xPu = Color.parseColor("#e3e3e4");
    private float Do;
    private int EW;
    private int NP;
    private float TTc;
    private float aKF;

    public NP(Context context) {
        super(context);
        this.EW = JWZ;
        this.NP = xPu;
        this.Do = 4.0f;
        this.aKF = 20.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public EW Zd() {
        EW ew = new EW(this.lc);
        ew.EW(this);
        return ew;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        if (MsH()) {
            ((EW) this.bTk).EW(this.Do, this.EW, this.NP, this.aKF, (int) this.TTc);
        } else {
            ((EW) this.bTk).EW(this.Do, this.EW, this.NP, this.aKF, 5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1810866385:
                if (str.equals("highLightColor")) {
                    c = 0;
                    break;
                }
                break;
            case -1804390815:
                if (str.equals("lowLightColor")) {
                    c = 1;
                    break;
                }
                break;
            case 102102:
                if (str.equals("gap")) {
                    c = 2;
                    break;
                }
                break;
            case 3530753:
                if (str.equals(Format.Fields.SIZE)) {
                    c = 3;
                    break;
                }
                break;
            case 109264530:
                if (str.equals("score")) {
                    c = 4;
                    break;
                }
                break;
            case 490636047:
                if (str.equals("highlightColor")) {
                    c = 5;
                    break;
                }
                break;
            case 497111617:
                if (str.equals("lowlightColor")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
                this.EW = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case 1:
            case 6:
                this.NP = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2, xPu);
                return;
            case 2:
                this.TTc = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 3:
                this.aKF = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 20.0f);
                return;
            case 4:
                this.Do = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 4.0f);
                return;
            default:
                return;
        }
    }
}
