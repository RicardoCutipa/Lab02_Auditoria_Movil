package net.pubnative.mediation.request.model;

import kotlin.Metadata;
import net.pubnative.mediation.utils.AdQualityTrackingListener;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/pubnative/mediation/request/model/BaseAdModel;", "Lnet/pubnative/mediation/request/model/AuctionResultReceiver;", "Lnet/pubnative/mediation/utils/AdQualityTrackingListener;", "auctionResultReceiverDelegate", "adQualityTrackingListener", "<init>", "(Lnet/pubnative/mediation/request/model/AuctionResultReceiver;Lnet/pubnative/mediation/utils/AdQualityTrackingListener;)V", "", "highestPriceOfLoser", "", "loser", "Lnet/pubnative/mediation/request/model/AdSourceType;", "loserSourceType", "Lo/dd8;", "onAuctionWon", "(Ljava/lang/Float;Ljava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "winnerPrice", "winner", "winnerSourceType", "onAuctionLoss", "(FLjava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "onAdActivityStart", "()V", "onAdClickCallback", "Lorg/json/JSONObject;", "getAdQualityTrackingInfo", "()Lorg/json/JSONObject;", "Lnet/pubnative/mediation/request/model/AuctionResultReceiver;", "getAuctionResultReceiverDelegate", "()Lnet/pubnative/mediation/request/model/AuctionResultReceiver;", "setAuctionResultReceiverDelegate", "(Lnet/pubnative/mediation/request/model/AuctionResultReceiver;)V", "Lnet/pubnative/mediation/utils/AdQualityTrackingListener;", "getAdQualityTrackingListener", "()Lnet/pubnative/mediation/utils/AdQualityTrackingListener;", "setAdQualityTrackingListener", "(Lnet/pubnative/mediation/utils/AdQualityTrackingListener;)V", "sourceType", "Lnet/pubnative/mediation/request/model/AdSourceType;", "getSourceType", "()Lnet/pubnative/mediation/request/model/AdSourceType;", "setSourceType", "(Lnet/pubnative/mediation/request/model/AdSourceType;)V", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public abstract class BaseAdModel implements AuctionResultReceiver, AdQualityTrackingListener {
    @Nullable
    private AdQualityTrackingListener adQualityTrackingListener;
    @NotNull
    private AuctionResultReceiver auctionResultReceiverDelegate;
    @NotNull
    private AdSourceType sourceType;

    public BaseAdModel() {
        this(null, null, 3, null);
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    @Nullable
    public JSONObject getAdQualityTrackingInfo() {
        AdQualityTrackingListener adQualityTrackingListener = this.adQualityTrackingListener;
        if (adQualityTrackingListener != null) {
            return adQualityTrackingListener.getAdQualityTrackingInfo();
        }
        return null;
    }

    @Nullable
    public final AdQualityTrackingListener getAdQualityTrackingListener() {
        return this.adQualityTrackingListener;
    }

    @NotNull
    public final AuctionResultReceiver getAuctionResultReceiverDelegate() {
        return this.auctionResultReceiverDelegate;
    }

    @NotNull
    public final AdSourceType getSourceType() {
        return this.sourceType;
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    public void onAdActivityStart() {
        AdQualityTrackingListener adQualityTrackingListener = this.adQualityTrackingListener;
        if (adQualityTrackingListener != null) {
            adQualityTrackingListener.onAdActivityStart();
        }
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    public void onAdClickCallback() {
        AdQualityTrackingListener adQualityTrackingListener = this.adQualityTrackingListener;
        if (adQualityTrackingListener != null) {
            adQualityTrackingListener.onAdClickCallback();
        }
    }

    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionLoss(float f, @NotNull String str, @NotNull AdSourceType adSourceType) {
        cr3.f(str, "winner");
        cr3.f(adSourceType, "winnerSourceType");
        this.auctionResultReceiverDelegate.onAuctionLoss(f, str, adSourceType);
    }

    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionWon(@Nullable Float f, @Nullable String str, @Nullable AdSourceType adSourceType) {
        this.auctionResultReceiverDelegate.onAuctionWon(f, str, adSourceType);
    }

    public final void setAdQualityTrackingListener(@Nullable AdQualityTrackingListener adQualityTrackingListener) {
        this.adQualityTrackingListener = adQualityTrackingListener;
    }

    public final void setAuctionResultReceiverDelegate(@NotNull AuctionResultReceiver auctionResultReceiver) {
        cr3.f(auctionResultReceiver, "<set-?>");
        this.auctionResultReceiverDelegate = auctionResultReceiver;
    }

    public final void setSourceType(@NotNull AdSourceType adSourceType) {
        cr3.f(adSourceType, "<set-?>");
        this.sourceType = adSourceType;
    }

    public BaseAdModel(@NotNull AuctionResultReceiver auctionResultReceiver, @Nullable AdQualityTrackingListener adQualityTrackingListener) {
        cr3.f(auctionResultReceiver, "auctionResultReceiverDelegate");
        this.auctionResultReceiverDelegate = auctionResultReceiver;
        this.adQualityTrackingListener = adQualityTrackingListener;
        this.sourceType = AdSourceType.WATERFALL;
    }

    public /* synthetic */ BaseAdModel(AuctionResultReceiver auctionResultReceiver, AdQualityTrackingListener adQualityTrackingListener, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? new AuctionResultReceiverStub() : auctionResultReceiver, (i & 2) != 0 ? null : adQualityTrackingListener);
    }
}
