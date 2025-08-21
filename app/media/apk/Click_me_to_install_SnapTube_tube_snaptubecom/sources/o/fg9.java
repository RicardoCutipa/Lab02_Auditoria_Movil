package o;

import android.content.Context;
/* loaded from: classes2.dex */
public class fg9 {
    public boolean a;

    public void a(Context context) {
        c(context);
        if (!d()) {
            b(true);
            gi9.d().b(context);
            yf9.k().a(context);
            gf9.b(context);
            ng9.d(context);
            ih9.c(context);
            xh9.c().b(context);
            df9.a().b(context);
        }
    }

    public void b(boolean z) {
        this.a = z;
    }

    public final void c(Context context) {
        zh9.c(context, "Application Context cannot be null");
    }

    public boolean d() {
        return this.a;
    }
}
