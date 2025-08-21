package o;

import androidx.room.RoomDatabase;
/* loaded from: classes4.dex */
public abstract class q84 extends RoomDatabase.b {
    @Override // androidx.room.RoomDatabase.b
    public void a(it7 it7Var) {
        cr3.f(it7Var, "db");
        super.a(it7Var);
        d(it7Var);
    }

    public abstract void d(it7 it7Var);
}
