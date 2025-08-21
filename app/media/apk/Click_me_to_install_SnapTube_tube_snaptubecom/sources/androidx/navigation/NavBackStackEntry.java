package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.lifecycle.h;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.navigation.NavBackStackEntry;
import java.util.Set;
import java.util.UUID;
import o.c25;
import o.cr3;
import o.fr6;
import o.gr6;
import o.gt8;
import o.i14;
import o.j24;
import o.mt8;
import o.nf1;
import o.nt8;
import o.o13;
import o.tu2;
import o.x71;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class NavBackStackEntry implements j24, nt8, d, gr6 {
    public static final a n = new a(null);
    public final Context a;
    public NavDestination b;
    public final Bundle c;
    public Lifecycle.State d;
    public final c25 e;
    public final String f;
    public final Bundle g;
    public h h;
    public final fr6 i;
    public boolean j;
    public final i14 k;
    public final i14 l;
    public Lifecycle.State m;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ NavBackStackEntry b(a aVar, Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, c25 c25Var, String str, Bundle bundle2, int i, Object obj) {
            Bundle bundle3;
            Lifecycle.State state2;
            c25 c25Var2;
            String str2;
            Bundle bundle4;
            if ((i & 4) != 0) {
                bundle3 = null;
            } else {
                bundle3 = bundle;
            }
            if ((i & 8) != 0) {
                state2 = Lifecycle.State.CREATED;
            } else {
                state2 = state;
            }
            if ((i & 16) != 0) {
                c25Var2 = null;
            } else {
                c25Var2 = c25Var;
            }
            if ((i & 32) != 0) {
                String uuid = UUID.randomUUID().toString();
                cr3.e(uuid, "randomUUID().toString()");
                str2 = uuid;
            } else {
                str2 = str;
            }
            if ((i & 64) != 0) {
                bundle4 = null;
            } else {
                bundle4 = bundle2;
            }
            return aVar.a(context, navDestination, bundle3, state2, c25Var2, str2, bundle4);
        }

        public final NavBackStackEntry a(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, c25 c25Var, String str, Bundle bundle2) {
            cr3.f(navDestination, "destination");
            cr3.f(state, "hostLifecycleState");
            cr3.f(str, "id");
            return new NavBackStackEntry(context, navDestination, bundle, state, c25Var, str, bundle2, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends androidx.lifecycle.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gr6 gr6Var, Bundle bundle) {
            super(gr6Var, bundle);
            cr3.f(gr6Var, "owner");
        }

        @Override // androidx.lifecycle.a
        public gt8 c(String str, Class cls, k kVar) {
            cr3.f(str, "key");
            cr3.f(cls, "modelClass");
            cr3.f(kVar, "handle");
            return new c(kVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends gt8 {
        public final k a;

        public c(@NotNull k kVar) {
            cr3.f(kVar, "handle");
            this.a = kVar;
        }

        public final k s() {
            return this.a;
        }
    }

    public /* synthetic */ NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, c25 c25Var, String str, Bundle bundle2, nf1 nf1Var) {
        this(context, navDestination, bundle, state, c25Var, str, bundle2);
    }

    public final Bundle d() {
        return this.c;
    }

    public final l e() {
        return (l) this.k.getValue();
    }

    public boolean equals(Object obj) {
        Set<String> keySet;
        Object obj2;
        if (obj == null || !(obj instanceof NavBackStackEntry)) {
            return false;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
        if (!cr3.a(this.f, navBackStackEntry.f) || !cr3.a(this.b, navBackStackEntry.b) || !cr3.a(this.h, navBackStackEntry.h) || !cr3.a(getSavedStateRegistry(), navBackStackEntry.getSavedStateRegistry())) {
            return false;
        }
        if (!cr3.a(this.c, navBackStackEntry.c)) {
            Bundle bundle = this.c;
            if (bundle == null || (keySet = bundle.keySet()) == null) {
                return false;
            }
            if (!keySet.isEmpty()) {
                for (String str : keySet) {
                    Object obj3 = d().get(str);
                    Bundle d = navBackStackEntry.d();
                    if (d == null) {
                        obj2 = null;
                    } else {
                        obj2 = d.get(str);
                    }
                    if (!cr3.a(obj3, obj2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final NavDestination f() {
        return this.b;
    }

    public final String g() {
        return this.f;
    }

    @Override // androidx.lifecycle.d
    public /* synthetic */ x71 getDefaultViewModelCreationExtras() {
        return o13.a(this);
    }

    @Override // androidx.lifecycle.d
    public n.b getDefaultViewModelProviderFactory() {
        return e();
    }

    @Override // o.j24
    public Lifecycle getLifecycle() {
        return this.h;
    }

    @Override // o.gr6
    public androidx.savedstate.a getSavedStateRegistry() {
        androidx.savedstate.a b2 = this.i.b();
        cr3.e(b2, "savedStateRegistryController.savedStateRegistry");
        return b2;
    }

    @Override // o.nt8
    public mt8 getViewModelStore() {
        if (this.j) {
            if (this.h.b() != Lifecycle.State.DESTROYED) {
                c25 c25Var = this.e;
                if (c25Var != null) {
                    return c25Var.c(this.f);
                }
                throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
            }
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
    }

    public final Lifecycle.State h() {
        return this.m;
    }

    public int hashCode() {
        Set<String> keySet;
        int hashCode;
        int hashCode2 = (this.f.hashCode() * 31) + this.b.hashCode();
        Bundle bundle = this.c;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            for (String str : keySet) {
                int i = hashCode2 * 31;
                Object obj = d().get(str);
                if (obj == null) {
                    hashCode = 0;
                } else {
                    hashCode = obj.hashCode();
                }
                hashCode2 = i + hashCode;
            }
        }
        return (((hashCode2 * 31) + this.h.hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    public final k i() {
        return (k) this.l.getValue();
    }

    public final void j(Lifecycle.Event event) {
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        Lifecycle.State targetState = event.getTargetState();
        cr3.e(targetState, "event.targetState");
        this.d = targetState;
        n();
    }

    public final void k(Bundle bundle) {
        cr3.f(bundle, "outBundle");
        this.i.e(bundle);
    }

    public final void l(NavDestination navDestination) {
        cr3.f(navDestination, "<set-?>");
        this.b = navDestination;
    }

    public final void m(Lifecycle.State state) {
        cr3.f(state, "maxState");
        this.m = state;
        n();
    }

    public final void n() {
        if (!this.j) {
            this.i.d(this.g);
            this.j = true;
        }
        if (this.d.ordinal() < this.m.ordinal()) {
            this.h.o(this.d);
        } else {
            this.h.o(this.m);
        }
    }

    public NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, c25 c25Var, String str, Bundle bundle2) {
        this.a = context;
        this.b = navDestination;
        this.c = bundle;
        this.d = state;
        this.e = c25Var;
        this.f = str;
        this.g = bundle2;
        this.h = new h(this);
        fr6 a2 = fr6.a(this);
        cr3.e(a2, "create(this)");
        this.i = a2;
        this.k = kotlin.b.b(new tu2() { // from class: androidx.navigation.NavBackStackEntry$defaultFactory$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final l invoke() {
                Context context2;
                context2 = NavBackStackEntry.this.a;
                Context applicationContext = context2 == null ? null : context2.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                NavBackStackEntry navBackStackEntry = NavBackStackEntry.this;
                return new l(application, navBackStackEntry, navBackStackEntry.d());
            }
        });
        this.l = kotlin.b.b(new tu2() { // from class: androidx.navigation.NavBackStackEntry$savedStateHandle$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final k invoke() {
                boolean z;
                h hVar;
                z = NavBackStackEntry.this.j;
                if (z) {
                    hVar = NavBackStackEntry.this.h;
                    if (hVar.b() != Lifecycle.State.DESTROYED) {
                        return ((NavBackStackEntry.c) new n(NavBackStackEntry.this, new NavBackStackEntry.b(NavBackStackEntry.this, null)).a(NavBackStackEntry.c.class)).s();
                    }
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                }
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
            }
        });
        this.m = Lifecycle.State.INITIALIZED;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry(NavBackStackEntry navBackStackEntry, Bundle bundle) {
        this(navBackStackEntry.a, navBackStackEntry.b, bundle, navBackStackEntry.d, navBackStackEntry.e, navBackStackEntry.f, navBackStackEntry.g);
        cr3.f(navBackStackEntry, "entry");
        this.d = navBackStackEntry.d;
        m(navBackStackEntry.m);
    }
}
