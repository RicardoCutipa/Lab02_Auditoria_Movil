package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.lc.NP;
import com.bytedance.sdk.openadsdk.component.reward.AJB;
import com.bytedance.sdk.openadsdk.component.reward.oA;
import com.bytedance.sdk.openadsdk.component.reward.oIF;
import com.bytedance.sdk.openadsdk.component.reward.ypP;
/* loaded from: classes.dex */
public class TTC3Proxy {
    public static void a(Context context) {
        try {
            ypP.EW(context).EW();
        } catch (Throwable unused) {
        }
        try {
            oA.EW(context).EW();
        } catch (Throwable unused2) {
        }
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        oA.EW(context).EW(adSlot, new NP(pAGInterstitialAdLoadListener));
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        ypP.EW(context).EW(adSlot, new oIF(pAGRewardedAdLoadListener));
    }

    public static void verityPlayable(String str, int i, String str2, String str3, String str4) {
        AJB.EW(str, i, str2, str3, str4);
    }
}
