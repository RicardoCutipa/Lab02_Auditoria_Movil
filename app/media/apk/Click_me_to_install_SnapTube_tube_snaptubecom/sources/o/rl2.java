package o;

import com.google.firebase.perf.config.RemoteConfigManager;
/* loaded from: classes2.dex */
public final class rl2 implements a76 {
    public final ml2 a;

    public rl2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static rl2 a(ml2 ml2Var) {
        return new rl2(ml2Var);
    }

    public static RemoteConfigManager c(ml2 ml2Var) {
        return (RemoteConfigManager) d26.c(ml2Var.e(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public RemoteConfigManager get() {
        return c(this.a);
    }
}
