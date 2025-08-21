package com.bytedance.sdk.component.bTk.EW.bTk;

import android.text.TextUtils;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class Zd {
    private final String EW;
    private final String NP;
    private boolean YB;
    private final String bTk;
    private String dZO;
    private final boolean lc;
    private final int oA;
    private String oIF;
    private int Zd = -1;
    private int seu = 0;
    private String AJB = null;

    public Zd(String str, String str2, boolean z, int i, String str3) {
        this.EW = str;
        this.NP = str2;
        this.lc = z;
        this.oA = i;
        this.bTk = str3;
    }

    public boolean AJB() {
        return this.YB;
    }

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public boolean YB() {
        if (this.Zd == -1) {
            return true;
        }
        return false;
    }

    public int Zd() {
        return this.Zd;
    }

    public String bTk() {
        return this.bTk;
    }

    public int dZO() {
        return this.seu;
    }

    public boolean lc() {
        return this.lc;
    }

    public int oA() {
        return this.oA;
    }

    public String oIF() {
        return this.oIF;
    }

    public String seu() {
        return this.dZO;
    }

    public void EW(int i) {
        this.Zd = i;
    }

    public void NP(int i) {
        this.seu = i;
        if (i == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.oIF)) {
            this.oIF = String.valueOf(this.seu);
            return;
        }
        this.oIF += RequestTimeModel.DELIMITER + this.seu;
    }

    public void lc(String str) {
        this.AJB = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.dZO)) {
            this.dZO = String.valueOf(this.AJB);
            return;
        }
        this.dZO += RequestTimeModel.DELIMITER + this.AJB;
    }

    public void EW(String str) {
        this.oIF = str;
    }

    public void EW(boolean z) {
        this.YB = z;
    }

    public Runnable EW(String str, Map<String, String> map) {
        return EW.EW().EW(this, str, map);
    }

    public void NP(String str) {
        this.dZO = str;
    }
}
