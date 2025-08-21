package com.bytedance.sdk.openadsdk.component.Zd;

import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.Wd.NP;
import com.bytedance.sdk.openadsdk.Wd.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rkJ;
import com.bytedance.sdk.openadsdk.utils.xW;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.ActionType;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public static void EW(final int i, final int i2) {
        lc.EW("openad_load_ad_timeout", false, new NP() { // from class: com.bytedance.sdk.openadsdk.component.Zd.EW.1
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                return Zd.NP().EW("openad_load_ad_timeout").NP(jSONObject.toString());
            }
        });
    }

    public static void NP(UtC utC) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            ypP.EW("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.Zd.lc.Zd(utC, "cache_loss", jSONObject);
    }

    public static void EW(UtC utC, int i, int i2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            EW(jSONObject, utC);
            jSONObject.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("skip_time", i);
            jSONObject.put("skip_show_time", i2);
            jSONObject.put("total_time", f);
        } catch (JSONException e) {
            ypP.EW("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, ActionType.SKIP, i, jSONObject);
    }

    public static void NP(UtC utC, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Format.Fields.SIZE, utC.kso().F());
            jSONObject.put("video_duration", utC.kso().u());
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, "download_video_duration", j, jSONObject);
    }

    public static void EW(UtC utC, long j, float f, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            EW(jSONObject, utC);
            jSONObject.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            ypP.EW("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.Zd.lc.Zd(utC, "destroy", jSONObject);
    }

    public static void EW(UtC utC) {
        com.bytedance.sdk.openadsdk.Zd.lc.Zd(utC, "cache_expire", (JSONObject) null);
    }

    public static void EW(UtC utC, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, "download_image_duration", j, jSONObject);
    }

    public static void EW(UtC utC, int i, rkJ rkj) {
        JSONObject jSONObject = new JSONObject();
        long j = 0;
        try {
            jSONObject.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (rkj != null) {
                rkj.NP(xW.EW());
                EW(jSONObject, utC);
                jSONObject.put("client_start_time", rkj.NP());
                jSONObject.put("sever_time", rkj.Zd());
                jSONObject.put("network_time", rkj.lc());
                jSONObject.put("client_end_time", rkj.oA());
                jSONObject.put("download_resource_duration", rkj.oIF());
                jSONObject.put("resource_source", rkj.dZO());
                jSONObject.put("is_bidding", rkj.EW ? 1 : 0);
                if (rkj.EW) {
                    jSONObject.put("load_wait_time", rkj.NP);
                }
                j = rkj.bTk();
            }
        } catch (JSONException e) {
            ypP.EW("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, "load_net_duration", j, jSONObject);
    }

    public static void EW(UtC utC, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            EW(jSONObject, utC);
            jSONObject.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            ypP.EW("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, "load_cache_duration", j, jSONObject);
    }

    private static void EW(JSONObject jSONObject, UtC utC) {
        int i;
        if (utC != null) {
            try {
                if (utC.nt()) {
                    i = 1;
                    jSONObject.put("is_icon_only", i);
                }
            } catch (JSONException e) {
                ypP.EW("TTAppOpenAdReport", e.getMessage());
                return;
            }
        }
        i = 0;
        jSONObject.put("is_icon_only", i);
    }
}
