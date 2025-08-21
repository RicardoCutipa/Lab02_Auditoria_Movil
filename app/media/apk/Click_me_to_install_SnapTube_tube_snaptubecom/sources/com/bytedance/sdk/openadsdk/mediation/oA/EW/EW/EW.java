package com.bytedance.sdk.openadsdk.mediation.oA.EW.EW;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.bTk.NP.EW.EW.oA;
import com.bytedance.sdk.openadsdk.mediation.dZO.EW.oIF;
/* loaded from: classes.dex */
public class EW implements oA {
    public static final EW EW = new EW();
    private volatile SQLiteDatabase NP;

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public SQLiteDatabase EW(Context context) {
        if (this.NP == null) {
            synchronized (this) {
                try {
                    if (this.NP == null) {
                        this.NP = oIF.EW(context).EW().EW();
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
        return null;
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
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.oA
    public String EW() {
        return "loghighpriority";
    }
}
