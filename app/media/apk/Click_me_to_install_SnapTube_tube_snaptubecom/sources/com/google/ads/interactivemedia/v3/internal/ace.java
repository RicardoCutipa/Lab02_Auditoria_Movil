package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.api.player.VolumeProvider;
/* loaded from: classes2.dex */
public final class ace implements VideoAdPlayer.VideoAdPlayerCallback, aei {
    private final aeb a;
    private final String b;
    private final acg c;
    private final VolumeProvider d;
    private boolean e = false;

    public ace(aeb aebVar, String str, acg acgVar, VolumeProvider volumeProvider) {
        this.a = aebVar;
        this.b = str;
        this.c = acgVar;
        this.d = volumeProvider;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aei
    public final void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate == null || videoProgressUpdate.getDuration() <= 0.0f) {
            return;
        }
        if (!this.e && videoProgressUpdate.getCurrentTime() > 0.0f) {
            a(adr.start, com.google.ads.interactivemedia.v3.impl.data.ah.builder().volumePercentage(this.d.getVolume()).build());
            this.e = true;
        }
        a(adr.timeupdate, videoProgressUpdate);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onBuffering() {
        a(adr.waiting, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onEnded() {
        a(adr.end, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onError() {
        a(adr.error, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onLoaded() {
        a(adr.loaded, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onPause() {
        this.c.c();
        a(adr.pause, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onPlay() {
        this.e = false;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onResume() {
        this.c.b();
        a(adr.play, null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public final void onVolumeChanged(int i) {
        a(adr.volumeChange, com.google.ads.interactivemedia.v3.impl.data.ah.builder().volumePercentage(i).build());
    }

    private final void a(adr adrVar, Object obj) {
        this.a.b(new ado(adq.videoDisplay, adrVar, this.b, obj));
    }
}
