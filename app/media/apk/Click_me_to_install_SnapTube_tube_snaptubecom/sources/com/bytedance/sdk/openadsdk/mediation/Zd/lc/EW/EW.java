package com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.EW.oA;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import com.bytedance.sdk.openadsdk.mediation.NP.lc;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA;
import com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.ypP;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW {
    private static volatile EW dZO;
    private final String[] EW = {"unity"};
    private final Map<String, Integer> NP = new HashMap();
    private final Map<String, Integer> lc = new HashMap();
    private final Map<String, CopyOnWriteArrayList<oA>> Zd = new ConcurrentHashMap();
    private final Map<String, Jjt> oA = new HashMap();
    private final Map<String, String> bTk = new HashMap();
    private final Map<String, Integer> oIF = new HashMap();

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0182EW implements oA.EW {
        private lc NP;

        public C0182EW(lc lcVar) {
            this.NP = lcVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
        public void EW() {
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
        public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, bTk btk) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(lcVar);
            EW(arrayList, btk);
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
        public void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, bTk btk) {
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
                if (lcVar != null) {
                    lcVar.EW(SystemClock.elapsedRealtime());
                    arrayList.add(new com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA(lcVar, btk, 0L, this.NP));
                }
            }
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = ((com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA) arrayList.get(0)).EW;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising replication: SHOW, the advertising cache is successful when the show-" + lcVar2.du() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.eZ(), lcVar2.YB()) + ", adslotid:" + lcVar2.rkJ() + ", number ad:" + arrayList.size());
                EW.this.EW(lcVar2.rkJ(), arrayList);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
        public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, bTk btk) {
            if (ew == null || btk == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising replication: SHOW, the pre-required advertising cache fails-" + btk.YB() + ", " + btk.dms() + ", " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(btk.NP(), btk.EW()) + ", errCode: " + ew.lc + ",msg=" + ew.Zd);
        }
    }

    private EW() {
    }

    private int NP(String str, lc lcVar, boolean z) {
        String str2;
        boolean z2;
        int i;
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> copyOnWriteArrayList = this.Zd.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            if (lcVar != null) {
                str2 = lcVar.Jjt();
            } else {
                str2 = "";
            }
            ArrayList arrayList = new ArrayList();
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar = null;
            boolean z3 = false;
            for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 : copyOnWriteArrayList) {
                PAGMBaseAd.AdIsReadyStatus ltG = oAVar2.EW.ltG();
                if (ltG == PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY) {
                    z2 = EW(str2, oAVar2.EW);
                } else if (ltG != PAGMBaseAd.AdIsReadyStatus.AD_IS_READY) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    if (com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW(oAVar2.lc(), lcVar, oAVar2.EW)) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising reuse: successful reuse: -------" + oAVar2.EW.du() + ", adSlotId: " + str);
                        z3 = true;
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising: adslot does not meet -------" + oAVar2.EW.du() + ", adSlotId: " + str);
                        i = 6;
                    }
                } else {
                    copyOnWriteArrayList.remove(oAVar2);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising repeated: The advertisement has expired -------" + oAVar2.EW.du() + ", adSlotId: " + str);
                    i = 5;
                }
                if (oAVar == null) {
                    oAVar = oAVar2;
                }
                com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW();
                ew.Zd(oAVar2.EW.XDO());
                ew.oA(oAVar2.EW.oKp());
                ew.NP(oAVar2.EW.rkJ());
                ew.NP(i);
                ew.EW(oAVar2.EW.Jjt() ? 1 : 0);
                arrayList.add(ew);
            }
            if (z3) {
                return 3;
            }
            if (z && oAVar != null) {
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, oAVar.EW, EW(arrayList));
                return 2;
            }
            return 2;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising reuse: There is no advertising cache at present ----- adnslotid:".concat(String.valueOf(str)));
        return 1;
    }

    public boolean Zd(String str, String str2, int i) {
        if (i == 2) {
            return false;
        }
        Map<String, Integer> map = this.NP;
        Integer num = map.get(str + "_" + str2);
        return num != null && num.intValue() == 1;
    }

    public void lc(String str, String str2, int i) {
        Map<String, Integer> map = this.NP;
        map.put(str + "_" + str2, Integer.valueOf(i));
    }

    public void oA(String str, String str2, int i) {
        Map<String, Integer> map = this.lc;
        map.put(str + "_" + str2, Integer.valueOf(i));
    }

    public boolean lc(String str, String str2) {
        Map<String, Integer> map = this.lc;
        Integer num = map.get(str + "_" + str2);
        return num != null && num.intValue() == 1;
    }

    public Jjt oA(String str, String str2) {
        Map<String, Jjt> map = this.oA;
        return map.get(str + "_" + str2);
    }

    public static EW EW() {
        if (dZO == null) {
            synchronized (EW.class) {
                try {
                    if (dZO == null) {
                        dZO = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dZO;
    }

    public void Zd(String str, String str2) {
        this.bTk.put(str, str2);
    }

    public void EW(String str, String str2, Jjt jjt, int i) {
        if (jjt != null) {
            Map<String, Jjt> map = this.oA;
            map.put(str + "_" + str2, jjt);
        }
        this.oIF.put(str2, Integer.valueOf(i));
    }

    public String EW(String str) {
        return this.bTk.get(str);
    }

    public void EW(final String str, final lc lcVar, final Map<String, Object> map, final boolean z, final com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk btk, final ypP ypp, final Context context, final NP np) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.1
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                String str4;
                com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar;
                List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> list = (List) EW.this.Zd.get(str);
                ArrayList arrayList = new ArrayList();
                if (list != null && list.size() > 0) {
                    for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 : list) {
                        if (oAVar2 != null && oAVar2.EW.Jjt()) {
                            list.remove(oAVar2);
                            arrayList.add(oAVar2);
                        }
                    }
                }
                boolean z2 = false;
                String str5 = "";
                if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                    if (arrayList.size() <= 0 || (oAVar = (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA) arrayList.get(0)) == null) {
                        str2 = "";
                        str3 = str2;
                    } else {
                        str3 = com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(oAVar.EW.eZ(), oAVar.EW.YB());
                        str2 = oAVar.EW.du();
                    }
                    StringBuilder sb = new StringBuilder("--==-- ad reuse: cache removal during show -----:");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str3);
                    sb.append(", ");
                    sb.append(str);
                    if (arrayList.size() > 0) {
                        str4 = ", size: " + arrayList.size();
                    } else {
                        str4 = "The number of removed ads is 0";
                    }
                    sb.append(str4);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, sb.toString());
                }
                lc lcVar2 = lcVar;
                if (lcVar2 != null) {
                    str5 = lcVar2.Jjt();
                }
                lc lcVar3 = lcVar;
                z2 = (lcVar3 == null || lcVar3.MsH() == 1) ? true : true;
                if (z && !z2 && EW.this.lc(str5, str)) {
                    EW.this.EW(str, lcVar, map, context, btk, ypp, np);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ad reuse: pre-request canceled during show,Because: waterfall preloading has been initiated, or there are many ads in the feed, or adn preloading is not enabled, or banner rotation --: " + str);
            }
        });
    }

    public void EW(String str, List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> copyOnWriteArrayList = this.Zd.get(str);
        if (copyOnWriteArrayList != null) {
            for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar : list) {
                if (!EW(copyOnWriteArrayList, oAVar)) {
                    copyOnWriteArrayList.add(oAVar);
                }
            }
            return;
        }
        this.Zd.put(str, new CopyOnWriteArrayList<>(list));
    }

    private boolean EW(List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> list, com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar) {
        for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 : list) {
            if (oAVar2 != null && oAVar != null && oAVar2.EW == oAVar.EW) {
                return true;
            }
        }
        return false;
    }

    public synchronized List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW(String str, lc lcVar) {
        try {
            CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> copyOnWriteArrayList = this.Zd.get(str);
            if (copyOnWriteArrayList == null) {
                return null;
            }
            int phC = lcVar != null ? lcVar.phC() : 1;
            ArrayList<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> arrayList = new ArrayList();
            for (int i = 0; arrayList.size() < phC && i < copyOnWriteArrayList.size(); i++) {
                if (!copyOnWriteArrayList.get(i).NP() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW(copyOnWriteArrayList.get(i).lc(), lcVar, copyOnWriteArrayList.get(i).EW)) {
                    arrayList.add(copyOnWriteArrayList.get(i));
                }
            }
            for (int i2 = 0; arrayList.size() < phC && i2 < copyOnWriteArrayList.size(); i2++) {
                if (copyOnWriteArrayList.get(i2).NP() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW(copyOnWriteArrayList.get(i2).lc(), lcVar, copyOnWriteArrayList.get(i2).EW)) {
                    arrayList.add(copyOnWriteArrayList.get(i2));
                }
            }
            for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar : arrayList) {
                oAVar.EW(true);
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int EW(String str, lc lcVar, boolean z) {
        String Jjt;
        if (lcVar != null) {
            try {
                Jjt = lcVar.Jjt();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            Jjt = "";
        }
        if (NP(Jjt, str) == 0) {
            return NP(str, lcVar, z);
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> copyOnWriteArrayList = this.Zd.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar = null;
            ArrayList arrayList = z ? new ArrayList() : null;
            boolean z2 = false;
            for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 : copyOnWriteArrayList) {
                int EW = EW(oAVar2, oAVar2.lc(), lcVar, "Advertising Reuse");
                if (EW == -1) {
                    z2 = true;
                } else {
                    if (EW != 6) {
                        copyOnWriteArrayList.remove(oAVar2);
                    }
                    if (z) {
                        if (oAVar == null) {
                            oAVar = oAVar2;
                        }
                        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW();
                        ew.Zd(oAVar2.EW.XDO());
                        ew.oA(oAVar2.EW.oKp());
                        ew.NP(oAVar2.EW.rkJ());
                        ew.NP(EW);
                        ew.EW(oAVar2.EW.Jjt() ? 1 : 0);
                        arrayList.add(ew);
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && oAVar != null) {
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, oAVar.EW, EW(arrayList));
            }
            return 2;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "------ ad reuse: currently no ad cache -------adnSlotId: ".concat(String.valueOf(str)));
        return 1;
    }

    private String EW(List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW> list) {
        if (list.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).EW());
                if (i == list.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(RequestTimeModel.DELIMITER);
                }
            }
            try {
                return new JSONArray(sb.toString()).toString();
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ad reuse: adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return list.size() > 0 ? "json error" : "[]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, lc lcVar, Map<String, Object> map, Context context, com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk btk, ypP ypp, NP np) {
        String[] strArr;
        if (lcVar == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising: pre-required cancellation when show, Adslot is empty -------:".concat(String.valueOf(str)));
        } else if (context == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising: pre-required cancellation when the show, context is null ---------:".concat(String.valueOf(str)));
        } else {
            Jjt oA = oA(lcVar.Jjt(), str);
            for (String str2 : this.EW) {
                if (TextUtils.equals(str2, oA.Wd())) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ad reuse: pre-request canceled during show," + str2 + "for singleton mode -------: " + str);
                    return;
                }
            }
            int intValue = this.oIF.get(str) != null ? this.oIF.get(str).intValue() : -1;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ad reuse: pre-request starts during show -------: ".concat(String.valueOf(str)));
            com.bytedance.sdk.openadsdk.mediation.EW.oA EW = oIF.EW(str, oA);
            PAGMAdapter EW2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(oA.Wd());
            if (EW != null && EW2 != null) {
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oA, lcVar, 4, 1);
                if (!YB.EW().lc(lcVar.Jjt(), oA.Mw())) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "ADN code bits are pre -required to trigger the number of times to intercept ...");
                    Pair<String, String> EW3 = YB.EW().EW(lcVar.Jjt(), oA.Mw());
                    if (EW3 != null) {
                        com.bytedance.sdk.openadsdk.mediation.NP.NP.NP np2 = new com.bytedance.sdk.openadsdk.mediation.NP.NP.NP(41041, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41041), (String) EW3.second, (String) EW3.first);
                        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oA, lcVar, EW().EW(oA.Mw()), true, 2, intValue, 4, 1, (com.bytedance.sdk.openadsdk.mediation.NP.EW) np2, -1L);
                        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(np2, lcVar, oA, intValue, 4, 1, EW().EW(oA.Mw()), 0L, (String) null, (String) null, (String) null);
                        return;
                    }
                    return;
                }
                String Jjt = lcVar.Jjt();
                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW4 = TextUtils.isEmpty(Jjt) ? com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(Jjt) : null;
                EW.EW(new C0182EW(lcVar));
                EW.EW(context, oA, oIF.EW(oA, lcVar, map, btk, 4, 1, true, -1L), lcVar, ypp, intValue, np, EW2, EW4, null);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- Advertisement multiplexing: the pre-request has been sent during the show -------: ".concat(String.valueOf(str)));
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(oA, lcVar, 4, 1);
        }
    }
}
