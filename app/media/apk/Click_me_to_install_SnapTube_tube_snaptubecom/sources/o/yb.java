package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public final class yb implements xb {
    public final RoomDatabase a;
    public final b42 b;
    public final n87 c;

    /* loaded from: classes3.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `AdResourceCacheTable` (`resource_id`,`parent_id`,`expired_time`,`mime_type`,`resource_sha1`,`resource_length`) VALUES (?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, zb zbVar) {
            if (zbVar.d() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, zbVar.d());
            }
            if (zbVar.c() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, zbVar.c());
            }
            mt7Var.c0(3, zbVar.a());
            if (zbVar.b() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, zbVar.b());
            }
            if (zbVar.f() == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.X(5, zbVar.f());
            }
            mt7Var.c0(6, zbVar.e());
        }
    }

    /* loaded from: classes3.dex */
    public class b extends n87 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM AdResourceCacheTable WHERE resource_id = ?";
        }
    }

    public yb(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List e() {
        return Collections.emptyList();
    }

    @Override // o.xb
    public zb a(String str) {
        String string;
        String string2;
        String string3;
        tl6 c = tl6.c("SELECT * FROM AdResourceCacheTable WHERE resource_id = ?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        zb zbVar = null;
        String string4 = null;
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, "resource_id");
            int e2 = y81.e(b2, "parent_id");
            int e3 = y81.e(b2, "expired_time");
            int e4 = y81.e(b2, "mime_type");
            int e5 = y81.e(b2, "resource_sha1");
            int e6 = y81.e(b2, "resource_length");
            if (b2.moveToFirst()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (b2.isNull(e2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e2);
                }
                long j = b2.getLong(e3);
                if (b2.isNull(e4)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e4);
                }
                if (!b2.isNull(e5)) {
                    string4 = b2.getString(e5);
                }
                zbVar = new zb(string, string2, j, string3, string4, b2.getLong(e6));
            }
            return zbVar;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.xb
    public List b(String str) {
        String string;
        String string2;
        String string3;
        String string4;
        tl6 c = tl6.c("SELECT * FROM AdResourceCacheTable WHERE parent_id = ?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, "resource_id");
            int e2 = y81.e(b2, "parent_id");
            int e3 = y81.e(b2, "expired_time");
            int e4 = y81.e(b2, "mime_type");
            int e5 = y81.e(b2, "resource_sha1");
            int e6 = y81.e(b2, "resource_length");
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (b2.isNull(e2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e2);
                }
                long j = b2.getLong(e3);
                if (b2.isNull(e4)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e4);
                }
                if (b2.isNull(e5)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e5);
                }
                arrayList.add(new zb(string, string2, j, string3, string4, b2.getLong(e6)));
            }
            return arrayList;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.xb
    public void c(String str) {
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

    @Override // o.xb
    public void d(zb zbVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(zbVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
