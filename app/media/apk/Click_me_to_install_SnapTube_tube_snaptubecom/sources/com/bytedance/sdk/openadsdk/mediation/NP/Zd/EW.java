package com.bytedance.sdk.openadsdk.mediation.NP.Zd;

import androidx.annotation.NonNull;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private Map<String, Object> AJB;
    private String EW;
    private String NP;
    private String Zd;
    private Zd bTk;
    private boolean dZO;
    private boolean lc;
    private boolean oA;
    private Map<String, Object> oIF;
    private JSONObject seu;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0174EW {
        private Map<String, Object> AJB;
        private String EW;
        private String NP;
        private Zd bTk;
        private Map<String, Object> oIF;
        private JSONObject seu;
        private boolean lc = false;
        private String Zd = "";
        private boolean oA = false;
        private boolean dZO = false;

        public C0174EW EW(String str) {
            this.EW = str;
            return this;
        }

        public C0174EW NP(String str) {
            this.NP = str;
            return this;
        }

        public C0174EW EW(boolean z) {
            this.lc = z;
            return this;
        }

        public C0174EW EW(@NonNull Zd zd) {
            this.bTk = zd;
            return this;
        }

        public C0174EW EW(JSONObject jSONObject) {
            this.seu = jSONObject;
            return this;
        }

        public EW EW() {
            return new EW(this);
        }
    }

    public Map<String, Object> AJB() {
        return this.AJB;
    }

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public String Zd() {
        return this.Zd;
    }

    @NonNull
    public Zd bTk() {
        return this.bTk;
    }

    public boolean dZO() {
        return this.dZO;
    }

    public boolean lc() {
        return this.lc;
    }

    public boolean oA() {
        return this.oA;
    }

    public Map<String, Object> oIF() {
        return this.oIF;
    }

    public JSONObject seu() {
        return this.seu;
    }

    private EW(C0174EW c0174ew) {
        this.EW = c0174ew.EW;
        this.NP = c0174ew.NP;
        this.lc = c0174ew.lc;
        this.Zd = c0174ew.Zd;
        this.oA = c0174ew.oA;
        if (c0174ew.bTk != null) {
            this.bTk = c0174ew.bTk;
        } else {
            this.bTk = new Zd();
        }
        this.oIF = c0174ew.oIF;
        this.dZO = c0174ew.dZO;
        this.seu = c0174ew.seu;
        this.AJB = c0174ew.AJB;
    }
}
