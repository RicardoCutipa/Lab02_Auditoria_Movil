package o;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* loaded from: classes.dex */
public class v49 implements pp2 {
    public static final String d = gb4.f("WMFgUpdater");
    public final rx7 a;
    public final np2 b;
    public final q59 c;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ j57 a;
        public final /* synthetic */ UUID b;
        public final /* synthetic */ mp2 c;
        public final /* synthetic */ Context d;

        public a(j57 j57Var, UUID uuid, mp2 mp2Var, Context context) {
            this.a = j57Var;
            this.b = uuid;
            this.c = mp2Var;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.a.isCancelled()) {
                    String uuid = this.b.toString();
                    WorkInfo.State f = v49.this.c.f(uuid);
                    if (f != null && !f.isFinished()) {
                        v49.this.b.a(uuid, this.c);
                        this.d.startService(androidx.work.impl.foreground.a.a(this.d, uuid, this.c));
                    } else {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                }
                this.a.p(null);
            } catch (Throwable th) {
                this.a.q(th);
            }
        }
    }

    public v49(WorkDatabase workDatabase, np2 np2Var, rx7 rx7Var) {
        this.b = np2Var;
        this.a = rx7Var;
        this.c = workDatabase.r();
    }

    @Override // o.pp2
    public i44 a(Context context, UUID uuid, mp2 mp2Var) {
        j57 t = j57.t();
        this.a.b(new a(t, uuid, mp2Var, context));
        return t;
    }
}
