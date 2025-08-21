package com.snaptube.premium.receiver;

import com.snaptube.premium.service.playback.PlayerType;
/* loaded from: classes4.dex */
public class MusicIntentReceiver extends BaseMediaButtonReceiver {
    @Override // com.snaptube.premium.receiver.BaseMediaButtonReceiver
    public PlayerType c() {
        return PlayerType.LOCAL;
    }
}
