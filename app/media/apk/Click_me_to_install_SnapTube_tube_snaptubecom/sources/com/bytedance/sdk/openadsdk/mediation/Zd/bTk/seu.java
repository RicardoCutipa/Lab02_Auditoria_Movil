package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class seu extends Zd {
    private long bTk;
    private long dZO;
    private String oIF;

    public seu(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        super(str, str2, str3, str4, i);
        this.dZO = 0L;
        this.bTk = 0L;
        try {
            this.bTk = Long.parseLong(str5);
        } catch (Exception unused) {
        }
        this.oIF = str6;
    }

    public void EW(long j) {
        this.dZO = j;
    }

    public boolean Wd() {
        if (this.dZO != 0) {
            return true;
        }
        return false;
    }

    public long YB() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.bTk.Zd
    public boolean dZO() {
        if (!TextUtils.isEmpty(this.oIF) && this.bTk != 0) {
            return true;
        }
        return false;
    }

    public long dms() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.bTk.Zd
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.EW + "', showRulesVersion='" + this.lc + "', timingMode=" + this.oA + "}IntervalPacingBean{pacing=" + this.bTk + ", pacingRuleId='" + this.oIF + "', effectiveTime=" + this.dZO + '}';
    }

    public String ypP() {
        return this.oIF;
    }

    public seu(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        this(str, str2, str3, str4, i, str5, str6);
        this.dZO = 0L;
        try {
            this.dZO = Long.parseLong(str7);
        } catch (Exception unused) {
        }
    }
}
