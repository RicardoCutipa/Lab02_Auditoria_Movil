package o;

import java.util.List;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public class pm extends f38 {
    public n93 d;
    public List e;
    public wr6 f = new a();

    /* loaded from: classes5.dex */
    public class a implements wr6 {
        public a() {
        }

        @Override // o.wr6
        public void a(JunkInfo junkInfo) {
            pm.this.d.c(junkInfo);
        }

        @Override // o.wr6
        public void b(float f) {
            pm.this.d.b(f);
        }
    }

    public pm(n93 n93Var) {
        this.d = n93Var;
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: b */
    public Void doInBackground(Void... voidArr) {
        this.d.d();
        if (isCancelled()) {
            this.d.onCancel();
            return null;
        }
        this.e = xr6.h(false, this.f, this);
        wr6 wr6Var = this.f;
        if (wr6Var != null) {
            wr6Var.b(1.0f);
        }
        return null;
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Void r2) {
        super.onPostExecute(r2);
        this.d.a(this.e);
    }

    @Override // o.f38
    public void d() {
        this.d.e();
    }

    @Override // android.os.AsyncTask
    /* renamed from: h */
    public void onCancelled(Void r1) {
        super.onCancelled(r1);
        n93 n93Var = this.d;
        if (n93Var != null) {
            n93Var.onCancel();
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: i */
    public void onProgressUpdate(Void... voidArr) {
        super.onProgressUpdate(voidArr);
    }

    @Override // o.f38, android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
    }
}
