package o;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public class mr3 {
    public int a;
    public String b;
    public String c;
    public JSONObject d;
    public sw5 e;

    public JSONObject a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public void d(JSONObject jSONObject) {
        this.d = jSONObject;
    }

    public void e(sw5 sw5Var) {
        this.e = sw5Var;
    }

    public void f(String str) {
        this.b = str;
    }

    public String toString() {
        String str;
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = "";
        }
        return String.format("tag[%s]type[%d];key[%s];content[%s]", this.b, Integer.valueOf(this.a), this.c, str);
    }
}
