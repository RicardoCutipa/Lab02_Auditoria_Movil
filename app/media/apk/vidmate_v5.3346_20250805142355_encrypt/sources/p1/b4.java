package p1;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class b4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3451a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3452b;

    /* renamed from: c  reason: collision with root package name */
    public String f3453c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w3 f3454d;

    public b4(w3 w3Var, String str) {
        this.f3454d = w3Var;
        a1.n.d(str);
        this.f3451a = str;
    }

    public final String a() {
        if (!this.f3452b) {
            this.f3452b = true;
            this.f3453c = this.f3454d.A().getString(this.f3451a, null);
        }
        return this.f3453c;
    }

    public final void b(String str) {
        if (!this.f3454d.r().x(null, m.f3757x0) && c7.q0(str, this.f3453c)) {
            return;
        }
        SharedPreferences.Editor edit = this.f3454d.A().edit();
        edit.putString(this.f3451a, str);
        edit.apply();
        this.f3453c = str;
    }
}
