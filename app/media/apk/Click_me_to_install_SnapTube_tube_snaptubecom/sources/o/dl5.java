package o;

import androidx.paging.LoadType;
import androidx.paging.PageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.c54;
import o.uv8;
/* loaded from: classes.dex */
public final class dl5 implements fc5 {
    public static final a e = new a(null);
    public static final dl5 f = new dl5(PageEvent.Insert.g.e());
    public final List a;
    public int b;
    public int c;
    public int d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final dl5 a() {
            return dl5.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(int i, int i2);

        void b(LoadType loadType, boolean z, c54 c54Var);

        void c(d54 d54Var, d54 d54Var2);

        void onInserted(int i, int i2);

        void onRemoved(int i, int i2);
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            a = iArr;
        }
    }

    public dl5(PageEvent.Insert insert) {
        cr3.f(insert, "insertEvent");
        this.a = CollectionsKt___CollectionsKt.M0(insert.h());
        this.b = k(insert.h());
        this.c = insert.j();
        this.d = insert.i();
    }

    @Override // o.fc5
    public int a() {
        return c() + b() + d();
    }

    @Override // o.fc5
    public int b() {
        return this.b;
    }

    @Override // o.fc5
    public int c() {
        return this.c;
    }

    @Override // o.fc5
    public int d() {
        return this.d;
    }

    @Override // o.fc5
    public Object e(int i) {
        int size = this.a.size();
        int i2 = 0;
        while (i2 < size) {
            int size2 = ((v78) this.a.get(i2)).b().size();
            if (size2 > i) {
                break;
            }
            i -= size2;
            i2++;
        }
        return ((v78) this.a.get(i2)).b().get(i);
    }

    public final uv8.a g(int i) {
        int i2 = 0;
        int c2 = i - c();
        while (c2 >= ((v78) this.a.get(i2)).b().size() && i2 < vu0.l(this.a)) {
            c2 -= ((v78) this.a.get(i2)).b().size();
            i2++;
        }
        return ((v78) this.a.get(i2)).f(c2, i - c(), ((a() - i) - d()) - 1, m(), n());
    }

    public final void h(int i) {
        if (i >= 0 && i < a()) {
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + a());
    }

    public final void i(PageEvent.a aVar, b bVar) {
        int i;
        int a2 = a();
        LoadType c2 = aVar.c();
        LoadType loadType = LoadType.PREPEND;
        if (c2 == loadType) {
            int c3 = c();
            this.b = b() - j(new pp3(aVar.e(), aVar.d()));
            this.c = aVar.g();
            int a3 = a() - a2;
            if (a3 > 0) {
                bVar.onInserted(0, a3);
            } else if (a3 < 0) {
                bVar.onRemoved(0, -a3);
            }
            int max = Math.max(0, c3 + a3);
            int g = aVar.g() - max;
            if (g > 0) {
                bVar.a(max, g);
            }
            bVar.b(loadType, false, c54.c.b.b());
            return;
        }
        int d = d();
        this.b = b() - j(new pp3(aVar.e(), aVar.d()));
        this.d = aVar.g();
        int a4 = a() - a2;
        if (a4 > 0) {
            bVar.onInserted(a2, a4);
        } else if (a4 < 0) {
            bVar.onRemoved(a2 + a4, -a4);
        }
        if (a4 < 0) {
            i = Math.min(d, -a4);
        } else {
            i = 0;
        }
        int g2 = aVar.g() - (d - i);
        if (g2 > 0) {
            bVar.a(a() - aVar.g(), g2);
        }
        bVar.b(LoadType.APPEND, false, c54.c.b.b());
    }

    public final int j(pp3 pp3Var) {
        Iterator it2 = this.a.iterator();
        int i = 0;
        while (it2.hasNext()) {
            v78 v78Var = (v78) it2.next();
            int[] e2 = v78Var.e();
            int length = e2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (pp3Var.i(e2[i2])) {
                    i += v78Var.b().size();
                    it2.remove();
                    break;
                } else {
                    i2++;
                }
            }
        }
        return i;
    }

    public final int k(List list) {
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((v78) it2.next()).b().size();
        }
        return i;
    }

    public final Object l(int i) {
        h(i);
        int c2 = i - c();
        if (c2 >= 0 && c2 < b()) {
            return e(c2);
        }
        return null;
    }

    public final int m() {
        Integer O = ArraysKt___ArraysKt.O(((v78) CollectionsKt___CollectionsKt.X(this.a)).e());
        cr3.c(O);
        return O.intValue();
    }

    public final int n() {
        Integer N = ArraysKt___ArraysKt.N(((v78) CollectionsKt___CollectionsKt.k0(this.a)).e());
        cr3.c(N);
        return N.intValue();
    }

    public final uv8.b o() {
        int b2 = b() / 2;
        return new uv8.b(b2, b2, m(), n());
    }

    public final void p(PageEvent.Insert insert, b bVar) {
        int k = k(insert.h());
        int a2 = a();
        int i = c.a[insert.f().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    int min = Math.min(d(), k);
                    int c2 = c() + b();
                    int i2 = k - min;
                    List list = this.a;
                    list.addAll(list.size(), insert.h());
                    this.b = b() + k;
                    this.d = insert.i();
                    bVar.a(c2, min);
                    bVar.onInserted(c2 + min, i2);
                    int a3 = (a() - a2) - i2;
                    if (a3 > 0) {
                        bVar.onInserted(a() - a3, a3);
                    } else if (a3 < 0) {
                        bVar.onRemoved(a(), -a3);
                    }
                }
            } else {
                int min2 = Math.min(c(), k);
                int i3 = k - min2;
                this.a.addAll(0, insert.h());
                this.b = b() + k;
                this.c = insert.j();
                bVar.a(c() - min2, min2);
                bVar.onInserted(0, i3);
                int a4 = (a() - a2) - i3;
                if (a4 > 0) {
                    bVar.onInserted(0, a4);
                } else if (a4 < 0) {
                    bVar.onRemoved(0, -a4);
                }
            }
            bVar.c(insert.k(), insert.g());
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void q(PageEvent pageEvent, b bVar) {
        cr3.f(pageEvent, "pageEvent");
        cr3.f(bVar, "callback");
        if (pageEvent instanceof PageEvent.Insert) {
            p((PageEvent.Insert) pageEvent, bVar);
        } else if (pageEvent instanceof PageEvent.a) {
            i((PageEvent.a) pageEvent, bVar);
        } else if (pageEvent instanceof PageEvent.b) {
            PageEvent.b bVar2 = (PageEvent.b) pageEvent;
            bVar.c(bVar2.d(), bVar2.c());
        }
    }

    public final is3 r() {
        int c2 = c();
        int d = d();
        List<v78> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (v78 v78Var : list) {
            av0.x(arrayList, v78Var.b());
        }
        return new is3(c2, d, arrayList);
    }

    public String toString() {
        int b2 = b();
        ArrayList arrayList = new ArrayList(b2);
        for (int i = 0; i < b2; i++) {
            arrayList.add(e(i));
        }
        String i0 = CollectionsKt___CollectionsKt.i0(arrayList, null, null, null, 0, null, null, 63, null);
        return "[(" + c() + " placeholders), " + i0 + ", (" + d() + " placeholders)]";
    }
}
