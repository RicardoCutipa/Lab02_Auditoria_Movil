package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.NP.bTk;
import com.bytedance.sdk.openadsdk.mediation.YB.dms;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class NP {
    private int AJB;
    protected Map<String, Object> EW;
    protected Map<String, String> NP;
    private float Zd;
    private String bTk;
    private boolean dZO;
    private boolean lc;
    private boolean oA;
    private int oIF;
    private String seu;

    /* loaded from: classes.dex */
    public static abstract class EW {
        protected boolean EW;
        protected float NP;
        protected Map<String, Object> Zd = new HashMap();
        protected int bTk = 0;
        protected String dZO;
        protected boolean lc;
        protected String oA;
        protected boolean oIF;
        protected Map<String, String> seu;
    }

    public NP(EW ew) {
        this.lc = ew.EW;
        float f = ew.NP;
        if (f > 1.0f) {
            ew.NP = 1.0f;
        } else if (f < 0.0f) {
            ew.NP = 0.0f;
        }
        this.Zd = ew.NP;
        this.oA = ew.lc;
        this.EW = ew.Zd;
        this.bTk = ew.oA;
        this.oIF = ew.bTk;
        this.dZO = ew.oIF;
        this.seu = ew.dZO;
        this.NP = ew.seu;
    }

    @Nullable
    public Map<String, Object> AJB() {
        return this.EW;
    }

    @Deprecated
    public void EW(String str) {
        this.AJB = dms.EW(str);
    }

    @Nullable
    public Map<String, String> Wd() {
        return this.NP;
    }

    public String YB() {
        return this.bTk;
    }

    public String bTk() {
        return this.seu;
    }

    public float dZO() {
        return this.Zd;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.oA dms() {
        com.bytedance.sdk.openadsdk.mediation.NP.oA oAVar = new com.bytedance.sdk.openadsdk.mediation.NP.oA();
        if (AJB() != null && AJB().size() > 0) {
            oAVar.EW().putAll(AJB());
        }
        return oAVar;
    }

    public boolean oA() {
        return this.dZO;
    }

    public boolean oIF() {
        return this.lc;
    }

    public boolean seu() {
        return this.oA;
    }

    @Deprecated
    public int ypP() {
        return this.oIF;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.bTk EW(boolean z) {
        bTk.EW ew = new bTk.EW();
        ew.EW(oIF());
        ew.EW(dZO());
        ew.NP(seu());
        return ew.EW();
    }
}
