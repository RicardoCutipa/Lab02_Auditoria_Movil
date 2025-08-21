package com.google.ads.interactivemedia.v3.api.player;

import java.util.HashMap;
import java.util.List;
/* loaded from: classes2.dex */
public interface VideoStreamPlayer extends ContentProgressProvider, VolumeProvider {

    /* loaded from: classes2.dex */
    public interface VideoStreamPlayerCallback {
        void onUserTextReceived(String str);

        void onVolumeChanged(int i);
    }

    void addCallback(VideoStreamPlayerCallback videoStreamPlayerCallback);

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    int getVolume();

    void loadUrl(String str, List<HashMap<String, String>> list);

    void onAdBreakEnded();

    void onAdBreakStarted();

    void onAdPeriodEnded();

    void onAdPeriodStarted();

    void removeCallback(VideoStreamPlayerCallback videoStreamPlayerCallback);

    void seek(long j);
}
