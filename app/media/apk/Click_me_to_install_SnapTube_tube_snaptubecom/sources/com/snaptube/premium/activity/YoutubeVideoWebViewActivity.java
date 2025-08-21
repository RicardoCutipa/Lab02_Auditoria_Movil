package com.snaptube.premium.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.phoenix.menu.MyThingsMenuView;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az2;
import o.b4;
import o.cr3;
import o.hw7;
import o.i70;
import o.ik3;
import o.io7;
import o.mw7;
import o.tw7;
import o.uc3;
import o.v45;
import o.y41;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b'\u0010\u0018J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0014¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/snaptube/premium/activity/YoutubeVideoWebViewActivity;", "Lcom/snaptube/premium/activity/VideoWebViewActivity;", "Lo/mw7;", "Lo/uc3;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/content/Intent;", "intent", "isNewIntent", "P0", "(Landroid/content/Intent;Z)Z", "", "L0", "()Ljava/lang/String;", "onBackPressed", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "", "G", "()I", "Lo/hw7;", "d1", "()Lo/hw7;", SnapAdConstants.KEY_Y, "isIncognito", com.snaptube.player_guide.c.a, "(Z)V", "O0", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroy", "c1", "b1", "Lo/i70;", "v", "Lo/i70;", "tabController", "w", "Z", "incognito", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYoutubeVideoWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YoutubeVideoWebViewActivity.kt\ncom/snaptube/premium/activity/YoutubeVideoWebViewActivity\n+ 2 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,213:1\n8#2:214\n8#2:215\n*S KotlinDebug\n*F\n+ 1 YoutubeVideoWebViewActivity.kt\ncom/snaptube/premium/activity/YoutubeVideoWebViewActivity\n*L\n165#1:214\n195#1:215\n*E\n"})
/* loaded from: classes3.dex */
public final class YoutubeVideoWebViewActivity extends VideoWebViewActivity implements mw7, uc3 {
    public final i70 v = i70.a;
    public boolean w;

