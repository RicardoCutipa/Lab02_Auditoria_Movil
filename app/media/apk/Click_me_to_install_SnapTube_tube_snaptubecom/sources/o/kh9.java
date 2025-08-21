package o;

import java.util.HashSet;
import o.cg9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class kh9 extends if9 {
    public kh9(cg9.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    @Override // o.cg9, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        e(str);
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    /* renamed from: d */
    public String doInBackground(Object... objArr) {
        return this.d.toString();
    }

    public final void e(String str) {
        lg9 e = lg9.e();
        if (e != null) {
            for (bf9 bf9Var : e.c()) {
                if (this.c.contains(bf9Var.v())) {
                    bf9Var.w().e(str, this.e);
                }
            }
        }
    }
}
