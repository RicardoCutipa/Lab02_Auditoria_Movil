package o;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
/* loaded from: classes2.dex */
public final class ul2 implements a76 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;
    public final a76 f;
    public final a76 g;

    public ul2(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6, a76 a76Var7) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
        this.e = a76Var5;
        this.f = a76Var6;
        this.g = a76Var7;
    }

    public static ul2 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6, a76 a76Var7) {
        return new ul2(a76Var, a76Var2, a76Var3, a76Var4, a76Var5, a76Var6, a76Var7);
    }

    public static FirebasePerformance c(rj2 rj2Var, b76 b76Var, lk2 lk2Var, b76 b76Var2, RemoteConfigManager remoteConfigManager, h11 h11Var, SessionManager sessionManager) {
        return new FirebasePerformance(rj2Var, b76Var, lk2Var, b76Var2, remoteConfigManager, h11Var, sessionManager);
    }

    @Override // o.a76
    /* renamed from: b */
    public FirebasePerformance get() {
        return c((rj2) this.a.get(), (b76) this.b.get(), (lk2) this.c.get(), (b76) this.d.get(), (RemoteConfigManager) this.e.get(), (h11) this.f.get(), (SessionManager) this.g.get());
    }
}
