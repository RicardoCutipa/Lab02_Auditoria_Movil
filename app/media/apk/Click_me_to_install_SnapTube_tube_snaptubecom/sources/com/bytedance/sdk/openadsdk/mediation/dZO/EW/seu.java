package com.bytedance.sdk.openadsdk.mediation.dZO.EW;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class seu extends SQLiteOpenHelper {
    public seu(Context context) {
        super(context, "pagmesdk.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void EW(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(EW.EW());
        sQLiteDatabase.execSQL(AJB.EW());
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r1 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        if (r1 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.ArrayList<java.lang.String> lc(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r2 = "select name from sqlite_master where type='table' order by name"
            android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r1 == 0) goto L31
        Le:
            boolean r4 = r1.moveToNext()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r4 == 0) goto L31
            r4 = 0
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r2 = "android_metadata"
            boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 != 0) goto Le
            java.lang.String r2 = "sqlite_sequence"
            boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 != 0) goto Le
            r0.add(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            goto Le
        L2d:
            r4 = move-exception
            goto L37
        L2f:
            goto L3d
        L31:
            if (r1 == 0) goto L40
        L33:
            r1.close()
            goto L40
        L37:
            if (r1 == 0) goto L3c
            r1.close()
        L3c:
            throw r4
        L3d:
            if (r1 == 0) goto L40
            goto L33
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.dZO.EW.seu.lc(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            EW(sQLiteDatabase);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(IDatabaseHelper.TAG, th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                NP(sQLiteDatabase);
                EW(sQLiteDatabase);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(IDatabaseHelper.TAG, "onUpgrade...Reverse installation. Database reset and create table.....");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(th.getMessage());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i > i2) {
                NP(sQLiteDatabase);
                EW(sQLiteDatabase);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(IDatabaseHelper.TAG, "onUpgrade...Reverse installation. Database reset and create table.....");
                return;
            }
            EW(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }
}
