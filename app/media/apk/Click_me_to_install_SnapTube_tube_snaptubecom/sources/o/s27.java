package o;

import android.content.SharedPreferences;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.configs.Config;
import o.jh4;
/* loaded from: classes4.dex */
public final class s27 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        if (!v27.f()) {
            SharedPreferences c0 = Config.c0();
            SharedPreferences.Editor edit = v27.d().edit();
            edit.putBoolean("gandalf_tracker_debug", c0.getBoolean("gandalf_tracker_debug", false)).apply();
            edit.putBoolean("key.qa_log_inspector_enable", c0.getBoolean("key.qa_log_inspector_enable", false)).apply();
            edit.putBoolean("profile_set_once", c0.getBoolean("profile_set_once", false)).apply();
            String str = bo6.f535o;
            edit.putLong(str, c0.getLong(str, 0L)).apply();
            String str2 = bo6.n;
            edit.putString(str2, c0.getString(str2, null)).apply();
            String str3 = bo6.p;
            edit.putString(str3, c0.getString(str3, null)).apply();
            edit.putBoolean("is_first_time_use_app", c0.getBoolean("is_first_time_use_app", false)).apply();
            v27.j();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "SensorConfigMigrateTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
