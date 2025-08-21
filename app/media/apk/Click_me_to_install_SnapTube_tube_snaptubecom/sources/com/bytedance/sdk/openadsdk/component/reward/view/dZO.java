package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.Wd;
import com.bytedance.sdk.openadsdk.utils.jio;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW AJB;
    com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk EW;
    Handler NP;
    private boolean YB;
    private final Activity bTk;
    private final String dZO;
    private final UtC oIF;
    private NP seu;
    boolean lc = false;
    boolean Zd = false;
    boolean oA = false;

    public dZO(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.AJB = ew;
        this.bTk = ew.uZU;
        this.oIF = ew.NP;
        this.dZO = ew.oA;
    }

    public void AJB() {
        NP np = this.seu;
        if (np == null) {
            return;
        }
        np.dZO();
    }

    public void EW(AdSlot adSlot) {
        if (this.oA) {
            return;
        }
        this.oA = true;
        this.seu = new NP(this.AJB, adSlot, this.dZO);
    }

    public FrameLayout NP() {
        NP np = this.seu;
        if (np != null) {
            FrameLayout videoFrameLayout = np.getVideoFrameLayout();
            if (this.seu.dms()) {
                ypP();
            }
            return videoFrameLayout;
        }
        return null;
    }

    public void YB() {
        NP np = this.seu;
        if (np == null) {
            return;
        }
        np.seu();
        this.seu.AJB();
    }

    public boolean Zd() {
        return this.Zd;
    }

    public void bTk() {
        if (this.YB) {
            return;
        }
        this.YB = true;
        NP np = this.seu;
        if (np != null) {
            np.YB();
        }
        Handler handler = this.NP;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public boolean dZO() {
        NP np = this.seu;
        if (np == null) {
            return false;
        }
        return np.dms();
    }

    public boolean lc() {
        return this.lc;
    }

    public Handler oA() {
        if (this.NP == null) {
            this.NP = new Handler(Looper.getMainLooper());
        }
        return this.NP;
    }

    public void oIF() {
        NP np = this.seu;
        if (np != null) {
            np.AJB();
        }
    }

    public int seu() {
        NP np = this.seu;
        if (np != null) {
            return np.getDynamicShowType();
        }
        return 0;
    }

    public void ypP() {
        if (UtC.oA(this.oIF) && this.oIF.MsH() == 3 && this.oIF.KW() == 0) {
            try {
                if (this.oIF.Prr() == 1) {
                    int lc = jio.lc(PS.EW(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.seu.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = lc;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public NP EW() {
        return this.seu;
    }

    public void EW(boolean z) {
        this.lc = z;
    }

    public void NP(boolean z) {
        this.Zd = z;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.seu.seu seuVar, com.bytedance.sdk.openadsdk.core.seu.dZO dzo) {
        UtC utC;
        if (this.seu == null || (utC = this.oIF) == null) {
            return;
        }
        this.EW = EW(utC);
        seuVar.EW(this.seu);
        seuVar.EW(this.EW);
        this.seu.setClickListener(seuVar);
        dzo.EW((View) this.seu);
        dzo.EW(this.EW);
        this.seu.setClickCreativeListener(dzo);
    }

    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk EW(UtC utC) {
        if (utC.ktR() == 4) {
            return com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.bTk, utC, this.dZO);
        }
        return null;
    }

    public void EW(Wd wd) {
        NP np = this.seu;
        if (np == null) {
            return;
        }
        np.setExpressVideoListenerProxy(wd);
    }

    public void EW(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        NP np = this.seu;
        if (np == null) {
            return;
        }
        np.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public JSONObject EW(JSONObject jSONObject) {
        NP np = this.seu;
        if (np != null) {
            return np.EW(jSONObject, this.AJB.NP);
        }
        return null;
    }

    public void EW(int i, boolean z) {
        NP np = this.seu;
        if (np != null) {
            np.EW(i, z, false);
        }
    }

    public void EW(int i, String str) {
        NP np = this.seu;
        if (np != null) {
            np.NP(i, str);
        }
    }
}
