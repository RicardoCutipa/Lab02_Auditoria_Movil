package o;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;
/* loaded from: classes5.dex */
public class gw3 extends AbstractJsonTreeEncoder {
    public final Map f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw3(nu3 nu3Var, vu2 vu2Var) {
        super(nu3Var, vu2Var, null);
        cr3.f(nu3Var, "json");
        cr3.f(vu2Var, "nodeConsumer");
        this.f = new LinkedHashMap();
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public kotlinx.serialization.json.b v0() {
        return new JsonObject(this.f);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void w0(String str, kotlinx.serialization.json.b bVar) {
        cr3.f(str, "key");
        cr3.f(bVar, "element");
        this.f.put(str, bVar);
    }

    public final Map x0() {
        return this.f;
    }

    @Override // o.ww7, o.sz0
    public void z(j37 j37Var, int i, t37 t37Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(t37Var, "serializer");
        if (obj != null || this.d.f()) {
            super.z(j37Var, i, t37Var, obj);
        }
    }
}
