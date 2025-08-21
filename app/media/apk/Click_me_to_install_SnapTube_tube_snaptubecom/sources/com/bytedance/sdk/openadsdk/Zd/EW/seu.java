package com.bytedance.sdk.openadsdk.Zd.EW;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
/* loaded from: classes.dex */
public class seu implements com.bytedance.sdk.component.bTk.EW.EW.oA {
    public static final seu EW = new seu();
    private volatile SQLiteDatabase NP;

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public SQLiteDatabase EW(Context context) {
        if (this.NP == null) {
            synchronized (this) {
                try {
                    if (this.NP == null) {
                        this.NP = com.bytedance.sdk.openadsdk.core.oA.EW(context).EW().EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String NP() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String Zd() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String bTk() {
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String lc() {
        return "adevent_applog";
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String oA() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.bTk.EW.EW.oA
    public String EW() {
        return "loghighpriority";
    }
}
