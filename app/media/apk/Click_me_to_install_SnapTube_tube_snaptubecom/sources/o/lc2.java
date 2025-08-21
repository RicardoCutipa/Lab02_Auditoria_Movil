package o;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class lc2 extends AsyncTask {
    public String a;
    public final nc2 b;
    public int e;
    public int f;
    public rc2 i;
    public int c = 0;
    public int d = 1;
    public final Object h = new Object();
    public int g = 0;

    /* loaded from: classes3.dex */
    public class a implements sc2 {
        public a() {
        }

        @Override // o.sc2
        public void a(rc2 rc2Var) {
            synchronized (lc2.this.h) {
                try {
                    if (rc2Var.l().b()) {
                        lc2.this.b.onSuccess("Success");
                    } else if (rc2Var.l().a()) {
                        lc2.this.b.onFailure(rc2Var.h());
                    }
                    lc2 lc2Var = lc2.this;
                    lc2Var.g = lc2Var.f;
                    lc2.this.b.a(true);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements xn7 {
        public final /* synthetic */ long a;

        public b(long j) {
            this.a = j;
        }

        @Override // o.xn7
        public void a(wn7 wn7Var) {
            double min = Math.min((wn7Var.a() / this.a) / 1.2d, 1.0d);
            nc2 nc2Var = lc2.this.b;
            nc2Var.c(min + "");
        }
    }

    public lc2(String str, nc2 nc2Var) {
        int i = 1 + 1;
        this.e = i;
        this.f = i + 1;
        this.a = str;
        this.b = nc2Var;
    }

    public void e() {
        synchronized (this.h) {
            try {
                qi8.b(this);
                rc2 rc2Var = this.i;
                if (rc2Var != null) {
                    rc2Var.e();
                }
                this.g = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: f */
    public ov0 doInBackground(Void... voidArr) {
        String g = g(this.a);
        if (TextUtils.isEmpty(g)) {
            this.b.onFailure("input file is null");
            this.b.a(false);
            return new ov0(false, "");
        }
        this.i = oc2.b(this.a, new a(), null, new b(new File(g).length()));
        return new ov0(true, "");
    }

    public final String g(String str) {
        Matcher matcher = Pattern.compile("-i \"(.*?)\"").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public boolean h() {
        int i = this.g;
        if (i != this.f && i != this.c) {
            return false;
        }
        return true;
    }

    @Override // android.os.AsyncTask
    /* renamed from: i */
    public void onCancelled(ov0 ov0Var) {
        this.g = this.c;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        this.b.onStart();
        this.g = this.d;
    }

    @Override // android.os.AsyncTask
    /* renamed from: j */
    public void onPostExecute(ov0 ov0Var) {
    }

    @Override // android.os.AsyncTask
    /* renamed from: k */
    public void onProgressUpdate(String... strArr) {
    }
}
