package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.NavDestination;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.dd8;
import o.ix3;
import o.ji7;
import o.ki7;
import o.nf1;
import o.u15;
import o.vu0;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public class NavGraph extends NavDestination implements Iterable, ix3 {
    public static final Companion p = new Companion(null);
    public final ji7 l;
    public int m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f51o;

    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public final NavDestination a(NavGraph navGraph) {
            cr3.f(navGraph, "<this>");
            return (NavDestination) SequencesKt___SequencesKt.w(SequencesKt__SequencesKt.h(navGraph.x(navGraph.D()), new vu2() { // from class: androidx.navigation.NavGraph$Companion$findStartDestination$1
                @Override // o.vu2
                @Nullable
                public final NavDestination invoke(@NotNull NavDestination navDestination) {
                    cr3.f(navDestination, "it");
                    if (navDestination instanceof NavGraph) {
                        NavGraph navGraph2 = (NavGraph) navDestination;
                        return navGraph2.x(navGraph2.D());
                    }
                    return null;
                }
            }));
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class a implements Iterator, ix3 {
        public int a = -1;
        public boolean b;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public NavDestination next() {
            if (hasNext()) {
                this.b = true;
                ji7 B = NavGraph.this.B();
                int i = this.a + 1;
                this.a = i;
                Object r = B.r(i);
                cr3.e(r, "nodes.valueAt(++index)");
                return (NavDestination) r;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a + 1 < NavGraph.this.B().q()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b) {
                ji7 B = NavGraph.this.B();
                ((NavDestination) B.r(this.a)).t(null);
                B.o(this.a);
                this.a--;
                this.b = false;
                return;
            }
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator navigator) {
        super(navigator);
        cr3.f(navigator, "navGraphNavigator");
        this.l = new ji7();
    }

    public final NavDestination A(String str, boolean z) {
        cr3.f(str, "route");
        NavDestination navDestination = (NavDestination) this.l.g(NavDestination.j.a(str).hashCode());
        if (navDestination == null) {
            if (z && m() != null) {
                NavGraph m = m();
                cr3.c(m);
                return m.z(str);
            }
            return null;
        }
        return navDestination;
    }

    public final ji7 B() {
        return this.l;
    }

    public final String C() {
        if (this.n == null) {
            String str = this.f51o;
            if (str == null) {
                str = String.valueOf(this.m);
            }
            this.n = str;
        }
        String str2 = this.n;
        cr3.c(str2);
        return str2;
    }

    public final int D() {
        return this.m;
    }

    public final String E() {
        return this.f51o;
    }

    public final void F(int i) {
        G(i);
    }

    public final void G(int i) {
        if (i != k()) {
            if (this.f51o != null) {
                H(null);
            }
            this.m = i;
            this.n = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i + " cannot use the same id as the graph " + this).toString());
    }

    public final void H(String str) {
        int hashCode;
        if (str == null) {
            hashCode = 0;
        } else if (!cr3.a(str, n())) {
            if (!wq7.A(str)) {
                hashCode = NavDestination.j.a(str).hashCode();
            } else {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
        } else {
            throw new IllegalArgumentException(("Start destination " + ((Object) str) + " cannot use the same route as the graph " + this).toString());
        }
        this.m = hashCode;
        this.f51o = str;
    }

    @Override // androidx.navigation.NavDestination
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NavGraph)) {
            return false;
        }
        List F = SequencesKt___SequencesKt.F(SequencesKt__SequencesKt.c(ki7.a(this.l)));
        NavGraph navGraph = (NavGraph) obj;
        Iterator a2 = ki7.a(navGraph.l);
        while (a2.hasNext()) {
            F.remove((NavDestination) a2.next());
        }
        if (!super.equals(obj) || this.l.q() != navGraph.l.q() || D() != navGraph.D() || !F.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.navigation.NavDestination
    public int hashCode() {
        int D = D();
        ji7 ji7Var = this.l;
        int q = ji7Var.q();
        for (int i = 0; i < q; i++) {
            D = (((D * 31) + ji7Var.l(i)) * 31) + ((NavDestination) ji7Var.r(i)).hashCode();
        }
        return D;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a();
    }

    @Override // androidx.navigation.NavDestination
    public String j() {
        if (k() != 0) {
            return super.j();
        }
        return "the root navigation";
    }

    @Override // androidx.navigation.NavDestination
    public NavDestination.a o(u15 u15Var) {
        cr3.f(u15Var, "navDeepLinkRequest");
        NavDestination.a o2 = super.o(u15Var);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            NavDestination.a o3 = ((NavDestination) it2.next()).o(u15Var);
            if (o3 != null) {
                arrayList.add(o3);
            }
        }
        return (NavDestination.a) CollectionsKt___CollectionsKt.m0(vu0.n(o2, (NavDestination.a) CollectionsKt___CollectionsKt.m0(arrayList)));
    }

    @Override // androidx.navigation.NavDestination
    public void p(Context context, AttributeSet attributeSet) {
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        super.p(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.R$styleable.NavGraphNavigator);
        cr3.e(obtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        G(obtainAttributes.getResourceId(androidx.navigation.common.R$styleable.NavGraphNavigator_startDestination, 0));
        this.n = NavDestination.j.b(context, this.m);
        dd8 dd8Var = dd8.a;
        obtainAttributes.recycle();
    }

    @Override // androidx.navigation.NavDestination
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        NavDestination z = z(this.f51o);
        if (z == null) {
            z = x(D());
        }
        sb.append(" startDestination=");
        if (z == null) {
            String str = this.f51o;
            if (str != null) {
                sb.append(str);
            } else {
                String str2 = this.n;
                if (str2 != null) {
                    sb.append(str2);
                } else {
                    sb.append(cr3.o("0x", Integer.toHexString(this.m)));
                }
            }
        } else {
            sb.append("{");
            sb.append(z.toString());
            sb.append("}");
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "sb.toString()");
        return sb2;
    }

    public final void w(NavDestination navDestination) {
        cr3.f(navDestination, "node");
        int k = navDestination.k();
        String n = navDestination.n();
        if (k == 0 && n == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        }
        if (n() != null && !(!cr3.a(n, n()))) {
            throw new IllegalArgumentException(("Destination " + navDestination + " cannot have the same route as graph " + this).toString());
        } else if (k != k()) {
            NavDestination navDestination2 = (NavDestination) this.l.g(k);
            if (navDestination2 == navDestination) {
                return;
            }
            if (navDestination.m() == null) {
                if (navDestination2 != null) {
                    navDestination2.t(null);
                }
                navDestination.t(this);
                this.l.m(navDestination.k(), navDestination);
                return;
            }
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
        } else {
            throw new IllegalArgumentException(("Destination " + navDestination + " cannot have the same id as graph " + this).toString());
        }
    }

    public final NavDestination x(int i) {
        return y(i, true);
    }

    public final NavDestination y(int i, boolean z) {
        NavDestination navDestination = (NavDestination) this.l.g(i);
        if (navDestination == null) {
            if (z && m() != null) {
                NavGraph m = m();
                cr3.c(m);
                return m.x(i);
            }
            return null;
        }
        return navDestination;
    }

    public final NavDestination z(String str) {
        if (str != null && !wq7.A(str)) {
            return A(str, true);
        }
        return null;
    }
}
