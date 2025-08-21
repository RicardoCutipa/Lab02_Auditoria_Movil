package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import o.cr3;
import o.ix3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class b extends AbstractCollection implements List, ix3 {
    @NotNull
    public static final a Companion = new a(null);
    private static final int maxArraySize = 2147483639;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final void a(int i, int i2, int i3) {
            if (i >= 0 && i2 <= i3) {
                if (i <= i2) {
                    return;
                }
                throw new IllegalArgumentException("startIndex: " + i + " > endIndex: " + i2);
            }
            throw new IndexOutOfBoundsException("startIndex: " + i + ", endIndex: " + i2 + ", size: " + i3);
        }

        public final void b(int i, int i2) {
            if (i >= 0 && i < i2) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }

        public final void c(int i, int i2) {
            if (i >= 0 && i <= i2) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }

        public final void d(int i, int i2, int i3) {
            if (i >= 0 && i2 <= i3) {
                if (i <= i2) {
                    return;
                }
                throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
            }
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }

        public final int e(int i, int i2) {
            int i3 = i + (i >> 1);
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            if (i3 - b.maxArraySize > 0) {
                if (i2 > b.maxArraySize) {
                    return Integer.MAX_VALUE;
                }
                return b.maxArraySize;
            }
            return i3;
        }

        public final boolean f(Collection collection, Collection collection2) {
            cr3.f(collection, com.snaptube.player_guide.c.a);
            cr3.f(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator it2 = collection2.iterator();
            for (Object obj : collection) {
                if (!cr3.a(obj, it2.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(Collection collection) {
            int i;
            cr3.f(collection, com.snaptube.player_guide.c.a);
            int i2 = 1;
            for (Object obj : collection) {
                int i3 = i2 * 31;
                if (obj != null) {
                    i = obj.hashCode();
                } else {
                    i = 0;
                }
                i2 = i3 + i;
            }
            return i2;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* renamed from: kotlin.collections.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0495b implements Iterator, ix3 {
        public int a;

        public C0495b() {
        }

        public final int a() {
            return this.a;
        }

        public final void b(int i) {
            this.a = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a < b.this.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                b bVar = b.this;
                int i = this.a;
                this.a = i + 1;
                return bVar.get(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes5.dex */
    public class c extends C0495b implements ListIterator, ix3 {
        public c(int i) {
            super();
            b.Companion.c(i, b.this.size());
            b(i);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (a() > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (hasPrevious()) {
                b bVar = b.this;
                b(a() - 1);
                return bVar.get(a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends b implements RandomAccess {
        public final b a;
        public final int b;
        public int c;

        public d(b bVar, int i, int i2) {
            cr3.f(bVar, "list");
            this.a = bVar;
            this.b = i;
            b.Companion.d(i, i2, bVar.size());
            this.c = i2 - i;
        }

        @Override // kotlin.collections.b, java.util.List
        public Object get(int i) {
            b.Companion.b(i, this.c);
            return this.a.get(this.b + i);
        }

        @Override // kotlin.collections.AbstractCollection
        public int getSize() {
            return this.c;
        }
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        return Companion.f(this, (Collection) obj);
    }

    public abstract Object get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.g(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i = 0;
        for (Object obj2 : this) {
            if (!cr3.a(obj2, obj)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new C0495b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (cr3.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<Object> subList(int i, int i2) {
        return new d(this, i, i2);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator(int i) {
        return new c(i);
    }
}
