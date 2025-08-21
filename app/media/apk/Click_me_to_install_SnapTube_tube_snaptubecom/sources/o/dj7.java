package o;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import com.dayuwuxian.clean.bean.SpecialItem;
import com.dayuwuxian.clean.bean.SpecialItemDao;
import com.dayuwuxian.clean.bean.SpecialSizeInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes2.dex */
public final class dj7 implements SpecialItemDao {
    public final RoomDatabase a;
    public final b42 b;
    public final md1 c = new md1();
    public final b42 d;
    public final a42 e;
    public final n87 f;
    public final n87 g;
    public final n87 h;

    /* loaded from: classes2.dex */
    public class a implements Callable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            mt7 a = dj7.this.g.a();
            String str = this.a;
            if (str == null) {
                a.k0(1);
            } else {
                a.X(1, str);
            }
            dj7.this.a.beginTransaction();
            try {
                a.H();
                dj7.this.a.setTransactionSuccessful();
                dj7.this.a.endTransaction();
                dj7.this.g.f(a);
                return null;
            } catch (Throwable th) {
                dj7.this.a.endTransaction();
                dj7.this.g.f(a);
                throw th;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Callable {
        public final /* synthetic */ tl6 a;

        public b(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            Long valueOf;
            String string;
            String string2;
            Long valueOf2;
            String string3;
            Cursor b = ea1.b(dj7.this.a, this.a, false, null);
            try {
                int e = y81.e(b, "id");
                int e2 = y81.e(b, Format.Fields.SIZE);
                int e3 = y81.e(b, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int e4 = y81.e(b, "type");
                int e5 = y81.e(b, AttributeType.DATE);
                int e6 = y81.e(b, CampaignEx.JSON_KEY_PACKAGE_NAME);
                ArrayList arrayList = new ArrayList(b.getCount());
                while (b.moveToNext()) {
                    SpecialItem specialItem = new SpecialItem();
                    if (b.isNull(e)) {
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(b.getLong(e));
                    }
                    specialItem.setId(valueOf);
                    specialItem.setSize(b.getLong(e2));
                    if (b.isNull(e3)) {
                        string = null;
                    } else {
                        string = b.getString(e3);
                    }
                    specialItem.setPath(string);
                    if (b.isNull(e4)) {
                        string2 = null;
                    } else {
                        string2 = b.getString(e4);
                    }
                    specialItem.setType(string2);
                    if (b.isNull(e5)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(b.getLong(e5));
                    }
                    specialItem.setDate(dj7.this.c.b(valueOf2));
                    if (b.isNull(e6)) {
                        string3 = null;
                    } else {
                        string3 = b.getString(e6);
                    }
                    specialItem.setPackageName(string3);
                    arrayList.add(specialItem);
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

    /* loaded from: classes2.dex */
    public class c implements Callable {
        public final /* synthetic */ tl6 a;

        public c(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            Long valueOf;
            String string;
            String string2;
            Long valueOf2;
            String string3;
            Cursor b = ea1.b(dj7.this.a, this.a, false, null);
            try {
                int e = y81.e(b, "id");
                int e2 = y81.e(b, Format.Fields.SIZE);
                int e3 = y81.e(b, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int e4 = y81.e(b, "type");
                int e5 = y81.e(b, AttributeType.DATE);
                int e6 = y81.e(b, CampaignEx.JSON_KEY_PACKAGE_NAME);
                ArrayList arrayList = new ArrayList(b.getCount());
                while (b.moveToNext()) {
                    SpecialItem specialItem = new SpecialItem();
                    if (b.isNull(e)) {
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(b.getLong(e));
                    }
                    specialItem.setId(valueOf);
                    specialItem.setSize(b.getLong(e2));
                    if (b.isNull(e3)) {
                        string = null;
                    } else {
                        string = b.getString(e3);
                    }
                    specialItem.setPath(string);
                    if (b.isNull(e4)) {
                        string2 = null;
                    } else {
                        string2 = b.getString(e4);
                    }
                    specialItem.setType(string2);
                    if (b.isNull(e5)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(b.getLong(e5));
                    }
                    specialItem.setDate(dj7.this.c.b(valueOf2));
                    if (b.isNull(e6)) {
                        string3 = null;
                    } else {
                        string3 = b.getString(e6);
                    }
                    specialItem.setPackageName(string3);
                    arrayList.add(specialItem);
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

    /* loaded from: classes2.dex */
    public class d implements Callable {
        public final /* synthetic */ tl6 a;

        public d(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Long call() {
            long j;
            Cursor b = ea1.b(dj7.this.a, this.a, false, null);
            try {
                if (b.moveToFirst()) {
                    j = Long.valueOf(b.getLong(0));
                } else {
                    j = 0L;
                }
                b.close();
                return j;
            } catch (Throwable th) {
                b.close();
                throw th;
            }
        }

        public void finalize() {
            this.a.release();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Callable {
        public final /* synthetic */ tl6 a;

        public e(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            int i;
            Cursor b = ea1.b(dj7.this.a, this.a, false, null);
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

    /* loaded from: classes2.dex */
    public class f extends b42 {
        public f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `special_item` (`id`,`size`,`path`,`type`,`date`,`package_name`) VALUES (?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, SpecialItem specialItem) {
            if (specialItem.getId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, specialItem.getId().longValue());
            }
            mt7Var.c0(2, specialItem.getSize());
            if (specialItem.getPath() == null) {
                mt7Var.k0(3);
            } else {
                mt7Var.X(3, specialItem.getPath());
            }
            if (specialItem.getType() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, specialItem.getType());
            }
            Long a = dj7.this.c.a(specialItem.getDate());
            if (a == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.c0(5, a.longValue());
            }
            if (specialItem.getPackageName() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, specialItem.getPackageName());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g extends b42 {
        public g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR ABORT INTO `special_item` (`id`,`size`,`path`,`type`,`date`,`package_name`) VALUES (?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, SpecialItem specialItem) {
            if (specialItem.getId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, specialItem.getId().longValue());
            }
            mt7Var.c0(2, specialItem.getSize());
            if (specialItem.getPath() == null) {
                mt7Var.k0(3);
            } else {
                mt7Var.X(3, specialItem.getPath());
            }
            if (specialItem.getType() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, specialItem.getType());
            }
            Long a = dj7.this.c.a(specialItem.getDate());
            if (a == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.c0(5, a.longValue());
            }
            if (specialItem.getPackageName() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, specialItem.getPackageName());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h extends a42 {
        public h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `special_item` WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, SpecialItem specialItem) {
            if (specialItem.getId() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.c0(1, specialItem.getId().longValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i extends n87 {
        public i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM special_item WHERE path = ?";
        }
    }

    /* loaded from: classes2.dex */
    public class j extends n87 {
        public j(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM special_item WHERE type = ?";
        }
    }

    /* loaded from: classes2.dex */
    public class k extends n87 {
        public k(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM special_item";
        }
    }

    /* loaded from: classes2.dex */
    public class l implements Callable {
        public final /* synthetic */ SpecialItem a;

        public l(SpecialItem specialItem) {
            this.a = specialItem;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            dj7.this.a.beginTransaction();
            try {
                dj7.this.d.i(this.a);
                dj7.this.a.setTransactionSuccessful();
                dj7.this.a.endTransaction();
                return null;
            } catch (Throwable th) {
                dj7.this.a.endTransaction();
                throw th;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m implements Callable {
        public final /* synthetic */ SpecialItem a;

        public m(SpecialItem specialItem) {
            this.a = specialItem;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            dj7.this.a.beginTransaction();
            try {
                dj7.this.e.h(this.a);
                dj7.this.a.setTransactionSuccessful();
                dj7.this.a.endTransaction();
                return null;
            } catch (Throwable th) {
                dj7.this.a.endTransaction();
                throw th;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class n implements Callable {
        public final /* synthetic */ String a;

        public n(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            mt7 a = dj7.this.f.a();
            String str = this.a;
            if (str == null) {
                a.k0(1);
            } else {
                a.X(1, str);
            }
            dj7.this.a.beginTransaction();
            try {
                a.H();
                dj7.this.a.setTransactionSuccessful();
                dj7.this.a.endTransaction();
                dj7.this.f.f(a);
                return null;
            } catch (Throwable th) {
                dj7.this.a.endTransaction();
                dj7.this.f.f(a);
                throw th;
            }
        }
    }

    public dj7(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new f(roomDatabase);
        this.d = new g(roomDatabase);
        this.e = new h(roomDatabase);
        this.f = new i(roomDatabase);
        this.g = new j(roomDatabase);
        this.h = new k(roomDatabase);
    }

    public static List g() {
        return Collections.emptyList();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void clearTable() {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.h.a();
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.h.f(a2);
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void delete(SpecialItem specialItem) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.e.h(specialItem);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteAsync(SpecialItem specialItem) {
        return ox0.a(new m(specialItem));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void deleteByPath(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.f.a();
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
            this.f.f(a2);
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteByPathAsync(String str) {
        return ox0.a(new n(str));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteByTypeAsync(String str) {
        return ox0.a(new a(str));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void deleteByTypeSync(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.g.a();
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
            this.g.f(a2);
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public oo2 getAllAsync() {
        return androidx.room.i.a(this.a, false, new String[]{"special_item"}, new b(tl6.c("SELECT * FROM special_item", 0)));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public long getAllDataSize() {
        long j2;
        tl6 c2 = tl6.c("SELECT SUM(size) FROM special_item", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                j2 = b2.getLong(0);
            } else {
                j2 = 0;
            }
            return j2;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public io2 getAllDataSizeFlow() {
        return CoroutinesRoom.a(this.a, false, new String[]{"special_item"}, new d(tl6.c("SELECT SUM(size) FROM special_item", 0)));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public List getAllSizePaging(int i2, int i3) {
        String string;
        tl6 c2 = tl6.c("SELECT size, path FROM special_item LIMIT ? OFFSET ?", 2);
        c2.c0(1, i2);
        c2.c0(2, i3);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                long j2 = b2.getLong(0);
                if (b2.isNull(1)) {
                    string = null;
                } else {
                    string = b2.getString(1);
                }
                arrayList.add(new SpecialSizeInfo(j2, string));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public List getByType(String str) {
        Long valueOf;
        String string;
        String string2;
        Long valueOf2;
        String string3;
        tl6 c2 = tl6.c("SELECT * FROM special_item WHERE type = ?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "id");
            int e3 = y81.e(b2, Format.Fields.SIZE);
            int e4 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e5 = y81.e(b2, "type");
            int e6 = y81.e(b2, AttributeType.DATE);
            int e7 = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                SpecialItem specialItem = new SpecialItem();
                if (b2.isNull(e2)) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(b2.getLong(e2));
                }
                specialItem.setId(valueOf);
                specialItem.setSize(b2.getLong(e3));
                if (b2.isNull(e4)) {
                    string = null;
                } else {
                    string = b2.getString(e4);
                }
                specialItem.setPath(string);
                if (b2.isNull(e5)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e5);
                }
                specialItem.setType(string2);
                if (b2.isNull(e6)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e6));
                }
                specialItem.setDate(this.c.b(valueOf2));
                if (b2.isNull(e7)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e7);
                }
                specialItem.setPackageName(string3);
                arrayList.add(specialItem);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public oo2 getByTypeAsync(String str) {
        tl6 c2 = tl6.c("SELECT * FROM special_item WHERE type = ?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        return androidx.room.i.a(this.a, false, new String[]{"special_item"}, new c(c2));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public io2 getDataCountFlow() {
        return CoroutinesRoom.a(this.a, false, new String[]{"special_item"}, new e(tl6.c("SELECT COUNT(*) FROM special_item", 0)));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 insertAsync(SpecialItem specialItem) {
        return ox0.a(new l(specialItem));
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void insertList(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
