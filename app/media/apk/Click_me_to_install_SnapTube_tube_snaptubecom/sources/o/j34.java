package o;

import java.util.LinkedHashSet;
import java.util.Set;
/* loaded from: classes5.dex */
public final class j34 extends pu0 {
    public final j37 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(ux3 ux3Var) {
        super(ux3Var);
        cr3.f(ux3Var, "eSerializer");
        this.b = new i34(ux3Var.getDescriptor());
    }

    @Override // o.nu0, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.b;
    }

    @Override // o.d0
    /* renamed from: q */
    public LinkedHashSet a() {
        return new LinkedHashSet();
    }

    @Override // o.d0
    /* renamed from: r */
    public int b(LinkedHashSet linkedHashSet) {
        cr3.f(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // o.d0
    /* renamed from: s */
    public void c(LinkedHashSet linkedHashSet, int i) {
        cr3.f(linkedHashSet, "<this>");
    }

    @Override // o.nu0
    /* renamed from: t */
    public void n(LinkedHashSet linkedHashSet, int i, Object obj) {
        cr3.f(linkedHashSet, "<this>");
        linkedHashSet.add(obj);
    }

    @Override // o.d0
    /* renamed from: u */
    public LinkedHashSet k(Set set) {
        LinkedHashSet linkedHashSet;
        cr3.f(set, "<this>");
        if (set instanceof LinkedHashSet) {
            linkedHashSet = (LinkedHashSet) set;
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return new LinkedHashSet(set);
        }
        return linkedHashSet;
    }

    @Override // o.d0
    /* renamed from: v */
    public Set l(LinkedHashSet linkedHashSet) {
        cr3.f(linkedHashSet, "<this>");
        return linkedHashSet;
    }
}
