package com.bytedance.sdk.openadsdk.mediation.Zd.NP;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.AJB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class oA implements Zd {
    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.NP.Zd
    @JProtect
    public void EW(Map<String, com.bytedance.sdk.openadsdk.mediation.EW.oA> map, Context context, final NP np, @NonNull final Zd.EW ew) {
        if (np != null && np.EW != null && np.Zd != null && !rHn.EW(np.NP)) {
            String jio = np.Zd.jio();
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(np.EW.Jjt()) + "start server bidding network request...");
            bTk.EW(np.EW, jio);
            final seu seuVar = new seu();
            final int[] iArr = {4};
            com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.EW().EW(map, context, np.EW, np.NP, np.lc, np.Zd, np.oA, np.bTk, seuVar, new EW.InterfaceC0184EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA.1
                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.InterfaceC0184EW
                public void EW(AJB ajb) {
                    oA oAVar = oA.this;
                    seu seuVar2 = seuVar;
                    NP np2 = np;
                    oAVar.EW(seuVar2, np2.EW, np2.Zd, iArr[0], ajb, ew);
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.InterfaceC0184EW
                public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew2) {
                    oA.this.EW(seuVar, iArr[0], ew2, np.EW, ew);
                }
            });
            return;
        }
        ew.EW(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(seu seuVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar, int i, AJB ajb, Zd.EW ew) {
        EW ew2;
        int i2;
        Jjt bTk;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response.......");
        long oA = seuVar.oA();
        if (oAVar != null && ajb != null && !rHn.EW(ajb.EW())) {
            List<YB> EW = ajb.EW();
            ew2 = new EW();
            ew2.dZO = EW.size();
            ew2.seu = EW;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("winners : {");
            for (YB yb : EW) {
                if (yb != null && (bTk = oAVar.bTk(yb.seu())) != null) {
                    Jjt Zd = bTk.Zd();
                    sb.append(" [ AdnName:" + Zd.Wd() + ",slotId:" + Zd.Mw() + ",loadSort:" + Zd.Ps() + ",showSort:" + Zd.rHn() + "] ");
                    Zd.EW(yb);
                    yb.EW(bTk.Uo());
                    arrayList.add(Zd);
                }
            }
            sb.append("}");
            if (rHn.EW(arrayList)) {
                r6 = rHn.EW(ajb.oA()) ? i : 2;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response failed...: data is returned, but no winner data...");
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response successfully...:" + sb.toString());
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(arrayList);
                List<Jjt> EW2 = EW(ajb.oA(), oAVar);
                if (EW2 != null && EW2.size() > 0) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response is successful...waterfall+server bidding material...");
                    copyOnWriteArrayList.addAll(EW2);
                    i2 = 1;
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response is successful...server bidding material...");
                    i2 = 3;
                }
                ew2.EW = copyOnWriteArrayList;
                r6 = i2;
            }
        } else {
            if (ajb == null || rHn.EW(ajb.oA())) {
                r6 = i;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response failed...no serverBiddingModel related data was returned");
            ew2 = null;
        }
        if (ajb != null) {
            String lc = ajb.lc();
            if (!TextUtils.isEmpty(lc)) {
                if (ew2 == null) {
                    ew2 = new EW();
                }
                ew2.lc = lc;
            }
            if (ajb.Zd()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding found that the config has expired, and the configuration needs to be pulled again...:");
                if (ew2 == null) {
                    ew2 = new EW();
                }
                ew2.NP = true;
            }
            if (!rHn.EW(ajb.NP())) {
                if (ew2 == null) {
                    ew2 = new EW();
                }
                ew2.Zd = ajb.NP();
            }
        }
        if (ew2 == null) {
            ew2 = new EW();
        }
        ew2.oA = r6;
        ew2.bTk = oA;
        if (ew != null) {
            ew.EW(ew2, seuVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(seu seuVar, int i, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Zd.EW ew2) {
        int i2 = (ew == null || ew.EW != -1) ? 5 : 4;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(lcVar.Jjt()) + "server bidding network request response failed...onFail result:" + i2);
        EW ew3 = new EW();
        ew3.oA = i2;
        ew3.bTk = seuVar.oA();
        ew3.oIF = ew;
        if (ew2 != null) {
            ew2.EW(ew3, seuVar);
        }
    }

    @JProtect
    private List<Jjt> EW(List<Jjt> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar) {
        ArrayList arrayList = null;
        if (list != null && list.size() != 0 && oAVar != null && oAVar.WDI() != null && oAVar.WDI().size() != 0) {
            arrayList = new ArrayList();
            for (Jjt jjt : oAVar.WDI()) {
                Iterator<Jjt> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Jjt next = it2.next();
                        if (jjt != null && next != null && jjt.PS() == 0 && !TextUtils.isEmpty(jjt.Mw()) && jjt.Mw().equals(next.Mw())) {
                            arrayList.add(jjt);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
