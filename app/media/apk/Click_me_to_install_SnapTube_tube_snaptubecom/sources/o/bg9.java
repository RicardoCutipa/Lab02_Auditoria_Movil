package o;

import java.util.HashSet;
import o.cg9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class bg9 implements cg9.b {
    public JSONObject a;
    public final og9 b;

    public bg9(og9 og9Var) {
        this.b = og9Var;
    }

    @Override // o.cg9.b
    public JSONObject a() {
        return this.a;
    }

    public void b(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new kh9(this, hashSet, jSONObject, j));
    }

    public void c() {
        this.b.c(new yg9(this));
    }

    public void d(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new th9(this, hashSet, jSONObject, j));
    }

    @Override // o.cg9.b
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
