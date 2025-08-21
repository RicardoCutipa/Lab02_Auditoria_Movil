package com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW;

import android.content.Context;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
/* loaded from: classes.dex */
public class bTk extends oIF {
    public bTk(Context context, com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        super(context, ew);
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF
    public byte EW() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF, com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.lc
    public String NP() {
        return dZO.oIF().Zd().oA();
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF
    public byte lc() {
        return (byte) 3;
    }

    public static String EW(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
