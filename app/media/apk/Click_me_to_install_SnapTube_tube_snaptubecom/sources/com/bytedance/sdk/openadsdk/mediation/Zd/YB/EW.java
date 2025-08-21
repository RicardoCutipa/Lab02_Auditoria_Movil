package com.bytedance.sdk.openadsdk.mediation.Zd.YB;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class EW {
    public static oA EW(oA oAVar, String str) {
        if (oAVar == null || TextUtils.isEmpty(str) || oAVar.WDI() == null || oAVar.WDI().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Jjt> it2 = oAVar.WDI().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Jjt next = it2.next();
            if (str.equals(next.Mw())) {
                arrayList.add(next.Zd());
                break;
            }
        }
        return EW(oAVar, arrayList);
    }

    public static oA NP(oA oAVar, String str) {
        if (oAVar != null && !TextUtils.isEmpty(str)) {
            String NP = NP.NP(str);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "test tool loaded advertisements ......... single_source:".concat(String.valueOf(NP)));
            String[] split = NP.split("&");
            if (split.length == 2 && oAVar.WDI() != null && oAVar.WDI().size() != 0) {
                String str2 = split[0];
                String str3 = split[1];
                ArrayList arrayList = new ArrayList();
                for (Jjt jjt : oAVar.WDI()) {
                    if (str2.equals(jjt.Wd()) && str3.equals(String.valueOf(jjt.PS()))) {
                        arrayList.add(jjt.Zd());
                    }
                }
                return EW(oAVar, arrayList);
            }
        }
        return null;
    }

    @Nullable
    private static oA EW(oA oAVar, List<Jjt> list) {
        if (list.size() == 0) {
            return null;
        }
        Jjt jjt = list.get(0);
        if (jjt != null && jjt.MsH() && !"pangle".equals(jjt.Wd())) {
            Iterator<Jjt> it2 = oAVar.WDI().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Jjt next = it2.next();
                if (next.MsH() && "pangle".equals(next.Wd())) {
                    list.add(next.Zd());
                    break;
                }
            }
        }
        oA oIF = oAVar.oIF();
        if (oIF.Zd()) {
            oIF.NP(list);
        } else {
            oIF.EW(list);
        }
        Jjt jjt2 = list.get(0);
        jjt2.Zd(0);
        if (jjt2.PS() == 0) {
            oIF.NP(jjt2.phC());
        }
        if (jjt2.PS() == 2) {
            oIF.EW(true);
        }
        if (jjt2.PS() == 1 || jjt2.PS() == 3) {
            oIF.NP(true);
        }
        oIF.oA(0);
        return oIF;
    }

    public static String EW(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("pagm_test_slot_")) {
                return str.substring(15);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
