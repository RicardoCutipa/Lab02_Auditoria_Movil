package com.bytedance.sdk.component.adexpress.EW.NP;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.EW.lc.EW;
import com.bytedance.sdk.component.adexpress.Zd.AJB;
import com.bytedance.sdk.component.utils.ypP;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    static Object EW = new Object();

    public static void EW() {
        oA.NP();
    }

    public static void NP() {
        try {
            dZO.Zd();
            File dZO = oA.dZO();
            if (dZO == null || !dZO.exists()) {
                return;
            }
            if (dZO.getParentFile() != null) {
                com.bytedance.sdk.component.utils.bTk.lc(dZO.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.bTk.lc(dZO);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.bytedance.sdk.component.adexpress.EW.lc.EW Zd() {
        return oA.NP().bTk();
    }

    @Deprecated
    private static String bTk() {
        com.bytedance.sdk.component.adexpress.EW.lc.EW Zd = Zd();
        if (Zd == null) {
            return null;
        }
        return Zd.Zd();
    }

    public static String lc() {
        return bTk.lc();
    }

    public static boolean oA() {
        return oA.NP().oA();
    }

    private static File oIF(String str) {
        List<Pair<String, String>> NP;
        EW.NP oA = Zd().oA();
        if (oA == null || (NP = oA.NP()) == null || NP.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : NP) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(oA.dZO(), (String) pair.first);
            }
        }
        return null;
    }

    public static com.bytedance.sdk.component.adexpress.EW.lc.NP EW(String str) {
        return oIF.EW().EW(str);
    }

    public static String Zd(String str) {
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew;
        com.bytedance.sdk.component.adexpress.EW.lc.EW Zd = Zd();
        if (Zd == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2 = Zd.EW();
            if (EW2 == null || EW2.size() <= 0 || (ew = EW2.get(str)) == null) {
                return null;
            }
            return ew.Zd();
        }
        return bTk();
    }

    public static com.bytedance.sdk.component.adexpress.EW.lc.NP lc(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.EW.lc.NP EW2 = oIF.EW().EW(str);
        if (EW2 != null) {
            EW2.EW(Long.valueOf(System.currentTimeMillis()));
            EW(EW2);
        }
        return EW2;
    }

    private static boolean oA(String str) {
        com.bytedance.sdk.component.adexpress.EW.lc.EW Zd;
        List<EW.C0105EW> bTk;
        if (!oA() || (Zd = Zd()) == null || (bTk = Zd.bTk()) == null) {
            return false;
        }
        for (EW.C0105EW c0105ew : bTk) {
            if (c0105ew != null && TextUtils.equals(str, c0105ew.EW())) {
                return true;
            }
        }
        return false;
    }

    public static void EW(com.bytedance.sdk.component.adexpress.EW.lc.Zd zd) {
        oIF.EW().EW(zd, zd.bTk);
    }

    private static File bTk(String str) {
        if (oA()) {
            for (EW.C0105EW c0105ew : Zd().bTk()) {
                if (c0105ew.EW() != null && c0105ew.EW().equals(str)) {
                    File file = new File(oA.dZO(), com.bytedance.sdk.component.utils.oA.EW(c0105ew.EW()));
                    String EW2 = com.bytedance.sdk.component.utils.oA.EW(file);
                    if (c0105ew.NP() == null || !c0105ew.NP().equals(EW2)) {
                        return null;
                    }
                    return file;
                }
            }
            return null;
        }
        return null;
    }

    private static void EW(final com.bytedance.sdk.component.adexpress.EW.lc.NP np) {
        com.bytedance.sdk.component.adexpress.Zd.Zd.EW(new com.bytedance.sdk.component.dZO.dZO("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.EW.NP.NP.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (NP.EW) {
                    bTk.EW().EW(np, true);
                }
            }
        }, 10);
    }

    public static EW EW(String str, AJB.EW ew, String str2, String str3) {
        File file;
        EW ew2 = new EW();
        if (TextUtils.isEmpty(str3)) {
            file = null;
        } else {
            file = NP(str3, str);
            if (file != null) {
                ew2.EW(1);
            }
        }
        if (file == null && (file = oIF(str)) != null) {
            ew2.EW(3);
        }
        if (file == null && (file = bTk(str)) != null) {
            ew2.EW(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!EW(str, str3)) {
                ew2.EW(4);
            }
        } else if (!oA(str)) {
            ew2.EW(6);
        }
        ew2.NP();
        if (file != null) {
            try {
                ew2.EW(new WebResourceResponse(ew.EW(), "utf-8", new FileInputStream(file)));
            } catch (Throwable th) {
                ypP.EW("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return ew2;
    }

    public static boolean lc(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject == null || (opt = optJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Set<String> NP(String str) {
        return oIF.EW().NP(str);
    }

    private static File NP(String str, String str2) {
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew;
        com.bytedance.sdk.component.adexpress.EW.lc.EW Zd = Zd();
        if (Zd == null || !oA()) {
            return null;
        }
        Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2 = Zd.EW();
        if (EW2.size() == 0 || (ew = EW2.get(str)) == null) {
            return null;
        }
        for (EW.C0105EW c0105ew : ew.bTk()) {
            if (c0105ew.EW() != null && c0105ew.EW().equals(str2)) {
                File file = new File(oA.dZO(), com.bytedance.sdk.component.utils.oA.EW(c0105ew.EW()));
                String EW3 = com.bytedance.sdk.component.utils.oA.EW(file);
                if (c0105ew.NP() == null || !c0105ew.NP().equals(EW3)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean NP(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }

    private static boolean EW(String str, String str2) {
        com.bytedance.sdk.component.adexpress.EW.lc.EW Zd;
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew;
        if (!oA() || (Zd = Zd()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2 = Zd.EW();
        if (EW2.size() == 0 || (ew = EW2.get(str2)) == null) {
            return false;
        }
        for (EW.C0105EW c0105ew : ew.bTk()) {
            if (c0105ew != null && TextUtils.equals(str, c0105ew.EW())) {
                return true;
            }
        }
        return false;
    }

    public static boolean EW(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }
}
