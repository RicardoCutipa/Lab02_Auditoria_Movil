package androidx.paging;

import java.util.List;
import kotlin.coroutines.Continuation;
import o.c54;
import o.cr3;
import o.d54;
import o.jv2;
import o.nf1;
import o.uu0;
import o.v78;
/* loaded from: classes.dex */
public abstract class PageEvent {

    /* loaded from: classes.dex */
    public static final class Insert extends PageEvent {
        public static final a g;
        public static final Insert h;
        public final LoadType a;
        public final List b;
        public final int c;
        public final int d;
        public final d54 e;
        public final d54 f;

        /* loaded from: classes.dex */
        public static final class a {
            public a() {
            }

            public static /* synthetic */ Insert d(a aVar, List list, int i, int i2, d54 d54Var, d54 d54Var2, int i3, Object obj) {
                if ((i3 & 16) != 0) {
                    d54Var2 = null;
                }
                return aVar.c(list, i, i2, d54Var, d54Var2);
            }

            public final Insert a(List list, int i, d54 d54Var, d54 d54Var2) {
                cr3.f(list, "pages");
                cr3.f(d54Var, "sourceLoadStates");
                return new Insert(LoadType.APPEND, list, -1, i, d54Var, d54Var2, null);
            }

            public final Insert b(List list, int i, d54 d54Var, d54 d54Var2) {
                cr3.f(list, "pages");
                cr3.f(d54Var, "sourceLoadStates");
                return new Insert(LoadType.PREPEND, list, i, -1, d54Var, d54Var2, null);
            }

            public final Insert c(List list, int i, int i2, d54 d54Var, d54 d54Var2) {
                cr3.f(list, "pages");
                cr3.f(d54Var, "sourceLoadStates");
                return new Insert(LoadType.REFRESH, list, i, i2, d54Var, d54Var2, null);
            }

            public final Insert e() {
                return Insert.h;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        static {
            a aVar = new a(null);
            g = aVar;
            List d = uu0.d(v78.e.a());
            c54.c.a aVar2 = c54.c.b;
            h = a.d(aVar, d, 0, 0, new d54(aVar2.b(), aVar2.a(), aVar2.a()), null, 16, null);
        }

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, d54 d54Var, d54 d54Var2, nf1 nf1Var) {
            this(loadType, list, i, i2, d54Var, d54Var2);
        }

        public static /* synthetic */ Insert e(Insert insert, LoadType loadType, List list, int i, int i2, d54 d54Var, d54 d54Var2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                loadType = insert.a;
            }
            if ((i3 & 2) != 0) {
                list = insert.b;
            }
            List list2 = list;
            if ((i3 & 4) != 0) {
                i = insert.c;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = insert.d;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                d54Var = insert.e;
            }
            d54 d54Var3 = d54Var;
            if ((i3 & 32) != 0) {
                d54Var2 = insert.f;
            }
            return insert.d(loadType, list2, i4, i5, d54Var3, d54Var2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0133  */
        /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r14v4, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Collection] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0092 -> B:18:0x00b3). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e8 -> B:27:0x00f4). Please submit an issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(o.jv2 r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instructions count: 335
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.a(o.jv2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final Insert d(LoadType loadType, List list, int i, int i2, d54 d54Var, d54 d54Var2) {
            cr3.f(loadType, "loadType");
            cr3.f(list, "pages");
            cr3.f(d54Var, "sourceLoadStates");
            return new Insert(loadType, list, i, i2, d54Var, d54Var2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Insert) {
                Insert insert = (Insert) obj;
                return this.a == insert.a && cr3.a(this.b, insert.b) && this.c == insert.c && this.d == insert.d && cr3.a(this.e, insert.e) && cr3.a(this.f, insert.f);
            }
            return false;
        }

        public final LoadType f() {
            return this.a;
        }

        public final d54 g() {
            return this.f;
        }

        public final List h() {
            return this.b;
        }

        public int hashCode() {
            int hashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode()) * 31;
            d54 d54Var = this.f;
            return hashCode + (d54Var == null ? 0 : d54Var.hashCode());
        }

        public final int i() {
            return this.d;
        }

        public final int j() {
            return this.c;
        }

        public final d54 k() {
            return this.e;
        }

        public String toString() {
            return "Insert(loadType=" + this.a + ", pages=" + this.b + ", placeholdersBefore=" + this.c + ", placeholdersAfter=" + this.d + ", sourceLoadStates=" + this.e + ", mediatorLoadStates=" + this.f + ')';
        }

        public Insert(LoadType loadType, List list, int i, int i2, d54 d54Var, d54 d54Var2) {
            super(null);
            this.a = loadType;
            this.b = list;
            this.c = i;
            this.d = i2;
            this.e = d54Var;
            this.f = d54Var2;
            boolean z = false;
            if (loadType == LoadType.APPEND || i >= 0) {
                if (loadType == LoadType.PREPEND || i2 >= 0) {
                    if (!((loadType != LoadType.REFRESH || (list.isEmpty() ^ true)) ? true : true)) {
                        throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.".toString());
                    }
                    return;
                }
                throw new IllegalArgumentException(cr3.o("Append insert defining placeholdersAfter must be > 0, but was ", Integer.valueOf(i())).toString());
            }
            throw new IllegalArgumentException(cr3.o("Prepend insert defining placeholdersBefore must be > 0, but was ", Integer.valueOf(j())).toString());
        }
    }

