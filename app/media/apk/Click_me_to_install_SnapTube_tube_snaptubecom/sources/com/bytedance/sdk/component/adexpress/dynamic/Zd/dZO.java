package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    private List<dZO> AJB;
    private String EW;
    private Map<String, String> Jjt = new HashMap();
    private Map<Integer, String> Mw = new HashMap();
    private float NP;
    private boolean Wd;
    private dZO YB;
    private float Zd;
    private float bTk;
    private float dZO;
    private String dms;
    private float lc;
    private float oA;
    private float oIF;
    private oA seu;
    private List<List<dZO>> ypP;

    public oA AJB() {
        return this.seu;
    }

    public String EW() {
        return this.dms;
    }

    public float Jjt() {
        bTk oA = this.seu.oA();
        return dms() + oA.Jjt() + oA.Mw() + (oA.ypP() * 2.0f);
    }

    public float Mw() {
        bTk oA = this.seu.oA();
        return Wd() + oA.PS() + oA.Wd() + (oA.ypP() * 2.0f);
    }

    public Map<Integer, String> NP() {
        return this.Mw;
    }

    public List<List<dZO>> PS() {
        return this.ypP;
    }

    public boolean Ps() {
        return TextUtils.equals(this.seu.oA().MsH(), "flex");
    }

    public boolean UtC() {
        List<dZO> list = this.AJB;
        if (list != null && list.size() > 0) {
            return false;
        }
        return true;
    }

    public int Wd() {
        bTk oA = this.seu.oA();
        return oA.Yx() + oA.oKp();
    }

    public List<dZO> YB() {
        return this.AJB;
    }

    public float Zd() {
        return this.Zd;
    }

    public float bTk() {
        return this.NP;
    }

    public float dZO() {
        return this.bTk;
    }

    public int dms() {
        bTk oA = this.seu.oA();
        return oA.XDO() + oA.vx();
    }

    public boolean du() {
        return this.Wd;
    }

    public boolean fH() {
        if (this.seu.oA().ds() >= 0 && this.seu.oA().Fs() >= 0 && this.seu.oA().Dz() >= 0 && this.seu.oA().oKG() >= 0) {
            return false;
        }
        return true;
    }

    public Map<String, String> fg() {
        return this.Jjt;
    }

    public String lc() {
        return this.EW;
    }

    public float oA() {
        return this.oA;
    }

    public float oIF() {
        return this.lc;
    }

    public void phC() {
        List<List<dZO>> list = this.ypP;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (List<dZO> list2 : this.ypP) {
                if (list2 != null && list2.size() > 0) {
                    arrayList.add(list2);
                }
            }
            this.ypP = arrayList;
        }
    }

    public String rHn() {
        return this.seu.oA().rHn();
    }

    public float seu() {
        return this.oIF;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.EW + "', x=" + this.NP + ", y=" + this.lc + ", width=" + this.bTk + ", height=" + this.oIF + ", remainWidth=" + this.dZO + ", rootBrick=" + this.seu + ", childrenBrickUnits=" + this.AJB + '}';
    }

    public dZO ypP() {
        return this.YB;
    }

    public void EW(String str) {
        this.dms = str;
    }

    public void NP(String str) {
        this.EW = str;
    }

    public void Zd(float f) {
        this.lc = f;
    }

    public void bTk(float f) {
        this.oIF = f;
    }

    public void lc(float f) {
        this.NP = f;
    }

    public void oA(float f) {
        this.bTk = f;
    }

    public void oIF(float f) {
        this.dZO = f;
    }

    public void EW(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    this.Mw.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void NP(float f) {
        this.oA = f;
    }

    public void lc(String str) {
        this.seu.oA().bTk(str);
    }

    public void NP(List<List<dZO>> list) {
        this.ypP = list;
    }

    public void EW(float f) {
        this.Zd = f;
    }

    public void EW(oA oAVar) {
        this.seu = oAVar;
    }

    public void EW(List<dZO> list) {
        this.AJB = list;
    }

    public void EW(dZO dzo) {
        this.YB = dzo;
    }

    public void EW(boolean z) {
        this.Wd = z;
    }

    public void EW(String str, String str2) {
        this.Jjt.put(str, str2);
    }

    public String EW(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.seu.NP());
        sb.append(":");
        sb.append(this.EW);
        if (this.seu.oA() != null) {
            sb.append(":");
            sb.append(this.seu.oA().Me());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
