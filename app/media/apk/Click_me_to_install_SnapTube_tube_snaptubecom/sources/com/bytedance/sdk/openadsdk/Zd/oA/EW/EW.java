package com.bytedance.sdk.openadsdk.Zd.oA.EW;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.EW.EW.EW.lc.lc;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.AJB;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.NP;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Wd;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Zd;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.bTk;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.dZO;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.dms;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.oA;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.seu;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.rHn;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import o.e05;
import o.f02;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static final Map<f02, Jjt> EW = Collections.synchronizedMap(new WeakHashMap());

    public static void Zd(f02 f02Var, Jjt.EW ew) {
        Jjt jjt;
        if (f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        NP np = new NP();
        np.EW(ew.NP());
        np.NP(lc);
        np.EW(ew.Zd());
        np.NP(ew.oA());
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW(oA, jjt.NP(), jjt.lc(), Zd), np);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            ypP.EW("TTAD.VideoEventManager", "", e);
        }
    }

    public static void lc(f02 f02Var, Jjt.EW ew) {
        Jjt jjt;
        if (f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        Wd wd = new Wd(ew.ypP());
        wd.EW(ew.NP());
        wd.NP(lc);
        JSONObject EW3 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW3.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW3, wd);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "play_error", jSONObject);
        } catch (JSONException e2) {
            ypP.EW("TTAD.VideoEventManager", "", e2);
        }
        EW.remove(f02Var);
    }

    public static void oA(f02 f02Var, Jjt.EW ew) {
        Jjt jjt;
        if (f02Var == null || ew == null || ew.seu() <= 0 || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd != null && oA != null) {
            long lc = ew.lc();
            dms dmsVar = new dms();
            dmsVar.EW(ew.NP());
            dmsVar.NP(lc);
            dmsVar.EW(ew.seu());
            JSONObject EW2 = EW(oA, jjt.NP(), jjt.lc(), Zd);
            int i = Zd.Zd;
            if (i > 0) {
                try {
                    EW2.put("play_time", i);
                } catch (JSONException e) {
                    ypP.EW("TTAD.VideoEventManager", "", e);
                }
            }
            com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW2, dmsVar);
            ew2.EW(ew.AJB());
            EW(ew2, "play_buffer");
        }
    }

    public static JSONObject EW(UtC utC, String str, int i, lc lcVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (utC != null) {
                e05 kso = utC.kso();
                if (kso != null) {
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, kso.L());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(kso.F()));
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, kso.q());
                    jSONObject.put("player_type", lcVar.Jjt());
                    jSONObject.put("video_encode_type", lcVar.YB() ? 1 : 0);
                }
                jSONObject.put("dp_creative_type", utC.bv());
            }
        } catch (JSONException e) {
            ypP.EW("TTAD.VideoEventManager", "", e);
        }
        return jSONObject;
    }

    public static void NP(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW<seu> ew) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("load_video_cancel", ew);
    }

    public static void NP(f02 f02Var, Jjt.EW ew) {
        Jjt jjt;
        if (f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        if (lc <= 0 || EW2 <= 0) {
            return;
        }
        oA oAVar = new oA();
        oAVar.EW(ew.NP());
        oAVar.NP(lc);
        JSONObject EW3 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW3.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW3, oAVar);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "feed_continue", jSONObject);
        } catch (JSONException e2) {
            ypP.EW("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW<AJB> ew) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("load_video_error", ew);
    }

    public static void EW(UtC utC, f02 f02Var, lc lcVar) {
        if (utC == null || f02Var == null || lcVar == null) {
            return;
        }
        String EW2 = rHn.EW();
        int i = CacheDirFactory.getICacheDir(utC.eg()).EW(lcVar) ? 1 : 2;
        EW.put(f02Var, new Jjt(SystemClock.elapsedRealtime(), EW2, i, lcVar, utC));
        JSONObject EW3 = EW(utC, EW2, i, lcVar);
        String EW4 = WDI.EW(utC);
        int i2 = lcVar.Zd;
        if (i2 > 0) {
            try {
                EW3.put("play_time", i2);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(utC, EW4, EW3, null);
        ew.EW(lcVar.Jjt() == -1);
        EW(ew, "play_start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String Zd(lc lcVar) {
        return new File(lcVar.NP(), lcVar.Wd()).getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long lc(lc lcVar) {
        if (lcVar == null) {
            return 0L;
        }
        e05 phC = lcVar.YB() ? lcVar.phC() : lcVar.fg();
        if (phC != null) {
            return Double.valueOf(phC.u() * 1000.0d).longValue();
        }
        return 0L;
    }

    public static void NP(f02 f02Var, Jjt.EW ew, oIF oif) {
        if (f02Var == null || ew == null) {
            return;
        }
        oA(f02Var, ew);
        Jjt jjt = EW.get(f02Var);
        if (jjt == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        bTk btk = new bTk();
        btk.NP(ew.NP());
        btk.EW(lc);
        btk.EW(ew.dZO());
        JSONObject EW3 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW3.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW3, btk);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "feed_over", jSONObject, oif);
        } catch (JSONException e2) {
            ypP.EW("TTAD.VideoEventManager", "", e2);
        }
        EW.remove(f02Var);
    }

    public static void EW(Context context, f02 f02Var, Jjt.EW ew, oIF oif) {
        Jjt jjt;
        if (context == null || f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        if (!ew.AJB()) {
            EW(oA, Zd, ew);
        }
        dZO dzo = new dZO();
        dzo.EW(ew.YB() ? 1 : 0);
        dzo.NP(CacheDirFactory.getICacheDir(oA.eg()).NP(Zd));
        dzo.EW(SystemClock.elapsedRealtime() - jjt.EW());
        JSONObject EW2 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW2.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW2, dzo);
        ew2.EW(ew.AJB());
        EW(ew2, "feed_play", oif);
    }

    public static void EW(f02 f02Var, Jjt.EW ew) {
        Jjt jjt;
        if (f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        if (lc <= 0 || EW2 <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.oIF oif = new com.bytedance.sdk.openadsdk.Zd.oA.NP.oIF();
        oif.EW(ew.NP());
        oif.NP(lc);
        JSONObject EW3 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW3.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW3, oif);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "feed_pause", jSONObject);
        } catch (JSONException e2) {
            ypP.EW("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void EW(f02 f02Var, Jjt.EW ew, oIF oif) {
        Jjt jjt;
        if (f02Var == null || ew == null || (jjt = EW.get(f02Var)) == null) {
            return;
        }
        lc Zd = jjt.Zd();
        UtC oA = jjt.oA();
        if (Zd == null || oA == null) {
            return;
        }
        long EW2 = ew.EW();
        long lc = ew.lc();
        Zd zd = new Zd();
        zd.NP(ew.NP());
        zd.EW(lc);
        zd.EW(ew.oIF());
        zd.NP(ew.dZO());
        JSONObject EW3 = EW(oA, jjt.NP(), jjt.lc(), Zd);
        int i = Zd.Zd;
        if (i > 0) {
            try {
                EW3.put("play_time", i);
            } catch (JSONException e) {
                ypP.EW("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(oA, WDI.EW(oA), EW3, zd);
        ew2.EW(ew.AJB());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IntentUtil.DURATION, EW2);
            jSONObject.put("percent", ew.bTk());
            EW(ew2, "feed_break", jSONObject, oif);
        } catch (JSONException e2) {
            ypP.EW("TTAD.VideoEventManager", "", e2);
        }
    }

    private static void EW(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew, String str) {
        EW(ew, str, (JSONObject) null, (oIF) null);
    }

    private static void EW(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew, String str, JSONObject jSONObject) {
        EW(ew, str, jSONObject, (oIF) null);
    }

    private static void EW(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew, String str, oIF oif) {
        EW(ew, str, (JSONObject) null, oif);
    }

    private static void EW(final com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew, String str, final JSONObject jSONObject, final oIF oif) {
        if (ew == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ew.oA() && !TextUtils.isEmpty(ew.NP())) {
            String NP = ew.NP();
            NP.hashCode();
            if (NP.equals("stream") || NP.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), ew.EW(), ew.NP(), str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.1
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                oIF oif2;
                try {
                    JSONObject lc = com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.lc();
                    if (com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.Zd() != null) {
                        com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.Zd().EW(lc);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (oif2 = oif) != null) {
                        oif2.EW(lc);
                    }
                    jSONObject.put("ad_extra_data", lc.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static void EW(final UtC utC, final lc lcVar, final Jjt.EW ew) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                int i;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", EW.lc(lc.this));
                jSONObject.put("player_duration", ew.lc());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", lc.this.dms());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, EW.Zd(lc.this));
                jSONObject.put("player_type", lc.this.Jjt());
                com.bytedance.sdk.openadsdk.Wd.EW.Zd EW2 = com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("pangle_video_play_state");
                UtC utC2 = utC;
                if (utC2 != null) {
                    i = utC2.Kps();
                } else {
                    i = 0;
                }
                return EW2.EW(i).NP(jSONObject.toString());
            }
        });
    }
}
