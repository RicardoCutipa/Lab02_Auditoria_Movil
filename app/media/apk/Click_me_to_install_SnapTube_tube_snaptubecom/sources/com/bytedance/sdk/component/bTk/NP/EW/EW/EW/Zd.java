package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class Zd extends SQLiteOpenHelper {
    final Context EW;

    public Zd(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.EW = context;
    }

    private void EW(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW.NP(dZO.oIF().Zd().NP()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.Zd.lc(dZO.oIF().Zd().EW()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF.lc(dZO.oIF().Zd().Zd()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.bTk.EW(dZO.oIF().Zd().oA()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.bTk.NP.EW.bTk.EW.EW());
    }

    private void NP(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> lc = lc(sQLiteDatabase);
        if (lc != null && lc.size() > 0) {
            Iterator<String> it2 = lc.iterator();
            while (it2.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it2.next()));
            }
        }
    }

    private ArrayList<String> lc(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            EW(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i > i2) {
                NP(sQLiteDatabase);
                EW(sQLiteDatabase);
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(IDatabaseHelper.TAG, "onUpgrade...Reverse installation Database reset - create table.....");
                return;
            }
            EW(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }
}
