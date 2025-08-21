package com.bytedance.adsdk.NP;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* loaded from: classes.dex */
abstract class Jjt<K, V> {
    Jjt<K, V>.NP NP;

    /* loaded from: classes.dex */
    public final class EW<T> implements Iterator<T> {
        final int EW;
        int NP;
        boolean Zd = false;
        int lc;

        public EW(int i) {
            this.EW = i;
            this.NP = Jjt.this.EW();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.lc < this.NP) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) Jjt.this.EW(this.lc, this.EW);
                this.lc++;
                this.Zd = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.Zd) {
                int i = this.lc - 1;
                this.lc = i;
                this.NP--;
                this.Zd = false;
                Jjt.this.EW(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    public final class NP implements Set<K> {
        public NP() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            Jjt.this.lc();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (Jjt.this.EW(obj) >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return Jjt.EW(Jjt.this.NP(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return Jjt.EW(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int hashCode;
            int i = 0;
            for (int EW = Jjt.this.EW() - 1; EW >= 0; EW--) {
                Object EW2 = Jjt.this.EW(EW, 0);
                if (EW2 == null) {
                    hashCode = 0;
                } else {
                    hashCode = EW2.hashCode();
                }
                i += hashCode;
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            if (Jjt.this.EW() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new EW(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int EW = Jjt.this.EW(obj);
            if (EW >= 0) {
                Jjt.this.EW(EW);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return Jjt.NP(Jjt.this.NP(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return Jjt.lc(Jjt.this.NP(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return Jjt.this.EW();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return Jjt.this.NP(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Jjt.this.EW(tArr, 0);
        }
    }

    public static <K, V> boolean EW(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!map.containsKey(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean NP(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            map.remove(it2.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean lc(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    public abstract int EW();

    public abstract int EW(Object obj);

    public abstract Object EW(int i, int i2);

    public abstract void EW(int i);

    public abstract Map<K, V> NP();

    public Set<K> Zd() {
        if (this.NP == null) {
            this.NP = new NP();
        }
        return this.NP;
    }

    public abstract void lc();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T[] EW(T[] tArr, int i) {
        int EW2 = EW();
        if (tArr.length < EW2) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), EW2));
        }
        for (int i2 = 0; i2 < EW2; i2++) {
            tArr[i2] = EW(i2, i);
        }
        if (tArr.length > EW2) {
            tArr[EW2] = null;
        }
        return tArr;
    }

    public Object[] NP(int i) {
        int EW2 = EW();
        Object[] objArr = new Object[EW2];
        for (int i2 = 0; i2 < EW2; i2++) {
            objArr[i2] = EW(i2, i);
        }
        return objArr;
    }

    public static <T> boolean EW(Set<T> set, Object obj) {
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
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
