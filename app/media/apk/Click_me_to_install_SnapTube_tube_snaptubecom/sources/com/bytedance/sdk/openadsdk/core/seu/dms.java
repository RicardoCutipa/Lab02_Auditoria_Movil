package com.bytedance.sdk.openadsdk.core.seu;

import com.bytedance.sdk.openadsdk.utils.MP;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms implements com.bytedance.adsdk.ugeno.core.Jjt, com.bytedance.sdk.component.adexpress.NP.seu {
    private final com.bytedance.sdk.openadsdk.Zd.Zd.oA EW;
    private final String NP;
    private final String Zd;
    private final com.bytedance.sdk.openadsdk.core.model.UtC lc;
    private long oA;

    public dms(com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str2) {
        this.EW = oAVar;
        this.NP = str;
        this.Zd = str2;
        this.lc = utC;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void AJB() {
        this.EW.NP();
    }

    public void YB() {
        this.EW.YB();
        this.EW.ypP();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void Zd() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void bTk(int i) {
        final String str;
        if (i == 3) {
            this.EW.oIF("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.EW.oIF("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.EW.EW(true);
        MP.NP(new com.bytedance.sdk.component.dZO.dZO("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.seu.dms.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.Zd.lc.NP(dms.this.lc, dms.this.NP, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void dZO() {
        this.EW.Wd();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void lc(int i) {
        if (i == 3) {
            this.EW.Zd("dynamic_sub_analysis2_end");
        } else {
            this.EW.Zd("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void oA() {
        this.EW.NP();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void oIF() {
        this.EW.EW(true);
        this.EW.dms();
        MP.NP(new com.bytedance.sdk.component.dZO.dZO("native_success") { // from class: com.bytedance.sdk.openadsdk.core.seu.dms.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.Zd.lc.NP(dms.this.lc, dms.this.NP, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void seu() {
        this.EW.Jjt();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void EW(boolean z) {
        this.EW.EW(z ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void NP(int i) {
        if (i == 3) {
            this.EW.Zd("dynamic_sub_analysis2_start");
        } else {
            this.EW.Zd("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void Zd(int i) {
        if (i == 3) {
            this.EW.Zd("dynamic_sub_render2_start");
        } else {
            this.EW.Zd("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void oA(int i) {
        if (i == 3) {
            this.EW.Zd("dynamic_sub_render2_end");
        } else {
            this.EW.Zd("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void EW(int i, String str) {
        this.EW.EW(i, str);
        YB.EW("Web", i, str, this.NP, this.Zd, this.lc);
    }

    @Override // com.bytedance.adsdk.ugeno.core.Jjt
    public void lc() {
        this.EW.oA("ugen_sub_render_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.Jjt
    public void NP() {
        this.EW.oA("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void EW(int i) {
        this.oA = System.currentTimeMillis();
        if (i == 3) {
            this.EW.lc("dynamic_render2_start");
        } else {
            this.EW.lc("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void bTk() {
        this.EW.lc();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.seu
    public void EW(int i, int i2, String str, boolean z) {
        if (!z) {
            this.EW.EW(true);
        }
        if (i == 3) {
            this.EW.NP(i2, "dynamic_render2_error");
        } else {
            this.EW.NP(i2, "dynamic_render_error");
        }
        YB.EW("NDR", i2, str, this.NP, this.Zd, this.lc);
    }

    @Override // com.bytedance.adsdk.ugeno.core.Jjt
    public void EW() {
        this.EW.oA("ugen_render_start");
        this.EW.oA("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.Jjt
    public void EW(com.bytedance.adsdk.ugeno.core.Wd wd) {
        if (wd.EW() == 0) {
            this.EW.oA("ugen_sub_render_end");
            this.EW.bTk("ugen_render_success");
        } else {
            this.EW.lc(wd.EW(), "ugen_render_error");
            YB.EW("UGen", wd.EW(), wd.NP(), this.NP, this.Zd, this.lc);
        }
        this.EW.EW(true);
    }
}
