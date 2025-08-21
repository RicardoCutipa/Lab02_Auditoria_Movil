package p1;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class z3 {

    /* renamed from: a  reason: collision with root package name */
    public final String f4080a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4081b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4082c;

    /* renamed from: d  reason: collision with root package name */
    public long f4083d;
    public final /* synthetic */ w3 e;

    public z3(w3 w3Var, String str, long j6) {
        this.e = w3Var;
        a1.n.d(str);
        this.f4080a = str;
        this.f4081b = j6;
    }

    public final long a() {
        if (!this.f4082c) {
            this.f4082c = true;
            this.f4083d = this.e.A().getLong(this.f4080a, this.f4081b);
        }
        return this.f4083d;
    }

    public final void b(long j6) {
        SharedPreferences.Editor edit = this.e.A().edit();
        edit.putLong(this.f4080a, j6);
        edit.apply();
        this.f4083d = j6;
    }
}
