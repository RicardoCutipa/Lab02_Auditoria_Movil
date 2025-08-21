package o;

import android.text.TextUtils;
import java.util.HashSet;
import o.cg9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class th9 extends if9 {
    public th9(cg9.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    private void e(String str) {
        lg9 e = lg9.e();
        if (e != null) {
            for (bf9 bf9Var : e.c()) {
                if (this.c.contains(bf9Var.v())) {
                    bf9Var.w().p(str, this.e);
                }
            }
        }
    }

    @Override // o.cg9, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            e(str);
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    /* renamed from: d */
    public String doInBackground(Object... objArr) {
        if (ng9.u(this.d, this.b.a())) {
            return null;
        }
        this.b.a(this.d);
        return this.d.toString();
    }
}
