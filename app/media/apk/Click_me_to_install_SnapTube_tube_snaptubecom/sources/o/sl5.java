package o;

import android.net.Uri;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mopub.mraid.ImpressionData;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.Map;
import kotlin.Result;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class sl5 {
    public static final sl5 a = new sl5();

    public final Map a(Object obj, Map map) {
        String str;
        String str2;
        String str3;
        Uri parse;
        JSONObject optJSONObject;
        String str4 = "";
        cr3.f(obj, "pgAdModel");
        cr3.f(map, "reportParams");
        JSONObject jSONObject = new JSONObject();
        JSONObject d = a.d(obj);
        if (d != null) {
            jSONObject.put("ad_id", d.optString("ad_id"));
            JSONObject optJSONObject2 = d.optJSONObject("tpl_info");
            if (optJSONObject2 != null) {
                str2 = optJSONObject2.optString("id");
            } else {
                str2 = null;
            }
            jSONObject.put("template_id", str2);
            JSONObject optJSONObject3 = d.optJSONObject(Format.Fields.EXT);
            if (optJSONObject3 != null) {
                cr3.e(optJSONObject3, "optJSONObject(\"ext\")");
                jSONObject.put("ext_creative_id", optJSONObject3.optString(CampaignEx.JSON_KEY_CREATIVE_ID));
                jSONObject.put("ext_ad_id", optJSONObject3.optString("ad_id"));
            }
            jSONObject.put("source", d.optString("source"));
            JSONArray optJSONArray = d.optJSONArray(AppearanceType.IMAGE);
            if (optJSONArray != null) {
                cr3.e(optJSONArray, "optJSONArray(\"image\")");
                if (optJSONArray.length() <= 0) {
                    optJSONArray = null;
                }
                if (optJSONArray != null && (optJSONObject = optJSONArray.optJSONObject(0)) != null) {
                    cr3.e(optJSONObject, "optJSONObject(0)");
                    jSONObject.put(CampaignEx.JSON_KEY_IMAGE_URL, optJSONObject.optString("url"));
                }
            }
            jSONObject.put("title", d.optString("title"));
            jSONObject.put("target_url", d.optString("target_url"));
            JSONObject optJSONObject4 = d.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
            if (optJSONObject4 != null) {
                cr3.e(optJSONObject4, "optJSONObject(\"app\")");
                jSONObject.put("app_name", optJSONObject4.optString("app_name"));
                jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, optJSONObject4.optString(CampaignEx.JSON_KEY_PACKAGE_NAME));
                jSONObject.put(DownloadModel.DOWNLOAD_URL, optJSONObject4.optString(DownloadModel.DOWNLOAD_URL));
                jSONObject.put("app_category", optJSONObject4.optString("app_category"));
            }
            JSONObject optJSONObject5 = d.optJSONObject("video");
            if (optJSONObject5 != null) {
                cr3.e(optJSONObject5, "optJSONObject(\"video\")");
                jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, optJSONObject5.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, optJSONObject5.optString(CampaignEx.JSON_KEY_VIDEO_URL));
                jSONObject.put("replay_time", optJSONObject5.optString("replay_time"));
                jSONObject.put("video_duration", optJSONObject5.optString("video_duration"));
            }
            jSONObject.put("is_playable", d.optString("is_playable"));
            jSONObject.put("count_down", d.optString("count_down"));
            jSONObject.put("endcard_close_time", d.optString("endcard_close_time"));
            JSONObject optJSONObject6 = d.optJSONObject("interaction_method_params");
            if (optJSONObject6 != null) {
                str3 = optJSONObject6.optString("straight_lp_showtime");
            } else {
                str3 = null;
            }
            jSONObject.put("straight_lp_showtime", str3);
            jSONObject.put("playable_duration_time", d.optString("playable_duration_time"));
            jSONObject.put("playable_endcard_close_time", d.optString("playable_endcard_close_time"));
            JSONObject optJSONObject7 = d.optJSONObject(Format.Fields.PLAYABLE);
            if (optJSONObject7 != null) {
                cr3.e(optJSONObject7, "optJSONObject(\"playable\")");
                String optString = optJSONObject7.optString("playable_url");
                cr3.e(optString, "it");
                if (optString.length() <= 0) {
                    optString = null;
                }
                if (optString != null && (parse = Uri.parse(optString)) != null) {
                    cr3.e(parse, "parse(playable_url)");
                    try {
                        Result.a aVar = Result.Companion;
                        jSONObject.put("need_click", parse.getQueryParameter("need_click"));
                        jSONObject.put("time_show", parse.getQueryParameter("time_show"));
                        Result.m508constructorimpl(jSONObject.put("click_delay", parse.getQueryParameter("click_delay")));
                    } catch (Throwable th) {
                        Result.a aVar2 = Result.Companion;
                        Result.m508constructorimpl(kotlin.c.a(th));
                    }
                }
                jSONObject.put("close_2_app", optJSONObject7.optInt("close_2_app"));
                jSONObject.put("playable_webview_timeout", optJSONObject7.optInt("playable_webview_timeout"));
                jSONObject.put("playable_js_timeout", optJSONObject7.optInt("playable_js_timeout"));
            }
            sl5 sl5Var = a;
            xh4.a(map, "arg3", sl5Var.b(d));
            xh4.a(map, "arg4", sl5Var.h(d));
            xh4.a(map, "expiration_time", Long.valueOf(sl5Var.e(d)));
            xh4.a(map, "video_duration", Long.valueOf(sl5Var.i(d)));
            xh4.a(map, "show_url", sl5Var.g(d));
        }
        if (obj instanceof PangleAd) {
            PangleAd pangleAd = (PangleAd) obj;
            PAGRevenueInfo pAGRevenueInfo = pangleAd.getPAGRevenueInfo();
            if (pAGRevenueInfo != null) {
                PAGAdEcpmInfo winEcpm = pAGRevenueInfo.getWinEcpm();
                if (winEcpm != null) {
                    sl5 sl5Var2 = a;
                    cr3.e(winEcpm, "it");
                    jSONObject.put("winEcpmInfo", sl5Var2.f(winEcpm));
                }
                PAGAdEcpmInfo showEcpm = pAGRevenueInfo.getShowEcpm();
                if (showEcpm != null) {
                    sl5 sl5Var3 = a;
                    cr3.e(showEcpm, "it");
                    jSONObject.put("showEcpmInfo", sl5Var3.f(showEcpm));
                }
                PAGAdEcpmInfo winEcpm2 = pAGRevenueInfo.getWinEcpm();
                if (winEcpm2 != null) {
                    str = winEcpm2.getAdnName();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                } else {
                    cr3.e(str, "winEcpm?.adnName ?: \"\"");
                }
                xh4.a(map, "ad_extra_provider", str);
            }
            Object extraInfo = pangleAd.getExtraInfo("request_id");
            if (extraInfo != null) {
                cr3.e(extraInfo, "pgAdModel.getExtraInfo(\"request_id\") ?: \"\"");
                str4 = extraInfo;
            }
            jSONObject.put("request_id", str4);
            Object extraInfo2 = pangleAd.getExtraInfo("request_id");
            ProductionEnv.debugLog("PangleAdvertiserUtil", "request id " + extraInfo2);
        }
        xh4.a(map, "arg5", jSONObject.toString());
        return map;
    }

    public final String b(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        if (optJSONObject != null) {
            String optString = optJSONObject.optString(CampaignEx.JSON_KEY_PACKAGE_NAME);
            cr3.e(optString, "optString(\"package_name\")");
            return optString;
        }
        return "";
    }

    public final JSONObject c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
        if (optJSONArray != null) {
            jSONObject2 = optJSONArray.optJSONObject(0);
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject d(java.lang.Object r4) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.sl5.d(java.lang.Object):org.json.JSONObject");
    }

    public final long e(JSONObject jSONObject) {
        return jSONObject.optLong("expiration_time");
    }

    public final JSONObject f(PAGAdEcpmInfo pAGAdEcpmInfo) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cpm", pAGAdEcpmInfo.getCpm());
        jSONObject.put("adUnit", pAGAdEcpmInfo.getAdUnit());
        jSONObject.put("adnName", pAGAdEcpmInfo.getAdnName());
        jSONObject.put("adFormat", pAGAdEcpmInfo.getAdFormat());
        jSONObject.put(ImpressionData.COUNTRY, pAGAdEcpmInfo.getCountry());
        jSONObject.put("biddingType", pAGAdEcpmInfo.getBiddingType());
        jSONObject.put(ImpressionData.CURRENCY, pAGAdEcpmInfo.getCurrency());
        jSONObject.put("placement", pAGAdEcpmInfo.getPlacement());
        return jSONObject;
    }

    public final String g(JSONObject jSONObject) {
        String str;
        JSONArray optJSONArray = jSONObject.optJSONArray("show_url");
        String str2 = "";
        if (optJSONArray != null) {
            if (optJSONArray.length() <= 0) {
                optJSONArray = null;
            }
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = optJSONArray.get(i);
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    str2 = str2 + str + RequestTimeModel.DELIMITER;
                }
                return yq7.c1(str2, 1);
            }
        }
        return "";
    }

    public final String h(JSONObject jSONObject) {
        String optString = jSONObject.optString("source");
        cr3.e(optString, "jsonObject.optString(\"source\")");
        return optString;
    }

    public final long i(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("video");
        if (optJSONObject != null) {
            return optJSONObject.optLong("video_duration");
        }
        return 0L;
    }
}
