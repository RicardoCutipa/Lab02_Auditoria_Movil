package o;

import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;
/* loaded from: classes5.dex */
public final class iw3 extends AbstractJsonTreeEncoder {
    public final ArrayList f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw3(nu3 nu3Var, vu2 vu2Var) {
        super(nu3Var, vu2Var, null);
        cr3.f(nu3Var, "json");
        cr3.f(vu2Var, "nodeConsumer");
        this.f = new ArrayList();
    }

    @Override // o.n05
    public String e0(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return String.valueOf(i);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public kotlinx.serialization.json.b v0() {
        return new kotlinx.serialization.json.a(this.f);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void w0(String str, kotlinx.serialization.json.b bVar) {
        cr3.f(str, "key");
        cr3.f(bVar, "element");
        this.f.add(Integer.parseInt(str), bVar);
    }
}
