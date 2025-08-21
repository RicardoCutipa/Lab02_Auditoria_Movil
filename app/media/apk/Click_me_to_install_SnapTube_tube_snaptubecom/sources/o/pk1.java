package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class pk1 implements ok1 {
    public final RoomDatabase a;
    public final b42 b;

    /* loaded from: classes.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, lk1 lk1Var) {
            String str = lk1Var.a;
            if (str == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, str);
            }
            String str2 = lk1Var.b;
            if (str2 == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, str2);
            }
        }
    }

    public pk1(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
    }

    @Override // o.ok1
    public List a(String str) {
        tl6 c = tl6.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b = ea1.b(this.a, c, false, null);
        try {
            ArrayList arrayList = new ArrayList(b.getCount());
            while (b.moveToNext()) {
                arrayList.add(b.getString(0));
            }
            return arrayList;
        } finally {
            b.close();
            c.release();
        }
    }

    @Override // o.ok1
    public boolean b(String str) {
        boolean z = true;
        tl6 c = tl6.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z2 = false;
        Cursor b = ea1.b(this.a, c, false, null);
        try {
            if (b.moveToFirst()) {
                if (b.getInt(0) == 0) {
                    z = false;
                }
                z2 = z;
            }
            return z2;
        } finally {
            b.close();
            c.release();
        }
    }

    @Override // o.ok1
    public boolean c(String str) {
        boolean z = true;
        tl6 c = tl6.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z2 = false;
        Cursor b = ea1.b(this.a, c, false, null);
        try {
            if (b.moveToFirst()) {
                if (b.getInt(0) == 0) {
                    z = false;
                }
                z2 = z;
            }
            return z2;
        } finally {
            b.close();
            c.release();
        }
    }

    @Override // o.ok1
    public void d(lk1 lk1Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(lk1Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
