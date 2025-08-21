package o;

import android.content.Context;
import java.util.Date;
import o.vg9;
/* loaded from: classes2.dex */
public class df9 implements vg9.a {
    public static df9 f = new df9(new vg9());
    public sh9 a = new sh9();
    public Date b;
    public boolean c;
    public vg9 d;
    public boolean e;

    public df9(vg9 vg9Var) {
        this.d = vg9Var;
    }

    public static df9 a() {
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
            for (bf9 bf9Var : lg9.e().a()) {
                bf9Var.w().g(c());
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

    @Override // o.vg9.a
    public void a(boolean z) {
        if (!this.e && z) {
            e();
        }
        this.e = z;
    }
}
