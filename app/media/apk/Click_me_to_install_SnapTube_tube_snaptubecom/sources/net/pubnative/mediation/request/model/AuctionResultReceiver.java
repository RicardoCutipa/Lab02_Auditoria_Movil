package net.pubnative.mediation.request.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/pubnative/mediation/request/model/AuctionResultReceiver;", "", "", "highestPriceOfLoser", "", "loser", "Lnet/pubnative/mediation/request/model/AdSourceType;", "loserSourceType", "Lo/dd8;", "onAuctionWon", "(Ljava/lang/Float;Ljava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "winnerPrice", "winner", "winnerSourceType", "onAuctionLoss", "(FLjava/lang/String;Lnet/pubnative/mediation/request/model/AdSourceType;)V", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public interface AuctionResultReceiver {
    void onAuctionLoss(float f, @NotNull String str, @NotNull AdSourceType adSourceType);

    void onAuctionWon(@Nullable Float f, @Nullable String str, @Nullable AdSourceType adSourceType);
}
