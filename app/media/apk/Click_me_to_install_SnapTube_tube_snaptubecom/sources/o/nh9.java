package o;

import java.util.HashSet;
import o.vf9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class nh9 extends ze9 {
    public nh9(vf9.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    @Override // o.vf9, android.os.AsyncTask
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
        qg9 e = qg9.e();
        if (e != null) {
            for (se9 se9Var : e.c()) {
                if (this.c.contains(se9Var.o())) {
                    se9Var.p().d(str, this.e);
                }
            }
        }
    }
}
