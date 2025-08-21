package com.bytedance.sdk.openadsdk.mediation.Zd;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd;
import com.bytedance.sdk.openadsdk.mediation.YB.MsH;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public static final Set<String> EW = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.NP.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private static final NP rHn = new NP();
    private boolean AJB;
    private Zd Mw;
    private JSONObject Ps;
    private String YB;
    private String Zd;
    private Map<String, Object> du;
    private List<String> fg;
    private String oA;
    private boolean phC;
    private String seu;
    private int NP = 0;
    private boolean lc = false;
    private boolean bTk = true;
    private boolean oIF = false;
    private boolean dZO = false;
    private Set<String> ypP = new HashSet();
    private Map<String, Map<String, String>> dms = new HashMap();
    private Map<String, Map<String, String>> Wd = new HashMap();
    private Map<String, Object> Jjt = new HashMap();
    private int PS = 2;
    private long UtC = -1;

    private NP() {
    }

    public static NP oA() {
        return rHn;
    }

    public boolean AJB() {
        if (EW.contains(this.Zd)) {
            return true;
        }
        return false;
    }

    public void EW(long j) {
        try {
            fg lc = com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd.lc();
            if (lc.NP("first_install_time", -1L) == -1) {
                this.UtC = j;
                lc.EW("first_install_time", j);
            }
        } catch (Exception unused) {
        }
    }

    public boolean NP() {
        return this.AJB;
    }

    public JSONObject Wd() {
        return this.Ps;
    }

    public boolean YB() {
        if ("com.union_test.internationad".equals(MsH.EW())) {
            return true;
        }
        return false;
    }

    public boolean Zd() {
        return "com.union_test.internationad".equals(EW.EW().getPackageName()) && EW.contains(this.Zd);
    }

    public String bTk() {
        return this.Zd;
    }

    public String dZO() {
        return this.oA;
    }

    public List<String> dms() {
        return this.fg;
    }

    public String lc() {
        if (Zd()) {
            try {
                return fg.EW("tt_mediation_ppe_info", EW.EW()).NP("tt_ppe_content");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public String oIF() {
        return this.seu;
    }

    public String seu() {
        if (!TextUtils.isEmpty(this.YB)) {
            return this.YB;
        }
        String EW2 = fg.EW((String) null, EW.EW()).EW();
        this.YB = EW2;
        if (!TextUtils.isEmpty(EW2)) {
            return this.YB;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        fg.EW((String) null, EW.EW()).EW(valueOf);
        this.YB = valueOf;
        return valueOf;
    }

    public Zd ypP() {
        return this.Mw;
    }

    private static void Zd(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("appid cannot be empty");
        }
    }

    private static void oA(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("name cannot be empty");
        }
    }

    public void NP(String str) {
        this.seu = str;
    }

    public void NP(boolean z) {
        this.phC = z;
    }

    public void lc(String str) {
        oA(str);
        this.oA = str;
    }

    public long EW() {
        long j = this.UtC;
        if (j != -1) {
            return j;
        }
        try {
            fg lc = com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd.lc();
            long NP = lc.NP("first_install_time", -1L);
            if (NP == -1) {
                long currentTimeMillis = System.currentTimeMillis();
                lc.EW("first_install_time", currentTimeMillis);
                this.UtC = currentTimeMillis;
                return currentTimeMillis;
            }
            this.UtC = NP;
            return NP;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void EW(boolean z) {
        this.AJB = z;
    }

    public void EW(String str) {
        Zd(str);
        this.Zd = str;
    }

    public void EW(Zd zd, boolean z) {
        boolean equals;
        if (!z) {
            Zd zd2 = this.Mw;
            if (zd2 == null && zd == null) {
                equals = true;
            } else {
                equals = (zd2 == null || zd == null) ? false : zd2.equals(zd);
            }
            this.Mw = zd;
            if (equals) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(EW.lc()).EW().EW(1);
            return;
        }
        this.Mw = zd;
    }

    public void EW(Map<String, Object> map) {
        this.du = map;
    }

    public void EW(List<String> list) {
        this.fg = list;
    }

    public void EW(JSONObject jSONObject) {
        this.Ps = jSONObject;
    }
}
