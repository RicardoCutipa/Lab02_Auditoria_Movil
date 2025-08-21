package com.bytedance.sdk.openadsdk.Zd;
/* loaded from: classes.dex */
public class Wd {
    public static String EW() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , encrypt INTEGER default 0 , retry INTEGER default 0)";
    }

    public static String NP() {
        return "ALTER TABLE logstats ADD COLUMN encrypt INTEGER default 0";
    }
}
