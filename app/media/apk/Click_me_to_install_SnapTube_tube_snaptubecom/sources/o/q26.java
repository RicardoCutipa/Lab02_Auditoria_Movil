package o;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
/* loaded from: classes.dex */
public class q26 {
    public final WorkDatabase a;

    public q26(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void b(Context context, it7 it7Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = 0;
            long j2 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                j = 1;
            }
            it7Var.B();
            try {
                it7Var.K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j2)});
                it7Var.K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j)});
                sharedPreferences.edit().clear().apply();
                it7Var.J();
            } finally {
                it7Var.P();
            }
        }
    }

    public boolean a() {
        Long b = this.a.n().b("reschedule_needed");
        if (b != null && b.longValue() == 1) {
            return true;
        }
        return false;
    }

    public void c(boolean z) {
        this.a.n().a(new g26("reschedule_needed", z));
    }
}
