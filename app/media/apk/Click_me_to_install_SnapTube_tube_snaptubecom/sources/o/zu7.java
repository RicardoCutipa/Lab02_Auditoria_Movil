package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class zu7 implements yu7 {
    public final RoomDatabase a;
    public final b42 b;
    public final n87 c;

    /* loaded from: classes.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, xu7 xu7Var) {
            String str = xu7Var.a;
            if (str == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, str);
            }
            mt7Var.c0(2, xu7Var.b);
        }
    }

    /* loaded from: classes.dex */
    public class b extends n87 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public zu7(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    @Override // o.yu7
    public xu7 a(String str) {
        tl6 c = tl6.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        xu7 xu7Var = null;
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, "work_spec_id");
            int e2 = y81.e(b2, "system_id");
            if (b2.moveToFirst()) {
                xu7Var = new xu7(b2.getString(e), b2.getInt(e2));
            }
            return xu7Var;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.yu7
    public List b() {
        tl6 c = tl6.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.yu7
    public void c(xu7 xu7Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(xu7Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.yu7
    public void d(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.c.a();
        if (str == null) {
            a2.k0(1);
        } else {
            a2.X(1, str);
        }
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.f(a2);
        }
    }
}
