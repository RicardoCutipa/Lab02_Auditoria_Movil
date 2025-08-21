package o;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class ko6 extends s60 {
    public ko6(Context context) {
        super(context, "slog.db", null, 3);
    }

    public static void w0(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.endTransaction();
        } catch (Exception e) {
            ProductionEnv.logException("Slog_endTransactionFailed", e);
        }
    }

    public boolean A0(zh6 zh6Var) {
        if (zh6Var == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        zh6Var.onAddToDatabase(contentValues);
        long j = 0;
        try {
            try {
                writableDatabase.beginTransaction();
                j = writableDatabase.update("tbl_slog_report", contentValues, "_id=?", new String[]{zh6Var.getId() + ""});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
            if (j < 1) {
                return false;
            }
            return true;
        } finally {
            w0(writableDatabase);
        }
    }

    public synchronized tl0 U(String str) {
        Cursor query;
        tl0 tl0Var;
        Cursor cursor = null;
        tl0Var = null;
        try {
            query = getReadableDatabase().query("tbl_slog_check", null, "tag=?", new String[]{str}, null, null, null, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (query.getCount() > 0) {
                query.moveToFirst();
                tl0Var = new tl0();
                tl0Var.onReadFromDatabase(query);
            }
            jd3.a(query);
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
            jd3.a(cursor);
            throw th;
        }
        return tl0Var;
    }

    public synchronized zh6 Y(String str) {
        Cursor query;
        zh6 zh6Var;
        Cursor cursor = null;
        zh6Var = null;
        try {
            query = getReadableDatabase().query("tbl_slog_report", null, "file_name=?", new String[]{str}, null, null, null, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (query.getCount() > 0) {
                query.moveToFirst();
                zh6Var = new zh6();
                zh6Var.onReadFromDatabase(query);
            }
            jd3.a(query);
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
            jd3.a(cursor);
            throw th;
        }
        return zh6Var;
    }

    public synchronized tl0 Z() {
        tl0 tl0Var;
        Cursor cursor = null;
        tl0Var = null;
        try {
            Cursor query = getReadableDatabase().query("tbl_slog_check", null, "url is not null and path is not null", null, null, null, null, null);
            try {
                if (query.moveToFirst()) {
                    tl0Var = new tl0();
                    tl0Var.onReadFromDatabase(query);
                }
                jd3.a(query);
            } catch (Throwable th) {
                th = th;
                cursor = query;
                jd3.a(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return tl0Var;
    }

    public void d(String str) {
        if (str == null) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("tbl_slog_check", "path=?", new String[]{str});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        } finally {
            w0(writableDatabase);
        }
    }

    public final long d0(String str, da1 da1Var) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        da1Var.onAddToDatabase(contentValues);
        return writableDatabase.insert(str, null, contentValues);
    }

    public long e0(tl0 tl0Var) {
        if (tl0Var == null) {
            return -1L;
        }
        return d0("tbl_slog_check", tl0Var);
    }

    public void f(tl0 tl0Var) {
        if (tl0Var == null) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("tbl_slog_check", "_id=?", new String[]{tl0Var.getId() + ""});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        } finally {
            w0(writableDatabase);
        }
    }

    public void g() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("tbl_slog_download", null, null);
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        } finally {
            w0(writableDatabase);
        }
    }

    public long g0(jt1 jt1Var) {
        if (jt1Var == null) {
            return -1L;
        }
        return d0("tbl_slog_download", jt1Var);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (SQLiteException e) {
            String message = e.getMessage();
            if (!TextUtils.isEmpty(message) && message.contains("upgrade read-only database")) {
                return getWritableDatabase();
            }
            throw e;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Exception unused) {
            return SQLiteDatabase.openDatabase(GlobalConfig.getAppContext().getDatabasePath("slog.db").toString(), null, 16);
        }
    }

    public void k(zh6 zh6Var) {
        if (zh6Var == null) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("tbl_slog_report", "_id=?", new String[]{zh6Var.getId() + ""});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        } finally {
            w0(writableDatabase);
        }
    }

    public void l(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("tbl_slog_report", "tag=?", new String[]{str});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        } finally {
            w0(writableDatabase);
        }
    }

    public void l0() {
        if (U("logcat") == null) {
            e0(new tl0("logcat"));
        }
    }

    public final void m(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tbl_slog_check (_id INTEGER PRIMARY KEY AUTOINCREMENT,tag VARCHAR(255),url TEXT,add_time INTEGER,path VARCHAR(2048),next_check INTEGER,extras TEXT);CREATE INDEX IF NOT EXISTS tag_idx ON tbl_slog_check( tag );");
    }

    public long n0(zh6 zh6Var) {
        return d0("tbl_slog_report", zh6Var);
    }

    public final void o(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tbl_slog_download (_id INTEGER PRIMARY KEY AUTOINCREMENT,type TEXT,source TEXT,file TEXT,downloadUrl TEXT,addTime INTEGER);");
    }

    public jt1 o0(String str) {
        Cursor cursor = null;
        jt1 jt1Var = null;
        try {
            Cursor query = getReadableDatabase().query("tbl_slog_download", null, "file=?", new String[]{str}, null, null, null, null);
            try {
                if (query.getCount() > 0) {
                    query.moveToFirst();
                    jt1Var = new jt1();
                    jt1Var.onReadFromDatabase(query);
                }
                jd3.a(query);
                return jt1Var;
            } catch (Throwable th) {
                th = th;
                cursor = query;
                jd3.a(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        v(sQLiteDatabase);
        t(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            v(sQLiteDatabase);
            t(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ProductionEnv.d("SLogDBHelper", "oldVersion: " + i + ", newVersion: " + i2);
        if (i < i2) {
            v(sQLiteDatabase);
            t(sQLiteDatabase);
        }
    }

    public jt1 q0(String str) {
        Cursor cursor = null;
        jt1 jt1Var = null;
        try {
            Cursor query = getReadableDatabase().query("tbl_slog_download", null, "source=?", new String[]{str}, null, null, null, null);
            try {
                if (query.getCount() > 0) {
                    query.moveToFirst();
                    jt1Var = new jt1();
                    jt1Var.onReadFromDatabase(query);
                }
                jd3.a(query);
                return jt1Var;
            } catch (Throwable th) {
                th = th;
                cursor = query;
                jd3.a(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void r(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tbl_slog_report (_id INTEGER PRIMARY KEY AUTOINCREMENT,file_name TEXT,tag VARCHAR(255),url TEXT,add_time INTEGER,last_attempt INTEGER,attempt TINYINT,extras TEXT);CREATE INDEX IF NOT EXISTS tag_idx ON tbl_slog_report( tag );CREATE INDEX IF NOT EXISTS add_time_idx ON tbl_slog_report( add_time ASC );");
    }

    public List r0(int i) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = readableDatabase.query("tbl_slog_download", null, null, null, null, null, "addTime DESC", i + "");
            while (cursor.moveToNext()) {
                jt1 jt1Var = new jt1();
                jt1Var.onReadFromDatabase(cursor);
                arrayList.add(jt1Var);
            }
            return arrayList;
        } finally {
            jd3.a(cursor);
        }
    }

    public final void t(SQLiteDatabase sQLiteDatabase) {
        r(sQLiteDatabase);
        m(sQLiteDatabase);
        o(sQLiteDatabase);
    }

    public final void u(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    public final void v(SQLiteDatabase sQLiteDatabase) {
        u(sQLiteDatabase, "tbl_slog_report");
        u(sQLiteDatabase, "tbl_slog_check");
        u(sQLiteDatabase, "tbl_slog_download");
    }

    public synchronized List w() {
        ArrayList arrayList;
        Cursor query = getReadableDatabase().query("tbl_slog_check", null, "url is not null and path is not null", null, null, null, null, null);
        arrayList = new ArrayList(query.getCount());
        while (query.moveToNext()) {
            tl0 tl0Var = new tl0();
            tl0Var.onReadFromDatabase(query);
            arrayList.add(tl0Var);
        }
        jd3.a(query);
        return ru0.a(arrayList);
    }

    public List x() {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query("tbl_slog_report", null, null, null, null, null, "add_time DESC", null);
            ArrayList arrayList = new ArrayList(cursor.getCount());
            while (cursor.moveToNext()) {
                zh6 zh6Var = new zh6();
                zh6Var.onReadFromDatabase(cursor);
                arrayList.add(zh6Var);
            }
            jd3.a(cursor);
            return ru0.a(arrayList);
        } catch (Throwable th) {
            jd3.a(cursor);
            throw th;
        }
    }

    public boolean x0(tl0 tl0Var) {
        if (tl0Var == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        tl0Var.onAddToDatabase(contentValues);
        long j = 0;
        try {
            try {
                writableDatabase.beginTransaction();
                j = writableDatabase.update("tbl_slog_check", contentValues, "_id=?", new String[]{tl0Var.getId() + ""});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
            if (j != 1) {
                return false;
            }
            return true;
        } finally {
            w0(writableDatabase);
        }
    }

    public synchronized tl0 y(String str) {
        Cursor query;
        tl0 tl0Var;
        Cursor cursor = null;
        tl0Var = null;
        try {
            query = getReadableDatabase().query("tbl_slog_check", null, "path=?", new String[]{str}, null, null, null, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (query.getCount() > 0) {
                query.moveToFirst();
                tl0Var = new tl0();
                tl0Var.onReadFromDatabase(query);
            }
            jd3.a(query);
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
            jd3.a(cursor);
            throw th;
        }
        return tl0Var;
    }

    public boolean y0(jt1 jt1Var) {
        if (jt1Var == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        jt1Var.onAddToDatabase(contentValues);
        long j = 0;
        try {
            try {
                writableDatabase.beginTransaction();
                j = writableDatabase.update("tbl_slog_download", contentValues, "_id=?", new String[]{jt1Var.getId() + ""});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
            if (j < 1) {
                return false;
            }
            return true;
        } finally {
            w0(writableDatabase);
        }
    }

    public boolean z0(tl0 tl0Var) {
        if (tl0Var == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        tl0Var.onAddToDatabase(contentValues);
        long j = 0;
        try {
            try {
                writableDatabase.beginTransaction();
                j = writableDatabase.update("tbl_slog_check", contentValues, "tag=?", new String[]{"logcat"});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
            if (j < 1) {
                return false;
            }
            return true;
        } finally {
            w0(writableDatabase);
        }
    }
}
