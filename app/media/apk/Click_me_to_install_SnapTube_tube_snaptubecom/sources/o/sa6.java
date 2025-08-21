package o;

import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import o.di6;
/* loaded from: classes2.dex */
public final class sa6 implements o32 {
    public final ee5 a;
    public final r01 b;
    public static final a d = new a(null);
    public static final fp4 c = fp4.h("application/json; charset=utf-8");

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public sa6(r01 r01Var) {
        cr3.f(r01Var, "config");
        this.b = r01Var;
        this.a = new ee5();
    }

    @Override // o.o32
    public void a(ja4 ja4Var) {
        cr3.f(ja4Var, "entity");
        try {
            FirebasePerfOkHttpClient.execute(this.a.a(new di6.a().s(this.b.b()).k(fi6.create(c, ja4Var.toString())).b()));
        } catch (IOException e) {
            Log.e("QAEndpoint", "post fail: " + ja4Var.a(), e);
            e.printStackTrace();
        }
    }
}
