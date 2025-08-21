package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class m99 extends s40 {
    public final IYouTubeDataAdapter d;
    public final b03 e;
    public Map f;
    public final j4 g;

    /* loaded from: classes4.dex */
    public class a implements j4 {
        public a() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            try {
                nb3Var.a(str2, true, m99.this.g(jSONObject.getString("method"), jSONObject.getJSONArray("args")), true);
            } catch (Throwable th) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", th.getMessage());
                jSONObject2.put("type", th.getClass().getSimpleName());
                nb3Var.a(str2, false, jSONObject2.toString(), true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public String a;
        public Method b;
        public Class[] c;

        public static b b(Method method) {
            b bVar = new b();
            bVar.b = method;
            bVar.a = method.getName();
            bVar.c = method.getParameterTypes();
            return bVar;
        }

        public String c() {
            return this.a;
        }

        public Class[] d() {
            return this.c;
        }
    }

    public m99(IYouTubeDataAdapter iYouTubeDataAdapter, b03 b03Var) {
        super(Executors.newCachedThreadPool());
        this.f = new HashMap();
        a aVar = new a();
        this.g = aVar;
        this.d = iYouTubeDataAdapter;
        this.e = b03Var;
        d("invoke", aVar);
        for (Method method : IYouTubeDataAdapter.class.getMethods()) {
            b b2 = b.b(method);
            this.f.put(b2.c(), b2);
        }
    }

    public final String g(String str, JSONArray jSONArray) {
        b bVar = (b) this.f.get(str);
        if (bVar != null) {
            if (bVar.d().length == jSONArray.length()) {
                Object[] objArr = new Object[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    objArr[i] = this.e.k(jSONArray.getString(i), bVar.d()[i]);
                }
                return this.e.x(bVar.b.invoke(this.d, objArr));
            }
            throw new NoSuchMethodException("Method " + str + " parameters length not match");
        }
        throw new NoSuchMethodException("Method " + str + " not found");
    }
}
