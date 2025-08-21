package androidx.work.impl;

import androidx.core.app.NotificationCompat;
import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import o.ea1;
import o.g59;
import o.h59;
import o.it7;
import o.j26;
import o.j59;
import o.jt7;
import o.k26;
import o.k59;
import o.ok1;
import o.pk1;
import o.q59;
import o.r59;
import o.u59;
import o.v59;
import o.vw7;
import o.yu7;
import o.zu7;
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile q59 b;
    public volatile ok1 c;
    public volatile u59 d;
    public volatile yu7 e;
    public volatile g59 f;
    public volatile j59 g;
    public volatile j26 h;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.G("DELETE FROM `Dependency`");
            writableDatabase.G("DELETE FROM `WorkSpec`");
            writableDatabase.G("DELETE FROM `WorkTag`");
            writableDatabase.G("DELETE FROM `SystemIdInfo`");
            writableDatabase.G("DELETE FROM `WorkName`");
            writableDatabase.G("DELETE FROM `WorkProgress`");
            writableDatabase.G("DELETE FROM `Preference`");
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
        return new d(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).a());
    }

    @Override // androidx.work.impl.WorkDatabase
    public ok1 j() {
        ok1 ok1Var;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new pk1(this);
                }
                ok1Var = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ok1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public j26 n() {
        j26 j26Var;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            try {
                if (this.h == null) {
                    this.h = new k26(this);
                }
                j26Var = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j26Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public yu7 o() {
        yu7 yu7Var;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.e = new zu7(this);
                }
                yu7Var = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yu7Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public g59 p() {
        g59 g59Var;
        if (this.f != null) {
            return this.f;
        }
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = new h59(this);
                }
                g59Var = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g59Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public j59 q() {
        j59 j59Var;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = new k59(this);
                }
                j59Var = this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j59Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public q59 r() {
        q59 q59Var;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new r59(this);
                }
                q59Var = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q59Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public u59 s() {
        u59 u59Var;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            try {
                if (this.d == null) {
                    this.d = new v59(this);
                }
                u59Var = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u59Var;
    }

    /* loaded from: classes.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `Dependency`");
            it7Var.G("DROP TABLE IF EXISTS `WorkSpec`");
            it7Var.G("DROP TABLE IF EXISTS `WorkTag`");
            it7Var.G("DROP TABLE IF EXISTS `SystemIdInfo`");
            it7Var.G("DROP TABLE IF EXISTS `WorkName`");
            it7Var.G("DROP TABLE IF EXISTS `WorkProgress`");
            it7Var.G("DROP TABLE IF EXISTS `Preference`");
            if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) WorkDatabase_Impl.this).mDatabase = it7Var;
            it7Var.G("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new vw7.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap.put("prerequisite_id", new vw7.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new vw7.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new vw7.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            vw7 vw7Var = new vw7("Dependency", hashMap, hashSet, hashSet2);
            vw7 a = vw7.a(it7Var, "Dependency");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            HashMap hashMap2 = new HashMap(25);
            hashMap2.put("id", new vw7.a("id", "TEXT", true, 1, null, 1));
            hashMap2.put(RemoteConfigConstants$ResponseFieldKey.STATE, new vw7.a(RemoteConfigConstants$ResponseFieldKey.STATE, "INTEGER", true, 0, null, 1));
            hashMap2.put("worker_class_name", new vw7.a("worker_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input_merger_class_name", new vw7.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            hashMap2.put(MetricTracker.Object.INPUT, new vw7.a(MetricTracker.Object.INPUT, "BLOB", true, 0, null, 1));
            hashMap2.put("output", new vw7.a("output", "BLOB", true, 0, null, 1));
            hashMap2.put("initial_delay", new vw7.a("initial_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("interval_duration", new vw7.a("interval_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("flex_duration", new vw7.a("flex_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_attempt_count", new vw7.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_policy", new vw7.a("backoff_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_delay_duration", new vw7.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("period_start_time", new vw7.a("period_start_time", "INTEGER", true, 0, null, 1));
            hashMap2.put("minimum_retention_duration", new vw7.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("schedule_requested_at", new vw7.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_in_foreground", new vw7.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            hashMap2.put("out_of_quota_policy", new vw7.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("required_network_type", new vw7.a("required_network_type", "INTEGER", false, 0, null, 1));
            hashMap2.put("requires_charging", new vw7.a("requires_charging", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_device_idle", new vw7.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_battery_not_low", new vw7.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_storage_not_low", new vw7.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_content_update_delay", new vw7.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_max_content_delay", new vw7.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("content_uri_triggers", new vw7.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new vw7.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new vw7.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            vw7 vw7Var2 = new vw7("WorkSpec", hashMap2, hashSet3, hashSet4);
            vw7 a2 = vw7.a(it7Var, "WorkSpec");
            if (!vw7Var2.equals(a2)) {
                return new g.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + vw7Var2 + "\n Found:\n" + a2);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put(Format.Fields.TAG, new vw7.a(Format.Fields.TAG, "TEXT", true, 1, null, 1));
            hashMap3.put("work_spec_id", new vw7.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new vw7.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            vw7 vw7Var3 = new vw7("WorkTag", hashMap3, hashSet5, hashSet6);
            vw7 a3 = vw7.a(it7Var, "WorkTag");
            if (!vw7Var3.equals(a3)) {
                return new g.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + vw7Var3 + "\n Found:\n" + a3);
            }
            HashMap hashMap4 = new HashMap(2);
            hashMap4.put("work_spec_id", new vw7.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap4.put("system_id", new vw7.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            vw7 vw7Var4 = new vw7("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            vw7 a4 = vw7.a(it7Var, "SystemIdInfo");
            if (!vw7Var4.equals(a4)) {
                return new g.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + vw7Var4 + "\n Found:\n" + a4);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("name", new vw7.a("name", "TEXT", true, 1, null, 1));
            hashMap5.put("work_spec_id", new vw7.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new vw7.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            vw7 vw7Var5 = new vw7("WorkName", hashMap5, hashSet8, hashSet9);
            vw7 a5 = vw7.a(it7Var, "WorkName");
            if (!vw7Var5.equals(a5)) {
                return new g.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + vw7Var5 + "\n Found:\n" + a5);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new vw7.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap6.put(NotificationCompat.CATEGORY_PROGRESS, new vw7.a(NotificationCompat.CATEGORY_PROGRESS, "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new vw7.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            vw7 vw7Var6 = new vw7("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            vw7 a6 = vw7.a(it7Var, "WorkProgress");
            if (!vw7Var6.equals(a6)) {
                return new g.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + vw7Var6 + "\n Found:\n" + a6);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("key", new vw7.a("key", "TEXT", true, 1, null, 1));
            hashMap7.put("long_value", new vw7.a("long_value", "INTEGER", false, 0, null, 1));
            vw7 vw7Var7 = new vw7("Preference", hashMap7, new HashSet(0), new HashSet(0));
            vw7 a7 = vw7.a(it7Var, "Preference");
            if (!vw7Var7.equals(a7)) {
                return new g.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + vw7Var7 + "\n Found:\n" + a7);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
