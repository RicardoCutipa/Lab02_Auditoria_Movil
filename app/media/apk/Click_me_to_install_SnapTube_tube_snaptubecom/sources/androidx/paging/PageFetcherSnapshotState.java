package androidx.paging;

import androidx.core.app.NotificationCompat;
import androidx.paging.PageEvent;
import androidx.paging.PagingSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.c54;
import o.cr3;
import o.dd8;
import o.dz4;
import o.io2;
import o.iz4;
import o.jl5;
import o.jz4;
import o.kk0;
import o.ml5;
import o.mo2;
import o.nf1;
import o.tb6;
import o.uu0;
import o.uv8;
import o.v78;
import o.vu0;
import o.yj0;
/* loaded from: classes.dex */
public final class PageFetcherSnapshotState {
    public final jl5 a;
    public final List b;
    public final List c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final yj0 i;
    public final yj0 j;
    public final Map k;
    public dz4 l;

    /* loaded from: classes.dex */
    public static final class a {
        public final jl5 a;
        public final iz4 b;
        public final PageFetcherSnapshotState c;

        public a(jl5 jl5Var) {
            cr3.f(jl5Var, "config");
            this.a = jl5Var;
            this.b = jz4.b(false, 1, null);
            this.c = new PageFetcherSnapshotState(jl5Var, null);
        }

        public static final /* synthetic */ iz4 a(a aVar) {
            return aVar.b;
        }

        public static final /* synthetic */ PageFetcherSnapshotState b(a aVar) {
            return aVar.c;
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            a = iArr;
        }
    }

    public /* synthetic */ PageFetcherSnapshotState(jl5 jl5Var, nf1 nf1Var) {
        this(jl5Var);
    }

    public final io2 e() {
        return mo2.N(mo2.n(this.j), new PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1(this, null));
    }

    public final io2 f() {
        return mo2.N(mo2.n(this.i), new PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1(this, null));
    }

    public final ml5 g(uv8.a aVar) {
        Integer valueOf;
        int size;
        List J0 = CollectionsKt___CollectionsKt.J0(this.c);
        if (aVar == null) {
            valueOf = null;
        } else {
            int o2 = o();
            int i = -l();
            int l = vu0.l(m()) - l();
            int g = aVar.g();
            if (i < g) {
                int i2 = i;
                while (true) {
                    int i3 = i2 + 1;
                    if (i2 > l) {
                        size = this.a.a;
                    } else {
                        size = ((PagingSource.b.c) m().get(i2 + l())).a().size();
                    }
                    o2 += size;
                    if (i3 >= g) {
                        break;
                    }
                    i2 = i3;
                }
            }
            int f = o2 + aVar.f();
            if (aVar.g() < i) {
                f -= this.a.a;
            }
            valueOf = Integer.valueOf(f);
        }
        return new ml5(J0, valueOf, this.a, o());
    }

    public final void h(PageEvent.a aVar) {
        boolean z;
        cr3.f(aVar, NotificationCompat.CATEGORY_EVENT);
        if (aVar.f() <= this.c.size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.k.remove(aVar.c());
            this.l.b(aVar.c(), c54.c.b.b());
            int i = b.a[aVar.c().ordinal()];
            if (i != 2) {
                if (i == 3) {
                    int f = aVar.f();
                    for (int i2 = 0; i2 < f; i2++) {
                        this.b.remove(m().size() - 1);
                    }
                    s(aVar.g());
                    int i3 = this.h + 1;
                    this.h = i3;
                    this.j.n(Integer.valueOf(i3));
                    return;
                }
                throw new IllegalArgumentException(cr3.o("cannot drop ", aVar.c()));
            }
            int f2 = aVar.f();
            for (int i4 = 0; i4 < f2; i4++) {
                this.b.remove(0);
            }
            this.d -= aVar.f();
            t(aVar.g());
            int i5 = this.g + 1;
            this.g = i5;
            this.i.n(Integer.valueOf(i5));
            return;
        }
        throw new IllegalStateException(("invalid drop count. have " + m().size() + " but wanted to drop " + aVar.f()).toString());
    }

