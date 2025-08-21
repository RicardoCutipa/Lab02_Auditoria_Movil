package androidx.paging;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.BufferOverflow;
import o.az4;
import o.c54;
import o.cr3;
import o.d54;
import o.dd8;
import o.dl5;
import o.dr3;
import o.fc5;
import o.gz4;
import o.h87;
import o.io2;
import o.is3;
import o.jm1;
import o.kl5;
import o.mo2;
import o.nc8;
import o.tu2;
import o.vu2;
/* loaded from: classes.dex */
public abstract class PagingDataDiffer {
    public final jm1 a;
    public final CoroutineDispatcher b;
    public dl5 c;
    public nc8 d;
    public final az4 e;
    public final CopyOnWriteArrayList f;
    public final SingleRunner g;
    public volatile boolean h;
    public volatile int i;
    public final a j;
    public final io2 k;
    public final gz4 l;

    /* loaded from: classes.dex */
    public static final class a implements dl5.b {
        public a() {
        }

        @Override // o.dl5.b
        public void a(int i, int i2) {
            PagingDataDiffer.this.a.a(i, i2);
        }

        @Override // o.dl5.b
        public void b(LoadType loadType, boolean z, c54 c54Var) {
            cr3.f(loadType, "loadType");
            cr3.f(c54Var, "loadState");
            if (cr3.a(PagingDataDiffer.this.e.c(loadType, z), c54Var)) {
                return;
            }
            PagingDataDiffer.this.e.i(loadType, z, c54Var);
        }

        @Override // o.dl5.b
        public void c(d54 d54Var, d54 d54Var2) {
            cr3.f(d54Var, "source");
            PagingDataDiffer.this.r(d54Var, d54Var2);
        }

        @Override // o.dl5.b
        public void onInserted(int i, int i2) {
            PagingDataDiffer.this.a.onInserted(i, i2);
        }

        @Override // o.dl5.b
        public void onRemoved(int i, int i2) {
            PagingDataDiffer.this.a.onRemoved(i, i2);
        }
    }

    public PagingDataDiffer(jm1 jm1Var, CoroutineDispatcher coroutineDispatcher) {
        cr3.f(jm1Var, "differCallback");
        cr3.f(coroutineDispatcher, "mainDispatcher");
        this.a = jm1Var;
        this.b = coroutineDispatcher;
        this.c = dl5.e.a();
        az4 az4Var = new az4();
        this.e = az4Var;
        this.f = new CopyOnWriteArrayList();
        this.g = new SingleRunner(false, 1, null);
        this.j = new a();
        this.k = az4Var.d();
        this.l = h87.a(0, 64, BufferOverflow.DROP_OLDEST);
        p(new tu2() { // from class: androidx.paging.PagingDataDiffer.1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m16invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m16invoke() {
                PagingDataDiffer.this.l.b(dd8.a);
            }
        });
    }

    public final is3 A() {
        return this.c.r();
    }

    public final void o(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.e.a(vu2Var);
    }

    public final void p(tu2 tu2Var) {
        cr3.f(tu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f.add(tu2Var);
    }

    public final Object q(kl5 kl5Var, Continuation continuation) {
        Object c = SingleRunner.c(this.g, 0, new PagingDataDiffer$collectFrom$2(this, kl5Var, null), continuation, 1, null);
        if (c == dr3.f()) {
            return c;
        }
        return dd8.a;
    }

    public final void r(d54 d54Var, d54 d54Var2) {
        cr3.f(d54Var, "source");
        if (cr3.a(this.e.f(), d54Var) && cr3.a(this.e.e(), d54Var2)) {
            return;
        }
        this.e.h(d54Var, d54Var2);
    }

    public final Object s(int i) {
        this.h = true;
        this.i = i;
        nc8 nc8Var = this.d;
        if (nc8Var != null) {
            nc8Var.a(this.c.g(i));
        }
        return this.c.l(i);
    }

    public final io2 t() {
        return this.k;
    }

    public final io2 u() {
        return mo2.a(this.l);
    }

    public final int v() {
        return this.c.a();
    }

    public abstract boolean w();

    public abstract Object x(fc5 fc5Var, fc5 fc5Var2, int i, tu2 tu2Var, Continuation continuation);

    public final void y() {
        nc8 nc8Var = this.d;
        if (nc8Var != null) {
            nc8Var.t();
        }
    }

    public final void z(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.e.g(vu2Var);
    }
}
