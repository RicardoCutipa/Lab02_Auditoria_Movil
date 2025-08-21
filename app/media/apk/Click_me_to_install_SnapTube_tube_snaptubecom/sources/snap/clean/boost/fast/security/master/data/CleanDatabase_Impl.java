package snap.clean.boost.fast.security.master.data;

import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ea1;
import o.it7;
import o.jt7;
import o.ts4;
import o.vw7;
import o.yo;
/* loaded from: classes5.dex */
public final class CleanDatabase_Impl extends CleanDatabase {
    public volatile AppJunkRuleDao a;
    public volatile JunkInfoDao b;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `app_junk_rule`");
            writableDatabase.G("DELETE FROM `junk_info`");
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
        return new d(this, new HashMap(0), new HashMap(0), "app_junk_rule", "junk_info");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(3), "e0fad80de499bc3cc3d4819f6af7ad21", "2bc1e2b2f7595ff8a039e62cbc4dacbf")).a());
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
        hashMap.put(AppJunkRuleDao.class, yo.d());
        hashMap.put(JunkInfoDao.class, snap.clean.boost.fast.security.master.data.a.e());
        return hashMap;
    }

    @Override // snap.clean.boost.fast.security.master.data.CleanDatabase
    public JunkInfoDao junkInfoDao() {
        JunkInfoDao junkInfoDao;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new snap.clean.boost.fast.security.master.data.a(this);
                }
                junkInfoDao = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return junkInfoDao;
    }

    @Override // snap.clean.boost.fast.security.master.data.CleanDatabase
    public AppJunkRuleDao junkRuleDao() {
        AppJunkRuleDao appJunkRuleDao;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new yo(this);
                }
                appJunkRuleDao = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appJunkRuleDao;
    }

    /* loaded from: classes5.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `app_junk_rule` (`package_name` TEXT NOT NULL, `rank` INTEGER, `version` INTEGER, `app_name` TEXT NOT NULL, `clean_rule` TEXT NOT NULL, PRIMARY KEY(`package_name`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS `junk_info` (`junk_id` INTEGER PRIMARY KEY AUTOINCREMENT, `junk_name` TEXT, `junk_size` INTEGER NOT NULL, `package_name` TEXT, `path` TEXT, `is_check` INTEGER NOT NULL, `is_child` INTEGER NOT NULL, `is_visible` INTEGER NOT NULL, `junk_type` TEXT, `files_count` INTEGER NOT NULL, `last_modified` INTEGER NOT NULL, `parent_id` INTEGER)");
            it7Var.G("CREATE UNIQUE INDEX IF NOT EXISTS `index_junk_info_path_junk_type` ON `junk_info` (`path`, `junk_type`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e0fad80de499bc3cc3d4819f6af7ad21')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `app_junk_rule`");
            it7Var.G("DROP TABLE IF EXISTS `junk_info`");
            if (((RoomDatabase) CleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) CleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) CleanDatabase_Impl.this).mDatabase = it7Var;
            CleanDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) CleanDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) CleanDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(5);
            hashMap.put(CampaignEx.JSON_KEY_PACKAGE_NAME, new vw7.a(CampaignEx.JSON_KEY_PACKAGE_NAME, "TEXT", true, 1, null, 1));
            hashMap.put("rank", new vw7.a("rank", "INTEGER", false, 0, null, 1));
            hashMap.put("version", new vw7.a("version", "INTEGER", false, 0, null, 1));
            hashMap.put("app_name", new vw7.a("app_name", "TEXT", true, 0, null, 1));
            hashMap.put("clean_rule", new vw7.a("clean_rule", "TEXT", true, 0, null, 1));
            vw7 vw7Var = new vw7("app_junk_rule", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "app_junk_rule");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "app_junk_rule(snap.clean.boost.fast.security.master.data.AppJunkRule).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            HashMap hashMap2 = new HashMap(12);
            hashMap2.put("junk_id", new vw7.a("junk_id", "INTEGER", false, 1, null, 1));
            hashMap2.put("junk_name", new vw7.a("junk_name", "TEXT", false, 0, null, 1));
            hashMap2.put("junk_size", new vw7.a("junk_size", "INTEGER", true, 0, null, 1));
            hashMap2.put(CampaignEx.JSON_KEY_PACKAGE_NAME, new vw7.a(CampaignEx.JSON_KEY_PACKAGE_NAME, "TEXT", false, 0, null, 1));
            hashMap2.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new vw7.a(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", false, 0, null, 1));
            hashMap2.put("is_check", new vw7.a("is_check", "INTEGER", true, 0, null, 1));
            hashMap2.put("is_child", new vw7.a("is_child", "INTEGER", true, 0, null, 1));
            hashMap2.put("is_visible", new vw7.a("is_visible", "INTEGER", true, 0, null, 1));
            hashMap2.put("junk_type", new vw7.a("junk_type", "TEXT", false, 0, null, 1));
            hashMap2.put("files_count", new vw7.a("files_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("last_modified", new vw7.a("last_modified", "INTEGER", true, 0, null, 1));
            hashMap2.put("parent_id", new vw7.a("parent_id", "INTEGER", false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new vw7.d("index_junk_info_path_junk_type", true, Arrays.asList(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "junk_type"), Arrays.asList("ASC", "ASC")));
            vw7 vw7Var2 = new vw7("junk_info", hashMap2, hashSet, hashSet2);
            vw7 a2 = vw7.a(it7Var, "junk_info");
            if (!vw7Var2.equals(a2)) {
                return new g.b(false, "junk_info(snap.clean.boost.fast.security.master.data.JunkInfo).\n Expected:\n" + vw7Var2 + "\n Found:\n" + a2);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
