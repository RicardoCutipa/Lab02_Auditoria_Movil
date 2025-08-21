package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.navigation.NavDeepLink;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.c;
import kotlin.collections.d;
import kotlin.sequences.SequencesKt__SequencesKt;
import o.cr3;
import o.d37;
import o.dd8;
import o.fi4;
import o.ji7;
import o.ki7;
import o.nf1;
import o.p15;
import o.p25;
import o.q15;
import o.u15;
import o.vu2;
import o.wq7;
import o.wu0;
import o.x15;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class NavDestination {
    public static final Companion j = new Companion(null);
    public static final Map k = new LinkedHashMap();
    public final String a;
    public NavGraph b;
    public String c;
    public CharSequence d;
    public final List e;
    public final ji7 f;
    public Map g;
    public int h;
    public String i;

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lo/ex3;", "value", "<init>", "(Lo/ex3;)V", "()Ljava/lang/Class;", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    /* loaded from: classes.dex */
    public @interface ClassType {
        Class<?> value();
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public final String a(String str) {
            if (str != null) {
                return cr3.o("android-app://androidx.navigation/", str);
            }
            return "";
        }

        public final String b(Context context, int i) {
            String valueOf;
            cr3.f(context, "context");
            if (i <= 16777215) {
                return String.valueOf(i);
            }
            try {
                valueOf = context.getResources().getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                valueOf = String.valueOf(i);
            }
            cr3.e(valueOf, "try {\n                co….toString()\n            }");
            return valueOf;
        }

        public final d37 c(NavDestination navDestination) {
            cr3.f(navDestination, "<this>");
            return SequencesKt__SequencesKt.h(navDestination, new vu2() { // from class: androidx.navigation.NavDestination$Companion$hierarchy$1
                @Override // o.vu2
                @Nullable
                public final NavDestination invoke(@NotNull NavDestination navDestination2) {
                    cr3.f(navDestination2, "it");
                    return navDestination2.m();
                }
            });
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class a implements Comparable {
        public final NavDestination a;
        public final Bundle b;
        public final boolean c;
        public final boolean d;
        public final int e;

        public a(NavDestination navDestination, Bundle bundle, boolean z, boolean z2, int i) {
            cr3.f(navDestination, "destination");
            this.a = navDestination;
            this.b = bundle;
            this.c = z;
            this.d = z2;
            this.e = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(a aVar) {
            cr3.f(aVar, "other");
            boolean z = this.c;
            if (z && !aVar.c) {
                return 1;
            }
            if (!z && aVar.c) {
                return -1;
            }
            Bundle bundle = this.b;
            if (bundle != null && aVar.b == null) {
                return 1;
            }
            if (bundle == null && aVar.b != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = aVar.b;
                cr3.c(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z2 = this.d;
            if (z2 && !aVar.d) {
                return 1;
            }
            if (!z2 && aVar.d) {
                return -1;
            }
            return this.e - aVar.e;
        }

        public final NavDestination b() {
            return this.a;
        }

        public final Bundle c() {
            return this.b;
        }
    }

    public NavDestination(String str) {
        cr3.f(str, "navigatorName");
        this.a = str;
        this.e = new ArrayList();
        this.f = new ji7();
        this.g = new LinkedHashMap();
    }

    public static /* synthetic */ int[] g(NavDestination navDestination, NavDestination navDestination2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                navDestination2 = null;
            }
            return navDestination.f(navDestination2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
    }

    public final void a(String str, q15 q15Var) {
        cr3.f(str, "argumentName");
        cr3.f(q15Var, "argument");
        this.g.put(str, q15Var);
    }

    public final void b(NavDeepLink navDeepLink) {
        cr3.f(navDeepLink, "navDeepLink");
        Map i = i();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : i.entrySet()) {
            q15 q15Var = (q15) entry.getValue();
            if (!q15Var.c() && !q15Var.b()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!navDeepLink.e().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            this.e.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + ((Object) navDeepLink.k()) + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    public final void d(String str) {
        cr3.f(str, "uriPattern");
        b(new NavDeepLink.a().d(str).a());
    }

    public final Bundle e(Bundle bundle) {
        Map map;
        if (bundle == null && ((map = this.g) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this.g.entrySet()) {
            ((q15) entry.getValue()).d((String) entry.getKey(), bundle2);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : this.g.entrySet()) {
                String str = (String) entry2.getKey();
                q15 q15Var = (q15) entry2.getValue();
                if (!q15Var.e(str, bundle2)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument bundle. " + q15Var.a().b() + " expected.").toString());
                }
            }
        }
        return bundle2;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        if (obj == null || !(obj instanceof NavDestination)) {
            return false;
        }
        NavDestination navDestination = (NavDestination) obj;
        if (CollectionsKt___CollectionsKt.e0(this.e, navDestination.e).size() == this.e.size()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f.q() == navDestination.f.q()) {
            Iterator it2 = SequencesKt__SequencesKt.c(ki7.a(this.f)).iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!navDestination.f.e((p15) it2.next())) {
                        break;
                    }
                } else {
                    for (p15 p15Var : SequencesKt__SequencesKt.c(ki7.a(navDestination.f))) {
                        if (!this.f.e(p15Var)) {
                        }
                    }
                    z2 = true;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (i().size() == navDestination.i().size()) {
            Iterator it3 = fi4.u(i()).iterator();
            while (true) {
                if (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (navDestination.i().containsKey(entry.getKey())) {
                        if (!cr3.a(navDestination.i().get(entry.getKey()), entry.getValue())) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    for (Map.Entry entry2 : fi4.u(navDestination.i())) {
                        if (i().containsKey(entry2.getKey())) {
                            if (!cr3.a(i().get(entry2.getKey()), entry2.getValue())) {
                            }
                        }
                    }
                    z3 = true;
                }
            }
        }
        z3 = false;
        if (this.h != navDestination.h || !cr3.a(this.i, navDestination.i) || !z || !z2 || !z3) {
            return false;
        }
        return true;
    }

    public final int[] f(NavDestination navDestination) {
        NavGraph navGraph;
        c cVar = new c();
        NavGraph navGraph2 = this;
        while (true) {
            cr3.c(navGraph2);
            NavGraph navGraph3 = navGraph2.b;
            if (navDestination == null) {
                navGraph = null;
            } else {
                navGraph = navDestination.b;
            }
            if (navGraph != null) {
                NavGraph navGraph4 = navDestination.b;
                cr3.c(navGraph4);
                if (navGraph4.x(navGraph2.h) == navGraph2) {
                    cVar.addFirst(navGraph2);
                    break;
                }
            }
            if (navGraph3 == null || navGraph3.D() != navGraph2.h) {
                cVar.addFirst(navGraph2);
            }
            if (cr3.a(navGraph3, navDestination) || navGraph3 == null) {
                break;
            }
            navGraph2 = navGraph3;
        }
        List<NavDestination> J0 = CollectionsKt___CollectionsKt.J0(cVar);
        ArrayList arrayList = new ArrayList(wu0.t(J0, 10));
        for (NavDestination navDestination2 : J0) {
            arrayList.add(Integer.valueOf(navDestination2.k()));
        }
        return CollectionsKt___CollectionsKt.I0(arrayList);
    }

    public final p15 h(int i) {
        p15 p15Var;
        if (this.f.k()) {
            p15Var = null;
        } else {
            p15Var = (p15) this.f.g(i);
        }
        if (p15Var == null) {
            NavGraph navGraph = this.b;
            if (navGraph == null) {
                return null;
            }
            return navGraph.h(i);
        }
        return p15Var;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Set<String> keySet;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int i = this.h * 31;
        String str = this.i;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = i + hashCode;
        for (NavDeepLink navDeepLink : this.e) {
            int i3 = i2 * 31;
            String k2 = navDeepLink.k();
            if (k2 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = k2.hashCode();
            }
            int i4 = (i3 + hashCode5) * 31;
            String d = navDeepLink.d();
            if (d == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = d.hashCode();
            }
            int i5 = (i4 + hashCode6) * 31;
            String g = navDeepLink.g();
            if (g == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = g.hashCode();
            }
            i2 = i5 + hashCode7;
        }
        Iterator a2 = ki7.a(this.f);
        while (a2.hasNext()) {
            p15 p15Var = (p15) a2.next();
            int b = ((i2 * 31) + p15Var.b()) * 31;
            x15 c = p15Var.c();
            if (c == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = c.hashCode();
            }
            i2 = b + hashCode3;
            Bundle a3 = p15Var.a();
            if (a3 != null && (keySet = a3.keySet()) != null) {
                for (String str2 : keySet) {
                    int i6 = i2 * 31;
                    Bundle a4 = p15Var.a();
                    cr3.c(a4);
                    Object obj = a4.get(str2);
                    if (obj == null) {
                        hashCode4 = 0;
                    } else {
                        hashCode4 = obj.hashCode();
                    }
                    i2 = i6 + hashCode4;
                }
            }
        }
        for (String str3 : i().keySet()) {
            int hashCode8 = ((i2 * 31) + str3.hashCode()) * 31;
            Object obj2 = i().get(str3);
            if (obj2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = obj2.hashCode();
            }
            i2 = hashCode8 + hashCode2;
        }
        return i2;
    }

    public final Map i() {
        return d.q(this.g);
    }

    public String j() {
        String str = this.c;
        if (str == null) {
            return String.valueOf(this.h);
        }
        return str;
    }

    public final int k() {
        return this.h;
    }

    public final String l() {
        return this.a;
    }

    public final NavGraph m() {
        return this.b;
    }

    public final String n() {
        return this.i;
    }

    public a o(u15 u15Var) {
        Bundle bundle;
        boolean z;
        int i;
        cr3.f(u15Var, "navDeepLinkRequest");
        if (this.e.isEmpty()) {
            return null;
        }
        a aVar = null;
        for (NavDeepLink navDeepLink : this.e) {
            Uri c = u15Var.c();
            if (c != null) {
                bundle = navDeepLink.f(c, i());
            } else {
                bundle = null;
            }
            String a2 = u15Var.a();
            if (a2 != null && cr3.a(a2, navDeepLink.d())) {
                z = true;
            } else {
                z = false;
            }
            String b = u15Var.b();
            if (b != null) {
                i = navDeepLink.h(b);
            } else {
                i = -1;
            }
            if (bundle != null || z || i > -1) {
                a aVar2 = new a(this, bundle, navDeepLink.l(), z, i);
                if (aVar == null || aVar2.compareTo(aVar) > 0) {
                    aVar = aVar2;
                }
            }
        }
        return aVar;
    }

    public void p(Context context, AttributeSet attributeSet) {
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.R$styleable.Navigator);
        cr3.e(obtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        u(obtainAttributes.getString(androidx.navigation.common.R$styleable.Navigator_route));
        int i = androidx.navigation.common.R$styleable.Navigator_android_id;
        if (obtainAttributes.hasValue(i)) {
            r(obtainAttributes.getResourceId(i, 0));
            this.c = j.b(context, k());
        }
        s(obtainAttributes.getText(androidx.navigation.common.R$styleable.Navigator_android_label));
        dd8 dd8Var = dd8.a;
        obtainAttributes.recycle();
    }

    public final void q(int i, p15 p15Var) {
        cr3.f(p15Var, "action");
        if (v()) {
            if (i != 0) {
                this.f.m(i, p15Var);
                return;
            }
            throw new IllegalArgumentException("Cannot have an action with actionId 0".toString());
        }
        throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
    }

    public final void r(int i) {
        this.h = i;
        this.c = null;
    }

    public final void s(CharSequence charSequence) {
        this.d = charSequence;
    }

    public final void t(NavGraph navGraph) {
        this.b = navGraph;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.c;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.h));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = this.i;
        if (str2 != null && !wq7.A(str2)) {
            sb.append(" route=");
            sb.append(this.i);
        }
        if (this.d != null) {
            sb.append(" label=");
            sb.append(this.d);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "sb.toString()");
        return sb2;
    }

    public final void u(String str) {
        Object obj;
        if (str == null) {
            r(0);
        } else if (!wq7.A(str)) {
            String a2 = j.a(str);
            r(a2.hashCode());
            d(a2);
        } else {
            throw new IllegalArgumentException("Cannot have an empty route".toString());
        }
        List list = this.e;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (cr3.a(((NavDeepLink) obj).k(), j.a(this.i))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        list.remove(obj);
        this.i = str;
    }

    public boolean v() {
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDestination(Navigator navigator) {
        this(p25.b.a(navigator.getClass()));
        cr3.f(navigator, "navigator");
    }
}
