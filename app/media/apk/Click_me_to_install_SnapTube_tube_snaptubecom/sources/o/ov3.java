package o;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.JsonObject;
/* loaded from: classes5.dex */
public final class ov3 {
    public final Map a = new LinkedHashMap();

    public final JsonObject a() {
        return new JsonObject(this.a);
    }

    public final kotlinx.serialization.json.b b(String str, kotlinx.serialization.json.b bVar) {
        cr3.f(str, "key");
        cr3.f(bVar, "element");
        return (kotlinx.serialization.json.b) this.a.put(str, bVar);
    }
}
