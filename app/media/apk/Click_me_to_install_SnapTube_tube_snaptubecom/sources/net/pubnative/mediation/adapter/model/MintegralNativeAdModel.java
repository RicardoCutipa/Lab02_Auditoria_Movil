package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.widget.MBAdChoice;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.AdMediaType;
import com.snaptube.ads.mintergral.R$id;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.CommonAdParams;
import o.cr3;
import o.e83;
import o.nf1;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010\u001dR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/pubnative/mediation/adapter/model/MintegralNativeAdModel;", "Lnet/pubnative/mediation/adapter/model/MintegralBaseAdModel;", "Lcom/mbridge/msdk/out/MBBidNativeHandler;", "mbBidNativeHandler", "Lcom/mbridge/msdk/out/MBNativeHandler;", "mbNativeHandler", "Lcom/mbridge/msdk/out/Campaign;", "campaign", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "<init>", "(Lcom/mbridge/msdk/out/MBBidNativeHandler;Lcom/mbridge/msdk/out/MBNativeHandler;Lcom/mbridge/msdk/out/Campaign;Lnet/pubnative/mediation/request/CommonAdParams;)V", "", "getIconUrl", "()Ljava/lang/String;", "getTitle", "getCallToAction", "getDescription", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "adView", "Lo/dd8;", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "Landroid/view/View;", "getAdvertisingDisclosureView", "(Landroid/content/Context;)Landroid/view/View;", "stopTracking", "()V", "getPackageName", "getAdMediaType", "destroy", "Lcom/mbridge/msdk/out/MBBidNativeHandler;", "Lcom/mbridge/msdk/out/MBNativeHandler;", "Lcom/mbridge/msdk/out/Campaign;", "TAG", "Ljava/lang/String;", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMintegralNativeAdModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MintegralNativeAdModel.kt\nnet/pubnative/mediation/adapter/model/MintegralNativeAdModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
/* loaded from: classes5.dex */
public final class MintegralNativeAdModel extends MintegralBaseAdModel {
    @NotNull
    private final String TAG;
    @NotNull
    private final Campaign campaign;
    @Nullable
    private final MBBidNativeHandler mbBidNativeHandler;
    @Nullable
    private final MBNativeHandler mbNativeHandler;

    public /* synthetic */ MintegralNativeAdModel(MBBidNativeHandler mBBidNativeHandler, MBNativeHandler mBNativeHandler, Campaign campaign, CommonAdParams commonAdParams, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : mBBidNativeHandler, (i & 2) != 0 ? null : mBNativeHandler, campaign, commonAdParams);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.q83
    public void destroy() {
        MBBidNativeHandler mBBidNativeHandler = this.mbBidNativeHandler;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.bidRelease();
        }
        MBNativeHandler mBNativeHandler = this.mbNativeHandler;
        if (mBNativeHandler != null) {
            mBNativeHandler.release();
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getAdMediaType() {
        AdMediaType adMediaType;
        if (this.campaign.getVideoLength() > 0) {
            adMediaType = AdMediaType.VIDEO;
        } else {
            adMediaType = AdMediaType.IMAGE;
        }
        return adMediaType.getType();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public View getAdvertisingDisclosureView(@Nullable Context context) {
        if (context != null) {
            return new MBAdChoice(context);
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getCallToAction() {
        String adCall = this.campaign.getAdCall();
        cr3.e(adCall, "campaign.getAdCall()");
        return adCall;
    }

    @Override // net.pubnative.mediation.adapter.model.MintegralBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getDescription() {
        return this.campaign.getAppDesc();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getIconUrl() {
        return this.campaign.getIconUrl();
    }

    @Override // net.pubnative.mediation.adapter.model.MintegralBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getPackageName() {
        String packageName = this.campaign.getPackageName();
        if (packageName == null) {
            return "";
        }
        return packageName;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getTitle() {
        return this.campaign.getAppName();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        View view;
        ViewGroup viewGroup2;
        String str = this.TAG;
        Campaign campaign = this.campaign;
        ProductionEnv.debugLog(str, "startTracking " + campaign);
        if (context != null && (view = this.mCoverView) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                int i = R$id.ad_mintegral_media_view;
                View findViewById = viewGroup2.findViewById(i);
                if (findViewById != null) {
                    cr3.e(findViewById, "findViewById<View>(R.id.ad_mintegral_media_view)");
                    viewGroup2.removeView(findViewById);
                }
                MBMediaView mBMediaView = new MBMediaView(context);
                mBMediaView.setId(i);
                mBMediaView.setNativeAd(this.campaign);
                viewGroup2.addView(mBMediaView, -1, -2);
            }
            MBBidNativeHandler mBBidNativeHandler = this.mbBidNativeHandler;
            if (mBBidNativeHandler != null) {
                mBBidNativeHandler.registerView(viewGroup, this.campaign);
            }
            MBNativeHandler mBNativeHandler = this.mbNativeHandler;
            if (mBNativeHandler != null) {
                mBNativeHandler.registerView(viewGroup, this.campaign);
            }
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void stopTracking() {
        ViewParent viewParent;
        View findViewById;
        super.stopTracking();
        View view = this.mCoverView;
        ViewGroup viewGroup = null;
        if (view != null) {
            viewParent = view.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null && (findViewById = viewGroup.findViewById(R$id.ad_mintegral_media_view)) != null) {
            cr3.e(findViewById, "findViewById<View>(R.id.ad_mintegral_media_view)");
            viewGroup.removeView(findViewById);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralNativeAdModel(@Nullable MBBidNativeHandler mBBidNativeHandler, @Nullable MBNativeHandler mBNativeHandler, @NotNull Campaign campaign, @NotNull CommonAdParams commonAdParams) {
        super(commonAdParams);
        cr3.f(campaign, "campaign");
        cr3.f(commonAdParams, "commonAdParams");
        this.mbBidNativeHandler = mBBidNativeHandler;
        this.mbNativeHandler = mBNativeHandler;
        this.campaign = campaign;
        this.TAG = w52.a("MintegralBannerAdModel");
    }
}
