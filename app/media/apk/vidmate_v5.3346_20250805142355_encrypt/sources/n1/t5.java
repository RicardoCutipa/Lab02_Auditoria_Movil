package n1;

import java.util.ListIterator;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class t5 implements ListIterator<String> {

    /* renamed from: a  reason: collision with root package name */
    public ListIterator<String> f3075a;

    public t5(q5 q5Var, int i6) {
        this.f3075a = q5Var.f3006a.listIterator(i6);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3075a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3075a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f3075a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3075a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f3075a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3075a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
