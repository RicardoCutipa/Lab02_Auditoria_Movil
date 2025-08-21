package p1;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.video.fun.app.R;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import n1.f8;
import n1.u7;
import n1.x7;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class e5 extends o4 {

    /* renamed from: d  reason: collision with root package name */
    public q5 f3508d;
    public z4 e;

    /* renamed from: f  reason: collision with root package name */
    public final CopyOnWriteArraySet f3509f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3510g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicReference<String> f3511h;

    /* renamed from: i  reason: collision with root package name */
    public final g7 f3512i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3513j;

    public e5(m4 m4Var) {
        super(m4Var);
        this.f3509f = new CopyOnWriteArraySet();
        this.f3513j = true;
        this.f3511h = new AtomicReference<>();
        this.f3512i = new g7(m4Var);
    }

    @Override // p1.o4
    public final boolean A() {
        return false;
    }

    public final void B(Bundle bundle, long j6) {
        a1.n.g(bundle);
        d();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            k().f3770j.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        u1.a.F(bundle2, "app_id", String.class, null);
        u1.a.F(bundle2, "origin", String.class, null);
        u1.a.F(bundle2, "name", String.class, null);
        u1.a.F(bundle2, "value", Object.class, null);
        u1.a.F(bundle2, "trigger_event_name", String.class, null);
        u1.a.F(bundle2, "trigger_timeout", Long.class, 0L);
        u1.a.F(bundle2, "timed_out_event_name", String.class, null);
        u1.a.F(bundle2, "timed_out_event_params", Bundle.class, null);
        u1.a.F(bundle2, "triggered_event_name", String.class, null);
        u1.a.F(bundle2, "triggered_event_params", Bundle.class, null);
        u1.a.F(bundle2, "time_to_live", Long.class, 0L);
        u1.a.F(bundle2, "expired_event_name", String.class, null);
        u1.a.F(bundle2, "expired_event_params", Bundle.class, null);
        a1.n.d(bundle2.getString("name"));
        a1.n.d(bundle2.getString("origin"));
        a1.n.g(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j6);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (p().n0(string) != 0) {
            k().f3767g.a(o().B(string), "Invalid conditional user property name");
        } else if (p().g0(obj, string) != 0) {
            k().f3767g.c("Invalid conditional user property value", o().B(string), obj);
        } else {
            Object o02 = p().o0(obj, string);
            if (o02 == null) {
                k().f3767g.c("Unable to normalize conditional user property value", o().B(string), obj);
                return;
            }
            u1.a.K(bundle2, o02);
            long j7 = bundle2.getLong("trigger_timeout");
            if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j7 > 15552000000L || j7 < 1)) {
                k().f3767g.c("Invalid conditional user property timeout", o().B(string), Long.valueOf(j7));
                return;
            }
            long j8 = bundle2.getLong("time_to_live");
            if (j8 <= 15552000000L && j8 >= 1) {
                i().a(new d5(this, bundle2, 1));
            } else {
                k().f3767g.c("Invalid conditional user property time to live", o().B(string), Long.valueOf(j8));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0530 A[EDGE_INSN: B:235:0x0530->B:183:0x0530 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(java.lang.String r27, java.lang.String r28, long r29, android.os.Bundle r31, boolean r32, boolean r33, boolean r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e5.C(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    public final void D(String str, String str2, Bundle bundle) {
        ((u1.a) j()).getClass();
        E(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    public final void E(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j6) {
        String str3;
        Bundle bundle2;
        boolean z7;
        d();
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        if (z6 && this.e != null && !c7.s0(str2)) {
            z7 = false;
        } else {
            z7 = true;
        }
        boolean z8 = !z5;
        Bundle bundle3 = new Bundle(bundle2);
        for (String str4 : bundle3.keySet()) {
            Object obj = bundle3.get(str4);
            if (obj instanceof Bundle) {
                bundle3.putBundle(str4, new Bundle((Bundle) obj));
            } else if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr = (Parcelable[]) obj;
                for (int i6 = 0; i6 < parcelableArr.length; i6++) {
                    if (parcelableArr[i6] instanceof Bundle) {
                        parcelableArr[i6] = new Bundle((Bundle) parcelableArr[i6]);
                    }
                }
            } else if (obj instanceof List) {
                List list = (List) obj;
                for (int i7 = 0; i7 < list.size(); i7++) {
                    Object obj2 = list.get(i7);
                    if (obj2 instanceof Bundle) {
                        list.set(i7, new Bundle((Bundle) obj2));
                    }
                }
            }
        }
        i().a(new h5(this, str3, str2, j6, bundle3, z6, z7, z8));
    }

    public final void F(String str, String str2, Object obj, long j6) {
        long j7;
        a1.n.d(str);
        a1.n.d(str2);
        n();
        d();
        y();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    String str4 = "false";
                    if ("false".equals(str3.toLowerCase(Locale.ENGLISH))) {
                        j7 = 1;
                    } else {
                        j7 = 0;
                    }
                    Long valueOf = Long.valueOf(j7);
                    b4 b4Var = q().f4032t;
                    if (valueOf.longValue() == 1) {
                        str4 = "true";
                    }
                    b4Var.b(str4);
                    obj = valueOf;
                    str2 = "_npa";
                }
            }
            if (obj == null) {
                q().f4032t.b("unset");
                str2 = "_npa";
            }
        }
        String str5 = str2;
        Object obj2 = obj;
        if (!((m4) this.f98b).b()) {
            k().f3775o.b("User property not set since app measurement is disabled");
        } else if (!((m4) this.f98b).d()) {
        } else {
            y6 y6Var = new y6(str5, str, j6, obj2);
            c6 u5 = u();
            u5.n();
            u5.y();
            u5.h();
            i3 w5 = u5.w();
            w5.getClass();
            Parcel obtain = Parcel.obtain();
            boolean z5 = false;
            y6Var.writeToParcel(obtain, 0);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                w5.k().f3768h.b("User property too long for local database. Sending directly to service");
            } else {
                z5 = w5.C(marshall, 1);
            }
            u5.a(new e6(u5, z5, y6Var, u5.B(true)));
        }
    }

    public final void G(String str, String str2, Object obj, boolean z5, long j6) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        int i6 = 6;
        int i7 = 0;
        if (z5) {
            i6 = p().n0(str2);
        } else {
            c7 p2 = p();
            if (p2.X("user property", str2)) {
                if (!p2.c0("user property", c1.a.f369r, str2)) {
                    i6 = 15;
                } else if (p2.S(24, "user property", str2)) {
                    i6 = 0;
                }
            }
        }
        if (i6 != 0) {
            p();
            String E = c7.E(24, str2, true);
            if (str2 != null) {
                i7 = str2.length();
            }
            ((m4) this.f98b).o().G(i6, "_ev", E, i7);
        } else if (obj != null) {
            int g02 = p().g0(obj, str2);
            if (g02 != 0) {
                p();
                String E2 = c7.E(24, str2, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i7 = String.valueOf(obj).length();
                }
                ((m4) this.f98b).o().G(g02, "_ev", E2, i7);
                return;
            }
            Object o02 = p().o0(obj, str2);
            if (o02 != null) {
                i().a(new k5(this, str3, str2, o02, j6));
            }
        } else {
            i().a(new k5(this, str3, str2, null, j6));
        }
    }

    public final void H(String str, String str2, String str3) {
        ((u1.a) j()).getClass();
        G(str, str2, str3, true, System.currentTimeMillis());
    }

    public final void I(b5 b5Var) {
        d();
        y();
        if (!this.f3509f.add(b5Var)) {
            k().f3770j.b("OnEventListener already registered");
        }
    }

    public final void J(long j6, Bundle bundle, String str) {
        boolean z5;
        d();
        n();
        if (this.e != null && !c7.s0(str)) {
            z5 = false;
        } else {
            z5 = true;
        }
        C("auto", str, j6, bundle, true, z5, false, null);
    }

    public final void K() {
        if (l().getApplicationContext() instanceof Application) {
            ((Application) l().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f3508d);
        }
    }

    public final void L() {
        boolean z5;
        n();
        d();
        y();
        if (!((m4) this.f98b).d()) {
            return;
        }
        if (r().x(null, m.f3725h0)) {
            o7 r6 = r();
            r6.h();
            Boolean w5 = r6.w("google_analytics_deferred_deep_link_enabled");
            if (w5 != null && w5.booleanValue()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                k().f3774n.b("Deferred Deep Link feature enabled.");
                i().a(new g5(0, this));
            }
        }
        c6 u5 = u();
        u5.n();
        u5.y();
        e7 B = u5.B(true);
        u5.w().C(new byte[0], 3);
        u5.a(new f6(u5, B, 0));
        this.f3513j = false;
        w3 q6 = q();
        q6.n();
        String string = q6.A().getString("previous_os_version", null);
        ((m4) q6.f98b).s().s();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = q6.A().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        if (!TextUtils.isEmpty(string)) {
            ((m4) this.f98b).s().s();
            if (!string.equals(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("_po", string);
                D("auto", "_ou", bundle);
            }
        }
    }

    public final String M() {
        String str = ((m4) this.f98b).f3777b;
        if (str != null) {
            return str;
        }
        try {
            Context l6 = l();
            a1.n.g(l6);
            Resources resources = l6.getResources();
            int identifier = resources.getIdentifier("google_app_id", "string", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            if (identifier == 0) {
                return null;
            }
            return resources.getString(identifier);
        } catch (IllegalStateException e) {
            ((m4) this.f98b).k().f3767g.a(e, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void N() {
        boolean z5;
        long j6;
        n();
        String a6 = q().f4032t.a();
        if (a6 != null) {
            if ("unset".equals(a6)) {
                ((u1.a) j()).getClass();
                F("app", "_npa", null, System.currentTimeMillis());
            } else {
                if ("true".equals(a6)) {
                    j6 = 1;
                } else {
                    j6 = 0;
                }
                Long valueOf = Long.valueOf(j6);
                ((u1.a) j()).getClass();
                F("app", "_npa", valueOf, System.currentTimeMillis());
            }
        }
        if (((m4) this.f98b).b() && this.f3513j) {
            k().f3774n.b("Recording app launch after enabling measurement for the first time (FE)");
            L();
            f8.b();
            if (r().x(null, m.f3755w0)) {
                x().e.a();
            }
            ((x7) u7.f3090b.a()).a();
            if (r().x(null, m.B0)) {
                if (((m4) this.f98b).f3797w.f3507a.m().f4024l.a() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    e4 e4Var = ((m4) this.f98b).f3797w;
                    e4Var.f3507a.getClass();
                    e4Var.a(e4Var.f3507a.f3776a.getPackageName());
                }
            }
            if (r().x(null, m.P0)) {
                i().a(new g5(1, this));
                return;
            }
            return;
        }
        k().f3774n.b("Updating Scion state (FE)");
        c6 u5 = u();
        u5.n();
        u5.y();
        u5.a(new f6(u5, u5.B(true), 1));
    }
}
