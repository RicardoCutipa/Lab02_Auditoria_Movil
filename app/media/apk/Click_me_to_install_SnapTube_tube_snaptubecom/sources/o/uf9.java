package o;

import java.util.HashSet;
import o.vf9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class uf9 implements vf9.b {
    public JSONObject a;
    public final jg9 b;

    public uf9(jg9 jg9Var) {
        this.b = jg9Var;
    }

    @Override // o.vf9.b
    public JSONObject a() {
        return this.a;
    }

    public void b(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new nh9(this, hashSet, jSONObject, j));
    }

    public void c() {
        this.b.c(new dh9(this));
    }

    public void d(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new wh9(this, hashSet, jSONObject, j));
    }

    @Override // o.vf9.b
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
