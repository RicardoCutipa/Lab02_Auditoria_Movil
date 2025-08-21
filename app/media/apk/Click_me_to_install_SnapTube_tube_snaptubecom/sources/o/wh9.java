package o;

import android.text.TextUtils;
import java.util.HashSet;
import o.vf9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class wh9 extends ze9 {
    public wh9(vf9.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    private void e(String str) {
        qg9 e = qg9.e();
        if (e != null) {
            for (se9 se9Var : e.c()) {
                if (this.c.contains(se9Var.o())) {
                    se9Var.p().m(str, this.e);
                }
            }
        }
    }

    @Override // o.vf9, android.os.AsyncTask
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
        if (sg9.v(this.d, this.b.a())) {
            return null;
        }
        this.b.a(this.d);
        return this.d.toString();
    }
}
