package com.iab.omid.library.mmadbridge.adsession.media;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.vungle.ads.internal.Constants;
/* loaded from: classes2.dex */
public enum PlayerState {
    MINIMIZED("minimized"),
    COLLAPSED("collapsed"),
    NORMAL("normal"),
    EXPANDED(SnapAdConstants.VALUE_CONTAINER_STATUS_EXPANDED),
    FULLSCREEN(Constants.TEMPLATE_TYPE_FULLSCREEN);
    
    private final String playerState;

    PlayerState(String str) {
        this.playerState = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.playerState;
    }
}
