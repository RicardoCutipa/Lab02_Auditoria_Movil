package net.pubnative.mediation.adapter.model;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.snaptube.base.view.AdxBannerContainer;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.q83;
/* loaded from: classes5.dex */
public class VungleMRECFullBanner implements q83 {
    private AdxBannerContainer container;
    private View mrecContainer;
    private ViewGroup vungleBannerContainer;

    public VungleMRECFullBanner(AdxBannerContainer adxBannerContainer, View view) {
        this.container = adxBannerContainer;
        this.mrecContainer = view;
        this.vungleBannerContainer = new FrameLayout(view.getContext());
    }

    private static void removeView(View view) {
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    @Override // o.q83
    public void asInterstitial() {
    }

    @Override // o.q83
    public void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel) {
        unbind();
        if (this.mrecContainer == null) {
            return;
        }
        this.vungleBannerContainer.setTag(VungleMRECAdModel.BANNER_TAG);
        this.container.addView(this.vungleBannerContainer, new FrameLayout.LayoutParams(-1, -1));
        removeView(this.mrecContainer);
        this.vungleBannerContainer.addView(this.mrecContainer);
    }

    @Override // o.q83
    public void destroy() {
        unbind();
    }

    @Override // o.q83
    public void unbind() {
        removeView(this.vungleBannerContainer);
    }

    @Override // o.q83
    public ViewGroup getView() {
        return this.vungleBannerContainer;
    }
}
