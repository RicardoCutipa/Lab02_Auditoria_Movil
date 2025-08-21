package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import dagger.Lazy;
import java.util.List;
import o.a76;
import o.c93;
import o.cq3;
import o.do2;
import o.ef5;
import o.fb1;
import o.fb8;
import o.hw0;
import o.hx5;
import o.j6;
import o.jp1;
import o.oi7;
import o.pu2;
import o.q18;
import o.qr7;
import o.rz3;
import o.t57;
import o.ts;
import o.v45;
import o.vv7;
import o.w3;
import o.xe5;
import o.xz0;
/* loaded from: classes3.dex */
public class b implements xe5 {
    public static boolean i = false;
    public final AppCompatActivity a;
    public Lazy d;
    public xz0 e;
    public boolean b = false;
    public boolean c = true;
    public String f = "none";
    public hw0 g = null;
    public qr7 h = null;

    /* loaded from: classes3.dex */
    public class a implements a76 {
        public a() {
        }

        @Override // o.a76
        /* renamed from: a */
        public com.snaptube.premium.activity.a get() {
            long currentTimeMillis = System.currentTimeMillis();
            com.snaptube.premium.activity.a build = ((d.b) b.this.a.getApplicationContext()).b().k0().a(new j6(b.this.a)).build();
            if (ProductionEnv.isLoggable()) {
                long currentTimeMillis2 = System.currentTimeMillis();
                ProductionEnv.d("ActivityComponent", "duration: " + (currentTimeMillis2 - currentTimeMillis) + ", is UI thread:" + q18.b());
            }
            return build;
        }
    }

    public b(AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
    }

    private void i(Intent intent) {
        if (i && !this.a.isFinishing() && !Config.k.equals(this.a.getClass())) {
            NavigationManager.x();
        }
    }

    public static /* synthetic */ Boolean k(RxBus.d dVar) {
        return Boolean.valueOf(dVar.d instanceof PluginId);
    }

    public static boolean y(AppCompatActivity appCompatActivity) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        if (supportFragmentManager != null && !supportFragmentManager.isDestroyed()) {
            List<Fragment> fragments = appCompatActivity.getSupportFragmentManager().getFragments();
            for (int size = fragments.size() - 1; size >= 0; size--) {
                Fragment fragment = fragments.get(size);
                if (fragment != null && fragment.isVisible() && (fragment instanceof ef5) && ((ef5) fragment).onBackPressed()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void A(boolean z) {
        if (!this.b && z) {
            this.b = true;
            z();
        }
    }

    public final void B() {
        if (this.h != null) {
            return;
        }
        this.h = RxBus.d().c(1108).C(new pu2() { // from class: o.x00
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean k;
                k = com.snaptube.premium.activity.b.k((RxBus.d) obj);
                return k;
            }
        }).g(RxBus.f).s0(new w3() { // from class: o.y00
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.activity.b.this.l((RxBus.d) obj);
            }
        }, new oi7());
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        e();
    }

    public void d(Context context, boolean z) {
        boolean z2;
        this.f = "attachBaseContext";
        AppCompatActivity appCompatActivity = this.a;
        if (appCompatActivity instanceof c93) {
            z2 = ((c93) appCompatActivity).v();
        } else {
            z2 = true;
        }
        v45.d(context, this.a, rz3.b(rz3.a()), z, z2);
    }

    public final void e() {
        this.d = jp1.a(new a());
    }

    public Intent f() {
        Class cls = Config.k;
        if (cls == null || cls.equals(this.a.getClass())) {
            return null;
        }
        Intent intent = new Intent(this.a, Config.k);
        intent.putExtra("launch_from", "force_launch");
        intent.putExtra("launch_keyword", getClass().getSimpleName());
        return intent;
    }

    public xz0 g() {
        if (this.e == null) {
            this.e = new xz0();
        }
        return this.e;
    }

    public Object h(String str) {
        if (fb1.a.equals(str)) {
            Lazy lazy = this.d;
            if (lazy != null) {
                return lazy.get();
            }
            throw new IllegalStateException("activityComponentLazy is null!! activity state is " + this.f);
        }
        return null;
    }

    public boolean j() {
        return i;
    }

    public final /* synthetic */ void l(RxBus.d dVar) {
        PluginId pluginId;
        if (!vv7.U(this.a) || (pluginId = (PluginId) dVar.d) == null) {
            return;
        }
        if (this.g == null) {
            this.g = new hw0(pluginId);
        }
        hx5.a(this.a, this.g, null);
    }

    public void m() {
        i = true;
    }

    public boolean n() {
        Intent f;
        if (r()) {
            return true;
        }
        if (this.a.isTaskRoot() && (f = f()) != null) {
            NavigationManager.q1(this.a, f);
            this.a.finish();
            return true;
        }
        return false;
    }

    public void o(Configuration configuration, boolean z) {
        v45.h(this.a, configuration, rz3.b(rz3.a()), z);
    }

    public void p(Bundle bundle) {
        this.f = "onCreate";
        e();
        i(this.a.getIntent());
    }

    public void q() {
        this.f = "onDestroy";
        xz0 xz0Var = this.e;
        if (xz0Var != null) {
            xz0Var.b();
        }
        this.d = null;
        cq3.b(this.a, "trigger_on_destroy");
    }

    public final boolean r() {
        AppCompatActivity appCompatActivity;
        if (vv7.U(this.a) && (appCompatActivity = this.a) != null && y(appCompatActivity)) {
            return true;
        }
        return false;
    }

    public void s(Intent intent) {
        this.a.setIntent(intent);
        i(intent);
    }

    public boolean t(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        this.a.onBackPressed();
        return true;
    }

    public void u() {
        PhoenixApplication.c0(false);
        if (this.h != null) {
            g().c(this.h);
            this.h = null;
        }
        GlobalConfig.setAppMoveBackTimestamp(System.currentTimeMillis());
        if (t57.l()) {
            fb8.a();
        }
    }

    public void v() {
        do2.j().d(this.a);
        PhoenixApplication.c0(true);
        ReceiverMonitor.d().j(this.a);
        B();
        g().a(this.h);
        if (t57.l()) {
            fb8.b(300);
        }
        cq3.b(this.a, "trigger_on_resume");
    }

    public void w() {
        cq3.b(this.a, "trigger_on_start");
    }

    public void x() {
        do2.j().f(this.a);
    }

    public final void z() {
        ts.a();
    }
}
