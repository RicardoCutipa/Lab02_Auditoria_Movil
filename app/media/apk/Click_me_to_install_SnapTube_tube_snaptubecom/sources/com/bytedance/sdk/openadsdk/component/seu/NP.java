package com.bytedance.sdk.openadsdk.component.seu;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.seu.fH;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import o.ui9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends du {
    boolean EW;
    private ui9.a KW;
    private final com.bytedance.sdk.openadsdk.component.EW NP;
    private final com.bytedance.sdk.openadsdk.component.dZO.EW Zd;
    private com.bytedance.sdk.openadsdk.component.bTk.EW bTk;
    private final com.bytedance.sdk.openadsdk.component.bTk.NP lc;
    private com.bytedance.sdk.openadsdk.component.dZO.lc oA;
    private FrameLayout oIF;

    public NP(@NonNull Context context, UtC utC, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.EW ew, com.bytedance.sdk.openadsdk.component.bTk.NP np, com.bytedance.sdk.openadsdk.component.dZO.EW ew2) {
        super(context, utC, adSlot, str, true, true);
        this.EW = true;
        this.NP = ew;
        this.lc = np;
        this.Zd = ew2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(Wd wd) {
        if (wd == null) {
            return;
        }
        if (wd.EW() != null) {
            if (this.EW) {
                wd.EW().setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.bTk, 1);
                ((FrameLayout) wd.EW()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) wd.EW();
                this.oIF = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.EW = false;
                return;
            }
            return;
        }
        double bTk = wd.bTk();
        double oIF = wd.oIF();
        double dZO = wd.dZO();
        double seu = wd.seu();
        int lc = jio.lc(this.dZO, (float) bTk);
        int lc2 = jio.lc(this.dZO, (float) oIF);
        int lc3 = jio.lc(this.dZO, (float) dZO);
        int lc4 = jio.lc(this.dZO, (float) seu);
        if ((seu != 0.0d && dZO != 0.0d) || this.MsH.lc() == 7 || this.MsH.lc() == 10) {
            if ((this.MsH.lc() == 7 || this.MsH.lc() == 10) && (wd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.NP)) {
                FrameLayout Mw = ((com.bytedance.sdk.openadsdk.core.ypP.Zd.NP) wd).Mw();
                if (Mw != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    Mw.addView(this.oIF, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.oIF.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(lc3, lc4);
            }
            layoutParams2.width = lc3;
            layoutParams2.height = lc4;
            layoutParams2.topMargin = lc2;
            layoutParams2.leftMargin = lc;
            layoutParams2.setMarginStart(lc);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.oIF.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i, String str) {
    }

    public void NP(final Wd wd) {
        if (wd == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.seu.NP.1
            @Override // java.lang.Runnable
            public void run() {
                NP.this.lc(wd);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public int Zd() {
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar = this.oA;
        if (lcVar != null && lcVar.bTk()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar2 = this.oA;
        if (lcVar2 != null && lcVar2.oA()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar3 = this.oA;
        if (lcVar3 != null && lcVar3.Zd()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar4 = this.oA;
        if (lcVar4 != null && lcVar4.NP()) {
            return 4;
        }
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar5 = this.oA;
        if (lcVar5 == null || !lcVar5.lc()) {
            return 3;
        }
        return 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public void bTk() {
        this.Wd = true;
        this.oIF = new FrameLayout(this.dZO);
        if (!com.bytedance.sdk.openadsdk.core.ypP.lc.EW(this.YB) && !com.bytedance.sdk.openadsdk.core.ypP.lc.NP(this.YB)) {
            addView(this.oIF, new FrameLayout.LayoutParams(-1, -1));
        }
        super.bTk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public int getDynamicShowType() {
        if (this.MsH == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.oIF.EW.EW(this.YB, PS.Zd().oIF(String.valueOf(this.YB.KO())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void oA() {
        com.bytedance.sdk.openadsdk.component.bTk.EW ew = this.bTk;
        if (ew != null) {
            ew.NP(this);
        }
    }

    public void setExpressVideoListenerProxy(ui9.a aVar) {
        this.KW = aVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.bTk.EW ew) {
        this.bTk = ew;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.dZO.lc lcVar) {
        this.oA = lcVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void NP() {
        super.NP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.Jjt
    public void EW(com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd, Wd wd) {
        this.MsH = zd;
        if (zd instanceof fH) {
            fH fHVar = (fH) zd;
            if (fHVar.Mw() != null) {
                fHVar.Mw().EW((com.bytedance.sdk.openadsdk.core.seu.Wd) this);
            }
        }
        if (wd != null && wd.lc()) {
            NP(wd);
        }
        super.EW(zd, wd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW() {
        com.bytedance.sdk.openadsdk.component.bTk.EW ew = this.bTk;
        if (ew != null) {
            ew.EW(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i) {
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar = this.oA;
        if (lcVar == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                lcVar.oIF();
                this.lc.Zd();
                return;
            } else if (i == 3) {
                lcVar.dZO();
                this.lc.lc();
                return;
            } else if (i == 4) {
                lcVar.seu();
                return;
            } else if (i != 5) {
                return;
            }
        }
        if (lcVar.Zd() || this.oA.oA()) {
            return;
        }
        this.oA.EW(getVideoFrameLayout(), this.NP, this.YB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.dZO
    public void EW(View view, int i, com.bytedance.sdk.component.adexpress.lc lcVar) {
        if (i != -1 && lcVar != null && i == 3) {
            oA();
        } else {
            super.EW(view, i, lcVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public void EW(dms.EW ew) {
        ew.oA(com.bytedance.sdk.openadsdk.component.oIF.EW.NP());
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public void EW(JSONObject jSONObject) {
        UtC utC = this.YB;
        boolean z = utC != null && utC.rkJ() == 0;
        UtC utC2 = this.YB;
        com.bytedance.sdk.openadsdk.component.oIF.EW.EW(jSONObject, utC2 != null ? utC2.KO() : 0, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public long lc() {
        return this.Zd.NP();
    }
}
