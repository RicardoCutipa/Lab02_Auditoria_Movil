package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import o.e05;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class rHn {
    private boolean AJB;
    private int EW;
    private int NP;
    private int Zd;
    private String bTk;
    private int dZO;
    private boolean lc;
    private String oA;
    private int oIF;
    private int seu;

    public rHn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.lc = jSONObject.optBoolean("is_playable");
        this.Zd = jSONObject.optInt("playable_type", 0);
        this.oA = jSONObject.optString("playable_style");
        JSONObject optJSONObject = jSONObject.optJSONObject(Format.Fields.PLAYABLE);
        if (optJSONObject != null) {
            this.bTk = optJSONObject.optString("playable_url", "");
            this.oIF = optJSONObject.optInt("playable_orientation", 0);
            this.NP = optJSONObject.optInt("new_style", 0);
            this.EW = optJSONObject.optInt("close_2_app", 0);
            int NP = NP(this.Zd);
            this.dZO = optJSONObject.optInt("playable_webview_timeout", NP);
            this.seu = optJSONObject.optInt("playable_js_timeout", NP);
            this.AJB = optJSONObject.optInt("playable_backup_enable", 0) == 1;
        }
    }

    public static boolean AJB(UtC utC) {
        rHn Jjt = utC.Jjt();
        if (Jjt == null || !utC.DQ() || !Jjt.lc || Jjt.NP != 1) {
            return false;
        }
        return true;
    }

    public static int EW(int i) {
        return i + 10;
    }

    public static boolean Jjt(UtC utC) {
        int i;
        if (utC != null && utC.kso() != null) {
            i = utC.kso().B();
        } else {
            i = 0;
        }
        if (i == 1) {
            return false;
        }
        return true;
    }

    public static boolean Mw(UtC utC) {
        e05 kso = utC.kso();
        if (kso == null || kso.B() != 1) {
            return false;
        }
        return true;
    }

    private static int NP(int i) {
        return i == 1 ? 10 : 5;
    }

    public static int PS(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return 0;
        }
        return fH.oIF;
    }

    public static long Ps(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return 5L;
        }
        return fH.NP();
    }

    public static boolean UtC(UtC utC) {
        if (oIF(utC) && rkJ(utC) == 1) {
            return true;
        }
        return false;
    }

    public static boolean Wd(UtC utC) {
        return true;
    }

    public static String YB(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return null;
        }
        return fH.oA;
    }

    public static boolean Zd(UtC utC) {
        if (lc(utC) && !seu(utC)) {
            return true;
        }
        return false;
    }

    public static boolean bTk(UtC utC) {
        if (oA(utC) && rkJ(utC) == 1) {
            return true;
        }
        return false;
    }

    public static boolean dZO(UtC utC) {
        rHn Jjt = utC.Jjt();
        if (Jjt == null || utC.DQ() || !Jjt.lc || Jjt.NP != 1) {
            return false;
        }
        return true;
    }

    public static String dms(UtC utC) {
        if (utC == null) {
            return null;
        }
        rHn Jjt = utC.Jjt();
        if (Jjt != null && Jjt.lc) {
            String str = Jjt.bTk;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (utC.Mw() == 20) {
            return utC.eZ();
        }
        if (utC.kso() == null) {
            return null;
        }
        return utC.kso().N();
    }

    public static boolean du(UtC utC) {
        if (oIF(utC) && rkJ(utC) == 0) {
            return true;
        }
        return false;
    }

    private static rHn fH(UtC utC) {
        if (utC == null) {
            return null;
        }
        return utC.Jjt();
    }

    public static long fg(UtC utC) {
        return Math.max(phC(utC), Ps(utC));
    }

    public static boolean lc(UtC utC) {
        return NP(utC) && rkJ(utC) == 1;
    }

    public static boolean oA(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null || !utC.DQ() || !fH.lc || TextUtils.isEmpty(dms(utC))) {
            return false;
        }
        return true;
    }

    public static boolean oIF(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null || utC.DQ() || !fH.lc || TextUtils.isEmpty(dms(utC))) {
            return false;
        }
        return true;
    }

    public static long phC(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return 5L;
        }
        return fH.EW();
    }

    public static boolean rHn(UtC utC) {
        rHn fH = fH(utC);
        if (fH != null && fH.lc()) {
            return true;
        }
        return false;
    }

    private static int rkJ(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return 0;
        }
        return fH.Zd;
    }

    public static boolean seu(UtC utC) {
        rHn Jjt = utC.Jjt();
        if (Jjt == null || !Jjt.lc || Jjt.NP != 1) {
            return false;
        }
        return true;
    }

    public static String ypP(UtC utC) {
        rHn fH = fH(utC);
        if (fH == null) {
            return null;
        }
        return fH.bTk;
    }

    public static int EW(UtC utC) {
        int i;
        rHn Jjt = utC.Jjt();
        if (Jjt != null && (i = Jjt.EW) >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public static boolean NP(UtC utC) {
        rHn fH = fH(utC);
        return (fH == null || !fH.lc || TextUtils.isEmpty(dms(utC))) ? false : true;
    }

    public boolean lc() {
        return this.AJB;
    }

    public void EW(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.lc);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("PlayableModel", e.getMessage());
        }
        if (!TextUtils.isEmpty(this.bTk)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.bTk);
                jSONObject2.put("playable_orientation", this.oIF);
                jSONObject2.put("new_style", this.NP);
                jSONObject2.put("close_2_app", this.EW);
                jSONObject2.put("playable_webview_timeout", this.dZO);
                jSONObject2.put("playable_js_timeout", this.seu);
                jSONObject2.put("playable_backup_enable", this.AJB ? 1 : 0);
                jSONObject.put(Format.Fields.PLAYABLE, jSONObject2);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.ypP.EW("PlayableModel", e2.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.Zd);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.ypP.EW("PlayableModel", e3.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.oA);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.ypP.EW("PlayableModel", e4.getMessage());
        }
    }

    public int NP() {
        return this.seu;
    }

    public int EW() {
        return this.dZO;
    }
}
