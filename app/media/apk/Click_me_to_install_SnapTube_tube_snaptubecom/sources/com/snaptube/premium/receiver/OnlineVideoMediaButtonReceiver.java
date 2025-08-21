package com.snaptube.premium.receiver;

import com.snaptube.player_guide.c;
import com.snaptube.premium.service.playback.PlayerType;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/premium/receiver/OnlineVideoMediaButtonReceiver;", "Lcom/snaptube/premium/receiver/BaseMediaButtonReceiver;", "<init>", "()V", "Lcom/snaptube/premium/service/playback/PlayerType;", c.a, "()Lcom/snaptube/premium/service/playback/PlayerType;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class OnlineVideoMediaButtonReceiver extends BaseMediaButtonReceiver {
    @Override // com.snaptube.premium.receiver.BaseMediaButtonReceiver
    public PlayerType c() {
        return PlayerType.ONLINE_VIDEO;
    }
}
