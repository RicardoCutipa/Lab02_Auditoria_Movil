package p1;

import android.os.Bundle;
import android.os.SystemClock;
import n1.f8;
import n1.g8;
import n1.j8;
import n1.y7;
import n1.z7;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class q6 {

    /* renamed from: a  reason: collision with root package name */
    public long f3887a;

    /* renamed from: b  reason: collision with root package name */
    public long f3888b;

    /* renamed from: c  reason: collision with root package name */
    public final b6 f3889c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n6 f3890d;

    public q6(n6 n6Var) {
        this.f3890d = n6Var;
        this.f3889c = new b6(this, (m4) n6Var.f98b, 2);
        ((u1.a) n6Var.j()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f3887a = elapsedRealtime;
        this.f3888b = elapsedRealtime;
    }

    public final boolean a(boolean z5, boolean z6, long j6) {
        this.f3890d.n();
        this.f3890d.y();
        ((y7) z7.f3181b.a()).a();
        if (!this.f3890d.r().x(null, m.A0)) {
            ((u1.a) this.f3890d.j()).getClass();
            j6 = SystemClock.elapsedRealtime();
        }
        f8.b();
        if (!this.f3890d.r().x(null, m.f3755w0) || ((m4) this.f3890d.f98b).b()) {
            z3 z3Var = this.f3890d.q().f4035w;
            ((u1.a) this.f3890d.j()).getClass();
            z3Var.b(System.currentTimeMillis());
        }
        long j7 = j6 - this.f3887a;
        if (!z5 && j7 < 1000) {
            this.f3890d.k().f3775o.a(Long.valueOf(j7), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (this.f3890d.r().x(null, m.U) && !z6) {
            ((j8) g8.f2842b.a()).a();
            if (this.f3890d.r().x(null, m.W)) {
                ((y7) z7.f3181b.a()).a();
                if (this.f3890d.r().x(null, m.A0)) {
                    j7 = j6 - this.f3888b;
                    this.f3888b = j6;
                }
            }
            j7 = b();
        }
        this.f3890d.k().f3775o.a(Long.valueOf(j7), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j7);
        y5.G(this.f3890d.v().H(), bundle, true);
        if (this.f3890d.r().x(null, m.U) && !this.f3890d.r().x(null, m.V) && z6) {
            bundle.putLong("_fr", 1L);
        }
        if (!this.f3890d.r().x(null, m.V) || !z6) {
            this.f3890d.s().D("auto", "_e", bundle);
        }
        this.f3887a = j6;
        this.f3889c.c();
        this.f3889c.b(3600000L);
        return true;
    }

    public final long b() {
        ((u1.a) this.f3890d.j()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j6 = elapsedRealtime - this.f3888b;
        this.f3888b = elapsedRealtime;
        return j6;
    }
}
