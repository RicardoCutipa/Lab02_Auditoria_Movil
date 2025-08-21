package o;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
/* loaded from: classes4.dex */
public abstract class jd1 {
    public abstract int a(SQLiteDatabase sQLiteDatabase, Uri uri, String str, String[] strArr);

    public abstract void b(SQLiteDatabase sQLiteDatabase);

    public abstract String c();

    public abstract long d(SQLiteDatabase sQLiteDatabase, Uri uri, ContentValues contentValues);

    public abstract void e(Context context, SQLiteDatabase sQLiteDatabase);

    public abstract void f(Context context, SQLiteDatabase sQLiteDatabase, int i, int i2);

    public Cursor g(SQLiteDatabase sQLiteDatabase, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return sQLiteDatabase.query(c(), strArr, str, strArr2, null, null, str2);
    }

    public abstract int h(SQLiteDatabase sQLiteDatabase, Uri uri, ContentValues contentValues, String str, String[] strArr);
}
