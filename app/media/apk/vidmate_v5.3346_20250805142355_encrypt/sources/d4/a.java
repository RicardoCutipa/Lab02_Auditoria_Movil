package d4;

import v3.h;
/* compiled from: BasicFuseableObserver.java */
/* loaded from: classes.dex */
public abstract class a<T, R> implements h<T>, c4.b<R> {

    /* renamed from: a  reason: collision with root package name */
    public final h<? super R> f1148a;

    /* renamed from: b  reason: collision with root package name */
    public x3.b f1149b;

    /* renamed from: c  reason: collision with root package name */
    public c4.b<T> f1150c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1151d;

    public a(h<? super R> hVar) {
        this.f1148a = hVar;
    }

    @Override // v3.h
    public final void a(Throwable th) {
        if (this.f1151d) {
            m4.a.b(th);
            return;
        }
        this.f1151d = true;
        this.f1148a.a(th);
    }

    @Override // v3.h
    public final void b() {
        if (this.f1151d) {
            return;
        }
        this.f1151d = true;
        this.f1148a.b();
    }

    @Override // v3.h
    public final void c(x3.b bVar) {
        if (a4.b.i(this.f1149b, bVar)) {
            this.f1149b = bVar;
            if (bVar instanceof c4.b) {
                this.f1150c = (c4.b) bVar;
            }
            this.f1148a.c(this);
        }
    }

    @Override // c4.f
    public final void clear() {
        this.f1150c.clear();
    }

    public final int d() {
        return 0;
    }

    @Override // x3.b
    public final void g() {
        this.f1149b.g();
    }

    @Override // c4.f
    public final boolean isEmpty() {
        return this.f1150c.isEmpty();
    }

    @Override // c4.f
    public final boolean offer(R r6) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
