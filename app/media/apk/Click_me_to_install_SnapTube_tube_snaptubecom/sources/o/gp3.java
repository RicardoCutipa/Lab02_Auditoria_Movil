package o;

import com.google.firebase.perf.util.Timer;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
/* loaded from: classes2.dex */
public class gp3 implements ResponseHandler {
    public final ResponseHandler a;
    public final Timer b;
    public final q35 c;

    public gp3(ResponseHandler responseHandler, Timer timer, q35 q35Var) {
        this.a = responseHandler;
        this.b = timer;
        this.c = q35Var;
    }

    public Object handleResponse(HttpResponse httpResponse) {
        this.c.D(this.b.c());
        this.c.p(httpResponse.getStatusLine().getStatusCode());
        Long a = r35.a(httpResponse);
        if (a != null) {
            this.c.B(a.longValue());
        }
        String b = r35.b(httpResponse);
        if (b != null) {
            this.c.A(b);
        }
        this.c.b();
        return this.a.handleResponse(httpResponse);
    }
}
