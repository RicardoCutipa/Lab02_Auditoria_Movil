package o;

import android.content.Context;
import com.snaptube.account.AccountUtil;
import com.snaptube.account.entity.LoginUserInfo;
import com.snaptube.util.ProductionEnv;
import o.ih3;
/* loaded from: classes3.dex */
public class wg8 implements ih3 {
    public int a = 1000;
    public final Context b;
    public LoginUserInfo c;
    public ix0 d;
    public t69 e;
    public boolean f;

    public wg8(Context context) {
        this.b = context;
    }

    @Override // o.ih3
    public void a(t69 t69Var) {
        this.e = t69Var;
        u69.b(this.b, t69Var);
    }

    @Override // o.ih3
    public boolean b() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    @Override // o.ih3
    public ih3.b c() {
        LoginUserInfo g = g();
        if (g == null || !g.isProfileCompleted()) {
            return null;
        }
        ix0 ix0Var = this.d;
        if (ix0Var != null) {
            return ix0Var;
        }
        ix0 ix0Var2 = new ix0(g);
        this.d = ix0Var2;
        return ix0Var2;
    }

    @Override // o.ih3
    public boolean d() {
        if (f() == null && !AccountUtil.d()) {
            return false;
        }
        return true;
    }

    @Override // o.ih3
    public boolean e() {
        if (f() == null && !AccountUtil.f()) {
            return false;
        }
        return true;
    }

    @Override // o.ih3
    public t69 f() {
        t69 t69Var = this.e;
        if (t69Var != null) {
            return t69Var;
        }
        t69 a = u69.a(this.b);
        this.e = a;
        return a;
    }

    public final synchronized LoginUserInfo g() {
        if (this.f) {
            return this.c;
        }
        this.c = ug8.a(this.b);
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("account", "restore user -> " + this.c);
        }
        this.f = true;
        return this.c;
    }
}
