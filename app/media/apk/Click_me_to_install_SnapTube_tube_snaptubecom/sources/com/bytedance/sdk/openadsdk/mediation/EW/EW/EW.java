package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.k;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import java.util.Map;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    private PAGMBannerAd AJB;
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public String dZO() {
        PAGMAdapter pAGMAdapter = this.dZO;
        if (pAGMAdapter != null) {
            try {
                return pAGMAdapter.getSDKVersionInfo();
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void seu() {
        PAGMBannerAd pAGMBannerAd = this.AJB;
        if (pAGMBannerAd != null) {
            pAGMBannerAd.onDestroy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW) {
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW ew = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW) np;
            this.seu = ew;
            int[] EW = EW(ew.lc(), this.seu);
            Bundle EW2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.oIF, oA(), this.NP.xW(), map);
            if (!EW2.containsKey("adn_slot_id")) {
                EW2.putString("adn_slot_id", Zd());
            }
            YB yb = this.lc;
            this.dZO.loadBannerAd(new PAGMBannerAdConfiguration(context, yb != null ? yb.ypP() : "", EW2, com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.dZO, map), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB(), new PAGMBannerSize(EW[0], EW[1]), com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(map)), new PAGMAdLoadCallback<PAGMBannerAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.EW.EW.1
                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                /* renamed from: EW */
                public void onSuccess(PAGMBannerAd pAGMBannerAd) {
                    EW.this.AJB = pAGMBannerAd;
                    EW.this.EW(new com.bytedance.sdk.openadsdk.mediation.lc.lc(pAGMBannerAd));
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                    EW.this.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            });
            return;
        }
        EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotBanner is not GMAdSlotBanner"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int[] EW(int i, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW ew) {
        switch (i) {
            case 1:
                return new int[]{320, 50};
            case 2:
                return new int[]{320, 100};
            case 3:
                return new int[]{300, k.e.DEFAULT_SWIPE_ANIMATION_DURATION};
            case 4:
                return new int[]{468, 60};
            case 5:
                return new int[]{728, 90};
            case 6:
                if (ew.EW() > 0 && ew.NP() > 0) {
                    return new int[]{ew.EW(), ew.NP()};
                }
                break;
        }
        return new int[]{320, 50};
    }
}
