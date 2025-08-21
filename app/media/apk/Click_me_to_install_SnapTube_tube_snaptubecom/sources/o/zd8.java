package o;
/* loaded from: classes4.dex */
public final class zd8 implements m24 {
    public final rx.c a;
    public final pu2 b;

    public zd8(rx.c cVar, pu2 pu2Var) {
        this.a = cVar;
        this.b = pu2Var;
    }

    @Override // o.pu2
    /* renamed from: a */
    public rx.c call(rx.c cVar) {
        return cVar.D0(xw7.a(this.a, this.b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zd8.class != obj.getClass()) {
            return false;
        }
        zd8 zd8Var = (zd8) obj;
        if (!this.a.equals(zd8Var.a)) {
            return false;
        }
        return this.b.equals(zd8Var.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "UntilCorrespondingEventObservableTransformer{sharedLifecycle=" + this.a + ", correspondingEvents=" + this.b + '}';
    }
}
