package o;
/* loaded from: classes4.dex */
public final class ae8 implements m24 {
    public final rx.c a;
    public final Object b;

    public ae8(rx.c cVar, Object obj) {
        this.a = cVar;
        this.b = obj;
    }

    @Override // o.pu2
    /* renamed from: a */
    public rx.c call(rx.c cVar) {
        return cVar.D0(xw7.b(this.a, this.b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ae8.class != obj.getClass()) {
            return false;
        }
        ae8 ae8Var = (ae8) obj;
        if (!this.a.equals(ae8Var.a)) {
            return false;
        }
        return this.b.equals(ae8Var.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "UntilEventObservableTransformer{lifecycle=" + this.a + ", event=" + this.b + '}';
    }
}
