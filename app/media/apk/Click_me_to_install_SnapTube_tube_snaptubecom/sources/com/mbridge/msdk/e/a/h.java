package com.mbridge.msdk.e.a;

import android.os.Handler;
import java.util.concurrent.Executor;
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes2.dex */
public final class h implements t {
    private final Executor a;

    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        private final p a;
        private final r b;
        private final Runnable c;

        public a(p pVar, r rVar, Runnable runnable) {
            this.a = pVar;
            this.b = rVar;
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.m()) {
                this.a.c("canceled-at-delivery");
                return;
            }
            if (this.b.a()) {
                this.a.a((p) this.b.a);
            } else {
                this.a.b(this.b.c);
            }
            if (!this.b.d) {
                this.a.c(ES6Iterator.DONE_PROPERTY);
            }
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public h(final Handler handler) {
        this.a = new Executor() { // from class: com.mbridge.msdk.e.a.h.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // com.mbridge.msdk.e.a.t
    public final void a(p<?> pVar, r<?> rVar) {
        a(pVar, rVar, null);
    }

    @Override // com.mbridge.msdk.e.a.t
    public final void a(p<?> pVar, r<?> rVar, Runnable runnable) {
        pVar.t();
        this.a.execute(new a(pVar, rVar, runnable));
    }

    public h(Executor executor) {
        this.a = executor;
    }

    @Override // com.mbridge.msdk.e.a.t
    public final void a(p<?> pVar, z zVar) {
        this.a.execute(new a(pVar, r.a(zVar), null));
    }
}
