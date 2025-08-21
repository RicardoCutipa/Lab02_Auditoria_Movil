package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import o.gi3;
import o.it7;
import o.q26;
import o.ts4;
/* loaded from: classes.dex */
public abstract class a {
    public static ts4 a = new C0056a(1, 2);
    public static ts4 b = new b(3, 4);
    public static ts4 c = new c(4, 5);
    public static ts4 d = new d(6, 7);
    public static ts4 e = new e(7, 8);
    public static ts4 f = new f(8, 9);
    public static ts4 g = new g(11, 12);

    /* renamed from: androidx.work.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0056a extends ts4 {
        public C0056a(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            it7Var.G("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            it7Var.G("DROP TABLE IF EXISTS alarmInfo");
            it7Var.G("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* loaded from: classes.dex */
    public class b extends ts4 {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            if (Build.VERSION.SDK_INT >= 23) {
                it7Var.G("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends ts4 {
        public c(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            it7Var.G("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* loaded from: classes.dex */
    public class d extends ts4 {
        public d(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* loaded from: classes.dex */
    public class e extends ts4 {
        public e(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* loaded from: classes.dex */
    public class f extends ts4 {
        public f(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes.dex */
    public class g extends ts4 {
        public g(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes.dex */
    public static class h extends ts4 {
        public final Context c;

        public h(Context context, int i, int i2) {
            super(i, i2);
            this.c = context;
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            if (this.b >= 10) {
                it7Var.K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class i extends ts4 {
        public final Context c;

        public i(Context context) {
            super(9, 10);
            this.c = context;
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            q26.b(this.c, it7Var);
            gi3.a(this.c, it7Var);
        }
    }
}
