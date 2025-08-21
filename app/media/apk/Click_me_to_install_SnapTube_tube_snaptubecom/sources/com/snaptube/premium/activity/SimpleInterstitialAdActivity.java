package com.snaptube.premium.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.base.BaseActivity;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import javax.inject.Inject;
import o.fb1;
import o.jk7;
import o.o1;
import o.p1;
import o.vf3;
import o.wd;
/* loaded from: classes3.dex */
public class SimpleInterstitialAdActivity extends BaseActivity {
    @Inject
    vf3 b;
    public o1.b c = new a();

    /* loaded from: classes3.dex */
    public class a implements o1.b {
        public a() {
        }

        @Override // o.o1.b
        public void a() {
            SimpleInterstitialAdActivity.this.finish();
        }

        @Override // o.kk7
        public void b(boolean z) {
            SimpleInterstitialAdActivity.this.b.c();
            SimpleInterstitialAdActivity.this.finish();
        }

        @Override // o.kk7
        public /* synthetic */ void c() {
            jk7.a(this);
        }

        @Override // o.o1.b
        public void i() {
        }

        @Override // o.o1.b
        public void j() {
        }

        @Override // o.o1.b
        public /* synthetic */ void k() {
            p1.a(this);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void X(SimpleInterstitialAdActivity simpleInterstitialAdActivity);
    }

    private void y0() {
        int i = Build.VERSION.SDK_INT;
        if (i == 26 || i == 27) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Class<?> cls2 = Integer.TYPE;
                if (1 == ((Integer) cls.getMethod("getInt", String.class, cls2).invoke(null, "ro.miui.notch", 0)).intValue()) {
                    Window.class.getMethod("addExtraFlags", cls2).invoke(getWindow(), 1792);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_simple_interstitial_ad);
        y0();
        ((b) fb1.a(getApplicationContext())).X(this);
        String stringExtra = getIntent().getStringExtra("PLACEMENT_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
        } else if (z0(stringExtra)) {
            this.b.a();
            RxBus.d().f(1066);
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.b.c();
        RxBus.d().f(1067);
    }

    public final boolean z0(String str) {
        try {
            com.snaptube.ads_log_v2.c.h().d(str);
            SplashAdView splashAdView = (SplashAdView) LayoutInflater.from(this).inflate(R.layout.ad_splash8, (ViewGroup) findViewById(R.id.ad_splash_container), true).findViewById(R.id.container);
            splashAdView.setCallback(this.c);
            int s = wd.s(str);
            if (s > 0) {
                splashAdView.setShowAdTimeout(s);
            } else {
                splashAdView.setShouldIgnoreShowAdTimeout(true);
            }
            if (wd.t(str)) {
                splashAdView.setCtaViewIds(null);
            } else {
                splashAdView.setCtaViewIds(new int[]{R.id.nativeAdCallToAction, R.id.nativeAdIcon});
            }
            splashAdView.E2(str, null);
            splashAdView.setVisibility(8);
            return true;
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            return false;
        }
    }
}
