package o;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes5.dex */
public final class le6 extends nu0 {
    public final ex3 b;
    public final j37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le6(ex3 ex3Var, ux3 ux3Var) {
        super(ux3Var, null);
        cr3.f(ex3Var, "kClass");
        cr3.f(ux3Var, "eSerializer");
        this.b = ex3Var;
        this.c = new gt(ux3Var.getDescriptor());
    }

    @Override // o.nu0, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.c;
    }

    @Override // o.d0
    /* renamed from: o */
    public ArrayList a() {
        return new ArrayList();
    }

    @Override // o.d0
    /* renamed from: p */
    public int b(ArrayList arrayList) {
        cr3.f(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // o.d0
    /* renamed from: q */
    public void c(ArrayList arrayList, int i) {
        cr3.f(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    @Override // o.d0
    /* renamed from: r */
    public Iterator d(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return jt.a(objArr);
    }

    @Override // o.d0
    /* renamed from: s */
    public int e(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return objArr.length;
    }

    @Override // o.nu0
    /* renamed from: t */
    public void n(ArrayList arrayList, int i, Object obj) {
        cr3.f(arrayList, "<this>");
        arrayList.add(i, obj);
    }

    @Override // o.d0
    /* renamed from: u */
    public ArrayList k(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return new ArrayList(ut.c(objArr));
    }

    @Override // o.d0
    /* renamed from: v */
    public Object[] l(ArrayList arrayList) {
        cr3.f(arrayList, "<this>");
        return hr5.o(arrayList, this.b);
    }
}
