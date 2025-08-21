package androidx.room;

import android.database.Cursor;
import java.util.List;
import o.it7;
import o.jt7;
import o.qb7;
import o.sl6;
import o.ts4;
/* loaded from: classes.dex */
public class g extends jt7.a {
    public androidx.room.a b;
    public final a c;
    public final String d;
    public final String e;

    /* loaded from: classes.dex */
    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public abstract void a(it7 it7Var);

        public abstract void b(it7 it7Var);

        public abstract void c(it7 it7Var);

        public abstract void d(it7 it7Var);

        public abstract void e(it7 it7Var);

        public abstract void f(it7 it7Var);

        public abstract b g(it7 it7Var);
    }

    /* loaded from: classes.dex */
    public static class b {
        public final boolean a;
        public final String b;

        public b(boolean z, String str) {
            this.a = z;
            this.b = str;
        }
    }

    public g(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.a);
        this.b = aVar;
        this.c = aVar2;
        this.d = str;
        this.e = str2;
    }

    public static boolean j(it7 it7Var) {
        Cursor i0 = it7Var.i0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (i0.moveToFirst()) {
                if (i0.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            i0.close();
        }
    }

    public static boolean k(it7 it7Var) {
        Cursor i0 = it7Var.i0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (i0.moveToFirst()) {
                if (i0.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            i0.close();
        }
    }

    @Override // o.jt7.a
    public void b(it7 it7Var) {
        super.b(it7Var);
    }

    @Override // o.jt7.a
    public void d(it7 it7Var) {
        boolean j = j(it7Var);
        this.c.a(it7Var);
        if (!j) {
            b g = this.c.g(it7Var);
            if (!g.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g.b);
            }
        }
        l(it7Var);
        this.c.c(it7Var);
    }

    @Override // o.jt7.a
    public void e(it7 it7Var, int i, int i2) {
        g(it7Var, i, i2);
    }

    @Override // o.jt7.a
    public void f(it7 it7Var) {
        super.f(it7Var);
        h(it7Var);
        this.c.d(it7Var);
        this.b = null;
    }

    @Override // o.jt7.a
    public void g(it7 it7Var, int i, int i2) {
        List<ts4> c;
        androidx.room.a aVar = this.b;
        if (aVar != null && (c = aVar.d.c(i, i2)) != null) {
            this.c.f(it7Var);
            for (ts4 ts4Var : c) {
                ts4Var.a(it7Var);
            }
            b g = this.c.g(it7Var);
            if (g.a) {
                this.c.e(it7Var);
                l(it7Var);
                return;
            }
            throw new IllegalStateException("Migration didn't properly handle: " + g.b);
        }
        androidx.room.a aVar2 = this.b;
        if (aVar2 != null && !aVar2.a(i, i2)) {
            this.c.b(it7Var);
            this.c.a(it7Var);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public final void h(it7 it7Var) {
        String str;
        if (k(it7Var)) {
            Cursor M = it7Var.M(new qb7("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                if (M.moveToFirst()) {
                    str = M.getString(0);
                } else {
                    str = null;
                }
                M.close();
                if (!this.d.equals(str) && !this.e.equals(str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
                return;
            } catch (Throwable th) {
                M.close();
                throw th;
            }
        }
        b g = this.c.g(it7Var);
        if (g.a) {
            this.c.e(it7Var);
            l(it7Var);
            return;
        }
        throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g.b);
    }

    public final void i(it7 it7Var) {
        it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    public final void l(it7 it7Var) {
        i(it7Var);
        it7Var.G(sl6.a(this.d));
    }
}
