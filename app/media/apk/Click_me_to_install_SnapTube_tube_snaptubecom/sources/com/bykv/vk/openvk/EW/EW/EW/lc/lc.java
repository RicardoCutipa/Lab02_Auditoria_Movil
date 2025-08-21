package com.bykv.vk.openvk.EW.EW.EW.lc;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import o.bj9;
import o.e05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements Serializable {
    public String EW;
    private long Jjt;
    private boolean Mw;
    public int NP;
    private boolean PS;
    private int UtC;
    private String Wd;
    private String YB;
    public int Zd;
    private e05 bTk;
    private int dms;
    private int du;
    private e05 oA;
    private String oIF;
    private int ypP;
    private int dZO = 204800;
    private int seu = 0;
    private int AJB = 0;
    public final HashMap<String, Object> lc = new HashMap<>();
    private int fg = 10000;
    private int phC = 10000;
    private int Ps = 10000;
    private int rHn = 0;
    private JSONObject fH = new JSONObject();

    public lc(String str, e05 e05Var, e05 e05Var2, int i, int i2) {
        this.UtC = 0;
        this.du = 0;
        this.oIF = str;
        this.oA = e05Var;
        this.bTk = e05Var2;
        this.UtC = i;
        this.du = i2;
    }

    public boolean AJB() {
        if (YB()) {
            return this.bTk.K();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.K();
        }
        return true;
    }

    public int EW() {
        return this.fH.optInt("pitaya_cache_size", 0);
    }

    public int Jjt() {
        return this.UtC;
    }

    public int Mw() {
        return this.fg;
    }

    public String NP() {
        return this.oIF;
    }

    public int PS() {
        return this.phC;
    }

    public int UtC() {
        return this.Ps;
    }

    public String Wd() {
        if (YB()) {
            return this.bTk.p();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.p();
        }
        return null;
    }

    public boolean YB() {
        e05 e05Var;
        if (this.du == 1 && (e05Var = this.bTk) != null && !TextUtils.isEmpty(e05Var.q())) {
            if (bj9.h() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.UtC == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean Zd() {
        return this.PS;
    }

    public int bTk() {
        return this.dms;
    }

    public boolean dZO() {
        return this.Mw;
    }

    public String dms() {
        if (YB()) {
            return this.bTk.q();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.q();
        }
        return null;
    }

    public int du() {
        return this.rHn;
    }

    public e05 fg() {
        return this.oA;
    }

    public int lc() {
        if (YB()) {
            return this.bTk.h();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.h();
        }
        return 0;
    }

    public int oA() {
        return this.ypP;
    }

    public long oIF() {
        return this.Jjt;
    }

    public e05 phC() {
        return this.bTk;
    }

    public long seu() {
        if (YB()) {
            return this.bTk.F();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.F();
        }
        return 0L;
    }

    public float ypP() {
        if (YB()) {
            return this.bTk.x();
        }
        e05 e05Var = this.oA;
        if (e05Var != null) {
            return e05Var.x();
        }
        return -1.0f;
    }

    public void EW(String str) {
        this.oIF = str;
    }

    public void NP(String str) {
        this.YB = str;
    }

    public void Zd(String str) {
        this.EW = str;
    }

    public void bTk(int i) {
        this.Ps = i;
    }

    public synchronized Object oA(String str) {
        return this.lc.get(str);
    }

    public void oIF(int i) {
        this.rHn = i;
    }

    public void EW(int i) {
        this.ypP = i;
    }

    public void NP(int i) {
        this.dms = i;
    }

    public void Zd(int i) {
        this.fg = i;
    }

    public void oA(int i) {
        this.phC = i;
    }

    public void EW(long j) {
        this.Jjt = j;
    }

    public void EW(boolean z) {
        this.Mw = z;
    }

    public void lc(String str) {
        this.Wd = str;
    }

    public synchronized void EW(String str, Object obj) {
        this.lc.put(str, obj);
    }

    public void lc(int i) {
        this.NP = i;
    }
}
