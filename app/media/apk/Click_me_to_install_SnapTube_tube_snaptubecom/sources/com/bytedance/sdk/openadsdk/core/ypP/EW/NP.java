package com.bytedance.sdk.openadsdk.core.ypP.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static volatile NP EW;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(int i, String str, String str2);

        void EW(JSONObject jSONObject, String str);
    }

    private void NP(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.ypP.EW.EW ew = new com.bytedance.sdk.openadsdk.core.ypP.EW.EW();
        ew.lc(str).oA(str3).Zd(str4).NP(str2).EW(str5).EW(Long.valueOf(System.currentTimeMillis()));
        lc.EW().EW(ew);
        NP();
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

    public void EW(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew, String str) {
        if (ew == null) {
            return;
        }
        if (TextUtils.isEmpty(ew.EW())) {
            ypP.EW("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str2 = str + "_" + ew.EW();
        final String lc = ew.lc();
        final String NP = ew.NP();
        final String Zd = ew.Zd();
        String oA = ew.oA();
        if (TextUtils.isEmpty(oA)) {
            if (str.equals("ad")) {
                oA = seu.NP().Zd();
            } else if (str.equals("adv3")) {
                oA = seu.NP().Zd() + "_v3";
            }
        }
        final String str3 = oA;
        MP.EW(new dZO("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.NP.1
            @Override // java.lang.Runnable
            public void run() {
                NP.this.EW(str2, lc, NP, Zd, str3);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        int Zd = PS.Zd().Zd();
        if (Zd <= 0) {
            Zd = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.ypP.EW.EW> NP = lc.EW().NP();
        if (NP == null || NP.isEmpty() || Zd >= NP.size()) {
            if (NP == null) {
                return;
            }
            NP.size();
            return;
        }
        int size = (int) (NP.size() - (Zd * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.ypP.EW.EW ew : NP) {
            treeMap.put(ew.Zd(), ew);
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                com.bytedance.sdk.openadsdk.core.ypP.EW.EW ew2 = (com.bytedance.sdk.openadsdk.core.ypP.EW.EW) entry.getValue();
                if (ew2 != null) {
                    hashSet.add(ew2.EW());
                }
            }
        }
        EW(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, String str2, String str3, String str4, String str5) {
        if (EW(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            NP(str2, str3, str5, str4, str);
        } else if (TextUtils.isEmpty(str4)) {
            EW(str2, str, str3, str5, (EW) null);
        } else {
            NP(str2, str3, str5, str4, str);
        }
    }

    public void EW(String str, String str2, String str3, String str4, String str5, final EW ew) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (ew != null) {
                ew.EW(1, "id  or md5 is empty", "net");
                return;
            }
            return;
        }
        String str6 = str + "_" + str3;
        com.bytedance.sdk.openadsdk.core.ypP.EW.EW EW2 = EW(str6, str4);
        if (EW2 != null && !TextUtils.isEmpty(EW2.oA())) {
            EW(EW2);
            if (ew != null) {
                try {
                    ew.EW(new JSONObject(EW2.oA()), ImagesContract.LOCAL);
                    return;
                } catch (JSONException unused) {
                    ew.EW(2, "parse json exception data is " + EW2.oA(), ImagesContract.LOCAL);
                    return;
                }
            }
            return;
        }
        EW(str2, str6, str4, str5, new EW() { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.NP.2
            @Override // com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW
            public void EW(JSONObject jSONObject, String str7) {
                EW ew2 = ew;
                if (ew2 != null) {
                    ew2.EW(jSONObject, str7);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW
            public void EW(int i, String str7, String str8) {
                EW ew2 = ew;
                if (ew2 != null) {
                    ew2.EW(i, str7, str8);
                }
            }
        });
    }

    private void EW(final String str, final String str2, final String str3, final String str4, final EW ew) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (ew != null) {
                ew.EW(1, "template url or id  or md5 is empty", "net");
                return;
            }
            return;
        }
        com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
        lc.NP(str);
        lc.EW(7);
        lc.EW("load_ug_t");
        lc.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.NP.3
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                if (np == null) {
                    return;
                }
                if (np.bTk()) {
                    String Zd = np.Zd();
                    if (TextUtils.isEmpty(Zd)) {
                        EW ew2 = ew;
                        if (ew2 != null) {
                            ew2.EW(3, "net data is null", "net");
                            return;
                        }
                        return;
                    }
                    lc.EW().EW(new com.bytedance.sdk.openadsdk.core.ypP.EW.EW().EW(str2).NP(str3).lc(str).oA(str4).Zd(Zd).EW(Long.valueOf(System.currentTimeMillis())));
                    NP.this.NP();
                    if (ew != null) {
                        try {
                            ew.EW(new JSONObject(Zd), "net");
                            return;
                        } catch (JSONException unused) {
                            ew.EW(2, "parse json exception data is".concat(String.valueOf(Zd)), "net");
                            return;
                        }
                    }
                    return;
                }
                EW ew3 = ew;
                if (ew3 != null) {
                    ew3.EW(3, "net code error code is " + np.EW() + " message is " + np.NP(), "net");
                }
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                EW ew2 = ew;
                if (ew2 != null) {
                    ew2.EW(3, "net error " + iOException.getMessage(), "net");
                }
            }
        });
    }

    public Set<com.bytedance.sdk.openadsdk.core.ypP.EW.EW> EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return lc.EW().EW(str);
    }

    public String EW(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.ypP.EW.EW EW2 = EW(str + "_" + str2, str3);
        if (EW2 == null) {
            return null;
        }
        EW(EW2);
        return EW2.oA();
    }

    private com.bytedance.sdk.openadsdk.core.ypP.EW.EW EW(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return lc.EW().EW(str, str2);
    }

    private void EW(final com.bytedance.sdk.openadsdk.core.ypP.EW.EW ew) {
        ew.EW(Long.valueOf(System.currentTimeMillis()));
        MP.EW(new dZO("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.NP.4
            @Override // java.lang.Runnable
            public void run() {
                lc.EW().EW(ew);
            }
        }, 10);
    }

    public void EW(Set<String> set) {
        try {
            lc.EW().EW(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
