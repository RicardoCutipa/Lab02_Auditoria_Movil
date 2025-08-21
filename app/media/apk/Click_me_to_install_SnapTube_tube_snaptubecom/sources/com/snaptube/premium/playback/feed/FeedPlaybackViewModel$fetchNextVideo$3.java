package com.snaptube.premium.playback.feed;

import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.vu2;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u000622\u0010\u0005\u001a.\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002 \u0004*\u0016\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/Pair;", "", "", "Lcom/wandoujia/em/common/protomodel/Card;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lkotlin/Pair;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class FeedPlaybackViewModel$fetchNextVideo$3 extends Lambda implements vu2 {
    final /* synthetic */ FeedPlaybackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlaybackViewModel$fetchNextVideo$3(FeedPlaybackViewModel feedPlaybackViewModel) {
        super(1);
        this.this$0 = feedPlaybackViewModel;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Pair) obj);
        return dd8.a;
    }

    public final void invoke(Pair<Integer, ? extends List<Card>> pair) {
        FeedPlaybackViewModel feedPlaybackViewModel = this.this$0;
        cr3.e(pair, "it");
        feedPlaybackViewModel.N(pair);
    }
}
