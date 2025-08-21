package net.pubnative.mediation.request.model;

import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/pubnative/mediation/request/model/AuctionResultReceiverStub;", "Lnet/pubnative/mediation/request/model/AuctionResultReceiver;", "<init>", "()V", "", "highestPriceOfLoser", "", "loser", "Lnet/pubnative/mediation/request/model/AdSourceType;", "loserSourceType", "Lo/dd8;", "onAuctionWon", "(Ljava/lang/Float;Ljava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "winnerPrice", "winner", "winnerSourceType", "onAuctionLoss", "(FLjava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class AuctionResultReceiverStub implements AuctionResultReceiver {
    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionLoss(float f, @NotNull String str, @NotNull AdSourceType adSourceType) {
        cr3.f(str, "winner");
        cr3.f(adSourceType, "winnerSourceType");
    }

    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionWon(@Nullable Float f, @Nullable String str, @Nullable AdSourceType adSourceType) {
    }
}
