package com.snaptube.premium.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.lifecycle.Lifecycle;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VideoPlaybackActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import o.ba3;
import o.e08;
import o.f93;
import o.io7;
import o.j3;
import o.lp2;
import o.qr7;
import o.rz3;
import o.um6;
import o.w3;
import o.wb9;
import o.x6;
/* loaded from: classes3.dex */
public class VideoPlaybackActivity extends BaseMixedListActivity implements ba3 {
    public VideoPlaybackFragment m;
    public wb9 n;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f417o;
    public boolean p;
    public boolean q = false;
    public ImageView r;
    public LinearLayout s;

    /* loaded from: classes3.dex */
    public class a implements f93 {
        public a() {
        }

        @Override // o.f93
        public void a() {
            VideoPlaybackActivity.this.Q0();
        }
    }

    private void f1() {
        this.f417o = RxBus.d().c(1276).g(RxBus.f).s0(new w3() { // from class: o.cp8
            @Override // o.w3
            public final void call(Object obj) {
                VideoPlaybackActivity.this.X0((RxBus.d) obj);
            }
        }, new w3() { // from class: o.dp8
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
            }
        });
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        j3.a(this, z, intent);
    }

    public final void Q0() {
        if (isTaskRoot()) {
            NavigationManager.i(this);
        }
        finish();
    }

    public final VideoPlaybackFragment T0() {
        boolean booleanExtra = getIntent().getBooleanExtra("is_enter_pip_immediately", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("is_caption_on", false);
        String stringExtra = getIntent().getStringExtra("key_history_id");
        this.p = booleanExtra;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_enter_pip_immediately", booleanExtra);
        bundle.putBoolean("is_caption_on", booleanExtra2);
        bundle.putString("key_history_id", stringExtra);
        return VideoPlaybackFragment.b4(getIntent(), bundle);
    }

    public final wb9 W0() {
        if (this.n == null) {
            this.n = new wb9(this);
        }
        return this.n;
    }

    public final /* synthetic */ void X0(RxBus.d dVar) {
        boolean isInPictureInPictureMode;
        if (!this.p && WindowPlayUtils.h()) {
            isInPictureInPictureMode = isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                Object obj = dVar.d;
                if (obj != null && obj.equals(17)) {
                    b1();
                }
                finish();
                return;
            }
        }
        this.p = false;
    }

    public final void a1() {
        VideoPlaybackFragment videoPlaybackFragment;
        if (getIntent() != null && (videoPlaybackFragment = this.m) != null) {
            String stringExtra = videoPlaybackFragment.getIntent().getStringExtra(IntentUtil.COVER_URL);
            if (e08.w(stringExtra)) {
                return;
            }
            com.bumptech.glide.a.y(this).y(stringExtra).H0(this.r);
        }
    }

    public final void b1() {
        Uri data;
        VideoPlaybackFragment videoPlaybackFragment = this.m;
        if (videoPlaybackFragment != null && (data = videoPlaybackFragment.getIntent().getData()) != null) {
            d1();
            boolean booleanExtra = getIntent().getBooleanExtra("is_caption_on", false);
            String stringExtra = getIntent().getStringExtra("key_history_id");
            String stringExtra2 = this.m.getIntent().getStringExtra(IntentUtil.COVER_URL);
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_caption_on", booleanExtra);
            bundle.putString("key_history_id", stringExtra);
            bundle.putString(IntentUtil.COVER_URL, stringExtra2);
            bundle.putBoolean("key_from_pip", true);
            Activity b = x6.b(ExploreActivity.class);
            boolean f = lp2.f.a(PhoenixApplication.y()).f();
            if (b == null || !f) {
                b = this;
            }
            NavigationManager.a0(b, data.getQueryParameter("url"), bundle);
        }
    }

    public final void c1() {
        try {
            new WebView(this).destroy();
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", th);
        }
        rz3.g(this);
    }

    public final void d1() {
        VideoPlaybackController k;
        Bitmap F0;
        VideoPlaybackFragment videoPlaybackFragment = this.m;
        if (videoPlaybackFragment == null || (k = videoPlaybackFragment.k()) == null || (F0 = k.F0()) == null) {
            return;
        }
        this.r.setImageBitmap(F0);
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean fitsSystemWindowForRoot() {
        return false;
    }

    @Override // o.ba3
    public void o(RxBus.d dVar) {
        VideoPlaybackController k = this.m.k();
        if (k != null) {
            k.t2(true);
        }
        finish();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!b.y(this)) {
            if (this.g != null) {
                if (this.g.a(new a())) {
                    return;
                }
            }
            Q0();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean isInPictureInPictureMode;
        super.onConfigurationChanged(configuration);
        if (WindowPlayUtils.h()) {
            isInPictureInPictureMode = isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                this.s.setVisibility(8);
                return;
            }
        }
        c1();
    }

    @Override // com.snaptube.premium.activity.BaseMixedListActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_fragment_container);
        this.r = (ImageView) findViewById(R.id.iv_cover);
        this.s = (LinearLayout) findViewById(R.id.ll_image_container);
        io7.l(findViewById(R.id.view_fake_status_bar), 24);
        if (WindowPlayUtils.h()) {
            y0().setEnableGesture(false);
            c1();
            f1();
        }
        if (bundle == null) {
            this.m = T0();
            getSupportFragmentManager().beginTransaction().add(R.id.root_container, this.m, "playback_fragment").commitNow();
        } else {
            this.m = (VideoPlaybackFragment) getSupportFragmentManager().findFragmentByTag("playback_fragment");
        }
        a1();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        um6.a(this.f417o);
        super.onDestroy();
    }

    @Override // com.snaptube.premium.activity.BaseMixedListActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.m.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        int i;
        super.onPictureInPictureModeChanged(z, configuration);
        LinearLayout linearLayout = this.s;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        linearLayout.setVisibility(i);
        if (!z && getLifecycle().b() == Lifecycle.State.STARTED) {
            this.q = true;
        }
        this.m.e4(z, configuration);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.q) {
            b1();
            this.q = false;
            finish();
        }
    }

    @Keep
    public void showYtbLoginDialog() {
        W0().c();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, o.c93
    public boolean v() {
        return !WindowPlayUtils.h();
    }
}
