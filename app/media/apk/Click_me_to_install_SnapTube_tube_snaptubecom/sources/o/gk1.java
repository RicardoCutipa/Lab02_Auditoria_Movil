package o;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public final class gk1 implements fk1 {
    public final RoomDatabase a;
    public final b42 b;
    public final a42 c;
    public final n87 d;
    public final n87 e;
    public final n87 f;

    /* loaded from: classes4.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `delete_record` (`id`,`deleteTime`,`downloadUrl`,`title`,`fileSize`,`duration`,`cover`,`deletePath`,`format`,`mediaType`,`delete_source`,`plugin_message`,`isVideo`,`isAudio`,`isImage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, ek1 ek1Var) {
            mt7Var.c0(1, ek1Var.j());
            mt7Var.c0(2, ek1Var.d());
            if (ek1Var.f() == null) {
                mt7Var.k0(3);
            } else {
                mt7Var.X(3, ek1Var.f());
            }
            if (ek1Var.m() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, ek1Var.m());
            }
            mt7Var.c0(5, ek1Var.h());
            mt7Var.c0(6, ek1Var.g());
            if (ek1Var.a() == null) {
                mt7Var.k0(7);
            } else {
                mt7Var.X(7, ek1Var.a());
            }
            if (ek1Var.b() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, ek1Var.b());
            }
            if (ek1Var.i() == null) {
                mt7Var.k0(9);
            } else {
                mt7Var.X(9, ek1Var.i());
            }
            mt7Var.c0(10, ek1Var.k());
            mt7Var.c0(11, ek1Var.c());
            if (ek1Var.l() == null) {
                mt7Var.k0(12);
            } else {
                mt7Var.X(12, ek1Var.l());
            }
            mt7Var.c0(13, ek1Var.p() ? 1L : 0L);
            mt7Var.c0(14, ek1Var.n() ? 1L : 0L);
            mt7Var.c0(15, ek1Var.o() ? 1L : 0L);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `delete_record` WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, ek1 ek1Var) {
            mt7Var.c0(1, ek1Var.j());
        }
    }

    /* loaded from: classes4.dex */
    public class c extends n87 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM delete_record WHERE id =?";
        }
    }

    /* loaded from: classes4.dex */
    public class d extends n87 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM delete_record";
        }
    }

    /* loaded from: classes4.dex */
    public class e extends n87 {
        public e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM delete_record WHERE delete_source=?";
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Callable {
        public final /* synthetic */ tl6 a;

        public f(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            String string;
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            int i;
            boolean z;
            boolean z2;
            boolean z3;
            Cursor b = ea1.b(gk1.this.a, this.a, false, null);
            try {
                int e = y81.e(b, "id");
                int e2 = y81.e(b, "deleteTime");
                int e3 = y81.e(b, Format.Fields.DOWNLOAD_URL);
                int e4 = y81.e(b, "title");
                int e5 = y81.e(b, Format.Fields.FILE_SIZE);
                int e6 = y81.e(b, IntentUtil.DURATION);
                int e7 = y81.e(b, "cover");
                int e8 = y81.e(b, "deletePath");
                int e9 = y81.e(b, SnaptubeAdModel.KEY_FORMAT);
                int e10 = y81.e(b, "mediaType");
                int e11 = y81.e(b, "delete_source");
                int e12 = y81.e(b, "plugin_message");
                int e13 = y81.e(b, "isVideo");
                int e14 = y81.e(b, "isAudio");
                int e15 = y81.e(b, "isImage");
                int i2 = e14;
                ArrayList arrayList = new ArrayList(b.getCount());
                while (b.moveToNext()) {
                    long j = b.getLong(e);
                    long j2 = b.getLong(e2);
                    if (b.isNull(e3)) {
                        string = null;
                    } else {
                        string = b.getString(e3);
                    }
                    if (b.isNull(e4)) {
                        string2 = null;
                    } else {
                        string2 = b.getString(e4);
                    }
                    long j3 = b.getLong(e5);
                    long j4 = b.getLong(e6);
                    if (b.isNull(e7)) {
                        string3 = null;
                    } else {
                        string3 = b.getString(e7);
                    }
                    if (b.isNull(e8)) {
                        string4 = null;
                    } else {
                        string4 = b.getString(e8);
                    }
                    if (b.isNull(e9)) {
                        string5 = null;
                    } else {
                        string5 = b.getString(e9);
                    }
                    int i3 = b.getInt(e10);
                    int i4 = b.getInt(e11);
                    if (b.isNull(e12)) {
                        string6 = null;
                    } else {
                        string6 = b.getString(e12);
                    }
                    ek1 ek1Var = new ek1(j, j2, string, string2, j3, j4, string3, string4, string5, i3, i4, string6);
                    if (b.getInt(e13) != 0) {
                        i = e;
                        z = true;
                    } else {
                        i = e;
                        z = false;
                    }
                    ek1Var.s(z);
                    int i5 = i2;
                    if (b.getInt(i5) != 0) {
                        i2 = i5;
                        z2 = true;
                    } else {
                        i2 = i5;
                        z2 = false;
                    }
                    ek1Var.q(z2);
                    int i6 = e15;
                    if (b.getInt(i6) != 0) {
                        e15 = i6;
                        z3 = true;
                    } else {
                        e15 = i6;
                        z3 = false;
                    }
                    ek1Var.r(z3);
                    arrayList.add(ek1Var);
                    e = i;
                }
                return arrayList;
            } finally {
                b.close();
            }
        }

        public void finalize() {
            this.a.release();
        }
    }

    public gk1(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
        this.e = new d(roomDatabase);
        this.f = new e(roomDatabase);
    }

    public static List h() {
        return Collections.emptyList();
    }

    @Override // o.fk1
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

    @Override // o.fk1
    public List b(int i) {
        tl6 tl6Var;
        int e2;
        int e3;
        int e4;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        tl6 c2 = tl6.c("SELECT * FROM delete_record WHERE delete_source = ?", 1);
        c2.c0(1, i);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            e2 = y81.e(b2, "id");
            e3 = y81.e(b2, "deleteTime");
            e4 = y81.e(b2, Format.Fields.DOWNLOAD_URL);
            e5 = y81.e(b2, "title");
            e6 = y81.e(b2, Format.Fields.FILE_SIZE);
            e7 = y81.e(b2, IntentUtil.DURATION);
            e8 = y81.e(b2, "cover");
            e9 = y81.e(b2, "deletePath");
            e10 = y81.e(b2, SnaptubeAdModel.KEY_FORMAT);
            e11 = y81.e(b2, "mediaType");
            e12 = y81.e(b2, "delete_source");
            e13 = y81.e(b2, "plugin_message");
            e14 = y81.e(b2, "isVideo");
            e15 = y81.e(b2, "isAudio");
            tl6Var = c2;
        } catch (Throwable th) {
            th = th;
            tl6Var = c2;
        }
        try {
            int e16 = y81.e(b2, "isImage");
            int i3 = e15;
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                long j = b2.getLong(e2);
                long j2 = b2.getLong(e3);
                if (b2.isNull(e4)) {
                    string = null;
                } else {
                    string = b2.getString(e4);
                }
                if (b2.isNull(e5)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e5);
                }
                long j3 = b2.getLong(e6);
                long j4 = b2.getLong(e7);
                if (b2.isNull(e8)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e8);
                }
                if (b2.isNull(e9)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e9);
                }
                if (b2.isNull(e10)) {
                    string5 = null;
                } else {
                    string5 = b2.getString(e10);
                }
                int i4 = b2.getInt(e11);
                int i5 = b2.getInt(e12);
                if (b2.isNull(e13)) {
                    string6 = null;
                } else {
                    string6 = b2.getString(e13);
                }
                ek1 ek1Var = new ek1(j, j2, string, string2, j3, j4, string3, string4, string5, i4, i5, string6);
                if (b2.getInt(e14) != 0) {
                    i2 = e2;
                    z = true;
                } else {
                    i2 = e2;
                    z = false;
                }
                ek1Var.s(z);
                int i6 = i3;
                if (b2.getInt(i6) != 0) {
                    i3 = i6;
                    z2 = true;
                } else {
                    i3 = i6;
                    z2 = false;
                }
                ek1Var.q(z2);
                int i7 = e16;
                if (b2.getInt(i7) != 0) {
                    e16 = i7;
                    z3 = true;
                } else {
                    e16 = i7;
                    z3 = false;
                }
                ek1Var.r(z3);
                arrayList.add(ek1Var);
                e2 = i2;
            }
            b2.close();
            tl6Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b2.close();
            tl6Var.release();
            throw th;
        }
    }

    @Override // o.fk1
    public void c(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.i(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.fk1
    public void d(long j) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.d.a();
        a2.c0(1, j);
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.f(a2);
        }
    }

    @Override // o.fk1
    public LiveData e(int i) {
        tl6 c2 = tl6.c("SELECT * FROM delete_record WHERE delete_source = ? ORDER BY deleteTime DESC", 1);
        c2.c0(1, i);
        return this.a.getInvalidationTracker().e(new String[]{"delete_record"}, false, new f(c2));
    }

    @Override // o.fk1
    public void f(int i) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.f.a();
        a2.c0(1, i);
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.f(a2);
        }
    }
}
