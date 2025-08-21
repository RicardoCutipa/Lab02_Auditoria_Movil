package com.bytedance.sdk.openadsdk.Mw;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private static volatile EW EW;
    private static Boolean NP;
    private static volatile Handler Zd;
    private static volatile HandlerThread lc;

    static {
        HandlerThread handlerThread = new HandlerThread("pag__bus_monitor", 0);
        lc = handlerThread;
        handlerThread.start();
    }

    public static void NP(Zd zd) {
        EW().EW(new oA(zd, 0, 1, 0));
    }

    public static /* synthetic */ Handler lc() {
        return oA();
    }

    private static Handler oA() {
        if (lc != null && lc.isAlive()) {
            if (Zd == null) {
                synchronized (Wd.class) {
                    try {
                        if (Zd == null) {
                            Zd = new Handler(lc.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (Wd.class) {
                try {
                    if (lc != null) {
                        if (!lc.isAlive()) {
                        }
                    }
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    lc = handlerThread;
                    handlerThread.start();
                    Zd = new Handler(lc.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Zd;
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = EW.EW(new NP() { // from class: com.bytedance.sdk.openadsdk.Mw.lc.1
                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public Context getContext() {
                                return PS.EW();
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public Handler getHandler() {
                                return lc.lc();
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public int getOnceLogCount() {
                                int EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("bus_monitor_config", "once_count", 10);
                                if (EW2 > 100 || EW2 < 5) {
                                    return 10;
                                }
                                return EW2;
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public int getOnceLogInterval() {
                                int EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("bus_monitor_config", "once_interval", 10000);
                                if (EW2 < 10000) {
                                    return 10000;
                                }
                                return EW2;
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public int getUploadIntervalTime() {
                                int EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("bus_monitor_config", "interval", 43200000);
                                if (EW2 < 3600000) {
                                    return 86400000;
                                }
                                return EW2;
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public boolean isMonitorOpen() {
                                if (lc.NP != null) {
                                    return lc.NP.booleanValue();
                                }
                                boolean z = false;
                                if (com.bytedance.sdk.openadsdk.fg.EW.EW("bus_monitor_config", "enable", 0) == 1) {
                                    z = true;
                                }
                                Boolean unused = lc.NP = Boolean.valueOf(z);
                                return lc.NP.booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.Mw.NP
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.Mw.NP.EW> list) {
                                if (list != null && !list.isEmpty()) {
                                    for (final com.bytedance.sdk.openadsdk.Mw.NP.EW ew : list) {
                                        com.bytedance.sdk.openadsdk.Wd.lc.EW();
                                        com.bytedance.sdk.openadsdk.Wd.lc.EW("bus_monitor", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.Mw.lc.1.1
                                            @Override // com.bytedance.sdk.openadsdk.Wd.NP
                                            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                                                JSONObject jSONObject = new JSONObject();
                                                try {
                                                    jSONObject.put("sdk_version", ew.NP());
                                                    jSONObject.put("scene", ew.lc());
                                                    jSONObject.put("start_count", ew.Zd());
                                                    jSONObject.put("success_count", ew.oA());
                                                    jSONObject.put("fail_count", ew.bTk());
                                                    jSONObject.put("rit", ew.oIF());
                                                    jSONObject.put(Format.Fields.TAG, ew.dZO());
                                                    jSONObject.put("label", ew.seu());
                                                    jSONObject.put("mediation", ew.YB());
                                                    jSONObject.put("is_init", ew.ypP());
                                                    jSONObject.put("extra", ew.dms());
                                                    return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("bus_monitor").NP(jSONObject.toString());
                                                } catch (Exception e) {
                                                    ypP.EW("BusMonitorUtils", "onMonitorUpload: ", e);
                                                    return null;
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public static void NP() {
        EW().EW(true);
    }

    public static void lc(Zd zd) {
        EW().EW(new oA(zd, 0, 0, 1));
    }

    public static void EW(Zd zd) {
        EW().EW(new oA(zd, 1, 0, 0));
    }
}
