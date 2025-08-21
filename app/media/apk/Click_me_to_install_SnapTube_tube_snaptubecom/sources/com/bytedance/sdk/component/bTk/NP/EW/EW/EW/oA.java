package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
/* loaded from: classes.dex */
public class oA implements com.bytedance.sdk.component.bTk.NP.EW.EW.oA {
    public static final oA EW = new oA();
    private volatile SQLiteDatabase NP;

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public SQLiteDatabase EW(Context context) {
        if (this.NP == null) {
            synchronized (this) {
                try {
                    if (this.NP == null) {
                        this.NP = new Zd(context).getWritableDatabase();
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("---------------DB CREATE  SUCCESS------------");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String NP() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String Zd() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String bTk() {
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String lc() {
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String oA() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String EW() {
        return "loghighpriority";
    }
}
