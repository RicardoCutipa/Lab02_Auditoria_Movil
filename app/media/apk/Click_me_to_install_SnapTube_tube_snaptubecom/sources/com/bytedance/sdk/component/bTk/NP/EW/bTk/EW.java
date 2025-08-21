package com.bytedance.sdk.component.bTk.NP.EW.bTk;
/* loaded from: classes.dex */
public class EW {
    public static String EW() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }
}
