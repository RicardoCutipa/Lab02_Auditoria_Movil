package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public final class nk4 implements mk4 {
    public final RoomDatabase a;
    public final b42 b;
    public final a42 c;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `media_bak` (`path`,`formatTag`,`duration`,`title`,`fileSize`,`source`,`mediaType`,`thumbnail`,`createTime`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, lk4 lk4Var) {
            if (lk4Var.g() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, lk4Var.g());
            }
            if (lk4Var.e() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, lk4Var.e());
            }
            mt7Var.c0(3, lk4Var.c());
            if (lk4Var.j() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, lk4Var.j());
            }
            mt7Var.c0(5, lk4Var.d());
            if (lk4Var.h() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, lk4Var.h());
            }
            mt7Var.c0(7, lk4Var.f());
            if (lk4Var.i() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, lk4Var.i());
            }
            mt7Var.c0(9, lk4Var.b());
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `media_bak` WHERE `path` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, lk4 lk4Var) {
            if (lk4Var.g() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, lk4Var.g());
            }
        }
    }

    public nk4(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List g() {
        return Collections.emptyList();
    }

    @Override // o.mk4
    public void a(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.mk4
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

    @Override // o.mk4
    public lk4 c(String str) {
        String string;
        String string2;
        String string3;
        String string4;
        tl6 c = tl6.c("SELECT * FROM media_bak WHERE path=?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        lk4 lk4Var = null;
        String string5 = null;
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e2 = y81.e(b2, "formatTag");
            int e3 = y81.e(b2, IntentUtil.DURATION);
            int e4 = y81.e(b2, "title");
            int e5 = y81.e(b2, Format.Fields.FILE_SIZE);
            int e6 = y81.e(b2, "source");
            int e7 = y81.e(b2, "mediaType");
            int e8 = y81.e(b2, Format.Fields.THUMBNAIL);
            int e9 = y81.e(b2, "createTime");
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
                long j2 = b2.getLong(e5);
                if (b2.isNull(e6)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e6);
                }
                int i = b2.getInt(e7);
                if (!b2.isNull(e8)) {
                    string5 = b2.getString(e8);
                }
                lk4Var = new lk4(string, string2, j, string3, j2, string4, i, string5, b2.getLong(e9));
            }
            return lk4Var;
        } finally {
            b2.close();
            c.release();
        }
    }

    @Override // o.mk4
    public void d(lk4 lk4Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(lk4Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.mk4
    public void e(lk4 lk4Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.h(lk4Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.mk4
    public List f() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        tl6 c = tl6.c("SELECT * FROM media_bak", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e2 = y81.e(b2, "formatTag");
            int e3 = y81.e(b2, IntentUtil.DURATION);
            int e4 = y81.e(b2, "title");
            int e5 = y81.e(b2, Format.Fields.FILE_SIZE);
            int e6 = y81.e(b2, "source");
            int e7 = y81.e(b2, "mediaType");
            int e8 = y81.e(b2, Format.Fields.THUMBNAIL);
            int e9 = y81.e(b2, "createTime");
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
                long j2 = b2.getLong(e5);
                if (b2.isNull(e6)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e6);
                }
                int i = b2.getInt(e7);
                if (b2.isNull(e8)) {
                    string5 = null;
                } else {
                    string5 = b2.getString(e8);
                }
                arrayList.add(new lk4(string, string2, j, string3, j2, string4, i, string5, b2.getLong(e9)));
            }
            return arrayList;
        } finally {
            b2.close();
            c.release();
        }
    }
}
