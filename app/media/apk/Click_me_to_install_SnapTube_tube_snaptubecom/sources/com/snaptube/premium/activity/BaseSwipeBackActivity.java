package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import o.b93;
import o.ba3;
import o.c93;
import o.e93;
import o.f93;
import o.g93;
import o.j3;
import o.j58;
import o.qr7;
import o.t42;
import o.xe5;
/* loaded from: classes3.dex */
public abstract class BaseSwipeBackActivity extends SwipeBackActivity implements xe5, g93, c93 {
    public RemoveDuplicateActivitiesHelper e;
    public e93 g;
    public final b c = new b(this);
    public final t42 d = new t42(this);
    public final List f = new ArrayList();

    /* loaded from: classes3.dex */
    public class a implements f93 {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // o.f93
        public void a() {
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void A0(qr7 qr7Var) {
        if (qr7Var != null) {
            this.c.g().a(qr7Var);
        }
    }

    public final void B0() {
        if (this instanceof ba3) {
            RxBus.d().i(new RxBus.d(1068, hashCode(), 0, getClass().getSimpleName(), null));
        }
    }

    public int C0() {
        return 0;
    }

    @Override // o.g93
    public boolean D(Runnable runnable) {
        if (this.g != null) {
            return this.g.a(new a(runnable));
        }
        return false;
    }

    public void D0() {
        this.d.e();
    }

    public void M(boolean z, Intent intent) {
        this.c.M(z, intent);
        j3.a(this, z, intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        this.c.d(context, forceUseNightMode());
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void finish() {
        for (Object obj : this.f) {
            j58.a(obj);
        }
        this.f.clear();
        super.finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        Object h = this.c.h(str);
        if (h == null) {
            return super.getSystemService(str);
        }
        return h;
    }

    @Override // o.g93
    public void h(e93 e93Var) {
        this.g = e93Var;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            e93 e93Var = this.g;
            if ((e93Var != null && e93Var.a(e93Var.b())) || this.c.n()) {
                return;
            }
            super.onBackPressed();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.c.o(configuration, forceUseNightMode());
        super.onConfigurationChanged(configuration);
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.c.p(bundle);
        if (forceUseNightMode()) {
            getDelegate().O(2);
        }
        super.onCreate(bundle);
        if (C0() != 0) {
            setContentView(C0());
        }
        if (this instanceof ba3) {
            this.e = new RemoveDuplicateActivitiesHelper((ba3) this);
            getLifecycle().a(this.e);
            B0();
        }
        D0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.c.q();
        this.d.d();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.c.s(intent);
        if (!isFinishing()) {
            B0();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.c.t(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.c.u();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
            this.c.v();
        } catch (Exception e) {
            String str = "onResume failed";
            if (getIntent() != null) {
                str = "onResume failed Intent: " + getIntent().toUri(1);
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(str, e));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.c.w();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.c.x();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.c.A(z);
    }

    @Override // o.c93
    public /* synthetic */ boolean v() {
        return b93.a(this);
    }
}
