package com.dayuwuxian.clean.ui.specailclean;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.specailclean.SpecialCleanLoadingFragment;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import java.util.List;
import o.cj7;
import o.co1;
import o.kv2;
import o.l31;
import o.nd5;
import o.no5;
import o.ou6;
import o.pc4;
import o.r92;
import o.sd4;
import o.vc5;
import o.xh;
import o.xp0;
import o.yc4;
import o.zi7;
/* loaded from: classes2.dex */
public class SpecialCleanLoadingFragment extends BaseCleanFragment {
    public LottieAnimationView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f104o;
    public co1 p;
    public List q;
    public boolean r;
    public boolean s;

    /* loaded from: classes2.dex */
    public class a implements sd4 {
        public a() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ nd5 A3(Boolean bool) {
        return vc5.n(cj7.a.c());
    }

    public static SpecialCleanLoadingFragment G3(String str) {
        return new SpecialCleanLoadingFragment();
    }

    private void J3() {
        this.p = zi7.a.f().h(new kv2() { // from class: o.qi7
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 A3;
                A3 = SpecialCleanLoadingFragment.A3((Boolean) obj);
                return A3;
            }
        }).B(ou6.c()).s(xh.c()).x(new l31() { // from class: o.ri7
            @Override // o.l31
            public final void accept(Object obj) {
                SpecialCleanLoadingFragment.this.B3((List) obj);
            }
        }, new l31() { // from class: o.si7
            @Override // o.l31
            public final void accept(Object obj) {
                ProductionEnv.printStacktrace((Throwable) obj);
            }
        });
        yc4.j(this.n.getContext(), "animation_scan_whats_app_loading.lottie").d(new sd4() { // from class: o.ti7
            @Override // o.sd4
            public final void a(Object obj) {
                SpecialCleanLoadingFragment.this.E3((pc4) obj);
            }
        }).c(new a());
    }

    public final /* synthetic */ void B3(List list) {
        this.s = true;
        this.q = list;
        if (this.r) {
            I3();
        }
    }

    public final /* synthetic */ void C3(ValueAnimator valueAnimator) {
        if (((Integer) valueAnimator.getAnimatedValue()).intValue() == 98 && !this.s) {
            this.r = true;
        }
        if (!this.r) {
            this.f104o.setText(r92.m(((Integer) valueAnimator.getAnimatedValue()).intValue()));
        }
        if (valueAnimator.getAnimatedFraction() == 1.0f && this.s) {
            this.n.l();
            F3();
        }
    }

    public final /* synthetic */ void D3() {
        this.n.x();
        ValueAnimator ofInt = ValueAnimator.ofInt(1, 100);
        ofInt.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.wi7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpecialCleanLoadingFragment.this.C3(valueAnimator);
            }
        });
        ofInt.start();
    }

    public final /* synthetic */ void E3(pc4 pc4Var) {
        LottieAnimationView lottieAnimationView = this.n;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            this.n.setComposition(pc4Var);
            this.n.setRepeatCount(-1);
            this.n.setRepeatMode(1);
            this.n.setRenderMode(RenderMode.HARDWARE);
            this.n.o(true);
            this.n.post(new Runnable() { // from class: o.ui7
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialCleanLoadingFragment.this.D3();
                }
            });
        }
    }

    public final void F3() {
        this.n.l();
        List list = this.q;
        if (list != null && list.size() > 0) {
            I2(WhatsAppDetailFragment.O3(this.q), false);
        } else {
            J2(SpecialCleanEmptyFragment.A3(null), false, false);
        }
    }

    public final void H3() {
        if (no5.g()) {
            J3();
        } else {
            F3();
        }
    }

    public final void I3() {
        ValueAnimator ofInt = ValueAnimator.ofInt(97, 100);
        ofInt.setDuration(1000L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.vi7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpecialCleanLoadingFragment.this.z3(valueAnimator);
            }
        });
        ofInt.start();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_special_clean_loading;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public String V2() {
        return "wa_cleaner";
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        this.n = (LottieAnimationView) O2(R$id.lottie_fragment_special_clean_loading_animation);
        this.f104o = (TextView) O2(R$id.tv_fragment_special_clean_loading_progress);
        p3(R$string.wacleaner_title);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean k3() {
        return true;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void m3() {
        H3();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xp0.r0();
        xp0.X();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        co1 co1Var = this.p;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.p.dispose();
        }
        this.p = null;
    }

    public final /* synthetic */ void z3(ValueAnimator valueAnimator) {
        this.f104o.setText(String.valueOf(valueAnimator.getAnimatedValue()));
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            F3();
        }
    }
}
