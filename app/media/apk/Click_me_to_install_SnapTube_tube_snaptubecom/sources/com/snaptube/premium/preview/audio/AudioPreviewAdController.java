package com.snaptube.premium.preview.audio;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.newui.AdFeedbackActivity;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.preview.audio.view.CountDownView;
import com.snaptube.premium.preview.audio.view.ForbiddenTouchConstraintLayout;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import javax.inject.Inject;
import kotlin.Metadata;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.dd8;
import o.fb1;
import o.ft8;
import o.h9;
import o.ib8;
import o.ig1;
import o.j24;
import o.jg1;
import o.k24;
import o.nf1;
import o.o7;
import o.pn2;
import o.q48;
import o.qr7;
import o.rq2;
import o.tb;
import o.tu2;
import o.vb;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001d B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010@\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010;¨\u0006A"}, d2 = {"Lcom/snaptube/premium/preview/audio/AudioPreviewAdController;", "Lo/jg1;", "Landroid/os/Bundle;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/os/Bundle;)V", "Lo/rq2;", "root", "Lo/dd8;", "C", "(Lo/rq2;)V", "Lo/j24;", "owner", "onDestroy", "(Lo/j24;)V", "", "placementId", "realPlacementId", MediationEventBus.PARAM_PROVIDER, "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adData", "t", "(Lo/rq2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "n", "ad", o.a, "(Lo/rq2;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "g", CampaignEx.JSON_KEY_AD_R, "a", "Landroid/os/Bundle;", "Lcom/snaptube/ads/base/AdsPos;", "b", "Lcom/snaptube/ads/base/AdsPos;", "adsPos", "Lo/qr7;", com.snaptube.player_guide.c.a, "Lo/qr7;", "adSubscription", "Lo/tb;", "d", "Lo/tb;", h.a, "()Lo/tb;", "setAdRepositoryService", "(Lo/tb;)V", "adRepositoryService", "Lo/o7;", "e", "Lo/o7;", "getAdCache", "()Lo/o7;", "setAdCache", "(Lo/o7;)V", "adCache", "", f.c, "Z", "i", "()Z", SnapAdConstants.KEY_Y, "(Z)V", "hasShowAd", "s", "isSecretMedia", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AudioPreviewAdController implements jg1 {
    public static final a g = new a(null);
    public final Bundle a;
    public final AdsPos b = AdsPos.AUDIO_PREVIEW;
    public qr7 c;
    @Inject
    public tb d;
    @Inject
    public o7 e;
    public boolean f;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void T(AudioPreviewAdController audioPreviewAdController);
    }

    /* loaded from: classes4.dex */
    public static final class c implements Animator.AnimatorListener {
        public final /* synthetic */ rq2 a;

        public c(rq2 rq2Var) {
            this.a = rq2Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.a.j.h();
            this.a.g.setVisibility(4);
            this.a.h.setVisibility(4);
            this.a.l.setVisibility(4);
            this.a.m.setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements Animator.AnimatorListener {
        public final /* synthetic */ rq2 a;
        public final /* synthetic */ AudioPreviewAdController b;

        public d(rq2 rq2Var, AudioPreviewAdController audioPreviewAdController) {
            this.a = rq2Var;
            this.b = audioPreviewAdController;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            ForbiddenTouchConstraintLayout forbiddenTouchConstraintLayout = this.a.b;
            cr3.e(forbiddenTouchConstraintLayout, "root.adContainer");
            ViewExtKt.g(forbiddenTouchConstraintLayout, false);
            this.a.d.setAdListener(null);
            this.b.y(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends BottomSheetBehavior.g {
        public final /* synthetic */ ForbiddenTouchConstraintLayout a;

        public e(ForbiddenTouchConstraintLayout forbiddenTouchConstraintLayout) {
            this.a = forbiddenTouchConstraintLayout;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
            cr3.f(view, "bottomSheet");
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
            if (r3 != 1) goto L5;
         */
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void b(android.view.View r2, int r3) {
            /*
                r1 = this;
                java.lang.String r0 = "bottomSheet"
                o.cr3.f(r2, r0)
                com.snaptube.premium.preview.audio.view.ForbiddenTouchConstraintLayout r2 = r1.a
                r0 = 3
                if (r3 == r0) goto Le
                r0 = 1
                if (r3 == r0) goto Le
                goto Lf
            Le:
                r0 = 0
            Lf:
                r2.setEnabled(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.audio.AudioPreviewAdController.e.b(android.view.View, int):void");
        }
    }

    public AudioPreviewAdController(Bundle bundle) {
        this.a = bundle;
        ((b) fb1.a(PhoenixApplication.y())).T(this);
    }

    public final void C(rq2 rq2Var) {
        LifecycleCoroutineScope a2;
        cr3.f(rq2Var, "root");
        if (s()) {
            return;
        }
        AdView adView = rq2Var.d;
        cr3.e(adView, "root.adview");
        adView.setCardBackgroundColor(ContextCompat.getColor(adView.getContext(), R.color.transparent));
        ForbiddenTouchConstraintLayout forbiddenTouchConstraintLayout = rq2Var.b;
        cr3.e(forbiddenTouchConstraintLayout, "root.adContainer");
        BottomSheetBehavior.c0(rq2Var.w).S(new e(forbiddenTouchConstraintLayout));
        ImageView imageView = rq2Var.c;
        cr3.e(imageView, "root.adLabel");
        ViewExtKt.g(imageView, false);
        CountDownView countDownView = rq2Var.j;
        cr3.e(countDownView, "root.countDown");
        ViewExtKt.g(countDownView, false);
        tb h = h();
        vb.a aVar = vb.e;
        String pos = this.b.pos();
        cr3.e(pos, "adsPos.pos()");
        h.c(aVar.a(pos).a("ad_request_scene", "audio_preview"));
        j24 a3 = ViewTreeLifecycleOwner.a(adView);
        if (a3 != null && (a2 = k24.a(a3)) != null) {
            zd0.d(a2, null, null, new AudioPreviewAdController$setupAd$2(adView, this, rq2Var, null), 3, null);
        }
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    public final void g(rq2 rq2Var) {
        rq2Var.b.setAlpha(0.0f);
        rq2Var.g.setAlpha(0.0f);
        rq2Var.h.setAlpha(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(rq2Var.B, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(rq2Var.l, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(rq2Var.m, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(300L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(rq2Var.b, "alpha", 0.0f, 1.0f).setDuration(300L);
        cr3.e(duration, "ofFloat(root.adContainer…_ANIMATION_DURATION\n    )");
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(animatorSet);
        animatorSet2.play(duration).after(100L);
        animatorSet2.addListener(new c(rq2Var));
        animatorSet2.start();
    }

    public final tb h() {
        tb tbVar = this.d;
        if (tbVar != null) {
            return tbVar;
        }
        cr3.w("adRepositoryService");
        return null;
    }

    public final boolean i() {
        return this.f;
    }

    public final void n(rq2 rq2Var) {
        AdView adView = rq2Var.d;
        ViewGroup.LayoutParams layoutParams = adView.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = rq2Var.l.getTop();
        adView.setLayoutParams(marginLayoutParams);
    }

    public final void o(final rq2 rq2Var, final PubnativeAdModel pubnativeAdModel) {
        final CountDownView countDownView = rq2Var.j;
        cr3.e(countDownView, "handleCountDownAndLabel$lambda$3");
        ViewExtKt.g(countDownView, true);
        countDownView.setCountDown(6);
        countDownView.setOnClickClose(new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewAdController$handleCountDownAndLabel$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                cr3.f(view, "it");
                AdFeedbackActivity.a aVar = AdFeedbackActivity.c;
                Context context = CountDownView.this.getContext();
                cr3.e(context, "context");
                aVar.b(context, pubnativeAdModel);
                h9.d(pubnativeAdModel);
            }
        });
        countDownView.setOnCountDownFinished(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewAdController$handleCountDownAndLabel$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m165invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m165invoke() {
                AudioPreviewAdController.this.r(rq2Var);
            }
        });
        ImageView imageView = rq2Var.c;
        cr3.e(imageView, "root.adLabel");
        ViewExtKt.g(imageView, true);
        if (pubnativeAdModel.isNative()) {
            final View findViewById = rq2Var.b().findViewById(R.id.nativeAdCoverContainerCard);
            if (findViewById != null) {
                ft8.b(findViewById, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewAdController$handleCountDownAndLabel$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return dd8.a;
                    }

                    public final void invoke(int i) {
                        int d2 = (ib8.d(findViewById.getContext()) - i) / 2;
                        rq2 rq2Var2 = rq2Var;
                        ImageView imageView2 = rq2Var2.c;
                        cr3.e(imageView2, "root.adLabel");
                        ft8.e(imageView2, pn2.a(12.0f) + d2);
                        CountDownView countDownView2 = rq2Var2.j;
                        cr3.e(countDownView2, "root.countDown");
                        ft8.d(countDownView2, d2);
                    }
                });
                return;
            }
            return;
        }
        int d2 = (ib8.d(rq2Var.b().getContext()) - pn2.a(300.0f)) / 2;
        ImageView imageView2 = rq2Var.c;
        cr3.e(imageView2, "root.adLabel");
        ft8.e(imageView2, pn2.a(12.0f) + d2);
        CountDownView countDownView2 = rq2Var.j;
        cr3.e(countDownView2, "root.countDown");
        ft8.d(countDownView2, d2);
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        qr7 qr7Var = this.c;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        ig1.b(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    public final void r(rq2 rq2Var) {
        rq2Var.g.setVisibility(0);
        rq2Var.h.setVisibility(0);
        rq2Var.l.setVisibility(0);
        rq2Var.m.setVisibility(0);
        rq2Var.g.setAlpha(1.0f);
        rq2Var.h.setAlpha(1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(rq2Var.B, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(rq2Var.l, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(rq2Var.m, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(300L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(rq2Var.b, "alpha", 1.0f, 0.0f).setDuration(300L);
        cr3.e(duration, "ofFloat(root.adContainer…_ANIMATION_DURATION\n    )");
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(duration);
        animatorSet2.play(animatorSet).after(100L);
        animatorSet2.addListener(new d(rq2Var, this));
        animatorSet2.start();
    }

    public final boolean s() {
        Bundle bundle = this.a;
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean("extra_is_secret_media", false);
    }

    public final void t(rq2 rq2Var, String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
        if (pubnativeAdModel == null) {
            ProductionEnv.throwExceptForDebugging("AudioPreviewException", new RuntimeException("adData is null"));
            return;
        }
        ProductionEnv.d("AudioPreviewAd", "onAdImpression: " + pubnativeAdModel);
        if (this.f) {
            return;
        }
        Context context = rq2Var.d.getContext();
        AdForm adForm = pubnativeAdModel.getAdForm();
        q48.k(context, "预览页已填充，填充类型：" + adForm);
        n(rq2Var);
        o(rq2Var, pubnativeAdModel);
        g(rq2Var);
        this.f = true;
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    public final void y(boolean z) {
        this.f = z;
    }
}
