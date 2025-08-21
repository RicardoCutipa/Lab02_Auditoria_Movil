package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes5.dex */
public final class tv3 extends o0 {
    public final kotlinx.serialization.json.c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv3(nu3 nu3Var, kotlinx.serialization.json.c cVar) {
        super(nu3Var, cVar, null);
        cr3.f(nu3Var, "json");
        cr3.f(cVar, "value");
        this.f = cVar;
        Z("primitive");
    }

    @Override // o.o0
    public kotlinx.serialization.json.b g0(String str) {
        cr3.f(str, Format.Fields.TAG);
        if (str == "primitive") {
            return v0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    }

    @Override // o.qz0
    public int k(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return 0;
    }

    @Override // o.o0
    /* renamed from: x0 */
    public kotlinx.serialization.json.c v0() {
        return this.f;
    }
}
