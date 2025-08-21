package net.pubnative.mediation.adapter.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.snaptube.base.view.AdxBannerContainer;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.model.AdGuideAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.q83;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/pubnative/mediation/adapter/view/AdGuideBanner;", "Lo/q83;", "Lcom/snaptube/base/view/AdxBannerContainer;", "container", "Landroid/widget/ImageView;", "banner", "<init>", "(Lcom/snaptube/base/view/AdxBannerContainer;Landroid/widget/ImageView;)V", "Landroid/view/ViewGroup;", "bannerContainer", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "Lo/dd8;", "bind", "(Landroid/view/ViewGroup;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "unbind", "()V", "destroy", "Landroid/view/View;", "getView", "()Landroid/view/View;", "asInterstitial", "Lcom/snaptube/base/view/AdxBannerContainer;", "Landroid/widget/ImageView;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class AdGuideBanner implements q83 {
    @NotNull
    private ImageView banner;
    @NotNull
    private final AdxBannerContainer container;

    public AdGuideBanner(@NotNull AdxBannerContainer adxBannerContainer, @NotNull ImageView imageView) {
        cr3.f(adxBannerContainer, "container");
        cr3.f(imageView, "banner");
        this.container = adxBannerContainer;
        this.banner = imageView;
    }

    @Override // o.q83
    public void asInterstitial() {
    }

    @Override // o.q83
    public void bind(@Nullable ViewGroup viewGroup, @Nullable PubnativeAdModel pubnativeAdModel) {
        unbind();
        this.banner.setTag(AdGuideAdModel.BANNER_TAG);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.container.addView(this.banner, layoutParams);
    }

    @Override // o.q83
    public void destroy() {
        unbind();
    }

    @Override // o.q83
    @NotNull
    public View getView() {
        return this.banner;
    }

    @Override // o.q83
    public void unbind() {
        ViewGroup viewGroup;
        ViewParent parent = this.banner.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.banner);
        }
    }
}
