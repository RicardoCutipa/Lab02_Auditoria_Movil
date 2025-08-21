package o;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes.dex */
public final class yy0 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;

    public /* synthetic */ yy0(List list, List list2, List list3, List list4, nf1 nf1Var) {
        this(list, list2, list3, list4);
    }

    public final List a() {
        return this.d;
    }

    public final List b() {
        return this.c;
    }

    public final List c() {
        return this.a;
    }

    public final List d() {
        return this.b;
    }

    public final a e() {
        return new a(this);
    }

    public yy0(List list, List list2, List list3, List list4) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    /* loaded from: classes.dex */
    public static final class a {
        public final List a;
        public final List b;
        public final List c;
        public final List d;

        public a() {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = new ArrayList();
        }

        public final a a(me1 me1Var) {
            cr3.f(me1Var, "decoder");
            this.d.add(me1Var);
            return this;
        }

        public final a b(vg2 vg2Var, Class cls) {
            cr3.f(vg2Var, "fetcher");
            cr3.f(cls, "type");
            this.c.add(ca8.a(vg2Var, cls));
            return this;
        }

        public final a c(bi4 bi4Var, Class cls) {
            cr3.f(bi4Var, "mapper");
            cr3.f(cls, "type");
            this.b.add(ca8.a(bi4Var, cls));
            return this;
        }

        public final yy0 d() {
            return new yy0(CollectionsKt___CollectionsKt.J0(this.a), CollectionsKt___CollectionsKt.J0(this.b), CollectionsKt___CollectionsKt.J0(this.c), CollectionsKt___CollectionsKt.J0(this.d), null);
        }

        public a(yy0 yy0Var) {
            cr3.f(yy0Var, "registry");
            this.a = CollectionsKt___CollectionsKt.M0(yy0Var.c());
            this.b = CollectionsKt___CollectionsKt.M0(yy0Var.d());
            this.c = CollectionsKt___CollectionsKt.M0(yy0Var.b());
            this.d = CollectionsKt___CollectionsKt.M0(yy0Var.a());
        }
    }

    public yy0() {
        this(vu0.j(), vu0.j(), vu0.j(), vu0.j());
    }
}
