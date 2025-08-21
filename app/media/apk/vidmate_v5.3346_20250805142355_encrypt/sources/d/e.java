package d;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: MapCollections.java */
/* loaded from: classes.dex */
public abstract class e<K, V> {

    /* renamed from: a  reason: collision with root package name */
    public e<K, V>.b f1093a;

    /* renamed from: b  reason: collision with root package name */
    public e<K, V>.c f1094b;

    /* renamed from: c  reason: collision with root package name */
    public e<K, V>.C0016e f1095c;

    /* compiled from: MapCollections.java */
    /* loaded from: classes.dex */
    public final class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        public final int f1096a;

        /* renamed from: b  reason: collision with root package name */
        public int f1097b;

        /* renamed from: c  reason: collision with root package name */
        public int f1098c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1099d = false;

        public a(int i6) {
            this.f1096a = i6;
            this.f1097b = e.this.d();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f1098c < this.f1097b) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                T t6 = (T) e.this.b(this.f1098c, this.f1096a);
                this.f1098c++;
                this.f1099d = true;
                return t6;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.f1099d) {
                int i6 = this.f1098c - 1;
                this.f1098c = i6;
                this.f1097b--;
                this.f1099d = false;
                e.this.h(i6);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: MapCollections.java */
    /* loaded from: classes.dex */
    public final class b implements Set<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int d2 = e.this.d();
            for (Map.Entry<K, V> entry : collection) {
                e.this.g(entry.getKey(), entry.getValue());
            }
            if (d2 != e.this.d()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            e.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int e = e.this.e(entry.getKey());
            if (e < 0) {
                return false;
            }
            Object b6 = e.this.b(e, 1);
            Object value = entry.getValue();
            if (b6 != value && (b6 == null || !b6.equals(value))) {
                return false;
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return e.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int i6 = 0;
            for (int d2 = e.this.d() - 1; d2 >= 0; d2--) {
                Object b6 = e.this.b(d2, 0);
                Object b7 = e.this.b(d2, 1);
                if (b6 == null) {
                    hashCode = 0;
                } else {
                    hashCode = b6.hashCode();
                }
                if (b7 == null) {
                    hashCode2 = 0;
                } else {
                    hashCode2 = b7.hashCode();
                }
                i6 += hashCode ^ hashCode2;
            }
            return i6;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            if (e.this.d() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return e.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: MapCollections.java */
    /* loaded from: classes.dex */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public int f1102a;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1104c = false;

        /* renamed from: b  reason: collision with root package name */
        public int f1103b = -1;

        public d() {
            this.f1102a = e.this.d() - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean z5;
            boolean z6;
            if (this.f1104c) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object b6 = e.this.b(this.f1103b, 0);
                if (key != b6 && (key == null || !key.equals(b6))) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    return false;
                }
                Object value = entry.getValue();
                Object b7 = e.this.b(this.f1103b, 1);
                if (value != b7 && (value == null || !value.equals(b7))) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!z6) {
                    return false;
                }
                return true;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (this.f1104c) {
                return (K) e.this.b(this.f1103b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (this.f1104c) {
                return (V) e.this.b(this.f1103b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f1103b < this.f1102a) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            if (this.f1104c) {
                int i6 = 0;
                Object b6 = e.this.b(this.f1103b, 0);
                Object b7 = e.this.b(this.f1103b, 1);
                if (b6 == null) {
                    hashCode = 0;
                } else {
                    hashCode = b6.hashCode();
                }
                if (b7 != null) {
                    i6 = b7.hashCode();
                }
                return hashCode ^ i6;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (hasNext()) {
                this.f1103b++;
                this.f1104c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.f1104c) {
                e.this.h(this.f1103b);
                this.f1103b--;
                this.f1102a--;
                this.f1104c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v5) {
            if (this.f1104c) {
                return (V) e.this.i(this.f1103b, v5);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public static <T> boolean j(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <K, V> boolean k(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        if (size != map.size()) {
            return true;
        }
        return false;
    }

    public abstract void a();

    public abstract Object b(int i6, int i7);

    public abstract Map<K, V> c();

    public abstract int d();

    public abstract int e(Object obj);

    public abstract int f(Object obj);

    public abstract void g(K k6, V v5);

    public abstract void h(int i6);

    public abstract V i(int i6, V v5);

    public final Object[] l(int i6, Object[] objArr) {
        int d2 = d();
        if (objArr.length < d2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), d2);
        }
        for (int i7 = 0; i7 < d2; i7++) {
            objArr[i7] = b(i7, i6);
        }
        if (objArr.length > d2) {
            objArr[d2] = null;
        }
        return objArr;
    }

    /* compiled from: MapCollections.java */
    /* loaded from: classes.dex */
    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k6) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            e.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (e.this.e(obj) >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Map<K, V> c6 = e.this.c();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!c6.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return e.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            int hashCode;
            int i6 = 0;
            for (int d2 = e.this.d() - 1; d2 >= 0; d2--) {
                Object b6 = e.this.b(d2, 0);
                if (b6 == null) {
                    hashCode = 0;
                } else {
                    hashCode = b6.hashCode();
                }
                i6 += hashCode;
            }
            return i6;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            if (e.this.d() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            int e = e.this.e(obj);
            if (e >= 0) {
                e.this.h(e);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            Map<K, V> c6 = e.this.c();
            int size = c6.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                c6.remove(it.next());
            }
            if (size != c6.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return e.k(e.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return e.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            e eVar = e.this;
            int d2 = eVar.d();
            Object[] objArr = new Object[d2];
            for (int i6 = 0; i6 < d2; i6++) {
                objArr[i6] = eVar.b(i6, 0);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) e.this.l(0, tArr);
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: d.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0016e implements Collection<V> {
        public C0016e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v5) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            e.this.a();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            if (e.this.f(obj) >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            if (e.this.d() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            int f6 = e.this.f(obj);
            if (f6 >= 0) {
                e.this.h(f6);
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            int d2 = e.this.d();
            int i6 = 0;
            boolean z5 = false;
            while (i6 < d2) {
                if (collection.contains(e.this.b(i6, 1))) {
                    e.this.h(i6);
                    i6--;
                    d2--;
                    z5 = true;
                }
                i6++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            int d2 = e.this.d();
            int i6 = 0;
            boolean z5 = false;
            while (i6 < d2) {
                if (!collection.contains(e.this.b(i6, 1))) {
                    e.this.h(i6);
                    i6--;
                    d2--;
                    z5 = true;
                }
                i6++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public final int size() {
            return e.this.d();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            e eVar = e.this;
            int d2 = eVar.d();
            Object[] objArr = new Object[d2];
            for (int i6 = 0; i6 < d2; i6++) {
                objArr[i6] = eVar.b(i6, 1);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) e.this.l(1, tArr);
        }
    }
}
