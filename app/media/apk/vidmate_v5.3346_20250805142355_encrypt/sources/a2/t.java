package a2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: RestrictedComponentContainer.java */
/* loaded from: classes.dex */
public final class t extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final Set<Class<?>> f133a;

    /* renamed from: b  reason: collision with root package name */
    public final Set<Class<?>> f134b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<Class<?>> f135c;

    /* renamed from: d  reason: collision with root package name */
    public final Set<Class<?>> f136d;
    public final e e;

    /* compiled from: RestrictedComponentContainer.java */
    /* loaded from: classes.dex */
    public static class a implements h2.c {

        /* renamed from: a  reason: collision with root package name */
        public final h2.c f137a;

        public a(h2.c cVar) {
            this.f137a = cVar;
        }
    }

    public t(d dVar, k kVar) {
        boolean z5;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (n nVar : dVar.f100b) {
            if (nVar.f125c == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                if (nVar.f124b == 2) {
                    hashSet3.add(nVar.f123a);
                } else {
                    hashSet.add(nVar.f123a);
                }
            } else if (nVar.f124b == 2) {
                hashSet4.add(nVar.f123a);
            } else {
                hashSet2.add(nVar.f123a);
            }
        }
        if (!dVar.f103f.isEmpty()) {
            hashSet.add(h2.c.class);
        }
        this.f133a = Collections.unmodifiableSet(hashSet);
        this.f134b = Collections.unmodifiableSet(hashSet2);
        this.f135c = Collections.unmodifiableSet(hashSet3);
        this.f136d = Collections.unmodifiableSet(hashSet4);
        Set<Class<?>> set = dVar.f103f;
        this.e = kVar;
    }

    @Override // a2.a, a2.e
    public final <T> T a(Class<T> cls) {
        if (this.f133a.contains(cls)) {
            T t6 = (T) this.e.a(cls);
            if (!cls.equals(h2.c.class)) {
                return t6;
            }
            return (T) new a((h2.c) t6);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // a2.e
    public final <T> l2.a<T> b(Class<T> cls) {
        if (this.f134b.contains(cls)) {
            return this.e.b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // a2.e
    public final l2.a c() {
        if (this.f136d.contains(s2.d.class)) {
            return this.e.c();
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", s2.d.class));
    }

    @Override // a2.a, a2.e
    public final Set e() {
        if (this.f135c.contains(s2.d.class)) {
            return this.e.e();
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", s2.d.class));
    }
}
