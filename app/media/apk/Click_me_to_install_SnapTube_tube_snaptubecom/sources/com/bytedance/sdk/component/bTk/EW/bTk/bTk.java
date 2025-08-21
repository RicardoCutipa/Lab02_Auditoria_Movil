package com.bytedance.sdk.component.bTk.EW.bTk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class bTk implements oA {
    private Context EW;

    public bTk(Context context) {
        this.EW = context;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.oA
    public List<Zd> EW() {
        LinkedList linkedList = new LinkedList();
        Cursor EW = com.bytedance.sdk.component.bTk.EW.EW.EW.lc.EW(this.EW, "trackurl", null, null, null, null, null, null);
        if (EW != null) {
            while (EW.moveToNext()) {
                try {
                    try {
                        String string = EW.getString(EW.getColumnIndex("id"));
                        String string2 = EW.getString(EW.getColumnIndex("url"));
                        boolean z = EW.getInt(EW.getColumnIndex("replaceholder")) > 0;
                        int i = EW.getInt(EW.getColumnIndex("retry"));
                        int i2 = EW.getInt(EW.getColumnIndex("url_type"));
                        String string3 = EW.getString(EW.getColumnIndex("ad_id"));
                        String string4 = EW.getString(EW.getColumnIndex("error_code"));
                        String string5 = EW.getString(EW.getColumnIndex("error_msg"));
                        Zd zd = new Zd(string, string2, z, i2, string3);
                        zd.EW(i);
                        if (!TextUtils.isEmpty(string4)) {
                            zd.EW(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            zd.NP(string5);
                        }
                        linkedList.add(zd);
                    } catch (Throwable unused) {
                    }
                } finally {
                    EW.close();
                }
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.oA
    public void NP(Zd zd) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", zd.EW());
        contentValues.put("url", zd.NP());
        contentValues.put("replaceholder", Integer.valueOf(zd.lc() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(zd.Zd()));
        contentValues.put("error_code", zd.oIF());
        contentValues.put("error_msg", zd.seu());
        contentValues.put("url_type", Integer.valueOf(zd.oA()));
        contentValues.put("ad_id", zd.bTk());
        com.bytedance.sdk.component.bTk.EW.EW.EW.lc.EW(this.EW, "trackurl", contentValues, "id=?", new String[]{zd.EW()});
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.oA
    public void lc(Zd zd) {
        com.bytedance.sdk.component.bTk.EW.EW.EW.lc.EW(this.EW, "trackurl", "id=?", new String[]{zd.EW()});
    }

    public static String NP() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.oA
    public Zd EW(String str) {
        Cursor EW = com.bytedance.sdk.component.bTk.EW.EW.EW.lc.EW(this.EW, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (EW != null && EW.moveToFirst()) {
            try {
                String string = EW.getString(EW.getColumnIndex("id"));
                String string2 = EW.getString(EW.getColumnIndex("url"));
                boolean z = EW.getInt(EW.getColumnIndex("replaceholder")) > 0;
                int i = EW.getInt(EW.getColumnIndex("retry"));
                int i2 = EW.getInt(EW.getColumnIndex("url_type"));
                String string3 = EW.getString(EW.getColumnIndex("ad_id"));
                String string4 = EW.getString(EW.getColumnIndex("error_code"));
                String string5 = EW.getString(EW.getColumnIndex("error_msg"));
                Zd zd = new Zd(string, string2, z, i2, string3);
                zd.EW(i);
                if (!TextUtils.isEmpty(string4)) {
                    zd.EW(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    zd.NP(string5);
                }
                return zd;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    EW.close();
                    EW = null;
                } finally {
                    EW.close();
                }
            }
        }
        if (EW != null) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.oA
    public void EW(Zd zd) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", zd.EW());
        contentValues.put("url", zd.NP());
        contentValues.put("replaceholder", Integer.valueOf(zd.lc() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(zd.Zd()));
        contentValues.put("url_type", Integer.valueOf(zd.oA()));
        contentValues.put("ad_id", zd.bTk());
        contentValues.put("error_code", zd.oIF());
        contentValues.put("error_msg", zd.seu());
        com.bytedance.sdk.component.bTk.EW.EW.EW.lc.EW(this.EW, "trackurl", contentValues);
    }
}
