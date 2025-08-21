package a2;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: Component.java */
/* loaded from: classes.dex */
public final class d<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Set<Class<? super T>> f99a;

    /* renamed from: b  reason: collision with root package name */
    public final Set<n> f100b;

    /* renamed from: c  reason: collision with root package name */
    public final int f101c;

    /* renamed from: d  reason: collision with root package name */
    public final int f102d;
    public final f<T> e;

    /* renamed from: f  reason: collision with root package name */
    public final Set<Class<?>> f103f;

    /* compiled from: Component.java */
    /* loaded from: classes.dex */
    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final HashSet f104a;

        /* renamed from: b  reason: collision with root package name */
        public final HashSet f105b;

        /* renamed from: c  reason: collision with root package name */
        public int f106c;

        /* renamed from: d  reason: collision with root package name */
        public int f107d;
        public f<T> e;

        /* renamed from: f  reason: collision with root package name */
        public HashSet f108f;

        public a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f104a = hashSet;
            this.f105b = new HashSet();
            this.f106c = 0;
            this.f107d = 0;
            this.f108f = new HashSet();
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                if (cls2 == null) {
                    throw new NullPointerException("Null interface");
                }
            }
            Collections.addAll(this.f104a, clsArr);
        }

        public final void a(n nVar) {
            if (!this.f104a.contains(nVar.f123a)) {
                this.f105b.add(nVar);
                return;
            }
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }

        public final d<T> b() {
            boolean z5;
            if (this.e != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                return new d<>(new HashSet(this.f104a), new HashSet(this.f105b), this.f106c, this.f107d, this.e, this.f108f);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public final void c(int i6) {
            boolean z5;
            if (this.f106c == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                this.f106c = i6;
                return;
            }
            throw new IllegalStateException("Instantiation type has already been set.");
        }
    }

    public d() {
        throw null;
    }

    public d(HashSet hashSet, HashSet hashSet2, int i6, int i7, f fVar, HashSet hashSet3) {
        this.f99a = Collections.unmodifiableSet(hashSet);
        this.f100b = Collections.unmodifiableSet(hashSet2);
        this.f101c = i6;
        this.f102d = i7;
        this.e = fVar;
        this.f103f = Collections.unmodifiableSet(hashSet3);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> d<T> b(T t6, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class<? super T> cls2 : clsArr) {
            if (cls2 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(hashSet, clsArr);
        return new d<>(new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new b(0, t6), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f99a.toArray()) + ">{" + this.f101c + ", type=" + this.f102d + ", deps=" + Arrays.toString(this.f100b.toArray()) + "}";
    }
}
