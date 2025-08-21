package t;

import android.database.sqlite.SQLiteStatement;
/* compiled from: FrameworkSQLiteStatement.java */
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: b  reason: collision with root package name */
    public final SQLiteStatement f4437b;

    public e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f4437b = sQLiteStatement;
    }

    public final int H() {
        return this.f4437b.executeUpdateDelete();
    }
}
