package com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.oIF;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class NP extends com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW {
    private static volatile NP EW;
    private List<String> YB;
    private int dms;
    private int ypP;
    private final Map<String, Integer> NP = new HashMap();
    private final Map<String, Long> lc = new HashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.NP.lc> Zd = new HashMap();
    private final Map<String, Map<String, List<oA>>> oA = new HashMap();
    private final Map<String, Map<String, com.bytedance.sdk.openadsdk.mediation.NP.EW>> bTk = new HashMap();
    private final Map<String, Boolean> oIF = new HashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc> dZO = new HashMap();
    private boolean seu = false;
    private int AJB = 20;

    /* loaded from: classes.dex */
    public class EW {
        private final Context NP;
        private final int Zd;
        private final InterfaceC0183NP bTk;
        private int dZO;
        private final int lc;
        private final List<oIF> oA;
        private int oIF;

        public EW(Context context, List<oIF> list, int i, int i2, InterfaceC0183NP interfaceC0183NP) {
            this.NP = context;
            this.oA = list;
            this.lc = i;
            this.Zd = i2;
            this.bTk = interfaceC0183NP;
            this.oIF = list.size();
            this.dZO = list.size();
        }

        public static /* synthetic */ int NP(EW ew) {
            int i = ew.oIF;
            ew.oIF = i - 1;
            return i;
        }

        public static /* synthetic */ int lc(EW ew) {
            int i = ew.dZO;
            ew.dZO = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void EW() {
            oIF remove;
            for (int i = 0; i < this.lc; i++) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, ": parallel request index:".concat(String.valueOf(i)));
                if (this.oA.size() > 0 && (remove = this.oA.remove(0)) != null) {
                    com.bytedance.sdk.openadsdk.mediation.NP.lc EW = com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW(remove.EW());
                    String str = remove.NP().get(0);
                    if (EW != null) {
                        if (EW.MsH() == 1) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Banner type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                        } else if (EW.MsH() == 2) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Interstitial type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                        } else if (EW.MsH() == 9) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Draw type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                        } else {
                            NP.this.EW(str, EW);
                            NP.this.EW(this.NP, str, 5, 0, new lc() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW.1
                                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.lc
                                public void EW(String str2, boolean z) {
                                    boolean z2;
                                    EW.NP(EW.this);
                                    if (!z) {
                                        EW.lc(EW.this);
                                    }
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- pendingLoadNum: " + EW.this.oIF);
                                    if (EW.this.oIF <= 0 && EW.this.bTk != null) {
                                        InterfaceC0183NP interfaceC0183NP = EW.this.bTk;
                                        if (EW.this.dZO <= 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        interfaceC0183NP.EW(z2);
                                    }
                                }
                            });
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is empty, the slot: ".concat(String.valueOf(str)));
                    }
                }
            }
            if (this.oA.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW.2
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.EW();
                    }
                }, this.Zd * 1000);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0183NP {
        void EW(boolean z);
    }

    /* loaded from: classes.dex */
    public interface lc {
        void EW(String str, boolean z);
    }

    private NP() {
    }

    public List<oA> Zd(String str) {
        ArrayList arrayList = new ArrayList();
        Map<String, List<oA>> map = this.oA.get(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                List<oA> list = map.get(str2);
                if (list != null && list.size() > 0) {
                    arrayList.addAll(list);
                }
            }
        }
        if (map != null) {
            map.clear();
        }
        Map<String, com.bytedance.sdk.openadsdk.mediation.NP.EW> map2 = this.bTk.get(str);
        if (map2 != null) {
            map2.clear();
        }
        return arrayList;
    }

    public Map<String, List<oA>> oA(String str) {
        return this.oA.get(str);
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc lc(String str) {
        return this.dZO.get(str);
    }

    public void lc(final Context context, final String str, final int i) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.3
            @Override // java.lang.Runnable
            public void run() {
                NP.this.EW(context, str, 6, i, (lc) null);
            }
        });
    }

    public int NP(String str, int i) {
        Integer num;
        if (i == 2 || (num = this.NP.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public int lc() {
        return this.ypP;
    }

    public static NP EW() {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        EW = new NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.lc NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.Zd.get(str);
    }

    @JProtect
    private void NP(String str, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        Map<String, List<oA>> map = this.oA.get(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                List<oA> list = map.get(str2);
                if (list != null && list.size() > 0 && list.get(0) != null) {
                    oA oAVar = list.get(0);
                    if (EW(oAVar, oAVar.lc(), lcVar, "polymerization pre -campaign") != -1) {
                        map.put(str2, null);
                    }
                }
            }
        }
    }

    public int Zd() {
        return this.dms;
    }

    public void EW(String str, int i) {
        this.NP.put(str, Integer.valueOf(i));
    }

    public void EW(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.lc.put(str, Long.valueOf(j));
    }

    public Long EW(String str) {
        return this.lc.get(str);
    }

    public void NP(final Context context, final String str, final int i) {
        if (EW().NP(str, i) == 3) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.2
            @Override // java.lang.Runnable
            public void run() {
                NP.this.EW(context, str, 4, i, (lc) null);
            }
        });
    }

    public void EW(String str, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.Zd.put(str, lcVar);
    }

    public List<String> NP() {
        return this.YB;
    }

    public void EW(String str, String str2, long j, com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        if (EW(str) == null || EW(str).longValue() == j) {
            Map<String, com.bytedance.sdk.openadsdk.mediation.NP.EW> map = this.bTk.get(str);
            if (map == null) {
                map = new HashMap<>();
                this.bTk.put(str, map);
            }
            map.put(str2, ew);
        }
    }

    @JProtect
    public void EW(String str, oA oAVar) {
        if (EW(str) == null || EW(str).longValue() == oAVar.EW()) {
            Map<String, List<oA>> map = this.oA.get(str);
            String rkJ = oAVar.EW.rkJ();
            if (map == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(oAVar);
                HashMap hashMap = new HashMap();
                hashMap.put(rkJ, arrayList);
                this.oA.put(str, hashMap);
                return;
            }
            List<oA> list = map.get(rkJ);
            if (list == null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(oAVar);
                map.put(rkJ, arrayList2);
                return;
            }
            list.add(oAVar);
        }
    }

    @JProtect
    public boolean EW(String str, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str2) {
        this.oIF.put(str, Boolean.FALSE);
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc lcVar2 = this.dZO.get(str);
        boolean z = false;
        if (lcVar2 != null) {
            List<Jjt> XN = lcVar2.XN();
            if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                for (Jjt jjt : XN) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "waterfall: " + jjt.Wd() + ", loadSort: " + jjt.Ps() + ", showSort: " + jjt.rHn() + ", eCpm: " + jjt.phC());
                }
            }
            String EW2 = EW(XN, str, lcVar, lcVar2);
            NP(str, lcVar);
            Map<String, List<oA>> map = this.oA.get(str);
            if (map != null && lcVar2.l_() == 2) {
                int i = 0;
                while (true) {
                    if (i >= XN.size()) {
                        break;
                    }
                    List<oA> list = map.get(XN.get(i).Mw());
                    if (list != null && list.size() > 0) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            if (EW2 != null) {
                if (z) {
                    bTk.EW(this.Zd.get(str), EW2, str2);
                } else {
                    lcVar.dZO(3);
                    bTk.EW(lcVar, EW2, str2);
                }
            }
        }
        return z;
    }

    private String EW(List<Jjt> list, String str, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc lcVar2) {
        List<oA> list2;
        if (list.size() <= 0) {
            return null;
        }
        Map<String, List<oA>> map = this.oA.get(str);
        if (map != null && (list2 = map.get(list.get(0).Mw())) != null && list2.size() > 0 && list2.get(0) != null) {
            oA oAVar = list2.get(0);
            if (EW(oAVar, oAVar.lc(), lcVar, "Juggaining Pre -request") == -1) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "-==-Hit the best ads:" + oAVar.EW.du() + ", loadSort: " + oAVar.EW.XDO() + ", showSort: " + oAVar.EW.oKp());
                return null;
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW> EW2 = EW(list, str, map, lcVar, lcVar2);
        if (EW2.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < EW2.size(); i++) {
                sb.append(EW2.get(i).EW());
                if (i == EW2.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(RequestTimeModel.DELIMITER);
                }
            }
            try {
                String jSONArray = new JSONArray(sb.toString()).toString();
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "adCannotUseInfo: " + jSONArray);
                return jSONArray;
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return null;
    }

    @JProtect
    private List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW> EW(List<Jjt> list, String str, Map<String, List<oA>> map, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc lcVar2) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3;
        List<oA> list2;
        ArrayList arrayList = new ArrayList();
        int lc2 = (lcVar2.l_() == 2 && (lcVar2 instanceof Zd)) ? ((Zd) lcVar2).lc() : 0;
        for (int i = 0; i < list.size() && i < lc2; i++) {
            String Mw = list.get(i).Mw();
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.EW();
            ew.NP(Mw);
            ew.oA(list.get(i).rHn());
            ew.Zd(list.get(i).Ps());
            oA oAVar = (map == null || (list2 = map.get(Mw)) == null || list2.size() <= 0) ? null : list2.get(0);
            if (oAVar != null && (lcVar3 = oAVar.EW) != null) {
                ew.EW(lcVar3.Jjt() ? 1 : 0);
                int EW2 = EW(oAVar, this.Zd.get(str), lcVar, "precaching");
                if (EW2 != -1) {
                    ew.NP(EW2);
                    arrayList.add(ew);
                }
            } else {
                Map<String, com.bytedance.sdk.openadsdk.mediation.NP.EW> map2 = this.bTk.get(str);
                com.bytedance.sdk.openadsdk.mediation.NP.EW ew2 = map2 != null ? map2.get(Mw) : null;
                if (ew2 != null) {
                    ew.NP(3);
                    ew.lc(ew2.lc);
                    ew.EW(ew2.Zd);
                } else {
                    ew.NP(4);
                }
                arrayList.add(ew);
            }
        }
        return arrayList;
    }

    public void EW(final Context context, final String str, final int i) {
        if (EW().NP(str, i) == 3) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.1
            @Override // java.lang.Runnable
            public void run() {
                NP.this.EW(context, str, 2, i, (lc) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Context context, String str, int i, int i2, lc lcVar) {
        int NP = NP(str, i2);
        if (NP != 2 && NP != 3 && i != 5) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "-==-Configure the pre-loading cache, reQ_type:" + NP);
            if (lcVar != null) {
                lcVar.EW(str, false);
            }
        } else if (this.oIF.get(str) != null && this.oIF.get(str).booleanValue()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "-==-has initiated pre-custard, not yet used, this time will not be initiated");
            if (lcVar != null) {
                lcVar.EW(str, true);
            }
        } else {
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.oIF.NP.EW(this.Zd.get(str));
            if (EW2 == null) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "--==-- pre-cache cancellation, adslot is null, rit: " + str);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(str) + "-==-Pre-deposit start request, reQ_type:" + NP);
            Zd zd = new Zd(context, str);
            this.dZO.put(str, zd);
            this.oIF.put(str, Boolean.TRUE);
            EW2.dZO(i);
            zd.EW(EW2, lcVar);
        }
    }

    public void EW(int i) {
        this.AJB = i;
    }

    public void EW(final Context context, final List<oIF> list, final int i, final int i2) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.4
            @Override // java.lang.Runnable
            public void run() {
                int i3;
                int i4;
                if (NP.this.seu) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Note: pre -load Preload can only call once");
                } else if (context == null) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "pre -loaded the Activity passed in Preload cannot be null");
                } else {
                    List list2 = list;
                    if (list2 != null && list2.size() > 0) {
                        NP.this.seu = true;
                        NP.this.ypP = i;
                        NP.this.dms = i2;
                        NP.this.YB = new ArrayList();
                        for (oIF oif : list) {
                            if (oif != null && oif.NP() != null) {
                                NP.this.YB.addAll(oif.NP());
                            }
                        }
                        int i5 = i;
                        if (i5 > 0 && i5 <= 20) {
                            i3 = i5;
                        } else {
                            i3 = 2;
                        }
                        int i6 = i2;
                        if (i6 > 0 && i6 <= 10) {
                            i4 = i6;
                        } else {
                            i4 = 2;
                        }
                        List EW2 = NP.this.EW(list);
                        if (EW2.size() > 0) {
                            new EW(context, EW2, i3, i4, new InterfaceC0183NP() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.4.1
                                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.InterfaceC0183NP
                                public void EW(boolean z) {
                                    if (!z) {
                                        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.NP.EW().EW(NP.this.oA);
                                    }
                                }
                            }).EW();
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "RequestInfos pre -loaded in Preloadinfos cannot be null or size 0");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<oIF> EW(List<oIF> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.AJB;
        HashSet hashSet = new HashSet();
        for (oIF oif : list) {
            if (arrayList.size() >= i) {
                break;
            } else if (oif != null && oif.NP() != null) {
                for (String str : oif.NP()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new oIF(oif.EW(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
