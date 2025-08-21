package com.snaptube.premium.playback.feed;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.vu2;
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003 \u0005*\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00010\u00012\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lcom/wandoujia/em/common/protomodel/Card;", "kotlin.jvm.PlatformType", "it", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class FeedPlaybackViewModel$fetchNextVideo$2 extends Lambda implements vu2 {
    final /* synthetic */ int $position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlaybackViewModel$fetchNextVideo$2(int i) {
        super(1);
        this.$position = i;
    }

    @Override // o.vu2
    public final Pair<Integer, List<Card>> invoke(ListPageResponse listPageResponse) {
        Integer valueOf = Integer.valueOf(this.$position);
        List<Card> list = listPageResponse.card;
        cr3.e(list, "it.card");
        return new Pair<>(valueOf, list);
    }
}
