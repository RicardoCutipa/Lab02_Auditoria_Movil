package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.b84;
import o.i84;
import o.l93;
/* loaded from: classes.dex */
public final class a {
    private static final a b = a(new Locale[0]);
    private final b84 a;

    @RequiresApi(21)
    /* renamed from: androidx.core.os.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0014a {
        private static final Locale[] a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        @DoNotInline
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale locale2 : a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        @DoNotInline
        public static boolean c(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String a2 = l93.a(locale);
            if (a2.isEmpty()) {
                String country = locale.getCountry();
                if (country.isEmpty() || country.equals(locale2.getCountry())) {
                    return true;
                }
                return false;
            }
            return a2.equals(l93.a(locale2));
        }
    }

    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class b {
        @DoNotInline
        public static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        @DoNotInline
        public static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        @DoNotInline
        public static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private a(b84 b84Var) {
        this.a = b84Var;
    }

    @NonNull
    public static a a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return i(b.a(localeArr));
        }
        return new a(new androidx.core.os.b(localeArr));
    }

    public static Locale b(String str) {
        if (str.contains("-")) {
            String[] split = str.split("-", -1);
            if (split.length > 2) {
                return new Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new Locale(split[0]);
            }
        } else if (str.contains("_")) {
            String[] split2 = str.split("_", -1);
            if (split2.length > 2) {
                return new Locale(split2[0], split2[1], split2[2]);
            }
            if (split2.length > 1) {
                return new Locale(split2[0], split2[1]);
            }
            if (split2.length == 1) {
                return new Locale(split2[0]);
            }
        } else {
            return new Locale(str);
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    @NonNull
    public static a c(@Nullable String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(RequestTimeModel.DELIMITER, -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                localeArr[i] = C0014a.a(split[i]);
            }
            return a(localeArr);
        }
        return e();
    }

    @NonNull
    public static a e() {
        return b;
    }

    @NonNull
    @RequiresApi(24)
    public static a i(@NonNull LocaleList localeList) {
        return new a(new i84(localeList));
    }

    @Nullable
    public Locale d(int i) {
        return this.a.get(i);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof a) && this.a.equals(((a) obj).a)) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.a.isEmpty();
    }

    @IntRange(from = 0)
    public int g() {
        return this.a.size();
    }

    @NonNull
    public String h() {
        return this.a.a();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.a.toString();
    }
}
