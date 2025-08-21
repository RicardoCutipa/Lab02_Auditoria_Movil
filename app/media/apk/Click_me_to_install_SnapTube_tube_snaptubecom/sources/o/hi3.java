package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public class hi3 implements io3 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final mo3 a;
    public final Context b;
    public final String c;
    public final lk2 d;
    public final lc1 e;
    public String f;

    public hi3(Context context, String str, lk2 lk2Var, lc1 lc1Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = lk2Var;
                this.e = lc1Var;
                this.a = new mo3();
                return;
            }
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        throw new IllegalArgumentException("appContext must not be null");
    }

    public static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    public static boolean k(String str) {
        if (str != null && str.startsWith("SYN_")) {
            return true;
        }
        return false;
    }

    @Override // o.io3
    public synchronized String a() {
        try {
            String str = this.f;
            if (str != null) {
                return str;
            }
            jb4.f().i("Determining Crashlytics installation ID...");
            SharedPreferences r = CommonUtils.r(this.b);
            String string = r.getString("firebase.installation.id", null);
            jb4 f = jb4.f();
            f.i("Cached Firebase Installation ID: " + string);
            if (this.e.d()) {
                String d = d();
                jb4 f2 = jb4.f();
                f2.i("Fetched Firebase Installation ID: " + d);
                if (d == null) {
                    if (string == null) {
                        d = c();
                    } else {
                        d = string;
                    }
                }
                if (d.equals(string)) {
                    this.f = l(r);
                } else {
                    this.f = b(d, r);
                }
            } else if (k(string)) {
                this.f = l(r);
            } else {
                this.f = b(c(), r);
            }
            if (this.f == null) {
                jb4.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
                this.f = b(c(), r);
            }
            jb4 f3 = jb4.f();
            f3.i("Crashlytics installation ID: " + this.f);
            return this.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String b(String str, SharedPreferences sharedPreferences) {
        String e;
        e = e(UUID.randomUUID().toString());
        jb4 f = jb4.f();
        f.i("Created new Crashlytics installation ID: " + e + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", e).putString("firebase.installation.id", str).apply();
        return e;
    }

    public final String d() {
        try {
            return (String) yi8.d(this.d.getId());
        } catch (Exception e) {
            jb4.f().l("Failed to retrieve Firebase Installations ID.", e);
            return null;
        }
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }

    public final String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    public final String m(String str) {
        return str.replaceAll(h, "");
    }
}
