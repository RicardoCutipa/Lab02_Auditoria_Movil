package com.dayuwuxian.clean.photo.dao;

import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ea1;
import o.it7;
import o.jt7;
import o.tp5;
import o.ts4;
import o.vw7;
/* loaded from: classes2.dex */
public final class SCCleanDatabase_Impl extends SCCleanDatabase {
    public volatile PhotoInfoDao c;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `photo_info`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.i0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.m0()) {
                writableDatabase.G("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public d createInvalidationTracker() {
        return new d(this, new HashMap(0), new HashMap(0), "photo_info");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(1), "9a0ad7f049ce9b752d2240ac3b9524d2", "739cfbc8c9bde660918b3866dfd0dcec")).a());
    }

    @Override // androidx.room.RoomDatabase
    public List getAutoMigrations(Map map) {
        return Arrays.asList(new ts4[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(PhotoInfoDao.class, tp5.c());
        return hashMap;
    }

    @Override // com.dayuwuxian.clean.photo.dao.SCCleanDatabase
    public PhotoInfoDao k() {
        PhotoInfoDao photoInfoDao;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new tp5(this);
                }
                photoInfoDao = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return photoInfoDao;
    }

    /* loaded from: classes2.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `photo_info` (`uri` TEXT NOT NULL, `type` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `last_modified` INTEGER NOT NULL, `group_id` INTEGER NOT NULL, `path` TEXT, `path_priority` INTEGER NOT NULL, `uuid` TEXT, `size` INTEGER NOT NULL, `md5` TEXT, `edit_state` INTEGER NOT NULL, `window_id` INTEGER NOT NULL, `attribute` INTEGER NOT NULL, `last_keep_time` INTEGER NOT NULL)");
            it7Var.G("CREATE UNIQUE INDEX IF NOT EXISTS `index_photo_info_uri_type` ON `photo_info` (`uri`, `type`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9a0ad7f049ce9b752d2240ac3b9524d2')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `photo_info`");
            if (((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) SCCleanDatabase_Impl.this).mDatabase = it7Var;
            SCCleanDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SCCleanDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(14);
            hashMap.put("uri", new vw7.a("uri", "TEXT", true, 0, null, 1));
            hashMap.put("type", new vw7.a("type", "TEXT", true, 0, null, 1));
            hashMap.put("id", new vw7.a("id", "INTEGER", true, 1, null, 1));
            hashMap.put("last_modified", new vw7.a("last_modified", "INTEGER", true, 0, null, 1));
            hashMap.put("group_id", new vw7.a("group_id", "INTEGER", true, 0, null, 1));
            hashMap.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new vw7.a(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", false, 0, null, 1));
            hashMap.put("path_priority", new vw7.a("path_priority", "INTEGER", true, 0, null, 1));
            hashMap.put("uuid", new vw7.a("uuid", "TEXT", false, 0, null, 1));
            hashMap.put(Format.Fields.SIZE, new vw7.a(Format.Fields.SIZE, "INTEGER", true, 0, null, 1));
            hashMap.put("md5", new vw7.a("md5", "TEXT", false, 0, null, 1));
            hashMap.put("edit_state", new vw7.a("edit_state", "INTEGER", true, 0, null, 1));
            hashMap.put("window_id", new vw7.a("window_id", "INTEGER", true, 0, null, 1));
            hashMap.put("attribute", new vw7.a("attribute", "INTEGER", true, 0, null, 1));
            hashMap.put("last_keep_time", new vw7.a("last_keep_time", "INTEGER", true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new vw7.d("index_photo_info_uri_type", true, Arrays.asList("uri", "type"), Arrays.asList("ASC", "ASC")));
            vw7 vw7Var = new vw7("photo_info", hashMap, hashSet, hashSet2);
            vw7 a = vw7.a(it7Var, "photo_info");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "photo_info(com.dayuwuxian.clean.bean.PhotoInfo).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
