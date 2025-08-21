package com.bytedance.sdk.openadsdk.fg;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.settings.YB;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.phC.Zd;
import com.bytedance.sdk.openadsdk.phC.lc;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public static final ConcurrentHashMap<String, Object> EW = new ConcurrentHashMap<>();
    private static volatile lc NP;

    public static lc EW(final Context context, final String str) {
        if (NP == null) {
            synchronized (EW.class) {
                try {
                    if (NP == null) {
                        lc lcVar = new lc(new Zd() { // from class: com.bytedance.sdk.openadsdk.fg.EW.1
                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public ExecutorService EW() {
                                return MP.Zd();
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public Context NP() {
                                Context context2 = context;
                                if (context2 != null) {
                                    return context2;
                                }
                                return PS.EW();
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public Handler Zd() {
                                return Wd.NP();
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public JSONObject bTk() {
                                try {
                                    JSONObject EW2 = YB.EW(rHn.EW(PS.EW(), 0L));
                                    if (!EW2.has("app_id")) {
                                        if (!TextUtils.isEmpty(str)) {
                                            EW2.put("app_id", str);
                                        } else if (TextUtils.isEmpty(seu.NP().Zd())) {
                                            return null;
                                        } else {
                                            EW2.put("app_id", seu.NP().Zd());
                                        }
                                    }
                                    return com.bytedance.sdk.component.utils.EW.EW(EW2);
                                } catch (Throwable th) {
                                    ypP.EW("StrategyUtils", th.getMessage());
                                    return null;
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public String lc() {
                                return "pag_adn_strategy_center";
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public String oA() {
                                return WDI.Zd("/api/ad/union/sdk/strategies/adn");
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public Map<String, String> oIF() {
                                HashMap hashMap = new HashMap();
                                hashMap.put("User-Agent", WDI.lc());
                                return hashMap;
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.Zd
                            public JSONObject EW(JSONObject jSONObject) {
                                int optInt = jSONObject.optInt("cypher", -1);
                                if (optInt != -1 && optInt == 3) {
                                    String lc = com.bytedance.sdk.component.utils.EW.lc(jSONObject.optString("message"));
                                    if (TextUtils.isEmpty(lc)) {
                                        return jSONObject;
                                    }
                                    try {
                                        return new JSONObject(lc);
                                    } catch (Throwable unused) {
                                        return jSONObject;
                                    }
                                }
                                return jSONObject;
                            }
                        });
                        NP = lcVar;
                        lcVar.EW(new com.bytedance.sdk.openadsdk.phC.EW() { // from class: com.bytedance.sdk.openadsdk.fg.EW.2
                            @Override // com.bytedance.sdk.openadsdk.phC.EW
                            public void EW() {
                                com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.fg.EW.2.1
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew.NP("strategy_fetch");
                                        return ew;
                                    }
                                });
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.EW
                            public void NP() {
                                com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.fg.EW.2.2
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew.NP("strategy_fetch");
                                        return ew;
                                    }
                                });
                                com.bytedance.sdk.openadsdk.bTk.EW.EW().NP();
                                com.bytedance.sdk.openadsdk.du.EW.lc.EW().NP();
                            }

                            @Override // com.bytedance.sdk.openadsdk.phC.EW
                            public void EW(int i, String str2) {
                                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.fg.EW.2.3
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew.NP("strategy_fetch");
                                        return ew;
                                    }
                                });
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    private static lc NP() {
        return EW(PS.EW(), seu.NP().Zd());
    }

    public static int EW(String str, int i) {
        lc NP2 = NP();
        return NP2 != null ? NP2.EW(str, i) : i;
    }

    public static boolean EW(String str, boolean z) {
        lc NP2 = NP();
        return NP2 != null ? NP2.EW(str, z) : z;
    }

    public static String EW(String str, String str2) {
        lc NP2 = NP();
        return NP2 != null ? NP2.EW(str, str2) : str2;
    }

    public static int EW(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = EW;
            Object obj = concurrentHashMap.get(str3);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String EW2 = NP().EW(str, "");
                if (TextUtils.isEmpty(EW2)) {
                    return i;
                }
                int optInt = new JSONObject(EW2).optInt(str2, i);
                concurrentHashMap.put(str3, Integer.valueOf(optInt));
                return optInt;
            } catch (Throwable th) {
                ypP.EW("StrategyUtils", th.getMessage());
            }
        }
        return i;
    }

    public static void EW() {
        lc NP2 = NP();
        if (NP2 != null) {
            NP2.EW();
        }
    }
}
