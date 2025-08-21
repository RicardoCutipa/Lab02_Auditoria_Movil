package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import android.text.TextUtils;
import com.bytedance.JProtect;
import java.util.ArrayList;
import java.util.List;
@JProtect
/* loaded from: classes.dex */
public class AJB {
    private String EW;
    private String NP;
    private YB Zd;
    private List<dZO> bTk;
    private String lc;
    private EW oA;
    private List<YB> oIF;

    /* loaded from: classes.dex */
    public static class EW {
        private String EW;
        private List<Jjt> NP = new ArrayList();

        public void EW(String str) {
            this.EW = str;
        }

        public void EW(List<Jjt> list) {
            this.NP = list;
        }
    }

    public List<YB> EW() {
        return this.oIF;
    }

    public List<dZO> NP() {
        return this.bTk;
    }

    public boolean Zd() {
        EW ew = this.oA;
        if (ew == null || TextUtils.isEmpty(ew.EW)) {
            return false;
        }
        return true;
    }

    public String lc() {
        return this.lc;
    }

    public List<Jjt> oA() {
        EW ew = this.oA;
        if (ew != null) {
            return ew.NP;
        }
        return null;
    }

    public void EW(List<YB> list) {
        this.oIF = list;
    }

    public void NP(List<dZO> list) {
        this.bTk = list;
    }

    public void lc(String str) {
        this.lc = str;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.NP = str;
    }

    public void EW(YB yb) {
        this.Zd = yb;
    }

    public void EW(EW ew) {
        this.oA = ew;
    }
}