    @Override // o.mw7
    public int G() {
        return R.id.fragment;
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity
    public String L0() {
        String str;
        tw7 m = this.v.m();
        if (m != null) {
            str = m.m();
        } else {
            str = null;
        }
        if (TextUtils.equals("speeddial://tabs", str)) {
            return null;
        }
        return str;
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity
    public String O0() {
        tw7 m = this.v.m();
        if (m != null) {
            return m.e();
        }
        return null;
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity
    public boolean P0(Intent intent, boolean z) {
        cr3.f(intent, "intent");
        try {
            this.q = intent.getBooleanExtra("is_back_2_home_page", false);
            this.v.h(this);
            if (z) {
                if (intent.getBooleanExtra("new_web_tab", true)) {
                    intent.setAction("snaptube.intent.action.NEW_WEB_TAB");
                } else {
                    W0(L0(), intent.getExtras());
                }
            }
            this.v.x(intent.getDataString(), intent);
            return true;
        } catch (BadParcelableException e) {
            ProductionEnv.throwExceptForDebugging(e);
            this.v.b();
            return true;
        }
    }

    public final void b1() {
        MenuItem findItem;
        View actionView;
        ImageView imageView;
        MenuItem findItem2;
        View actionView2;
        ImageView ivIcon;
        MenuItem findItem3;
        View actionView3;
        TextView textView;
        Window window = getWindow();
        int color = getResources().getColor(R.color.black);
        cr3.e(window, "window");
        io7.r(window, color, 0, false, false, 10, null);
        findViewById(R.id.divider_line).setBackground(y41.c(this, R.color.browser_incognito_divider_bg));
        View findViewById = findViewById(R.id.action_context_bar);
        if (findViewById != null) {
            findViewById.setBackground(y41.c(this, R.color.black));
        }
        EditText editText = this.h;
        if (editText != null) {
            editText.setTextColor(y41.d(this, R.color.pure_white));
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            ik3.b(imageView2, R.drawable.ic_incognito, R.color.content_soft);
        }
        View view = this.j;
        if (view != null) {
            view.setBackgroundResource(R.drawable.edittext_rounded_background_incognito);
        }
        ActionBar actionBar = this.k;
        if (actionBar != null) {
            actionBar.setBackgroundDrawable(y41.c(this, R.color.black));
        }
        ActionBar actionBar2 = this.k;
        if (actionBar2 != null) {
            b4.a(actionBar2, this, R.drawable.ic_close, R.color.pure_white);
        }
        Menu menu = this.l;
        if (menu != null && (findItem3 = menu.findItem(R.id.menu_tabs)) != null && (actionView3 = findItem3.getActionView()) != null && (textView = (TextView) actionView3.findViewById(R.id.tabs_count)) != null) {
            textView.setBackgroundResource(R.drawable.bg_tab_corner_incognito);
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.pure_white));
        }
        Menu menu2 = this.l;
        if (menu2 != null && (findItem2 = menu2.findItem(R.id.menu_my_things)) != null && (actionView2 = findItem2.getActionView()) != null) {
            if (!(actionView2 instanceof MyThingsMenuView)) {
                actionView2 = null;
            }
            MyThingsMenuView myThingsMenuView = (MyThingsMenuView) actionView2;
            if (myThingsMenuView != null && (ivIcon = myThingsMenuView.getIvIcon()) != null) {
                ik3.b(ivIcon, R.drawable.ic_myfiles_white, R.color.pure_white);
            }
        }
        Menu menu3 = this.l;
        if (menu3 != null && (findItem = menu3.findItem(R.id.menu_more)) != null && (actionView = findItem.getActionView()) != null && (imageView = (ImageView) actionView.findViewById(R.id.iv_more)) != null) {
            ik3.b(imageView, R.drawable.ic_more_vertical, R.color.pure_white);
        }
    }

    @Override // o.mw7
    public void c(boolean z) {
        if (z != this.w) {
            this.w = z;
            if (z) {
                b1();
            } else {
                c1();
            }
        }
    }

    public final void c1() {
        MenuItem findItem;
        View actionView;
        ImageView imageView;
        MenuItem findItem2;
        View actionView2;
        ImageView ivIcon;
        MenuItem findItem3;
        View actionView3;
        TextView textView;
        Window window = getWindow();
        boolean z = !v45.b(this);
        int color = getResources().getColor(R.color.background_primary_color);
        cr3.e(window, "window");
        io7.r(window, color, 0, z, false, 10, null);
        findViewById(R.id.divider_line).setBackground(y41.c(this, R.color.divider_bg_color));
        View findViewById = findViewById(R.id.action_context_bar);
        if (findViewById != null) {
            findViewById.setBackground(y41.c(this, R.color.background_block_normal_color));
        }
        EditText editText = this.h;
        if (editText != null) {
            editText.setTextColor(y41.d(this, R.color.text_primary_color));
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            ik3.b(imageView2, R.drawable.ic_search, R.color.content_weak);
        }
        View view = this.j;
        if (view != null) {
            view.setBackgroundResource(R.drawable.edittext_rounded_background);
        }
        ActionBar actionBar = this.k;
        if (actionBar != null) {
            actionBar.setBackgroundDrawable(y41.c(this, R.color.background_block_normal_color));
        }
        ActionBar actionBar2 = this.k;
        if (actionBar2 != null) {
            b4.a(actionBar2, this, R.drawable.ic_close, R.color.content_main);
        }
        Menu menu = this.l;
        if (menu != null && (findItem3 = menu.findItem(R.id.menu_tabs)) != null && (actionView3 = findItem3.getActionView()) != null && (textView = (TextView) actionView3.findViewById(R.id.tabs_count)) != null) {
            textView.setBackgroundResource(R.drawable.bg_tab_corner);
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.text_primary_color));
        }
        Menu menu2 = this.l;
        if (menu2 != null && (findItem2 = menu2.findItem(R.id.menu_my_things)) != null && (actionView2 = findItem2.getActionView()) != null) {
            if (!(actionView2 instanceof MyThingsMenuView)) {
                actionView2 = null;
            }
            MyThingsMenuView myThingsMenuView = (MyThingsMenuView) actionView2;
            if (myThingsMenuView != null && (ivIcon = myThingsMenuView.getIvIcon()) != null) {
                ik3.b(ivIcon, R.drawable.ic_myfiles, R.color.content_main);
            }
        }
        Menu menu3 = this.l;
        if (menu3 != null && (findItem = menu3.findItem(R.id.menu_more)) != null && (actionView = findItem.getActionView()) != null && (imageView = (ImageView) actionView.findViewById(R.id.iv_more)) != null) {
            ik3.b(imageView, R.drawable.ic_more_vertical, R.color.content_main);
        }
    }

    public hw7 d1() {
        return this.v.m();
    }

    @Override // o.mw7
    public AppCompatActivity getActivity() {
        return this;
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (az2.b(getIntent().getStringExtra(IntentUtil.POS))) {
            finish();
            return;
        }
        if (this.v.m() != null) {
            tw7 m = this.v.m();
            cr3.c(m);
            if (m.onBackPressed()) {
                return;
            }
        }
        if (this.v.m() != null && y() > 0) {
            i70 i70Var = this.v;
            tw7 m2 = i70Var.m();
            cr3.c(m2);
            i70Var.D(m2);
            return;
        }
        super.onBackPressed();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        cr3.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        i70 i70Var = this.v;
        if (2 != configuration.orientation) {
            z = true;
        } else {
            z = false;
        }
        i70Var.G(z);
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.v.i();
        super.onCreate(bundle);
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        boolean onCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        if (this.w) {
            b1();
        }
        return onCreateOptionsMenu;
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.v.i();
        super.onDestroy();
    }

    @Override // com.snaptube.premium.activity.VideoWebViewActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tw7 m = this.v.m();
        if (m != null) {
            m.T0();
        }
    }

    @Override // o.mw7
    public int y() {
        hw7 d1 = d1();
        if (d1 == null) {
            return 0;
        }
        if (d1.D1()) {
            return this.v.w();
        }
        return this.v.A();
    }
}
