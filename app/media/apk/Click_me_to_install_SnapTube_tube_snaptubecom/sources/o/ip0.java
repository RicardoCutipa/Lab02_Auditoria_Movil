package o;
/* loaded from: classes5.dex */
public final class ip0 implements a47 {
    public final vu2 a;
    public final a b;

    /* loaded from: classes5.dex */
    public static final class a extends ClassValue {
        public a() {
        }

        /* renamed from: a */
        public jf0 computeValue(Class cls) {
            cr3.f(cls, "type");
            return new jf0((ux3) ip0.this.a.invoke(bx3.c(cls)));
        }
    }

    public ip0(vu2 vu2Var) {
        cr3.f(vu2Var, "compute");
        this.a = vu2Var;
        this.b = c();
    }

    @Override // o.a47
    public ux3 a(ex3 ex3Var) {
        Object obj;
        cr3.f(ex3Var, "key");
        obj = this.b.get(bx3.a(ex3Var));
        return ((jf0) obj).a;
    }

    public final a c() {
        return new a();
    }
}
