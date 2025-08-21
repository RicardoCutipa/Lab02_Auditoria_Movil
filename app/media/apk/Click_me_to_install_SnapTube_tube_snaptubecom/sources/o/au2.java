package o;

import android.database.sqlite.SQLiteStatement;
/* loaded from: classes.dex */
public class au2 extends zt2 implements mt7 {
    public final SQLiteStatement b;

    public au2(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.b = sQLiteStatement;
    }

    @Override // o.mt7
    public int H() {
        return this.b.executeUpdateDelete();
    }

    @Override // o.mt7
    public long T() {
        return this.b.executeInsert();
    }
}
