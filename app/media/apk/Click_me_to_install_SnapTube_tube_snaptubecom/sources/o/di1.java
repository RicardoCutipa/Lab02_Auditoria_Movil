package o;

import o.o57;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class di1 implements v57 {
    public static o57 b(u81 u81Var) {
        return new o57(u81Var.a() + 3600000, new o57.b(8, 4), new o57.a(true, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // o.v57
    public o57 a(u81 u81Var, JSONObject jSONObject) {
        return b(u81Var);
    }
}
