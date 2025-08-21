package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public final class ade implements aej {
    private final cn a;
    private final SurfaceView b;
    private final sc c;
    private final FrameLayout d;
    private final ViewGroup e;
    private final Context f;
    private final List<VideoAdPlayer.VideoAdPlayerCallback> g;
    private final adg h;
    private final adi i;
    private adh j;
    private boolean k;

    public ade(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, ax.a(context, new cl(context), new ri()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : this.g) {
            videoAdPlayerCallback.onError();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aej
    public final void a() {
        this.d.setVisibility(0);
        this.b.setVisibility(0);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.g.add(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aej
    public final void b() {
        this.d.setVisibility(8);
        this.b.setVisibility(4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aej
    public final void c() {
        this.a.b(this.h);
        this.a.b(this.i);
        this.a.c();
        this.e.removeView(this.d);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        if ((this.a.a() != 2 && this.a.a() != 3) || this.a.d() <= 0) {
            return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        }
        return new VideoProgressUpdate(this.a.g(), this.a.d());
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    public final int getVolume() {
        return 100;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void loadAd(String str) {
        ln a;
        this.a.a(false);
        cn cnVar = this.a;
        cnVar.a(cnVar.e(), 0L);
        Context context = this.f;
        sx sxVar = new sx(context, vf.a(context, vf.a(context, "IMA SDK ExoPlayer")));
        Uri parse = Uri.parse(str);
        int b = vf.b(parse);
        if (b != 0) {
            if (b != 2) {
                if (b == 3) {
                    a = new mn(sxVar, new aer()).a(parse);
                } else {
                    StringBuilder sb = new StringBuilder(29);
                    sb.append("Unsupported type: ");
                    sb.append(b);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                a = new py(sxVar).a(parse);
            }
        } else {
            a = new od(sxVar).a(parse);
        }
        this.a.a(a);
        this.j = adh.LOADED;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void pauseAd() {
        this.j = adh.PAUSED;
        this.a.b(false);
        for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : this.g) {
            videoAdPlayerCallback.onPause();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void playAd() {
        int ordinal = this.j.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    String valueOf = String.valueOf(this.j);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 53);
                    sb.append("Ignoring call to playAd during invalid player state: ");
                    sb.append(valueOf);
                    Log.w("IMA SDK", sb.toString());
                    return;
                }
                for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : this.g) {
                    videoAdPlayerCallback.onResume();
                }
            } else {
                return;
            }
        } else {
            for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback2 : this.g) {
                videoAdPlayerCallback2.onPlay();
            }
            this.a.a(this.b.getHolder());
        }
        this.j = adh.PLAYING;
        if (this.k) {
            this.a.b(true);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.g.remove(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void resumeAd() {
        playAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void stopAd() {
        this.j = adh.IDLE;
        this.a.a(false);
        this.a.a((Surface) null);
    }

    private ade(Context context, ViewGroup viewGroup, cn cnVar) {
        this.f = context;
        this.e = viewGroup;
        this.a = cnVar;
        new Handler();
        this.g = new ArrayList(1);
        adg adgVar = new adg(this);
        this.h = adgVar;
        adi adiVar = new adi(this);
        this.i = adiVar;
        cnVar.a(adgVar);
        cnVar.a(adiVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        sc scVar = new sc(context);
        this.c = scVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        scVar.setLayoutParams(layoutParams);
        this.j = adh.IDLE;
        SurfaceView surfaceView = new SurfaceView(context);
        this.b = surfaceView;
        surfaceView.setZOrderMediaOverlay(true);
        surfaceView.getHolder().addCallback(new adf(this));
        scVar.addView(surfaceView);
        frameLayout.addView(scVar);
        viewGroup.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
    }
}
