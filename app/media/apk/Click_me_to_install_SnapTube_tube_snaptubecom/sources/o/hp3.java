package o;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
/* loaded from: classes2.dex */
public class hp3 implements kg0 {
    public final kg0 a;
    public final q35 b;
    public final Timer c;
    public final long d;

    public hp3(kg0 kg0Var, b98 b98Var, Timer timer, long j) {
        this.a = kg0Var;
        this.b = q35.c(b98Var);
        this.d = j;
        this.c = timer;
    }

    @Override // o.kg0
    public void onFailure(ig0 ig0Var, IOException iOException) {
        di6 request = ig0Var.request();
        if (request != null) {
            m73 k = request.k();
            if (k != null) {
                this.b.F(k.y().toString());
            }
            if (request.h() != null) {
                this.b.n(request.h());
            }
        }
        this.b.z(this.d);
        this.b.D(this.c.c());
        r35.d(this.b);
        this.a.onFailure(ig0Var, iOException);
    }

    @Override // o.kg0
    public void onResponse(ig0 ig0Var, gk6 gk6Var) {
        FirebasePerfOkHttpClient.a(gk6Var, this.b, this.d, this.c.c());
        this.a.onResponse(ig0Var, gk6Var);
    }
}
