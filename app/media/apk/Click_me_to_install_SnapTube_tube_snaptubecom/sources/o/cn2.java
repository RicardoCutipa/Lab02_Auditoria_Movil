package o;

import androidx.core.app.NotificationCompat;
import androidx.paging.LoadType;
import androidx.paging.PageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.c54;
/* loaded from: classes.dex */
public final class cn2 {
    public int a;
    public int b;
    public final kotlin.collections.c c = new kotlin.collections.c();
    public final dz4 d = new dz4();
    public d54 e;
    public boolean f;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.PREPEND.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
            iArr[LoadType.REFRESH.ordinal()] = 3;
            a = iArr;
        }
    }

    public final void a(PageEvent pageEvent) {
        cr3.f(pageEvent, NotificationCompat.CATEGORY_EVENT);
        this.f = true;
        if (pageEvent instanceof PageEvent.Insert) {
            c((PageEvent.Insert) pageEvent);
        } else if (pageEvent instanceof PageEvent.a) {
            e((PageEvent.a) pageEvent);
        } else if (pageEvent instanceof PageEvent.b) {
            d((PageEvent.b) pageEvent);
        }
    }

    public final List b() {
        if (!this.f) {
            return vu0.j();
        }
        ArrayList arrayList = new ArrayList();
        d54 d = this.d.d();
        if (!this.c.isEmpty()) {
            arrayList.add(PageEvent.Insert.g.c(CollectionsKt___CollectionsKt.J0(this.c), this.a, this.b, d, this.e));
        } else {
            arrayList.add(new PageEvent.b(d, this.e));
        }
        return arrayList;
    }

    public final void c(PageEvent.Insert insert) {
        this.d.c(insert.k());
        this.e = insert.g();
        int i = a.a[insert.f().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.c.clear();
                    this.b = insert.i();
                    this.a = insert.j();
                    this.c.addAll(insert.h());
                    return;
                }
                return;
            }
            this.b = insert.i();
            this.c.addAll(insert.h());
            return;
        }
        this.a = insert.j();
        Iterator it2 = tb6.m(insert.h().size() - 1, 0).iterator();
        while (it2.hasNext()) {
            this.c.addFirst(insert.h().get(((lp3) it2).a()));
        }
    }

    public final void d(PageEvent.b bVar) {
        this.d.c(bVar.d());
        this.e = bVar.c();
    }

    public final void e(PageEvent.a aVar) {
        this.d.b(aVar.c(), c54.c.b.b());
        int i = a.a[aVar.c().ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                this.b = aVar.g();
                int f = aVar.f();
                while (i2 < f) {
                    this.c.removeLast();
                    i2++;
                }
                return;
            }
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.a = aVar.g();
        int f2 = aVar.f();
        while (i2 < f2) {
            this.c.removeFirst();
            i2++;
        }
    }
}
