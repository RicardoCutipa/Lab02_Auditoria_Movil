package o;

import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;
/* loaded from: classes5.dex */
public final class uv3 extends AbstractJsonTreeEncoder {
    public kotlinx.serialization.json.b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv3(nu3 nu3Var, vu2 vu2Var) {
        super(nu3Var, vu2Var, null);
        cr3.f(nu3Var, "json");
        cr3.f(vu2Var, "nodeConsumer");
        c0("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public kotlinx.serialization.json.b v0() {
        kotlinx.serialization.json.b bVar = this.f;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void w0(String str, kotlinx.serialization.json.b bVar) {
        cr3.f(str, "key");
        cr3.f(bVar, "element");
        if (str == "primitive") {
            if (this.f == null) {
                this.f = bVar;
                return;
            }
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
        }
        throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
    }
}
