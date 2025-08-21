package p1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class c6 extends o4 {

    /* renamed from: d  reason: collision with root package name */
    public final l6 f3471d;
    public e3 e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Boolean f3472f;

    /* renamed from: g  reason: collision with root package name */
    public final b6 f3473g;

    /* renamed from: h  reason: collision with root package name */
    public final t6 f3474h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f3475i;

    /* renamed from: j  reason: collision with root package name */
    public final b6 f3476j;

    public c6(m4 m4Var) {
        super(m4Var);
        this.f3475i = new ArrayList();
        this.f3474h = new t6(m4Var.f3788n);
        this.f3471d = new l6(this);
        this.f3473g = new b6(this, m4Var, 0);
        this.f3476j = new b6(this, m4Var, 1);
    }

    @Override // p1.o4
    public final boolean A() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.e7 B(boolean r35) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c6.B(boolean):p1.e7");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0252 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0221 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(p1.e3 r28, b1.a r29, p1.e7 r30) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c6.C(p1.e3, b1.a, p1.e7):void");
    }

    public final void D(n7 n7Var) {
        boolean C;
        n();
        y();
        h();
        i3 w5 = w();
        w5.p();
        byte[] d02 = c7.d0(n7Var);
        if (d02.length > 131072) {
            w5.k().f3768h.b("Conditional user property too long for local database. Sending directly to service");
            C = false;
        } else {
            C = w5.C(d02, 2);
        }
        a(new h6(this, C, new n7(n7Var), B(true), n7Var));
    }

    public final boolean E() {
        n();
        y();
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final void F() {
        boolean z5;
        n();
        y();
        if (E()) {
            return;
        }
        if (I()) {
            l6 l6Var = this.f3471d;
            l6Var.f3708c.n();
            Context l6 = l6Var.f3708c.l();
            synchronized (l6Var) {
                if (l6Var.f3706a) {
                    l6Var.f3708c.k().f3775o.b("Connection attempt already in progress");
                } else if (l6Var.f3707b != null && (l6Var.f3707b.m() || l6Var.f3707b.l())) {
                    l6Var.f3708c.k().f3775o.b("Already awaiting connection attempt");
                } else {
                    l6Var.f3707b = new n3(l6, Looper.getMainLooper(), l6Var, l6Var);
                    l6Var.f3708c.k().f3775o.b("Connecting to remote service");
                    l6Var.f3706a = true;
                    l6Var.f3707b.a();
                }
            }
        } else if (!r().E()) {
            h();
            List<ResolveInfo> queryIntentServices = l().getPackageManager().queryIntentServices(new Intent().setClassName(l(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                Intent intent = new Intent("com.google.android.gms.measurement.START");
                Context l7 = l();
                h();
                intent.setComponent(new ComponentName(l7, "com.google.android.gms.measurement.AppMeasurementService"));
                l6 l6Var2 = this.f3471d;
                l6Var2.f3708c.n();
                Context l8 = l6Var2.f3708c.l();
                d1.a b6 = d1.a.b();
                synchronized (l6Var2) {
                    if (l6Var2.f3706a) {
                        l6Var2.f3708c.k().f3775o.b("Connection attempt already in progress");
                        return;
                    }
                    l6Var2.f3708c.k().f3775o.b("Using local app measurement service");
                    l6Var2.f3706a = true;
                    l6 l6Var3 = l6Var2.f3708c.f3471d;
                    b6.getClass();
                    d1.a.a(l8, intent, l6Var3, 129);
                    return;
                }
            }
            k().f3767g.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
        }
    }

    public final void G() {
        n();
        y();
        l6 l6Var = this.f3471d;
        if (l6Var.f3707b != null && (l6Var.f3707b.l() || l6Var.f3707b.m())) {
            l6Var.f3707b.c();
        }
        l6Var.f3707b = null;
        try {
            d1.a b6 = d1.a.b();
            Context l6 = l();
            l6 l6Var2 = this.f3471d;
            b6.getClass();
            l6.unbindService(l6Var2);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.e = null;
    }

    public final void H() {
        n();
        t6 t6Var = this.f3474h;
        ((u1.a) t6Var.f3957a).getClass();
        t6Var.f3958b = SystemClock.elapsedRealtime();
        this.f3473g.b(m.J.a(null).longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I() {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c6.I():boolean");
    }

    public final void J() {
        n();
        k().f3775o.a(Integer.valueOf(this.f3475i.size()), "Processing queued up service tasks");
        Iterator it = this.f3475i.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                k().f3767g.a(e, "Task exception while flushing queue");
            }
        }
        this.f3475i.clear();
        this.f3476j.c();
    }

    @Override // a2.c
    public final void a(Runnable runnable) {
        n();
        if (E()) {
            runnable.run();
        } else if (this.f3475i.size() >= 1000) {
            k().f3767g.b("Discarding data. Max runnable queue size reached");
        } else {
            this.f3475i.add(runnable);
            this.f3476j.b(60000L);
            F();
        }
    }
}
