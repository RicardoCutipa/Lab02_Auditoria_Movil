package com.snaptube.premium.reyclerbin.db;

import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ea1;
import o.fk1;
import o.gk1;
import o.it7;
import o.jt7;
import o.m33;
import o.mk4;
import o.n33;
import o.nk4;
import o.ts4;
import o.vw7;
import o.wt7;
import o.xt7;
/* loaded from: classes4.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile fk1 h;
    public volatile mk4 i;
    public volatile m33 j;
    public volatile wt7 k;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `delete_record`");
            writableDatabase.G("DELETE FROM `media_bak`");
            writableDatabase.G("DELETE FROM `history`");
            writableDatabase.G("DELETE FROM `user_sync`");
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
        return new d(this, new HashMap(0), new HashMap(0), "delete_record", "media_bak", "history", "user_sync");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(6), "4748b78ff6ede1ab1d61b5f63eeadba3", "347f5bf0e523b96fb47c36e9e344a13b")).a());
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
        hashMap.put(fk1.class, gk1.h());
        hashMap.put(mk4.class, nk4.g());
        hashMap.put(m33.class, n33.j());
        hashMap.put(wt7.class, xt7.a());
        return hashMap;
    }

    @Override // com.snaptube.premium.reyclerbin.db.AppDatabase
    public fk1 p() {
        fk1 fk1Var;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            try {
                if (this.h == null) {
                    this.h = new gk1(this);
                }
                fk1Var = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fk1Var;
    }

    @Override // com.snaptube.premium.reyclerbin.db.AppDatabase
    public m33 q() {
        m33 m33Var;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            try {
                if (this.j == null) {
                    this.j = new n33(this);
                }
                m33Var = this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m33Var;
    }

    @Override // com.snaptube.premium.reyclerbin.db.AppDatabase
    public mk4 r() {
        mk4 mk4Var;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            try {
                if (this.i == null) {
                    this.i = new nk4(this);
                }
                mk4Var = this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mk4Var;
    }

    @Override // com.snaptube.premium.reyclerbin.db.AppDatabase
    public wt7 s() {
        wt7 wt7Var;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new xt7(this);
                }
                wt7Var = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wt7Var;
    }

    /* loaded from: classes4.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `delete_record` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deleteTime` INTEGER NOT NULL, `downloadUrl` TEXT NOT NULL, `title` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `cover` TEXT, `deletePath` TEXT, `format` TEXT NOT NULL, `mediaType` INTEGER NOT NULL, `delete_source` INTEGER NOT NULL DEFAULT 0, `plugin_message` TEXT, `isVideo` INTEGER NOT NULL, `isAudio` INTEGER NOT NULL, `isImage` INTEGER NOT NULL)");
            it7Var.G("CREATE TABLE IF NOT EXISTS `media_bak` (`path` TEXT NOT NULL, `formatTag` TEXT, `duration` INTEGER NOT NULL, `title` TEXT, `fileSize` INTEGER NOT NULL, `source` TEXT, `mediaType` INTEGER NOT NULL, `thumbnail` TEXT, `createTime` INTEGER NOT NULL, PRIMARY KEY(`path`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS `history` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `mediaType` INTEGER NOT NULL, `downloadTime` INTEGER NOT NULL, `downloadUrl` TEXT NOT NULL, `path` TEXT NOT NULL, `referrer` TEXT, `format` TEXT, `cover` TEXT, `extra` TEXT, `is_lock` INTEGER NOT NULL, `plugin_message` TEXT, `duration` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS `user_sync` (`history_id` TEXT NOT NULL, `user_id` TEXT NOT NULL, `sync_time` INTEGER NOT NULL, PRIMARY KEY(`history_id`, `user_id`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4748b78ff6ede1ab1d61b5f63eeadba3')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `delete_record`");
            it7Var.G("DROP TABLE IF EXISTS `media_bak`");
            it7Var.G("DROP TABLE IF EXISTS `history`");
            it7Var.G("DROP TABLE IF EXISTS `user_sync`");
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) AppDatabase_Impl.this).mDatabase = it7Var;
            AppDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(15);
            hashMap.put("id", new vw7.a("id", "INTEGER", true, 1, null, 1));
            hashMap.put("deleteTime", new vw7.a("deleteTime", "INTEGER", true, 0, null, 1));
            hashMap.put(Format.Fields.DOWNLOAD_URL, new vw7.a(Format.Fields.DOWNLOAD_URL, "TEXT", true, 0, null, 1));
            hashMap.put("title", new vw7.a("title", "TEXT", true, 0, null, 1));
            hashMap.put(Format.Fields.FILE_SIZE, new vw7.a(Format.Fields.FILE_SIZE, "INTEGER", true, 0, null, 1));
            hashMap.put(IntentUtil.DURATION, new vw7.a(IntentUtil.DURATION, "INTEGER", true, 0, null, 1));
            hashMap.put("cover", new vw7.a("cover", "TEXT", false, 0, null, 1));
            hashMap.put("deletePath", new vw7.a("deletePath", "TEXT", false, 0, null, 1));
            hashMap.put(SnaptubeAdModel.KEY_FORMAT, new vw7.a(SnaptubeAdModel.KEY_FORMAT, "TEXT", true, 0, null, 1));
            hashMap.put("mediaType", new vw7.a("mediaType", "INTEGER", true, 0, null, 1));
            hashMap.put("delete_source", new vw7.a("delete_source", "INTEGER", true, 0, MBridgeConstans.ENDCARD_URL_TYPE_PL, 1));
            hashMap.put("plugin_message", new vw7.a("plugin_message", "TEXT", false, 0, null, 1));
            hashMap.put("isVideo", new vw7.a("isVideo", "INTEGER", true, 0, null, 1));
            hashMap.put("isAudio", new vw7.a("isAudio", "INTEGER", true, 0, null, 1));
            hashMap.put("isImage", new vw7.a("isImage", "INTEGER", true, 0, null, 1));
            vw7 vw7Var = new vw7("delete_record", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "delete_record");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "delete_record(com.snaptube.premium.reyclerbin.db.DeleteRecord).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            HashMap hashMap2 = new HashMap(9);
            hashMap2.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new vw7.a(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", true, 1, null, 1));
            hashMap2.put("formatTag", new vw7.a("formatTag", "TEXT", false, 0, null, 1));
            hashMap2.put(IntentUtil.DURATION, new vw7.a(IntentUtil.DURATION, "INTEGER", true, 0, null, 1));
            hashMap2.put("title", new vw7.a("title", "TEXT", false, 0, null, 1));
            hashMap2.put(Format.Fields.FILE_SIZE, new vw7.a(Format.Fields.FILE_SIZE, "INTEGER", true, 0, null, 1));
            hashMap2.put("source", new vw7.a("source", "TEXT", false, 0, null, 1));
            hashMap2.put("mediaType", new vw7.a("mediaType", "INTEGER", true, 0, null, 1));
            hashMap2.put(Format.Fields.THUMBNAIL, new vw7.a(Format.Fields.THUMBNAIL, "TEXT", false, 0, null, 1));
            hashMap2.put("createTime", new vw7.a("createTime", "INTEGER", true, 0, null, 1));
            vw7 vw7Var2 = new vw7("media_bak", hashMap2, new HashSet(0), new HashSet(0));
            vw7 a2 = vw7.a(it7Var, "media_bak");
            if (!vw7Var2.equals(a2)) {
                return new g.b(false, "media_bak(com.snaptube.premium.reyclerbin.db.MediaBak).\n Expected:\n" + vw7Var2 + "\n Found:\n" + a2);
            }
            HashMap hashMap3 = new HashMap(14);
            hashMap3.put("id", new vw7.a("id", "TEXT", true, 1, null, 1));
            hashMap3.put("title", new vw7.a("title", "TEXT", true, 0, null, 1));
            hashMap3.put(Format.Fields.FILE_SIZE, new vw7.a(Format.Fields.FILE_SIZE, "INTEGER", true, 0, null, 1));
            hashMap3.put("mediaType", new vw7.a("mediaType", "INTEGER", true, 0, null, 1));
            hashMap3.put("downloadTime", new vw7.a("downloadTime", "INTEGER", true, 0, null, 1));
            hashMap3.put(Format.Fields.DOWNLOAD_URL, new vw7.a(Format.Fields.DOWNLOAD_URL, "TEXT", true, 0, null, 1));
            hashMap3.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new vw7.a(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", true, 0, null, 1));
            hashMap3.put("referrer", new vw7.a("referrer", "TEXT", false, 0, null, 1));
            hashMap3.put(SnaptubeAdModel.KEY_FORMAT, new vw7.a(SnaptubeAdModel.KEY_FORMAT, "TEXT", false, 0, null, 1));
            hashMap3.put("cover", new vw7.a("cover", "TEXT", false, 0, null, 1));
            hashMap3.put("extra", new vw7.a("extra", "TEXT", false, 0, null, 1));
            hashMap3.put("is_lock", new vw7.a("is_lock", "INTEGER", true, 0, null, 1));
            hashMap3.put("plugin_message", new vw7.a("plugin_message", "TEXT", false, 0, null, 1));
            hashMap3.put(IntentUtil.DURATION, new vw7.a(IntentUtil.DURATION, "INTEGER", true, 0, null, 1));
            vw7 vw7Var3 = new vw7("history", hashMap3, new HashSet(0), new HashSet(0));
            vw7 a3 = vw7.a(it7Var, "history");
            if (!vw7Var3.equals(a3)) {
                return new g.b(false, "history(com.snaptube.premium.history.model.History).\n Expected:\n" + vw7Var3 + "\n Found:\n" + a3);
            }
            HashMap hashMap4 = new HashMap(3);
            hashMap4.put("history_id", new vw7.a("history_id", "TEXT", true, 1, null, 1));
            hashMap4.put("user_id", new vw7.a("user_id", "TEXT", true, 2, null, 1));
            hashMap4.put("sync_time", new vw7.a("sync_time", "INTEGER", true, 0, null, 1));
            vw7 vw7Var4 = new vw7("user_sync", hashMap4, new HashSet(0), new HashSet(0));
            vw7 a4 = vw7.a(it7Var, "user_sync");
            if (!vw7Var4.equals(a4)) {
                return new g.b(false, "user_sync(com.snaptube.premium.history.model.SyncRecord).\n Expected:\n" + vw7Var4 + "\n Found:\n" + a4);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
