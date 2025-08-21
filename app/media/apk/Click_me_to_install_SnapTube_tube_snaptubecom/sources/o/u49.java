package o;

import android.content.Context;
import androidx.core.os.BuildCompat;
import androidx.work.ListenableWorker;
/* loaded from: classes.dex */
public class u49 implements Runnable {
    public static final String g = gb4.f("WorkForegroundRunnable");
    public final j57 a = j57.t();
    public final Context b;
    public final p59 c;
    public final ListenableWorker d;
    public final pp2 e;
    public final rx7 f;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ j57 a;

        public a(j57 j57Var) {
            this.a = j57Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.r(u49.this.d.getForegroundInfoAsync());
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public final /* synthetic */ j57 a;

        public b(j57 j57Var) {
            this.a = j57Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                mp2 mp2Var = (mp2) this.a.get();
                if (mp2Var != null) {
                    gb4.c().a(u49.g, String.format("Updating notification for %s", u49.this.c.c), new Throwable[0]);
                    u49.this.d.setRunInForeground(true);
                    u49 u49Var = u49.this;
                    u49Var.a.r(u49Var.e.a(u49Var.b, u49Var.d.getId(), mp2Var));
                    return;
                }
                throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", u49.this.c.c));
            } catch (Throwable th) {
                u49.this.a.q(th);
            }
        }
    }

    public u49(Context context, p59 p59Var, ListenableWorker listenableWorker, pp2 pp2Var, rx7 rx7Var) {
        this.b = context;
        this.c = p59Var;
        this.d = listenableWorker;
        this.e = pp2Var;
        this.f = rx7Var;
    }

    public i44 a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.q && !BuildCompat.c()) {
            j57 t = j57.t();
            this.f.a().execute(new a(t));
            t.a(new b(t), this.f.a());
            return;
        }
        this.a.p(null);
    }
}
