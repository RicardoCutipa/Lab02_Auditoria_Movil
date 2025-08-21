package com.bytedance.sdk.openadsdk.mediation;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.dZO;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
/* loaded from: classes.dex */
public class EW {
    /* JADX INFO: Access modifiers changed from: private */
    public static Zd NP(PAGUserInfoForSegment pAGUserInfoForSegment) {
        if (pAGUserInfoForSegment != null) {
            Zd zd = new Zd();
            zd.EW(pAGUserInfoForSegment.getUserId());
            zd.EW(pAGUserInfoForSegment.getAge());
            zd.Zd(pAGUserInfoForSegment.getGender());
            zd.NP(pAGUserInfoForSegment.getChannel());
            zd.lc(pAGUserInfoForSegment.getSubChannel());
            zd.EW(pAGUserInfoForSegment.getCustomInfos());
            zd.oA(pAGUserInfoForSegment.getUserValueGroup());
            return zd;
        }
        return null;
    }

    public static void EW(final Context context, final InitConfig initConfig) throws Throwable {
        MP.EW(new dZO("init mediation") { // from class: com.bytedance.sdk.openadsdk.mediation.EW.1
            @Override // java.lang.Runnable
            public void run() {
                oA.EW(context, new EW.C0174EW().EW(initConfig.getAppId()).NP(seu.NP().bTk()).EW(((PAGConfig) initConfig).getDebugLog()).EW(initConfig.getCustomLocalConfig()).EW(EW.NP(initConfig.getConfigUserInfoForSegment())).EW());
            }
        });
        oA.EW(context);
    }

    public static boolean EW(String str) throws Throwable {
        JSONArray NP;
        if ((!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) || (NP = oA.NP()) == null || NP.length() == 0) {
            return true;
        }
        for (int i = 0; i < NP.length(); i++) {
            if (str.equals(NP.getString(i))) {
                return true;
            }
        }
        return false;
    }

    public static void EW(Context context, List<PAGMPreloadRequestInfo> list, int i, int i2) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP EW;
        ArrayList arrayList = new ArrayList();
        for (PAGMPreloadRequestInfo pAGMPreloadRequestInfo : list) {
            PAGRequest pagRequest = pAGMPreloadRequestInfo.getPagRequest();
            HashMap hashMap = new HashMap();
            Map<String, Object> extraInfo = pagRequest.getExtraInfo();
            if (extraInfo != null) {
                for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                    hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (pagRequest instanceof PAGRewardedRequest) {
                EW = new dZO.EW().EW(hashMap).lc(pagRequest.getMuteStatus()).EW();
            } else if (pagRequest instanceof PAGInterstitialRequest) {
                EW = new Zd.EW().EW(hashMap).lc(pagRequest.getMuteStatus()).EW();
            } else if (pagRequest instanceof PAGBannerRequest) {
                PAGBannerSize adSize = ((PAGBannerRequest) pagRequest).getAdSize();
                EW = new EW.C0175EW().EW(6).EW(adSize.getWidth(), adSize.getHeight()).EW(hashMap).NP(pagRequest.getMuteStatus()).EW();
            } else if (pagRequest instanceof PAGNativeRequest) {
                EW = new oIF.EW().EW(hashMap).lc(pagRequest.getMuteStatus()).EW();
            } else if (pagRequest instanceof PAGAppOpenRequest) {
                EW = new seu.EW().EW(hashMap).Zd(pagRequest.getMuteStatus()).EW();
            }
            arrayList.add(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.oIF(EW, pAGMPreloadRequestInfo.getSlotIds()));
        }
        oA.EW(context, arrayList, i, i2);
    }
}
