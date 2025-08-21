package p1;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;
import n1.t8;
import n1.w8;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class d5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3496a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f3497b;

    /* renamed from: c  reason: collision with root package name */
    public final e5 f3498c;

    public /* synthetic */ d5(e5 e5Var, Bundle bundle, int i6) {
        this.f3496a = i6;
        this.f3498c = e5Var;
        this.f3497b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.f3496a) {
            case 0:
                e5 e5Var = this.f3498c;
                Bundle bundle = this.f3497b;
                ((w8) t8.f3078b.a()).a();
                if (e5Var.r().x(null, m.N0)) {
                    if (bundle == null) {
                        e5Var.q().E.b(new Bundle());
                        return;
                    }
                    Bundle a6 = e5Var.q().E.a();
                    for (String str : bundle.keySet()) {
                        Object obj = bundle.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            e5Var.p();
                            if (c7.U(obj)) {
                                e5Var.p().G(27, null, null, 0);
                            }
                            e5Var.k().f3772l.c("Invalid default event parameter type. Name, value", str, obj);
                        } else if (c7.s0(str)) {
                            e5Var.k().f3772l.a(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            a6.remove(str);
                        } else if (e5Var.p().Y("param", str, 100, obj)) {
                            e5Var.p().J(a6, str, obj);
                        }
                    }
                    e5Var.p();
                    int y5 = e5Var.r().y();
                    if (a6.size() <= y5) {
                        z5 = false;
                    } else {
                        Iterator it = new TreeSet(a6.keySet()).iterator();
                        int i6 = 0;
                        while (true) {
                            z5 = true;
                            if (it.hasNext()) {
                                String str2 = (String) it.next();
                                i6++;
                                if (i6 > y5) {
                                    a6.remove(str2);
                                }
                            }
                        }
                    }
                    if (z5) {
                        e5Var.p().G(26, null, null, 0);
                        e5Var.k().f3772l.b("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    e5Var.q().E.b(a6);
                    return;
                }
                return;
            default:
                e5 e5Var2 = this.f3498c;
                Bundle bundle2 = this.f3497b;
                e5Var2.n();
                e5Var2.y();
                a1.n.g(bundle2);
                a1.n.d(bundle2.getString("name"));
                a1.n.d(bundle2.getString("origin"));
                a1.n.g(bundle2.get("value"));
                if (!((m4) e5Var2.f98b).b()) {
                    e5Var2.k().f3775o.b("Conditional property not set since app measurement is disabled");
                    return;
                }
                y6 y6Var = new y6(bundle2.getString("name"), bundle2.getString("origin"), bundle2.getLong("triggered_timestamp"), bundle2.get("value"));
                try {
                    k F = e5Var2.p().F(bundle2.getString("app_id"), bundle2.getString("triggered_event_name"), bundle2.getBundle("triggered_event_params"), bundle2.getString("origin"), 0L);
                    e5Var2.u().D(new n7(bundle2.getString("app_id"), bundle2.getString("origin"), y6Var, bundle2.getLong("creation_timestamp"), false, bundle2.getString("trigger_event_name"), e5Var2.p().F(bundle2.getString("app_id"), bundle2.getString("timed_out_event_name"), bundle2.getBundle("timed_out_event_params"), bundle2.getString("origin"), 0L), bundle2.getLong("trigger_timeout"), F, bundle2.getLong("time_to_live"), e5Var2.p().F(bundle2.getString("app_id"), bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), bundle2.getString("origin"), 0L)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
        }
    }
}
