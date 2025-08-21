package com.dayuwuxian.clean.ui.battery;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$integer;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel;
import com.dayuwuxian.clean.ui.battery.BatteryLoadingFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.br3;
import o.cr3;
import o.dd8;
import o.e08;
import o.f90;
import o.ir0;
import o.l61;
import o.nf1;
import o.pc4;
import o.qr7;
import o.qs0;
import o.rs0;
import o.sd4;
import o.sp0;
import o.u80;
import o.vu2;
import o.w3;
import o.wa7;
import o.wp0;
import o.xp0;
import o.yc4;
import o.yh;
import o.zd4;
import o.zp7;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\u0003J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010*H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0014¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\u0003J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u0013J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020*H\u0014¢\u0006\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010PR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001e\u0010e\u001a\n\u0012\u0004\u0012\u00020b\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001e\u0010i\u001a\n\u0012\u0004\u0012\u00020b\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010FR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010t\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010nR\u0018\u0010{\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0018\u0010}\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010nR\u0018\u0010\u007f\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010nR\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010nR\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010nR\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010n¨\u0006\u0090\u0001"}, d2 = {"Lcom/dayuwuxian/clean/ui/battery/BatteryLoadingFragment;", "Lcom/dayuwuxian/clean/ui/battery/BaseBatteryFragment;", "<init>", "()V", "Lo/dd8;", "g4", "c4", "f4", "V3", "T3", "h4", "Landroid/animation/ValueAnimator;", "animator", "Q3", "(Landroid/animation/ValueAnimator;)V", "R3", "Lo/u80;", "batteryInfo", "i4", "(Lo/u80;)V", "j4", "", "Lcom/dayuwuxian/clean/bean/BatteryAppBean;", "needCleanList", "e4", "(Ljava/util/List;)V", "", "from", "d4", "(Ljava/lang/String;)V", "", "Q2", "()I", "Y2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/snaptube/ads/base/AdsPos;", "adsPos", "r3", "(Lcom/snaptube/ads/base/AdsPos;)V", "Landroidx/core/view/WindowInsetsCompat;", "insets", "K2", "(Landroidx/core/view/WindowInsetsCompat;)V", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "W2", "()Lcom/snaptube/player_guide/PlayerGuideAdPos;", "N2", "onDestroyView", "w3", "", "onBackPressed", "()Z", "onDestroy", "R2", "()Lcom/snaptube/ads/base/AdsPos;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "q", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayoutListener", CampaignEx.JSON_KEY_AD_R, "Ljava/util/List;", "Lo/qr7;", "s", "Lo/qr7;", "subscription", "t", "Z", "flag", "u", "isLoading", "v", "Ljava/lang/String;", "w", "Landroid/animation/ValueAnimator;", "enterAnimator", SnapAdConstants.KEY_X, "endAnimator", SnapAdConstants.KEY_Y, "resultEnterAnimator", "Lcom/dayuwuxian/clean/cleanconnect/CleanResultConnectViewModel;", "z", "Lcom/dayuwuxian/clean/cleanconnect/CleanResultConnectViewModel;", "cleanResultConnectViewModel", "Lo/rs0;", "A", "Lo/rs0;", "cleanerConnectAnimation", "B", "I", "bottomMargin", "Lo/zd4;", "Lo/pc4;", "C", "Lo/zd4;", "enterLottieTask", "Lo/sd4;", "D", "Lo/sd4;", "enterLottieSuccessListener", "E", "cardSubscription", "Landroid/widget/TextView;", "F", "Landroid/widget/TextView;", "mTvRemainTimeTop", "G", "tvBatteryVoltage", "H", "Landroid/view/View;", "clGridResult", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "ivTempIcon", "J", "tvTempFinishDesc", "K", "tvFragmentBatteryLoadingDesc", "L", "tvTempDesc", "M", "tvFreezeFinish", "Landroid/view/ViewStub;", "N", "Landroid/view/ViewStub;", "stubCleanerList", "Lcom/airbnb/lottie/LottieAnimationView;", "O", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieFragmentBatteryLoadingAnimation", "P", "tvRemainTime", "Q", "tvBatteryPower", "R", "tvBatteryTemperature", "S", "a", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBatteryLoadingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryLoadingFragment.kt\ncom/dayuwuxian/clean/ui/battery/BatteryLoadingFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,518:1\n262#2,2:519\n*S KotlinDebug\n*F\n+ 1 BatteryLoadingFragment.kt\ncom/dayuwuxian/clean/ui/battery/BatteryLoadingFragment\n*L\n413#1:519,2\n*E\n"})
/* loaded from: classes2.dex */
public final class BatteryLoadingFragment extends BaseBatteryFragment {
    public static final a S = new a(null);
    public rs0 A;
    public int B;
    public zd4 C;
    public sd4 D;
    public qr7 E;
    public TextView F;
    public TextView G;
    public View H;
    public ImageView I;
    public TextView J;
    public TextView K;
    public TextView L;
    public TextView M;
    public ViewStub N;
    public LottieAnimationView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public ViewTreeObserver.OnGlobalLayoutListener q;
    public List r;
    public qr7 s;
    public boolean t;
    public boolean u = true;
    public String v;
    public ValueAnimator w;
    public ValueAnimator x;
    public ValueAnimator y;
    public CleanResultConnectViewModel z;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final Fragment a(List list, String str) {
            BatteryLoadingFragment batteryLoadingFragment = new BatteryLoadingFragment();
            batteryLoadingFragment.e4(list);
            batteryLoadingFragment.d4(str);
            return batteryLoadingFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            float f;
            ViewTreeObserver viewTreeObserver;
            l61.a("BatteryLoadingFragment", "onGlobalLayout");
            if (BatteryLoadingFragment.this.G == null) {
                ProductionEnv.logException("TmpDebugException", new NullPointerException("tv_battery_voltage is null"));
            }
            if (!FragmentKt.d(BatteryLoadingFragment.this)) {
                return;
            }
            l61.a("BatteryLoadingFragment", "onViewCreated onGlobalLayout removeOnGlobalLayoutListener");
            TextView textView = BatteryLoadingFragment.this.G;
            if (textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            View view = BatteryLoadingFragment.this.H;
            if (view != null) {
                View view2 = BatteryLoadingFragment.this.H;
                if (view2 != null) {
                    f = view2.getHeight();
                } else {
                    f = 0.0f;
                }
                view.setTranslationY(f);
            }
            ImageView imageView = BatteryLoadingFragment.this.I;
            if (imageView != null) {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.0f);
                imageView.setScaleX(0.0f);
            }
            TextView textView2 = BatteryLoadingFragment.this.J;
            if (textView2 != null) {
                textView2.setAlpha(0.0f);
                textView2.setScaleX(0.0f);
                textView2.setScaleY(0.0f);
            }
            TextView textView3 = BatteryLoadingFragment.this.F;
            if (textView3 != null) {
                textView3.setAlpha(0.0f);
                textView3.setScaleX(0.0f);
                textView3.setScaleY(0.0f);
            }
            BatteryLoadingFragment.this.q = null;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements sp0 {
        public c() {
        }

        @Override // o.sp0
        public void a(boolean z) {
            if (!z) {
                BatteryLoadingFragment.this.g4();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends wa7 {
        public d() {
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup;
            cr3.f(animator, "animation");
            CleanResultConnectViewModel cleanResultConnectViewModel = BatteryLoadingFragment.this.z;
            if (cleanResultConnectViewModel != null) {
                viewGroup = cleanResultConnectViewModel.p0();
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
    }

    public static final void S3(BatteryLoadingFragment batteryLoadingFragment, ValueAnimator valueAnimator) {
        TextView textView;
        rs0 rs0Var;
        ViewGroup viewGroup;
        cr3.f(batteryLoadingFragment, "this$0");
        cr3.f(valueAnimator, "animation1");
        ImageView imageView = batteryLoadingFragment.I;
        if (imageView != null) {
            imageView.setAlpha(valueAnimator.getAnimatedFraction());
            imageView.setScaleX(valueAnimator.getAnimatedFraction());
            imageView.setScaleY(valueAnimator.getAnimatedFraction());
        }
        TextView textView2 = batteryLoadingFragment.J;
        if (textView2 != null) {
            textView2.setAlpha(valueAnimator.getAnimatedFraction());
            textView2.setScaleX(valueAnimator.getAnimatedFraction());
            textView2.setScaleY(valueAnimator.getAnimatedFraction());
        }
        TextView textView3 = batteryLoadingFragment.F;
        if (textView3 != null) {
            textView3.setAlpha(valueAnimator.getAnimatedFraction());
            textView3.setScaleX(valueAnimator.getAnimatedFraction());
            textView3.setScaleY(valueAnimator.getAnimatedFraction());
        }
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            batteryLoadingFragment.c4();
            CleanResultConnectViewModel cleanResultConnectViewModel = batteryLoadingFragment.z;
            if (cleanResultConnectViewModel != null && cleanResultConnectViewModel.x0() && (textView = batteryLoadingFragment.F) != null && (rs0Var = batteryLoadingFragment.A) != null) {
                int bottom = textView.getBottom();
                CleanResultConnectViewModel cleanResultConnectViewModel2 = batteryLoadingFragment.z;
                if (cleanResultConnectViewModel2 != null) {
                    viewGroup = cleanResultConnectViewModel2.p0();
                } else {
                    viewGroup = null;
                }
                rs0Var.h(bottom, viewGroup, textView.getResources().getInteger(R$integer.cleaner_upgrade_anim_enter_delay));
            }
        }
    }

    private final void T3() {
        rx.c W = RxBus.d().c(1181, 1184).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.battery.BatteryLoadingFragment$initEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                String str;
                FragmentActivity activity;
                if (dVar.a == 1181) {
                    BatteryLoadingFragment.this.h4();
                    return;
                }
                str = BatteryLoadingFragment.this.v;
                if (TextUtils.equals(str, "clean_phone_boost_result_page") && dVar.a == 1184 && (activity = BatteryLoadingFragment.this.getActivity()) != null) {
                    activity.finish();
                }
            }
        };
        this.E = W.s0(new w3() { // from class: o.e90
            @Override // o.w3
            public final void call(Object obj) {
                BatteryLoadingFragment.U3(vu2.this, obj);
            }
        }, new f90());
    }

    public static final void U3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final Fragment W3(List list, String str) {
        return S.a(list, str);
    }

    public static final void X3(BatteryLoadingFragment batteryLoadingFragment, View view) {
        cr3.f(batteryLoadingFragment, "this$0");
        batteryLoadingFragment.onBackPressed();
    }

    public static final void Y3(final BatteryLoadingFragment batteryLoadingFragment, LottieAnimationView lottieAnimationView, pc4 pc4Var) {
        cr3.f(batteryLoadingFragment, "this$0");
        if (FragmentKt.d(batteryLoadingFragment) && lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setComposition(pc4Var);
            lottieAnimationView.x();
            List list = batteryLoadingFragment.r;
            cr3.c(list);
            ValueAnimator ofInt = ValueAnimator.ofInt(1, list.size());
            batteryLoadingFragment.w = ofInt;
            cr3.c(ofInt);
            ofInt.setDuration(pc4Var.d());
            ValueAnimator valueAnimator = batteryLoadingFragment.w;
            cr3.c(valueAnimator);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.d90
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    BatteryLoadingFragment.Z3(BatteryLoadingFragment.this, valueAnimator2);
                }
            });
            ValueAnimator valueAnimator2 = batteryLoadingFragment.w;
            cr3.c(valueAnimator2);
            valueAnimator2.start();
        }
    }

