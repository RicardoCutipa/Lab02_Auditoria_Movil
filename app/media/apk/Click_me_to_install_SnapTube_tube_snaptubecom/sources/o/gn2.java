package o;
/* loaded from: classes2.dex */
public final class gn2 {
    public static final oh d = oh.e();
    public final String a;
    public final b76 b;
    public n88 c;

    public gn2(b76 b76Var, String str) {
        this.a = str;
        this.b = b76Var;
    }

    public final boolean a() {
        if (this.c == null) {
            q88 q88Var = (q88) this.b.get();
            if (q88Var != null) {
                this.c = q88Var.a(this.a, com.google.firebase.perf.v1.g.class, k32.b("proto"), new a88() { // from class: o.fn2
                    @Override // o.a88
                    public final Object apply(Object obj) {
                        return ((com.google.firebase.perf.v1.g) obj).toByteArray();
                    }
                });
            } else {
                d.j("Flg TransportFactory is not available at the moment");
            }
        }
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public void b(com.google.firebase.perf.v1.g gVar) {
        if (!a()) {
            d.j("Unable to dispatch event because Flg Transport is not available");
        } else {
            this.c.a(o42.d(gVar));
        }
    }
}
