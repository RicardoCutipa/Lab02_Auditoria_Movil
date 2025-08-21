package o;

import android.content.Context;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import o.ee5;
import okhttp3.logging.HttpLoggingInterceptor;
/* loaded from: classes4.dex */
public class yf7 extends k10 {

    /* loaded from: classes4.dex */
    public class a implements r93 {
        public a() {
        }

        @Override // o.r93
        public Map a(int i) {
            return ci6.e(i);
        }
    }

    public yf7(Context context) {
        super(context);
    }

    @Override // o.k10
    public r93 e() {
        return new a();
    }

    @Override // o.k10
    public k35 h() {
        return new l35(f());
    }

    @Override // o.k10
    public ee5.a i(ee5.a aVar, k35 k35Var) {
        pf0 pf0Var = new pf0(k35Var);
        ee5.a b = super.i(aVar, k35Var).a(new qw0(f(), k35Var)).a(pf0Var).b(pf0Var);
        oe5.a(b);
        if (ProductionEnv.isLoggable()) {
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.d(HttpLoggingInterceptor.Level.BASIC);
            b.a(httpLoggingInterceptor);
        }
        return b;
    }

    @Override // o.k10
    public ee5.a j(ee5.a aVar, k35 k35Var) {
        ee5.a j = super.j(aVar, k35Var).a(new qw0(f(), k35Var)).a(new el6()).j(new he5());
        oe5.a(j);
        if (ProductionEnv.isLoggable()) {
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.d(HttpLoggingInterceptor.Level.BASIC);
            j.a(httpLoggingInterceptor);
        }
        return j;
    }
}
