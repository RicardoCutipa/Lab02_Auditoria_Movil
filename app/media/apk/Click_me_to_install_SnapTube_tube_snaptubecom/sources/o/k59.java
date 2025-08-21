package o;

import androidx.room.RoomDatabase;
/* loaded from: classes.dex */
public final class k59 implements j59 {
    public final RoomDatabase a;
    public final b42 b;
    public final n87 c;
    public final n87 d;

    /* loaded from: classes.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, i59 i59Var) {
            String str = i59Var.a;
            if (str == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, str);
            }
            byte[] k = androidx.work.b.k(i59Var.b);
            if (k == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.f0(2, k);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends n87 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* loaded from: classes.dex */
    public class c extends n87 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public k59(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }

    @Override // o.j59
    public void a(i59 i59Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(i59Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.j59
    public void delete(String str) {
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

    @Override // o.j59
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.d.a();
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.f(a2);
        }
    }
}
