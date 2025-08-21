package o;

import android.database.sqlite.SQLiteProgram;
/* loaded from: classes.dex */
public class zt2 implements kt7 {
    public final SQLiteProgram a;

    public zt2(SQLiteProgram sQLiteProgram) {
        this.a = sQLiteProgram;
    }

    @Override // o.kt7
    public void X(int i, String str) {
        this.a.bindString(i, str);
    }

    @Override // o.kt7
    public void c0(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.kt7
    public void f0(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }

    @Override // o.kt7
    public void i(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // o.kt7
    public void k0(int i) {
        this.a.bindNull(i);
    }
}
