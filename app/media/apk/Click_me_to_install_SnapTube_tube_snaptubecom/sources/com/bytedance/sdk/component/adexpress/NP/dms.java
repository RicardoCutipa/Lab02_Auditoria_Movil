package com.bytedance.sdk.component.adexpress.NP;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms {
    private int AJB;
    private String DF;
    private JSONObject EW;
    private int Jjt;
    private JSONObject KW;
    private final boolean MP;
    private JSONObject MsH;
    private boolean Mw;
    private oA NP;
    private String PS;
    private JSONObject PVN;
    private int Ps;
    private int UtC;
    private Map<String, String> Wd;
    private boolean XiW;
    private long YB;
    private seu Zd;
    private String bTk;
    private String dZO;
    private String dms;
    private int du;
    private double fH;
    private int fg;
    private String lc;
    private boolean nY;
    private int oA;
    private String oIF;
    private int phC;
    private String rHn;
    private int rkJ;
    private boolean seu;
    private int ypP;

    /* loaded from: classes.dex */
    public static class EW {
        private int AJB;
        private String DF;
        private JSONObject EW;
        private int Jjt;
        private JSONObject KW;
        private JSONObject MsH;
        private boolean Mw;
        private oA NP;
        private String PS;
        private JSONObject PVN;
        private int Ps;
        private int UtC;
        private Map<String, String> Wd;
        private long YB;
        private seu Zd;
        private String bTk;
        private String dZO;
        private String dms;
        private int du;
        private double fH;
        private int fg;
        private String lc;
        private boolean nY;
        private int oA;
        private String oIF;
        private int phC;
        private String rHn;
        private int rkJ;
        private boolean seu;
        private int ypP;
        private boolean XiW = true;
        private boolean MP = true;

        public EW EW(oA oAVar) {
            this.NP = oAVar;
            return this;
        }

        public EW NP(String str) {
            this.bTk = str;
            return this;
        }

        public EW Zd(String str) {
            this.dZO = str;
            return this;
        }

        public EW bTk(String str) {
            this.DF = str;
            return this;
        }

        public EW lc(String str) {
            this.oIF = str;
            return this;
        }

        public EW oA(String str) {
            this.PS = str;
            return this;
        }

        public EW EW(boolean z) {
            this.XiW = z;
            return this;
        }

        public EW NP(boolean z) {
            this.seu = z;
            return this;
        }

        public EW Zd(int i) {
            this.Jjt = i;
            return this;
        }

        public EW lc(boolean z) {
            this.MP = z;
            return this;
        }

        public EW oA(int i) {
            this.rkJ = i;
            return this;
        }

        public EW EW(String str) {
            this.lc = str;
            return this;
        }

        public EW NP(int i) {
            this.AJB = i;
            return this;
        }

        public EW Zd(boolean z) {
            this.Mw = z;
            return this;
        }

        public EW lc(int i) {
            this.ypP = i;
            return this;
        }

        public EW oA(boolean z) {
            this.nY = z;
            return this;
        }

        public EW EW(seu seuVar) {
            this.Zd = seuVar;
            return this;
        }

        public EW EW(int i) {
            this.oA = i;
            return this;
        }

        public EW EW(long j) {
            this.YB = j;
            return this;
        }

        public EW EW(Map<String, String> map) {
            this.Wd = map;
            return this;
        }

        public dms EW() {
            return new dms(this);
        }

        public EW EW(double d) {
            this.fH = d;
            return this;
        }
    }

    public dms(EW ew) {
        this.EW = ew.EW;
        this.NP = ew.NP;
        this.lc = ew.lc;
        this.Zd = ew.Zd;
        this.oA = ew.oA;
        this.bTk = ew.bTk;
        this.oIF = ew.oIF;
        this.dZO = ew.dZO;
        this.seu = ew.seu;
        this.AJB = ew.AJB;
        this.YB = ew.YB;
        this.ypP = ew.ypP;
        this.dms = ew.dms;
        this.Wd = ew.Wd;
        this.Jjt = ew.Jjt;
        this.Mw = ew.Mw;
        this.PS = ew.PS;
        this.UtC = ew.UtC;
        this.du = ew.du;
        this.fg = ew.fg;
        this.phC = ew.phC;
        this.Ps = ew.Ps;
        this.rHn = ew.rHn;
        this.fH = ew.fH;
        this.rkJ = ew.rkJ;
        this.XiW = ew.XiW;
        this.PVN = ew.PVN;
        this.MsH = ew.MsH;
        this.KW = ew.KW;
        this.nY = ew.nY;
        this.DF = ew.DF;
        this.MP = ew.MP;
    }

    public int AJB() {
        return this.ypP;
    }

    public boolean EW() {
        return this.XiW;
    }

    public int Jjt() {
        return this.UtC;
    }

    public int Mw() {
        return this.du;
    }

    public double NP() {
        return this.fH;
    }

    public int PS() {
        return this.fg;
    }

    public int Ps() {
        return this.Ps;
    }

    public JSONObject UtC() {
        return this.PVN;
    }

    public String Wd() {
        return this.PS;
    }

    public Map<String, String> YB() {
        return this.Wd;
    }

    public String Zd() {
        return this.lc;
    }

    public int bTk() {
        return this.oA;
    }

    public boolean dZO() {
        return this.seu;
    }

    public boolean dms() {
        return this.Mw;
    }

    public JSONObject du() {
        return this.MsH;
    }

    public String fH() {
        return this.DF;
    }

    public JSONObject fg() {
        return this.KW;
    }

    public JSONObject lc() {
        oA oAVar;
        if (this.EW == null && (oAVar = this.NP) != null) {
            this.EW = oAVar.EW();
        }
        return this.EW;
    }

    public seu oA() {
        return this.Zd;
    }

    public int oIF() {
        return this.rkJ;
    }

    public int phC() {
        return this.phC;
    }

    public boolean rHn() {
        return this.nY;
    }

    public boolean rkJ() {
        return this.MP;
    }

    public long seu() {
        return this.YB;
    }

    public int ypP() {
        return this.Jjt;
    }
}
