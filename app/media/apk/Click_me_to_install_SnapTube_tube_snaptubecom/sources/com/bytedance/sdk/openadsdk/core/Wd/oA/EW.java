package com.bytedance.sdk.openadsdk.core.Wd.oA;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.EW.EW.EW.lc.lc;
import com.bytedance.sdk.component.NP.EW.oIF;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.AJB;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.YB;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.seu;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import o.j02;
import o.wz1;
import o.zz1;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public static final j02 EW = new wz1();

    private static void NP(lc lcVar, UtC utC, AdSlot adSlot) {
        if (EW(lcVar)) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW("load_video_start", new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(utC, WDI.lc(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(utC, (String) null, -1, lcVar), new YB(lcVar.dms(), lcVar.AJB() ? lcVar.seu() : lcVar.lc())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc(lc lcVar, UtC utC, AdSlot adSlot) {
        if (!EW(lcVar)) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(utC, WDI.lc(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(utC, (String) null, -1, lcVar), new seu(lcVar.dms(), lcVar.lc())));
    }

    public static void EW(final lc lcVar, final j02.a aVar) {
        UtC utC;
        AdSlot adSlot;
        if ((lcVar.lc() > 0 || lcVar.AJB()) && lcVar.Jjt() != -2) {
            boolean z = true;
            if (lcVar.Jjt() != 1) {
                lcVar.Zd(6000);
                lcVar.oA(6000);
                lcVar.bTk(6000);
                boolean z2 = lcVar.oA("material_meta") != null && (lcVar.oA("material_meta") instanceof UtC);
                z = (lcVar.oA("ad_slot") == null || !(lcVar.oA("ad_slot") instanceof AdSlot)) ? false : false;
                if (z2 && z) {
                    utC = (UtC) lcVar.oA("material_meta");
                    AdSlot adSlot2 = (AdSlot) lcVar.oA("ad_slot");
                    NP(lcVar, utC, adSlot2);
                    adSlot = adSlot2;
                } else {
                    utC = null;
                    adSlot = null;
                }
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                final UtC utC2 = utC;
                final AdSlot adSlot3 = adSlot;
                final j02.a aVar2 = new j02.a() { // from class: com.bytedance.sdk.openadsdk.core.Wd.oA.EW.1
                    @Override // o.j02.a
                    public void EW(lc lcVar2, int i) {
                        j02.a aVar3 = j02.a.this;
                        if (aVar3 != null) {
                            aVar3.EW(lcVar2, i);
                        }
                        if (utC2 == null || adSlot3 == null) {
                            return;
                        }
                        EW.NP(lcVar, utC2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime);
                    }

                    @Override // o.j02.a
                    public void NP(lc lcVar2, int i) {
                        AdSlot adSlot4;
                        j02.a aVar3 = j02.a.this;
                        if (aVar3 != null) {
                            aVar3.EW(lcVar2, i);
                        }
                        UtC utC3 = utC2;
                        if (utC3 != null && (adSlot4 = adSlot3) != null) {
                            EW.lc(lcVar, utC3, adSlot4);
                        }
                        lcVar.Wd();
                    }

                    @Override // o.j02.a
                    public void EW(lc lcVar2, int i, String str) {
                        j02.a aVar3 = j02.a.this;
                        if (aVar3 != null) {
                            aVar3.EW(lcVar2, i, str);
                        }
                        if (utC2 == null || adSlot3 == null) {
                            return;
                        }
                        EW.NP(lcVar, utC2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime, i, str);
                    }
                };
                if (!EW(lcVar.dms())) {
                    if (aVar != null) {
                        aVar.EW(lcVar, 404, "unexpected url: " + lcVar.dms());
                    }
                    NP(lcVar, utC, adSlot, SystemClock.elapsedRealtime() - elapsedRealtime, -1, "video url is invalid");
                    return;
                }
                dZO dzo = new dZO("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.Wd.oA.EW.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Build.VERSION.SDK_INT >= 23) {
                            try {
                                EW.EW.a(PS.EW(), lcVar, aVar2);
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        zz1.a().b(lcVar);
                    }
                };
                if (MP.oA()) {
                    MP.NP(dzo);
                    return;
                } else {
                    dzo.run();
                    return;
                }
            }
        }
        if (aVar != null) {
            aVar.EW(lcVar, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(lc lcVar, UtC utC, AdSlot adSlot, long j, int i, String str) {
        if (EW(lcVar)) {
            String lc = WDI.lc(adSlot.getDurationSlotType());
            JSONObject EW2 = com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(utC, (String) null, -1, lcVar);
            AJB ajb = new AJB();
            ajb.EW(lcVar.dms());
            ajb.EW(lcVar.lc());
            ajb.NP(j);
            ajb.EW(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            ajb.NP(str);
            ajb.lc("");
            com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(utC, lc, EW2, ajb));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(lc lcVar, UtC utC, AdSlot adSlot, long j) {
        if (EW(lcVar)) {
            String lc = WDI.lc(adSlot.getDurationSlotType());
            JSONObject EW2 = com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(utC, (String) null, -1, lcVar);
            ypP ypp = new ypP();
            ypp.EW(lcVar.dms());
            ypp.EW(lcVar.lc());
            ypp.NP(j);
            if (lcVar.du() == 1) {
                ypp.lc(1L);
            } else {
                ypp.lc(0L);
            }
            com.bytedance.sdk.openadsdk.Wd.lc.EW("load_video_success", new com.bytedance.sdk.openadsdk.Zd.oA.NP.EW(utC, lc, EW2, ypp));
        }
    }

    private static boolean EW(lc lcVar) {
        return Build.VERSION.SDK_INT >= 23 || lcVar.Jjt() != 0;
    }

    public static boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return oIF.lc(str) != null;
    }
}
