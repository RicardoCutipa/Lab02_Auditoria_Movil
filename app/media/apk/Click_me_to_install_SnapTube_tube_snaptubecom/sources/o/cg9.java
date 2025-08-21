package o;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class cg9 extends AsyncTask {
    public a a;
    public final b b;

    /* loaded from: classes2.dex */
    public interface a {
        void a(cg9 cg9Var);
    }

    /* loaded from: classes2.dex */
    public interface b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public cg9(b bVar) {
        this.b = bVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void b(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }

    public void c(a aVar) {
        this.a = aVar;
    }
}
