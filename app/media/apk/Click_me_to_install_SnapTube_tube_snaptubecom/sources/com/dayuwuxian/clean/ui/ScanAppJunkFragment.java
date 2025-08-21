package com.dayuwuxian.clean.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.ScanAppJunkFragment;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.snaptube.util.ProductionEnv;
import o.hx0;
import o.ir0;
import o.pc4;
import o.sd4;
import o.yc4;
/* loaded from: classes2.dex */
public class ScanAppJunkFragment extends BaseCleanFragment implements View.OnClickListener {
    public LinearLayout n;

    /* renamed from: o  reason: collision with root package name */
    public LottieAnimationView f90o;

    public static Fragment D3(String str) {
        ScanAppJunkFragment scanAppJunkFragment = new ScanAppJunkFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        scanAppJunkFragment.setArguments(bundle);
        return scanAppJunkFragment;
    }

    public final /* synthetic */ void B3(ValueAnimator valueAnimator) {
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            E3();
        }
    }

    public final /* synthetic */ void C3(ValueAnimator valueAnimator) {
        if (valueAnimator.getAnimatedFraction() == 1.0f && getActivity() != null) {
            getActivity().finish();
        }
    }

    public final void E3() {
        this.n.setVisibility(0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, "alpha", 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f);
        ofFloat.setDuration(2400L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.vr6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScanAppJunkFragment.this.C3(valueAnimator);
            }
        });
        ofFloat.start();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_scan_app_junk_finish;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        String string;
        TextView textView = (TextView) O2(R$id.tv_title);
        Bundle arguments = getArguments();
        if (arguments == null) {
            string = null;
        } else {
            string = arguments.getString("title", "");
        }
        textView.setText(string);
        LinearLayout linearLayout = (LinearLayout) O2(R$id.ll_fragment_scan_app_junk_container);
        this.n = linearLayout;
        linearLayout.setOnClickListener(this);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) O2(R$id.lv_fragment_scan_app_junk_animation);
        this.f90o = lottieAnimationView;
        yc4.j(lottieAnimationView.getContext(), "clean_app_junk.lottie").d(new sd4() { // from class: o.rr6
            @Override // o.sd4
            public final void a(Object obj) {
                ScanAppJunkFragment.this.z3((pc4) obj);
            }
        }).c(new sd4() { // from class: o.sr6
            @Override // o.sd4
            public final void a(Object obj) {
                ProductionEnv.logException("LottieException", (Throwable) obj);
            }
        });
        this.f90o.j(new ValueAnimator.AnimatorUpdateListener() { // from class: o.tr6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScanAppJunkFragment.this.B3(valueAnimator);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.ll_fragment_scan_app_junk_container) {
            ir0.c("click_clean_uninstalled_try_more");
            if (getActivity() instanceof hx0) {
                ((hx0) getActivity()).C();
            }
        }
    }

    public final /* synthetic */ void y3() {
        this.f90o.x();
    }

    public final /* synthetic */ void z3(pc4 pc4Var) {
        this.f90o.setComposition(pc4Var);
        this.f90o.post(new Runnable() { // from class: o.ur6
            @Override // java.lang.Runnable
            public final void run() {
                ScanAppJunkFragment.this.y3();
            }
        });
    }
}
