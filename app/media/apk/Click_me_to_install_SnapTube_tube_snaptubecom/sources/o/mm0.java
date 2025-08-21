package o;
/* loaded from: classes3.dex */
public final /* synthetic */ class mm0 implements rd5, uv2 {
    public final /* synthetic */ vu2 a;

    public mm0(vu2 vu2Var) {
        cr3.f(vu2Var, "function");
        this.a = vu2Var;
    }

    @Override // o.uv2
    public final mv2 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rd5) || !(obj instanceof uv2)) {
            return false;
        }
        return cr3.a(a(), ((uv2) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // o.rd5
    public final /* synthetic */ void onChanged(Object obj) {
        this.a.invoke(obj);
    }
}
