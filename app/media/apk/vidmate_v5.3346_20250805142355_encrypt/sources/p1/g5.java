package p1;

import android.content.ComponentName;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.net.MalformedURLException;
import java.net.URL;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class g5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3575a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3576b;

    public /* synthetic */ g5(int i6, Object obj) {
        this.f3575a = i6;
        this.f3576b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        NetworkInfo networkInfo;
        boolean z6;
        URL url;
        switch (this.f3575a) {
            case 0:
                e5 e5Var = (e5) this.f3576b;
                e5Var.n();
                if (e5Var.q().f4038z.b()) {
                    e5Var.k().f3774n.b("Deferred Deep Link already retrieved. Not fetching again.");
                    return;
                }
                long a6 = e5Var.q().A.a();
                e5Var.q().A.b(a6 + 1);
                if (a6 >= 5) {
                    e5Var.k().f3770j.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                    e5Var.q().f4038z.a(true);
                    return;
                }
                m4 m4Var = (m4) e5Var.f98b;
                m4Var.i().n();
                m4.g(m4Var.f3792r);
                m4.g(m4Var.f3792r);
                j3 t6 = m4Var.t();
                t6.y();
                String str = t6.f3641d;
                Pair<String, Boolean> w5 = m4Var.m().w(str);
                o7 o7Var = m4Var.f3781g;
                o7Var.d();
                Boolean w6 = o7Var.w("google_analytics_adid_collection_enabled");
                if (w6 != null && !w6.booleanValue()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (Boolean.valueOf(z5).booleanValue() && !((Boolean) w5.second).booleanValue() && !TextUtils.isEmpty((CharSequence) w5.first)) {
                    m4.g(m4Var.f3792r);
                    u5 u5Var = m4Var.f3792r;
                    u5Var.s();
                    try {
                        networkInfo = ((ConnectivityManager) u5Var.l().getSystemService("connectivity")).getActiveNetworkInfo();
                    } catch (SecurityException unused) {
                        networkInfo = null;
                    }
                    if (networkInfo != null && networkInfo.isConnected()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        m4Var.k().f3770j.b("Network is not available for Deferred Deep Link request. Skipping");
                        return;
                    }
                    c7 o6 = m4Var.o();
                    m4Var.t().r().A();
                    String str2 = (String) w5.first;
                    long a7 = m4Var.m().A.a() - 1;
                    o6.getClass();
                    try {
                        a1.n.d(str2);
                        a1.n.d(str);
                        String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 26001L, Integer.valueOf(o6.y0())), str2, str, Long.valueOf(a7));
                        if (str.equals(o6.r().g("debug.deferred.deeplink", ""))) {
                            format = format.concat("&ddl_test=1");
                        }
                        url = new URL(format);
                    } catch (IllegalArgumentException | MalformedURLException e) {
                        o6.k().f3767g.a(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                        url = null;
                    }
                    m4.g(m4Var.f3792r);
                    u5 u5Var2 = m4Var.f3792r;
                    e4 e4Var = new e4(m4Var);
                    u5Var2.n();
                    u5Var2.s();
                    a1.n.g(url);
                    u5Var2.i().y(new w5(u5Var2, str, url, e4Var));
                    return;
                }
                m4Var.k().f3774n.b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                return;
            case 1:
                g7 g7Var = ((e5) this.f3576b).f3512i;
                g7Var.f3581a.i().n();
                if (g7Var.c()) {
                    if (g7Var.b()) {
                        g7Var.f3581a.m().C.b(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        g7Var.f3581a.n().D("auto", "_cmpx", bundle);
                    } else {
                        String a8 = g7Var.f3581a.m().C.a();
                        if (TextUtils.isEmpty(a8)) {
                            g7Var.f3581a.k().f3768h.b("Cache still valid but referrer not found");
                        } else {
                            long a9 = ((g7Var.f3581a.m().D.a() / 3600000) - 1) * 3600000;
                            Uri parse = Uri.parse(a8);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String str3 : parse.getQueryParameterNames()) {
                                bundle2.putString(str3, parse.getQueryParameter(str3));
                            }
                            ((Bundle) pair.second).putLong("_cc", a9);
                            g7Var.f3581a.n().D((String) pair.first, "_cmp", (Bundle) pair.second);
                        }
                        g7Var.f3581a.m().C.b(null);
                    }
                    g7Var.f3581a.m().D.b(0L);
                    return;
                }
                return;
            default:
                c6 c6Var = ((l6) this.f3576b).f3708c;
                Context l6 = ((l6) this.f3576b).f3708c.l();
                ((l6) this.f3576b).f3708c.h();
                ComponentName componentName = new ComponentName(l6, "com.google.android.gms.measurement.AppMeasurementService");
                c6Var.n();
                if (c6Var.e != null) {
                    c6Var.e = null;
                    c6Var.k().f3775o.a(componentName, "Disconnected from device MeasurementService");
                    c6Var.n();
                    c6Var.F();
                    return;
                }
                return;
        }
    }
}
