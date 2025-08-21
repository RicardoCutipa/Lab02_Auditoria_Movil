package p1;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class y5 extends o4 {

    /* renamed from: d  reason: collision with root package name */
    public z5 f4066d;
    public volatile z5 e;

    /* renamed from: f  reason: collision with root package name */
    public z5 f4067f;

    /* renamed from: g  reason: collision with root package name */
    public final ConcurrentHashMap f4068g;

    /* renamed from: h  reason: collision with root package name */
    public String f4069h;

    public y5(m4 m4Var) {
        super(m4Var);
        this.f4068g = new ConcurrentHashMap();
    }

    public static String B(String str) {
        String str2;
        String[] split = str.split("\\.");
        if (split.length > 0) {
            str2 = split[split.length - 1];
        } else {
            str2 = "";
        }
        if (str2.length() > 100) {
            return str2.substring(0, 100);
        }
        return str2;
    }

    public static void F(y5 y5Var, z5 z5Var, boolean z5, long j6) {
        boolean z6;
        a u5 = ((m4) y5Var.f98b).u();
        ((u1.a) y5Var.j()).getClass();
        u5.y(SystemClock.elapsedRealtime());
        if (z5Var != null && z5Var.f4087d) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (y5Var.x().f3827f.a(z6, z5, j6) && z5Var != null) {
            z5Var.f4087d = false;
        }
    }

    public static void G(z5 z5Var, Bundle bundle, boolean z5) {
        if (bundle != null && z5Var != null && (!bundle.containsKey("_sc") || z5)) {
            String str = z5Var.f4084a;
            if (str != null) {
                bundle.putString("_sn", str);
            } else {
                bundle.remove("_sn");
            }
            String str2 = z5Var.f4085b;
            if (str2 != null) {
                bundle.putString("_sc", str2);
            } else {
                bundle.remove("_sc");
            }
            bundle.putLong("_si", z5Var.f4086c);
        } else if (bundle != null && z5Var == null && z5) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    @Override // p1.o4
    public final boolean A() {
        return false;
    }

    public final void C(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!r().D().booleanValue() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f4068g.put(activity, new z5(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void D(Activity activity, String str, String str2) {
        String str3;
        if (!r().D().booleanValue()) {
            k().f3772l.b("setCurrentScreen cannot be called while screen reporting is disabled.");
        } else if (this.e == null) {
            k().f3772l.b("setCurrentScreen cannot be called while no activity active");
        } else if (this.f4068g.get(activity) == null) {
            k().f3772l.b("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = B(activity.getClass().getCanonicalName());
            }
            boolean q02 = c7.q0(this.e.f4085b, str2);
            boolean q03 = c7.q0(this.e.f4084a, str);
            if (q02 && q03) {
                k().f3772l.b("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > 100)) {
                k().f3772l.a(Integer.valueOf(str.length()), "Invalid screen name length in setCurrentScreen. Length");
            } else if (str2 != null && (str2.length() <= 0 || str2.length() > 100)) {
                k().f3772l.a(Integer.valueOf(str2.length()), "Invalid class name length in setCurrentScreen. Length");
            } else {
                o3 o3Var = k().f3775o;
                if (str == null) {
                    str3 = "null";
                } else {
                    str3 = str;
                }
                o3Var.c("Setting current screen to name, class", str3, str2);
                z5 z5Var = new z5(str, str2, p().t0());
                this.f4068g.put(activity, z5Var);
                E(activity, z5Var, true);
            }
        }
    }

    public final void E(Activity activity, z5 z5Var, boolean z5) {
        z5 z5Var2;
        z5 z5Var3;
        String str;
        if (this.e == null) {
            z5Var2 = this.f4067f;
        } else {
            z5Var2 = this.e;
        }
        z5 z5Var4 = z5Var2;
        if (z5Var.f4085b == null) {
            if (activity != null) {
                str = B(activity.getClass().getCanonicalName());
            } else {
                str = null;
            }
            z5Var3 = new z5(z5Var.f4084a, str, z5Var.f4086c);
        } else {
            z5Var3 = z5Var;
        }
        this.f4067f = this.e;
        this.e = z5Var3;
        ((u1.a) j()).getClass();
        i().a(new a6(this, z5, SystemClock.elapsedRealtime(), z5Var4, z5Var3));
    }

    public final z5 H() {
        y();
        n();
        return this.f4066d;
    }

    public final z5 I(Activity activity) {
        a1.n.g(activity);
        z5 z5Var = (z5) this.f4068g.get(activity);
        if (z5Var == null) {
            z5 z5Var2 = new z5(null, B(activity.getClass().getCanonicalName()), p().t0());
            this.f4068g.put(activity, z5Var2);
            return z5Var2;
        }
        return z5Var;
    }
}