    public static final void Z3(final BatteryLoadingFragment batteryLoadingFragment, ValueAnimator valueAnimator) {
        TextView textView;
        float f;
        String str;
        int i;
        int i2;
        cr3.f(batteryLoadingFragment, "this$0");
        cr3.f(valueAnimator, "animation");
        if (!FragmentKt.d(batteryLoadingFragment)) {
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) animatedValue).intValue() == 1 && !batteryLoadingFragment.t) {
            TextView textView2 = batteryLoadingFragment.K;
            if (textView2 != null) {
                zp7 zp7Var = zp7.a;
                String L = AppUtil.L(R$string.freezing_desc);
                cr3.e(L, "getString(com.wandoujia.…e.R.string.freezing_desc)");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                List list = batteryLoadingFragment.r;
                cr3.c(list);
                String format = String.format(L, Arrays.copyOf(new Object[]{animatedValue2, Integer.valueOf(list.size())}, 2));
                cr3.e(format, "format(...)");
                textView2.setText(format);
            }
            batteryLoadingFragment.t = true;
        } else {
            Object animatedValue3 = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) animatedValue3).intValue() != 1 && (textView = batteryLoadingFragment.K) != null) {
                zp7 zp7Var2 = zp7.a;
                String L2 = AppUtil.L(R$string.freezing_desc);
                cr3.e(L2, "getString(com.wandoujia.…e.R.string.freezing_desc)");
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                List list2 = batteryLoadingFragment.r;
                cr3.c(list2);
                String format2 = String.format(L2, Arrays.copyOf(new Object[]{animatedValue4, Integer.valueOf(list2.size())}, 2));
                cr3.e(format2, "format(...)");
                textView.setText(format2);
            }
        }
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            Context context = batteryLoadingFragment.getContext();
            if (context != null) {
                List list3 = batteryLoadingFragment.r;
                if (list3 != null) {
                    i2 = list3.size();
                } else {
                    i2 = 0;
                }
                TextView textView3 = batteryLoadingFragment.J;
                if (textView3 != null) {
                    textView3.setText(context.getResources().getQuantityString(R$plurals.battery_stop, i2, Integer.valueOf(i2)));
                }
            }
            ValueAnimator valueAnimator2 = batteryLoadingFragment.y;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            View view = batteryLoadingFragment.H;
            if (view != null) {
                f = view.getHeight();
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            batteryLoadingFragment.y = ofFloat;
            cr3.c(ofFloat);
            ofFloat.setDuration(300L);
            ValueAnimator valueAnimator3 = batteryLoadingFragment.y;
            cr3.c(valueAnimator3);
            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.g90
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    BatteryLoadingFragment.a4(BatteryLoadingFragment.this, valueAnimator4);
                }
            });
            ValueAnimator valueAnimator4 = batteryLoadingFragment.y;
            cr3.c(valueAnimator4);
            valueAnimator4.start();
            RxBus.d().f(1270);
            xp0.c.b();
            xp0.h0(System.currentTimeMillis());
            CleanResultConnectViewModel cleanResultConnectViewModel = batteryLoadingFragment.z;
            if (cleanResultConnectViewModel != null && cleanResultConnectViewModel.y0()) {
                xp0.y0(false);
                batteryLoadingFragment.u2(PlayerGuideAdPos.ClEANER_UPGRADE_BATTERY_SAVE_RESULT);
            }
            String str2 = batteryLoadingFragment.v;
            int l = BatteryUtil.a.l();
            List list4 = batteryLoadingFragment.r;
            cr3.c(list4);
            ir0.f("battery_saver_end", str2, l, list4.size());
            String str3 = batteryLoadingFragment.v;
            CleanResultConnectViewModel cleanResultConnectViewModel2 = batteryLoadingFragment.z;
            if (cleanResultConnectViewModel2 != null) {
                str = cleanResultConnectViewModel2.a0();
            } else {
                str = null;
            }
            String str4 = str;
            CleanResultConnectViewModel cleanResultConnectViewModel3 = batteryLoadingFragment.z;
            if (cleanResultConnectViewModel3 != null) {
                i = cleanResultConnectViewModel3.c0();
            } else {
                i = 0;
            }
            ir0.g("battery_saver_result_page_exposure", str3, 0, 0, str4, i);
        }
    }

    public static final void a4(BatteryLoadingFragment batteryLoadingFragment, ValueAnimator valueAnimator) {
        TextView textView;
        cr3.f(batteryLoadingFragment, "this$0");
        cr3.f(valueAnimator, "animation1");
        View view = batteryLoadingFragment.H;
        if (view != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
        ImageView imageView = batteryLoadingFragment.I;
        if (imageView != null) {
            imageView.setAlpha(valueAnimator.getAnimatedFraction());
            imageView.setScaleX(valueAnimator.getAnimatedFraction());
            imageView.setScaleY(valueAnimator.getAnimatedFraction());
        }
        TextView textView2 = batteryLoadingFragment.L;
        if (textView2 != null) {
            textView2.setAlpha(1 - valueAnimator.getAnimatedFraction());
        }
        TextView textView3 = batteryLoadingFragment.K;
        if (textView3 != null) {
            textView3.setAlpha(1 - valueAnimator.getAnimatedFraction());
        }
        TextView textView4 = batteryLoadingFragment.J;
        if (textView4 != null) {
            textView4.setAlpha(valueAnimator.getAnimatedFraction());
            textView4.setScaleX(valueAnimator.getAnimatedFraction());
            textView4.setScaleY(valueAnimator.getAnimatedFraction());
        }
        if (batteryLoadingFragment.A != null && (textView = batteryLoadingFragment.F) != null) {
            textView.setAlpha(valueAnimator.getAnimatedFraction());
            textView.setScaleX(valueAnimator.getAnimatedFraction());
            textView.setScaleY(valueAnimator.getAnimatedFraction());
        }
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            batteryLoadingFragment.u = false;
            if (batteryLoadingFragment.t2(batteryLoadingFragment.W2())) {
                batteryLoadingFragment.f4();
                return;
            }
            EventCounterManager.a("battery_saver").b();
            batteryLoadingFragment.j0(batteryLoadingFragment.R2(), "battery_saver", new c());
        }
    }

    public static final void b4(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    private final void i4(u80 u80Var) {
        TextView textView = this.P;
        if (textView != null) {
            BatteryUtil batteryUtil = BatteryUtil.a;
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            textView.setText(batteryUtil.r(requireContext, u80Var.b()));
        }
        j4(u80Var);
        String plainString = new BigDecimal(u80Var.e() / 1000.0d).setScale(1, 4).toPlainString();
        TextView textView2 = this.G;
        if (textView2 != null) {
            BatteryUtil batteryUtil2 = BatteryUtil.a;
            Context requireContext2 = requireContext();
            cr3.e(requireContext2, "requireContext()");
            cr3.e(plainString, "voltage");
            textView2.setText(batteryUtil2.t(requireContext2, plainString));
        }
        String valueOf = String.valueOf((int) (u80Var.a() * ((u80Var.b() * 1.0f) / u80Var.c())));
        TextView textView3 = this.Q;
        if (textView3 != null) {
            BatteryUtil batteryUtil3 = BatteryUtil.a;
            Context requireContext3 = requireContext();
            cr3.e(requireContext3, "requireContext()");
            textView3.setText(batteryUtil3.q(requireContext3, valueOf));
        }
        String plainString2 = new BigDecimal(u80Var.d() / 10.0d).setScale(1, 4).toPlainString();
        TextView textView4 = this.R;
        if (textView4 != null) {
            BatteryUtil batteryUtil4 = BatteryUtil.a;
            Context requireContext4 = requireContext();
            cr3.e(requireContext4, "requireContext()");
            cr3.e(plainString2, "temperature");
            textView4.setText(batteryUtil4.s(requireContext4, plainString2));
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void K2(WindowInsetsCompat windowInsetsCompat) {
        int i;
        int i2;
        ViewGroup p0;
        cr3.f(windowInsetsCompat, "insets");
        this.B = windowInsetsCompat.f(WindowInsetsCompat.Type.c()).d;
        CleanResultConnectViewModel cleanResultConnectViewModel = this.z;
        if (cleanResultConnectViewModel != null && (p0 = cleanResultConnectViewModel.p0()) != null) {
            p0.setPadding(p0.getPaddingLeft(), p0.getPaddingTop(), p0.getPaddingRight(), this.B);
        }
        View view = this.H;
        if (view != null) {
            int i3 = 0;
            if (view != null) {
                i = view.getPaddingLeft();
            } else {
                i = 0;
            }
            View view2 = this.H;
            if (view2 != null) {
                i2 = view2.getPaddingTop();
            } else {
                i2 = 0;
            }
            View view3 = this.H;
            if (view3 != null) {
                i3 = view3.getPaddingRight();
            }
            view.setPadding(i, i2, i3, this.B);
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        String str;
        int i;
        if (this.r == null) {
            this.u = false;
            TextView textView = this.J;
            cr3.c(textView);
            textView.setText(R$string.battery_running_well);
            CleanResultConnectViewModel cleanResultConnectViewModel = this.z;
            if (cleanResultConnectViewModel != null && cleanResultConnectViewModel.y0()) {
                xp0.y0(false);
                u2(PlayerGuideAdPos.ClEANER_UPGRADE_BATTERY_SAVE_RESULT);
            }
            String str2 = this.v;
            CleanResultConnectViewModel cleanResultConnectViewModel2 = this.z;
            if (cleanResultConnectViewModel2 != null) {
                str = cleanResultConnectViewModel2.a0();
            } else {
                str = null;
            }
            String str3 = str;
            CleanResultConnectViewModel cleanResultConnectViewModel3 = this.z;
            if (cleanResultConnectViewModel3 != null) {
                i = cleanResultConnectViewModel3.c0();
            } else {
                i = 0;
            }
            ir0.g("battery_saver_result_page_exposure", str2, 0, 0, str3, i);
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            if (ofFloat != null) {
                ofFloat.setDuration(600L);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.c90
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        BatteryLoadingFragment.S3(BatteryLoadingFragment.this, valueAnimator2);
                    }
                });
                ofFloat.start();
            }
        }
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment, com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_battery_loading;
    }

    public final void Q3(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public AdsPos R2() {
        return AdsPos.BATTERY_SAVER_INTERSTITIAL;
    }

    public final void R3() {
        BatteryUtil.a.h(getActivity(), this.r);
    }

    public final void V3() {
        int i;
        qs0 b0;
        List<T> data;
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.ClEANER_UPGRADE_BATTERY_SAVE_RESULT;
        cr3.e(playerGuideAdPos, "ClEANER_UPGRADE_BATTERY_SAVE_RESULT");
        CleanResultConnectViewModel cleanResultConnectViewModel = new CleanResultConnectViewModel(this, playerGuideAdPos);
        this.z = cleanResultConnectViewModel;
        ViewStub viewStub = this.N;
        FragmentActivity activity = getActivity();
        cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.clean.callback.CleanCallback");
        CleanResultConnectViewModel.D0(cleanResultConnectViewModel, this, viewStub, 3, (wp0) activity, false, 16, null);
        CleanResultConnectViewModel cleanResultConnectViewModel2 = this.z;
        if (cleanResultConnectViewModel2 != null && (b0 = cleanResultConnectViewModel2.b0()) != null && (data = b0.getData()) != 0) {
            i = data.size();
        } else {
            i = 0;
        }
        if (i > 0) {
            Context context = getContext();
            if (context != null) {
                this.A = new rs0(context);
            }
            View view = this.H;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.H;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public PlayerGuideAdPos W2() {
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.CLEANER_GUIDE_UPGRADE_BATTERY_SAVE_INTERSTITIAL;
        cr3.e(playerGuideAdPos, "CLEANER_GUIDE_UPGRADE_BATTERY_SAVE_INTERSTITIAL");
        return playerGuideAdPos;
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment, com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        this.F = (TextView) O2(R$id.tv_remain_time_top);
        this.G = (TextView) O2(R$id.tv_battery_voltage);
        this.H = O2(R$id.cl_grid_result);
        this.I = (ImageView) O2(R$id.iv_temp_icon);
        this.J = (TextView) O2(R$id.tv_temp_finish_desc);
        this.K = (TextView) O2(R$id.tv_fragment_battery_loading_desc);
        this.L = (TextView) O2(R$id.tv_temp_desc);
        this.M = (TextView) O2(R$id.tv_freeze_finish);
        this.N = (ViewStub) O2(R$id.stub_cleaner_list);
        this.O = (LottieAnimationView) O2(R$id.lottie_fragment_battery_loading_animation);
        this.P = (TextView) O2(R$id.tv_remain_time);
        this.Q = (TextView) O2(R$id.tv_battery_power);
        this.R = (TextView) O2(R$id.tv_battery_temperature);
    }

    public final void c4() {
        br3.d(br3.a(), this);
    }

    public final void d4(String str) {
        this.v = str;
    }

    public final void e4(List list) {
        this.r = list;
    }

    public final void f4() {
    }

    public final void g4() {
        ViewGroup viewGroup;
        c4();
        TextView textView = this.F;
        if (textView != null) {
            textView.setVisibility(0);
            rs0 rs0Var = this.A;
            if (rs0Var != null) {
                int bottom = textView.getBottom();
                CleanResultConnectViewModel cleanResultConnectViewModel = this.z;
                if (cleanResultConnectViewModel != null) {
                    viewGroup = cleanResultConnectViewModel.p0();
                } else {
                    viewGroup = null;
                }
                rs0Var.h(bottom, viewGroup, textView.getResources().getInteger(R$integer.cleaner_upgrade_anim_enter_delay));
            }
        }
    }

    public final void h4() {
        View view = this.H;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        View view2 = this.H;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.H;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.H, "alpha", 0.0f, 1.0f);
        ofFloat.setStartDelay(200L);
        ofFloat.addListener(new d());
        ofFloat.start();
    }

    public final void j4(u80 u80Var) {
        int p = BatteryUtil.a.p(u80Var.b());
        StringBuilder sb = new StringBuilder();
        int i = p / 60;
        sb.append(i);
        sb.append(" ");
        int i2 = R$string.h;
        sb.append(getString(i2));
        sb.append(" ");
        int i3 = p % 60;
        sb.append(i3);
        sb.append(" ");
        int i4 = R$string.min;
        sb.append(getString(i4));
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(e08.u(AppUtil.M(R$string.remain_time2, i + " " + getString(i2), i3 + " " + getString(i4)), sb.toString()));
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean onBackPressed() {
        if (this.u) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l61.a("BatteryLoadingFragment", "onCreate");
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        zr7.a(this.s);
        zr7.a(this.E);
        CleanResultConnectViewModel cleanResultConnectViewModel = this.z;
        if (cleanResultConnectViewModel != null) {
            cleanResultConnectViewModel.R();
        }
        super.onDestroy();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        zd4 zd4Var;
        TextView textView;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        l61.a("BatteryLoadingFragment", "onDestroyView");
        if (this.q != null && (textView = this.G) != null && (viewTreeObserver = textView.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            l61.a("BatteryLoadingFragment", "onDestroyView removeOnGlobalLayoutListener");
            TextView textView2 = this.G;
            if (textView2 != null && (viewTreeObserver2 = textView2.getViewTreeObserver()) != null) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.q);
            }
        }
        Q3(this.x);
        Q3(this.w);
        Q3(this.y);
        LottieAnimationView lottieAnimationView = this.O;
        if (lottieAnimationView != null) {
            lottieAnimationView.l();
        }
        rs0 rs0Var = this.A;
        if (rs0Var != null) {
            rs0Var.a();
        }
        sd4 sd4Var = this.D;
        if (sd4Var != null && (zd4Var = this.C) != null) {
            zd4Var.j(sd4Var);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ViewTreeObserver viewTreeObserver;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        V3();
        T3();
        l61.a("BatteryLoadingFragment", "onViewCreated");
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) O2(R$id.lottie_fragment_battery_loading_animation);
        if (this.r != null) {
            String str = this.v;
            int l = BatteryUtil.a.l();
            List list = this.r;
            cr3.c(list);
            ir0.f("battery_saver_start", str, l, list.size());
            this.q = new b();
            l61.a("BatteryLoadingFragment", "onViewCreated addOnGlobalLayoutListener");
            TextView textView = this.G;
            if (textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnGlobalLayoutListener(this.q);
            }
            this.D = new sd4() { // from class: o.z80
                @Override // o.sd4
                public final void a(Object obj) {
                    BatteryLoadingFragment.Y3(BatteryLoadingFragment.this, lottieAnimationView, (pc4) obj);
                }
            };
            this.C = yc4.j(getContext(), "animation_battery_loading.lottie").d(this.D).c(new sd4() { // from class: o.a90
                @Override // o.sd4
                public final void a(Object obj) {
                    BatteryLoadingFragment.b4((Throwable) obj);
                }
            });
            R3();
            ir0.f("battery_saver_process_page_exposure", this.v, 0, 0);
        } else {
            TextView textView2 = this.L;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.K;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        p3(R$string.battery_saver);
        Context requireContext = requireContext();
        int i = R$color.battery_bg;
        view.setBackgroundColor(ContextCompat.getColor(requireContext, i));
        View view2 = this.H;
        if (view2 != null) {
            view2.setBackgroundColor(ContextCompat.getColor(requireContext(), i));
        }
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        i4(BatteryUtil.k(requireContext2));
        TextView textView4 = this.M;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: o.b90
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    BatteryLoadingFragment.X3(BatteryLoadingFragment.this, view3);
                }
            });
        }
        CleanResultConnectViewModel cleanResultConnectViewModel = this.z;
        if (cleanResultConnectViewModel != null && cleanResultConnectViewModel.x0()) {
            TextView textView5 = this.F;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        } else {
            TextView textView6 = this.F;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        q3();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void r3(AdsPos adsPos) {
        if (adsPos == R2()) {
            g4();
        }
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment
    public void w3(u80 u80Var) {
        cr3.f(u80Var, "batteryInfo");
        i4(u80Var);
    }
}
