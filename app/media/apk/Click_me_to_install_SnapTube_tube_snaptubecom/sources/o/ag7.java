package o;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.Collection;
/* loaded from: classes4.dex */
public class ag7 extends s60 {
    public final Context a;
    public final Collection b;

    public ag7(Context context, Collection collection) {
        super(context, "snaptube.db", null, 20);
        this.b = collection;
        this.a = context.getApplicationContext();
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        for (jd1 jd1Var : this.b) {
            if (jd1Var instanceof kd1) {
                jd1Var.e(this.a, sQLiteDatabase);
            }
        }
    }

    private void f(SQLiteDatabase sQLiteDatabase) {
        for (jd1 jd1Var : this.b) {
            if (jd1Var instanceof kd1) {
                jd1Var.b(sQLiteDatabase);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        f(sQLiteDatabase);
        d(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        for (jd1 jd1Var : this.b) {
            jd1Var.f(this.a, sQLiteDatabase, i, i2);
        }
    }
}
