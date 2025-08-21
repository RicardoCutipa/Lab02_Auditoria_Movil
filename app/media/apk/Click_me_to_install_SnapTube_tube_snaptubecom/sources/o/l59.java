package o;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* loaded from: classes.dex */
public class l59 implements t56 {
    public static final String c = gb4.f("WorkProgressUpdater");
    public final WorkDatabase a;
    public final rx7 b;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ androidx.work.b b;
        public final /* synthetic */ j57 c;

        public a(UUID uuid, androidx.work.b bVar, j57 j57Var) {
            this.a = uuid;
            this.b = bVar;
            this.c = j57Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            p59 g;
            String uuid = this.a.toString();
            gb4 c = gb4.c();
            String str = l59.c;
            c.a(str, String.format("Updating progress for %s (%s)", this.a, this.b), new Throwable[0]);
            l59.this.a.beginTransaction();
            try {
                g = l59.this.a.r().g(uuid);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            if (g != null) {
                if (g.b == WorkInfo.State.RUNNING) {
                    l59.this.a.q().a(new i59(uuid, this.b));
                } else {
                    gb4.c().h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid), new Throwable[0]);
                }
                this.c.p(null);
                l59.this.a.setTransactionSuccessful();
                return;
            }
            throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
    }

    public l59(WorkDatabase workDatabase, rx7 rx7Var) {
        this.a = workDatabase;
        this.b = rx7Var;
    }

    @Override // o.t56
    public i44 a(Context context, UUID uuid, androidx.work.b bVar) {
        j57 t = j57.t();
        this.b.b(new a(uuid, bVar, t));
        return t;
    }
}
