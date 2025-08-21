package snap.clean.boost.fast.security.master.data;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import o.a42;
import o.b42;
import o.ea1;
import o.gc4;
import o.io2;
import o.mt7;
import o.n87;
import o.nq7;
import o.oo2;
import o.ox0;
import o.tl6;
import o.y81;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public final class a implements JunkInfoDao {
    public final RoomDatabase a;
    public final b42 b;
    public final GarbageType.a c = new GarbageType.a();
    public final a42 d;
    public final a42 e;
    public final n87 f;
    public final n87 g;
    public final n87 h;

    /* renamed from: snap.clean.boost.fast.security.master.data.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class CallableC0602a implements Callable {
        public final /* synthetic */ tl6 a;

        public CallableC0602a(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            int i;
            Cursor b = ea1.b(a.this.a, this.a, false, null);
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

    /* loaded from: classes5.dex */
    public class b implements Callable {
        public final /* synthetic */ tl6 a;

        public b(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            int i;
            Cursor b = ea1.b(a.this.a, this.a, false, null);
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

    /* loaded from: classes5.dex */
    public class c extends b42 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `junk_info` (`junk_id`,`junk_name`,`junk_size`,`package_name`,`path`,`is_check`,`is_child`,`is_visible`,`junk_type`,`files_count`,`last_modified`,`parent_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, JunkInfo junkInfo) {
            if (junkInfo.getJunkId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, junkInfo.getJunkId().longValue());
            }
            if (junkInfo.getJunkName() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, junkInfo.getJunkName());
            }
            mt7Var.c0(3, junkInfo.getJunkSize());
            if (junkInfo.getPackageName() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, junkInfo.getPackageName());
            }
            if (junkInfo.getPath() == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.X(5, junkInfo.getPath());
            }
            mt7Var.c0(6, junkInfo.isCheck() ? 1L : 0L);
            mt7Var.c0(7, junkInfo.isChild() ? 1L : 0L);
            mt7Var.c0(8, junkInfo.isVisible() ? 1L : 0L);
            String a = a.this.c.a(junkInfo.getJunkType());
            if (a == null) {
                mt7Var.k0(9);
            } else {
                mt7Var.X(9, a);
            }
            mt7Var.c0(10, junkInfo.getFilesCount());
            mt7Var.c0(11, junkInfo.getLastModified());
            if (junkInfo.getParentId() == null) {
                mt7Var.k0(12);
            } else {
                mt7Var.c0(12, junkInfo.getParentId().longValue());
            }
        }
    }

    /* loaded from: classes5.dex */
    public class d extends a42 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `junk_info` WHERE `junk_id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, JunkInfo junkInfo) {
            if (junkInfo.getJunkId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, junkInfo.getJunkId().longValue());
            }
        }
    }

    /* loaded from: classes5.dex */
    public class e extends a42 {
        public e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE OR ABORT `junk_info` SET `junk_id` = ?,`junk_name` = ?,`junk_size` = ?,`package_name` = ?,`path` = ?,`is_check` = ?,`is_child` = ?,`is_visible` = ?,`junk_type` = ?,`files_count` = ?,`last_modified` = ?,`parent_id` = ? WHERE `junk_id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, JunkInfo junkInfo) {
            if (junkInfo.getJunkId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, junkInfo.getJunkId().longValue());
            }
            if (junkInfo.getJunkName() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, junkInfo.getJunkName());
            }
            mt7Var.c0(3, junkInfo.getJunkSize());
            if (junkInfo.getPackageName() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, junkInfo.getPackageName());
            }
            if (junkInfo.getPath() == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.X(5, junkInfo.getPath());
            }
            mt7Var.c0(6, junkInfo.isCheck() ? 1L : 0L);
            mt7Var.c0(7, junkInfo.isChild() ? 1L : 0L);
            mt7Var.c0(8, junkInfo.isVisible() ? 1L : 0L);
            String a = a.this.c.a(junkInfo.getJunkType());
            if (a == null) {
                mt7Var.k0(9);
            } else {
                mt7Var.X(9, a);
            }
            mt7Var.c0(10, junkInfo.getFilesCount());
            mt7Var.c0(11, junkInfo.getLastModified());
            if (junkInfo.getParentId() == null) {
                mt7Var.k0(12);
            } else {
                mt7Var.c0(12, junkInfo.getParentId().longValue());
            }
            if (junkInfo.getJunkId() == null) {
                mt7Var.k0(13);
            } else {
                mt7Var.c0(13, junkInfo.getJunkId().longValue());
            }
        }
    }

    /* loaded from: classes5.dex */
    public class f extends n87 {
        public f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "delete from JUNK_INFO where path=?";
        }
    }

    /* loaded from: classes5.dex */
    public class g extends n87 {
        public g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM junk_info WHERE junk_type != 'large_file'";
        }
    }

    /* loaded from: classes5.dex */
    public class h extends n87 {
        public h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM junk_info WHERE junk_type == 'large_file'";
        }
    }

    /* loaded from: classes5.dex */
    public class i implements Callable {
        public final /* synthetic */ List a;

        public i(List list) {
            this.a = list;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            a.this.a.beginTransaction();
            try {
                a.this.b.h(this.a);
                a.this.a.setTransactionSuccessful();
                a.this.a.endTransaction();
                return null;
            } catch (Throwable th) {
                a.this.a.endTransaction();
                throw th;
            }
        }
    }

    /* loaded from: classes5.dex */
    public class j implements Callable {
        public final /* synthetic */ JunkInfo a;

        public j(JunkInfo junkInfo) {
            this.a = junkInfo;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            a.this.a.beginTransaction();
            try {
                a.this.b.i(this.a);
                a.this.a.setTransactionSuccessful();
                a.this.a.endTransaction();
                return null;
            } catch (Throwable th) {
                a.this.a.endTransaction();
                throw th;
            }
        }
    }

    /* loaded from: classes5.dex */
    public class k implements Callable {
        public final /* synthetic */ tl6 a;

        public k(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            int i;
            Long valueOf;
            String string;
            String string2;
            String string3;
            boolean z;
            boolean z2;
            String string4;
            Long valueOf2;
            Cursor b = ea1.b(a.this.a, this.a, false, null);
            try {
                int e = y81.e(b, "junk_id");
                int e2 = y81.e(b, "junk_name");
                int e3 = y81.e(b, "junk_size");
                int e4 = y81.e(b, CampaignEx.JSON_KEY_PACKAGE_NAME);
                int e5 = y81.e(b, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int e6 = y81.e(b, "is_check");
                int e7 = y81.e(b, "is_child");
                int e8 = y81.e(b, "is_visible");
                int e9 = y81.e(b, "junk_type");
                int e10 = y81.e(b, "files_count");
                int e11 = y81.e(b, "last_modified");
                int e12 = y81.e(b, "parent_id");
                ArrayList arrayList = new ArrayList(b.getCount());
                while (b.moveToNext()) {
                    JunkInfo junkInfo = new JunkInfo();
                    if (b.isNull(e)) {
                        i = e;
                        valueOf = null;
                    } else {
                        i = e;
                        valueOf = Long.valueOf(b.getLong(e));
                    }
                    junkInfo.setJunkId(valueOf);
                    if (b.isNull(e2)) {
                        string = null;
                    } else {
                        string = b.getString(e2);
                    }
                    junkInfo.setJunkName(string);
                    int i2 = e11;
                    int i3 = e12;
                    junkInfo.setJunkSize(b.getLong(e3));
                    if (b.isNull(e4)) {
                        string2 = null;
                    } else {
                        string2 = b.getString(e4);
                    }
                    junkInfo.setPackageName(string2);
                    if (b.isNull(e5)) {
                        string3 = null;
                    } else {
                        string3 = b.getString(e5);
                    }
                    junkInfo.setPath(string3);
                    boolean z3 = true;
                    if (b.getInt(e6) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    junkInfo.setCheck(z);
                    if (b.getInt(e7) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    junkInfo.setChild(z2);
                    if (b.getInt(e8) == 0) {
                        z3 = false;
                    }
                    junkInfo.setVisible(z3);
                    if (b.isNull(e9)) {
                        string4 = null;
                    } else {
                        string4 = b.getString(e9);
                    }
                    junkInfo.setJunkType(a.this.c.b(string4));
                    junkInfo.setFilesCount(b.getInt(e10));
                    junkInfo.setLastModified(b.getLong(i2));
                    if (b.isNull(i3)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(b.getLong(i3));
                    }
                    junkInfo.setParentId(valueOf2);
                    arrayList.add(junkInfo);
                    e12 = i3;
                    e11 = i2;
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

    public a(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new c(roomDatabase);
        this.d = new d(roomDatabase);
        this.e = new e(roomDatabase);
        this.f = new f(roomDatabase);
        this.g = new g(roomDatabase);
        this.h = new h(roomDatabase);
    }

    public static List e() {
        return Collections.emptyList();
    }

    public final void a(gc4 gc4Var) {
        ArrayList arrayList;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        boolean z3;
        String string4;
        Long valueOf2;
        int i2;
        if (gc4Var.j()) {
            return;
        }
        if (gc4Var.o() > 999) {
            gc4 gc4Var2 = new gc4(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int o2 = gc4Var.o();
            int i3 = 0;
            loop0: while (true) {
                i2 = 0;
                while (i3 < o2) {
                    gc4Var2.l(gc4Var.k(i3), (ArrayList) gc4Var.p(i3));
                    i3++;
                    i2++;
                    if (i2 == 999) {
                        break;
                    }
                }
                a(gc4Var2);
                gc4Var2 = new gc4(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i2 > 0) {
                a(gc4Var2);
                return;
            }
            return;
        }
        StringBuilder b2 = nq7.b();
        b2.append("SELECT `junk_id`,`junk_name`,`junk_size`,`package_name`,`path`,`is_check`,`is_child`,`is_visible`,`junk_type`,`files_count`,`last_modified`,`parent_id` FROM `junk_info` WHERE `parent_id` IN (");
        int o3 = gc4Var.o();
        nq7.a(b2, o3);
        b2.append(")");
        tl6 c2 = tl6.c(b2.toString(), o3);
        int i4 = 1;
        for (int i5 = 0; i5 < gc4Var.o(); i5++) {
            c2.c0(i4, gc4Var.k(i5));
            i4++;
        }
        Cursor b3 = ea1.b(this.a, c2, false, null);
        try {
            int d2 = y81.d(b3, "parent_id");
            if (d2 == -1) {
                return;
            }
            while (b3.moveToNext()) {
                if (!b3.isNull(d2) && (arrayList = (ArrayList) gc4Var.g(b3.getLong(d2))) != null) {
                    JunkInfo junkInfo = new JunkInfo();
                    if (b3.isNull(0)) {
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(b3.getLong(0));
                    }
                    junkInfo.setJunkId(valueOf);
                    if (b3.isNull(1)) {
                        string = null;
                    } else {
                        string = b3.getString(1);
                    }
                    junkInfo.setJunkName(string);
                    junkInfo.setJunkSize(b3.getLong(2));
                    if (b3.isNull(3)) {
                        string2 = null;
                    } else {
                        string2 = b3.getString(3);
                    }
                    junkInfo.setPackageName(string2);
                    if (b3.isNull(4)) {
                        string3 = null;
                    } else {
                        string3 = b3.getString(4);
                    }
                    junkInfo.setPath(string3);
                    if (b3.getInt(5) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    junkInfo.setCheck(z);
                    if (b3.getInt(6) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    junkInfo.setChild(z2);
                    if (b3.getInt(7) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    junkInfo.setVisible(z3);
                    if (b3.isNull(8)) {
                        string4 = null;
                    } else {
                        string4 = b3.getString(8);
                    }
                    junkInfo.setJunkType(this.c.b(string4));
                    junkInfo.setFilesCount(b3.getInt(9));
                    junkInfo.setLastModified(b3.getLong(10));
                    if (b3.isNull(11)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(b3.getLong(11));
                    }
                    junkInfo.setParentId(valueOf2);
                    arrayList.add(junkInfo);
                }
            }
        } finally {
            b3.close();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void delete(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a = this.f.a();
        if (str == null) {
            a.k0(1);
        } else {
            a.X(1, str);
        }
        this.a.beginTransaction();
        try {
            a.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.f(a);
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void deleteAllJunkInfo() {
        this.a.assertNotSuspendingTransaction();
        mt7 a = this.g.a();
        this.a.beginTransaction();
        try {
            a.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.g.f(a);
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void deleteAllLargeJunkInfo() {
        this.a.assertNotSuspendingTransaction();
        mt7 a = this.h.a();
        this.a.beginTransaction();
        try {
            a.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.h.f(a);
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void deleteByPathList(List list) {
        this.a.assertNotSuspendingTransaction();
        StringBuilder b2 = nq7.b();
        b2.append("delete from JUNK_INFO where path IN (");
        nq7.a(b2, list.size());
        b2.append(")");
        mt7 compileStatement = this.a.compileStatement(b2.toString());
        Iterator it2 = list.iterator();
        int i2 = 1;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str == null) {
                compileStatement.k0(i2);
            } else {
                compileStatement.X(i2, str);
            }
            i2++;
        }
        this.a.beginTransaction();
        try {
            compileStatement.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void deleteJunkInfoList(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.i(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public oo2 getAlAsync() {
        return androidx.room.i.a(this.a, false, new String[]{"JUNK_INFO"}, new k(tl6.c("SELECT * FROM JUNK_INFO", 0)));
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAll() {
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
        int i2;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        String string4;
        Long valueOf2;
        a aVar = this;
        tl6 c2 = tl6.c("SELECT * FROM JUNK_INFO", 0);
        aVar.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(aVar.a, c2, false, null);
        try {
            e2 = y81.e(b2, "junk_id");
            e3 = y81.e(b2, "junk_name");
            e4 = y81.e(b2, "junk_size");
            e5 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            e6 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            e7 = y81.e(b2, "is_check");
            e8 = y81.e(b2, "is_child");
            e9 = y81.e(b2, "is_visible");
            e10 = y81.e(b2, "junk_type");
            e11 = y81.e(b2, "files_count");
            e12 = y81.e(b2, "last_modified");
            e13 = y81.e(b2, "parent_id");
            tl6Var = c2;
        } catch (Throwable th) {
            th = th;
            tl6Var = c2;
        }
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkInfo junkInfo = new JunkInfo();
                if (b2.isNull(e2)) {
                    i2 = e2;
                    valueOf = null;
                } else {
                    i2 = e2;
                    valueOf = Long.valueOf(b2.getLong(e2));
                }
                junkInfo.setJunkId(valueOf);
                if (b2.isNull(e3)) {
                    string = null;
                } else {
                    string = b2.getString(e3);
                }
                junkInfo.setJunkName(string);
                int i3 = e11;
                int i4 = e12;
                junkInfo.setJunkSize(b2.getLong(e4));
                if (b2.isNull(e5)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e5);
                }
                junkInfo.setPackageName(string2);
                if (b2.isNull(e6)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e6);
                }
                junkInfo.setPath(string3);
                boolean z3 = true;
                if (b2.getInt(e7) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                junkInfo.setCheck(z);
                if (b2.getInt(e8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                junkInfo.setChild(z2);
                if (b2.getInt(e9) == 0) {
                    z3 = false;
                }
                junkInfo.setVisible(z3);
                if (b2.isNull(e10)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e10);
                }
                junkInfo.setJunkType(aVar.c.b(string4));
                junkInfo.setFilesCount(b2.getInt(i3));
                junkInfo.setLastModified(b2.getLong(i4));
                if (b2.isNull(e13)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e13));
                }
                junkInfo.setParentId(valueOf2);
                arrayList.add(junkInfo);
                aVar = this;
                e2 = i2;
                e12 = i4;
                e11 = i3;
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

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllApkInfo() {
        tl6 tl6Var;
        int i2;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        String string4;
        Long valueOf2;
        tl6 c2 = tl6.c("SELECT * FROM JUNK_INFO WHERE junk_type = 'apk_files'", 0);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor b2 = ea1.b(this.a, c2, false, null);
            try {
                int e2 = y81.e(b2, "junk_id");
                int e3 = y81.e(b2, "junk_name");
                int e4 = y81.e(b2, "junk_size");
                int e5 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
                int e6 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int e7 = y81.e(b2, "is_check");
                int e8 = y81.e(b2, "is_child");
                int e9 = y81.e(b2, "is_visible");
                int e10 = y81.e(b2, "junk_type");
                int e11 = y81.e(b2, "files_count");
                int e12 = y81.e(b2, "last_modified");
                int e13 = y81.e(b2, "parent_id");
                tl6Var = c2;
                try {
                    ArrayList arrayList = new ArrayList(b2.getCount());
                    while (b2.moveToNext()) {
                        JunkInfo junkInfo = new JunkInfo();
                        if (b2.isNull(e2)) {
                            i2 = e2;
                            valueOf = null;
                        } else {
                            i2 = e2;
                            valueOf = Long.valueOf(b2.getLong(e2));
                        }
                        junkInfo.setJunkId(valueOf);
                        if (b2.isNull(e3)) {
                            string = null;
                        } else {
                            string = b2.getString(e3);
                        }
                        junkInfo.setJunkName(string);
                        int i3 = e11;
                        int i4 = e12;
                        junkInfo.setJunkSize(b2.getLong(e4));
                        if (b2.isNull(e5)) {
                            string2 = null;
                        } else {
                            string2 = b2.getString(e5);
                        }
                        junkInfo.setPackageName(string2);
                        if (b2.isNull(e6)) {
                            string3 = null;
                        } else {
                            string3 = b2.getString(e6);
                        }
                        junkInfo.setPath(string3);
                        boolean z3 = true;
                        if (b2.getInt(e7) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        junkInfo.setCheck(z);
                        if (b2.getInt(e8) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        junkInfo.setChild(z2);
                        if (b2.getInt(e9) == 0) {
                            z3 = false;
                        }
                        junkInfo.setVisible(z3);
                        if (b2.isNull(e10)) {
                            string4 = null;
                        } else {
                            string4 = b2.getString(e10);
                        }
                        junkInfo.setJunkType(this.c.b(string4));
                        junkInfo.setFilesCount(b2.getInt(i3));
                        int i5 = e3;
                        int i6 = e4;
                        junkInfo.setLastModified(b2.getLong(i4));
                        if (b2.isNull(e13)) {
                            valueOf2 = null;
                        } else {
                            valueOf2 = Long.valueOf(b2.getLong(e13));
                        }
                        junkInfo.setParentId(valueOf2);
                        arrayList.add(junkInfo);
                        e3 = i5;
                        e4 = i6;
                        e12 = i4;
                        e11 = i3;
                        e2 = i2;
                    }
                    this.a.setTransactionSuccessful();
                    b2.close();
                    tl6Var.release();
                    return arrayList;
                } catch (Throwable th) {
                    th = th;
                    b2.close();
                    tl6Var.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                tl6Var = c2;
            }
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllApkPath() {
        String string;
        tl6 c2 = tl6.c("SELECT path FROM JUNK_INFO WHERE junk_type = 'apk_files'", 0);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor b2 = ea1.b(this.a, c2, false, null);
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(0)) {
                    string = null;
                } else {
                    string = b2.getString(0);
                }
                arrayList.add(string);
            }
            this.a.setTransactionSuccessful();
            b2.close();
            c2.release();
            return arrayList;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllJunkInfo() {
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
        int i2;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        String string4;
        Long valueOf2;
        a aVar = this;
        tl6 c2 = tl6.c("SELECT * FROM JUNK_INFO WHERE junk_type != 'large_file'", 0);
        aVar.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(aVar.a, c2, false, null);
        try {
            e2 = y81.e(b2, "junk_id");
            e3 = y81.e(b2, "junk_name");
            e4 = y81.e(b2, "junk_size");
            e5 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            e6 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            e7 = y81.e(b2, "is_check");
            e8 = y81.e(b2, "is_child");
            e9 = y81.e(b2, "is_visible");
            e10 = y81.e(b2, "junk_type");
            e11 = y81.e(b2, "files_count");
            e12 = y81.e(b2, "last_modified");
            e13 = y81.e(b2, "parent_id");
            tl6Var = c2;
        } catch (Throwable th) {
            th = th;
            tl6Var = c2;
        }
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkInfo junkInfo = new JunkInfo();
                if (b2.isNull(e2)) {
                    i2 = e2;
                    valueOf = null;
                } else {
                    i2 = e2;
                    valueOf = Long.valueOf(b2.getLong(e2));
                }
                junkInfo.setJunkId(valueOf);
                if (b2.isNull(e3)) {
                    string = null;
                } else {
                    string = b2.getString(e3);
                }
                junkInfo.setJunkName(string);
                int i3 = e11;
                int i4 = e12;
                junkInfo.setJunkSize(b2.getLong(e4));
                if (b2.isNull(e5)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e5);
                }
                junkInfo.setPackageName(string2);
                if (b2.isNull(e6)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e6);
                }
                junkInfo.setPath(string3);
                boolean z3 = true;
                if (b2.getInt(e7) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                junkInfo.setCheck(z);
                if (b2.getInt(e8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                junkInfo.setChild(z2);
                if (b2.getInt(e9) == 0) {
                    z3 = false;
                }
                junkInfo.setVisible(z3);
                if (b2.isNull(e10)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e10);
                }
                junkInfo.setJunkType(aVar.c.b(string4));
                junkInfo.setFilesCount(b2.getInt(i3));
                junkInfo.setLastModified(b2.getLong(i4));
                if (b2.isNull(e13)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e13));
                }
                junkInfo.setParentId(valueOf2);
                arrayList.add(junkInfo);
                aVar = this;
                e2 = i2;
                e12 = i4;
                e11 = i3;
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

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllLargeJunkInfo() {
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
        int i2;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        String string4;
        Long valueOf2;
        a aVar = this;
        tl6 c2 = tl6.c("SELECT * FROM JUNK_INFO WHERE junk_type == 'large_file'", 0);
        aVar.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(aVar.a, c2, false, null);
        try {
            e2 = y81.e(b2, "junk_id");
            e3 = y81.e(b2, "junk_name");
            e4 = y81.e(b2, "junk_size");
            e5 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            e6 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            e7 = y81.e(b2, "is_check");
            e8 = y81.e(b2, "is_child");
            e9 = y81.e(b2, "is_visible");
            e10 = y81.e(b2, "junk_type");
            e11 = y81.e(b2, "files_count");
            e12 = y81.e(b2, "last_modified");
            e13 = y81.e(b2, "parent_id");
            tl6Var = c2;
        } catch (Throwable th) {
            th = th;
            tl6Var = c2;
        }
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkInfo junkInfo = new JunkInfo();
                if (b2.isNull(e2)) {
                    i2 = e2;
                    valueOf = null;
                } else {
                    i2 = e2;
                    valueOf = Long.valueOf(b2.getLong(e2));
                }
                junkInfo.setJunkId(valueOf);
                if (b2.isNull(e3)) {
                    string = null;
                } else {
                    string = b2.getString(e3);
                }
                junkInfo.setJunkName(string);
                int i3 = e11;
                int i4 = e12;
                junkInfo.setJunkSize(b2.getLong(e4));
                if (b2.isNull(e5)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e5);
                }
                junkInfo.setPackageName(string2);
                if (b2.isNull(e6)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e6);
                }
                junkInfo.setPath(string3);
                boolean z3 = true;
                if (b2.getInt(e7) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                junkInfo.setCheck(z);
                if (b2.getInt(e8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                junkInfo.setChild(z2);
                if (b2.getInt(e9) == 0) {
                    z3 = false;
                }
                junkInfo.setVisible(z3);
                if (b2.isNull(e10)) {
                    string4 = null;
                } else {
                    string4 = b2.getString(e10);
                }
                junkInfo.setJunkType(aVar.c.b(string4));
                junkInfo.setFilesCount(b2.getInt(i3));
                junkInfo.setLastModified(b2.getLong(i4));
                if (b2.isNull(e13)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e13));
                }
                junkInfo.setParentId(valueOf2);
                arrayList.add(junkInfo);
                aVar = this;
                e2 = i2;
                e12 = i4;
                e11 = i3;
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

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllPaging(int i2, int i3) {
        tl6 tl6Var;
        int i4;
        Long valueOf;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        boolean z3;
        String string4;
        Long valueOf2;
        tl6 c2 = tl6.c("SELECT * FROM JUNK_INFO LIMIT ? OFFSET ?", 2);
        c2.c0(1, i2);
        c2.c0(2, i3);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "junk_id");
            int e3 = y81.e(b2, "junk_name");
            int e4 = y81.e(b2, "junk_size");
            int e5 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            int e6 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e7 = y81.e(b2, "is_check");
            int e8 = y81.e(b2, "is_child");
            int e9 = y81.e(b2, "is_visible");
            int e10 = y81.e(b2, "junk_type");
            int e11 = y81.e(b2, "files_count");
            int e12 = y81.e(b2, "last_modified");
            int e13 = y81.e(b2, "parent_id");
            tl6Var = c2;
            try {
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    JunkInfo junkInfo = new JunkInfo();
                    if (b2.isNull(e2)) {
                        i4 = e2;
                        valueOf = null;
                    } else {
                        i4 = e2;
                        valueOf = Long.valueOf(b2.getLong(e2));
                    }
                    junkInfo.setJunkId(valueOf);
                    if (b2.isNull(e3)) {
                        string = null;
                    } else {
                        string = b2.getString(e3);
                    }
                    junkInfo.setJunkName(string);
                    int i5 = e3;
                    junkInfo.setJunkSize(b2.getLong(e4));
                    if (b2.isNull(e5)) {
                        string2 = null;
                    } else {
                        string2 = b2.getString(e5);
                    }
                    junkInfo.setPackageName(string2);
                    if (b2.isNull(e6)) {
                        string3 = null;
                    } else {
                        string3 = b2.getString(e6);
                    }
                    junkInfo.setPath(string3);
                    if (b2.getInt(e7) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    junkInfo.setCheck(z);
                    if (b2.getInt(e8) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    junkInfo.setChild(z2);
                    if (b2.getInt(e9) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    junkInfo.setVisible(z3);
                    if (b2.isNull(e10)) {
                        string4 = null;
                    } else {
                        string4 = b2.getString(e10);
                    }
                    junkInfo.setJunkType(this.c.b(string4));
                    junkInfo.setFilesCount(b2.getInt(e11));
                    junkInfo.setLastModified(b2.getLong(e12));
                    if (b2.isNull(e13)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(b2.getLong(e13));
                    }
                    junkInfo.setParentId(valueOf2);
                    arrayList.add(junkInfo);
                    e3 = i5;
                    e2 = i4;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllSizePaging(int i2, int i3) {
        String string;
        String string2;
        tl6 c2 = tl6.c("SELECT junk_size, path, junk_type, is_check FROM JUNK_INFO WHERE is_child == 1 LIMIT ? OFFSET ?", 2);
        c2.c0(1, i2);
        c2.c0(2, i3);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkSizeInfo junkSizeInfo = new JunkSizeInfo();
                junkSizeInfo.setJunkSize(b2.getLong(0));
                if (b2.isNull(1)) {
                    string = null;
                } else {
                    string = b2.getString(1);
                }
                junkSizeInfo.setPath(string);
                if (b2.isNull(2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(2);
                }
                junkSizeInfo.setJunkType(this.c.b(string2));
                arrayList.add(junkSizeInfo);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getAllTrashPath() {
        String string;
        tl6 c2 = tl6.c("SELECT path FROM JUNK_INFO WHERE junk_type = 'trash'", 0);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor b2 = ea1.b(this.a, c2, false, null);
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(0)) {
                    string = null;
                } else {
                    string = b2.getString(0);
                }
                arrayList.add(string);
            }
            this.a.setTransactionSuccessful();
            b2.close();
            c2.release();
            return arrayList;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public io2 getDataCountByTypeFlow(List list) {
        StringBuilder b2 = nq7.b();
        b2.append("SELECT COUNT(*) FROM JUNK_INFO WHERE junk_type IN (");
        int size = list.size();
        nq7.a(b2, size);
        b2.append(")");
        tl6 c2 = tl6.c(b2.toString(), size);
        Iterator it2 = list.iterator();
        int i2 = 1;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str == null) {
                c2.k0(i2);
            } else {
                c2.X(i2, str);
            }
            i2++;
        }
        return CoroutinesRoom.a(this.a, false, new String[]{"JUNK_INFO"}, new b(c2));
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d0 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:10:0x0078, B:12:0x0084, B:19:0x00a0, B:20:0x00b6, B:22:0x00bc, B:24:0x00c2, B:26:0x00c8, B:28:0x00ce, B:30:0x00d4, B:32:0x00da, B:34:0x00e0, B:36:0x00e6, B:38:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0100, B:50:0x011a, B:54:0x0135, B:58:0x0144, B:62:0x015c, B:66:0x016b, B:70:0x0177, B:74:0x0183, B:78:0x018f, B:82:0x019e, B:86:0x01c7, B:87:0x01ca, B:89:0x01d0, B:92:0x01ec, B:93:0x01f1, B:85:0x01bf, B:81:0x019a, B:65:0x0167, B:61:0x0158, B:57:0x0140, B:53:0x0129, B:94:0x0202), top: B:107:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ec A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:10:0x0078, B:12:0x0084, B:19:0x00a0, B:20:0x00b6, B:22:0x00bc, B:24:0x00c2, B:26:0x00c8, B:28:0x00ce, B:30:0x00d4, B:32:0x00da, B:34:0x00e0, B:36:0x00e6, B:38:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0100, B:50:0x011a, B:54:0x0135, B:58:0x0144, B:62:0x015c, B:66:0x016b, B:70:0x0177, B:74:0x0183, B:78:0x018f, B:82:0x019e, B:86:0x01c7, B:87:0x01ca, B:89:0x01d0, B:92:0x01ec, B:93:0x01f1, B:85:0x01bf, B:81:0x019a, B:65:0x0167, B:61:0x0158, B:57:0x0140, B:53:0x0129, B:94:0x0202), top: B:107:0x0078 }] */
    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List getJunkInfoWithChildren() {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: snap.clean.boost.fast.security.master.data.a.getJunkInfoWithChildren():java.util.List");
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getJunkSizeInfo() {
        String string;
        String string2;
        tl6 c2 = tl6.c("SELECT junk_size, path, junk_type FROM JUNK_INFO WHERE junk_type != 'large_file' AND is_child == 1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkSizeInfo junkSizeInfo = new JunkSizeInfo();
                junkSizeInfo.setJunkSize(b2.getLong(0));
                if (b2.isNull(1)) {
                    string = null;
                } else {
                    string = b2.getString(1);
                }
                junkSizeInfo.setPath(string);
                if (b2.isNull(2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(2);
                }
                junkSizeInfo.setJunkType(this.c.b(string2));
                arrayList.add(junkSizeInfo);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public List getJunkSizeInfoByType(String str) {
        String string;
        String string2;
        tl6 c2 = tl6.c("SELECT junk_size, path, junk_type FROM JUNK_INFO WHERE junk_type = ? AND is_child == 1", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                JunkSizeInfo junkSizeInfo = new JunkSizeInfo();
                junkSizeInfo.setJunkSize(b2.getLong(0));
                if (b2.isNull(1)) {
                    string = null;
                } else {
                    string = b2.getString(1);
                }
                junkSizeInfo.setPath(string);
                if (b2.isNull(2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(2);
                }
                junkSizeInfo.setJunkType(this.c.b(string2));
                arrayList.add(junkSizeInfo);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01df A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:14:0x0082, B:16:0x008e, B:23:0x00aa, B:24:0x00c0, B:26:0x00c6, B:28:0x00cc, B:30:0x00d2, B:32:0x00d8, B:34:0x00de, B:36:0x00e4, B:38:0x00ea, B:40:0x00f0, B:42:0x00f6, B:44:0x00fc, B:46:0x0102, B:48:0x010a, B:54:0x0127, B:58:0x0142, B:62:0x0151, B:66:0x0169, B:70:0x0178, B:74:0x0185, B:78:0x0191, B:81:0x019b, B:85:0x01aa, B:89:0x01d6, B:90:0x01d9, B:92:0x01df, B:95:0x01f5, B:96:0x01fa, B:88:0x01ce, B:84:0x01a6, B:69:0x0174, B:65:0x0165, B:61:0x014d, B:57:0x0136, B:97:0x0210), top: B:110:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f5 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:14:0x0082, B:16:0x008e, B:23:0x00aa, B:24:0x00c0, B:26:0x00c6, B:28:0x00cc, B:30:0x00d2, B:32:0x00d8, B:34:0x00de, B:36:0x00e4, B:38:0x00ea, B:40:0x00f0, B:42:0x00f6, B:44:0x00fc, B:46:0x0102, B:48:0x010a, B:54:0x0127, B:58:0x0142, B:62:0x0151, B:66:0x0169, B:70:0x0178, B:74:0x0185, B:78:0x0191, B:81:0x019b, B:85:0x01aa, B:89:0x01d6, B:90:0x01d9, B:92:0x01df, B:95:0x01f5, B:96:0x01fa, B:88:0x01ce, B:84:0x01a6, B:69:0x0174, B:65:0x0165, B:61:0x014d, B:57:0x0136, B:97:0x0210), top: B:110:0x0082 }] */
    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List getLargeJunkInfoByType(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: snap.clean.boost.fast.security.master.data.a.getLargeJunkInfoByType(java.lang.String):java.util.List");
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public io2 getTotalDataCountFlow() {
        return CoroutinesRoom.a(this.a, false, new String[]{"JUNK_INFO"}, new CallableC0602a(tl6.c("SELECT COUNT(*) FROM JUNK_INFO", 0)));
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public long insert(JunkInfo junkInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            long k2 = this.b.k(junkInfo);
            this.a.setTransactionSuccessful();
            return k2;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public ox0 insertAll(List list) {
        return ox0.a(new i(list));
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public ox0 insertAsync(JunkInfo junkInfo) {
        return ox0.a(new j(junkInfo));
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void updateJunkInfo(JunkInfo junkInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.e.h(junkInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.JunkInfoDao
    public void updateJunkInfoList(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.e.i(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
