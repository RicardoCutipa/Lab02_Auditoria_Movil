package p1;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class y3 {

    /* renamed from: a  reason: collision with root package name */
    public final String f4062a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4063b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4064c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4065d;
    public final /* synthetic */ w3 e;

    public y3(w3 w3Var, String str, boolean z5) {
        this.e = w3Var;
        a1.n.d(str);
        this.f4062a = str;
        this.f4063b = z5;
    }

    public final void a(boolean z5) {
        SharedPreferences.Editor edit = this.e.A().edit();
        edit.putBoolean(this.f4062a, z5);
        edit.apply();
        this.f4065d = z5;
    }

    public final boolean b() {
        if (!this.f4064c) {
            this.f4064c = true;
            this.f4065d = this.e.A().getBoolean(this.f4062a, this.f4063b);
        }
        return this.f4065d;
    }
}
