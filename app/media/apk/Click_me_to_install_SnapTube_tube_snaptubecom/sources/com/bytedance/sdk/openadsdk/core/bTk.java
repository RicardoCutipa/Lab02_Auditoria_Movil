package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class bTk {
    private static final Object lc = new Object();
    private lc EW;
    private Context NP;

    /* loaded from: classes.dex */
    public class NP extends AbstractCursor {
        private NP() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    public bTk(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = PS.EW();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.NP = applicationContext;
            if (this.EW == null) {
                this.EW = new lc();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context lc() {
        Context context = this.NP;
        if (context == null) {
            return PS.EW();
        }
        return context;
    }

    /* loaded from: classes.dex */
    public class lc {
        private SQLiteDatabase NP = null;

        public lc() {
        }

        private synchronized boolean bTk() {
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void oA() {
            try {
                synchronized (bTk.lc) {
                    SQLiteDatabase sQLiteDatabase = this.NP;
                    if (sQLiteDatabase != null) {
                        if (!sQLiteDatabase.isOpen()) {
                        }
                    }
                    bTk btk = bTk.this;
                    SQLiteDatabase writableDatabase = new EW(btk.lc()).getWritableDatabase();
                    this.NP = writableDatabase;
                    writableDatabase.setLockingEnabled(false);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", th.getMessage());
                if (!bTk()) {
                    return;
                }
                throw th;
            }
        }

        public SQLiteDatabase EW() {
            oA();
            return this.NP;
        }

        public synchronized void NP() {
            oA();
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized void Zd() {
            oA();
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public synchronized void lc() {
            oA();
            SQLiteDatabase sQLiteDatabase = this.NP;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public synchronized void EW(String str) throws SQLException {
            try {
                oA();
                this.NP.execSQL(str);
            } catch (Throwable th) {
                if (bTk()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor EW(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                oA();
                cursor = this.NP.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", th.getMessage());
                NP np = new NP();
                if (bTk()) {
                    throw th;
                }
                cursor = np;
            }
            return cursor;
        }

        public synchronized int EW(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i;
            try {
                oA();
                i = this.NP.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", e.getMessage());
                if (bTk()) {
                    throw e;
                }
                i = 0;
            }
            return i;
        }

        public synchronized long EW(String str, String str2, ContentValues contentValues) {
            long j;
            try {
                oA();
                j = this.NP.replace(str, str2, contentValues);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", e.getMessage());
                if (bTk()) {
                    throw e;
                }
                j = -1;
            }
            return j;
        }

        public synchronized int EW(String str, String str2, String[] strArr) {
            int i;
            try {
                oA();
                i = this.NP.delete(str, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", e.getMessage());
                if (bTk()) {
                    throw e;
                }
                i = 0;
            }
            return i;
        }
    }

    public lc EW() {
        return this.EW;
    }

    /* loaded from: classes.dex */
    public class EW extends SQLiteOpenHelper {
        final Context EW;

        public EW(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.EW = context;
        }

        private void EW(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Zd.EW());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.seu.lc());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Wd.EW());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.dms.EW());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.rHn.NP.EW());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Mw.lc());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.EW.NP.NP.lc());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.ypP.EW.lc.lc());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Jjt.EW());
        }

        private void NP(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.ypP.EW.lc.Zd());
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
        private java.util.ArrayList<java.lang.String> Zd(android.database.sqlite.SQLiteDatabase r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.bTk.EW.Zd(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
        }

        private void lc(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> Zd = Zd(sQLiteDatabase);
            if (Zd != null && Zd.size() > 0) {
                Iterator<String> it2 = Zd.iterator();
                while (it2.hasNext()) {
                    sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it2.next()));
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                EW(sQLiteDatabase, this.EW);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    lc(sQLiteDatabase);
                    EW(sQLiteDatabase, bTk.this.NP);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    lc(sQLiteDatabase);
                } catch (Throwable unused) {
                }
            }
            EW(sQLiteDatabase, bTk.this.NP);
            switch (i) {
                case 1:
                    EW(sQLiteDatabase);
                    break;
                case 2:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    EW(sQLiteDatabase);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Wd.EW());
                    EW(sQLiteDatabase);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.EW.NP.NP.lc());
                    EW(sQLiteDatabase);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.dms.EW());
                    EW(sQLiteDatabase);
                    break;
                case 6:
                    EW(sQLiteDatabase);
                    break;
            }
            if (i < 11) {
                try {
                    NP(sQLiteDatabase);
                    com.bytedance.sdk.openadsdk.rHn.NP.EW(sQLiteDatabase);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("DBHelper", th.getMessage());
                }
            }
        }

        private void EW(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Zd.NP());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.seu.Zd());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.Wd.NP());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Zd.dms.NP());
        }
    }
}
