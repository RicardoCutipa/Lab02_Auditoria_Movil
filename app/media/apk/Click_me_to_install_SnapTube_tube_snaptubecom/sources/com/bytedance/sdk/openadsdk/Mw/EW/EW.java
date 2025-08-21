package com.bytedance.sdk.openadsdk.Mw.EW;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.ypP;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class EW extends SQLiteOpenHelper {
    private static volatile EW NP;
    final Context EW;

    private EW(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.EW = context;
    }

    public static SQLiteDatabase EW() {
        try {
            EW lc = lc();
            if (lc != null) {
                SQLiteDatabase writableDatabase = lc.getWritableDatabase();
                if (writableDatabase.isOpen()) {
                    return writableDatabase;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    public static SQLiteDatabase NP() {
        try {
            EW lc = lc();
            if (lc != null) {
                SQLiteDatabase readableDatabase = lc.getReadableDatabase();
                if (readableDatabase.isOpen()) {
                    return readableDatabase;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    private static EW lc() {
        if (NP == null) {
            synchronized (EW.class) {
                try {
                    if (NP == null) {
                        NP = new EW(com.bytedance.sdk.openadsdk.Mw.EW.EW());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());
        } catch (Throwable th) {
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i > i2) {
                EW(sQLiteDatabase);
                onCreate(sQLiteDatabase);
                return;
            }
            onCreate(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private void EW(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> NP2 = NP(sQLiteDatabase);
        if (NP2 == null || NP2.size() <= 0) {
            return;
        }
        Iterator<String> it2 = NP2.iterator();
        while (it2.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it2.next()));
        }
    }

    private ArrayList<String> NP(SQLiteDatabase sQLiteDatabase) {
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
        } catch (Exception e) {
            ypP.EW("MonitorSQLiteOpenHelper", e.getMessage());
        }
        return arrayList;
    }
}
