package com.snaptube.premium.navigator;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1;
import o.cr3;
import o.dm6;
import o.fr2;
import o.g22;
import o.j24;
import o.mt8;
import o.n92;
import o.p44;
import o.rd5;
import o.tu2;
import o.ve6;
import o.x71;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class STNavigator$createActivityAndNavigateToFragment$1$1 extends g22 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ dm6 b;
    public final /* synthetic */ LaunchFlag c;

    public STNavigator$createActivityAndNavigateToFragment$1$1(Class cls, dm6 dm6Var, LaunchFlag launchFlag) {
        this.a = cls;
        this.b = dm6Var;
        this.c = launchFlag;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        r1 = (r3 = com.snaptube.premium.navigator.STNavigator.a).m((androidx.appcompat.app.AppCompatActivity) r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(android.app.Activity r1, java.lang.Class r2, boolean r3) {
        /*
            java.lang.String r0 = "$activity"
            o.cr3.f(r1, r0)
            java.lang.String r0 = "$hostFragment"
            o.cr3.f(r2, r0)
            if (r3 == 0) goto L19
            com.snaptube.premium.navigator.STNavigator r3 = com.snaptube.premium.navigator.STNavigator.a
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            com.snaptube.premium.fragment.HomePageFragment r1 = com.snaptube.premium.navigator.STNavigator.c(r3, r1)
            if (r1 == 0) goto L19
            com.snaptube.premium.navigator.STNavigator.j(r3, r1, r2)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1.c(android.app.Activity, java.lang.Class, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
        r1 = (r5 = com.snaptube.premium.navigator.STNavigator.a).n((androidx.appcompat.app.AppCompatActivity) r1, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(android.app.Activity r1, java.lang.Class r2, o.dm6 r3, com.snaptube.premium.navigator.LaunchFlag r4, boolean r5) {
        /*
            java.lang.String r0 = "$activity"
            o.cr3.f(r1, r0)
            java.lang.String r0 = "$hostFragment"
            o.cr3.f(r2, r0)
            java.lang.String r0 = "$route"
            o.cr3.f(r3, r0)
            java.lang.String r0 = "$flag"
            o.cr3.f(r4, r0)
            if (r5 == 0) goto L27
            com.snaptube.premium.navigator.STNavigator r5 = com.snaptube.premium.navigator.STNavigator.a
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            androidx.fragment.app.Fragment r1 = com.snaptube.premium.navigator.STNavigator.d(r5, r1, r2)
            if (r1 == 0) goto L27
            androidx.navigation.NavController r1 = o.fr2.a(r1)
            com.snaptube.premium.navigator.STNavigator.h(r5, r1, r3, r4)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1.d(android.app.Activity, java.lang.Class, o.dm6, com.snaptube.premium.navigator.LaunchFlag, boolean):void");
    }

    @Override // o.g22, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        Application o2;
        boolean q;
        HomePageFragment m;
        cr3.f(activity, "activity");
        if (cr3.a(activity.getClass(), this.a) && (activity instanceof AppCompatActivity)) {
            STNavigator sTNavigator = STNavigator.a;
            o2 = sTNavigator.o();
            o2.unregisterActivityLifecycleCallbacks(this);
            q = sTNavigator.q(this.b, activity);
            if (q) {
                final Class f = this.b.f();
                cr3.c(f);
                final ComponentActivity componentActivity = (ComponentActivity) activity;
                n92 n92Var = (n92) new ViewModelLazy(ve6.b(n92.class), new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1$onActivityCreated$$inlined$viewModels$default$2
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final mt8 invoke() {
                        return ComponentActivity.this.getViewModelStore();
                    }
                }, new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1$onActivityCreated$$inlined$viewModels$default$1
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final n.b invoke() {
                        return ComponentActivity.this.getDefaultViewModelProviderFactory();
                    }
                }, new tu2() { // from class: com.snaptube.premium.navigator.STNavigator$createActivityAndNavigateToFragment$1$1$onActivityCreated$$inlined$viewModels$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final x71 invoke() {
                        x71 x71Var;
                        tu2 tu2Var = tu2.this;
                        return (tu2Var == null || (x71Var = (x71) tu2Var.invoke()) == null) ? componentActivity.getDefaultViewModelCreationExtras() : x71Var;
                    }
                }).getValue();
                if (cr3.a(n92Var.s().f(), Boolean.TRUE)) {
                    m = sTNavigator.m((AppCompatActivity) activity);
                    if (m != null) {
                        sTNavigator.C(m, f);
                    }
                } else {
                    p44.b(n92Var.s(), (j24) activity, new rd5() { // from class: o.aq6
                        @Override // o.rd5
                        public final void onChanged(Object obj) {
                            STNavigator$createActivityAndNavigateToFragment$1$1.c(activity, f, ((Boolean) obj).booleanValue());
                        }
                    });
                }
                final dm6 dm6Var = this.b;
                final LaunchFlag launchFlag = this.c;
                p44.b(n92Var.t(this.b.f()), (j24) activity, new rd5() { // from class: o.bq6
                    @Override // o.rd5
                    public final void onChanged(Object obj) {
                        STNavigator$createActivityAndNavigateToFragment$1$1.d(activity, f, dm6Var, launchFlag, ((Boolean) obj).booleanValue());
                    }
                });
                return;
            }
            FragmentManager supportFragmentManager = ((AppCompatActivity) activity).getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            sTNavigator.u(supportFragmentManager, this.b, this.c);
        }
    }

    @Override // o.g22, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Application o2;
        boolean q;
        Fragment n;
        HomePageFragment m;
        cr3.f(activity, "activity");
        if (cr3.a(activity.getClass(), this.a) && (activity instanceof AppCompatActivity)) {
            STNavigator sTNavigator = STNavigator.a;
            o2 = sTNavigator.o();
            o2.unregisterActivityLifecycleCallbacks(this);
            q = sTNavigator.q(this.b, activity);
            if (q) {
                Class f = this.b.f();
                cr3.c(f);
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                n = sTNavigator.n(appCompatActivity, f);
                if (n != null) {
                    sTNavigator.v(fr2.a(n), this.b, this.c);
                }
                m = sTNavigator.m(appCompatActivity);
                if (m != null) {
                    sTNavigator.C(m, f);
                    return;
                }
                return;
            }
            FragmentManager supportFragmentManager = ((AppCompatActivity) activity).getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            sTNavigator.u(supportFragmentManager, this.b, this.c);
        }
    }
}
