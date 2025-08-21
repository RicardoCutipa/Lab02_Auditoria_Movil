package com.bytedance.sdk.openadsdk.mediation.Zd.dZO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.NP;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.bTk;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.lc.lc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW, bTk {
    private lc EW;
    private com.bytedance.sdk.openadsdk.mediation.NP.lc NP;
    private InterfaceC0181EW Zd;
    private NP lc;
    private boolean oA = false;
    private AtomicBoolean bTk = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0181EW {
        void EW();

        void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew);
    }

    public EW(lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, InterfaceC0181EW interfaceC0181EW) {
        this.EW = lcVar;
        this.NP = lcVar2;
        this.Zd = interfaceC0181EW;
    }

    private void du() {
        ((PAGMNativeAd) this.EW.EW()).pagmNativeAdCallback = new NP() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                String str;
                if (EW.this.lc != null) {
                    EW.this.lc.onAdClicked();
                }
                if (Wd.EW(EW.this.EW)) {
                    str = Wd.NP(Thread.currentThread().getStackTrace());
                } else {
                    str = null;
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(EW.this.EW, EW.this.NP, 0, str, EW.this.EW.Zd());
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (EW.this.lc != null) {
                    EW.this.lc.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (EW.this.lc != null) {
                    EW.this.lc.onAdReturnRevenue(hashMap);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (EW.this.lc != null) {
                    EW.this.lc.onAdShowFailed(pAGMErrorModel);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                String str;
                EW.this.oA = true;
                if (EW.this.lc != null) {
                    if (EW.this.EW != null && "admob_m".equals(EW.this.EW.du())) {
                        if (!EW.this.bTk.get()) {
                            EW.this.bTk.set(true);
                        }
                    }
                    EW.this.lc.onAdShowed();
                }
                if (EW.this.NP != null && EW.this.EW != null) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(EW.this.NP.Jjt(), "show_listen") + "adSlotId:" + EW.this.EW.rkJ() + ", Ad Type: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(EW.this.EW.fH()));
                    dms EW = dms.EW();
                    StringBuilder sb = new StringBuilder();
                    sb.append(EW.this.NP.Jjt());
                    EW.oIF(sb.toString());
                    dms EW2 = dms.EW();
                    EW2.NP(EW.this.NP.Jjt());
                    YB EW3 = YB.EW();
                    EW3.NP(EW.this.NP.Jjt(), EW.this.EW.rkJ());
                    ypP EW4 = ypP.EW();
                    EW4.NP(EW.this.NP.Jjt(), EW.this.EW.rkJ());
                }
                EW.this.Zd.EW(EW.this);
                if (Wd.EW(EW.this.EW)) {
                    str = Wd.NP(Thread.currentThread().getStackTrace());
                } else {
                    str = null;
                }
                boolean lc = EW.this.EW.lc();
                if (!lc) {
                    com.bytedance.sdk.openadsdk.mediation.Zd.AJB.NP.EW().EW(EW.this.EW.eZ(), EW.this.EW.MsH());
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(EW.this.EW, EW.this.NP, 0, str, lc);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    @Nullable
    public Zd AJB() {
        if (this.EW == null || !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().MsH()) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(this.EW, false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public View Jjt() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.Gx();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String Mw() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.Dz();
        }
        return "undefined";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String PS() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.oKG();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String UtC() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.ds();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public void Wd() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.QK();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public int YB() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.rHn();
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String bTk() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.Zw();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String dZO() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.rkJ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public boolean dms() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.vWG();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    @Deprecated
    public View oIF() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.eUA();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    @Nullable
    public Zd seu() {
        lc lcVar = this.EW;
        if (lcVar != null && this.oA) {
            return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(lcVar, true);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public Map<String, Object> ypP() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.yh();
        }
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public lc NP() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String Zd() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.Jd();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String lc() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.FEW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public String oA() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return lcVar.vx();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public boolean EW() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.EW);
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(arrayList, (List<lc>) null, (List<lc>) null, this.NP, com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(this.EW));
        lc lcVar2 = this.EW;
        if (lcVar2 == null || (lcVar = this.NP) == null) {
            return false;
        }
        return lcVar2.Mw(lcVar.Jjt());
    }

    public void EW(boolean z) {
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.EW(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public void EW(NP np) {
        this.lc = np;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW
    public void EW(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, PAGMViewBinder pAGMViewBinder) {
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(this.NP, com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(this.EW));
        if (this.EW != null) {
            du();
            this.EW.EW(context, viewGroup, list, list2, null, pAGMViewBinder);
            InterfaceC0181EW interfaceC0181EW = this.Zd;
            if (interfaceC0181EW != null) {
                interfaceC0181EW.EW();
            }
            EW(this.EW);
            lc lcVar = this.EW;
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, this.NP, lcVar.NP());
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW((List<lc>) null, this.NP);
    }

    public void EW(lc lcVar) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Uo()) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, this.NP, Wd.EW(Thread.currentThread().getStackTrace()), 2);
        }
    }
}
