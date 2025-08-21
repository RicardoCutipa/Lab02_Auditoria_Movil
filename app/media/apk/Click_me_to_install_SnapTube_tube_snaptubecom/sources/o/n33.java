package o;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public final class n33 implements m33 {
    public final RoomDatabase a;
    public final b42 b;
    public final a42 c;
    public final a42 d;
    public final n87 e;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `history` (`id`,`title`,`fileSize`,`mediaType`,`downloadTime`,`downloadUrl`,`path`,`referrer`,`format`,`cover`,`extra`,`is_lock`,`plugin_message`,`duration`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, y23 y23Var) {
            if (y23Var.h() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, y23Var.h());
            }
            if (y23Var.m() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, y23Var.m());
            }
            mt7Var.c0(3, y23Var.f());
            mt7Var.c0(4, y23Var.i());
            mt7Var.c0(5, y23Var.b());
            if (y23Var.c() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, y23Var.c());
            }
            if (y23Var.j() == null) {
                mt7Var.k0(7);
            } else {
                mt7Var.X(7, y23Var.j());
            }
            if (y23Var.l() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, y23Var.l());
            }
            if (y23Var.g() == null) {
                mt7Var.k0(9);
            } else {
                mt7Var.X(9, y23Var.g());
            }
            if (y23Var.a() == null) {
                mt7Var.k0(10);
            } else {
                mt7Var.X(10, y23Var.a());
            }
            if (y23Var.e() == null) {
                mt7Var.k0(11);
            } else {
                mt7Var.X(11, y23Var.e());
            }
            mt7Var.c0(12, y23Var.n());
            if (y23Var.k() == null) {
                mt7Var.k0(13);
            } else {
                mt7Var.X(13, y23Var.k());
            }
            mt7Var.c0(14, y23Var.d());
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `history` WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, y23 y23Var) {
            if (y23Var.h() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, y23Var.h());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends a42 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE OR ABORT `history` SET `id` = ?,`title` = ?,`fileSize` = ?,`mediaType` = ?,`downloadTime` = ?,`downloadUrl` = ?,`path` = ?,`referrer` = ?,`format` = ?,`cover` = ?,`extra` = ?,`is_lock` = ?,`plugin_message` = ?,`duration` = ? WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, y23 y23Var) {
            if (y23Var.h() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, y23Var.h());
            }
            if (y23Var.m() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, y23Var.m());
            }
            mt7Var.c0(3, y23Var.f());
            mt7Var.c0(4, y23Var.i());
            mt7Var.c0(5, y23Var.b());
            if (y23Var.c() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, y23Var.c());
            }
            if (y23Var.j() == null) {
                mt7Var.k0(7);
            } else {
                mt7Var.X(7, y23Var.j());
            }
            if (y23Var.l() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, y23Var.l());
            }
            if (y23Var.g() == null) {
                mt7Var.k0(9);
            } else {
                mt7Var.X(9, y23Var.g());
            }
            if (y23Var.a() == null) {
                mt7Var.k0(10);
            } else {
                mt7Var.X(10, y23Var.a());
            }
            if (y23Var.e() == null) {
                mt7Var.k0(11);
            } else {
                mt7Var.X(11, y23Var.e());
            }
            mt7Var.c0(12, y23Var.n());
            if (y23Var.k() == null) {
                mt7Var.k0(13);
            } else {
                mt7Var.X(13, y23Var.k());
            }
            mt7Var.c0(14, y23Var.d());
            if (y23Var.h() == null) {
                mt7Var.k0(15);
            } else {
                mt7Var.X(15, y23Var.h());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d extends n87 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE history SET id = ? WHERE id = ?";
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Callable {
        public final /* synthetic */ tl6 a;

        public e(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            int i;
            Cursor b = ea1.b(n33.this.a, this.a, false, null);
            try {
                if (b.moveToFirst()) {
                    i = Integer.valueOf(b.getInt(0));
                } else {
                    i = 0;
                }
                b.close();
                return i;
            } catch (Throwable th) {
                b.close();
                throw th;
            }
        }

        public void finalize() {
            this.a.release();
        }
    }

    public n33(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
        this.e = new d(roomDatabase);
    }

    public static List j() {
        return Collections.emptyList();
    }

    @Override // o.m33
    public void b(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.i(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.m33
    public y23 c(String str) {
        y23 y23Var;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        tl6 c2 = tl6.c("SELECT * FROM history WHERE path = ? LIMIT 1", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "id");
            int e3 = y81.e(b2, "title");
            int e4 = y81.e(b2, Format.Fields.FILE_SIZE);
            int e5 = y81.e(b2, "mediaType");
            int e6 = y81.e(b2, "downloadTime");
            int e7 = y81.e(b2, Format.Fields.DOWNLOAD_URL);
            int e8 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e9 = y81.e(b2, "referrer");
            int e10 = y81.e(b2, SnaptubeAdModel.KEY_FORMAT);
            int e11 = y81.e(b2, "cover");
            int e12 = y81.e(b2, "extra");
            int e13 = y81.e(b2, "is_lock");
            int e14 = y81.e(b2, "plugin_message");
            int e15 = y81.e(b2, IntentUtil.DURATION);
            if (b2.moveToFirst()) {
                if (b2.isNull(e2)) {
                    string = null;
                } else {
                    string = b2.getString(e2);
                }
                if (b2.isNull(e3)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e3);
                }
                long j = b2.getLong(e4);
                int i = b2.getInt(e5);
                long j2 = b2.getLong(e6);
                if (b2.isNull(e7)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e7);
                }
                if (b2.isNull(e8)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e8);
                }
                if (b2.isNull(e9)) {
                    string5 = null;
                } else {
                    string5 = b2.getString(e9);
                }
                if (b2.isNull(e10)) {
                    string6 = null;
                } else {
                    string6 = b2.getString(e10);
                }
                if (b2.isNull(e11)) {
                    string7 = null;
                } else {
                    string7 = b2.getString(e11);
                }
                if (b2.isNull(e12)) {
                    string8 = null;
                } else {
                    string8 = b2.getString(e12);
                }
                int i2 = b2.getInt(e13);
                if (b2.isNull(e14)) {
                    string9 = null;
                } else {
                    string9 = b2.getString(e14);
                }
                y23Var = new y23(string, string2, j, i, j2, string3, string4, string5, string6, string7, string8, i2, string9, b2.getLong(e15));
            } else {
                y23Var = null;
            }
            return y23Var;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.m33
    public void d(y23 y23Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.h(y23Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.m33
    public LiveData e() {
        return this.a.getInvalidationTracker().e(new String[]{"history"}, false, new e(tl6.c("SELECT COUNT(*) FROM history", 0)));
    }

    @Override // o.m33
    public int f() {
        int i = 0;
        tl6 c2 = tl6.c("SELECT COUNT(*) FROM history", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                i = b2.getInt(0);
            }
            return i;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.m33
    public int g() {
        int i = 0;
        tl6 c2 = tl6.c("SELECT COUNT(*) FROM history", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                i = b2.getInt(0);
            }
            return i;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.m33
    public List h(int i, int i2) {
        String string;
        tl6 c2 = tl6.c("SELECT path FROM history LIMIT ? OFFSET ?", 2);
        c2.c0(1, i);
        c2.c0(2, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(0)) {
                    string = null;
                } else {
                    string = b2.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.m33
    public void i(y23... y23VarArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.j(y23VarArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
