package p1;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import n1.f9;
import n1.i9;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class o7 extends a2.c {

    /* renamed from: c  reason: collision with root package name */
    public Boolean f3855c;

    /* renamed from: d  reason: collision with root package name */
    public b f3856d;
    public Boolean e;

    public o7(m4 m4Var) {
        super(m4Var);
        this.f3856d = u1.a.f4472j;
    }

    public final long A() {
        h();
        return 26001L;
    }

    public final boolean B(String str) {
        return "1".equals(this.f3856d.g(str, "measurement.event_sampling_enabled"));
    }

    public final boolean C() {
        h();
        Boolean w5 = w("firebase_analytics_collection_deactivated");
        if (w5 != null && w5.booleanValue()) {
            return true;
        }
        return false;
    }

    public final Boolean D() {
        boolean z5;
        d();
        ((i9) f9.f2830b.a()).a();
        if (!x(null, m.C0)) {
            return Boolean.TRUE;
        }
        Boolean w5 = w("google_analytics_automatic_screen_reporting_enabled");
        if (w5 != null && !w5.booleanValue()) {
            z5 = false;
        } else {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    public final boolean E() {
        if (this.f3855c == null) {
            Boolean w5 = w("app_measurement_lite");
            this.f3855c = w5;
            if (w5 == null) {
                this.f3855c = Boolean.FALSE;
            }
        }
        if (!this.f3855c.booleanValue() && ((m4) this.f98b).e) {
            return false;
        }
        return true;
    }

    public final Bundle F() {
        try {
            if (l().getPackageManager() == null) {
                k().f3767g.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a6 = g1.c.a(l()).a(l().getPackageName(), 128);
            if (a6 == null) {
                k().f3767g.b("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return a6.metaData;
        } catch (PackageManager.NameNotFoundException e) {
            k().f3767g.a(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final String g(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
        } catch (ClassNotFoundException e) {
            k().f3767g.a(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e6) {
            k().f3767g.a(e6, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e7) {
            k().f3767g.a(e7, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e8) {
            k().f3767g.a(e8, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final long s(String str, f3<Long> f3Var) {
        if (str == null) {
            return f3Var.a(null).longValue();
        }
        String g6 = this.f3856d.g(str, f3Var.f3547a);
        if (TextUtils.isEmpty(g6)) {
            return f3Var.a(null).longValue();
        }
        try {
            return f3Var.a(Long.valueOf(Long.parseLong(g6))).longValue();
        } catch (NumberFormatException unused) {
            return f3Var.a(null).longValue();
        }
    }

    public final boolean t(f3<Boolean> f3Var) {
        return x(null, f3Var);
    }

    public final int u(String str, f3<Integer> f3Var) {
        if (str == null) {
            return f3Var.a(null).intValue();
        }
        String g6 = this.f3856d.g(str, f3Var.f3547a);
        if (TextUtils.isEmpty(g6)) {
            return f3Var.a(null).intValue();
        }
        try {
            return f3Var.a(Integer.valueOf(Integer.parseInt(g6))).intValue();
        } catch (NumberFormatException unused) {
            return f3Var.a(null).intValue();
        }
    }

    public final double v(String str, f3<Double> f3Var) {
        if (str == null) {
            return f3Var.a(null).doubleValue();
        }
        String g6 = this.f3856d.g(str, f3Var.f3547a);
        if (TextUtils.isEmpty(g6)) {
            return f3Var.a(null).doubleValue();
        }
        try {
            return f3Var.a(Double.valueOf(Double.parseDouble(g6))).doubleValue();
        } catch (NumberFormatException unused) {
            return f3Var.a(null).doubleValue();
        }
    }

    public final Boolean w(String str) {
        a1.n.d(str);
        Bundle F = F();
        if (F == null) {
            k().f3767g.b("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!F.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(F.getBoolean(str));
        }
    }

    public final boolean x(String str, f3<Boolean> f3Var) {
        if (str == null) {
            return f3Var.a(null).booleanValue();
        }
        String g6 = this.f3856d.g(str, f3Var.f3547a);
        if (TextUtils.isEmpty(g6)) {
            return f3Var.a(null).booleanValue();
        }
        return f3Var.a(Boolean.valueOf(Boolean.parseBoolean(g6))).booleanValue();
    }

    public final int y() {
        n1.v6.b();
        if (r().x(null, m.L0) && p().y0() >= 2147483) {
            return 100;
        }
        return 25;
    }

    public final boolean z(String str, f3<Boolean> f3Var) {
        return x(str, f3Var);
    }
}
