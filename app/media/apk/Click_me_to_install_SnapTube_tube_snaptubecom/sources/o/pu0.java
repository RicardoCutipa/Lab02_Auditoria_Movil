package o;

import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes5.dex */
public abstract class pu0 extends nu0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu0(ux3 ux3Var) {
        super(ux3Var, null);
        cr3.f(ux3Var, "element");
    }

    @Override // o.d0
    /* renamed from: o */
    public Iterator d(Collection collection) {
        cr3.f(collection, "<this>");
        return collection.iterator();
    }

    @Override // o.d0
    /* renamed from: p */
    public int e(Collection collection) {
        cr3.f(collection, "<this>");
        return collection.size();
    }
}
