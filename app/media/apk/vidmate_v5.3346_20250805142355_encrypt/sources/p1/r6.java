package p1;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class r6 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n6 f3900a;

    public r6(n6 n6Var) {
        this.f3900a = n6Var;
    }

    public final void a() {
        this.f3900a.n();
        w3 q6 = this.f3900a.q();
        ((u1.a) this.f3900a.j()).getClass();
        if (q6.x(System.currentTimeMillis())) {
            this.f3900a.q().f4031s.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f3900a.k().f3775o.b("Detected application was in foreground");
                ((u1.a) this.f3900a.j()).getClass();
                c(false, System.currentTimeMillis());
            }
        }
    }

    public final void b(boolean z5, long j6) {
        this.f3900a.n();
        this.f3900a.B();
        if (this.f3900a.q().x(j6)) {
            this.f3900a.q().f4031s.a(true);
        }
        this.f3900a.q().f4035w.b(j6);
        if (this.f3900a.q().f4031s.b()) {
            c(z5, j6);
        }
    }

    public final void c(boolean z5, long j6) {
        this.f3900a.n();
        if (!((m4) this.f3900a.f98b).b()) {
            return;
        }
        this.f3900a.q().f4035w.b(j6);
        ((u1.a) this.f3900a.j()).getClass();
        this.f3900a.k().f3775o.a(Long.valueOf(SystemClock.elapsedRealtime()), "Session started, time");
        Long valueOf = Long.valueOf(j6 / 1000);
        this.f3900a.s().F("auto", "_sid", valueOf, j6);
        this.f3900a.q().f4031s.a(false);
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", valueOf.longValue());
        if (this.f3900a.r().x(null, m.f3743q0) && z5) {
            bundle.putLong("_aib", 1L);
        }
        this.f3900a.s().J(j6, bundle, "_s");
        ((n1.l7) n1.m7.f2948b.a()).a();
        if (this.f3900a.r().x(null, m.f3753v0)) {
            String a6 = this.f3900a.q().B.a();
            if (!TextUtils.isEmpty(a6)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", a6);
                this.f3900a.s().J(j6, bundle2, "_ssr");
            }
        }
    }
}
