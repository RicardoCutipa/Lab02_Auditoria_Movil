package t;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Date;
/* compiled from: FrameworkSQLiteDatabase.java */
/* loaded from: classes.dex */
public final class a implements s.b {

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f4422b = new String[0];

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f4423a;

    /* compiled from: FrameworkSQLiteDatabase.java */
    /* renamed from: t.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0056a implements SQLiteDatabase.CursorFactory {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s.d f4424a;

        public C0056a(s.d dVar) {
            this.f4424a = dVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f4424a.u(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.f4423a = sQLiteDatabase;
    }

    public final Cursor F(String str) {
        return G(new s.a(str, (Date) null));
    }

    public final Cursor G(s.d dVar) {
        return this.f4423a.rawQueryWithFactory(new C0056a(dVar), dVar.m(), f4422b, null);
    }

    public final void H() {
        this.f4423a.setTransactionSuccessful();
    }

    public final void a() {
        this.f4423a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4423a.close();
    }

    public final void m() {
        this.f4423a.endTransaction();
    }

    public final void u(String str) {
        this.f4423a.execSQL(str);
    }
}
