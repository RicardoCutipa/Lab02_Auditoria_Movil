package com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW;

import android.content.Context;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
/* loaded from: classes.dex */
public class Zd extends EW {
    public Zd(Context context, com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        super(context, ew);
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW, com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.lc
    public String NP() {
        com.bytedance.sdk.component.bTk.NP.EW.EW.oA Zd = dZO.oIF().Zd();
        if (Zd != null) {
            return Zd.EW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW
    public byte Zd() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW
    public byte lc() {
        return (byte) 1;
    }

    public static String lc(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
