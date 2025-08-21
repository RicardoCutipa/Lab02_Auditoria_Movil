package com.google.ads.interactivemedia.v3.internal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes2.dex */
public abstract class agb<E> extends aga<E> implements List<E>, RandomAccess {
    private static final agu<Object> a = new afz(agl.a, 0);

    public static <E> agb<E> a(E e) {
        Object[] objArr = {e};
        agj.a(objArr[0], 0);
        return b(objArr, 1);
    }

    public static <E> agb<E> b(Object[] objArr) {
        return b(objArr, objArr.length);
    }

    public static <E> agb<E> g() {
        return (agb<E>) agl.a;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final agb<E> e() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return agj.a((List<?>) this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return agj.b((List<?>) this, obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return agj.c(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public Object writeReplace() {
        return new agc(toArray());
    }

    public static <E> agb<E> b(Object[] objArr, int i) {
        if (i == 0) {
            return (agb<E>) agl.a;
        }
        return new agl(objArr, i);
    }

    @Override // java.util.List
    public /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    public static <E> agb<E> a(Collection<? extends E> collection) {
        if (collection instanceof aga) {
            agb<E> e = ((aga) collection).e();
            if (e.f()) {
                Object[] array = e.toArray();
                return b(array, array.length);
            }
            return e;
        }
        Object[] array2 = collection.toArray();
        int length = array2.length;
        for (int i = 0; i < length; i++) {
            agj.a(array2[i], i);
        }
        return b(array2, array2.length);
    }

    public static <E> agb<E> a(E[] eArr) {
        if (eArr.length == 0) {
            return (agb<E>) agl.a;
        }
        Object[] objArr = (Object[]) eArr.clone();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            agj.a(objArr[i], i);
        }
        return b(objArr, objArr.length);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final agt<E> a() {
        return listIterator(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.List
    /* renamed from: a */
    public final agu<E> listIterator(int i) {
        afx.b(i, size());
        if (isEmpty()) {
            return (agu<E>) a;
        }
        return new afz(this, i);
    }

    @Override // java.util.List
    /* renamed from: a */
    public agb<E> subList(int i, int i2) {
        afx.a(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return (agb<E>) agl.a;
        }
        return new agd(this, i, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public int a(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }
}
