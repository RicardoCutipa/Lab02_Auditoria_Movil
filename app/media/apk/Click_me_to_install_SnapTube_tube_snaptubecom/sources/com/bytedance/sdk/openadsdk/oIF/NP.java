package com.bytedance.sdk.openadsdk.oIF;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Wd.lc;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static final String[] EW = {"gecko-pangle-sg.byteoversea.com"};

    /* loaded from: classes.dex */
    public static class EW {
        private static final NP EW = new NP();
    }

    private static String Zd() {
        String[] ob = PS.Zd().ob();
        if (ob == null) {
            ob = EW;
        }
        String str = ob[new SecureRandom().nextInt(ob.length)];
        if (TextUtils.isEmpty(str)) {
            SecureRandom secureRandom = new SecureRandom();
            String[] strArr = EW;
            return strArr[secureRandom.nextInt(strArr.length)];
        }
        return str;
    }

    public static void lc() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.oIF.NP.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return MP.Zd();
                }
            });
        } catch (Throwable th) {
            ypP.EW("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    public ILoader NP() {
        try {
            return GeckoHubImp.inst(PS.EW()).getGeckoResLoader();
        } catch (Throwable th) {
            ypP.EW("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private NP() {
        try {
            GeckoHubImp.inst(PS.EW());
        } catch (Throwable th) {
            ypP.EW("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static NP EW() {
        return EW.EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(Map<String, UtC> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            for (UtC utC : map.values()) {
                lc.EW(utC, jSONObject);
            }
        } catch (Throwable th) {
            ypP.EW("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void EW(final Map<String, UtC> map) {
        try {
            String EW2 = com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW());
            if (TextUtils.isEmpty(EW2)) {
                return;
            }
            for (UtC utC : map.values()) {
                lc.NP(utC);
            }
            GeckoHubImp.setRandomHost(Zd());
            GeckoHubImp.inst(PS.EW()).preload(EW2, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.oIF.NP.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        UtC utC2 = (UtC) map.get(jSONObject.optString("channel"));
                        if (utC2 != null) {
                            lc.EW.EW(str, jSONObject, utC2);
                        }
                    } else if ("download_gecko_end".equals(str)) {
                        NP.NP(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.oIF.EW());
        } catch (Throwable th) {
            NP(map, null, th.toString());
            ypP.EW("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void EW(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(PS.EW()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                ypP.EW("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel EW(ILoader iLoader, String str, String str2) {
        if (iLoader != null) {
            try {
                return GeckoHubImp.inst(PS.EW()).findResAndMsg(iLoader, str, str2);
            } catch (Throwable th) {
                ypP.EW("GeckoHub", "findRes error", th);
                return null;
            }
        }
        return null;
    }

    public int EW(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(PS.EW()).getResCount(iLoader, str);
        } catch (Throwable th) {
            ypP.EW("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
