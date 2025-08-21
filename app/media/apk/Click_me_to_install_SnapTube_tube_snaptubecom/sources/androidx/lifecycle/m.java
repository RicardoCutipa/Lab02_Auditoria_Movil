package androidx.lifecycle;

import android.os.Handler;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.j24;
/* loaded from: classes.dex */
public class m {
    public final h a;
    public final Handler b;
    public a c;

    /* loaded from: classes.dex */
    public static final class a implements Runnable {
        public final h a;
        public final Lifecycle.Event b;
        public boolean c;

        public a(h hVar, Lifecycle.Event event) {
            cr3.f(hVar, "registry");
            cr3.f(event, NotificationCompat.CATEGORY_EVENT);
            this.a = hVar;
            this.b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.c) {
                this.a.i(this.b);
                this.c = true;
            }
        }
    }

    public m(j24 j24Var) {
        cr3.f(j24Var, MediationEventBus.PARAM_PROVIDER);
        this.a = new h(j24Var);
        this.b = new Handler();
    }

    public Lifecycle a() {
        return this.a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }

    public final void f(Lifecycle.Event event) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.a, event);
        this.c = aVar2;
        Handler handler = this.b;
        cr3.c(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }
}
