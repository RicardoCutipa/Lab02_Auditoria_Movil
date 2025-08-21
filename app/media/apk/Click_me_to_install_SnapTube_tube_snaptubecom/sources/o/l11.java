package o;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
/* loaded from: classes.dex */
public abstract class l11 {

    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        public static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    @NonNull
    public static androidx.core.os.a a(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return androidx.core.os.a.i(a.a(configuration));
        }
        return androidx.core.os.a.a(configuration.locale);
    }
}
