package o;

import com.snaptube.premium.LoginState;
import net.pubnative.mediation.broadcast.MediationEventBus;
/* loaded from: classes4.dex */
public final class qa2 implements sb4 {
    public static final qa2 a = new qa2();
    public static sb4 b;

    @Override // o.sb4
    public LoginState a() {
        LoginState a2;
        sb4 sb4Var = b;
        if (sb4Var == null || (a2 = sb4Var.a()) == null) {
            return LoginState.NOT_LOGIN;
        }
        return a2;
    }

    @Override // o.sb4
    public LoginState b() {
        LoginState b2;
        sb4 sb4Var = b;
        if (sb4Var == null || (b2 = sb4Var.b()) == null) {
            return LoginState.NOT_LOGIN;
        }
        return b2;
    }

    public final void c(sb4 sb4Var) {
        cr3.f(sb4Var, MediationEventBus.PARAM_PROVIDER);
        if (b != null) {
            return;
        }
        b = sb4Var;
    }
}
