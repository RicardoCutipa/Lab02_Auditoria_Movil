package d;

import java.util.Map;
/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public final class a extends e<Object, Object> {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f1081d;

    public a(b bVar) {
        this.f1081d = bVar;
    }

    @Override // d.e
    public final void a() {
        this.f1081d.clear();
    }

    @Override // d.e
    public final Object b(int i6, int i7) {
        return this.f1081d.f1111b[(i6 << 1) + i7];
    }

    @Override // d.e
    public final Map<Object, Object> c() {
        return this.f1081d;
    }

    @Override // d.e
    public final int d() {
        return this.f1081d.f1112c;
    }

    @Override // d.e
    public final int e(Object obj) {
        return this.f1081d.e(obj);
    }

    @Override // d.e
    public final int f(Object obj) {
        return this.f1081d.g(obj);
    }

    @Override // d.e
    public final void g(Object obj, Object obj2) {
        this.f1081d.put(obj, obj2);
    }

    @Override // d.e
    public final void h(int i6) {
        this.f1081d.h(i6);
    }

    @Override // d.e
    public final Object i(int i6, Object obj) {
        int i7 = (i6 << 1) + 1;
        Object[] objArr = this.f1081d.f1111b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }
}
