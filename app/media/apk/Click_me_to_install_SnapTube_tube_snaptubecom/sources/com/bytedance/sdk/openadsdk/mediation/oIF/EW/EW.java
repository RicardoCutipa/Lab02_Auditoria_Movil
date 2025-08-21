package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class EW {
    private final String AJB;
    private com.bytedance.sdk.openadsdk.mediation.NP Wd;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW bTk;
    private final Context dZO;
    private final PAGInterstitialRequest oIF;
    private final String seu;
    private static ConcurrentHashMap<String, EW> EW = new ConcurrentHashMap<>();
    private static int NP = 0;
    private static int lc = 1;
    private static int Zd = 2;
    private static int oA = 3;
    private final AtomicBoolean YB = new AtomicBoolean(false);
    private final AtomicInteger ypP = new AtomicInteger(0);
    private final List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc> dms = new ArrayList();

    public EW(PAGInterstitialRequest pAGInterstitialRequest, Context context, String str, String str2) {
        this.oIF = pAGInterstitialRequest;
        this.dZO = context;
        this.seu = str;
        this.AJB = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc> bTk() {
        List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc> asList;
        synchronized (this.dms) {
            asList = Arrays.asList(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc[this.dms.size()]);
            Collections.copy(asList, this.dms);
            this.dms.clear();
        }
        return asList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oIF() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.EW.3
            @Override // java.lang.Runnable
            public void run() {
                EW.this.EW(false, (com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc) null);
            }
        });
    }

    private void NP(boolean z, final com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew;
        this.ypP.set(lc);
        final com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew2 = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW(this.dZO, this.seu);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.oIF.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        ew2.EW(new Zd.EW().EW(0.5f).lc(true).lc(this.AJB).EW("publisher_bundle", this.oIF.getNetworkExtrasBundle()).lc(this.oIF.getMuteStatus()).EW(hashMap).Zd(z).Zd((z || (ew = this.bTk) == null) ? "" : ew.AJB()).EW(), new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.EW.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew3) {
                EW.this.ypP.set(EW.NP);
                List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc> bTk = EW.this.bTk();
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar2 = lcVar;
                if (lcVar2 != null) {
                    lcVar2.EW(ew3);
                }
                for (com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar3 : bTk) {
                    lcVar3.EW(ew3);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW() {
                EW.this.ypP.set(EW.Zd);
                EW.this.bTk = ew2;
                List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc> bTk = EW.this.bTk();
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar2 = lcVar;
                if (lcVar2 != null) {
                    lcVar2.EW();
                }
                for (com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar3 : bTk) {
                    lcVar3.EW();
                }
            }
        });
    }

    public com.bytedance.sdk.openadsdk.mediation.NP lc() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew = this.bTk;
        if (ew == null) {
            return null;
        }
        if (this.Wd == null) {
            this.Wd = new com.bytedance.sdk.openadsdk.mediation.NP(ew, "Interstitial");
        }
        return this.Wd;
    }

    public static EW EW(PAGInterstitialRequest pAGInterstitialRequest, Context context, String str, String str2) {
        EW ew;
        synchronized (EW.class) {
            try {
                ew = EW.get(str);
                if (ew == null) {
                    ew = new EW(pAGInterstitialRequest, context, str, str2);
                    EW.put(str, ew);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ew;
    }

    public void EW(boolean z, @Nullable com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar) {
        int i = this.ypP.get();
        if (i != NP && i != oA) {
            if (i != lc) {
                if (i != Zd || lcVar == null) {
                    return;
                }
                lcVar.EW();
                return;
            } else if (lcVar != null) {
                synchronized (this.dms) {
                    this.dms.add(lcVar);
                }
                return;
            } else {
                return;
            }
        }
        NP(z, lcVar);
    }

    public Map<String, Object> EW() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew = this.bTk;
        if (ew != null) {
            return ew.dZO();
        }
        return null;
    }

    public boolean NP() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew = this.bTk;
        return ew != null && ew.seu();
    }

    public void EW(final PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener, final PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback, Activity activity) {
        if (this.bTk == null) {
            return;
        }
        this.ypP.set(oA);
        this.bTk.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.EW.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener2 = pAGInterstitialAdInteractionListener;
                if (pAGInterstitialAdInteractionListener2 != null) {
                    pAGInterstitialAdInteractionListener2.onAdClicked();
                }
                PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = pAGInterstitialAdInteractionCallback;
                if (pAGInterstitialAdInteractionCallback2 != null) {
                    pAGInterstitialAdInteractionCallback2.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener2 = pAGInterstitialAdInteractionListener;
                if (pAGInterstitialAdInteractionListener2 != null) {
                    pAGInterstitialAdInteractionListener2.onAdDismissed();
                }
                PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = pAGInterstitialAdInteractionCallback;
                if (pAGInterstitialAdInteractionCallback2 != null) {
                    pAGInterstitialAdInteractionCallback2.onAdDismissed();
                }
                EW.this.oIF();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (EW.this.Wd == null) {
                    EW ew = EW.this;
                    ew.Wd = new com.bytedance.sdk.openadsdk.mediation.NP(ew.bTk, "Interstitial");
                }
                PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = pAGInterstitialAdInteractionCallback;
                if (pAGInterstitialAdInteractionCallback2 != null) {
                    pAGInterstitialAdInteractionCallback2.onAdReturnRevenue(EW.this.Wd.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = pAGInterstitialAdInteractionCallback;
                if (pAGInterstitialAdInteractionCallback2 != null) {
                    pAGInterstitialAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener2 = pAGInterstitialAdInteractionListener;
                if (pAGInterstitialAdInteractionListener2 != null) {
                    pAGInterstitialAdInteractionListener2.onAdShowed();
                }
                PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = pAGInterstitialAdInteractionCallback;
                if (pAGInterstitialAdInteractionCallback2 != null) {
                    pAGInterstitialAdInteractionCallback2.onAdShowed();
                }
            }
        });
        this.bTk.EW(activity);
    }
}
