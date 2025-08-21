package o;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
/* loaded from: classes4.dex */
public abstract class u63 implements dk {
    public final h73 a;
    public final u46 b;
    public HttpUriRequest c;

    public u63(h73 h73Var, u46 u46Var) {
        this.a = h73Var;
        this.b = u46Var;
    }

    @Override // o.dk
    public HttpUriRequest a() {
        if (this.c == null) {
            this.c = this.a.build();
        }
        return this.c;
    }

    @Override // o.dk
    public Object b(HttpResponse httpResponse) {
        return this.b.process(httpResponse);
    }

    public h73 c() {
        return this.a;
    }

    public HttpUriRequest d() {
        HttpUriRequest build = this.a.build();
        this.c = build;
        return build;
    }
}
