package androidx.paging;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import o.cr3;
import o.dd8;
import o.fr3;
import o.ml5;
import o.nf1;
import o.tu2;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public abstract class PagingSource {
    public final fr3 a = new fr3(new vu2() { // from class: androidx.paging.PagingSource$invalidateCallbackTracker$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((tu2) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull tu2 tu2Var) {
            cr3.f(tu2Var, "it");
            tu2Var.invoke();
        }
    }, null, 2, null);

    /* loaded from: classes.dex */
    public static abstract class a {
        public static final b c = new b(null);
        public final int a;
        public final boolean b;

        /* renamed from: androidx.paging.PagingSource$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0030a extends a {
            public final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0030a(Object obj, int i, boolean z) {
                super(i, z, null);
                cr3.f(obj, "key");
                this.d = obj;
            }

            public Object b() {
                return this.d;
            }
        }

        /* loaded from: classes.dex */
        public static final class b {

            /* renamed from: androidx.paging.PagingSource$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public /* synthetic */ class C0031a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[LoadType.values().length];
                    iArr[LoadType.REFRESH.ordinal()] = 1;
                    iArr[LoadType.PREPEND.ordinal()] = 2;
                    iArr[LoadType.APPEND.ordinal()] = 3;
                    a = iArr;
                }
            }

            public b() {
            }

            public final a a(LoadType loadType, Object obj, int i, boolean z) {
                cr3.f(loadType, "loadType");
                int i2 = C0031a.a[loadType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            if (obj != null) {
                                return new C0030a(obj, i, z);
                            }
                            throw new IllegalArgumentException("key cannot be null for append".toString());
                        }
                        throw new NoWhenBranchMatchedException();
                    } else if (obj != null) {
                        return new c(obj, i, z);
                    } else {
                        throw new IllegalArgumentException("key cannot be null for prepend".toString());
                    }
                }
                return new d(obj, i, z);
            }

            public /* synthetic */ b(nf1 nf1Var) {
                this();
            }
        }

        /* loaded from: classes.dex */
        public static final class c extends a {
            public final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object obj, int i, boolean z) {
                super(i, z, null);
                cr3.f(obj, "key");
                this.d = obj;
            }

            public Object b() {
                return this.d;
            }
        }

        /* loaded from: classes.dex */
        public static final class d extends a {
            public final Object d;

            public d(Object obj, int i, boolean z) {
                super(i, z, null);
                this.d = obj;
            }
        }

        public /* synthetic */ a(int i, boolean z, nf1 nf1Var) {
            this(i, z);
        }

        public final int a() {
            return this.a;
        }

        public a(int i, boolean z) {
            this.a = i;
            this.b = z;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {

        /* loaded from: classes.dex */
        public static final class a extends b {
            public final Throwable a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable th) {
                super(null);
                cr3.f(th, "throwable");
                this.a = th;
            }

            public final Throwable a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && cr3.a(this.a, ((a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Error(throwable=" + this.a + ')';
            }
        }

        /* renamed from: androidx.paging.PagingSource$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0032b extends b {
            public C0032b() {
                super(null);
            }
        }

        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }

        /* loaded from: classes.dex */
        public static final class c extends b {
            public static final a f = new a(null);
            public static final c g = new c(vu0.j(), null, null, 0, 0);
            public final List a;
            public final Object b;
            public final Object c;
            public final int d;
            public final int e;

            /* loaded from: classes.dex */
            public static final class a {
                public a() {
                }

                public /* synthetic */ a(nf1 nf1Var) {
                    this();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list, Object obj, Object obj2, int i, int i2) {
                super(null);
                cr3.f(list, "data");
                this.a = list;
                this.b = obj;
                this.c = obj2;
                this.d = i;
                this.e = i2;
                boolean z = true;
                if (!(i == Integer.MIN_VALUE || i >= 0)) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative".toString());
                }
                if (i2 != Integer.MIN_VALUE && i2 < 0) {
                    z = false;
                }
                if (!z) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative".toString());
                }
            }

            public final List a() {
                return this.a;
            }

            public final int b() {
                return this.e;
            }

            public final int c() {
                return this.d;
            }

            public final Object d() {
                return this.c;
            }

            public final Object e() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    return cr3.a(this.a, cVar.a) && cr3.a(this.b, cVar.b) && cr3.a(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e;
                }
                return false;
            }

            public int hashCode() {
                int hashCode = this.a.hashCode() * 31;
                Object obj = this.b;
                int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
                Object obj2 = this.c;
                return ((((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.d) * 31) + this.e;
            }

            public String toString() {
                return "Page(data=" + this.a + ", prevKey=" + this.b + ", nextKey=" + this.c + ", itemsBefore=" + this.d + ", itemsAfter=" + this.e + ')';
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public c(List list, Object obj, Object obj2) {
                this(list, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
                cr3.f(list, "data");
            }
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public abstract Object c(ml5 ml5Var);

    public final void d() {
        this.a.b();
    }

    public abstract Object e(a aVar, Continuation continuation);

    public final void f(tu2 tu2Var) {
        cr3.f(tu2Var, "onInvalidatedCallback");
        this.a.c(tu2Var);
    }

    public final void g(tu2 tu2Var) {
        cr3.f(tu2Var, "onInvalidatedCallback");
        this.a.d(tu2Var);
    }
}
