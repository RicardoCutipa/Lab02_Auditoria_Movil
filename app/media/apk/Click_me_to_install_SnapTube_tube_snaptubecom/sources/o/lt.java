package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public final class lt extends pu0 {
    public final j37 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt(ux3 ux3Var) {
        super(ux3Var);
        cr3.f(ux3Var, "element");
        this.b = new kt(ux3Var.getDescriptor());
    }

    @Override // o.nu0, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.b;
    }

    @Override // o.d0
    /* renamed from: q */
    public ArrayList a() {
        return new ArrayList();
    }

    @Override // o.d0
    /* renamed from: r */
    public int b(ArrayList arrayList) {
        cr3.f(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // o.d0
    /* renamed from: s */
    public void c(ArrayList arrayList, int i) {
        cr3.f(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    @Override // o.nu0
    /* renamed from: t */
    public void n(ArrayList arrayList, int i, Object obj) {
        cr3.f(arrayList, "<this>");
        arrayList.add(i, obj);
    }

    @Override // o.d0
    /* renamed from: u */
    public ArrayList k(List list) {
        ArrayList arrayList;
        cr3.f(list, "<this>");
        if (list instanceof ArrayList) {
            arrayList = (ArrayList) list;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return new ArrayList(list);
        }
        return arrayList;
    }

    @Override // o.d0
    /* renamed from: v */
    public List l(ArrayList arrayList) {
        cr3.f(arrayList, "<this>");
        return arrayList;
    }
}