    /* loaded from: classes.dex */
    public static final class a extends PageEvent {
        public final LoadType a;
        public final int b;
        public final int c;
        public final int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LoadType loadType, int i, int i2, int i3) {
            super(null);
            boolean z;
            boolean z2;
            cr3.f(loadType, "loadType");
            this.a = loadType;
            this.b = i;
            this.c = i2;
            this.d = i3;
            if (loadType != LoadType.REFRESH) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (f() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (i3 >= 0) {
                        return;
                    }
                    throw new IllegalArgumentException(cr3.o("Invalid placeholdersRemaining ", Integer.valueOf(g())).toString());
                }
                throw new IllegalArgumentException(cr3.o("Drop count must be > 0, but was ", Integer.valueOf(f())).toString());
            }
            throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND".toString());
        }

        public final LoadType c() {
            return this.a;
        }

        public final int d() {
            return this.c;
        }

        public final int e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
            }
            return false;
        }

        public final int f() {
            return (this.c - this.b) + 1;
        }

        public final int g() {
            return this.d;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }

        public String toString() {
            return "Drop(loadType=" + this.a + ", minPageOffset=" + this.b + ", maxPageOffset=" + this.c + ", placeholdersRemaining=" + this.d + ')';
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends PageEvent {
        public final d54 a;
        public final d54 b;

        public /* synthetic */ b(d54 d54Var, d54 d54Var2, int i, nf1 nf1Var) {
            this(d54Var, (i & 2) != 0 ? null : d54Var2);
        }

        public final d54 c() {
            return this.b;
        }

        public final d54 d() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            d54 d54Var = this.b;
            return hashCode + (d54Var == null ? 0 : d54Var.hashCode());
        }

        public String toString() {
            return "LoadStateUpdate(source=" + this.a + ", mediator=" + this.b + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d54 d54Var, d54 d54Var2) {
            super(null);
            cr3.f(d54Var, "source");
            this.a = d54Var;
            this.b = d54Var2;
        }
    }

    public PageEvent() {
    }

    public Object a(jv2 jv2Var, Continuation continuation) {
        return b(this, jv2Var, continuation);
    }

    public /* synthetic */ PageEvent(nf1 nf1Var) {
        this();
    }

    public static /* synthetic */ Object b(PageEvent pageEvent, jv2 jv2Var, Continuation continuation) {
        return pageEvent;
    }
}
