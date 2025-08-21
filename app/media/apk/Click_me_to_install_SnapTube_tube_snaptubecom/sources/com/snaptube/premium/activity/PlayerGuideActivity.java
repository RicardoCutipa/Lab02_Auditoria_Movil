package com.snaptube.premium.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.LpFirstLaunchCheck;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.PlayerGuideActivity;
import com.snaptube.util.ProductionEnv;
import java.util.EnumSet;
import o.bl5;
import o.bv8;
import o.m03;
/* loaded from: classes3.dex */
public class PlayerGuideActivity extends BaseSwipeBackActivity {
    public PlayerGuideAdPos h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l = false;
    public boolean m = false;
    public Handler n = new a(Looper.getMainLooper());

    /* renamed from: o  reason: collision with root package name */
    public boolean f415o = true;
    public BroadcastReceiver p = new e();

    /* loaded from: classes3.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 17) {
                LpFirstLaunchCheck.n();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                NavigationManager.n0(this.a.getContext(), m03.w(PlayerGuideActivity.this.h), PlayerGuideActivity.this.j);
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m03.b0().x(PlayerGuideActivity.this.h, null, null, true);
            if (!TextUtils.isEmpty(PlayerGuideActivity.this.j) && m03.d(PlayerGuideActivity.this.h)) {
                PlayerGuideActivity.this.n.postDelayed(new a(view), 500L);
            }
            if (m03.S(PlayerGuideActivity.this.h)) {
                PlayerGuideActivity.this.finish();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerGuideActivity.this.finish();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerGuideActivity playerGuideActivity = PlayerGuideActivity.this;
            playerGuideActivity.P0(playerGuideActivity.findViewById(R.id.cta));
        }
    }

    /* loaded from: classes3.dex */
    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PlayerGuideActivity.this.b1();
        }
    }

    private boolean W0(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        PlayerGuideAdPos i = m03.i(extras.getString("extra_ad_pos_name"));
        this.h = i;
        if (i == null) {
            ProductionEnv.throwExceptForDebugging(new Throwable("ad pos can't be empty"));
            return false;
        }
        this.i = extras.getBoolean("extra_track_exposure");
        this.j = extras.getString("extra_media_file_name");
        return true;
    }

    public final void P0(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f, 1.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 0.3f, 1.05f, 0.9f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 0.3f, 1.05f, 0.9f, 1.0f);
        animatorSet.setDuration(3000L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        animatorSet.start();
    }

    public PlayerGuideAdPos Q0(PlayerGuideAdPos playerGuideAdPos) {
        String str = "adpos_guide_page_" + m03.v(playerGuideAdPos);
        int u = m03.u(playerGuideAdPos);
        if (u > 0) {
            str = str + u;
        }
        PlayerGuideAdPos i = m03.i(str);
        if (i == null) {
            return new PlayerGuideAdPos(str, EnumSet.of(IPlayerGuide.MediaType.MEDIA_AUDIO, IPlayerGuide.MediaType.MEDIA_VIDEO));
        }
        return i;
    }

    public final int T0(PlayerGuideAdPos playerGuideAdPos) {
        if (m03.u(playerGuideAdPos) != 3) {
            return R.layout.activity_player_guide;
        }
        return R.layout.activity_player_guide3;
    }

    public final /* synthetic */ void X0() {
        if (getLifecycle().b() == Lifecycle.State.RESUMED) {
            m03.b0().p(this.h, null);
        }
    }

    public final void Z0() {
        if (m03.X(this.h)) {
            finish();
            return;
        }
        b1();
        if ((m03.g(this.h) & 4) != 0) {
            finish();
        }
    }

    public final void a1() {
        this.n.postDelayed(new Runnable() { // from class: o.bu5
            @Override // java.lang.Runnable
            public final void run() {
                PlayerGuideActivity.this.X0();
            }
        }, 500L);
    }

    public final void b1() {
        int i;
        Button button = (Button) findViewById(R.id.cta);
        if (button != null) {
            if (m03.W(m03.x(this.h))) {
                i = R.string.open_now;
            } else {
                i = R.string.install;
            }
            button.setText(i);
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (!W0(getIntent())) {
            finish();
            return;
        }
        if (m03.u(this.h) == 3) {
            setTheme(R.style.P4_Theme_NoActionBar);
        } else {
            setTheme(R.style.P4_Theme_CustomActionBar);
        }
        String h = m03.h(this.h);
        if (h != null) {
            setTitle(h);
        }
        View b2 = bv8.b(this, T0(this.h));
        if (m03.X(this.h)) {
            i = 0;
        } else {
            i = 8;
        }
        b2.findViewById(R.id.guide_tips_layout).setVisibility(i);
        if (!m03.b0().j(Q0(this.h), b2)) {
            finish();
        }
        setContentView(b2);
        findViewById(R.id.cta).setOnClickListener(new b());
        TextView textView = (TextView) findViewById(R.id.would_not);
        if (textView != null) {
            textView.setText(Html.fromHtml("<u>" + getResources().getString(R.string.would_not) + "</u>"));
            textView.setOnClickListener(new c());
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.n.removeCallbacksAndMessages(null);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.n.removeMessages(17);
        this.f415o = false;
        super.onPause();
        this.m = false;
        if (m03.Y(this.h) && this.k) {
            bl5.g(this, this.p);
            this.k = false;
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.h = m03.i(bundle.getString("extra_ad_pos_name"));
        this.i = bundle.getBoolean("extra_track_exposure");
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.m = true;
        this.n.postDelayed(new d(), 50L);
        if (m03.L(this.h)) {
            this.n.removeMessages(17);
            if (this.f415o) {
                this.n.sendEmptyMessageDelayed(17, 1000L);
            } else {
                this.n.sendEmptyMessage(17);
                this.f415o = true;
            }
        }
        if (m03.W(m03.x(this.h))) {
            Z0();
        }
        if (m03.Y(this.h)) {
            bl5.f(this, this.p);
            this.k = true;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("extra_ad_pos_name", this.h.getName());
        bundle.putBoolean("extra_track_exposure", this.i);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.i) {
            a1();
        }
    }
}
