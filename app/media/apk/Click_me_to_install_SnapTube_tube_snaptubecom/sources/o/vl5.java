package o;

import android.os.Bundle;
/* loaded from: classes3.dex */
public abstract class vl5 {
    public static final Bundle a(Bundle bundle, boolean z, boolean z2) {
        cr3.f(bundle, "<this>");
        bundle.putBoolean("key_is_new_user", z);
        bundle.putBoolean("key_is_installed_guide", z2);
        return bundle;
    }

    public static final String b(Bundle bundle) {
        if (bundle != null) {
            return bundle.getString("frequency_host");
        }
        return null;
    }

    public static final long c(Bundle bundle) {
        if (bundle != null) {
            return bundle.getLong("key_last_background_mills");
        }
        return 0L;
    }

    public static final long d(Bundle bundle) {
        if (bundle != null) {
            return bundle.getLong("key_full_screen_ad_imp_millis");
        }
        return 0L;
    }

    public static final long e(Bundle bundle) {
        cr3.f(bundle, "<this>");
        return bundle.getLong("min_imp_second_between_full_screen_ad", 0L);
    }

    public static final double f(Bundle bundle) {
        if (bundle != null) {
            return bundle.getDouble("key_preload_block_percentage");
        }
        return 0.0d;
    }

    public static final boolean g(Bundle bundle) {
        if (bundle != null) {
            return bundle.getBoolean("key_is_installed_guide");
        }
        return false;
    }

    public static final boolean h(Bundle bundle) {
        if (j(bundle) && g(bundle)) {
            return true;
        }
        return false;
    }

    public static final boolean i(Bundle bundle) {
        if (!j(bundle) && g(bundle)) {
            return true;
        }
        return false;
    }

    public static final boolean j(Bundle bundle) {
        if (bundle != null) {
            return bundle.getBoolean("key_is_new_user");
        }
        return false;
    }

    public static final boolean k(Bundle bundle) {
        if (j(bundle) && !g(bundle)) {
            return true;
        }
        return false;
    }

    public static final boolean l(Bundle bundle) {
        if (!j(bundle) && !g(bundle)) {
            return true;
        }
        return false;
    }
}
