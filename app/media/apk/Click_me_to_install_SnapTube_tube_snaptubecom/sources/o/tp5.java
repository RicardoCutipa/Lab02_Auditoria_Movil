package o;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoDao;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class tp5 implements PhotoInfoDao {
    public final RoomDatabase a;
    public final b42 b;
    public final GarbageType.a c = new GarbageType.a();
    public final a42 d;
    public final a42 e;
    public final n87 f;

    /* loaded from: classes2.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `photo_info` (`uri`,`type`,`id`,`last_modified`,`group_id`,`path`,`path_priority`,`uuid`,`size`,`md5`,`edit_state`,`window_id`,`attribute`,`last_keep_time`) VALUES (?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, PhotoInfo photoInfo) {
            if (photoInfo.getUri() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, photoInfo.getUri());
            }
            String a = tp5.this.c.a(photoInfo.getPhotoType());
            if (a == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, a);
            }
            mt7Var.c0(3, photoInfo.getPhotoId());
            mt7Var.c0(4, photoInfo.getLastModified());
            mt7Var.c0(5, photoInfo.getGroupId());
            if (photoInfo.getPhotoPath() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, photoInfo.getPhotoPath());
            }
            mt7Var.c0(7, photoInfo.getPhotoPathPriority());
            if (photoInfo.getPhotoUUID() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, photoInfo.getPhotoUUID());
            }
            mt7Var.c0(9, photoInfo.getPhotoSize());
            if (photoInfo.getPhotoMD5() == null) {
                mt7Var.k0(10);
            } else {
                mt7Var.X(10, photoInfo.getPhotoMD5());
            }
            mt7Var.c0(11, photoInfo.getEditState());
            mt7Var.c0(12, photoInfo.getWindowID());
            mt7Var.c0(13, photoInfo.getAttributeFlags());
            mt7Var.c0(14, photoInfo.getLastKeepTime());
        }
    }

    /* loaded from: classes2.dex */
    public class b extends a42 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM `photo_info` WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, PhotoInfo photoInfo) {
            mt7Var.c0(1, photoInfo.getPhotoId());
        }
    }

    /* loaded from: classes2.dex */
    public class c extends a42 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE OR ABORT `photo_info` SET `uri` = ?,`type` = ?,`id` = ?,`last_modified` = ?,`group_id` = ?,`path` = ?,`path_priority` = ?,`uuid` = ?,`size` = ?,`md5` = ?,`edit_state` = ?,`window_id` = ?,`attribute` = ?,`last_keep_time` = ? WHERE `id` = ?";
        }

        @Override // o.a42
        /* renamed from: j */
        public void g(mt7 mt7Var, PhotoInfo photoInfo) {
            if (photoInfo.getUri() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, photoInfo.getUri());
            }
            String a = tp5.this.c.a(photoInfo.getPhotoType());
            if (a == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.X(2, a);
            }
            mt7Var.c0(3, photoInfo.getPhotoId());
            mt7Var.c0(4, photoInfo.getLastModified());
            mt7Var.c0(5, photoInfo.getGroupId());
            if (photoInfo.getPhotoPath() == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.X(6, photoInfo.getPhotoPath());
            }
            mt7Var.c0(7, photoInfo.getPhotoPathPriority());
            if (photoInfo.getPhotoUUID() == null) {
                mt7Var.k0(8);
            } else {
                mt7Var.X(8, photoInfo.getPhotoUUID());
            }
            mt7Var.c0(9, photoInfo.getPhotoSize());
            if (photoInfo.getPhotoMD5() == null) {
                mt7Var.k0(10);
            } else {
                mt7Var.X(10, photoInfo.getPhotoMD5());
            }
            mt7Var.c0(11, photoInfo.getEditState());
            mt7Var.c0(12, photoInfo.getWindowID());
            mt7Var.c0(13, photoInfo.getAttributeFlags());
            mt7Var.c0(14, photoInfo.getLastKeepTime());
            mt7Var.c0(15, photoInfo.getPhotoId());
        }
    }

    /* loaded from: classes2.dex */
    public class d extends n87 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE from PHOTO_INFO WHERE path=?";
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
            Cursor b = ea1.b(tp5.this.a, this.a, false, null);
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
    public class f implements Callable {
        public final /* synthetic */ tl6 a;

        public f(tl6 tl6Var) {
            this.a = tl6Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            int i;
            Cursor b = ea1.b(tp5.this.a, this.a, false, null);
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

    public tp5(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.d = new b(roomDatabase);
        this.e = new c(roomDatabase);
        this.f = new d(roomDatabase);
    }

    public static List c() {
        return Collections.emptyList();
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void delete(String str) {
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void deletePhotoInfoList(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.i(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public List getAllKeepPhotos() {
        tl6 tl6Var;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        String string4;
        String string5;
        tp5 tp5Var = this;
        tl6 c2 = tl6.c("SELECT * FROM PHOTO_INFO WHERE attribute & 240 == 48 OR attribute & 240 == 64 ORDER BY last_keep_time DESC", 0);
        tp5Var.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(tp5Var.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "uri");
            int e3 = y81.e(b2, "type");
            int e4 = y81.e(b2, "id");
            int e5 = y81.e(b2, "last_modified");
            int e6 = y81.e(b2, "group_id");
            int e7 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e8 = y81.e(b2, "path_priority");
            int e9 = y81.e(b2, "uuid");
            int e10 = y81.e(b2, Format.Fields.SIZE);
            int e11 = y81.e(b2, "md5");
            int e12 = y81.e(b2, "edit_state");
            int e13 = y81.e(b2, "window_id");
            int e14 = y81.e(b2, "attribute");
            tl6Var = c2;
            try {
                int e15 = y81.e(b2, "last_keep_time");
                int i3 = e14;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    if (b2.isNull(e2)) {
                        string = null;
                    } else {
                        string = b2.getString(e2);
                    }
                    if (b2.isNull(e3)) {
                        i = e2;
                        i2 = e3;
                        string2 = null;
                    } else {
                        i = e2;
                        string2 = b2.getString(e3);
                        i2 = e3;
                    }
                    GarbageType b3 = tp5Var.c.b(string2);
                    if (b3 != null) {
                        PhotoInfo photoInfo = new PhotoInfo(string, b3);
                        photoInfo.setPhotoId(b2.getLong(e4));
                        photoInfo.setLastModified(b2.getLong(e5));
                        photoInfo.setGroupId(b2.getLong(e6));
                        if (b2.isNull(e7)) {
                            string3 = null;
                        } else {
                            string3 = b2.getString(e7);
                        }
                        photoInfo.setPhotoPath(string3);
                        photoInfo.setPhotoPathPriority(b2.getInt(e8));
                        if (b2.isNull(e9)) {
                            string4 = null;
                        } else {
                            string4 = b2.getString(e9);
                        }
                        photoInfo.setPhotoUUID(string4);
                        photoInfo.setPhotoSize(b2.getLong(e10));
                        if (b2.isNull(e11)) {
                            string5 = null;
                        } else {
                            string5 = b2.getString(e11);
                        }
                        photoInfo.setPhotoMD5(string5);
                        photoInfo.setEditState(b2.getInt(e12));
                        photoInfo.setWindowID(b2.getInt(e13));
                        int i4 = i3;
                        photoInfo.setAttributeFlags(b2.getInt(i4));
                        int i5 = e15;
                        photoInfo.setLastKeepTime(b2.getLong(i5));
                        arrayList.add(photoInfo);
                        i3 = i4;
                        e4 = e4;
                        e5 = e5;
                        e3 = i2;
                        e2 = i;
                        e15 = i5;
                        tp5Var = this;
                    } else {
                        throw new IllegalStateException("Expected non-null snap.clean.boost.fast.security.master.data.GarbageType, but it was null.");
                    }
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public int getAllPhotosInHome(String str) {
        tl6 c2 = tl6.c("SELECT COUNT(*) FROM PHOTO_INFO WHERE type=? AND (attribute & 240 == 16 OR attribute & 240 == 32)", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        int i = 0;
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public List getAllScreenShot() {
        tl6 tl6Var;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        String string4;
        String string5;
        tp5 tp5Var = this;
        tl6 c2 = tl6.c("SELECT * FROM PHOTO_INFO WHERE type == 'screenshots_junk'", 0);
        tp5Var.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(tp5Var.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "uri");
            int e3 = y81.e(b2, "type");
            int e4 = y81.e(b2, "id");
            int e5 = y81.e(b2, "last_modified");
            int e6 = y81.e(b2, "group_id");
            int e7 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e8 = y81.e(b2, "path_priority");
            int e9 = y81.e(b2, "uuid");
            int e10 = y81.e(b2, Format.Fields.SIZE);
            int e11 = y81.e(b2, "md5");
            int e12 = y81.e(b2, "edit_state");
            int e13 = y81.e(b2, "window_id");
            int e14 = y81.e(b2, "attribute");
            tl6Var = c2;
            try {
                int e15 = y81.e(b2, "last_keep_time");
                int i3 = e14;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    if (b2.isNull(e2)) {
                        string = null;
                    } else {
                        string = b2.getString(e2);
                    }
                    if (b2.isNull(e3)) {
                        i = e2;
                        i2 = e3;
                        string2 = null;
                    } else {
                        i = e2;
                        string2 = b2.getString(e3);
                        i2 = e3;
                    }
                    GarbageType b3 = tp5Var.c.b(string2);
                    if (b3 != null) {
                        PhotoInfo photoInfo = new PhotoInfo(string, b3);
                        photoInfo.setPhotoId(b2.getLong(e4));
                        photoInfo.setLastModified(b2.getLong(e5));
                        photoInfo.setGroupId(b2.getLong(e6));
                        if (b2.isNull(e7)) {
                            string3 = null;
                        } else {
                            string3 = b2.getString(e7);
                        }
                        photoInfo.setPhotoPath(string3);
                        photoInfo.setPhotoPathPriority(b2.getInt(e8));
                        if (b2.isNull(e9)) {
                            string4 = null;
                        } else {
                            string4 = b2.getString(e9);
                        }
                        photoInfo.setPhotoUUID(string4);
                        photoInfo.setPhotoSize(b2.getLong(e10));
                        if (b2.isNull(e11)) {
                            string5 = null;
                        } else {
                            string5 = b2.getString(e11);
                        }
                        photoInfo.setPhotoMD5(string5);
                        photoInfo.setEditState(b2.getInt(e12));
                        photoInfo.setWindowID(b2.getInt(e13));
                        int i4 = i3;
                        photoInfo.setAttributeFlags(b2.getInt(i4));
                        int i5 = e15;
                        photoInfo.setLastKeepTime(b2.getLong(i5));
                        arrayList.add(photoInfo);
                        i3 = i4;
                        e4 = e4;
                        e5 = e5;
                        e3 = i2;
                        e2 = i;
                        e15 = i5;
                        tp5Var = this;
                    } else {
                        throw new IllegalStateException("Expected non-null snap.clean.boost.fast.security.master.data.GarbageType, but it was null.");
                    }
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public List getAllSizePaging(int i, int i2) {
        String string;
        String string2;
        String string3;
        tl6 c2 = tl6.c("SELECT path, attribute, type, size, uuid FROM PHOTO_INFO LIMIT ? OFFSET ?", 2);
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
                if (b2.isNull(2)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(2);
                }
                GarbageType b3 = this.c.b(string2);
                if (b3 != null) {
                    PhotoSizeInfo photoSizeInfo = new PhotoSizeInfo(string, b3);
                    photoSizeInfo.setAttributeFlags(b2.getInt(1));
                    photoSizeInfo.setPhotoSize(b2.getLong(3));
                    if (b2.isNull(4)) {
                        string3 = null;
                    } else {
                        string3 = b2.getString(4);
                    }
                    photoSizeInfo.setPhotoUUID(string3);
                    arrayList.add(photoSizeInfo);
                } else {
                    throw new IllegalStateException("Expected non-null snap.clean.boost.fast.security.master.data.GarbageType, but it was null.");
                }
            }
            b2.close();
            c2.release();
            return arrayList;
        } catch (Throwable th) {
            b2.close();
            c2.release();
            throw th;
        }
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public List getAllWithoutScreenShot() {
        tl6 tl6Var;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        String string4;
        String string5;
        tp5 tp5Var = this;
        tl6 c2 = tl6.c("SELECT * FROM PHOTO_INFO WHERE type != 'screenshots_junk'", 0);
        tp5Var.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(tp5Var.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "uri");
            int e3 = y81.e(b2, "type");
            int e4 = y81.e(b2, "id");
            int e5 = y81.e(b2, "last_modified");
            int e6 = y81.e(b2, "group_id");
            int e7 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e8 = y81.e(b2, "path_priority");
            int e9 = y81.e(b2, "uuid");
            int e10 = y81.e(b2, Format.Fields.SIZE);
            int e11 = y81.e(b2, "md5");
            int e12 = y81.e(b2, "edit_state");
            int e13 = y81.e(b2, "window_id");
            int e14 = y81.e(b2, "attribute");
            tl6Var = c2;
            try {
                int e15 = y81.e(b2, "last_keep_time");
                int i3 = e14;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    if (b2.isNull(e2)) {
                        string = null;
                    } else {
                        string = b2.getString(e2);
                    }
                    if (b2.isNull(e3)) {
                        i = e2;
                        i2 = e3;
                        string2 = null;
                    } else {
                        i = e2;
                        string2 = b2.getString(e3);
                        i2 = e3;
                    }
                    GarbageType b3 = tp5Var.c.b(string2);
                    if (b3 != null) {
                        PhotoInfo photoInfo = new PhotoInfo(string, b3);
                        photoInfo.setPhotoId(b2.getLong(e4));
                        photoInfo.setLastModified(b2.getLong(e5));
                        photoInfo.setGroupId(b2.getLong(e6));
                        if (b2.isNull(e7)) {
                            string3 = null;
                        } else {
                            string3 = b2.getString(e7);
                        }
                        photoInfo.setPhotoPath(string3);
                        photoInfo.setPhotoPathPriority(b2.getInt(e8));
                        if (b2.isNull(e9)) {
                            string4 = null;
                        } else {
                            string4 = b2.getString(e9);
                        }
                        photoInfo.setPhotoUUID(string4);
                        photoInfo.setPhotoSize(b2.getLong(e10));
                        if (b2.isNull(e11)) {
                            string5 = null;
                        } else {
                            string5 = b2.getString(e11);
                        }
                        photoInfo.setPhotoMD5(string5);
                        photoInfo.setEditState(b2.getInt(e12));
                        photoInfo.setWindowID(b2.getInt(e13));
                        int i4 = i3;
                        photoInfo.setAttributeFlags(b2.getInt(i4));
                        int i5 = e15;
                        photoInfo.setLastKeepTime(b2.getLong(i5));
                        arrayList.add(photoInfo);
                        i3 = i4;
                        e4 = e4;
                        e5 = e5;
                        e3 = i2;
                        e2 = i;
                        e15 = i5;
                        tp5Var = this;
                    } else {
                        throw new IllegalStateException("Expected non-null snap.clean.boost.fast.security.master.data.GarbageType, but it was null.");
                    }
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public int getCount() {
        int i = 0;
        tl6 c2 = tl6.c("SELECT COUNT(id) FROM PHOTO_INFO", 0);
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public int getCountByType(String str) {
        tl6 c2 = tl6.c("SELECT COUNT(id) FROM PHOTO_INFO WHERE type=?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        int i = 0;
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public io2 getCountByTypeFlow(String str) {
        tl6 c2 = tl6.c("SELECT COUNT(id) FROM PHOTO_INFO WHERE type=?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        return CoroutinesRoom.a(this.a, false, new String[]{"PHOTO_INFO"}, new e(c2));
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public io2 getDataCountFlow() {
        return CoroutinesRoom.a(this.a, false, new String[]{"PHOTO_INFO"}, new f(tl6.c("SELECT COUNT(*) FROM PHOTO_INFO", 0)));
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public List getPagedPhotoInfos(String str, int i, int i2) {
        tl6 tl6Var;
        String string;
        int i3;
        String string2;
        int i4;
        String string3;
        String string4;
        String string5;
        tp5 tp5Var = this;
        tl6 c2 = tl6.c("SELECT * FROM PHOTO_INFO WHERE type=? ORDER BY group_id DESC, last_modified DESC, uuid DESC LIMIT ? OFFSET ?", 3);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        c2.c0(2, i);
        c2.c0(3, i2);
        tp5Var.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(tp5Var.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "uri");
            int e3 = y81.e(b2, "type");
            int e4 = y81.e(b2, "id");
            int e5 = y81.e(b2, "last_modified");
            int e6 = y81.e(b2, "group_id");
            int e7 = y81.e(b2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int e8 = y81.e(b2, "path_priority");
            int e9 = y81.e(b2, "uuid");
            int e10 = y81.e(b2, Format.Fields.SIZE);
            int e11 = y81.e(b2, "md5");
            int e12 = y81.e(b2, "edit_state");
            int e13 = y81.e(b2, "window_id");
            int e14 = y81.e(b2, "attribute");
            tl6Var = c2;
            try {
                int e15 = y81.e(b2, "last_keep_time");
                int i5 = e14;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    if (b2.isNull(e2)) {
                        string = null;
                    } else {
                        string = b2.getString(e2);
                    }
                    if (b2.isNull(e3)) {
                        i3 = e2;
                        i4 = e3;
                        string2 = null;
                    } else {
                        i3 = e2;
                        string2 = b2.getString(e3);
                        i4 = e3;
                    }
                    GarbageType b3 = tp5Var.c.b(string2);
                    if (b3 != null) {
                        PhotoInfo photoInfo = new PhotoInfo(string, b3);
                        photoInfo.setPhotoId(b2.getLong(e4));
                        photoInfo.setLastModified(b2.getLong(e5));
                        photoInfo.setGroupId(b2.getLong(e6));
                        if (b2.isNull(e7)) {
                            string3 = null;
                        } else {
                            string3 = b2.getString(e7);
                        }
                        photoInfo.setPhotoPath(string3);
                        photoInfo.setPhotoPathPriority(b2.getInt(e8));
                        if (b2.isNull(e9)) {
                            string4 = null;
                        } else {
                            string4 = b2.getString(e9);
                        }
                        photoInfo.setPhotoUUID(string4);
                        photoInfo.setPhotoSize(b2.getLong(e10));
                        if (b2.isNull(e11)) {
                            string5 = null;
                        } else {
                            string5 = b2.getString(e11);
                        }
                        photoInfo.setPhotoMD5(string5);
                        photoInfo.setEditState(b2.getInt(e12));
                        photoInfo.setWindowID(b2.getInt(e13));
                        int i6 = i5;
                        photoInfo.setAttributeFlags(b2.getInt(i6));
                        int i7 = e15;
                        photoInfo.setLastKeepTime(b2.getLong(i7));
                        arrayList.add(photoInfo);
                        e4 = e4;
                        e5 = e5;
                        i5 = i6;
                        e15 = i7;
                        e3 = i4;
                        e2 = i3;
                        tp5Var = this;
                    } else {
                        throw new IllegalStateException("Expected non-null snap.clean.boost.fast.security.master.data.GarbageType, but it was null.");
                    }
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

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void insert(PhotoInfo photoInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(photoInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void insertAll(List list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void updatePhotoInfo(PhotoInfo photoInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.e.h(photoInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.dayuwuxian.clean.photo.dao.PhotoInfoDao
    public void updatePhotoInfoList(List list) {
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
