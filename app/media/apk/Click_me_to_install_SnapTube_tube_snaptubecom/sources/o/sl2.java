package o;

import com.google.firebase.perf.session.SessionManager;
/* loaded from: classes2.dex */
public final class sl2 implements a76 {
    public final ml2 a;

    public sl2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static sl2 a(ml2 ml2Var) {
        return new sl2(ml2Var);
    }

    public static SessionManager c(ml2 ml2Var) {
        return (SessionManager) d26.c(ml2Var.f(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public SessionManager get() {
        return c(this.a);
    }
}
