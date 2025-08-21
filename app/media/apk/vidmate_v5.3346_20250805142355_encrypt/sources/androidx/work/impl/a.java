package androidx.work.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
/* compiled from: WorkDatabaseMigrations.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static C0004a f237a = new C0004a();

    /* renamed from: b  reason: collision with root package name */
    public static b f238b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static c f239c = new c();

    /* renamed from: d  reason: collision with root package name */
    public static d f240d = new d();
    public static e e = new e();

    /* renamed from: f  reason: collision with root package name */
    public static f f241f = new f();

    /* renamed from: g  reason: collision with root package name */
    public static g f242g = new g();

    /* compiled from: WorkDatabaseMigrations.java */
    /* renamed from: androidx.work.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0004a extends q.a {
        public C0004a() {
            super(1, 2);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.u("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            aVar.u("DROP TABLE IF EXISTS alarmInfo");
            aVar.u("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class b extends q.a {
        public b() {
            super(3, 4);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                aVar.u("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class c extends q.a {
        public c() {
            super(4, 5);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            aVar.u("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class d extends q.a {
        public d() {
            super(6, 7);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class e extends q.a {
        public e() {
            super(7, 8);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class f extends q.a {
        public f() {
            super(8, 9);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public class g extends q.a {
        public g() {
            super(11, 12);
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public static class h extends q.a {

        /* renamed from: c  reason: collision with root package name */
        public final Context f243c;

        public h(Context context, int i6, int i7) {
            super(i6, i7);
            this.f243c = context;
        }

        @Override // q.a
        public final void a(t.a aVar) {
            if (this.f4095b >= 10) {
                aVar.f4423a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f243c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public static class i extends q.a {

        /* renamed from: c  reason: collision with root package name */
        public final Context f244c;

        public i(Context context) {
            super(9, 10);
            this.f244c = context;
        }

        @Override // q.a
        public final void a(t.a aVar) {
            aVar.u("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            SharedPreferences sharedPreferences = this.f244c.getSharedPreferences("androidx.work.util.preferences", 0);
            if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                long j6 = 0;
                long j7 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                    j6 = 1;
                }
                aVar.a();
                try {
                    aVar.f4423a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j7)});
                    aVar.f4423a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j6)});
                    sharedPreferences.edit().clear().apply();
                    aVar.H();
                } finally {
                }
            }
            SharedPreferences sharedPreferences2 = this.f244c.getSharedPreferences("androidx.work.util.id", 0);
            if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                int i6 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                int i7 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                aVar.a();
                try {
                    aVar.f4423a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i6)});
                    aVar.f4423a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i7)});
                    sharedPreferences2.edit().clear().apply();
                    aVar.H();
                } finally {
                }
            }
        }
    }
}
