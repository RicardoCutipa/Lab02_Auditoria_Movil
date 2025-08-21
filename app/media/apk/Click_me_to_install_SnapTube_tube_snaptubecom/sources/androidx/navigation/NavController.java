package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.c;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import o.af5;
import o.av0;
import o.ca8;
import o.cr3;
import o.d37;
import o.dd8;
import o.di;
import o.dn7;
import o.ee0;
import o.en7;
import o.gz4;
import o.h87;
import o.ho2;
import o.hz4;
import o.i14;
import o.i24;
import o.io2;
import o.j24;
import o.j58;
import o.jt;
import o.mo2;
import o.mt8;
import o.nf1;
import o.p15;
import o.p25;
import o.q25;
import o.s06;
import o.s15;
import o.t15;
import o.tu2;
import o.u15;
import o.vu0;
import o.vu2;
import o.w15;
import o.x15;
import o.y15;
import o.z15;
import o.zy7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class NavController {
    public static final a G = new a(null);
    public static boolean H = true;
    public final Map A;
    public int B;
    public final List C;
    public final i14 D;
    public final gz4 E;
    public final io2 F;
    public final Context a;
    public Activity b;
    public w15 c;
    public NavGraph d;
    public Bundle e;
    public Parcelable[] f;
    public boolean g;
    public final c h;
    public final hz4 i;
    public final dn7 j;
    public final Map k;
    public final Map l;
    public final Map m;
    public final Map n;

    /* renamed from: o  reason: collision with root package name */
    public j24 f50o;
    public OnBackPressedDispatcher p;
    public s15 q;
    public final CopyOnWriteArrayList r;
    public Lifecycle.State s;
    public final i24 t;
    public final af5 u;
    public boolean v;
    public p25 w;
    public final Map x;
    public vu2 y;
    public vu2 z;

    /* loaded from: classes.dex */
    public final class NavControllerNavigatorState extends q25 {
        public final Navigator g;
        public final /* synthetic */ NavController h;

        public NavControllerNavigatorState(NavController navController, Navigator navigator) {
            cr3.f(navController, "this$0");
            cr3.f(navigator, "navigator");
            this.h = navController;
            this.g = navigator;
        }

        @Override // o.q25
        public NavBackStackEntry a(NavDestination navDestination, Bundle bundle) {
            cr3.f(navDestination, "destination");
            return NavBackStackEntry.a.b(NavBackStackEntry.n, this.h.y(), navDestination, bundle, this.h.D(), this.h.q, null, null, 96, null);
        }

        @Override // o.q25
        public void e(NavBackStackEntry navBackStackEntry) {
            s15 s15Var;
            cr3.f(navBackStackEntry, "entry");
            boolean a = cr3.a(this.h.A.get(navBackStackEntry), Boolean.TRUE);
            super.e(navBackStackEntry);
            this.h.A.remove(navBackStackEntry);
            if (!this.h.w().contains(navBackStackEntry)) {
                this.h.l0(navBackStackEntry);
                if (navBackStackEntry.getLifecycle().b().isAtLeast(Lifecycle.State.CREATED)) {
                    navBackStackEntry.m(Lifecycle.State.DESTROYED);
                }
                c<NavBackStackEntry> w = this.h.w();
                if (!(w instanceof Collection) || !w.isEmpty()) {
                    for (NavBackStackEntry navBackStackEntry2 : w) {
                        if (cr3.a(navBackStackEntry2.g(), navBackStackEntry.g())) {
                            break;
                        }
                    }
                }
                if (!a && (s15Var = this.h.q) != null) {
                    s15Var.t(navBackStackEntry.g());
                }
                this.h.m0();
                this.h.i.b(this.h.Z());
            } else if (!d()) {
                this.h.m0();
                this.h.i.b(this.h.Z());
            }
        }

        @Override // o.q25
        public void g(final NavBackStackEntry navBackStackEntry, final boolean z) {
            cr3.f(navBackStackEntry, "popUpTo");
            Navigator d = this.h.w.d(navBackStackEntry.f().l());
            if (cr3.a(d, this.g)) {
                vu2 vu2Var = this.h.z;
                if (vu2Var != null) {
                    vu2Var.invoke(navBackStackEntry);
                    super.g(navBackStackEntry, z);
                    return;
                }
                this.h.T(navBackStackEntry, new tu2() { // from class: androidx.navigation.NavController$NavControllerNavigatorState$pop$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m11invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m11invoke() {
                        super/*o.q25*/.g(navBackStackEntry, z);
                    }
                });
                return;
            }
            Object obj = this.h.x.get(d);
            cr3.c(obj);
            ((NavControllerNavigatorState) obj).g(navBackStackEntry, z);
        }

        @Override // o.q25
        public void h(NavBackStackEntry navBackStackEntry) {
            cr3.f(navBackStackEntry, "backStackEntry");
            Navigator d = this.h.w.d(navBackStackEntry.f().l());
            if (cr3.a(d, this.g)) {
                vu2 vu2Var = this.h.y;
                if (vu2Var != null) {
                    vu2Var.invoke(navBackStackEntry);
                    k(navBackStackEntry);
                    return;
                }
                Log.i("NavController", "Ignoring add of destination " + navBackStackEntry.f() + " outside of the call to navigate(). ");
                return;
            }
            Object obj = this.h.x.get(d);
            if (obj != null) {
                ((NavControllerNavigatorState) obj).h(navBackStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + navBackStackEntry.f().l() + " should already be created").toString());
        }

        public final void k(NavBackStackEntry navBackStackEntry) {
            cr3.f(navBackStackEntry, "backStackEntry");
            super.h(navBackStackEntry);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends af5 {
        public b() {
            super(false);
        }

        @Override // o.af5
        public void handleOnBackPressed() {
            NavController.this.Q();
        }
    }

    public NavController(Context context) {
        Object obj;
        cr3.f(context, "context");
        this.a = context;
        Iterator it2 = SequencesKt__SequencesKt.h(context, new vu2() { // from class: androidx.navigation.NavController$activity$1
            @Override // o.vu2
            @Nullable
            public final Context invoke(@NotNull Context context2) {
                cr3.f(context2, "it");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        this.b = (Activity) obj;
        this.h = new c();
        hz4 a2 = en7.a(vu0.j());
        this.i = a2;
        this.j = mo2.b(a2);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.r = new CopyOnWriteArrayList();
        this.s = Lifecycle.State.INITIALIZED;
        this.t = new g() { // from class: o.r15
            @Override // androidx.lifecycle.g
            public final void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                NavController.I(NavController.this, j24Var, event);
            }
        };
        this.u = new b();
        this.v = true;
        this.w = new p25();
        this.x = new LinkedHashMap();
        this.A = new LinkedHashMap();
        p25 p25Var = this.w;
        p25Var.b(new androidx.navigation.a(p25Var));
        this.w.b(new ActivityNavigator(this.a));
        this.C = new ArrayList();
        this.D = kotlin.b.b(new tu2() { // from class: androidx.navigation.NavController$navInflater$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final w15 invoke() {
                w15 w15Var;
                w15Var = NavController.this.c;
                return w15Var == null ? new w15(NavController.this.y(), NavController.this.w) : w15Var;
            }
        });
        gz4 b2 = h87.b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.E = b2;
        this.F = mo2.a(b2);
    }

    public static final void I(NavController navController, j24 j24Var, Lifecycle.Event event) {
        cr3.f(navController, "this$0");
        cr3.f(j24Var, "$noName_0");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        Lifecycle.State targetState = event.getTargetState();
        cr3.e(targetState, "event.targetState");
        navController.s = targetState;
        if (navController.d != null) {
            Iterator<E> it2 = navController.w().iterator();
            while (it2.hasNext()) {
                ((NavBackStackEntry) it2.next()).j(event);
            }
        }
    }

    public static /* synthetic */ boolean W(NavController navController, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return navController.V(i, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
    }

    public static /* synthetic */ void Y(NavController navController, NavBackStackEntry navBackStackEntry, boolean z, c cVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                cVar = new c();
            }
            navController.X(navBackStackEntry, z, cVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
    }

    public static /* synthetic */ void o(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                list = vu0.j();
            }
            navController.n(navDestination, bundle, navBackStackEntry, list);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
    }

    public NavDestination A() {
        NavBackStackEntry z = z();
        if (z == null) {
            return null;
        }
        return z.f();
    }

    public final int B() {
        c<NavBackStackEntry> w = w();
        int i = 0;
        if (!(w instanceof Collection) || !w.isEmpty()) {
            for (NavBackStackEntry navBackStackEntry : w) {
                if ((!(navBackStackEntry.f() instanceof NavGraph)) && (i = i + 1) < 0) {
                    vu0.r();
                }
            }
        }
        return i;
    }

    public NavGraph C() {
        NavGraph navGraph = this.d;
        if (navGraph != null) {
            if (navGraph != null) {
                return navGraph;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
        }
        throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
    }

    public final Lifecycle.State D() {
        if (this.f50o == null) {
            return Lifecycle.State.CREATED;
        }
        return this.s;
    }

    public w15 E() {
        return (w15) this.D.getValue();
    }

    public p25 F() {
        return this.w;
    }

    public boolean G(Intent intent) {
        int[] intArray;
        ArrayList parcelableArrayList;
        Bundle bundle;
        int[] iArr;
        String v;
        NavDestination x;
        Bundle bundle2;
        int i = 0;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            intArray = null;
        } else {
            intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        }
        if (extras == null) {
            parcelableArrayList = null;
        } else {
            parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        }
        Bundle bundle3 = new Bundle();
        if (extras == null) {
            bundle = null;
        } else {
            bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        }
        if (bundle != null) {
            bundle3.putAll(bundle);
        }
        if (intArray == null || intArray.length == 0) {
            NavGraph navGraph = this.d;
            cr3.c(navGraph);
            NavDestination.a o2 = navGraph.o(new u15(intent));
            if (o2 != null) {
                NavDestination b2 = o2.b();
                int[] g = NavDestination.g(b2, null, 1, null);
                Bundle e = b2.e(o2.c());
                if (e != null) {
                    bundle3.putAll(e);
                }
                iArr = g;
                parcelableArrayList = null;
                if (iArr != null || iArr.length == 0) {
                    return false;
                }
                if (v(iArr) != null) {
                    Log.i("NavController", "Could not find destination " + ((Object) v) + " in the navigation graph, ignoring the deep link from " + intent);
                    return false;
                }
                bundle3.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                int length = iArr.length;
                Bundle[] bundleArr = new Bundle[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    Bundle bundle4 = new Bundle();
                    bundle4.putAll(bundle3);
                    if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i2)) != null) {
                        bundle4.putAll(bundle2);
                    }
                    bundleArr[i2] = bundle4;
                    i2 = i3;
                }
                int flags = intent.getFlags();
                int i4 = 268435456 & flags;
                if (i4 != 0 && (flags & 32768) == 0) {
                    intent.addFlags(32768);
                    zy7 b3 = zy7.e(this.a).b(intent);
                    cr3.e(b3, "create(context)\n        …ntWithParentStack(intent)");
                    b3.h();
                    Activity activity = this.b;
                    if (activity != null) {
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                    }
                    return true;
                } else if (i4 != 0) {
                    if (!w().isEmpty()) {
                        NavGraph navGraph2 = this.d;
                        cr3.c(navGraph2);
                        W(this, navGraph2.k(), true, false, 4, null);
                    }
                    while (i < iArr.length) {
                        int i5 = iArr[i];
                        int i6 = i + 1;
                        Bundle bundle5 = bundleArr[i];
                        final NavDestination t = t(i5);
                        if (t != null) {
                            M(t, bundle5, z15.a(new vu2() { // from class: androidx.navigation.NavController$handleDeepLink$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // o.vu2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((y15) obj);
                                    return dd8.a;
                                }

                                public final void invoke(@NotNull y15 y15Var) {
                                    boolean z;
                                    cr3.f(y15Var, "$this$navOptions");
                                    y15Var.a(new vu2() { // from class: androidx.navigation.NavController$handleDeepLink$2.1
                                        @Override // o.vu2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((di) obj);
                                            return dd8.a;
                                        }

                                        public final void invoke(@NotNull di diVar) {
                                            cr3.f(diVar, "$this$anim");
                                            diVar.e(0);
                                            diVar.f(0);
                                        }
                                    });
                                    NavDestination navDestination = NavDestination.this;
                                    if (navDestination instanceof NavGraph) {
                                        d37<NavDestination> c = NavDestination.j.c(navDestination);
                                        NavController navController = this;
                                        for (NavDestination navDestination2 : c) {
                                            NavDestination A = navController.A();
                                            if (cr3.a(navDestination2, A == null ? null : A.m())) {
                                                return;
                                            }
                                        }
                                        z = NavController.H;
                                        if (z) {
                                            y15Var.g(NavGraph.p.a(this.C()).k(), new vu2() { // from class: androidx.navigation.NavController$handleDeepLink$2.2
                                                @Override // o.vu2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((s06) obj);
                                                    return dd8.a;
                                                }

                                                public final void invoke(@NotNull s06 s06Var) {
                                                    cr3.f(s06Var, "$this$popUpTo");
                                                    s06Var.d(true);
                                                }
                                            });
                                        }
                                    }
                                }
                            }), null);
                            i = i6;
                        } else {
                            throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.j.b(this.a, i5) + " cannot be found from the current destination " + A());
                        }
                    }
                    return true;
                } else {
                    NavGraph navGraph3 = this.d;
                    int length2 = iArr.length;
                    int i7 = 0;
                    while (i7 < length2) {
                        int i8 = i7 + 1;
                        int i9 = iArr[i7];
                        Bundle bundle6 = bundleArr[i7];
                        if (i7 == 0) {
                            x = this.d;
                        } else {
                            cr3.c(navGraph3);
                            x = navGraph3.x(i9);
                        }
                        if (x != null) {
                            if (i7 != iArr.length - 1) {
                                if (x instanceof NavGraph) {
                                    navGraph3 = (NavGraph) x;
                                    while (true) {
                                        cr3.c(navGraph3);
                                        if (navGraph3.x(navGraph3.D()) instanceof NavGraph) {
                                            navGraph3 = (NavGraph) navGraph3.x(navGraph3.D());
                                        }
                                    }
                                }
                            } else {
                                x15.a aVar = new x15.a();
                                NavGraph navGraph4 = this.d;
                                cr3.c(navGraph4);
                                M(x, bundle6, x15.a.i(aVar, navGraph4.k(), true, false, 4, null).b(0).c(0).a(), null);
                            }
                            i7 = i8;
                        } else {
                            throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.j.b(this.a, i9) + " cannot be found in graph " + navGraph3);
                        }
                    }
                    this.g = true;
                    return true;
                }
            }
        }
        iArr = intArray;
        if (iArr != null) {
        }
        return false;
    }

    public final List H(c cVar) {
        NavDestination f;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) w().j();
        if (navBackStackEntry == null) {
            f = null;
        } else {
            f = navBackStackEntry.f();
        }
        if (f == null) {
            f = C();
        }
        if (cVar != null) {
            Iterator<E> it2 = cVar.iterator();
            while (it2.hasNext()) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) it2.next();
                NavDestination u = u(f, navBackStackEntryState.a());
                if (u != null) {
                    arrayList.add(navBackStackEntryState.c(y(), u, D(), this.q));
                    f = u;
                } else {
                    String b2 = NavDestination.j.b(y(), navBackStackEntryState.a());
                    throw new IllegalStateException(("Restore State failed: destination " + b2 + " cannot be found from the current destination " + f).toString());
                }
            }
        }
        return arrayList;
    }

    public final void J(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.k.put(navBackStackEntry, navBackStackEntry2);
        if (this.l.get(navBackStackEntry2) == null) {
            this.l.put(navBackStackEntry2, new AtomicInteger(0));
        }
        Object obj = this.l.get(navBackStackEntry2);
        cr3.c(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    public void K(int i, Bundle bundle, x15 x15Var) {
        L(i, bundle, x15Var, null);
    }

    public void L(int i, Bundle bundle, x15 x15Var, Navigator.a aVar) {
        NavDestination f;
        int i2;
        if (w().isEmpty()) {
            f = this.d;
        } else {
            f = ((NavBackStackEntry) w().i()).f();
        }
        if (f != null) {
            p15 h = f.h(i);
            Bundle bundle2 = null;
            if (h != null) {
                if (x15Var == null) {
                    x15Var = h.c();
                }
                i2 = h.b();
                Bundle a2 = h.a();
                if (a2 != null) {
                    bundle2 = new Bundle();
                    bundle2.putAll(a2);
                }
            } else {
                i2 = i;
            }
            if (bundle != null) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putAll(bundle);
            }
            if (i2 == 0 && x15Var != null && x15Var.e() != -1) {
                R(x15Var.e(), x15Var.f());
                return;
            } else if (i2 != 0) {
                NavDestination t = t(i2);
                if (t == null) {
                    NavDestination.Companion companion = NavDestination.j;
                    String b2 = companion.b(this.a, i2);
                    if (h == null) {
                        throw new IllegalArgumentException("Navigation action/destination " + b2 + " cannot be found from the current destination " + f);
                    }
                    throw new IllegalArgumentException(("Navigation destination " + b2 + " referenced from action " + companion.b(y(), i) + " cannot be found from the current destination " + f).toString());
                }
                M(t, bundle2, x15Var, aVar);
                return;
            } else {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo".toString());
            }
        }
        throw new IllegalStateException("no current navigation node");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010e A[LOOP:1: B:40:0x0108->B:42:0x010e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(final androidx.navigation.NavDestination r21, android.os.Bundle r22, o.x15 r23, androidx.navigation.Navigator.a r24) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.M(androidx.navigation.NavDestination, android.os.Bundle, o.x15, androidx.navigation.Navigator$a):void");
    }

    public final void N(Navigator navigator, List list, x15 x15Var, Navigator.a aVar, vu2 vu2Var) {
        this.y = vu2Var;
        navigator.e(list, x15Var, aVar);
        this.y = null;
    }

    public boolean O() {
        Intent intent;
        Bundle extras;
        if (B() == 1) {
            Activity activity = this.b;
            int[] iArr = null;
            if (activity == null || (intent = activity.getIntent()) == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            if (extras != null) {
                iArr = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            }
            if (iArr != null) {
                return j0();
            }
            return k0();
        }
        return Q();
    }

    public final void P(Bundle bundle) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle2 = this.e;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            Iterator<String> it2 = stringArrayList.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                p25 p25Var = this.w;
                cr3.e(next, "name");
                Navigator d = p25Var.d(next);
                Bundle bundle3 = bundle2.getBundle(next);
                if (bundle3 != null) {
                    d.h(bundle3);
                }
            }
        }
        Parcelable[] parcelableArr = this.f;
        if (parcelableArr != null) {
            int length = parcelableArr.length;
            int i = 0;
            while (i < length) {
                Parcelable parcelable = parcelableArr[i];
                i++;
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                NavDestination t = t(navBackStackEntryState.a());
                if (t != null) {
                    NavBackStackEntry c = navBackStackEntryState.c(y(), t, D(), this.q);
                    Navigator d2 = this.w.d(t.l());
                    Map map = this.x;
                    Object obj = map.get(d2);
                    if (obj == null) {
                        obj = new NavControllerNavigatorState(this, d2);
                        map.put(d2, obj);
                    }
                    w().add(c);
                    ((NavControllerNavigatorState) obj).k(c);
                    NavGraph m = c.f().m();
                    if (m != null) {
                        J(c, x(m.k()));
                    }
                } else {
                    String b2 = NavDestination.j.b(y(), navBackStackEntryState.a());
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + b2 + " cannot be found from the current destination " + A());
                }
            }
            n0();
            this.f = null;
        }
        Collection values = this.w.e().values();
        ArrayList<Navigator> arrayList = new ArrayList();
        for (Object obj2 : values) {
            if (!((Navigator) obj2).c()) {
                arrayList.add(obj2);
            }
        }
        for (Navigator navigator : arrayList) {
            Map map2 = this.x;
            Object obj3 = map2.get(navigator);
            if (obj3 == null) {
                obj3 = new NavControllerNavigatorState(this, navigator);
                map2.put(navigator, obj3);
            }
            navigator.f((NavControllerNavigatorState) obj3);
        }
        if (this.d != null && w().isEmpty()) {
            if (!this.g && (activity = this.b) != null) {
                cr3.c(activity);
                if (G(activity.getIntent())) {
                    return;
                }
            }
            NavGraph navGraph = this.d;
            cr3.c(navGraph);
            M(navGraph, bundle, null, null);
            return;
        }
        r();
    }

    public boolean Q() {
        if (w().isEmpty()) {
            return false;
        }
        NavDestination A = A();
        cr3.c(A);
        return R(A.k(), true);
    }

    public boolean R(int i, boolean z) {
        return S(i, z, false);
    }

    public boolean S(int i, boolean z, boolean z2) {
        if (V(i, z, z2) && r()) {
            return true;
        }
        return false;
    }

    public final void T(NavBackStackEntry navBackStackEntry, tu2 tu2Var) {
        cr3.f(navBackStackEntry, "popUpTo");
        cr3.f(tu2Var, "onComplete");
        int indexOf = w().indexOf(navBackStackEntry);
        if (indexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + navBackStackEntry + " as it was not found on the current back stack");
            return;
        }
        int i = indexOf + 1;
        if (i != w().size()) {
            V(((NavBackStackEntry) w().get(i)).f().k(), true, false);
        }
        Y(this, navBackStackEntry, false, null, 6, null);
        tu2Var.invoke();
        n0();
        r();
    }

    public final void U(Navigator navigator, NavBackStackEntry navBackStackEntry, boolean z, vu2 vu2Var) {
        this.z = vu2Var;
        navigator.j(navBackStackEntry, z);
        this.z = null;
    }

    public final boolean V(int i, boolean z, final boolean z2) {
        NavDestination navDestination;
        String b2;
        if (w().isEmpty()) {
            return false;
        }
        ArrayList<Navigator> arrayList = new ArrayList();
        Iterator it2 = CollectionsKt___CollectionsKt.u0(w()).iterator();
        while (true) {
            if (it2.hasNext()) {
                NavDestination f = ((NavBackStackEntry) it2.next()).f();
                Navigator d = this.w.d(f.l());
                if (z || f.k() != i) {
                    arrayList.add(d);
                }
                if (f.k() == i) {
                    navDestination = f;
                    break;
                }
            } else {
                navDestination = null;
                break;
            }
        }
        if (navDestination == null) {
            String b3 = NavDestination.j.b(this.a, i);
            Log.i("NavController", "Ignoring popBackStack to destination " + b3 + " as it was not found on the current back stack");
            return false;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final c cVar = new c();
        for (Navigator navigator : arrayList) {
            final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            U(navigator, (NavBackStackEntry) w().i(), z2, new vu2() { // from class: androidx.navigation.NavController$popBackStackInternal$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((NavBackStackEntry) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull NavBackStackEntry navBackStackEntry) {
                    cr3.f(navBackStackEntry, "entry");
                    Ref$BooleanRef.this.element = true;
                    ref$BooleanRef.element = true;
                    this.X(navBackStackEntry, z2, cVar);
                }
            });
            if (!ref$BooleanRef2.element) {
                break;
            }
        }
        if (z2) {
            if (!z) {
                for (NavDestination navDestination2 : SequencesKt___SequencesKt.C(SequencesKt__SequencesKt.h(navDestination, new vu2() { // from class: androidx.navigation.NavController$popBackStackInternal$3
                    @Override // o.vu2
                    @Nullable
                    public final NavDestination invoke(@NotNull NavDestination navDestination3) {
                        cr3.f(navDestination3, "destination");
                        NavGraph m = navDestination3.m();
                        if (m != null && m.D() == navDestination3.k()) {
                            return navDestination3.m();
                        }
                        return null;
                    }
                }), new vu2() { // from class: androidx.navigation.NavController$popBackStackInternal$4
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    @NotNull
                    public final Boolean invoke(@NotNull NavDestination navDestination3) {
                        Map map;
                        cr3.f(navDestination3, "destination");
                        map = NavController.this.m;
                        return Boolean.valueOf(!map.containsKey(Integer.valueOf(navDestination3.k())));
                    }
                })) {
                    Map map = this.m;
                    Integer valueOf = Integer.valueOf(navDestination2.k());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) cVar.g();
                    if (navBackStackEntryState == null) {
                        b2 = null;
                    } else {
                        b2 = navBackStackEntryState.b();
                    }
                    map.put(valueOf, b2);
                }
            }
            if (!cVar.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) cVar.f();
                for (NavDestination navDestination3 : SequencesKt___SequencesKt.C(SequencesKt__SequencesKt.h(t(navBackStackEntryState2.a()), new vu2() { // from class: androidx.navigation.NavController$popBackStackInternal$6
                    @Override // o.vu2
                    @Nullable
                    public final NavDestination invoke(@NotNull NavDestination navDestination4) {
                        cr3.f(navDestination4, "destination");
                        NavGraph m = navDestination4.m();
                        if (m != null && m.D() == navDestination4.k()) {
                            return navDestination4.m();
                        }
                        return null;
                    }
                }), new vu2() { // from class: androidx.navigation.NavController$popBackStackInternal$7
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    @NotNull
                    public final Boolean invoke(@NotNull NavDestination navDestination4) {
                        Map map2;
                        cr3.f(navDestination4, "destination");
                        map2 = NavController.this.m;
                        return Boolean.valueOf(!map2.containsKey(Integer.valueOf(navDestination4.k())));
                    }
                })) {
                    this.m.put(Integer.valueOf(navDestination3.k()), navBackStackEntryState2.b());
                }
                this.n.put(navBackStackEntryState2.b(), cVar);
            }
        }
        n0();
        return ref$BooleanRef.element;
    }

    public final void X(NavBackStackEntry navBackStackEntry, boolean z, c cVar) {
        s15 s15Var;
        dn7 c;
        Set set;
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) w().i();
        if (cr3.a(navBackStackEntry2, navBackStackEntry)) {
            w().removeLast();
            NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.x.get(F().d(navBackStackEntry2.f().l()));
            boolean z2 = true;
            if ((navControllerNavigatorState == null || (c = navControllerNavigatorState.c()) == null || (set = (Set) c.getValue()) == null || !set.contains(navBackStackEntry2)) && !this.l.containsKey(navBackStackEntry2)) {
                z2 = false;
            }
            Lifecycle.State b2 = navBackStackEntry2.getLifecycle().b();
            Lifecycle.State state = Lifecycle.State.CREATED;
            if (b2.isAtLeast(state)) {
                if (z) {
                    navBackStackEntry2.m(state);
                    cVar.addFirst(new NavBackStackEntryState(navBackStackEntry2));
                }
                if (!z2) {
                    navBackStackEntry2.m(Lifecycle.State.DESTROYED);
                    l0(navBackStackEntry2);
                } else {
                    navBackStackEntry2.m(state);
                }
            }
            if (!z && !z2 && (s15Var = this.q) != null) {
                s15Var.t(navBackStackEntry2.g());
                return;
            }
            return;
        }
        throw new IllegalStateException(("Attempted to pop " + navBackStackEntry.f() + ", which is not the top of the back stack (" + navBackStackEntry2.f() + ')').toString());
    }

    public final List Z() {
        ArrayList arrayList = new ArrayList();
        for (NavControllerNavigatorState navControllerNavigatorState : this.x.values()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : (Iterable) navControllerNavigatorState.c().getValue()) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if (!arrayList.contains(navBackStackEntry) && !navBackStackEntry.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            av0.x(arrayList, arrayList2);
        }
        c w = w();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : w) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj2;
            if (!arrayList.contains(navBackStackEntry2) && navBackStackEntry2.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        av0.x(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((NavBackStackEntry) obj3).f() instanceof NavGraph)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public void a0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(this.a.getClassLoader());
        this.e = bundle.getBundle("android-support-nav:controller:navigatorState");
        this.f = bundle.getParcelableArray("android-support-nav:controller:backStack");
        this.n.clear();
        int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = intArray[i];
                i++;
                this.m.put(Integer.valueOf(i3), stringArrayList.get(i2));
                i2++;
            }
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String str : stringArrayList2) {
                Parcelable[] parcelableArray = bundle.getParcelableArray(cr3.o("android-support-nav:controller:backStackStates:", str));
                if (parcelableArray != null) {
                    Map map = this.n;
                    cr3.e(str, "id");
                    c cVar = new c(parcelableArray.length);
                    Iterator a2 = jt.a(parcelableArray);
                    while (a2.hasNext()) {
                        Parcelable parcelable = (Parcelable) a2.next();
                        if (parcelable != null) {
                            cVar.add((NavBackStackEntryState) parcelable);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        }
                    }
                    dd8 dd8Var = dd8.a;
                    map.put(str, cVar);
                }
            }
        }
        this.g = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    public final boolean b0(int i, final Bundle bundle, x15 x15Var, Navigator.a aVar) {
        NavBackStackEntry navBackStackEntry;
        NavDestination f;
        if (!this.m.containsKey(Integer.valueOf(i))) {
            return false;
        }
        final String str = (String) this.m.get(Integer.valueOf(i));
        av0.C(this.m.values(), new vu2() { // from class: androidx.navigation.NavController$restoreStateInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@Nullable String str2) {
                return Boolean.valueOf(cr3.a(str2, str));
            }
        });
        final List H2 = H((c) this.n.remove(str));
        ArrayList<List> arrayList = new ArrayList();
        ArrayList<NavBackStackEntry> arrayList2 = new ArrayList();
        for (Object obj : H2) {
            if (!(((NavBackStackEntry) obj).f() instanceof NavGraph)) {
                arrayList2.add(obj);
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : arrayList2) {
            List list = (List) CollectionsKt___CollectionsKt.l0(arrayList);
            String str2 = null;
            if (list != null && (navBackStackEntry = (NavBackStackEntry) CollectionsKt___CollectionsKt.k0(list)) != null && (f = navBackStackEntry.f()) != null) {
                str2 = f.l();
            }
            if (cr3.a(str2, navBackStackEntry2.f().l())) {
                list.add(navBackStackEntry2);
            } else {
                arrayList.add(vu0.o(navBackStackEntry2));
            }
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        for (List list2 : arrayList) {
            Navigator d = this.w.d(((NavBackStackEntry) CollectionsKt___CollectionsKt.X(list2)).f().l());
            final Ref$IntRef ref$IntRef = new Ref$IntRef();
            N(d, list2, x15Var, aVar, new vu2() { // from class: androidx.navigation.NavController$restoreStateInternal$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((NavBackStackEntry) obj2);
                    return dd8.a;
                }

                public final void invoke(@NotNull NavBackStackEntry navBackStackEntry3) {
                    List<NavBackStackEntry> j;
                    cr3.f(navBackStackEntry3, "entry");
                    Ref$BooleanRef.this.element = true;
                    int indexOf = H2.indexOf(navBackStackEntry3);
                    if (indexOf != -1) {
                        int i2 = indexOf + 1;
                        j = H2.subList(ref$IntRef.element, i2);
                        ref$IntRef.element = i2;
                    } else {
                        j = vu0.j();
                    }
                    this.n(navBackStackEntry3.f(), bundle, navBackStackEntry3, j);
                }
            });
        }
        return ref$BooleanRef.element;
    }

    public Bundle c0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this.w.e().entrySet()) {
            String str = (String) entry.getKey();
            Bundle i = ((Navigator) entry.getValue()).i();
            if (i != null) {
                arrayList.add(str);
                bundle2.putBundle(str, i);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        } else {
            bundle = null;
        }
        if (!w().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[w().size()];
            Iterator<E> it2 = w().iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                parcelableArr[i2] = new NavBackStackEntryState((NavBackStackEntry) it2.next());
                i2++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.m.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.m.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i3 = 0;
            for (Map.Entry entry2 : this.m.entrySet()) {
                iArr[i3] = ((Number) entry2.getKey()).intValue();
                arrayList2.add((String) entry2.getValue());
                i3++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.n.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : this.n.entrySet()) {
                String str2 = (String) entry3.getKey();
                c cVar = (c) entry3.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[cVar.size()];
                int i4 = 0;
                for (Object obj : cVar) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        vu0.s();
                    }
                    parcelableArr2[i4] = (NavBackStackEntryState) obj;
                    i4 = i5;
                }
                bundle.putParcelableArray(cr3.o("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.g) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.g);
        }
        return bundle;
    }

    public void d0(int i) {
        f0(E().b(i), null);
    }

    public void e0(int i, Bundle bundle) {
        f0(E().b(i), bundle);
    }

    public void f0(NavGraph navGraph, Bundle bundle) {
        cr3.f(navGraph, "graph");
        if (!cr3.a(this.d, navGraph)) {
            NavGraph navGraph2 = this.d;
            if (navGraph2 != null) {
                for (Integer num : new ArrayList(this.m.keySet())) {
                    cr3.e(num, "id");
                    p(num.intValue());
                }
                W(this, navGraph2.k(), true, false, 4, null);
            }
            this.d = navGraph;
            P(bundle);
            return;
        }
        int q = navGraph.B().q();
        int i = 0;
        while (i < q) {
            int i2 = i + 1;
            NavDestination navDestination = (NavDestination) navGraph.B().r(i);
            NavGraph navGraph3 = this.d;
            cr3.c(navGraph3);
            navGraph3.B().p(i, navDestination);
            c w = w();
            ArrayList<NavBackStackEntry> arrayList = new ArrayList();
            for (Object obj : w) {
                int k = ((NavBackStackEntry) obj).f().k();
                if (navDestination != null && k == navDestination.k()) {
                    arrayList.add(obj);
                }
            }
            for (NavBackStackEntry navBackStackEntry : arrayList) {
                cr3.e(navDestination, "newDestination");
                navBackStackEntry.l(navDestination);
            }
            i = i2;
        }
    }

    public void g0(j24 j24Var) {
        Lifecycle lifecycle;
        cr3.f(j24Var, "owner");
        if (cr3.a(j24Var, this.f50o)) {
            return;
        }
        j24 j24Var2 = this.f50o;
        if (j24Var2 != null && (lifecycle = j24Var2.getLifecycle()) != null) {
            lifecycle.d(this.t);
        }
        this.f50o = j24Var;
        j24Var.getLifecycle().a(this.t);
    }

    public void h0(OnBackPressedDispatcher onBackPressedDispatcher) {
        cr3.f(onBackPressedDispatcher, "dispatcher");
        if (cr3.a(onBackPressedDispatcher, this.p)) {
            return;
        }
        j24 j24Var = this.f50o;
        if (j24Var != null) {
            this.u.remove();
            this.p = onBackPressedDispatcher;
            onBackPressedDispatcher.h(j24Var, this.u);
            Lifecycle lifecycle = j24Var.getLifecycle();
            lifecycle.d(this.t);
            lifecycle.a(this.t);
            return;
        }
        throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
    }

    public void i0(mt8 mt8Var) {
        cr3.f(mt8Var, "viewModelStore");
        s15 s15Var = this.q;
        s15.b bVar = s15.b;
        if (cr3.a(s15Var, bVar.a(mt8Var))) {
            return;
        }
        if (w().isEmpty()) {
            this.q = bVar.a(mt8Var);
            return;
        }
        throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
    }

    public final boolean j0() {
        Bundle bundle;
        int i = 0;
        if (!this.g) {
            return false;
        }
        Activity activity = this.b;
        cr3.c(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        cr3.c(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        cr3.c(intArray);
        cr3.e(intArray, "extras!!.getIntArray(KEY_DEEP_LINK_IDS)!!");
        List U = ArraysKt___ArraysKt.U(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        int intValue = ((Number) av0.G(U)).intValue();
        if (parcelableArrayList != null) {
            Bundle bundle2 = (Bundle) av0.G(parcelableArrayList);
        }
        if (U.isEmpty()) {
            return false;
        }
        NavDestination u = u(C(), intValue);
        if (u instanceof NavGraph) {
            intValue = NavGraph.p.a((NavGraph) u).k();
        }
        NavDestination A = A();
        if (A == null || intValue != A.k()) {
            return false;
        }
        t15 q = q();
        Bundle a2 = ee0.a(ca8.a("android-support-nav:controller:deepLinkIntent", intent));
        Bundle bundle3 = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle3 != null) {
            a2.putAll(bundle3);
        }
        q.e(a2);
        for (Object obj : U) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            int intValue2 = ((Number) obj).intValue();
            if (parcelableArrayList == null) {
                bundle = null;
            } else {
                bundle = (Bundle) parcelableArrayList.get(i);
            }
            q.a(intValue2, bundle);
            i = i2;
        }
        q.b().h();
        Activity activity2 = this.b;
        if (activity2 != null) {
            activity2.finish();
        }
        return true;
    }

    public final boolean k0() {
        NavDestination A = A();
        cr3.c(A);
        int k = A.k();
        for (NavGraph m = A.m(); m != null; m = m.m()) {
            if (m.D() != k) {
                Bundle bundle = new Bundle();
                Activity activity = this.b;
                if (activity != null) {
                    cr3.c(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.b;
                        cr3.c(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.b;
                            cr3.c(activity3);
                            bundle.putParcelable("android-support-nav:controller:deepLinkIntent", activity3.getIntent());
                            NavGraph navGraph = this.d;
                            cr3.c(navGraph);
                            Activity activity4 = this.b;
                            cr3.c(activity4);
                            Intent intent = activity4.getIntent();
                            cr3.e(intent, "activity!!.intent");
                            NavDestination.a o2 = navGraph.o(new u15(intent));
                            if (o2 != null) {
                                bundle.putAll(o2.b().e(o2.c()));
                            }
                        }
                    }
                }
                t15.g(new t15(this), m.k(), null, 2, null).e(bundle).b().h();
                Activity activity5 = this.b;
                if (activity5 != null) {
                    activity5.finish();
                    return true;
                }
                return true;
            }
            k = m.k();
        }
        return false;
    }

    public final NavBackStackEntry l0(NavBackStackEntry navBackStackEntry) {
        cr3.f(navBackStackEntry, "child");
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) this.k.remove(navBackStackEntry);
        Integer num = null;
        if (navBackStackEntry2 == null) {
            return null;
        }
        AtomicInteger atomicInteger = (AtomicInteger) this.l.get(navBackStackEntry2);
        if (atomicInteger != null) {
            num = Integer.valueOf(atomicInteger.decrementAndGet());
        }
        if (num != null && num.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.x.get(this.w.d(navBackStackEntry2.f().l()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.e(navBackStackEntry2);
            }
            this.l.remove(navBackStackEntry2);
        }
        return navBackStackEntry2;
    }

    public final void m0() {
        NavDestination navDestination;
        dn7 c;
        Set set;
        Boolean valueOf;
        AtomicInteger atomicInteger;
        List<NavBackStackEntry> M0 = CollectionsKt___CollectionsKt.M0(w());
        if (M0.isEmpty()) {
            return;
        }
        NavDestination f = ((NavBackStackEntry) CollectionsKt___CollectionsKt.k0(M0)).f();
        if (f instanceof ho2) {
            for (NavBackStackEntry navBackStackEntry : CollectionsKt___CollectionsKt.u0(M0)) {
                navDestination = navBackStackEntry.f();
                if (!(navDestination instanceof NavGraph) && !(navDestination instanceof ho2)) {
                    break;
                }
            }
        }
        navDestination = null;
        HashMap hashMap = new HashMap();
        for (NavBackStackEntry navBackStackEntry2 : CollectionsKt___CollectionsKt.u0(M0)) {
            Lifecycle.State h = navBackStackEntry2.h();
            NavDestination f2 = navBackStackEntry2.f();
            if (f != null && f2.k() == f.k()) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                if (h != state) {
                    NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.x.get(F().d(navBackStackEntry2.f().l()));
                    if (navControllerNavigatorState == null || (c = navControllerNavigatorState.c()) == null || (set = (Set) c.getValue()) == null) {
                        valueOf = null;
                    } else {
                        valueOf = Boolean.valueOf(set.contains(navBackStackEntry2));
                    }
                    if (!cr3.a(valueOf, Boolean.TRUE) && ((atomicInteger = (AtomicInteger) this.l.get(navBackStackEntry2)) == null || atomicInteger.get() != 0)) {
                        hashMap.put(navBackStackEntry2, state);
                    } else {
                        hashMap.put(navBackStackEntry2, Lifecycle.State.STARTED);
                    }
                }
                f = f.m();
            } else if (navDestination != null && f2.k() == navDestination.k()) {
                if (h == Lifecycle.State.RESUMED) {
                    navBackStackEntry2.m(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (h != state2) {
                        hashMap.put(navBackStackEntry2, state2);
                    }
                }
                navDestination = navDestination.m();
            } else {
                navBackStackEntry2.m(Lifecycle.State.CREATED);
            }
        }
        for (NavBackStackEntry navBackStackEntry3 : M0) {
            Lifecycle.State state3 = (Lifecycle.State) hashMap.get(navBackStackEntry3);
            if (state3 != null) {
                navBackStackEntry3.m(state3);
            } else {
                navBackStackEntry3.n();
            }
        }
    }

    public final void n(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list) {
        c<NavBackStackEntry> cVar;
        NavDestination navDestination2;
        List list2;
        NavBackStackEntry navBackStackEntry2;
        Bundle bundle2;
        NavGraph f;
        NavDestination f2;
        Object obj;
        NavGraph navGraph;
        Object obj2;
        List list3;
        Bundle bundle3;
        Bundle bundle4 = bundle;
        NavBackStackEntry navBackStackEntry3 = navBackStackEntry;
        List list4 = list;
        NavDestination f3 = navBackStackEntry.f();
        if (!(f3 instanceof ho2)) {
            while (!w().isEmpty() && (((NavBackStackEntry) w().i()).f() instanceof ho2) && W(this, ((NavBackStackEntry) w().i()).f().k(), true, false, 4, null)) {
            }
        }
        c cVar2 = new c();
        NavBackStackEntry navBackStackEntry4 = null;
        if (navDestination instanceof NavGraph) {
            NavDestination navDestination3 = f3;
            while (true) {
                cr3.c(navDestination3);
                NavGraph m = navDestination3.m();
                if (m != null) {
                    ListIterator listIterator = list4.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj2 = listIterator.previous();
                            if (cr3.a(((NavBackStackEntry) obj2).f(), m)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntry5 = (NavBackStackEntry) obj2;
                    if (navBackStackEntry5 == null) {
                        navDestination2 = f3;
                        list3 = list4;
                        bundle3 = bundle4;
                        navBackStackEntry2 = navBackStackEntry3;
                        navBackStackEntry5 = NavBackStackEntry.a.b(NavBackStackEntry.n, this.a, m, bundle, D(), this.q, null, null, 96, null);
                    } else {
                        navDestination2 = f3;
                        list3 = list4;
                        navBackStackEntry2 = navBackStackEntry3;
                        bundle3 = bundle4;
                    }
                    cVar2.addFirst(navBackStackEntry5);
                    if ((!w().isEmpty()) && ((NavBackStackEntry) w().i()).f() == m) {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = m;
                        cVar = cVar2;
                        Y(this, (NavBackStackEntry) w().i(), false, null, 6, null);
                    } else {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = m;
                        cVar = cVar2;
                    }
                } else {
                    navGraph = m;
                    cVar = cVar2;
                    navDestination2 = f3;
                    list2 = list4;
                    navBackStackEntry2 = navBackStackEntry3;
                    bundle2 = bundle4;
                }
                if (navGraph == null || navGraph == navDestination) {
                    break;
                }
                navBackStackEntry3 = navBackStackEntry2;
                cVar2 = cVar;
                navDestination3 = navGraph;
                bundle4 = bundle2;
                list4 = list2;
                f3 = navDestination2;
            }
        } else {
            cVar = cVar2;
            navDestination2 = f3;
            list2 = list4;
            navBackStackEntry2 = navBackStackEntry3;
            bundle2 = bundle4;
        }
        if (cVar.isEmpty()) {
            f = navDestination2;
        } else {
            f = ((NavBackStackEntry) cVar.f()).f();
        }
        while (f != null && t(f.k()) == null) {
            f = f.m();
            if (f != null) {
                ListIterator listIterator2 = list2.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        obj = listIterator2.previous();
                        if (cr3.a(((NavBackStackEntry) obj).f(), f)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntry6 = (NavBackStackEntry) obj;
                if (navBackStackEntry6 == null) {
                    navBackStackEntry6 = NavBackStackEntry.a.b(NavBackStackEntry.n, this.a, f, f.e(bundle2), D(), this.q, null, null, 96, null);
                }
                cVar.addFirst(navBackStackEntry6);
            }
        }
        if (!cVar.isEmpty()) {
            navDestination2 = ((NavBackStackEntry) cVar.i()).f();
        }
        while (!w().isEmpty() && (((NavBackStackEntry) w().i()).f() instanceof NavGraph) && ((NavGraph) ((NavBackStackEntry) w().i()).f()).y(navDestination2.k(), false) == null) {
            Y(this, (NavBackStackEntry) w().i(), false, null, 6, null);
        }
        NavBackStackEntry navBackStackEntry7 = (NavBackStackEntry) w().g();
        if (navBackStackEntry7 == null) {
            navBackStackEntry7 = (NavBackStackEntry) cVar.g();
        }
        if (navBackStackEntry7 == null) {
            f2 = null;
        } else {
            f2 = navBackStackEntry7.f();
        }
        if (!cr3.a(f2, this.d)) {
            ListIterator listIterator3 = list2.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object previous = listIterator3.previous();
                NavDestination f4 = ((NavBackStackEntry) previous).f();
                NavGraph navGraph2 = this.d;
                cr3.c(navGraph2);
                if (cr3.a(f4, navGraph2)) {
                    navBackStackEntry4 = previous;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntry8 = navBackStackEntry4;
            if (navBackStackEntry8 == null) {
                NavBackStackEntry.a aVar = NavBackStackEntry.n;
                Context context = this.a;
                NavGraph navGraph3 = this.d;
                cr3.c(navGraph3);
                NavGraph navGraph4 = this.d;
                cr3.c(navGraph4);
                navBackStackEntry8 = NavBackStackEntry.a.b(aVar, context, navGraph3, navGraph4.e(bundle2), D(), this.q, null, null, 96, null);
            }
            cVar.addFirst(navBackStackEntry8);
        }
        for (NavBackStackEntry navBackStackEntry9 : cVar) {
            Object obj3 = this.x.get(this.w.d(navBackStackEntry9.f().l()));
            if (obj3 != null) {
                ((NavControllerNavigatorState) obj3).k(navBackStackEntry9);
            } else {
                throw new IllegalStateException(("NavigatorBackStack for " + navDestination.l() + " should already be created").toString());
            }
        }
        w().addAll(cVar);
        w().add(navBackStackEntry2);
        for (NavBackStackEntry navBackStackEntry10 : CollectionsKt___CollectionsKt.s0(cVar, navBackStackEntry2)) {
            NavGraph m2 = navBackStackEntry10.f().m();
            if (m2 != null) {
                J(navBackStackEntry10, x(m2.k()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
        if (B() > 1) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n0() {
        /*
            r3 = this;
            o.af5 r0 = r3.u
            boolean r1 = r3.v
            if (r1 == 0) goto Le
            int r1 = r3.B()
            r2 = 1
            if (r1 <= r2) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.n0():void");
    }

    public final boolean p(int i) {
        for (NavControllerNavigatorState navControllerNavigatorState : this.x.values()) {
            navControllerNavigatorState.i(true);
        }
        boolean b0 = b0(i, null, null, null);
        for (NavControllerNavigatorState navControllerNavigatorState2 : this.x.values()) {
            navControllerNavigatorState2.i(false);
        }
        if (b0 && V(i, true, false)) {
            return true;
        }
        return false;
    }

    public t15 q() {
        return new t15(this);
    }

    public final boolean r() {
        while (!w().isEmpty() && (((NavBackStackEntry) w().i()).f() instanceof NavGraph)) {
            Y(this, (NavBackStackEntry) w().i(), false, null, 6, null);
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) w().j();
        if (navBackStackEntry != null) {
            this.C.add(navBackStackEntry);
        }
        this.B++;
        m0();
        int i = this.B - 1;
        this.B = i;
        if (i == 0) {
            List<NavBackStackEntry> M0 = CollectionsKt___CollectionsKt.M0(this.C);
            this.C.clear();
            for (NavBackStackEntry navBackStackEntry2 : M0) {
                Iterator it2 = this.r.iterator();
                if (!it2.hasNext()) {
                    this.E.b(navBackStackEntry2);
                } else {
                    j58.a(it2.next());
                    navBackStackEntry2.f();
                    navBackStackEntry2.d();
                    throw null;
                }
            }
            this.i.b(Z());
        }
        if (navBackStackEntry != null) {
            return true;
        }
        return false;
    }

    public void s(boolean z) {
        this.v = z;
        n0();
    }

    public final NavDestination t(int i) {
        NavGraph navGraph = this.d;
        NavDestination navDestination = null;
        if (navGraph == null) {
            return null;
        }
        cr3.c(navGraph);
        if (navGraph.k() == i) {
            return this.d;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) w().j();
        if (navBackStackEntry != null) {
            navDestination = navBackStackEntry.f();
        }
        if (navDestination == null) {
            navDestination = this.d;
            cr3.c(navDestination);
        }
        return u(navDestination, i);
    }

    public final NavDestination u(NavDestination navDestination, int i) {
        NavGraph m;
        if (navDestination.k() == i) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            m = (NavGraph) navDestination;
        } else {
            m = navDestination.m();
            cr3.c(m);
        }
        return m.x(i);
    }

    public final String v(int[] iArr) {
        NavGraph navGraph = this.d;
        int length = iArr.length;
        int i = 0;
        while (true) {
            NavDestination navDestination = null;
            if (i >= length) {
                return null;
            }
            int i2 = i + 1;
            int i3 = iArr[i];
            if (i == 0) {
                NavGraph navGraph2 = this.d;
                cr3.c(navGraph2);
                if (navGraph2.k() == i3) {
                    navDestination = this.d;
                }
            } else {
                cr3.c(navGraph);
                navDestination = navGraph.x(i3);
            }
            if (navDestination == null) {
                return NavDestination.j.b(this.a, i3);
            }
            if (i != iArr.length - 1 && (navDestination instanceof NavGraph)) {
                navGraph = (NavGraph) navDestination;
                while (true) {
                    cr3.c(navGraph);
                    if (navGraph.x(navGraph.D()) instanceof NavGraph) {
                        navGraph = (NavGraph) navGraph.x(navGraph.D());
                    }
                }
            }
            i = i2;
        }
    }

    public c w() {
        return this.h;
    }

    public NavBackStackEntry x(int i) {
        Object obj;
        c w = w();
        ListIterator<E> listIterator = w.listIterator(w.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                if (((NavBackStackEntry) obj).f().k() == i) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        throw new IllegalArgumentException(("No destination with ID " + i + " is on the NavController's back stack. The current destination is " + A()).toString());
    }

    public final Context y() {
        return this.a;
    }

    public NavBackStackEntry z() {
        return (NavBackStackEntry) w().j();
    }
}
