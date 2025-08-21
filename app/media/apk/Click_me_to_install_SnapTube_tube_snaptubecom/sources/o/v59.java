package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class v59 implements u59 {
    public final RoomDatabase a;
    public final b42 b;

    /* loaded from: classes.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, t59 t59Var) {
            String str = t59Var.a;
            if (str == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, str);
            }
            String str2 = t59Var.b;
            if (str2 == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, str2);
            }
        }
    }

    public v59(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
    }

    @Override // o.u59
    public void a(t59 t59Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(t59Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.u59
    public List b(String str) {
        tl6 c = tl6.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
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
}
