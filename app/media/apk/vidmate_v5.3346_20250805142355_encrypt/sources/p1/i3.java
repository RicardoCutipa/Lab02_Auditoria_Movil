package p1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class i3 extends o4 {

    /* renamed from: d  reason: collision with root package name */
    public final l3 f3627d;
    public boolean e;

    public i3(m4 m4Var) {
        super(m4Var);
        this.f3627d = new l3(this, l());
    }

    public static long B(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (cursor.moveToFirst()) {
                long j6 = cursor.getLong(0);
                cursor.close();
                return j6;
            }
            cursor.close();
            return -1L;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @Override // p1.o4
    public final boolean A() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0124  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C(byte[] r17, int r18) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.i3.C(byte[], int):boolean");
    }

    public final void D() {
        d();
        n();
        try {
            int delete = F().delete("messages", null, null) + 0;
            if (delete > 0) {
                k().f3775o.a(Integer.valueOf(delete), "Reset local analytics data. records");
            }
        } catch (SQLiteException e) {
            k().f3767g.a(e, "Error resetting local analytics data. error");
        }
    }

    public final void E() {
        n();
        d();
        if (this.e || !l().getDatabasePath("google_app_measurement_local.db").exists()) {
            return;
        }
        int i6 = 5;
        for (int i7 = 0; i7 < 5; i7++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        SQLiteDatabase F = F();
                        if (F == null) {
                            this.e = true;
                            if (F != null) {
                                F.close();
                                return;
                            }
                            return;
                        }
                        F.beginTransaction();
                        F.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        F.setTransactionSuccessful();
                        F.endTransaction();
                        F.close();
                        return;
                    } catch (SQLiteException e) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        k().f3767g.a(e, "Error deleting app launch break from local database");
                        this.e = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e6) {
                    k().f3767g.a(e6, "Error deleting app launch break from local database");
                    this.e = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i6);
                i6 += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        k().f3770j.b("Error deleting app launch break from local database in reasonable time");
    }

    public final SQLiteDatabase F() {
        if (this.e) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f3627d.getWritableDatabase();
        if (writableDatabase == null) {
            this.e = true;
            return null;
        }
        return writableDatabase;
    }
}
