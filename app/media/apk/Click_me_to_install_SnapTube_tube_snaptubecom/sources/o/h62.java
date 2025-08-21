package o;

import o.gk6;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes5.dex */
public interface h62 {
    zc7 a(di6 di6Var, long j);

    RealConnection b();

    bi7 c(gk6 gk6Var);

    void cancel();

    void d(di6 di6Var);

    long e(gk6 gk6Var);

    void finishRequest();

    void flushRequest();

    gk6.a readResponseHeaders(boolean z);
}
