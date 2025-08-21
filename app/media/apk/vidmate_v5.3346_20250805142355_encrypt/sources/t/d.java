package t;

import android.database.sqlite.SQLiteProgram;
import java.io.Closeable;
/* compiled from: FrameworkSQLiteProgram.java */
/* loaded from: classes.dex */
public class d implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteProgram f4436a;

    public d(SQLiteProgram sQLiteProgram) {
        this.f4436a = sQLiteProgram;
    }

    public final void F(int i6) {
        this.f4436a.bindNull(i6);
    }

    public final void G(int i6, String str) {
        this.f4436a.bindString(i6, str);
    }

    public final void a(byte[] bArr, int i6) {
        this.f4436a.bindBlob(i6, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4436a.close();
    }

    public final void m(int i6, double d2) {
        this.f4436a.bindDouble(i6, d2);
    }

    public final void u(int i6, long j6) {
        this.f4436a.bindLong(i6, j6);
    }
}
