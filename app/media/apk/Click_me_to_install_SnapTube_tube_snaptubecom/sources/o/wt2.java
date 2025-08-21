package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import java.util.List;
/* loaded from: classes.dex */
public class wt2 implements it7 {
    public static final String[] b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];
    public final SQLiteDatabase a;

    /* loaded from: classes.dex */
    public class a implements SQLiteDatabase.CursorFactory {
        public final /* synthetic */ lt7 a;

        public a(lt7 lt7Var) {
            this.a = lt7Var;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new zt2(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* loaded from: classes.dex */
    public class b implements SQLiteDatabase.CursorFactory {
        public final /* synthetic */ lt7 a;

        public b(lt7 lt7Var) {
            this.a = lt7Var;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new zt2(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public wt2(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // o.it7
    public void B() {
        this.a.beginTransaction();
    }

    @Override // o.it7
    public List F() {
        return this.a.getAttachedDbs();
    }

    @Override // o.it7
    public void G(String str) {
        this.a.execSQL(str);
    }

    @Override // o.it7
    public void J() {
        this.a.setTransactionSuccessful();
    }

    @Override // o.it7
    public void K(String str, Object[] objArr) {
        this.a.execSQL(str, objArr);
    }

    @Override // o.it7
    public void L() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // o.it7
    public Cursor M(lt7 lt7Var) {
        return this.a.rawQueryWithFactory(new a(lt7Var), lt7Var.a(), c, null);
    }

    @Override // o.it7
    public void P() {
        this.a.endTransaction();
    }

    @Override // o.it7
    public void W(int i) {
        this.a.setVersion(i);
    }

    public boolean a(SQLiteDatabase sQLiteDatabase) {
        if (this.a == sQLiteDatabase) {
            return true;
        }
        return false;
    }

    @Override // o.it7
    public Cursor a0(lt7 lt7Var, CancellationSignal cancellationSignal) {
        return dt7.c(this.a, lt7Var.a(), c, null, cancellationSignal, new b(lt7Var));
    }

    @Override // o.it7
    public mt7 b0(String str) {
        return new au2(this.a.compileStatement(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.it7
    public int getVersion() {
        return this.a.getVersion();
    }

    @Override // o.it7
    public Cursor i0(String str) {
        return M(new qb7(str));
    }

    @Override // o.it7
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // o.it7
    public long j0(String str, int i, ContentValues contentValues) {
        return this.a.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // o.it7
    public boolean m0() {
        return this.a.inTransaction();
    }

    @Override // o.it7
    public boolean t0() {
        return dt7.b(this.a);
    }

    @Override // o.it7
    public String z() {
        return this.a.getPath();
    }
}
