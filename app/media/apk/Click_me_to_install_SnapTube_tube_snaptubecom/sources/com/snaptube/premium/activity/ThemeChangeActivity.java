package com.snaptube.premium.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.activity.ThemeChangeActivity;
import com.snaptube.ui.anim.ViewAnimator;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import kotlin.Metadata;
import o.cr3;
import o.ev8;
import o.ij;
import o.nf1;
import o.tu2;
import o.v45;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/activity/ThemeChangeActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "<init>", "()V", "", "useThemeColor", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", OpsMetricTracker.FINISH, "onDestroy", com.mbridge.msdk.c.h.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ThemeChangeActivity extends BaseSwipeBackActivity {
    public static final a h = new a(null);
    public static Bitmap i;
    public static Runnable j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static final void d(final FragmentActivity fragmentActivity, View view, final int i, final tu2 tu2Var) {
            View view2;
            cr3.f(view, "$it");
            cr3.f(tu2Var, "$changeFinish");
            a aVar = ThemeChangeActivity.h;
            Window window = fragmentActivity.getWindow();
            if (window != null) {
                view2 = window.getDecorView();
            } else {
                view2 = null;
            }
            ThemeChangeActivity.i = ev8.c(view2);
            fragmentActivity.startActivity(new Intent(fragmentActivity, ThemeChangeActivity.class));
            view.postDelayed(new Runnable() { // from class: o.r08
                @Override // java.lang.Runnable
                public final void run() {
                    ThemeChangeActivity.a.e(i, fragmentActivity, tu2Var);
                }
            }, 100L);
        }

        public static final void e(int i, FragmentActivity fragmentActivity, tu2 tu2Var) {
            cr3.f(tu2Var, "$changeFinish");
            if (i != 0) {
                v45.c(i);
            }
            fragmentActivity.getIntent().putExtra("from_theme_night_mode", true);
            fragmentActivity.recreate();
            tu2Var.invoke();
            ThemeChangeActivity.j = null;
        }

        public final void c(final FragmentActivity fragmentActivity, final int i, final tu2 tu2Var) {
            Window window;
            final View decorView;
            cr3.f(tu2Var, "changeFinish");
            if (fragmentActivity != null && (window = fragmentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.removeCallbacks(ThemeChangeActivity.j);
                ThemeChangeActivity.j = new Runnable() { // from class: o.q08
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThemeChangeActivity.a.d(FragmentActivity.this, decorView, i, tu2Var);
                    }
                };
                decorView.postDelayed(ThemeChangeActivity.j, 400L);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void N0(ThemeChangeActivity themeChangeActivity) {
        cr3.f(themeChangeActivity, "this$0");
        themeChangeActivity.finish();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public void finish() {
        super.finish();
        i = null;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        Window window = getWindow();
        View view2 = null;
        if (window != null) {
            view = window.getDecorView();
        } else {
            view = null;
        }
        if (view != null) {
            view.setBackground(new BitmapDrawable(getResources(), i));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            view2 = window2.getDecorView();
        }
        ViewAnimator.i(view2).f(1000L).b(0.0f).d(this).m(new ij() { // from class: o.p08
            @Override // o.ij
            public final void onStop() {
                ThemeChangeActivity.N0(ThemeChangeActivity.this);
            }
        }).r();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i = null;
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }
}
