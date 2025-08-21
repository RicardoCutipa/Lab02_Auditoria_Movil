package o;

import android.content.Context;
import java.util.Date;
import o.ah9;
/* loaded from: classes2.dex */
public class ue9 implements ah9.a {
    public static ue9 f = new ue9(new ah9());
    public vh9 a = new vh9();
    public Date b;
    public boolean c;
    public ah9 d;
    public boolean e;

    public ue9(ah9 ah9Var) {
        this.d = ah9Var;
    }

    public static ue9 a() {
        return f;
    }

    public void b(Context context) {
        if (!this.c) {
            this.d.a(context);
            this.d.b(this);
            this.d.i();
            this.e = this.d.g();
            this.c = true;
        }
    }

    public Date c() {
        Date date = this.b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public final void d() {
        if (this.c && this.b != null) {
            for (se9 se9Var : qg9.e().a()) {
                se9Var.p().e(c());
            }
        }
    }

    public void e() {
        Date a = this.a.a();
        Date date = this.b;
        if (date == null || a.after(date)) {
            this.b = a;
            d();
        }
    }

    @Override // o.ah9.a
    public void a(boolean z) {
        if (!this.e && z) {
            e();
        }
        this.e = z;
    }
}