    public final PageEvent.a i(LoadType loadType, uv8 uv8Var) {
        boolean z;
        int l;
        int l2;
        int n;
        int size;
        int c;
        cr3.f(loadType, "loadType");
        cr3.f(uv8Var, "hint");
        PageEvent.a aVar = null;
        if (this.a.e == Integer.MAX_VALUE || this.c.size() <= 2 || q() <= this.a.e) {
            return null;
        }
        int i = 0;
        if (loadType != LoadType.REFRESH) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < this.c.size() && q() - i3 > this.a.e) {
                int[] iArr = b.a;
                if (iArr[loadType.ordinal()] == 2) {
                    size = ((PagingSource.b.c) this.c.get(i2)).a().size();
                } else {
                    List list = this.c;
                    size = ((PagingSource.b.c) list.get(vu0.l(list) - i2)).a().size();
                }
                if (iArr[loadType.ordinal()] == 2) {
                    c = uv8Var.d();
                } else {
                    c = uv8Var.c();
                }
                if ((c - i3) - size < this.a.b) {
                    break;
                }
                i3 += size;
                i2++;
            }
            if (i2 != 0) {
                int[] iArr2 = b.a;
                if (iArr2[loadType.ordinal()] == 2) {
                    l = -this.d;
                } else {
                    l = (vu0.l(this.c) - this.d) - (i2 - 1);
                }
                if (iArr2[loadType.ordinal()] == 2) {
                    l2 = (i2 - 1) - this.d;
                } else {
                    l2 = vu0.l(this.c) - this.d;
                }
                if (this.a.c) {
                    if (loadType == LoadType.PREPEND) {
                        n = o();
                    } else {
                        n = n();
                    }
                    i = n + i3;
                }
                aVar = new PageEvent.a(loadType, l, l2, i);
            }
            return aVar;
        }
        throw new IllegalArgumentException(cr3.o("Drop LoadType must be PREPEND or APPEND, but got ", loadType).toString());
    }

    public final int j(LoadType loadType) {
        cr3.f(loadType, "loadType");
        int i = b.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.h;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.g;
        }
        throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
    }

    public final Map k() {
        return this.k;
    }

    public final int l() {
        return this.d;
    }

    public final List m() {
        return this.c;
    }

    public final int n() {
        if (this.a.c) {
            return this.f;
        }
        return 0;
    }

    public final int o() {
        if (this.a.c) {
            return this.e;
        }
        return 0;
    }

    public final dz4 p() {
        return this.l;
    }

    public final int q() {
        int i = 0;
        for (PagingSource.b.c cVar : this.c) {
            i += cVar.a().size();
        }
        return i;
    }

    public final boolean r(int i, LoadType loadType, PagingSource.b.c cVar) {
        boolean z;
        int c;
        int b2;
        cr3.f(loadType, "loadType");
        cr3.f(cVar, "page");
        int i2 = b.a[loadType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (!this.c.isEmpty()) {
                        if (i != this.h) {
                            return false;
                        }
                        this.b.add(cVar);
                        if (cVar.b() == Integer.MIN_VALUE) {
                            b2 = tb6.c(n() - cVar.a().size(), 0);
                        } else {
                            b2 = cVar.b();
                        }
                        s(b2);
                        this.k.remove(LoadType.APPEND);
                    } else {
                        throw new IllegalStateException("should've received an init before append".toString());
                    }
                }
            } else if (!this.c.isEmpty()) {
                if (i != this.g) {
                    return false;
                }
                this.b.add(0, cVar);
                this.d++;
                if (cVar.c() == Integer.MIN_VALUE) {
                    c = tb6.c(o() - cVar.a().size(), 0);
                } else {
                    c = cVar.c();
                }
                t(c);
                this.k.remove(LoadType.PREPEND);
            } else {
                throw new IllegalStateException("should've received an init before prepend".toString());
            }
        } else if (this.c.isEmpty()) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.b.add(cVar);
                this.d = 0;
                s(cVar.b());
                t(cVar.c());
            } else {
                throw new IllegalStateException("init loadId must be the initial value, 0".toString());
            }
        } else {
            throw new IllegalStateException("cannot receive multiple init calls".toString());
        }
        return true;
    }

    public final void s(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this.f = i;
    }

    public final void t(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this.e = i;
    }

    public final PageEvent u(PagingSource.b.c cVar, LoadType loadType) {
        cr3.f(cVar, "<this>");
        cr3.f(loadType, "loadType");
        int[] iArr = b.a;
        int i = iArr[loadType.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = (this.c.size() - this.d) - 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 0 - this.d;
            }
        }
        List d = uu0.d(new v78(i2, cVar.a()));
        int i3 = iArr[loadType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return PageEvent.Insert.g.a(d, n(), this.l.d(), null);
                }
                throw new NoWhenBranchMatchedException();
            }
            return PageEvent.Insert.g.b(d, o(), this.l.d(), null);
        }
        return PageEvent.Insert.g.c(d, o(), n(), this.l.d(), null);
    }

    public PageFetcherSnapshotState(jl5 jl5Var) {
        this.a = jl5Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = arrayList;
        this.i = kk0.b(-1, null, null, 6, null);
        this.j = kk0.b(-1, null, null, 6, null);
        this.k = new LinkedHashMap();
        dz4 dz4Var = new dz4();
        dz4Var.b(LoadType.REFRESH, c54.b.b);
        dd8 dd8Var = dd8.a;
        this.l = dz4Var;
    }
}
