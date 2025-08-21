package com.bytedance.sdk.openadsdk.core.dZO;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.oIF.EW;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Zd.EW.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Wd;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.oA;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class EW {
    public static com.bytedance.sdk.component.oIF.EW EW;
    public static com.bytedance.sdk.component.oIF.EW NP;
    public static Boolean Zd;
    private static Zd bTk;
    public static com.bytedance.sdk.component.oIF.EW lc;
    private static Zd oA;
    private static Zd oIF;

    static {
        try {
            EW.C0122EW EW2 = new EW.C0122EW().EW(true);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            EW = EW2.EW(10000L, timeUnit).NP(10000L, timeUnit).lc(10000L, timeUnit).EW();
            oA = new Zd() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.1
                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(long j) {
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public oA NP() {
                    return new com.bytedance.sdk.openadsdk.core.dZO.lc.NP(EW.EW.NP());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void lc() {
                    com.bytedance.sdk.openadsdk.core.dZO.NP.NP.EW();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(int i) {
                    com.bytedance.sdk.component.NP.EW.Zd EW3 = EW.EW.oA().EW();
                    if (EW3 != null) {
                        EW3.EW(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW() {
                    com.bytedance.sdk.component.oIF.EW.EW();
                }
            };
            long ypP = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().ypP();
            lc = new EW.C0122EW().EW(ypP, timeUnit).NP(ypP, timeUnit).lc(ypP, timeUnit).EW(true).EW();
            oIF = new Zd() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.2
                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(int i) {
                    com.bytedance.sdk.component.NP.EW.Zd EW3 = EW.lc.oA().EW();
                    if (EW3 != null) {
                        EW3.EW(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public oA NP() {
                    return new com.bytedance.sdk.openadsdk.core.dZO.lc.NP(EW.lc.NP());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void lc() {
                    com.bytedance.sdk.openadsdk.core.dZO.NP.NP.EW();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW() {
                    com.bytedance.sdk.component.oIF.EW.EW();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(long j) {
                    YB oA2 = EW.lc.oA();
                    if (oA2 != null) {
                        oA2.NP = j;
                        oA2.Zd = j;
                        oA2.bTk = j;
                    }
                }
            };
            NP = new EW.C0122EW().EW(10000L, timeUnit).NP(10000L, timeUnit).lc(10000L, timeUnit).EW(true).EW();
            bTk = new Zd() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.3
                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(long j) {
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public oA NP() {
                    return new com.bytedance.sdk.openadsdk.core.dZO.lc.NP(EW.NP.NP());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void lc() {
                    com.bytedance.sdk.openadsdk.core.dZO.NP.NP.EW();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW(int i) {
                    com.bytedance.sdk.component.NP.EW.Zd EW3 = EW.NP.oA().EW();
                    if (EW3 != null) {
                        EW3.EW(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd
                public void EW() {
                    com.bytedance.sdk.component.oIF.EW.EW();
                }
            };
        } catch (Throwable unused) {
            ypP.EW("PAGMInitHelper", "PAGMInitHelper static init error");
        }
    }

    public static void EW() {
        try {
            com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().EW(new com.bytedance.sdk.openadsdk.mediation.oA.NP() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.4
                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int AJB() {
                    int seu = seu.NP().seu();
                    if (seu == 1) {
                        return 0;
                    }
                    if (seu == 0) {
                        return 1;
                    }
                    return seu;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public Zd EW() {
                    return EW.oA;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public Zd NP() {
                    return EW.bTk;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public boolean Wd() {
                    dZO.EW();
                    return dZO.lc();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int YB() {
                    return seu.NP().dZO();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public com.bytedance.sdk.openadsdk.mediation.oA.EW.oA Zd() {
                    return new com.bytedance.sdk.openadsdk.mediation.oA.EW.oA() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.4.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.oA
                        public void EW(com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd zd) {
                            com.bytedance.sdk.component.bTk.EW.NP.EW(new com.bytedance.sdk.openadsdk.core.dZO.EW.NP(zd));
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.oA
                        public void EW(int i) {
                            HashMap hashMap = new HashMap();
                            hashMap.put(1, new com.bytedance.sdk.openadsdk.core.dZO.EW.EW());
                            com.bytedance.sdk.component.bTk.EW.dZO.oIF().EW(hashMap);
                            if (com.bytedance.sdk.component.bTk.EW.NP.NP()) {
                                com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(PS.EW(), com.bytedance.sdk.openadsdk.multipro.NP.lc());
                            }
                            if (com.bytedance.sdk.component.bTk.EW.dZO.oIF().AJB() != null) {
                                com.bytedance.sdk.component.bTk.EW.dZO.oIF().AJB().EW(i);
                                com.bytedance.sdk.component.bTk.EW.dZO.oIF().AJB().NP(i);
                                return;
                            }
                            Log.e("PAGMInitHelper", "log control set fail");
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.oA
                        public void EW() {
                            com.bytedance.sdk.component.bTk.EW.NP.bTk();
                        }
                    };
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int bTk() {
                    return dms.YeO().kso();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int dZO() {
                    return dms.NP(PS.EW());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public long dms() {
                    return dms.YeO().tKy();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public Zd lc() {
                    return EW.oIF;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public com.bytedance.sdk.openadsdk.mediation.oA.lc.EW oA() {
                    return new com.bytedance.sdk.openadsdk.mediation.oA.lc.EW() { // from class: com.bytedance.sdk.openadsdk.core.dZO.EW.4.2
                        @Override // com.bytedance.sdk.openadsdk.mediation.oA.lc.EW
                        public List<Wd> EW(String str, int i) {
                            return NP.EW().EW(str, i);
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.oA.lc.EW
                        public void EW(Wd wd) {
                            NP.EW().EW(wd);
                        }
                    };
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int oIF() {
                    return DeviceUtils.lc();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public String seu() {
                    return dms.lc(PS.EW());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP
                public int ypP() {
                    return seu.NP().fg();
                }
            });
        } catch (Throwable unused) {
            ypP.EW("PAGMInitHelper", "PAGMEnvironmentInstance init error");
        }
    }

    public static synchronized boolean EW(Context context) {
        synchronized (EW.class) {
            Boolean bool = Zd;
            if (bool != null) {
                return bool.booleanValue();
            }
            Zd = Boolean.TRUE;
            com.bytedance.sdk.component.NP EW2 = com.bytedance.sdk.component.NP.EW(context, "tt_global_config");
            if (EW2 != null) {
                Zd = Boolean.valueOf(EW2.EW("mediation_switch", true));
            }
            return Zd.booleanValue();
        }
    }
}
