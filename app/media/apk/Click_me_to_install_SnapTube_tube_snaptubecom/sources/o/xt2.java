package o;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.io.File;
import o.jt7;
/* loaded from: classes.dex */
public class xt2 implements jt7 {
    public final Context a;
    public final String b;
    public final jt7.a c;
    public final boolean d;
    public final Object e = new Object();
    public a f;
    public boolean g;

    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {
        public final wt2[] a;
        public final jt7.a b;
        public boolean c;

        /* renamed from: o.xt2$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0576a implements DatabaseErrorHandler {
            public final /* synthetic */ jt7.a a;
            public final /* synthetic */ wt2[] b;

            public C0576a(jt7.a aVar, wt2[] wt2VarArr) {
                this.a = aVar;
                this.b = wt2VarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.a.c(a.c(this.b, sQLiteDatabase));
            }
        }

        public a(Context context, String str, wt2[] wt2VarArr, jt7.a aVar) {
            super(context, str, null, aVar.a, new C0576a(aVar, wt2VarArr));
            this.b = aVar;
            this.a = wt2VarArr;
        }

        public static wt2 c(wt2[] wt2VarArr, SQLiteDatabase sQLiteDatabase) {
            wt2 wt2Var = wt2VarArr[0];
            if (wt2Var == null || !wt2Var.a(sQLiteDatabase)) {
                wt2VarArr[0] = new wt2(sQLiteDatabase);
            }
            return wt2VarArr[0];
        }

        public synchronized it7 a() {
            this.c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (this.c) {
                close();
                return a();
            }
            return b(readableDatabase);
        }

        public wt2 b(SQLiteDatabase sQLiteDatabase) {
            return c(this.a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.a[0] = null;
        }

        public synchronized it7 d() {
            this.c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.c) {
                close();
                return d();
            }
            return b(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.b.b(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.b.d(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.c = true;
            this.b.e(b(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.c) {
                this.b.f(b(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.c = true;
            this.b.g(b(sQLiteDatabase), i, i2);
        }
    }

    public xt2(Context context, String str, jt7.a aVar, boolean z) {
        this.a = context;
        this.b = str;
        this.c = aVar;
        this.d = z;
    }

    public final a a() {
        a aVar;
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    wt2[] wt2VarArr = new wt2[1];
                    if (Build.VERSION.SDK_INT >= 23 && this.b != null && this.d) {
                        this.f = new a(this.a, new File(ft7.a(this.a), this.b).getAbsolutePath(), wt2VarArr, this.c);
                    } else {
                        this.f = new a(this.a, this.b, wt2VarArr, this.c);
                    }
                    dt7.d(this.f, this.g);
                }
                aVar = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // o.jt7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // o.jt7
    public String getDatabaseName() {
        return this.b;
    }

    @Override // o.jt7
    public it7 getReadableDatabase() {
        return a().a();
    }

    @Override // o.jt7
    public it7 getWritableDatabase() {
        return a().d();
    }

    @Override // o.jt7
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.e) {
            try {
                a aVar = this.f;
                if (aVar != null) {
                    dt7.d(aVar, z);
                }
                this.g = z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
