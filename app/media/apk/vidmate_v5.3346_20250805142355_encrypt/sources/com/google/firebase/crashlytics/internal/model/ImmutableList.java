package com.google.firebase.crashlytics.internal.model;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class ImmutableList<E> implements List<E>, RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final List<E> f879a;

    public ImmutableList(List<E> list) {
        this.f879a = Collections.unmodifiableList(list);
    }

    public static <E> ImmutableList<E> from(E... eArr) {
        return new ImmutableList<>(Arrays.asList(eArr));
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        return this.f879a.add(e);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f879a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f879a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f879a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f879a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f879a.equals(obj);
    }

    @Override // java.util.List
    public E get(int i6) {
        return this.f879a.get(i6);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f879a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f879a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f879a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f879a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f879a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f879a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f879a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f879a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f879a.retainAll(collection);
    }

    @Override // java.util.List
    public E set(int i6, E e) {
        return this.f879a.set(i6, e);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f879a.size();
    }

    @Override // java.util.List
    public List<E> subList(int i6, int i7) {
        return this.f879a.subList(i6, i7);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f879a.toArray();
    }

    public static <E> ImmutableList<E> from(List<E> list) {
        return new ImmutableList<>(list);
    }

    @Override // java.util.List
    public void add(int i6, E e) {
        this.f879a.add(i6, e);
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection<? extends E> collection) {
        return this.f879a.addAll(i6, collection);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i6) {
        return this.f879a.listIterator(i6);
    }

    @Override // java.util.List
    public E remove(int i6) {
        return this.f879a.remove(i6);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f879a.toArray(tArr);
    }
}
