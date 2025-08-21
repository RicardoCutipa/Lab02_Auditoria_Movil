package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk {
    private final EW EW;

    public bTk(EW ew) {
        this.EW = ew;
    }

    public void EW(float[] fArr, final com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, final com.bytedance.sdk.openadsdk.component.reward.NP.NP np2) {
        FrameLayout.LayoutParams layoutParams;
        com.bytedance.sdk.openadsdk.activity.bTk btk;
        com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo;
        Arrays.toString(fArr);
        this.EW.XiW.EW(new AdSlot.Builder().setCodeId(String.valueOf(this.EW.NP.KO())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build());
        EW ew = this.EW;
        Wd wd = ew.WDI;
        if (wd != null && (dzo = ew.XiW) != null) {
            wd.EW(dzo.EW());
        }
        this.EW.XiW.EW(new com.bytedance.sdk.openadsdk.core.seu.Wd() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.1
            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void EW(boolean z) {
                if (bTk.this.EW.oKp != z) {
                    bTk.this.EW.WDI.oA();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void NP() {
                if (bTk.this.EW.Uo == null || bTk.this.EW.Uo.AJB() == null) {
                    return;
                }
                bTk.this.EW.Uo.AJB().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public int Zd() {
                if (bTk.this.EW.XiW.lc()) {
                    return 4;
                }
                if (bTk.this.EW.XiW.Zd()) {
                    return 5;
                }
                if (bTk.this.EW.rHn.oA()) {
                    return 1;
                }
                if (bTk.this.EW.rHn.NP()) {
                    return 2;
                }
                bTk.this.EW.rHn.Zd();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public long lc() {
                return bTk.this.EW.rHn.dZO();
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void oA() {
                bTk.this.EW.nY.EW(np2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void EW() {
                bTk.this.EW.WDI.Zd();
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void NP(int i) {
                bTk.this.EW.vx = i;
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void EW(String str, JSONObject jSONObject) {
                if (bTk.this.EW == null || bTk.this.EW.qcH == null) {
                    return;
                }
                bTk.this.EW.qcH.EW(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void EW(int i) {
                if (i != 1) {
                    if (i == 2) {
                        bTk.this.EW.rHn.XiW();
                        return;
                    } else if (i == 3) {
                        bTk.this.EW.rHn.EW(np);
                        return;
                    } else if (i == 4) {
                        bTk.this.EW.rHn.ypP();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (bTk.this.EW.rHn.NP() || bTk.this.EW.rHn.Zd()) {
                    return;
                }
                np.EW(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.seu.Wd
            public void EW(int i, String str) {
                bTk.this.EW.rHn.EW(i, str);
            }
        });
        this.EW.XiW.EW(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (bTk.this.EW != null && bTk.this.EW.NP != null && bTk.this.EW.NP.TgP()) {
                    np.c_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                if (!bTk.this.EW.NP.PKB()) {
                    bTk.this.EW.MP.EW(true);
                    bTk.this.EW.MP.oA();
                }
                bTk.this.EW.XiW.oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        np2.EW(false, false, false, 90);
                    }
                });
                bTk.this.EW.Uo.dms();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (rHn.UtC(bTk.this.EW.NP)) {
                    return;
                }
                if (!bTk.this.EW.NP.PKB()) {
                    if (bTk.this.EW.XiW.dZO()) {
                        np2.EW(true);
                        bTk.this.EW.rHn.Zd(false);
                    } else {
                        bTk.this.EW.rHn.Zd(true);
                    }
                    bTk.this.EW.Uo.EW(8);
                    bTk.this.EW.MP.EW(true);
                    bTk.this.EW.MP.oA();
                    if (bTk.this.EW.XiW.dZO()) {
                        bTk.this.EW.XiW.NP().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        np2.EW(bTk.this.EW.Uo.bTk());
                    } else if (bTk.this.EW.NP.kso() != null && np2.EW()) {
                        bTk.this.EW.Zw = true;
                    }
                }
                np2.XiW();
                if (np2 instanceof com.bytedance.sdk.openadsdk.component.reward.NP.oA) {
                    com.bytedance.sdk.openadsdk.component.reward.NP.oA.EW(bTk.this.EW.NP, bTk.this.EW.XiW.dZO(), bTk.this.EW.oA);
                    if (!bTk.this.EW.XiW.dZO()) {
                        bTk.this.EW.qcH.bTk();
                    }
                }
                bTk.this.EW.Uo.dms();
            }
        });
        EW ew2 = this.EW;
        Activity activity = ew2.uZU;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = ew2.NP;
        String str = ew2.oA;
        com.bytedance.sdk.openadsdk.core.seu.seu seuVar = new com.bytedance.sdk.openadsdk.core.seu.seu(activity, utC, str, WDI.EW(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.3
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                super.EW(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        seuVar.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.4
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                np.c_();
            }
        });
        HashMap hashMap = new HashMap();
        if (rHn.UtC(this.EW.NP)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        EW ew3 = this.EW;
        if (ew3.yh && (btk = ew3.chG) != null) {
            hashMap.put("ad_show_order", Integer.valueOf(btk.seu + 1));
        }
        seuVar.EW(hashMap);
        EW ew4 = this.EW;
        Activity activity2 = ew4.uZU;
        com.bytedance.sdk.openadsdk.core.model.UtC utC2 = ew4.NP;
        String str2 = ew4.oA;
        com.bytedance.sdk.openadsdk.core.seu.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.seu.dZO(activity2, utC2, str2, WDI.EW(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.5
            @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(IntentUtil.DURATION, Long.valueOf(bTk.this.EW.rHn.oIF()));
                EW(hashMap2);
                super.EW(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        dzo2.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.bTk.6
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                np.c_();
            }
        });
        HashMap hashMap2 = new HashMap();
        if (rHn.UtC(this.EW.NP)) {
            hashMap2.put("click_scence", 3);
        } else {
            hashMap2.put("click_scence", 1);
        }
        dzo2.EW(hashMap2);
        this.EW.XiW.EW(seuVar, dzo2);
        if (this.EW.NP.PKB()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else if (com.bytedance.sdk.openadsdk.core.ypP.lc.EW(this.EW.NP.rkJ())) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        this.EW.Uo.bTk().addView(this.EW.XiW.EW(), layoutParams);
        if (!this.EW.XiW.dZO()) {
            np2.EW(false);
        }
        this.EW.XiW.YB();
    }
}
