package n1;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class q5 extends AbstractList<String> implements z3, RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final z3 f3006a;

    public q5(z3 z3Var) {
        this.f3006a = z3Var;
    }

    @Override // n1.z3
    public final List<?> d() {
        return this.f3006a.d();
    }

    @Override // n1.z3
    public final z3 e() {
        return this;
    }

    @Override // n1.z3
    public final void f(o2 o2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // n1.z3
    public final Object g(int i6) {
        return this.f3006a.g(i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        return (String) this.f3006a.get(i6);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new s5(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i6) {
        return new t5(this, i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3006a.size();
    }
}
