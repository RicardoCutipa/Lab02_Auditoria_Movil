package com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oA.bTk;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
@JProtect
/* loaded from: classes.dex */
public class lc extends bTk {
    private long xW;

    public lc(Context context, String str) {
        super(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void NP(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
            if (lcVar != null) {
                NP.EW().EW(this.bTk, new oA(lcVar, btk, this.xW, this.dZO));
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public boolean k_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, NP.lc lcVar2) {
        this.xW = SystemClock.currentThreadTimeMillis();
        NP.EW().EW(this.bTk, this.xW);
        this.dZO = lcVar;
        this.XiW = com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW(lcVar);
        this.pi = null;
        this.AVU = lcVar2;
        dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.bTk, com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA, com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        super.EW(ew, btk);
        NP.EW().EW(this.bTk, btk.dms(), this.xW, ew);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void EW(List<Jjt> list) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar;
        super.EW(list);
        Map<String, List<oA>> oA = NP.EW().oA(this.bTk);
        if (oA == null || oA.keySet() == null) {
            return;
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.lc.lc> copyOnWriteArrayList = new CopyOnWriteArrayList();
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(oA.keySet());
        for (String str : arrayList) {
            List<oA> list2 = oA.get(str);
            if (list2 != null && list2.size() > 0) {
                for (oA oAVar : list2) {
                    if (oAVar != null && (lcVar = oAVar.EW) != null && lcVar.pi()) {
                        copyOnWriteArrayList.add(oAVar.EW);
                    }
                }
            }
        }
        if (copyOnWriteArrayList.size() == 0) {
            return;
        }
        if (!rHn.EW(list)) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : copyOnWriteArrayList) {
                Iterator<Jjt> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Jjt next = it2.next();
                        if (lcVar2 != null && next != null && lcVar2.rkJ().equals(next.Mw())) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Handling pre-caching logic...Ads that have responded: " + lcVar2.rkJ() + "It is not in the waterFall list of severBidding and needs to be removed");
                            copyOnWriteArrayList.remove(lcVar2);
                            break;
                        }
                    }
                }
            }
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : copyOnWriteArrayList) {
                if (lcVar3 != null) {
                    oA.remove(lcVar3.rkJ());
                }
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "processing pre -cache logic ... uninvited ordinary advertisements, ordinary advertisements are filtered out");
    }
}
