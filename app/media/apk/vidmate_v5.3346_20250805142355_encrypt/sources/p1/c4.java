package p1;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class c4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3464a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3465b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3466c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3467d;
    public final /* synthetic */ w3 e;

    public c4(w3 w3Var, long j6) {
        boolean z5;
        this.e = w3Var;
        a1.n.d("health_monitor");
        if (j6 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        a1.n.b(z5);
        this.f3464a = "health_monitor".concat(":start");
        this.f3465b = "health_monitor".concat(":count");
        this.f3466c = "health_monitor".concat(":value");
        this.f3467d = j6;
    }

    public final void a() {
        this.e.n();
        ((u1.a) this.e.j()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = this.e.A().edit();
        edit.remove(this.f3465b);
        edit.remove(this.f3466c);
        edit.putLong(this.f3464a, currentTimeMillis);
        edit.apply();
    }
}
