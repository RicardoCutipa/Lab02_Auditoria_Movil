package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.Mw;
import com.bytedance.sdk.openadsdk.core.seu.Wd;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.seu.fH;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends du {
    public static float EW = 100.0f;
    Wd NP;
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW Zd;
    Mw lc;

    public NP(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew, AdSlot adSlot, String str) {
        super(ew.uZU, ew.NP, adSlot, str, ew.oKp, !ew.yh);
        this.Zd = ew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        if (wd == null) {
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
                    Mw.addView(this.ypP, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.ypP.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(lc3, lc4);
            }
            layoutParams2.width = lc3;
            layoutParams2.height = lc4;
            layoutParams2.topMargin = lc2;
            layoutParams2.leftMargin = lc;
            layoutParams2.setMarginStart(lc);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.ypP.setLayoutParams(layoutParams2);
        }
    }

    private void oIF() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.NP.lc() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.NP.1
            @Override // com.bytedance.sdk.component.adexpress.NP.lc
            public boolean EW(ViewGroup viewGroup, int i) {
                try {
                    ((du) viewGroup).ypP();
                    NP.this.lc = new Mw(viewGroup.getContext());
                    NP np = NP.this;
                    np.lc.EW(((du) np).YB, (du) viewGroup, NP.this.Zd.vWG);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public int Zd() {
        Wd wd = this.NP;
        if (wd != null) {
            return wd.Zd();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public void bTk() {
        this.Wd = true;
        this.ypP = new FrameLayout(this.dZO);
        if (!com.bytedance.sdk.openadsdk.core.ypP.lc.EW(this.YB) && !com.bytedance.sdk.openadsdk.core.ypP.lc.NP(this.YB)) {
            addView(this.ypP, new FrameLayout.LayoutParams(-1, -1));
        }
        super.bTk();
        com.bytedance.sdk.component.seu.Zd webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        oIF();
    }

    public View getBackupContainerBackgroundView() {
        if (dms()) {
            return this.lc.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        if (dms()) {
            return this.lc.getVideoContainer();
        }
        return this.ypP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void oA() {
        Wd wd = this.NP;
        if (wd != null) {
            wd.oA();
        }
    }

    public void setExpressVideoListenerProxy(Wd wd) {
        this.NP = wd;
    }

    public void NP(final com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        if (wd == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.NP.2
            @Override // java.lang.Runnable
            public void run() {
                NP.this.lc(wd);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.Jjt
    public void EW(com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd, com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        this.MsH = zd;
        UtC utC = this.YB;
        if (utC != null && utC.PKB()) {
            super.EW(zd, wd);
            return;
        }
        if (zd instanceof fH) {
            fH fHVar = (fH) zd;
            if (fHVar.Mw() != null) {
                fHVar.Mw().EW((Wd) this);
            }
        }
        if (wd != null && wd.lc()) {
            NP(wd);
        }
        super.EW(zd, wd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void NP() {
        Wd wd = this.NP;
        if (wd != null) {
            wd.NP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void NP(int i) {
        Wd wd = this.NP;
        if (wd != null) {
            wd.NP(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public boolean EW(com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        UtC utC = this.YB;
        if ((utC instanceof com.bytedance.sdk.openadsdk.core.model.du) && ((com.bytedance.sdk.openadsdk.core.model.du) utC).FD() && wd.lc() && wd.NP() == 1) {
            return false;
        }
        return super.EW(wd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(String str, JSONObject jSONObject) {
        super.EW(str, jSONObject);
        Wd wd = this.NP;
        if (wd != null) {
            wd.EW(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(boolean z) {
        Wd wd = this.NP;
        if (wd != null) {
            wd.EW(z);
        }
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW() {
        Wd wd = this.NP;
        if (wd != null) {
            wd.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i) {
        Wd wd = this.NP;
        if (wd != null) {
            wd.EW(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.dZO
    public void EW(View view, int i, com.bytedance.sdk.component.adexpress.lc lcVar) {
        if (i != -1 && lcVar != null && i == 3) {
            oA();
        } else {
            super.EW(view, i, lcVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public long lc() {
        Wd wd = this.NP;
        if (wd != null) {
            return wd.lc();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i, String str) {
        Wd wd = this.NP;
        if (wd != null) {
            wd.EW(i, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du
    public oA.EW lc(int i) {
        com.bytedance.sdk.openadsdk.activity.bTk btk;
        oA.EW lc = super.lc(i);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.Zd;
        if (ew.yh && (btk = ew.chG) != null) {
            lc.NP = btk.seu;
        }
        return lc;
    }
}
