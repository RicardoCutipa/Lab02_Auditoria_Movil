package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.JsonObject;
/* loaded from: classes5.dex */
public final class kw3 extends gw3 {
    public String g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw3(nu3 nu3Var, vu2 vu2Var) {
        super(nu3Var, vu2Var);
        cr3.f(nu3Var, "json");
        cr3.f(vu2Var, "nodeConsumer");
        this.h = true;
    }

    @Override // o.gw3, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public kotlinx.serialization.json.b v0() {
        return new JsonObject(x0());
    }

    @Override // o.gw3, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void w0(String str, kotlinx.serialization.json.b bVar) {
        cr3.f(str, "key");
        cr3.f(bVar, "element");
        if (this.h) {
            if (bVar instanceof kotlinx.serialization.json.c) {
                this.g = ((kotlinx.serialization.json.c) bVar).a();
                this.h = false;
                return;
            } else if (!(bVar instanceof JsonObject)) {
                if (bVar instanceof kotlinx.serialization.json.a) {
                    throw fv3.d(pu3.a.getDescriptor());
                }
                throw new NoWhenBranchMatchedException();
            } else {
                throw fv3.d(pv3.a.getDescriptor());
            }
        }
        Map x0 = x0();
        String str2 = this.g;
        if (str2 == null) {
            cr3.w(Format.Fields.TAG);
            str2 = null;
        }
        x0.put(str2, bVar);
        this.h = true;
    }
}
