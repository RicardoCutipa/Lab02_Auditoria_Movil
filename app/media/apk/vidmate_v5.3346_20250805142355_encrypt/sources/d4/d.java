package d4;

import java.util.concurrent.CountDownLatch;
import v3.j;
/* compiled from: BlockingMultiObserver.java */
/* loaded from: classes.dex */
public final class d<T> extends CountDownLatch implements j<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f1152a;

    /* renamed from: b  reason: collision with root package name */
    public Throwable f1153b;

    /* renamed from: c  reason: collision with root package name */
    public x3.b f1154c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f1155d;

    public d() {
        super(1);
    }

    @Override // v3.j
    public final void a(Throwable th) {
        this.f1153b = th;
        countDown();
    }

    @Override // v3.j
    public final void c(x3.b bVar) {
        this.f1154c = bVar;
        if (this.f1155d) {
            bVar.g();
        }
    }

    @Override // v3.j
    public final void d(T t6) {
        this.f1152a = t6;
        countDown();
    }
}
