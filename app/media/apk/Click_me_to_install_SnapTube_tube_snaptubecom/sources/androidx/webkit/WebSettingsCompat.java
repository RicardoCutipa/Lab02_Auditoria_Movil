package androidx.webkit;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import o.al;
import o.ek;
import o.jz8;
import o.kz8;
import o.wy8;
/* loaded from: classes.dex */
public abstract class WebSettingsCompat {

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface ForceDark {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface ForceDarkStrategy {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface MenuItemFlags {
    }

    private static wy8 a(WebSettings webSettings) {
        return kz8.c().a(webSettings);
    }

    public static void b(@NonNull WebSettings webSettings, boolean z) {
        if (jz8.P.c()) {
            a(webSettings).a(z);
            return;
        }
        throw jz8.a();
    }

    @Deprecated
    public static void c(@NonNull WebSettings webSettings, int i) {
        ek.h hVar = jz8.T;
        if (hVar.b()) {
            al.d(webSettings, i);
        } else if (hVar.c()) {
            a(webSettings).b(i);
        } else {
            throw jz8.a();
        }
    }

    @Deprecated
    public static void d(@NonNull WebSettings webSettings, int i) {
        if (jz8.U.c()) {
            a(webSettings).c(i);
            return;
        }
        throw jz8.a();
    }
}
