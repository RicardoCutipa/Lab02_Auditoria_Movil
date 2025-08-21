package o;

import android.content.Context;
/* loaded from: classes2.dex */
public class eg9 {
    public boolean a;

    public void a(Context context) {
        c(context);
        if (!d()) {
            b(true);
            ii9.d().b(context);
            rf9.k().a(context);
            xe9.b(context);
            sg9.d(context);
            hh9.c(context);
            ai9.c().b(context);
            ue9.a().b(context);
            ki9.f().b(context);
        }
    }

    public void b(boolean z) {
        this.a = z;
    }

    public final void c(Context context) {
        bi9.c(context, "Application Context cannot be null");
    }

    public boolean d() {
        return this.a;
    }
}
