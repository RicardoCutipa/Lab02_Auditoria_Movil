package o;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class ej8 {
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    public static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ej8 d;
    public final vt0 a;

    public ej8(vt0 vt0Var) {
        this.a = vt0Var;
    }

    public static ej8 c() {
        return d(ru7.a());
    }

    public static ej8 d(vt0 vt0Var) {
        if (d == null) {
            d = new ej8(vt0Var);
        }
        return d;
    }

    public static boolean g(String str) {
        return c.matcher(str).matches();
    }

    public static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.a.currentTimeMillis();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(com.google.firebase.installations.local.b bVar) {
        if (TextUtils.isEmpty(bVar.b()) || bVar.h() + bVar.c() < b() + b) {
            return true;
        }
        return false;
    }
}
