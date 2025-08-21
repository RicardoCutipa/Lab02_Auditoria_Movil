package com.bytedance.sdk.openadsdk.Zd;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.EW;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.fH;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.bytedance.sdk.openadsdk.utils.xW;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    @WorkerThread
    public static void EW() {
        try {
            Class.forName(lc.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void NP(UtC utC, String str, final long j) {
        if (utC != null && j > 0 && j < 200000) {
            EW(System.currentTimeMillis(), utC, str, "video_click_duration", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.3
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    @DungeonFlag
    private static void Zd(final UtC utC, final String str, final String str2, final JSONObject jSONObject) {
        if (utC == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (utC.Sp() && "show".equals(str)) {
            return;
        }
        if ("show".equals(str)) {
            utC.dZO(true);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        EW(new com.bytedance.sdk.component.dZO.dZO("onShow") { // from class: com.bytedance.sdk.openadsdk.Zd.lc.47
            @Override // java.lang.Runnable
            public void run() {
                final String str3;
                if (com.bytedance.sdk.openadsdk.core.PS.Zd().XN()) {
                    str3 = com.bytedance.sdk.openadsdk.core.AJB.EW.EW.EW((Application) com.bytedance.sdk.openadsdk.core.PS.EW()).EW(str2, DeviceUtils.EW(), utC.KO());
                } else {
                    str3 = "none";
                }
                lc.EW(currentTimeMillis, utC, str2, str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.47.1
                    @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                    public JSONObject EW() {
                        Object obj;
                        Object obj2;
                        try {
                            fH.NP(utC);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("interaction_method", utC.PS());
                                    AnonymousClass47 anonymousClass472 = AnonymousClass47.this;
                                    jSONObject.put("real_interaction_method", utC.Mw());
                                    jSONObject.put("video_skip_result", com.bytedance.sdk.openadsdk.core.PS.Zd().dms(String.valueOf(utC.KO())));
                                    jSONObject.put("au_show", str3);
                                    AnonymousClass47 anonymousClass473 = AnonymousClass47.this;
                                    com.bytedance.sdk.openadsdk.du.EW.EW.EW(utC, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                } else {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("interaction_method", utC.PS());
                                    jSONObject4.put("real_interaction_method", utC.Mw());
                                    jSONObject4.put("video_skip_result", com.bytedance.sdk.openadsdk.core.PS.Zd().dms(String.valueOf(utC.KO())));
                                    jSONObject4.put("au_show", str3);
                                    com.bytedance.sdk.openadsdk.du.EW.EW.EW(utC, jSONObject4);
                                    jSONObject2.put("ad_extra_data", jSONObject4.toString());
                                }
                                jSONObject2.putOpt("log_extra", utC.yh());
                                float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - utC.Er()).floatValue();
                                if (floatValue <= 0.0f) {
                                    floatValue = 0.0f;
                                }
                                jSONObject2.putOpt("show_time", Float.valueOf(floatValue));
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(utC.jio()));
                                String PVN = utC.PVN();
                                if (!TextUtils.isEmpty(PVN) && !TextUtils.isEmpty(PVN)) {
                                    jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(PVN) * 100000.0f));
                                }
                                if (utC.Fs() != null && (obj = utC.Fs().get(TTAdConstant.SDK_BIDDING_TYPE)) != null && Integer.parseInt(obj.toString()) == 2 && (obj2 = utC.Fs().get(BidResponsed.KEY_PRICE)) != null) {
                                    jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj2.toString()) * 100000.0d));
                                    return jSONObject2;
                                }
                                return jSONObject2;
                            } catch (Exception unused) {
                                return jSONObject2;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if ("show".equals(str)) {
                    if (!utC.YeO()) {
                        if (utC.PKB()) {
                            com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(utC.ltG(), new lc.NP("show_urls", utC));
                        } else {
                            lc.EW(utC);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        int optInt = jSONObject2.optInt("dynamic_show_type");
                        if (utC.Lac() == 1 && (optInt == 7 || optInt == 10)) {
                            com.bytedance.sdk.component.utils.oIF.EW().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.47.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("auto_click", true);
                                        AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                                        lc.NP(utC, str2, "click", jSONObject3);
                                    } catch (Exception unused) {
                                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Prr());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.AJB.lc.EW(utC, str3);
                }
            }
        });
    }

    public static void lc(UtC utC, String str, final int i) {
        EW(System.currentTimeMillis(), utC, str, "check_meta_more", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.7
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.dms.YeO().xPu());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void oA(UtC utC, final com.bytedance.sdk.openadsdk.Wd.EW.EW ew, final String str) {
        EW(System.currentTimeMillis(), utC, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.29
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.lc());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Zd());
                    jSONObject2.put("arbi_start_x", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.oA());
                    jSONObject2.put("arbi_start_y", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.bTk());
                    jSONObject2.put("click_duration", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.oIF());
                    jSONObject2.put("is_trigger_jump", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.dZO());
                    jSONObject2.put("click_type", String.valueOf(com.bytedance.sdk.openadsdk.Wd.EW.EW.this.du()));
                    if (com.bytedance.sdk.openadsdk.Wd.EW.EW.this.EW() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.EW());
                        jSONObject3.put("hit_extra", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.NP());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    fg.NP("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void EW(UtC utC, String str, final int i) {
        EW(System.currentTimeMillis(), utC, str, "open_url_h5", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.1
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void NP(UtC utC, String str, final int i) {
        EW(System.currentTimeMillis(), utC, str, "check_meta", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.6
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.dms.YeO().xPu());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void lc(final UtC utC, String str) {
        if (utC == null || !UtC.lc(utC) || utC.Opr() == null) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.24
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", UtC.this.Opr().lc());
                    jSONObject2.putOpt("id", UtC.this.Opr().EW());
                    jSONObject2.putOpt("md5", UtC.this.Opr().NP());
                    if (UtC.this.kso() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(UtC.this.kso().r()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void oA(UtC utC, String str, JSONObject jSONObject) {
        Zd(utC, "activity_recreate", str, jSONObject);
    }

    /* loaded from: classes.dex */
    public static class EW {
        public static void EW(String str, final JSONObject jSONObject, UtC utC) {
            String EW = WDI.EW(utC);
            if (EW == null) {
                return;
            }
            lc.EW(System.currentTimeMillis(), utC, EW + "_landingpage", str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.EW.1
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th);
                    }
                    return jSONObject2;
                }
            });
        }

        public static void EW(final int i, final int i2, UtC utC) {
            String EW = WDI.EW(utC);
            if (EW == null) {
                return;
            }
            lc.EW(System.currentTimeMillis(), utC, EW + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.EW.2
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("all_times", i2);
                        jSONObject2.put("hit_times", i);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void EW(final long j, final UtC utC, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            lc.EW(System.currentTimeMillis(), utC, str, "landingpage_init", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.EW.3
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int EW = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(ILoader.this, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        int i = 0;
                        jSONObject3.put(UtC.lc, utC.oKp() ? 1 : 0);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject2.put("url", utC.eZ());
                        jSONObject2.put(BaseYoutubeDataAdapter.YTB_CHANNEL_TITLE, utC.Dz());
                        if (!TextUtils.isEmpty(utC.Dz()) && EW > 0) {
                            i = 1;
                        }
                        jSONObject2.put("interceptor_status", i);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("resource_count", EW);
                        jSONObject2.put("resource_info", jSONObject4);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(IntentUtil.DURATION, j);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void EW(final int i, final int i2, final int i3, final int i4, final UtC utC, String str, final int i5) {
            if (str == null || TextUtils.isEmpty(utC.Dz())) {
                return;
            }
            lc.EW(System.currentTimeMillis(), utC, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.EW.4
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    int i6;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("next_url", UtC.this.eZ());
                        jSONObject2.put(BaseYoutubeDataAdapter.YTB_CHANNEL_TITLE, UtC.this.Dz());
                        if (i <= 0) {
                            i6 = 0;
                        } else {
                            i6 = 2;
                        }
                        jSONObject2.put("preload_status", i6);
                        jSONObject2.put("first_page", i5);
                        jSONObject2.put("preload_h5_type", UtC.this.MOF());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("channel_response", i);
                        jSONObject3.put("failResourceCount", i2);
                        jSONObject3.put("successCount", i3);
                        jSONObject3.put("failCount", i4);
                        jSONObject2.put("resource_info", jSONObject3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void EW(final UtC utC, String str) {
        EW(System.currentTimeMillis(), utC, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.11
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (UtC.lc(UtC.this)) {
                        if (UtC.this.Opr() != null) {
                            jSONObject2.putOpt("url", UtC.this.Opr().lc());
                            jSONObject2.putOpt("id", UtC.this.Opr().EW());
                            jSONObject2.putOpt("md5", UtC.this.Opr().NP());
                        }
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", UtC.this.kso().N());
                        jSONObject2.putOpt("style_id", UtC.this.xs());
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void NP(final UtC utC, String str) {
        EW(System.currentTimeMillis(), utC, str, "picture_click", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.12
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", UtC.this.DF().getNativeAdType());
                    jSONObject.put("interaction_method", UtC.this.PS());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(final UtC utC, String str, final long j) {
        EW(System.currentTimeMillis(), utC, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.22
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (UtC.lc(UtC.this)) {
                        if (UtC.this.Opr() != null) {
                            jSONObject2.putOpt("url", UtC.this.Opr().lc());
                            jSONObject2.putOpt("id", UtC.this.Opr().EW());
                            jSONObject2.putOpt("md5", UtC.this.Opr().NP());
                        }
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", UtC.this.kso().N());
                        jSONObject2.putOpt("style_id", UtC.this.xs());
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IntentUtil.DURATION, j);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void NP(UtC utC, String str, String str2, final JSONObject jSONObject) {
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.17
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void lc(UtC utC, final com.bytedance.sdk.openadsdk.Wd.EW.EW ew, final String str) {
        EW(System.currentTimeMillis(), utC, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.27
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.lc());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Zd());
                    jSONObject2.put("arbi_stay_duration", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Wd());
                    jSONObject2.put("browsing_percentage", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Jjt());
                    jSONObject2.put("out_focus_scene", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Mw());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    fg.NP("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void EW(final UtC utC, String str, final long j, final int i, final String str2, final String str3) {
        EW(System.currentTimeMillis(), utC, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.33
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (UtC.lc(UtC.this)) {
                        if (UtC.this.Opr() != null) {
                            jSONObject2.putOpt("url", UtC.this.Opr().lc());
                            jSONObject2.putOpt("id", UtC.this.Opr().EW());
                            jSONObject2.putOpt("md5", UtC.this.Opr().NP());
                        }
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", UtC.this.kso().N());
                        jSONObject2.putOpt("style_id", UtC.this.xs());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject2.putOpt("error_url", str3);
                        }
                        if (UtC.this.kso() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put("error_code", i);
                    jSONObject2.put("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IntentUtil.DURATION, j);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void NP(final long j, final UtC utC, String str, final String str2) {
        EW(System.currentTimeMillis(), utC, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.23
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put(IntentUtil.DURATION, j);
                    if (UtC.lc(utC)) {
                        if (utC.Opr() != null) {
                            jSONObject2.putOpt("url", utC.Opr().lc());
                            jSONObject2.putOpt("id", utC.Opr().EW());
                            jSONObject2.putOpt("md5", utC.Opr().NP());
                        }
                        jSONObject2.putOpt("from", str2);
                        if (utC.kso() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", utC.kso().N());
                        jSONObject2.put("style_id", utC.xs());
                        if (utC.kso() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void lc(UtC utC, final String str, final String str2, final JSONObject jSONObject) {
        if (utC == null || jSONObject == null) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.35
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(final UtC utC, String str, final long j, final int i, final int i2) {
        EW(System.currentTimeMillis(), utC, str, "load", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.44
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(UtC.this.PS()));
                    jSONObject2.put("first_page", i2);
                    jSONObject2.put("preload_h5_type", UtC.this.MOF());
                    int i3 = i;
                    if (i3 >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i3));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IntentUtil.DURATION, Math.min(j, (long) TTAdConstant.AD_MAX_EVENT_TIME));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void NP(UtC utC, final com.bytedance.sdk.openadsdk.Wd.EW.EW ew, final String str) {
        EW(System.currentTimeMillis(), utC, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.26
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.lc());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Zd());
                    jSONObject2.put("arbi_load_duration", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.UtC());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    fg.NP("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Zd(UtC utC, final com.bytedance.sdk.openadsdk.Wd.EW.EW ew, final String str) {
        EW(System.currentTimeMillis(), utC, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.28
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.lc());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.Zd());
                    jSONObject2.put("trigger_scroll_x", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.seu());
                    jSONObject2.put("trigger_scroll_y", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.AJB());
                    jSONObject2.put("arbi_offset_y", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.YB());
                    jSONObject2.put("scroll_type", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.ypP());
                    jSONObject2.put("scroll_duration", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.dms());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    fg.NP("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void lc(UtC utC, final String str, final JSONObject jSONObject) {
        EW(System.currentTimeMillis(), utC, str, NP.bTk, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.37
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = NP.EW;
                return jSONObject2;
            }
        });
    }

    public static void EW(String str, UtC utC, String str2, final Map<String, Object> map) {
        EW(System.currentTimeMillis(), utC, str2, str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.45
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void NP(UtC utC, String str, String str2, final JSONObject jSONObject, final long j) {
        if (utC == null || jSONObject == null) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.34
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IntentUtil.DURATION, j);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Zd(UtC utC, String str, JSONObject jSONObject) {
        if (utC == null) {
            return;
        }
        EW(utC, str, -1L, jSONObject);
    }

    public static void EW(long j, UtC utC, String str, String str2, final JSONObject jSONObject, oIF oif, com.bytedance.sdk.openadsdk.Zd.NP.EW ew) {
        EW(j, utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.46
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                return jSONObject;
            }
        });
    }

    public static void NP(UtC utC, final String str, final JSONObject jSONObject) {
        EW(System.currentTimeMillis(), utC, str, NP.oA, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.36
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = NP.EW;
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void EW(UtC utC, String str, JSONObject jSONObject) {
        Zd(utC, "show", str, jSONObject);
    }

    public static void NP(UtC utC, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        NP(utC, str, "download_app_ad_track", jSONObject);
    }

    public static void EW(UtC utC) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.ypP.EW(com.bytedance.sdk.openadsdk.core.PS.EW()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(utC.ltG(), true), 1, utC.QK());
    }

    @DungeonFlag
    public static void EW(final String str, final UtC utC, final String str2, final oIF oif) {
        if (utC == null || oif == null || !oif.EW()) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.48
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IntentUtil.DURATION, str);
                    oIF oif2 = oif;
                    if (oif2 != null && oif2.NP() != null) {
                        JSONObject NP = oif.NP();
                        if (str2.equals("open_ad")) {
                            NP.put("is_icon_only", utC.nt() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", NP.toString());
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void EW(final UtC utC, final String str, final xW xWVar) {
        if (utC == null) {
            return;
        }
        final long lc = xWVar.lc();
        EW(System.currentTimeMillis(), utC, str, "stay_duration", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.2
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", lc);
                    jSONObject.put("click_time", xWVar.EW);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", utC.nt() ? 1 : 0);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, final String str, final int i, final String str2, final long j, final boolean z, final int i2, final long j2) {
        EW(System.currentTimeMillis(), utC, str, NP.Zd, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.4
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j);
                    jSONObject.put("arbi_trigger_start", z);
                    jSONObject.put("arbi_convert_count", i2);
                    jSONObject.put("loading_start_timestamp", j2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, String str, final long j, final boolean z) {
        EW(System.currentTimeMillis(), utC, str, "lp_loading", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.5
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                int i;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (z) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    jSONObject.put("if_lp_loading_success", i);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IntentUtil.DURATION, j);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, final String str, final int i, final String str2, final int i2) {
        EW(System.currentTimeMillis(), utC, str, NP.EW, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.8
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("new_index", i2);
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, final String str, final int i, final String str2, final float f) {
        EW(System.currentTimeMillis(), utC, str, NP.NP, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.9
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, final String str, final int i, final String str2, final String str3, final int i2) {
        EW(System.currentTimeMillis(), utC, str, NP.lc, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.10
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("load_url", str3);
                    jSONObject.put("url_flag", i2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void EW(final String str, final UtC utC, final com.bytedance.sdk.openadsdk.core.model.AJB ajb, final String str2, final boolean z, final Map<String, Object> map, final int i) {
        final long currentTimeMillis = System.currentTimeMillis();
        EW(new com.bytedance.sdk.component.dZO.dZO("onClick") { // from class: com.bytedance.sdk.openadsdk.Zd.lc.13
            @Override // java.lang.Runnable
            public void run() {
                UtC utC2 = utC;
                if (utC2 == null) {
                    return;
                }
                lc.EW(currentTimeMillis, utC2, str2, str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.13.1
                    @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                    public JSONObject EW() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.AJB ajb2 = ajb;
                            if (ajb2 != null) {
                                JSONObject EW2 = ajb2.EW();
                                EW2.put("is_valid", z);
                                int i2 = i;
                                if (i2 > 0 && i2 <= 2) {
                                    EW2.put("user_behavior_type", i2);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey(IntentUtil.DURATION)) {
                                        jSONObject.put(IntentUtil.DURATION, map.get(IntentUtil.DURATION));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!IntentUtil.DURATION.equals(entry.getKey())) {
                                            EW2.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                EW2.put("interaction_method", utC.PS());
                                if (str2.equals("open_ad")) {
                                    EW2.put("is_icon_only", utC.nt() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", EW2.toString());
                            }
                            jSONObject.putOpt("log_extra", utC.yh());
                            float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - utC.Er()).floatValue();
                            if (floatValue <= 0.0f) {
                                floatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(floatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(utC.jio()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.ypP.EW(com.bytedance.sdk.openadsdk.core.PS.EW())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(utC.ob(), true), 2, utC.QK());
                }
                if ("click".equals(str)) {
                    fH.lc(utC);
                }
            }
        });
    }

    public static void EW(UtC utC, String str, String str2, final JSONObject jSONObject) {
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.14
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        if (jSONObject.has(IntentUtil.DURATION)) {
                            jSONObject2.put(IntentUtil.DURATION, jSONObject.get(IntentUtil.DURATION));
                        }
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", e.getMessage());
                    }
                    return jSONObject2;
                }
                return null;
            }
        });
        if ("click".equals(str2)) {
            fH.lc(utC);
        }
    }

    public static void EW(UtC utC, String str, final int i, final long j) {
        EW(System.currentTimeMillis(), utC, str, "video_choose", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.15
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("video_choose", i);
                    jSONObject2.put("video_choose_duration", j);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.toString());
                }
                return jSONObject;
            }
        });
    }

    public static void EW(UtC utC, String str, final String str2, final long j, final int i, JSONObject jSONObject, final oIF oif) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.16
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                oIF oif2;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(IntentUtil.DURATION, j);
                    jSONObject3.put("percent", i);
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (oif2 = oif) != null) {
                        oif2.EW(jSONObject2);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void EW(UtC utC, String str, String str2, final JSONObject jSONObject, final long j) {
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.18
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                    jSONObject2.put(IntentUtil.DURATION, j);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(final UtC utC, String str, String str2, final Map<String, Object> map) {
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.19
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject2.put("dp_creative_type", utC.bv());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void EW(long j, UtC utC, String str, String str2) {
        EW(j, utC, str, str2, (com.bytedance.sdk.openadsdk.Wd.lc.EW) null);
    }

    @DungeonFlag
    public static void EW(final long j, final UtC utC, final String str, final String str2, final com.bytedance.sdk.openadsdk.Wd.lc.EW ew) {
        if (utC == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || EW(utC.Qw(), str2)) {
            return;
        }
        EW(new com.bytedance.sdk.component.dZO.dZO(str2) { // from class: com.bytedance.sdk.openadsdk.Zd.lc.20
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW ew2 = ew;
                    if (ew2 != null) {
                        jSONObject = ew2.EW();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.putOpt("log_extra", utC.yh());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(utC.jio()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new EW.C0135EW(j, utC).NP(str).lc(str2).oA(utC.QK()).dZO(utC.VdK()).EW(utC.gJT()).EW(jSONObject).oIF(utC.xU()).EW((com.bytedance.sdk.openadsdk.Zd.NP.EW) null);
            }
        });
    }

    public static void EW(UtC utC, String str, final String str2, final com.bytedance.sdk.openadsdk.Wd.lc.EW ew) {
        EW(System.currentTimeMillis(), utC, str, "playable_track", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.21
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW ew2 = com.bytedance.sdk.openadsdk.Wd.lc.EW.this;
                    if (ew2 != null) {
                        jSONObject = ew2.EW();
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("is_new_playable", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("pag_json_data", jSONObject.toString());
                    jSONObject3.put("playable_event", str2);
                    jSONObject2.put("ad_extra_data", jSONObject3.toString());
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(UtC utC, final com.bytedance.sdk.openadsdk.Wd.EW.EW ew, final String str) {
        EW(System.currentTimeMillis(), utC, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.25
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.lc());
                    jSONObject2.put("keyword", com.bytedance.sdk.openadsdk.Wd.EW.EW.this.PS());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    fg.NP("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void EW(final long j, final UtC utC, String str) {
        if (utC == null || !UtC.lc(utC) || utC.Opr() == null) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str, "endcard_close", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.30
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", UtC.this.Opr().lc());
                    jSONObject2.putOpt("id", UtC.this.Opr().EW());
                    jSONObject2.putOpt("md5", UtC.this.Opr().NP());
                    if (UtC.this.kso() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(UtC.this.kso().r()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IntentUtil.DURATION, j);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void EW(UtC utC, String str, final String str2) {
        EW(System.currentTimeMillis(), utC, str, "show_error", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.31
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void EW(UtC utC, String str, String str2, final long j, final JSONObject jSONObject) {
        if (utC == null || jSONObject == null) {
            return;
        }
        EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.32
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(IntentUtil.DURATION, j);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(String str, long j) {
        com.bytedance.sdk.openadsdk.core.oIF.lc.EW(str, j);
    }

    @DungeonFlag
    public static void EW(final UtC utC, final String str, final String str2, final String str3, final long j, final long j2, final JSONObject jSONObject, final boolean z) {
        if (utC == null || EW(utC.Qw(), str3)) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        EW(new com.bytedance.sdk.component.dZO.dZO("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.Zd.lc.38
            @Override // java.lang.Runnable
            public void run() {
                JSONArray optJSONArray;
                String gJT = utC.gJT();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String optString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(optString)) {
                            jSONObject2 = new JSONObject(optString);
                        }
                        if (!"click".equals(str3)) {
                            jSONObject2.put("device", DeviceUtils.oA(com.bytedance.sdk.openadsdk.core.PS.EW()).toString());
                        }
                        if ("click".equals(str3)) {
                            if (z) {
                                jSONObject2.put("click_scence", 1);
                            } else if (rHn.NP(utC)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (utC.DQ()) {
                            try {
                                JSONObject optJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (optJSONObject == null) {
                                    optJSONObject = new JSONObject();
                                }
                                optJSONObject.put("is_new_playable", 1);
                                if (utC.Kg()) {
                                    optJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", optJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(Format.Fields.TAG, str2);
                        int optInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z && optInt == 2) {
                            gJT = jSONObject2.optString("app_log_url");
                        }
                        int i = 0;
                        if ("click".equals(str3)) {
                            fH.lc(utC);
                            float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - UtC.NP(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (floatValue <= 0.0f) {
                                floatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(floatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.ypP.EW(com.bytedance.sdk.openadsdk.core.PS.EW()))) {
                                if (z && optInt == 2) {
                                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (optJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i < optJSONArray2.length()) {
                                            arrayList.add(optJSONArray2.optString(i));
                                            i++;
                                        }
                                        com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(arrayList, true), 2, String.valueOf(j));
                                    }
                                } else {
                                    UtC utC2 = utC;
                                    if (utC2 != null) {
                                        com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(utC2.ob(), true), 2, utC.QK());
                                    }
                                }
                            }
                        } else if ("show".equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.ypP.EW(com.bytedance.sdk.openadsdk.core.PS.EW())) && z && optInt == 2 && (optJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i < optJSONArray.length()) {
                                arrayList2.add(optJSONArray.optString(i));
                                i++;
                            }
                            com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(arrayList2, true), 1, String.valueOf(j));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new EW.C0135EW(currentTimeMillis, utC).Zd(str).NP(str2).lc(str3).oA(String.valueOf(j)).bTk(String.valueOf(j2)).EW(gJT).EW(jSONObject).dZO(utC.VdK()).oIF(utC.xU()).EW((com.bytedance.sdk.openadsdk.Zd.NP.EW) null);
            }
        });
    }

    public static void EW(UtC utC, String str, final long j, final JSONObject jSONObject) {
        EW(System.currentTimeMillis(), utC, "open_ad", str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.39
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 != -1) {
                        jSONObject2.put(IntentUtil.DURATION, j2);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } else {
                        jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void EW(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (dzo == null) {
            return;
        }
        if (MP.oA()) {
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.40
                @Override // java.lang.Runnable
                public void run() {
                    MP.NP(com.bytedance.sdk.component.dZO.dZO.this, 10);
                }
            });
        } else if (!MP.bTk()) {
            MP.NP(dzo, 10);
        } else {
            dzo.run();
        }
    }

    public static void EW(final com.bytedance.sdk.openadsdk.Wd.EW.NP np) {
        if (np == null || np.NP() == null) {
            return;
        }
        final UtC NP = np.NP();
        final int ktR = NP.ktR();
        if (ktR == 2 || ktR == 8 || (WDI.Zd(NP) && NP.EW.Zd.equals(np.EW()))) {
            EW(System.currentTimeMillis(), NP, np.lc(), "open_browser", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.41
                @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                public JSONObject EW() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int Zd = com.bytedance.sdk.openadsdk.Wd.EW.NP.this.Zd();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(GuardianManager.COUNT, WDI.Wd(com.bytedance.sdk.openadsdk.core.PS.EW()));
                        jSONObject2.put("interceptor", Zd);
                        jSONObject2.put("success", com.bytedance.sdk.openadsdk.Wd.EW.NP.this.oA());
                        jSONObject2.put(ActionType.LINK, com.bytedance.sdk.openadsdk.Wd.EW.NP.this.EW());
                        jSONObject2.put("interaction_type", ktR);
                        jSONObject2.put("real_interaction_type", com.bytedance.sdk.openadsdk.Wd.EW.NP.this.oIF());
                        if (com.bytedance.sdk.openadsdk.Wd.EW.NP.this.Zd() == 9) {
                            jSONObject2.put("is_act_signals_api_available", com.bytedance.sdk.openadsdk.Wd.EW.NP.this.dZO());
                            jSONObject2.put("is_act_signals_callback", com.bytedance.sdk.openadsdk.Wd.EW.NP.this.seu());
                        }
                        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.Wd.EW.NP.this.bTk())) {
                            jSONObject2.put("exception_msg", com.bytedance.sdk.openadsdk.Wd.EW.NP.this.bTk());
                        }
                        if (Zd == 2 || Zd == 5) {
                            jSONObject2.put("meta", NP.Xlf().toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", e.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void EW(UtC utC, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        NP(utC, str, "open_ad_land_page_links", jSONObject);
    }

    public static void EW(UtC utC, String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final int i, final Map<String, Object> map) {
        EW(System.currentTimeMillis(), utC, str, "start_show_plb", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.42
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z);
                    jSONObject2.put("force", z2);
                    jSONObject2.put("isFromLandingPage", z3);
                    jSONObject2.put("finishing", z4);
                    jSONObject2.put("from", i);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void EW(final UtC utC, final boolean z, String str, final String str2, final long j, final String str3, final String str4, final int i, final String str5) {
        EW(System.currentTimeMillis(), utC, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.lc.43
            /* JADX WARN: Can't wrap try/catch for region: R(12:1|(1:(2:2|3))|(2:5|(11:7|(9:42|11|(1:(1:(1:17))(2:29|(1:31)))(2:32|(2:34|(1:36))(2:37|(1:39)))|18|(1:20)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24)(11:43|(9:45|11|(0)(0)|18|(0)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24))(11:46|(9:48|11|(0)(0)|18|(0)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24)|49|50|51|52|53|22|23|24|(1:(1:54))) */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0055, B:29:0x005d, B:41:0x00d0, B:43:0x00ef, B:44:0x00f9, B:30:0x0073, B:32:0x007b, B:33:0x0091, B:35:0x0095, B:37:0x009d, B:38:0x00b3, B:40:0x00bb, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ef A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0055, B:29:0x005d, B:41:0x00d0, B:43:0x00ef, B:44:0x00f9, B:30:0x0073, B:32:0x007b, B:33:0x0091, B:35:0x0095, B:37:0x009d, B:38:0x00b3, B:40:0x00bb, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public org.json.JSONObject EW() {
                /*
                    Method dump skipped, instructions count: 293
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.Zd.lc.AnonymousClass43.EW():org.json.JSONObject");
            }
        });
    }

    private static boolean EW(int i, String str) {
        int KW;
        try {
            Set<String> TgP = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().TgP();
            if ((i == 1 && TgP != null && TgP.contains(str)) || (KW = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().KW(str)) == 0) {
                return true;
            }
            if (KW != 100) {
                return ((int) ((Math.random() * 100.0d) + 1.0d)) > KW;
            }
            return false;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }
}
