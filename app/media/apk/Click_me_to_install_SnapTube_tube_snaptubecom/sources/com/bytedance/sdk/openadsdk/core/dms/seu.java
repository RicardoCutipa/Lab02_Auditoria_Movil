package com.bytedance.sdk.openadsdk.core.dms;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
/* loaded from: classes.dex */
public class seu extends oIF {
    private boolean bTk;
    @NonNull
    private final MediaEvents oA;

    public seu(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.oA = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.oIF
    public void EW(boolean z, float f) {
        if (z) {
            this.Zd = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.Zd = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        EW(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.oIF
    public void NP(int i) {
        float f;
        if (!EW()) {
            return;
        }
        switch (i) {
            case 0:
                this.oA.pause();
                return;
            case 1:
                this.oA.resume();
                return;
            case 2:
            case 14:
                this.oA.skipped();
                return;
            case 3:
            default:
                return;
            case 4:
                this.oA.bufferStart();
                return;
            case 5:
                this.oA.bufferFinish();
                return;
            case 6:
                this.oA.firstQuartile();
                return;
            case 7:
                this.oA.midpoint();
                return;
            case 8:
                this.oA.thirdQuartile();
                return;
            case 9:
                this.oA.complete();
                return;
            case 10:
                this.oA.playerStateChange(PlayerState.FULLSCREEN);
                return;
            case 11:
                this.oA.playerStateChange(PlayerState.NORMAL);
                return;
            case 12:
                MediaEvents mediaEvents = this.oA;
                if (this.bTk) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                mediaEvents.volumeChange(f);
                return;
            case 13:
                this.oA.adUserInteraction(InteractionType.CLICK);
                return;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.oIF
    public void EW(float f, boolean z) {
        if (EW()) {
            this.oA.start(f, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.oIF
    public void EW(boolean z) {
        this.bTk = z;
        NP(12);
    }
}
