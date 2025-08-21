package p1;

import android.os.Bundle;
import d.e;
import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class a extends u1 {

    /* renamed from: c  reason: collision with root package name */
    public final d.b f3421c;

    /* renamed from: d  reason: collision with root package name */
    public final d.b f3422d;
    public long e;

    public a(m4 m4Var) {
        super(m4Var);
        this.f3422d = new d.b();
        this.f3421c = new d.b();
    }

    public final void A(long j6, z5 z5Var) {
        if (z5Var == null) {
            k().f3775o.b("Not logging ad exposure. No active activity");
        } else if (j6 < 1000) {
            k().f3775o.a(Long.valueOf(j6), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j6);
            y5.G(z5Var, bundle, true);
            s().D("am", "_xa", bundle);
        }
    }

    public final void B(String str, long j6, z5 z5Var) {
        if (z5Var == null) {
            k().f3775o.b("Not logging ad unit exposure. No active activity");
        } else if (j6 < 1000) {
            k().f3775o.a(Long.valueOf(j6), "Not logging ad unit exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j6);
            y5.G(z5Var, bundle, true);
            s().D("am", "_xu", bundle);
        }
    }

    public final void C(long j6) {
        Iterator it = ((e.c) this.f3421c.keySet()).iterator();
        while (it.hasNext()) {
            this.f3421c.put((String) it.next(), Long.valueOf(j6));
        }
        if (!this.f3421c.isEmpty()) {
            this.e = j6;
        }
    }

    public final void D(long j6, String str) {
        if (str != null && str.length() != 0) {
            i().a(new s(this, str, j6));
        } else {
            k().f3767g.b("Ad unit id must be a non-empty string");
        }
    }

    public final void y(long j6) {
        z5 H = v().H();
        Iterator it = ((e.c) this.f3421c.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            B(str, j6 - ((Long) this.f3421c.get(str)).longValue(), H);
        }
        if (!this.f3421c.isEmpty()) {
            A(j6 - this.e, H);
        }
        C(j6);
    }

    public final void z(long j6, String str) {
        if (str != null && str.length() != 0) {
            i().a(new t0(this, str, j6, 0));
        } else {
            k().f3767g.b("Ad unit id must be a non-empty string");
        }
    }
}
