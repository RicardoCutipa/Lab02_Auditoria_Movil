package o;

import java.util.HashSet;
import java.util.Set;
/* loaded from: classes5.dex */
public final class s13 extends pu0 {
    public final j37 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s13(ux3 ux3Var) {
        super(ux3Var);
        cr3.f(ux3Var, "eSerializer");
        this.b = new r13(ux3Var.getDescriptor());
    }

    @Override // o.nu0, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.b;
    }

    @Override // o.d0
    /* renamed from: q */
    public HashSet a() {
        return new HashSet();
    }

    @Override // o.d0
    /* renamed from: r */
    public int b(HashSet hashSet) {
        cr3.f(hashSet, "<this>");
        return hashSet.size();
    }

    @Override // o.d0
    /* renamed from: s */
    public void c(HashSet hashSet, int i) {
        cr3.f(hashSet, "<this>");
    }

    @Override // o.nu0
    /* renamed from: t */
    public void n(HashSet hashSet, int i, Object obj) {
        cr3.f(hashSet, "<this>");
        hashSet.add(obj);
    }

    @Override // o.d0
    /* renamed from: u */
    public HashSet k(Set set) {
        HashSet hashSet;
        cr3.f(set, "<this>");
        if (set instanceof HashSet) {
            hashSet = (HashSet) set;
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            return new HashSet(set);
        }
        return hashSet;
    }

    @Override // o.d0
    /* renamed from: v */
    public Set l(HashSet hashSet) {
        cr3.f(hashSet, "<this>");
        return hashSet;
    }
}
