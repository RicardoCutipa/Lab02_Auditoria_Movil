package o;

import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class w42 implements zg3 {
    public final ta6 a;

    public w42(ta6 ta6Var) {
        cr3.f(ta6Var, "inspector");
        this.a = ta6Var;
    }

    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            this.a.c(ja4.c.a(str, jSONObject));
        }
    }
}
