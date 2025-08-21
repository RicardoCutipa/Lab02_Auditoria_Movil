package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public interface iq3 {

    /* loaded from: classes5.dex */
    public interface a {
        gk6 a(di6 di6Var);

        ig0 call();

        n21 connection();

        di6 request();

        a withConnectTimeout(int i, TimeUnit timeUnit);

        a withReadTimeout(int i, TimeUnit timeUnit);

        a withWriteTimeout(int i, TimeUnit timeUnit);
    }

    gk6 intercept(a aVar);
}
