package o;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class kw0 extends s40 {
    public Context d;
    public oa3 e;
    public final j4 f;

    /* loaded from: classes4.dex */
    public class a implements j4 {
        public a() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            String string = jSONObject.getString("url");
            if (kw0.this.e == null) {
                nb3Var.a(str2, false, "site not supported", true);
                return;
            }
            String str3 = null;
            try {
                JSONObject injectionCode = kw0.this.e.getInjectionCode(string);
                if (injectionCode != null) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(injectionCode);
                    str3 = jSONArray.toString();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(str3)) {
                nb3Var.a(str2, true, str3, true);
            } else {
                nb3Var.a(str2, false, "failed to get inject code", true);
            }
        }
    }

    public kw0(Context context, oa3 oa3Var) {
        super(Executors.newCachedThreadPool());
        a aVar = new a();
        this.f = aVar;
        this.d = context;
        this.e = oa3Var;
        d("injectJs", aVar);
    }
}
