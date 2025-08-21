package com.snaptube.premium.guide.launch;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.c.h;
import com.snaptube.ads.SplashScreenWrapper;
import com.snaptube.base.BaseActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.guide.launch.LaunchGuideActivity;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.util.DeviceUtil;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.util.Arrays;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ai;
import o.cr3;
import o.d6;
import o.dd8;
import o.ev8;
import o.ft8;
import o.i14;
import o.ib8;
import o.jk1;
import o.nf1;
import o.no5;
import o.pn2;
import o.tu2;
import o.us8;
import o.v45;
import o.zp7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J7\u0010\u001c\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0019\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0013J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0014¢\u0006\u0004\b,\u0010\u0004R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u001b\u0010C\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010/\u001a\u0004\bB\u0010'¨\u0006F"}, d2 = {"Lcom/snaptube/premium/guide/launch/LaunchGuideActivity;", "Lcom/snaptube/base/BaseActivity;", "", "<init>", "()V", "Lo/dd8;", "Z0", "c1", "", "position", "p1", "(I)V", "", "anim", "l1", "(IZ)V", "q1", "n1", "W0", "(Z)V", "L0", "Landroidx/viewpager2/widget/ViewPager2;", "item", "", IntentUtil.DURATION, "Landroid/animation/TimeInterpolator;", "interpolator", "pagePxWidth", "g1", "(Landroidx/viewpager2/widget/ViewPager2;IJLandroid/animation/TimeInterpolator;I)V", "f1", "N0", "j1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "d1", "fitsSystemWindowForRoot", "()Z", "onBackPressed", "hasFocus", "onWindowFocusChanged", OpsMetricTracker.FINISH, "onStop", "Lo/d6;", "b", "Lo/i14;", "P0", "()Lo/d6;", "binding", "Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", com.snaptube.player_guide.c.a, "T0", "()Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "viewModel", "Lcom/snaptube/premium/guide/launch/LaunchGuideFragment;", "d", "Lcom/snaptube/premium/guide/launch/LaunchGuideFragment;", "fragment", "e", "Z", "isFirstLaunchViewPager", f.c, "isAnim", "g", "Q0", "disableEnterAnim", h.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLaunchGuideActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchGuideActivity.kt\ncom/snaptube/premium/guide/launch/LaunchGuideActivity\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt\n+ 4 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 Boolean.kt\ncom/snaptube/ktx/BooleanKt\n*L\n1#1,347:1\n17#2:348\n41#3,2:349\n8#4:351\n262#5,2:352\n262#5,2:354\n262#5,2:356\n262#5,2:358\n262#5,2:360\n262#5,2:362\n10#6,4:364\n*S KotlinDebug\n*F\n+ 1 LaunchGuideActivity.kt\ncom/snaptube/premium/guide/launch/LaunchGuideActivity\n*L\n49#1:348\n50#1:349,2\n125#1:351\n282#1:352,2\n284#1:354,2\n285#1:356,2\n286#1:358,2\n287#1:360,2\n288#1:362,2\n306#1:364,4\n*E\n"})
/* loaded from: classes4.dex */
public final class LaunchGuideActivity extends BaseActivity {
    public static final a h = new a(null);
    public final i14 b;
    public final i14 c;
    public LaunchGuideFragment d;
    public boolean e;
    public boolean f;
    public final i14 g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends FragmentStateAdapter {
        public b() {
            super(LaunchGuideActivity.this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return 3;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment k(int i) {
            LaunchGuideFragment launchGuideFragment = new LaunchGuideFragment();
            LaunchGuideActivity launchGuideActivity = LaunchGuideActivity.this;
            Bundle bundle = new Bundle();
            bundle.putInt("index", i);
            launchGuideFragment.setArguments(bundle);
            if (i == 2) {
                launchGuideActivity.d = launchGuideFragment;
            }
            return launchGuideFragment;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends ViewPager2.i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            if (LaunchGuideActivity.this.e && i == 0) {
                LaunchGuideActivity.this.e = false;
                RxBus.d().f(1266);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements Animator.AnimatorListener {
        public final /* synthetic */ ViewPager2 b;

        public d(ViewPager2 viewPager2) {
            this.b = viewPager2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.b.b();
            LaunchGuideActivity.this.f = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            LaunchGuideActivity.this.f = true;
            this.b.a();
        }
    }

    public LaunchGuideActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideActivity$special$$inlined$viewBinding$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final d6 invoke() {
                Object invoke = d6.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, FragmentActivity.this.getLayoutInflater());
                if (invoke != null) {
                    return (d6) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.ActivityLaunchGuideBinding");
            }
        });
        this.c = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.snaptube.premium.guide.launch.LaunchGuideViewModel, o.gt8] */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.snaptube.premium.guide.launch.LaunchGuideViewModel, o.gt8] */
            @Override // o.tu2
            @NotNull
            public final LaunchGuideViewModel invoke() {
                ?? a2;
                n.b bVar = n.b.this;
                return (bVar == null || (a2 = new n(this, bVar).a(LaunchGuideViewModel.class)) == 0) ? new n(this).a(LaunchGuideViewModel.class) : a2;
            }
        });
        this.e = true;
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideActivity$disableEnterAnim$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(DeviceUtil.c(LaunchGuideActivity.this).getValue() < DeviceUtil.LEVEL.HIGH.getValue());
            }
        });
    }

    public static final void O0(LaunchGuideActivity launchGuideActivity) {
        cr3.f(launchGuideActivity, "this$0");
        launchGuideActivity.finish();
    }

    public static /* synthetic */ void X0(LaunchGuideActivity launchGuideActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        launchGuideActivity.W0(z);
    }

    private final void Z0() {
        String str;
        ev8.b(P0().c);
        TextView textView = P0().h;
        zp7 zp7Var = zp7.a;
        String string = getString(R.string.guide_next);
        if (ib8.g()) {
            str = "←";
        } else {
            str = "→";
        }
        String format = String.format("%s %s", Arrays.copyOf(new Object[]{string, str}, 2));
        cr3.e(format, "format(...)");
        textView.setText(format);
        if (ib8.g()) {
            P0().d.setScaleX(-1.0f);
        }
        P0().h.setOnClickListener(new View.OnClickListener() { // from class: o.b04
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaunchGuideActivity.a1(LaunchGuideActivity.this, view);
            }
        });
        if (v45.b(this)) {
            P0().h.setBackground(ContextCompat.getDrawable(this, R.drawable.selector_text_button_bg_white_opacity10));
        }
        c1();
        p1(0);
        l1(0, !Q0());
        q1(0, !Q0());
        n1(0, !Q0());
        X0(this, false, 1, null);
        L0();
        P0().b().post(new Runnable() { // from class: o.c04
            @Override // java.lang.Runnable
            public final void run() {
                LaunchGuideActivity.b1();
            }
        });
    }

    public static final void a1(LaunchGuideActivity launchGuideActivity, View view) {
        cr3.f(launchGuideActivity, "this$0");
        launchGuideActivity.d1();
    }

    public static final void b1() {
        SplashScreenWrapper.a.i(false, "LaunchGuideActivity inflater finish");
    }

    public static /* synthetic */ void h1(LaunchGuideActivity launchGuideActivity, ViewPager2 viewPager2, int i, long j, TimeInterpolator timeInterpolator, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            timeInterpolator = new AccelerateDecelerateInterpolator();
        }
        TimeInterpolator timeInterpolator2 = timeInterpolator;
        if ((i3 & 8) != 0) {
            i2 = viewPager2.getWidth();
        }
        launchGuideActivity.g1(viewPager2, i, j, timeInterpolator2, i2);
    }

    public static final void i1(Ref$IntRef ref$IntRef, ViewPager2 viewPager2, ValueAnimator valueAnimator) {
        cr3.f(ref$IntRef, "$previousValue");
        cr3.f(viewPager2, "$this_setCurrentItem");
        cr3.f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        float f = intValue - ref$IntRef.element;
        if (!ib8.g()) {
            f = -f;
        }
        viewPager2.d(f);
        ref$IntRef.element = intValue;
    }

    private final void j1() {
        if (ai.e() && !no5.k("android.permission.POST_NOTIFICATIONS") && !GlobalConfig.isNotificationPermissionAsked()) {
            PermissionHelper.a.i(this, new a.C0382a().g("android.permission.POST_NOTIFICATIONS").d(1).b(true).i("launch_guide").a(), null);
        }
    }

    public static /* synthetic */ void m1(LaunchGuideActivity launchGuideActivity, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        launchGuideActivity.l1(i, z);
    }

    public static /* synthetic */ void o1(LaunchGuideActivity launchGuideActivity, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        launchGuideActivity.n1(i, z);
    }

    public static /* synthetic */ void s1(LaunchGuideActivity launchGuideActivity, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        launchGuideActivity.q1(i, z);
    }

    public final void L0() {
        if (T0().X()) {
            P0().j.setPadding(0, 0, 0, 0);
            P0().j.setTextSize(1, 24.0f);
            P0().i.setTextSize(1, 32.0f);
            ImageView imageView = P0().d;
            cr3.e(imageView, "binding.ivBottomBlur");
            ft8.c(imageView, 0);
            ImageView imageView2 = P0().e;
            cr3.e(imageView2, "binding.ivBottomCover");
            ft8.c(imageView2, 0);
            Guideline guideline = (Guideline) findViewById(R.id._guideline);
            if (guideline != null) {
                guideline.setGuidelineEnd(pn2.a(520.0f));
            }
        } else if (T0().W()) {
            ImageView imageView3 = P0().d;
            cr3.e(imageView3, "binding.ivBottomBlur");
            ft8.c(imageView3, pn2.a(12.0f));
            ImageView imageView4 = P0().e;
            cr3.e(imageView4, "binding.ivBottomCover");
            ft8.c(imageView4, pn2.a(12.0f));
            Guideline guideline2 = (Guideline) findViewById(R.id._guideline);
            if (guideline2 != null) {
                guideline2.setGuidelineEnd(pn2.a(530.0f));
            }
        } else if (T0().V()) {
            P0().j.setTextSize(1, 34.0f);
            P0().i.setTextSize(1, 46.0f);
        }
    }

    public final void N0() {
        this.f = true;
        ev8.i(P0().c);
        LinearLayout linearLayout = P0().f;
        cr3.e(linearLayout, "binding.llIndicator");
        linearLayout.setVisibility(8);
        P0().c.setBackground(null);
        View view = P0().k;
        cr3.e(view, "binding.vBg");
        view.setVisibility(8);
        LinearLayout linearLayout2 = P0().g;
        cr3.e(linearLayout2, "binding.llTitle");
        linearLayout2.setVisibility(8);
        ImageView imageView = P0().e;
        cr3.e(imageView, "binding.ivBottomCover");
        imageView.setVisibility(8);
        ImageView imageView2 = P0().d;
        cr3.e(imageView2, "binding.ivBottomBlur");
        imageView2.setVisibility(8);
        TextView textView = P0().h;
        cr3.e(textView, "binding.tvActionBtn");
        textView.setVisibility(8);
        LaunchGuideFragment launchGuideFragment = this.d;
        if (launchGuideFragment != null) {
            launchGuideFragment.R2();
        }
        LaunchGuideFragment launchGuideFragment2 = this.d;
        if (launchGuideFragment2 != null) {
            launchGuideFragment2.V2();
        }
        P0().f.postDelayed(new Runnable() { // from class: o.d04
            @Override // java.lang.Runnable
            public final void run() {
                LaunchGuideActivity.O0(LaunchGuideActivity.this);
            }
        }, 1900L);
    }

    public final d6 P0() {
        return (d6) this.b.getValue();
    }

    public final boolean Q0() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public final LaunchGuideViewModel T0() {
        return (LaunchGuideViewModel) this.c.getValue();
    }

    public final void W0(boolean z) {
        if (z) {
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            LinearLayout linearLayout = P0().f;
            cr3.e(linearLayout, "binding.llIndicator");
            TextView textView = P0().h;
            cr3.e(textView, "binding.tvActionBtn");
            launchGuideAnimHelper.d(this, linearLayout, textView);
        }
    }

    public final void c1() {
        P0().l.setUserInputEnabled(false);
        P0().l.setAdapter(new b());
        P0().l.j(new c());
        P0().l.setOffscreenPageLimit(2);
        P0().m.setOnScrollNextListener(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideActivity$initViewPager$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m136invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m136invoke() {
                LaunchGuideActivity.this.d1();
            }
        });
        P0().m.setOnScrollPreviousListener(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideActivity$initViewPager$4
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m137invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m137invoke() {
                LaunchGuideActivity.this.f1();
            }
        });
        if (!Q0()) {
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            LaunchGuideViewPager2Container launchGuideViewPager2Container = P0().m;
            cr3.e(launchGuideViewPager2Container, "binding.viewPagerContainer");
            launchGuideAnimHelper.c(this, launchGuideViewPager2Container);
        }
    }

    public void d1() {
        if (this.f) {
            return;
        }
        int currentItem = P0().l.getCurrentItem();
        if (currentItem < 2) {
            int i = currentItem + 1;
            ViewPager2 viewPager2 = P0().l;
            cr3.e(viewPager2, "binding.viewPager");
            h1(this, viewPager2, i, 800L, null, 0, 12, null);
            p1(i);
            m1(this, i, false, 2, null);
            s1(this, i, false, 2, null);
            o1(this, i, false, 2, null);
            if (currentItem == 1) {
                P0().h.setText(getString(R.string.enjoy_now));
                return;
            }
            return;
        }
        N0();
    }

    public final void f1() {
        int currentItem;
        String str;
        if (!this.f && (currentItem = P0().l.getCurrentItem()) > 0) {
            TextView textView = P0().h;
            zp7 zp7Var = zp7.a;
            String string = getString(R.string.guide_next);
            if (ib8.g()) {
                str = "←";
            } else {
                str = "→";
            }
            String format = String.format("%s %s", Arrays.copyOf(new Object[]{string, str}, 2));
            cr3.e(format, "format(...)");
            textView.setText(format);
            int i = currentItem - 1;
            ViewPager2 viewPager2 = P0().l;
            cr3.e(viewPager2, "binding.viewPager");
            h1(this, viewPager2, i, 800L, null, 0, 12, null);
            p1(i);
            m1(this, i, false, 2, null);
            s1(this, i, false, 2, null);
            o1(this, i, false, 2, null);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        SplashScreenWrapper.a.i(false, "LaunchGuideActivity finish");
        super.finish();
        overridePendingTransition(0, R.anim.anim_fade_out_300);
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean fitsSystemWindowForRoot() {
        return false;
    }

    public final void g1(final ViewPager2 viewPager2, int i, long j, TimeInterpolator timeInterpolator, int i2) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i2 * (i - viewPager2.getCurrentItem()));
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.e04
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LaunchGuideActivity.i1(Ref$IntRef.this, viewPager2, valueAnimator);
            }
        });
        ofInt.addListener(new d(viewPager2));
        ofInt.setInterpolator(timeInterpolator);
        ofInt.setDuration(j);
        ofInt.start();
    }

    public final void l1(int i, boolean z) {
        int i2;
        d6 P0 = P0();
        if (i != 0) {
            if (i != 1) {
                i2 = R.drawable.shape_gradient_guide3_layer;
            } else {
                i2 = R.drawable.shape_gradient_guide2_layer;
            }
        } else {
            i2 = R.drawable.shape_gradient_guide1_layer;
        }
        if (z) {
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            View view = P0.k;
            cr3.e(view, "vBg");
            launchGuideAnimHelper.h(this, view, i2);
            return;
        }
        P0.k.setBackgroundResource(i2);
    }

    public final void n1(int i, boolean z) {
        Pair pair;
        d6 P0 = P0();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    pair = new Pair(Integer.valueOf((int) R.drawable.pic_guide1_bottom_cover), Integer.valueOf((int) R.drawable.pic_guide1_bottom_blur));
                } else {
                    pair = new Pair(Integer.valueOf((int) R.drawable.pic_guide3_bottom_cover), Integer.valueOf((int) R.drawable.pic_guide3_bottom_blur));
                }
            } else {
                pair = new Pair(Integer.valueOf((int) R.drawable.pic_guide2_bottom_cover), Integer.valueOf((int) R.drawable.pic_guide2_bottom_blur));
            }
        } else {
            pair = new Pair(Integer.valueOf((int) R.drawable.pic_guide1_bottom_cover), Integer.valueOf((int) R.drawable.pic_guide1_bottom_blur));
        }
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        if (z) {
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            ImageView imageView = P0.e;
            cr3.e(imageView, "ivBottomCover");
            ImageView imageView2 = P0.d;
            cr3.e(imageView2, "ivBottomBlur");
            launchGuideAnimHelper.i(this, imageView, imageView2, intValue, intValue2);
            return;
        }
        P0.e.setImageResource(intValue);
        P0.d.setImageResource(intValue2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(P0().b());
        Z0();
        j1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        SplashScreenWrapper.a.i(false, "LaunchGuideActivity onStop");
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            LaunchLogger launchLogger = PhoenixApplication.E;
            launchLogger.K("welcome_content_visible");
            launchLogger.j("welcome_content_visible");
            launchLogger.C("welcome_content_visible");
        }
    }

    public final void p1(int i) {
        int b2 = jk1.b(this, 1);
        for (int i2 = 0; i2 < 3; i2++) {
            LinearLayout linearLayout = P0().f;
            cr3.e(linearLayout, "binding.llIndicator");
            View a2 = us8.a(linearLayout, i2);
            if (!(a2 instanceof ImageView)) {
                a2 = null;
            }
            ImageView imageView = (ImageView) a2;
            if (imageView == null) {
                return;
            }
            if (i2 == i) {
                imageView.setImageResource(R.drawable.bg_circle_brand);
                imageView.setPadding(0, 0, 0, 0);
            } else {
                imageView.setImageResource(R.drawable.bg_circle_gray_soft);
                imageView.setPadding(b2, b2, b2, b2);
            }
        }
    }

    public final void q1(int i, boolean z) {
        d6 P0 = P0();
        int i2 = R.string.simple_and_fast;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    i2 = R.string.everything;
                }
            } else {
                i2 = R.string.all_formats;
            }
        }
        String string = getString(i2);
        cr3.e(string, "getString(when (position….simple_and_fast\n      })");
        if (z) {
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            TextView textView = P0.j;
            cr3.e(textView, "tvTitle");
            TextView textView2 = P0.i;
            cr3.e(textView2, "tvSubtitle");
            launchGuideAnimHelper.j(this, textView, textView2, string);
            return;
        }
        P0.j.setText(getString(R.string.download));
        P0.i.setText(string);
    }
}
