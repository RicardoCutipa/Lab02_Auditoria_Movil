package o;
/* loaded from: classes2.dex */
public final class gl2 extends bo5 {
    public final com.google.firebase.perf.v1.f a;

    public gl2(com.google.firebase.perf.v1.f fVar) {
        this.a = fVar;
    }

    @Override // o.bo5
    public boolean c() {
        if (this.a.u() && (this.a.q() > 0 || this.a.p() > 0 || (this.a.t() && this.a.s().l()))) {
            return true;
        }
        return false;
    }
}
