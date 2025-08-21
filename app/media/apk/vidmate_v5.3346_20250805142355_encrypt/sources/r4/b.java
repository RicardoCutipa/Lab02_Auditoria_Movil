package r4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
/* compiled from: AbstractList.kt */
/* loaded from: classes.dex */
public abstract class b<E> extends r4.a<E> implements List<E> {

    /* compiled from: AbstractList.kt */
    /* loaded from: classes.dex */
    public class a implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        public int f4306a;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4306a < b.this.h()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final E next() {
            if (hasNext()) {
                b<E> bVar = b.this;
                int i6 = this.f4306a;
                this.f4306a = i6 + 1;
                return bVar.get(i6);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: r4.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0054b extends b<E>.a implements ListIterator<E> {
        public C0054b(int i6) {
            super();
            int h6 = b.this.h();
            if (i6 >= 0 && i6 <= h6) {
                this.f4306a = i6;
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + h6);
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            if (this.f4306a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f4306a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (hasPrevious()) {
                b<E> bVar = b.this;
                int i6 = this.f4306a - 1;
                this.f4306a = i6;
                return bVar.get(i6);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f4306a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes.dex */
    public static final class c<E> extends b<E> implements RandomAccess {

        /* renamed from: a  reason: collision with root package name */
        public final b<E> f4309a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4310b;

        /* renamed from: c  reason: collision with root package name */
        public int f4311c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(b<? extends E> bVar, int i6, int i7) {
            y4.f.f(bVar, "list");
            this.f4309a = bVar;
            this.f4310b = i6;
            int h6 = bVar.h();
            if (i6 >= 0 && i7 <= h6) {
                if (i6 <= i7) {
                    this.f4311c = i7 - i6;
                    return;
                }
                throw new IllegalArgumentException("fromIndex: " + i6 + " > toIndex: " + i7);
            }
            throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + h6);
        }

        @Override // r4.b, java.util.List
        public final E get(int i6) {
            int i7 = this.f4311c;
            if (i6 >= 0 && i6 < i7) {
                return this.f4309a.get(this.f4310b + i6);
            }
            throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
        }

        @Override // r4.a
        public final int h() {
            return this.f4311c;
        }
    }

    @Override // java.util.List
    public final void add(int i6, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        y4.f.f(collection, "other");
        if (size() != collection.size()) {
            return false;
        }
        Iterator<E> it = collection.iterator();
        for (E e : this) {
            if (!y4.f.a(e, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public abstract E get(int i6);

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int i6;
        int i7 = 1;
        for (E e : this) {
            int i8 = i7 * 31;
            if (e != null) {
                i6 = e.hashCode();
            } else {
                i6 = 0;
            }
            i7 = i8 + i6;
        }
        return i7;
    }

    @Override // java.util.List
    public int indexOf(E e) {
        int i6 = 0;
        for (E e6 : this) {
            if (!y4.f.a(e6, e)) {
                i6++;
            } else {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.List
    public int lastIndexOf(E e) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (y4.f.a(listIterator.previous(), e)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator() {
        return new C0054b(0);
    }

    @Override // java.util.List
    public final E remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final E set(int i6, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<E> subList(int i6, int i7) {
        return new c(this, i6, i7);
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator(int i6) {
        return new C0054b(i6);
    }
}
