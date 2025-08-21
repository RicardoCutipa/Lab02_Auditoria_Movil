package o;

import android.os.AsyncTask;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public abstract class f38 extends AsyncTask {
    public static final Long c = 60L;
    public boolean a = true;
    public long b = c.longValue();

    /* loaded from: classes5.dex */
    public class a implements l31 {
        public a() {
        }

        @Override // o.l31
        /* renamed from: a */
        public void accept(Long l) {
            if (f38.this.a) {
                f38.this.d();
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements l31 {
        public b() {
        }

        @Override // o.l31
        /* renamed from: a */
        public void accept(Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: b */
    public Void doInBackground(Void... voidArr) {
        return null;
    }

    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Void r1) {
        super.onPostExecute(r1);
        this.a = false;
    }

    public abstract void d();

    public void e(boolean z) {
        this.a = z;
    }

    public void f(long j) {
        this.b = j;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        this.a = false;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        this.a = true;
        vc5.D(this.b, TimeUnit.SECONDS).x(new a(), new b());
    }
}
