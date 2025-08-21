package com.snaptube.premium.activity;

import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.appcompat.app.ActionBar;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.crash.TransactionTooLargeFix;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.wandoujia.base.utils.RxBus;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.bi3;
import o.fb1;
import o.hd;
import o.i70;
import o.id0;
import o.io7;
import o.jd0;
import o.og8;
import o.q18;
import o.qr7;
import o.v45;
import o.vv7;
import o.wb9;
import o.y22;
import o.zc3;
/* loaded from: classes3.dex */
public class VideoWebViewActivity extends BaseSwipeBackActivity implements VideoWebViewFragment.z, VideoWebViewFragment.y, jd0 {
    public EditText h;
    public ImageView i;
    public View j;
    public ActionBar k;
    public Menu l;
    public VideoWebViewFragment m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f418o = true;
    public boolean p = true;
    public boolean q;
    @Inject
    zc3 r;
    public id0 s;
    public qr7 t;
    public wb9 u;

    /* loaded from: classes3.dex */
    public class a implements id0.a {
        public a() {
        }

        @Override // o.id0.a
        public void a(boolean z) {
            if (z) {
                VideoWebViewActivity videoWebViewActivity = VideoWebViewActivity.this;
                hd.f(videoWebViewActivity, videoWebViewActivity.L0(), VideoWebViewActivity.this.O0());
                return;
            }
            VideoWebViewActivity videoWebViewActivity2 = VideoWebViewActivity.this;
            videoWebViewActivity2.G0(videoWebViewActivity2.L0());
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Callable {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            com.snaptube.premium.sites.b.h(VideoWebViewActivity.this).x(this.a);
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RxBus.d().f(1246);
            NavigationManager.k0(view.getContext(), SearchConst$SearchType.VIDEO, VideoWebViewActivity.this.L0(), false);
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void c(VideoWebViewActivity videoWebViewActivity);
    }

    private wb9 H0() {
        if (this.u == null) {
            this.u = new wb9(this);
        }
        return this.u;
    }

    private void X0() {
        VideoWebViewFragment videoWebViewFragment = this.m;
        if (videoWebViewFragment != null) {
            videoWebViewFragment.T0();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity
    public int C0() {
        return R.layout.activity_webview;
    }

    public final void G0(String str) {
        this.t = rx.c.K(new b(str)).x0(q18.b).v0(new y22());
    }

    public String L0() {
        return this.m.m();
    }

    public int N0() {
        return 0;
    }

    public String O0() {
        return this.m.J3();
    }

    public boolean P0(Intent intent, boolean z) {
        this.q = intent.getBooleanExtra("is_back_2_home_page", false);
        if (!"android.intent.action.VIEW".equals(intent.getAction()) && !"snaptube.intent.action.OPEN_WEBVIEW".equals(intent.getAction())) {
            W0("", null);
            return true;
        }
        try {
            W0(intent.getDataString(), intent.getExtras());
        } catch (BadParcelableException e) {
            e.printStackTrace();
        }
        return true;
    }

    public final void Q0() {
        io7.q(getWindow(), getResources().getColor(R.color.bg), getResources().getColor(R.color.bg), !v45.b(this), !v45.b(this));
        id0 id0Var = new id0(this);
        this.s = id0Var;
        id0Var.u(new a());
    }

    public final boolean T0(String str) {
        if (!str.contains("m.facebook.com/watch/") && (!str.contains("m.facebook.com/") || !str.endsWith("tbua=1"))) {
            return false;
        }
        return true;
    }

    public void W0(String str, Bundle bundle) {
        ActionBar supportActionBar;
        if (bundle != null) {
            this.n = bundle.getBoolean("finish_on_back_pressed", false);
            this.f418o = bundle.getBoolean("show_actionbar", true);
            this.p = bundle.getBoolean("allow_swipeback", true);
        }
        if (!this.f418o && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.hide();
        }
        e(this.p);
        this.m = new VideoWebViewFragment();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("url", str);
        bundle.putInt("background_color", N0());
        if (!bundle.containsKey("show_address_bar")) {
            bundle.putBoolean("show_address_bar", false);
        }
        if (!bundle.containsKey("show_toolbar")) {
            bundle.putBoolean("show_toolbar", true);
        }
        this.m.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment, this.m).commit();
    }

    public final void Z0(View view) {
        this.h = (EditText) view.findViewById(R.id.address);
        this.i = (ImageView) view.findViewById(R.id.icon_search);
        this.j = view.findViewById(R.id.address_background);
        this.h.setOnClickListener(new c());
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment.z
    public void a(String str) {
        EditText editText = this.h;
        if (editText == null || editText.isFocused() || str == null) {
            return;
        }
        str = (str.startsWith(Config.n) || str.startsWith("https://www.snaptube.in")) ? "" : "";
        if (vv7.b0() && T0(str)) {
            RxBus.d().i(new RxBus.d(1240));
        }
        String g = og8.g(str);
        EditText editText2 = this.h;
        if (!TextUtils.isEmpty(g)) {
            str = g;
        }
        editText2.setText(str);
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment.y
    public void a0() {
        getSupportActionBar().hide();
    }

    public void a1(String str) {
        EditText editText = this.h;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment.y
    public void k0() {
        if (this.f418o) {
            getSupportActionBar().show();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() >= 1) {
            getSupportFragmentManager().popBackStack();
            return;
        }
        VideoWebViewFragment videoWebViewFragment = this.m;
        if (videoWebViewFragment != null && videoWebViewFragment.onBackPressed()) {
            return;
        }
        if (this.n) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((d) fb1.a(this)).c(this);
        setContentView(C0());
        if (!P0(getIntent(), false)) {
            finish();
        } else {
            Q0();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        this.l = menu;
        new bi3().m(this, this, menu);
        this.s.k(menu);
        ActionBar supportActionBar = getSupportActionBar();
        this.k = supportActionBar;
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
            this.k.setHomeAsUpIndicator(R.drawable.ic_menu_cancel_black);
            ActionBar.a aVar = new ActionBar.a(-1, -2, 8388627);
            View inflate = getLayoutInflater().inflate(R.layout.actionbar_address_bar, (ViewGroup) null);
            Z0(inflate);
            this.k.setCustomView(inflate, aVar);
            this.k.setDisplayShowCustomEnabled(true);
        }
        return true;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.q) {
            NavigationManager.g(this);
        }
        qr7 qr7Var = this.t;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        i70.a.i();
        id0 id0Var = this.s;
        if (id0Var != null) {
            id0Var.B();
            this.s = null;
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        P0(intent, true);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            if (!this.q) {
                finish();
                return true;
            }
            Intent intent = new Intent(this, Config.k);
            intent.setFlags(67108864);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        X0();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        TransactionTooLargeFix.b(bundle);
    }

    @Override // o.jd0
    public id0 r() {
        return this.s;
    }

    @Keep
    public void showYtbLoginDialog() {
        H0().c();
    }
}
