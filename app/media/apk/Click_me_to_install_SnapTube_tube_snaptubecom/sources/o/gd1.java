package o;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* loaded from: classes4.dex */
public final class gd1 implements dc6 {
    public SQLiteDatabase a;

    @Override // o.dc6
    /* renamed from: c */
    public SQLiteDatabase a(SQLiteOpenHelper sQLiteOpenHelper, rx3 rx3Var) {
        cr3.f(sQLiteOpenHelper, "thisRef");
        cr3.f(rx3Var, "property");
        SQLiteDatabase sQLiteDatabase = this.a;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                return sQLiteDatabase;
            }
        }
        SQLiteDatabase writableDatabase = sQLiteOpenHelper.getWritableDatabase();
        this.a = writableDatabase;
        cr3.e(writableDatabase, "thisRef.writableDatabase…o { sqLiteDatabase = it }");
        return writableDatabase;
    }
}
