package net.pubnative.mediation.adapter.model;

import android.view.View;
import android.view.ViewGroup;
import com.snaptube.base.view.AdxBannerContainer;
import com.vungle.ads.VungleBannerView;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.k83;
import o.q83;
/* loaded from: classes5.dex */
public class VungleBanner implements q83 {
    protected final int bottomMargin;
    protected final AdxBannerContainer container;
    protected final int leftMargin;
    protected final int maxWidth;
    protected final int rightMargin;
    protected final int topMargin;
    protected final VungleBannerView vungleBannerView;

    public VungleBanner(AdxBannerContainer adxBannerContainer, VungleBannerView vungleBannerView, k83 k83Var) {
        this.container = adxBannerContainer;
        this.vungleBannerView = vungleBannerView;
        if (k83Var == null) {
            this.bottomMargin = -1;
            this.topMargin = -1;
            this.rightMargin = -1;
            this.leftMargin = -1;
            this.maxWidth = -1;
            return;
        }
        this.maxWidth = k83Var.getAdMaxWidth();
        this.leftMargin = k83Var.getAdLeftMargin();
        this.rightMargin = k83Var.getAdRightMargin();
        this.topMargin = k83Var.getAdTopMargin();
        this.bottomMargin = k83Var.getAdBottomMargin();
    }

    public static void removeView(View view) {
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    @Override // o.q83
    public void asInterstitial() {
    }

    @Override // o.q83
    public void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel) {
    }

    @Override // o.q83
    public void destroy() {
        unbind();
    }

    @Override // o.q83
    public View getView() {
        return this.vungleBannerView;
    }

    @Override // o.q83
    public void unbind() {
    }
}
