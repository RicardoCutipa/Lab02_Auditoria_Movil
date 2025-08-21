package com.bytedance.sdk.openadsdk.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Mw.Zd;
import com.bytedance.sdk.openadsdk.Mw.lc;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.settings.seu;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Map;
/* loaded from: classes.dex */
public class EW {
    public static boolean EW(PAGLoadListener pAGLoadListener) {
        if (seu.EW()) {
            return false;
        }
        if (pAGLoadListener != null) {
            pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            return true;
        }
        return true;
    }

    public static void EW(final dZO dzo, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.EW.1
            @Override // java.lang.Runnable
            public void run() {
                if (!Wd.oA()) {
                    ypP.EW("AdLoadBaseManager", "please exec TTAdSdk.init before load ad");
                    PAGLoadListener pAGLoadListener2 = PAGLoadListener.this;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10000, "Please exec TTAdSdk.init before load ad");
                        return;
                    }
                    return;
                }
                lc.EW(new Zd() { // from class: com.bytedance.sdk.openadsdk.EW.EW.1.1
                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                        ew.NP("load_ad");
                        ew.lc(adSlot.getCodeId());
                        ew.Zd(WDI.lc(adSlot.getDurationSlotType()));
                        ew.EW(BuildConfig.VERSION_NAME);
                        ew.oIF(WDI.EW(adSlot).toString());
                        return ew;
                    }
                });
                MP.Zd(dzo);
            }
        };
        if (Wd.oA()) {
            runnable.run();
        } else {
            Wd.NP().post(runnable);
        }
    }

    public static void EW(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> extraInfo;
        if (!Wd.oA() || pAGRequest == null || builder == null || (extraInfo = pAGRequest.getExtraInfo()) == null) {
            return;
        }
        if (extraInfo.containsKey("ad_id") && extraInfo.get("ad_id") != null) {
            builder.setAdId(extraInfo.get("ad_id").toString());
        }
        if (extraInfo.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID) != null) {
            builder.setCreativeId(extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID).toString());
        }
        if (extraInfo.containsKey(Format.Fields.EXT) && extraInfo.get(Format.Fields.EXT) != null) {
            builder.setExt(extraInfo.get(Format.Fields.EXT).toString());
        }
        if (!extraInfo.containsKey("media_extra") || extraInfo.get("media_extra") == null) {
            return;
        }
        builder.setMediaExtra(extraInfo.get("media_extra").toString());
    }

    public static boolean EW(String str, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty(str) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, PAGErrorCode.PAGAdErrorCodeSlotIdNULLMsg);
            return true;
        } else if (pAGRequest != null || pAGLoadListener == null) {
            return false;
        } else {
            pAGLoadListener.onError(2, PAGErrorCode.PAGAdErrorCodeRequestNULLMsg);
            return true;
        }
    }
}
