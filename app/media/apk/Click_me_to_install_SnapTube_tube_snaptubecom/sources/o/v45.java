package o;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.AppCompatDelegate;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Locale;
import java.util.Stack;
/* loaded from: classes4.dex */
public final class v45 {
    public static int b;
    public static final v45 a = new v45();
    public static final rd5 c = new rd5() { // from class: o.u45
        @Override // o.rd5
        public final void onChanged(Object obj) {
            v45.f((Configuration) obj);
        }
    };

    /* loaded from: classes4.dex */
    public interface a {
        boolean z();
    }

    public static final boolean b(Context context) {
        cr3.f(context, "context");
        int i = a.l().getInt("KEY_DEFAULT_NIGHT_MODE", -1);
        if (i == -1) {
            return o(context);
        }
        if (i == 2) {
            return true;
        }
        return false;
    }

    public static final void c(int i) {
        n(i);
        AppCompatDelegate.N(i);
    }

    public static final void d(Context context, ContextThemeWrapper contextThemeWrapper, Locale locale, boolean z, boolean z2) {
        int i;
        cr3.f(context, "context");
        cr3.f(contextThemeWrapper, "contextThemeWrapper");
        if (Build.VERSION.SDK_INT >= 24) {
            t45.a();
            LocaleList.setDefault(s45.a(new Locale[]{locale}));
        }
        Configuration configuration = new Configuration();
        if (z2) {
            configuration.locale = locale;
        }
        if (!z && !b(context)) {
            i = 16;
        } else {
            i = 32;
        }
        configuration.uiMode = i;
        try {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public static final void f(Configuration configuration) {
        cr3.f(configuration, "it");
        int i = configuration.uiMode;
        if (i != b) {
            b = i;
            if (k() == -1) {
                Stack<Activity> a2 = x6.a();
                cr3.e(a2, "getActivityStack()");
                for (Activity activity : a2) {
                    if (!(activity instanceof a) || ((a) activity).z()) {
                        activity.getIntent().putExtra("from_theme_night_mode", true);
                        activity.recreate();
                    }
                }
            }
        }
    }

    public static final void g(Context context, Configuration configuration, Locale locale) {
        cr3.f(context, "context");
        cr3.f(configuration, "newConfig");
        i(context, configuration, locale, false, 8, null);
    }

    public static final void h(Context context, Configuration configuration, Locale locale, boolean z) {
        int i;
        cr3.f(context, "context");
        cr3.f(configuration, "newConfig");
        if (!z && !b(context)) {
            i = 16;
        } else {
            i = 32;
        }
        if (locale != null) {
            configuration.locale = locale;
        }
        configuration.uiMode = i | (configuration.uiMode & (-49));
    }

    public static /* synthetic */ void i(Context context, Configuration configuration, Locale locale, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        h(context, configuration, locale, z);
    }

    public static final int k() {
        return a.l().getInt("KEY_DEFAULT_NIGHT_MODE", -1);
    }

    public static final void n(int i) {
        a.l().edit().putInt("KEY_DEFAULT_NIGHT_MODE", i).apply();
    }

    public static final boolean o(Context context) {
        cr3.f(context, "context");
        try {
            if ((context.getResources().getConfiguration().uiMode & 48) != 32) {
                return false;
            }
            return true;
        } catch (Exception e) {
            ProductionEnv.logException("NullPointerException", e);
            return false;
        }
    }

    public final void e() {
        int i;
        SharedPreferences l = l();
        if (l.contains("KEY_IS_NIGHT_MODE")) {
            if (l.getBoolean("KEY_IS_NIGHT_MODE", false)) {
                i = 2;
            } else {
                i = 1;
            }
            l.edit().remove("KEY_IS_NIGHT_MODE").apply();
            n(i);
        }
    }

    public final rd5 j() {
        return c;
    }

    public final SharedPreferences l() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0);
        cr3.e(sharedPreferences, "getAppContext().getShare…ontext.MODE_PRIVATE\n    )");
        return sharedPreferences;
    }

    public final void m(Context context) {
        cr3.f(context, "context");
        b = context.getApplicationContext().getResources().getConfiguration().uiMode;
        e();
        int k = k();
        if (k != -1) {
            c(k);
        }
    }
}
