package com.snaptube.premium.navigator;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.home.SearchTabNavigationFragment;
import com.snaptube.premium.myfiles.FilesTabNavigationFragment;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.settings.SettingTabNavigationFragment;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.cv0;
import o.dd3;
import o.dd8;
import o.di;
import o.dm6;
import o.e88;
import o.eg3;
import o.eq6;
import o.fr2;
import o.hc7;
import o.mt8;
import o.n92;
import o.p44;
import o.rd5;
import o.rf3;
import o.s06;
import o.tu2;
import o.ve6;
import o.vu2;
import o.x15;
import o.x71;
import o.y15;
import o.z15;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class STNavigator implements dd3 {
    public static final STNavigator a = new STNavigator();
    public static final rf3 b = new eq6();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LaunchFlag.values().length];
            try {
                iArr[LaunchFlag.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LaunchFlag.SINGLE_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LaunchFlag.SINGLE_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LaunchFlag.CLEAR_WHOLE_BACKSTACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LaunchFlag.MOVE_TO_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final Intent E(dm6 dm6Var) {
        Intent intent;
        Intent intent2;
        Bundle c = dm6Var.c();
        if (c == null || (intent2 = (Intent) c.getParcelable("intent")) == null) {
            Bundle c2 = dm6Var.c();
            if (c2 != null) {
                intent = new Intent().putExtras(c2);
            } else {
                intent = null;
            }
            Intent intent3 = intent;
            if (intent3 == null) {
                return new Intent();
            }
            return intent3;
        }
        return intent2;
    }

    public static final void t(AppCompatActivity appCompatActivity, dm6 dm6Var, Class cls, LaunchFlag launchFlag, boolean z) {
        cr3.f(appCompatActivity, "$activity");
        cr3.f(dm6Var, "$route");
        cr3.f(cls, "$hostFragment");
        cr3.f(launchFlag, "$flag");
        if (z) {
            STNavigator sTNavigator = a;
            HomePageFragment m = sTNavigator.m(appCompatActivity);
            if (m != null) {
                sTNavigator.C(m, dm6Var.f());
            }
            Fragment n = sTNavigator.n(appCompatActivity, cls);
            if (n != null) {
                sTNavigator.v(fr2.a(n), dm6Var, launchFlag);
            }
        }
    }

    public static final dd8 w(y15 y15Var, dm6 dm6Var) {
        final e88 d = dm6Var.d();
        if (d != null) {
            y15Var.a(new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$applyAnim$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((di) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull di diVar) {
                    cr3.f(diVar, "$this$anim");
                    diVar.e(e88.this.a());
                    diVar.f(e88.this.b());
                    diVar.g(e88.this.c());
                    diVar.h(e88.this.d());
                }
            });
            return dd8.a;
        }
        return null;
    }

    public static final x15 x(final int i, final dm6 dm6Var) {
        return z15.a(new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$buildSingleTaskNavOption$1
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
                cr3.f(y15Var, "$this$navOptions");
                STNavigator.w(y15Var, dm6Var);
                y15Var.g(i, new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$buildSingleTaskNavOption$1.1
                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((s06) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull s06 s06Var) {
                        cr3.f(s06Var, "$this$popUpTo");
                        s06Var.c(true);
                    }
                });
            }
        });
    }

    public static final x15 y(final dm6 dm6Var) {
        return z15.a(new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$buildSingleTopNavOption$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y15) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull y15 y15Var) {
                cr3.f(y15Var, "$this$navOptions");
                STNavigator.w(y15Var, dm6.this);
                y15Var.h(true);
            }
        });
    }

    public static final x15 z(final dm6 dm6Var) {
        return z15.a(new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$buildStandardNavOption$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y15) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull y15 y15Var) {
                cr3.f(y15Var, "$this$navOptions");
                STNavigator.w(y15Var, dm6.this);
            }
        });
    }

    public final void A(Context context, dm6 dm6Var, LaunchFlag launchFlag) {
        Class b2 = dm6Var.b();
        if (dm6Var.e() == null) {
            r(context, dm6Var, launchFlag);
        } else if ((context instanceof AppCompatActivity) && cr3.a(context.getClass(), b2)) {
            s((AppCompatActivity) context, dm6Var, launchFlag);
        } else {
            k(context, dm6Var, launchFlag);
        }
    }

    public final void B(NavController navController, int i, Bundle bundle, x15 x15Var) {
        Lifecycle.State state;
        Context y;
        Lifecycle c;
        try {
            navController.K(i, bundle, x15Var);
        } catch (Throwable th) {
            if (navController != null && (y = navController.y()) != null && (c = LifecycleKtxKt.c(y)) != null) {
                state = c.b();
            } else {
                state = null;
            }
            ProductionEnv.throwExceptForDebugging("NavigatorException", new IllegalStateException("context state:" + state, th));
        }
    }

    public final void C(HomePageFragment homePageFragment, Class cls) {
        if (cr3.a(cls, SearchTabNavigationFragment.class)) {
            homePageFragment.U3();
        } else if (cr3.a(cls, FilesTabNavigationFragment.class)) {
            homePageFragment.V3();
        } else if (cr3.a(cls, SettingTabNavigationFragment.class)) {
            homePageFragment.W3();
        } else {
            String simpleName = cls.getSimpleName();
            cr3.e(simpleName, "hostFragment.simpleName");
            throw new InvalidHostFragmentIdException(simpleName);
        }
    }

    public final boolean D(Context context, dm6 dm6Var, LaunchFlag launchFlag) {
        Class e;
        Class<?>[] interfaces;
        Fragment n;
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        List K;
        Fragment fragment;
        if (launchFlag != LaunchFlag.SINGLE_TOP || (e = dm6Var.e()) == null || (interfaces = e.getInterfaces()) == null || !ArraysKt___ArraysKt.s(interfaces, eg3.class) || dm6Var.f() == null) {
            return false;
        }
        dd8 dd8Var = null;
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (appCompatActivity != null && (n = n(appCompatActivity, dm6Var.f())) != null && (childFragmentManager = n.getChildFragmentManager()) != null && (fragments = childFragmentManager.getFragments()) != null && (K = cv0.K(fragments, dm6Var.e())) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.a0(K)) != null) {
            if (!(fragment instanceof eg3)) {
                fragment = null;
            }
            eg3 eg3Var = (eg3) fragment;
            if (eg3Var != null) {
                eg3Var.onNewIntent(E(dm6Var));
                dd8Var = dd8.a;
            }
        }
        if (dd8Var == null) {
            return false;
        }
        return true;
    }

    @Override // o.dd3
    public void a(Context context, String str, Bundle bundle, LaunchFlag launchFlag) {
        cr3.f(context, "context");
        cr3.f(str, "url");
        cr3.f(launchFlag, "launchFlag");
        dm6 a2 = b.a(str, bundle);
        if (a2 != null) {
            a.A(context, a2, launchFlag);
        }
    }

    public final void k(Context context, dm6 dm6Var, LaunchFlag launchFlag) {
        Class b2 = dm6Var.b();
        if (r(context, dm6Var, LaunchFlag.SINGLE_TASK)) {
            a.o().registerActivityLifecycleCallbacks(new STNavigator$createActivityAndNavigateToFragment$1$1(b2, dm6Var, launchFlag));
        }
    }

    public final Fragment l(FragmentManager fragmentManager, Class cls) {
        Object obj;
        cr3.f(fragmentManager, "<this>");
        cr3.f(cls, "clazz");
        List<Fragment> fragments = fragmentManager.getFragments();
        cr3.e(fragments, "fragments");
        Iterator<T> it2 = fragments.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (cr3.a(((Fragment) obj).getClass(), cls)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (Fragment) obj;
    }

    public final HomePageFragment m(AppCompatActivity appCompatActivity) {
        Fragment findFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("fragment_home");
        if (findFragmentByTag == null) {
            return null;
        }
        if (!(findFragmentByTag instanceof HomePageFragment)) {
            findFragmentByTag = null;
        }
        return (HomePageFragment) findFragmentByTag;
    }

    public final Fragment n(AppCompatActivity appCompatActivity, Class cls) {
        FragmentManager childFragmentManager;
        Fragment l;
        FragmentManager childFragmentManager2;
        Fragment findFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("fragment_home");
        if (findFragmentByTag != null && (childFragmentManager = findFragmentByTag.getChildFragmentManager()) != null && (l = l(childFragmentManager, cls)) != null && (childFragmentManager2 = l.getChildFragmentManager()) != null) {
            return l(childFragmentManager2, NavHostFragment.class);
        }
        return null;
    }

    public final Application o() {
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        return B;
    }

    public final boolean p(Context context) {
        return context instanceof ExploreActivity;
    }

    public final boolean q(dm6 dm6Var, Context context) {
        if (p(context) && dm6Var.f() != null && (cr3.a(dm6Var.f(), SearchTabNavigationFragment.class) || cr3.a(dm6Var.f(), FilesTabNavigationFragment.class) || cr3.a(dm6Var.f(), SettingTabNavigationFragment.class))) {
            return true;
        }
        return false;
    }

    public final boolean r(Context context, dm6 dm6Var, LaunchFlag launchFlag) {
        e88 a2;
        Intent intent = new Intent();
        intent.setClass(context, dm6Var.b());
        int i = a.a[launchFlag.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        intent.addFlags(131072);
                    }
                } else {
                    intent.addFlags(32768);
                    intent.addFlags(268435456);
                }
            } else {
                intent.addFlags(67108864);
                intent.addFlags(268435456);
            }
        } else {
            intent.addFlags(536870912);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        Bundle c = dm6Var.c();
        if (c != null) {
            intent.putExtras(c);
        }
        try {
            context.startActivity(intent);
            if ((context instanceof AppCompatActivity) && (a2 = dm6Var.a()) != null) {
                ((AppCompatActivity) context).overridePendingTransition(a2.a(), a2.b());
            }
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("NavigatorException", e);
            return false;
        }
    }

    public final void s(final AppCompatActivity appCompatActivity, final dm6 dm6Var, final LaunchFlag launchFlag) {
        Lifecycle lifecycle;
        Lifecycle.State b2;
        if (p(appCompatActivity) && !appCompatActivity.getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED)) {
            r(appCompatActivity, dm6Var, LaunchFlag.SINGLE_TASK);
        }
        if (q(dm6Var, appCompatActivity)) {
            final Class f = dm6Var.f();
            cr3.c(f);
            Fragment n = n(appCompatActivity, f);
            if (n != null && (lifecycle = n.getLifecycle()) != null && (b2 = lifecycle.b()) != null) {
                if (b2.isAtLeast(Lifecycle.State.CREATED)) {
                    NavController a2 = fr2.a(n);
                    STNavigator sTNavigator = a;
                    sTNavigator.v(a2, dm6Var, launchFlag);
                    HomePageFragment m = sTNavigator.m(appCompatActivity);
                    if (m != null) {
                        sTNavigator.C(m, dm6Var.f());
                        return;
                    }
                    return;
                }
                return;
            }
            hc7 hc7Var = null;
            LiveData b3 = p44.b(((n92) new ViewModelLazy(ve6.b(n92.class), new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragment$lambda$7$lambda$6$$inlined$viewModels$default$2
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final mt8 invoke() {
                    return ComponentActivity.this.getViewModelStore();
                }
            }, new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragment$lambda$7$lambda$6$$inlined$viewModels$default$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final n.b invoke() {
                    return ComponentActivity.this.getDefaultViewModelProviderFactory();
                }
            }, new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragment$lambda$7$lambda$6$$inlined$viewModels$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final x71 invoke() {
                    x71 x71Var;
                    tu2 tu2Var = tu2.this;
                    return (tu2Var == null || (x71Var = (x71) tu2Var.invoke()) == null) ? appCompatActivity.getDefaultViewModelCreationExtras() : x71Var;
                }
            }).getValue()).t(SearchTabNavigationFragment.class), appCompatActivity, new rd5() { // from class: o.zp6
                @Override // o.rd5
                public final void onChanged(Object obj) {
                    STNavigator.t(AppCompatActivity.this, dm6Var, f, launchFlag, ((Boolean) obj).booleanValue());
                }
            });
            if (b3 instanceof hc7) {
                hc7Var = b3;
            }
            hc7 hc7Var2 = hc7Var;
            if (hc7Var2 != null) {
                Object f2 = hc7Var2.f();
                Boolean bool = Boolean.TRUE;
                if (cr3.a(f2, bool)) {
                    hc7Var2.m(bool);
                    return;
                }
                return;
            }
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        cr3.e(supportFragmentManager, "activity.supportFragmentManager");
        u(supportFragmentManager, dm6Var, launchFlag);
    }

    public final void u(FragmentManager fragmentManager, dm6 dm6Var, LaunchFlag launchFlag) {
        String name;
        String name2;
        Class e = dm6Var.e();
        if (e == null) {
            return;
        }
        Fragment fragment = (Fragment) e.newInstance();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        e88 d = dm6Var.d();
        if (d != null) {
            beginTransaction.setCustomAnimations(d.a(), d.b(), d.c(), d.d());
        }
        Bundle c = dm6Var.c();
        int i = 16908290;
        if (c != null) {
            i = c.getInt("fragment_host_id", 16908290);
        }
        Bundle c2 = dm6Var.c();
        if (c2 == null || (name = c2.getString("fragment_tag", e.getName())) == null) {
            name = e.getName();
        }
        beginTransaction.replace(i, fragment, name);
        Bundle c3 = dm6Var.c();
        if (c3 == null || (name2 = c3.getString("fragment_back_stack_name", e.getName())) == null) {
            name2 = e.getName();
        }
        beginTransaction.addToBackStack(name2);
        beginTransaction.commitAllowingStateLoss();
    }

    public final void v(final NavController navController, dm6 dm6Var, LaunchFlag launchFlag) {
        if (D(navController.y(), dm6Var, launchFlag)) {
            return;
        }
        Bundle c = dm6Var.c();
        if (c != null) {
            int i = c.getInt("fragment_id");
            int i2 = a.a[launchFlag.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    Object obj = null;
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                B(navController, i, dm6Var.c(), z(dm6Var));
                                return;
                            }
                            return;
                        }
                        B(navController, navController.C().D(), null, z15.a(new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$popOption$1
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((y15) obj2);
                                return dd8.a;
                            }

                            public final void invoke(@NotNull y15 y15Var) {
                                cr3.f(y15Var, "$this$navOptions");
                                y15Var.g(NavController.this.C().D(), new vu2() { // from class: com.snaptube.premium.navigator.STNavigator$navigateToFragmentByNav$popOption$1.1
                                    @Override // o.vu2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((s06) obj2);
                                        return dd8.a;
                                    }

                                    public final void invoke(@NotNull s06 s06Var) {
                                        cr3.f(s06Var, "$this$popUpTo");
                                        s06Var.c(true);
                                    }
                                });
                            }
                        }));
                        B(navController, i, dm6Var.c(), z(dm6Var));
                        return;
                    }
                    Iterator<E> it2 = navController.w().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((NavBackStackEntry) next).f().k() == i) {
                            obj = next;
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                    if (navBackStackEntry != null) {
                        navBackStackEntry.i().i("extras", dm6Var.c());
                        navController.R(i, false);
                        return;
                    }
                    B(navController, i, dm6Var.c(), x(i, dm6Var));
                    return;
                }
                B(navController, i, dm6Var.c(), y(dm6Var));
                return;
            }
            B(navController, i, dm6Var.c(), z(dm6Var));
            return;
        }
        ProductionEnv.throwExceptForDebugging("NavigatorException", new MissingFragmentIdException(dm6Var));
    }
}
