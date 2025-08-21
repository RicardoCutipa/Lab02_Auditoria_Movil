package d;

import java.util.Map;
/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class c extends e<Object, Object> {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d f1083d;

    public c(d dVar) {
        this.f1083d = dVar;
    }

    @Override // d.e
    public final void a() {
        this.f1083d.clear();
    }

    @Override // d.e
    public final Object b(int i6, int i7) {
        return this.f1083d.f1090b[i6];
    }

    @Override // d.e
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // d.e
    public final int d() {
        return this.f1083d.f1091c;
    }

    @Override // d.e
    public final int e(Object obj) {
        return this.f1083d.indexOf(obj);
    }

    @Override // d.e
    public final int f(Object obj) {
        return this.f1083d.indexOf(obj);
    }

    @Override // d.e
    public final void g(Object obj, Object obj2) {
        this.f1083d.add(obj);
    }

    @Override // d.e
    public final void h(int i6) {
        this.f1083d.l(i6);
    }

    @Override // d.e
    public final Object i(int i6, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
