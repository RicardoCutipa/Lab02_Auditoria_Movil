package o;

import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
/* loaded from: classes3.dex */
public final class qh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public qh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static qh8 a(bh8 bh8Var, a76 a76Var) {
        return new qh8(bh8Var, a76Var);
    }

    public static IYTWebViewSignInPlugin c(bh8 bh8Var, w79 w79Var) {
        return (IYTWebViewSignInPlugin) d26.d(bh8Var.z(w79Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public IYTWebViewSignInPlugin get() {
        return c(this.a, (w79) this.b.get());
    }
}
