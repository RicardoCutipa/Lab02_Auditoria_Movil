package o;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class eu3 {
    public Map a = new HashMap();

    /* loaded from: classes4.dex */
    public static class b extends s40 {
        public List d;

        public b() {
            this.d = new LinkedList();
        }

        @Override // o.s40
        public void a(String str, String str2, JSONObject jSONObject, String str3, nb3 nb3Var) {
            for (s40 s40Var : this.d) {
                if (s40Var.b(str2) != null) {
                    s40Var.a(str, str2, jSONObject, str3, nb3Var);
                    return;
                }
            }
            nb3Var.a(str3, false, "action not found", true);
        }

        @Override // o.s40
        public void c() {
            for (s40 s40Var : this.d) {
                s40Var.c();
            }
        }

        @Override // o.s40
        public void e() {
            for (s40 s40Var : this.d) {
                s40Var.e();
            }
        }

        public void f(s40 s40Var) {
            this.d.add(s40Var);
        }
    }

    public void a(String str, String str2, String str3, String str4, nb3 nb3Var) {
        try {
            JSONObject jSONObject = new JSONObject(str3);
            s40 s40Var = (s40) this.a.get(str);
            if (s40Var == null) {
                nb3Var.a(str4, false, "service not found", true);
                return;
            }
            try {
                s40Var.a(str, str2, jSONObject, str4, nb3Var);
            } catch (Exception e) {
                nb3Var.a(str4, false, "service exception: " + e.getMessage(), true);
            }
        } catch (JSONException e2) {
            nb3Var.a(str4, false, "parse parameters failed: " + e2.getMessage(), true);
            Log.e("js", "parse parameters failed", e2);
        }
    }

    public void b(Context context, oa3 oa3Var, Handler handler) {
        d("extractor", new rb2(oa3Var, handler));
        d("http", new f73());
    }

    public void c() {
        for (s40 s40Var : this.a.values()) {
            s40Var.c();
        }
        this.a.clear();
    }

    public void d(String str, s40 s40Var) {
        b bVar = (b) this.a.get(str);
        if (bVar == null) {
            bVar = new b();
            this.a.put(str, bVar);
        }
        bVar.f(s40Var);
    }

    public void e() {
        for (s40 s40Var : this.a.values()) {
            s40Var.e();
        }
    }
}
