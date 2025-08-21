package o;

import org.apache.http.HttpHost;
/* loaded from: classes3.dex */
public class zf7 {
    public m66 a;
    public boolean b = true;
    public String c;
    public HttpHost d;

    public zf7(String str) {
        this.c = str;
    }

    public Object a(dk dkVar) {
        return b().d(dkVar);
    }

    public final synchronized m66 b() {
        try {
            if (this.a == null) {
                m66 m66Var = new m66(this.c);
                this.a = m66Var;
                HttpHost httpHost = this.d;
                if (httpHost != null) {
                    m66Var.f(httpHost);
                }
                if (this.b) {
                    this.a.h();
                } else {
                    this.a.g();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
