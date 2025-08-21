package r4;

import java.util.Collection;
import x4.l;
/* compiled from: AbstractCollection.kt */
/* loaded from: classes.dex */
public abstract class a<E> implements Collection<E> {

    /* compiled from: AbstractCollection.kt */
    /* renamed from: r4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0053a extends y4.g implements l<E, CharSequence> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a<E> f4305a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0053a(a<? extends E> aVar) {
            super(1);
            this.f4305a = aVar;
        }

        @Override // x4.l
        public final CharSequence a(Object obj) {
            if (obj == this.f4305a) {
                return "(this Collection)";
            }
            return String.valueOf(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean add(E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(E e) {
        if (isEmpty()) {
            return false;
        }
        for (E e6 : this) {
            if (y4.f.a(e6, e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        y4.f.f(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    public abstract int h();

    @Override // java.util.Collection
    public final boolean isEmpty() {
        if (h() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return h();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return u1.a.w(this);
    }

    public final String toString() {
        C0053a c0053a = new C0053a(this);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int i6 = 0;
        for (E e : this) {
            i6++;
            if (i6 > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append(c0053a.a(e));
        }
        sb.append((CharSequence) "]");
        String sb2 = sb.toString();
        y4.f.e(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        y4.f.f(tArr, "array");
        return (T[]) u1.a.x(this, tArr);
    }
}
