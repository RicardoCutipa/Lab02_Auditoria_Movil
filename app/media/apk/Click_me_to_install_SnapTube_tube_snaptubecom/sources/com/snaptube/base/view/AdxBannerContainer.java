package com.snaptube.base.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.base.CommonAdSize;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ib8;
import o.jk1;
import o.q83;
/* loaded from: classes3.dex */
public class AdxBannerContainer extends FrameLayout implements q83 {
    public q83 a;
    public CardView b;
    public boolean c;

    public AdxBannerContainer(@NonNull Context context) {
        super(context);
        this.c = false;
        d();
    }

    public final boolean a(PubnativeAdModel pubnativeAdModel) {
        if (pubnativeAdModel.getAdForm() != AdForm.BANNER && pubnativeAdModel.getAdForm() != AdForm.MREC) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    @Override // o.q83
    public void asInterstitial() {
        setBackgroundColor(ContextCompat.getColor(getContext(), R$color.bg_transparent));
        q83 q83Var = this.a;
        if (q83Var != null) {
            q83Var.asInterstitial();
        }
    }

    public final void b(PubnativeAdModel pubnativeAdModel) {
        int i;
        int i2;
        float f;
        int height;
        float f2;
        int b;
        int i3;
        ProductionEnv.debugLog("AdxBannerContainer", "commonBind..." + pubnativeAdModel.getAdPos());
        ProductionEnv.debugLog("AdxBannerContainer", "getProvider..." + pubnativeAdModel.getProvider());
        View view = this.a.getView();
        ib8.k(view);
        if (AdsPos.AUDIO_PREVIEW.pos().equals(pubnativeAdModel.getAdPos())) {
            this.b.setCardBackgroundColor(ContextCompat.getColor(getContext(), R$color.bg_transparent));
            this.b.setRadius(jk1.b(getContext(), pubnativeAdModel.getBannerRadius()));
            i2 = jk1.b(getContext(), 240);
            CommonAdSize commonAdSize = CommonAdSize.MREC;
            i = (commonAdSize.getWidth() * i2) / commonAdSize.getHeight();
            f = i2 / jk1.b(getContext(), commonAdSize.getHeight());
        } else if (TextUtils.isEmpty(pubnativeAdModel.getAdxBannerHtml())) {
            i = ib8.e(getContext()) - jk1.b(getContext(), pubnativeAdModel.getBannerMarginStartAndEnd());
            if (pubnativeAdModel.getAdForm() == AdForm.MREC) {
                CommonAdSize commonAdSize2 = CommonAdSize.MREC;
                height = (commonAdSize2.getHeight() * i) / commonAdSize2.getWidth();
                f2 = i;
                b = jk1.b(getContext(), commonAdSize2.getWidth());
            } else {
                CommonAdSize commonAdSize3 = CommonAdSize.Banner;
                height = (commonAdSize3.getHeight() * i) / commonAdSize3.getWidth();
                f2 = i;
                b = jk1.b(getContext(), commonAdSize3.getWidth());
            }
            f = f2 / b;
            i2 = height;
            CardView cardView = this.b;
            Context context = getContext();
            if (pubnativeAdModel.getBannerRadius() != 0) {
                i3 = pubnativeAdModel.getBannerRadius();
            } else {
                i3 = 4;
            }
            cardView.setRadius(jk1.b(context, i3));
        } else {
            i = -1;
            i2 = -2;
            f = 1.0f;
        }
        ProductionEnv.debugLog("AdxBannerContainer", "scale = " + f + ",oldScale=" + view.getScaleX());
        if (!"pangle".equals(pubnativeAdModel.getProvider()) && pubnativeAdModel.canScaling() && Float.compare(view.getScaleX(), f) != 0) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
        ProductionEnv.debugLog("AdxBannerContainer", "mContentContainer add view width= " + i + ",height=" + i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 1;
        addView(this.b, layoutParams);
        ProductionEnv.debugLog("AdxBannerContainer", "contentView add view width= " + view.getWidth() + ",height=" + view.getHeight());
        if ("vungle".equals(pubnativeAdModel.getProvider()) && view.getLayoutParams() != null) {
            this.b.addView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i2);
        layoutParams2.gravity = 17;
        this.b.addView(view, layoutParams2);
    }

    @Override // o.q83
    public void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel) {
        unbind();
        q83 q83Var = this.a;
        if (q83Var != null && q83Var.getView() != null) {
            this.c = a(pubnativeAdModel);
            this.a.bind(this, pubnativeAdModel);
            if (this.c) {
                b(pubnativeAdModel);
            }
        }
        e();
    }

    public final void c() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof AdxBannerContainer) {
                    childAt.setVisibility(8);
                } else {
                    childAt.setVisibility(0);
                }
            }
        }
    }

    public final void d() {
        setForegroundGravity(17);
        CardView cardView = new CardView(getContext());
        this.b = cardView;
        cardView.setCardElevation(0.0f);
        this.b.setMaxCardElevation(0.0f);
    }

    @Override // o.q83
    public void destroy() {
        q83 q83Var = this.a;
        if (q83Var != null) {
            q83Var.destroy();
        }
    }

    public final void e() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof AdxBannerContainer) {
                    childAt.setVisibility(0);
                } else {
                    childAt.setVisibility(8);
                }
            }
        }
    }

    public void setBanner(q83 q83Var) {
        q83 q83Var2 = this.a;
        if (q83Var != q83Var2 && q83Var2 != null) {
            q83Var2.unbind();
        }
        this.a = q83Var;
    }

    @Override // o.q83
    public void unbind() {
        q83 q83Var = this.a;
        if (q83Var != null) {
            q83Var.unbind();
        }
        CardView cardView = this.b;
        if (cardView != null) {
            cardView.removeAllViews();
            removeView(this.b);
        }
        c();
    }

    @Override // o.q83
    public ViewGroup getView() {
        return this.c ? this.b : this;
    }

    public AdxBannerContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        d();
    }

    public AdxBannerContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = false;
        d();
    }
}
