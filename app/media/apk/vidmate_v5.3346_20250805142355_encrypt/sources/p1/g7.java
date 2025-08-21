package p1;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g7 {

    /* renamed from: a  reason: collision with root package name */
    public final m4 f3581a;

    public g7(m4 m4Var) {
        this.f3581a = m4Var;
    }

    public final void a(String str, Bundle bundle) {
        String uri;
        this.f3581a.i().n();
        if (!this.f3581a.b()) {
            if (bundle.isEmpty()) {
                uri = null;
            } else {
                str = (str == null || str.isEmpty()) ? "auto" : "auto";
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str2 : bundle.keySet()) {
                    builder.appendQueryParameter(str2, bundle.getString(str2));
                }
                uri = builder.build().toString();
            }
            if (!TextUtils.isEmpty(uri)) {
                this.f3581a.m().C.b(uri);
                z3 z3Var = this.f3581a.m().D;
                this.f3581a.f3788n.getClass();
                z3Var.b(System.currentTimeMillis());
            }
        }
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        this.f3581a.f3788n.getClass();
        if (System.currentTimeMillis() - this.f3581a.m().D.a() <= this.f3581a.f3781g.s(null, m.Q0)) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        if (this.f3581a.m().D.a() > 0) {
            return true;
        }
        return false;
    }
}
