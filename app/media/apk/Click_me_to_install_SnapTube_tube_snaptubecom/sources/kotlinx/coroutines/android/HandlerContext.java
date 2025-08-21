package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.android.HandlerContext;
import o.cr3;
import o.dd8;
import o.e13;
import o.go1;
import o.jh0;
import o.k55;
import o.nf1;
import o.nn1;
import o.tb6;
import o.tt3;
import o.vu2;
import o.wi1;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public final class HandlerContext extends e13 implements wi1 {
    @Nullable
    private volatile HandlerContext _immediate;
    public final Handler c;
    public final String d;
    public final boolean e;
    public final HandlerContext f;

    /* loaded from: classes5.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ jh0 a;
        public final /* synthetic */ HandlerContext b;

        public a(jh0 jh0Var, HandlerContext handlerContext) {
            this.a = jh0Var;
            this.b = handlerContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.B(this.b, dd8.a);
        }
    }

    public HandlerContext(Handler handler, String str, boolean z) {
        super(null);
        this.c = handler;
        this.d = str;
        this.e = z;
        this._immediate = z ? this : null;
        HandlerContext handlerContext = this._immediate;
        if (handlerContext == null) {
            handlerContext = new HandlerContext(handler, str, true);
            this._immediate = handlerContext;
        }
        this.f = handlerContext;
    }

    public static final void A0(HandlerContext handlerContext, Runnable runnable) {
        handlerContext.c.removeCallbacks(runnable);
    }

    @Override // o.wi1
    public void Z(long j, jh0 jh0Var) {
        final a aVar = new a(jh0Var, this);
        if (this.c.postDelayed(aVar, tb6.h(j, 4611686018427387903L))) {
            jh0Var.A(new vu2() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable Throwable th) {
                    Handler handler;
                    handler = HandlerContext.this.c;
                    handler.removeCallbacks(aVar);
                }
            });
        } else {
            y0(jh0Var.getContext(), aVar);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!this.c.post(runnable)) {
            y0(coroutineContext, runnable);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof HandlerContext) && ((HandlerContext) obj).c == this.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // o.wi1
    public go1 m(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.c.postDelayed(runnable, tb6.h(j, 4611686018427387903L))) {
            return new go1() { // from class: o.d13
                @Override // o.go1
                public final void dispose() {
                    HandlerContext.A0(HandlerContext.this, runnable);
                }
            };
        }
        y0(coroutineContext, runnable);
        return k55.a;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean n0(CoroutineContext coroutineContext) {
        if (this.e && cr3.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    @Override // o.fh4, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String r0 = r0();
        if (r0 == null) {
            String str = this.d;
            if (str == null) {
                str = this.c.toString();
            }
            if (this.e) {
                return str + ".immediate";
            }
            return str;
        }
        return r0;
    }

    public final void y0(CoroutineContext coroutineContext, Runnable runnable) {
        tt3.c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        nn1.b().e0(coroutineContext, runnable);
    }

    @Override // o.fh4
    /* renamed from: z0 */
    public HandlerContext q0() {
        return this.f;
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i, nf1 nf1Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }
}
