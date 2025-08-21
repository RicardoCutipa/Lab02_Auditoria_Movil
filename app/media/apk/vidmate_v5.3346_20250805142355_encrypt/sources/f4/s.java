package f4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ObservableTimer.java */
/* loaded from: classes.dex */
public final class s extends v3.d<Long> {

    /* renamed from: a  reason: collision with root package name */
    public final v3.i f1423a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1424b;

    /* renamed from: c  reason: collision with root package name */
    public final TimeUnit f1425c;

    /* compiled from: ObservableTimer.java */
    /* loaded from: classes.dex */
    public static final class a extends AtomicReference<x3.b> implements x3.b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super Long> f1426a;

        public a(v3.h<? super Long> hVar) {
            this.f1426a = hVar;
        }

        @Override // x3.b
        public final void g() {
            a4.b.f(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z5;
            if (get() == a4.b.f138a) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                this.f1426a.e(0L);
                lazySet(a4.c.INSTANCE);
                this.f1426a.b();
            }
        }
    }

    public s(long j6, TimeUnit timeUnit, v3.i iVar) {
        this.f1424b = j6;
        this.f1425c = timeUnit;
        this.f1423a = iVar;
    }

    @Override // v3.d
    public final void h(v3.h<? super Long> hVar) {
        boolean z5;
        a aVar = new a(hVar);
        hVar.c(aVar);
        x3.b c6 = this.f1423a.c(aVar, this.f1424b, this.f1425c);
        while (true) {
            if (aVar.compareAndSet(null, c6)) {
                z5 = true;
                break;
            } else if (aVar.get() != null) {
                z5 = false;
                break;
            }
        }
        if (!z5 && aVar.get() == a4.b.f138a) {
            c6.g();
        }
    }
}
