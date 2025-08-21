package o;

import java.util.concurrent.TimeUnit;
import o.gf0;
import o.iq3;
/* loaded from: classes3.dex */
public class hf0 implements iq3 {
    public static final gf0 b = new gf0.a().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();
    public final k35 a;

    public hf0(k35 k35Var) {
        this.a = k35Var;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        try {
            if (this.a.isConnected()) {
                return aVar.a(aVar.request());
            }
            return aVar.a(aVar.request().i().c(b).b());
        } catch (Exception unused) {
            return aVar.a(aVar.request());
        }
    }
}
