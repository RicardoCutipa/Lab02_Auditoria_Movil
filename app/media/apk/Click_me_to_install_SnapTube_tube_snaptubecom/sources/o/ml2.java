package o;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import dagger.Provides;
/* loaded from: classes2.dex */
public class ml2 {
    public final rj2 a;
    public final lk2 b;
    public final b76 c;
    public final b76 d;

    public ml2(rj2 rj2Var, lk2 lk2Var, b76 b76Var, b76 b76Var2) {
        this.a = rj2Var;
        this.b = lk2Var;
        this.c = b76Var;
        this.d = b76Var2;
    }

    @Provides
    public h11 a() {
        return h11.g();
    }

    @Provides
    public rj2 b() {
        return this.a;
    }

    @Provides
    public lk2 c() {
        return this.b;
    }

    @Provides
    public b76 d() {
        return this.c;
    }

    @Provides
    public RemoteConfigManager e() {
        return RemoteConfigManager.getInstance();
    }

    @Provides
    public SessionManager f() {
        return SessionManager.getInstance();
    }

    @Provides
    public b76 g() {
        return this.d;
    }
}
