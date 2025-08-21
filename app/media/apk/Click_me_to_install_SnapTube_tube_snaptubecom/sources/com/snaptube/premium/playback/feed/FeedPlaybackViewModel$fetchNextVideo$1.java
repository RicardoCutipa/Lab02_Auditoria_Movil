package com.snaptube.premium.playback.feed;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.vu2;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "invoke", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class FeedPlaybackViewModel$fetchNextVideo$1 extends Lambda implements vu2 {
    public static final FeedPlaybackViewModel$fetchNextVideo$1 INSTANCE = new FeedPlaybackViewModel$fetchNextVideo$1();

    public FeedPlaybackViewModel$fetchNextVideo$1() {
        super(1);
    }

    @Override // o.vu2
    public final Boolean invoke(ListPageResponse listPageResponse) {
        List<Card> list = listPageResponse.card;
        boolean z = false;
        if (list != null && (!list.isEmpty())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
