package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newreward.a.c;
import com.mbridge.msdk.newreward.a.e;
import com.mbridge.msdk.newreward.b.d;
import com.mbridge.msdk.newreward.function.d.a.b;
import com.mbridge.msdk.newreward.function.f.a;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.mediation.adapter.MintegralUtils;
import net.pubnative.mediation.request.CommonAdParams;
import o.cr3;
import o.dd8;
import o.e83;
import o.nf1;
import o.vu0;
import o.w52;
import o.xg3;
import o.ze6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lnet/pubnative/mediation/adapter/model/MintegralInterstitialAdModel;", "Lnet/pubnative/mediation/adapter/model/MintegralBaseAdModel;", "Lo/xg3;", "Lcom/mbridge/msdk/newinterstitial/out/MBNewInterstitialHandler;", "mbNewInterstitialHandler", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "mbBidNewInterstitialHandler", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "<init>", "(Lcom/mbridge/msdk/newinterstitial/out/MBNewInterstitialHandler;Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;Lnet/pubnative/mediation/request/CommonAdParams;)V", "", "interstitialHandler", "Lcom/mbridge/msdk/foundation/entity/CampaignEx;", "getCampaignExA", "(Ljava/lang/Object;)Lcom/mbridge/msdk/foundation/entity/CampaignEx;", "getCampaignExB", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "adView", "Lo/dd8;", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "getTrackActivities", "()Ljava/util/List;", "Lcom/mbridge/msdk/newinterstitial/out/MBNewInterstitialHandler;", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "", "TAG", "Ljava/lang/String;", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class MintegralInterstitialAdModel extends MintegralBaseAdModel implements xg3 {
    @NotNull
    private final String TAG;
    @Nullable
    private final MBBidNewInterstitialHandler mbBidNewInterstitialHandler;
    @Nullable
    private final MBNewInterstitialHandler mbNewInterstitialHandler;

    public /* synthetic */ MintegralInterstitialAdModel(MBNewInterstitialHandler mBNewInterstitialHandler, MBBidNewInterstitialHandler mBBidNewInterstitialHandler, CommonAdParams commonAdParams, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : mBNewInterstitialHandler, (i & 2) != 0 ? null : mBBidNewInterstitialHandler, commonAdParams);
    }

    private final CampaignEx getCampaignExA(Object obj) {
        d dVar;
        c cVar;
        e b;
        a v;
        b b2;
        List<CampaignEx> C;
        Object a = ze6.a(obj, com.snaptube.player_guide.c.a);
        if (a instanceof d) {
            dVar = (d) a;
        } else {
            dVar = null;
        }
        if (dVar == null) {
            return null;
        }
        Object a2 = ze6.a(dVar, "b");
        if (a2 instanceof c) {
            cVar = (c) a2;
        } else {
            cVar = null;
        }
        if (cVar == null || (b = cVar.b()) == null || (v = b.v()) == null || (b2 = v.b()) == null || (C = b2.C()) == null) {
            return null;
        }
        cr3.e(C, "C()");
        return (CampaignEx) CollectionsKt___CollectionsKt.a0(C);
    }

    private final CampaignEx getCampaignExB(Object obj) {
        com.mbridge.msdk.reward.b.a aVar;
        List list;
        Object a = ze6.a(obj, "a");
        if (a instanceof com.mbridge.msdk.reward.b.a) {
            aVar = (com.mbridge.msdk.reward.b.a) a;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            for (String str : vu0.m("M", "Z", "aa")) {
                Object a2 = ze6.a(aVar, str);
                if (a2 instanceof List) {
                    list = (List) a2;
                } else {
                    list = null;
                }
                if (list != null && (!list.isEmpty())) {
                    return (CampaignEx) list.get(0);
                }
            }
        }
        return null;
    }

    @Override // net.pubnative.mediation.adapter.model.MintegralBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // o.xg3
    @NotNull
    public List<Class<? extends Activity>> getTrackActivities() {
        return vu0.m(MBRewardVideoActivity.class, MBCommonActivity.class);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.mbNewInterstitialHandler;
        if (mBNewInterstitialHandler != null && mBNewInterstitialHandler.isReady()) {
            ProductionEnv.debugLog(this.TAG, "normal interstitial ad resource is ready, then to show Ad.");
            this.mbNewInterstitialHandler.show();
            return;
        }
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.mbBidNewInterstitialHandler;
        if (mBBidNewInterstitialHandler != null && mBBidNewInterstitialHandler.isBidReady()) {
            ProductionEnv.debugLog(this.TAG, "bidding interstitial ad resource is ready, then to show Ad.");
            this.mbBidNewInterstitialHandler.showFromBid();
            return;
        }
        String adPos = getCommonAdParams().getAdPos();
        String adPlacementId = getCommonAdParams().getAdPlacementId();
        ProductionEnv.logException("AdShowException", new Throwable(adPos + " " + adPlacementId + " mintegral interstitial ad is not ready to show."));
        putExtras("arg1", "AdShowException mintegral interstitial ad is not ready to show.");
        invokeOnAdClose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MintegralInterstitialAdModel(@Nullable MBNewInterstitialHandler mBNewInterstitialHandler, @Nullable MBBidNewInterstitialHandler mBBidNewInterstitialHandler, @NotNull CommonAdParams commonAdParams) {
        super(commonAdParams);
        Object m508constructorimpl;
        CampaignEx campaignExB;
        dd8 dd8Var;
        cr3.f(commonAdParams, "commonAdParams");
        this.mbNewInterstitialHandler = mBNewInterstitialHandler;
        this.mbBidNewInterstitialHandler = mBBidNewInterstitialHandler;
        this.TAG = w52.a("MintegralInterAdModel");
        mBNewInterstitialHandler = mBBidNewInterstitialHandler != 0 ? mBBidNewInterstitialHandler : mBNewInterstitialHandler;
        if (mBNewInterstitialHandler != null) {
            try {
                Result.a aVar = Result.Companion;
                Object a = ze6.a(mBNewInterstitialHandler, "d");
                cr3.d(a, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) a).booleanValue()) {
                    campaignExB = getCampaignExA(mBNewInterstitialHandler);
                } else {
                    campaignExB = getCampaignExB(mBNewInterstitialHandler);
                }
                if (campaignExB != null) {
                    super.setCampaignEx(campaignExB);
                    MintegralUtils.INSTANCE.fillMtgMetaInfo(campaignExB, commonAdParams.getReportParams());
                    putExtras(commonAdParams.getReportParams());
                    dd8Var = dd8.a;
                } else {
                    dd8Var = null;
                }
                m508constructorimpl = Result.m508constructorimpl(dd8Var);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
            }
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl != null) {
                String adPos = commonAdParams.getAdPos();
                String adPlacementId = commonAdParams.getAdPlacementId();
                ProductionEnv.logException("ReflectException", new Throwable(adPos + " " + adPlacementId + " mintegral interstitial ad meta error, " + m511exceptionOrNullimpl + "."));
            }
            Result.m507boximpl(m508constructorimpl);
        }
    }
}
