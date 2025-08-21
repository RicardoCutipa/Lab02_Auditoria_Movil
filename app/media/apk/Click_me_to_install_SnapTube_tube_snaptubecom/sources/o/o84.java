package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public final class o84 implements n84 {
    public final RoomDatabase a;
    public final b42 b;
    public final a42 c;
    public final n87 d;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `lock_file` (`file_path`,`origin_path`,`file_type`,`created_time`) VALUES (?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, m84 m84Var) {
            if (m84Var.b() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, m84Var.b());
            }
            if (m84Var.d() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, m84Var.d());
            }
            mt7Var.c0(3, m84Var.c());
            mt7Var.c0(4, m84Var.a());
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `lock_file` WHERE `file_path` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, m84 m84Var) {
            if (m84Var.b() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, m84Var.b());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends n87 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM lock_file WHERE origin_path = ?";
        }
    }

    public o84(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }

    public static List k() {
        return Collections.emptyList();
    }

    @Override // o.n84
    public void a(m84 m84Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(m84Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.n84
    public String b(String str) {
        tl6 c2 = tl6.c("Select file_path FROM lock_file WHERE origin_path = ?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        String str2 = null;
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst() && !b2.isNull(0)) {
                str2 = b2.getString(0);
            }
            return str2;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public void c(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.n84
    public List d(String str, String str2) {
        String string;
        String string2;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE (file_type = 1 OR file_type = 2) AND (file_path LIKE ? OR file_path LIKE ?) ORDER BY created_time DESC", 2);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        if (str2 == null) {
            c2.k0(2);
        } else {
            c2.X(2, str2);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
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
                arrayList.add(new m84(string, string2, b2.getInt(e3), b2.getLong(e4)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public List e(String str) {
        String string;
        String string2;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE (file_type = 1 OR file_type = 2) AND file_path LIKE ? ORDER BY created_time DESC", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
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
                arrayList.add(new m84(string, string2, b2.getInt(e3), b2.getLong(e4)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public List f(int i) {
        String string;
        String string2;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE file_type = ? ORDER BY created_time DESC", 1);
        c2.c0(1, i);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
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
                arrayList.add(new m84(string, string2, b2.getInt(e3), b2.getLong(e4)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public void g(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.d.a();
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
            this.d.f(a2);
        }
    }

    @Override // o.n84
    public List h(String str) {
        String string;
        String string2;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE (file_type = 1 OR file_type = 2) AND file_path GLOB ? ORDER BY created_time DESC", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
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
                arrayList.add(new m84(string, string2, b2.getInt(e3), b2.getLong(e4)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public m84 i(String str) {
        String string;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE origin_path = ?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        m84 m84Var = null;
        String string2 = null;
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
            if (b2.moveToFirst()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (!b2.isNull(e2)) {
                    string2 = b2.getString(e2);
                }
                m84Var = new m84(string, string2, b2.getInt(e3), b2.getLong(e4));
            }
            return m84Var;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.n84
    public m84 j(String str) {
        String string;
        tl6 c2 = tl6.c("Select * FROM lock_file WHERE file_path = ?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        m84 m84Var = null;
        String string2 = null;
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e = y81.e(b2, "file_path");
            int e2 = y81.e(b2, "origin_path");
            int e3 = y81.e(b2, "file_type");
            int e4 = y81.e(b2, "created_time");
            if (b2.moveToFirst()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (!b2.isNull(e2)) {
                    string2 = b2.getString(e2);
                }
                m84Var = new m84(string, string2, b2.getInt(e3), b2.getLong(e4));
            }
            return m84Var;
        } finally {
            b2.close();
            c2.release();
        }
    }
}
