package com.bytedance.sdk.component.adexpress.EW.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF {
    private static volatile oIF EW;
    private AtomicBoolean NP = new AtomicBoolean(false);

    private oIF() {
    }

    private JSONObject lc(String str) {
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        if (lc == null) {
            return null;
        }
        com.bytedance.sdk.component.oIF.NP.NP oIF = lc.oIF();
        oIF.NP(str);
        com.bytedance.sdk.component.oIF.NP EW2 = oIF.EW();
        if (EW2 != null) {
            try {
                if (EW2.bTk() && EW2.Zd() != null) {
                    return new JSONObject(EW2.Zd());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Set<String> NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return bTk.EW().NP(str);
    }

    public static oIF EW() {
        if (EW == null) {
            synchronized (oIF.class) {
                try {
                    if (EW == null) {
                        EW = new oIF();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    private void NP() {
        if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() == null) {
            return;
        }
        int EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().EW();
        if (EW2 <= 0) {
            EW2 = 100;
        }
        List<com.bytedance.sdk.component.adexpress.EW.lc.NP> NP = bTk.EW().NP();
        if (NP == null || NP.isEmpty() || EW2 >= NP.size()) {
            if (NP == null) {
                return;
            }
            NP.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.EW.lc.NP np : NP) {
            treeMap.put(np.oIF(), np);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (NP.size() - (EW2 * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).longValue();
                com.bytedance.sdk.component.adexpress.EW.lc.NP np2 = (com.bytedance.sdk.component.adexpress.EW.lc.NP) entry.getValue();
                if (np2 != null) {
                    hashSet.add(np2.NP());
                }
            }
        }
        EW(hashSet);
        this.NP.set(false);
    }

    public com.bytedance.sdk.component.adexpress.EW.lc.NP EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return bTk.EW().EW(str);
    }

    public void EW(com.bytedance.sdk.component.adexpress.EW.lc.Zd zd, String str) {
        String str2;
        if (zd == null) {
            ypP.EW("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str3 = zd.EW;
        final String str4 = zd.lc;
        final String str5 = zd.NP;
        final String str6 = zd.Zd;
        final String str7 = zd.oA;
        if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null) {
            str2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().dZO();
        } else {
            str2 = "";
        }
        final String str8 = TextUtils.isEmpty(str) ? str2 : str;
        if (TextUtils.isEmpty(str3)) {
            ypP.EW("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.bytedance.sdk.component.adexpress.Zd.Zd.EW(new com.bytedance.sdk.component.dZO.dZO("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.EW.NP.oIF.1
                @Override // java.lang.Runnable
                public void run() {
                    oIF.this.EW(str3, str4, str5, str6, str7, str8);
                }
            }, 10);
        }
    }

    private void NP(String str, String str2, String str3, String str4, String str5, String str6) {
        bTk.EW().EW(new com.bytedance.sdk.component.adexpress.EW.lc.NP().EW(str).NP(str2).lc(str3).Zd(str4).oA(str5).bTk(str6).EW(Long.valueOf(System.currentTimeMillis())), false);
        NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(String str, String str2, String str3, String str4, String str5, String str6) {
        if (EW(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                NP(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4)) {
            EW(str2, str6, str);
        } else if (TextUtils.isEmpty(str3)) {
            EW(str2, str6, str);
        } else {
            NP(str6, str, str3, str2, str4, str5);
        }
        boolean EW2 = dZO.EW(str5);
        if (!NP.oA() || EW2) {
            oA.NP().EW(true);
        }
    }

    private void EW(String str, String str2, String str3) {
        JSONObject lc;
        if (TextUtils.isEmpty(str) || (lc = lc(str)) == null) {
            return;
        }
        String optString = lc.optString("md5");
        String optString2 = lc.optString("version");
        String optString3 = lc.optString("data");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.EW.lc.NP EW2 = new com.bytedance.sdk.component.adexpress.EW.lc.NP().EW(str2).NP(str3).lc(optString).Zd(str).oA(optString3).bTk(optString2).EW(Long.valueOf(System.currentTimeMillis()));
        bTk.EW().EW(EW2, false);
        NP();
        if (dZO.EW(optString2)) {
            EW2.bTk(optString2);
            oA.NP().EW(true);
        }
    }

    public void EW(Set<String> set) {
        try {
            bTk.EW().EW(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
