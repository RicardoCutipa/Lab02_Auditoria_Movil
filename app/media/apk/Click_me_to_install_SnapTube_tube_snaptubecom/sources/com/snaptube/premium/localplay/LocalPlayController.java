package com.snaptube.premium.localplay;

import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.lifecycle.LiveData;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import o.cr3;
import o.cz4;
import o.hc7;
import o.yb3;
/* loaded from: classes4.dex */
public final class LocalPlayController implements yb3 {
    public final Activity a;
    public final String b;
    public final cz4 c;
    public final cz4 d;
    public final cz4 e;
    public final hc7 f;
    public final cz4 g;
    public final MediaControllerCompat.Callback h;

    public LocalPlayController(Activity activity) {
        cr3.f(activity, "activity");
        this.a = activity;
        this.b = "LocalPlayController";
        this.c = new cz4();
        this.d = new cz4();
        this.e = new cz4();
        this.f = new hc7();
        this.g = new cz4();
        this.h = new MediaControllerCompat.Callback() { // from class: com.snaptube.premium.localplay.LocalPlayController$mCallback$1
            @Override // android.support.v4.media.session.MediaControllerCompat.Callback
            public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
                cz4 cz4Var;
                cz4Var = LocalPlayController.this.d;
                cz4Var.m(mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback
            public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
                cz4 cz4Var;
                cr3.f(playbackStateCompat, RemoteConfigConstants$ResponseFieldKey.STATE);
                cz4Var = LocalPlayController.this.c;
                cz4Var.m(playbackStateCompat);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                cz4 cz4Var;
                hc7 hc7Var;
                cz4 cz4Var2;
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1287241062) {
                        if (hashCode != -965805898) {
                            if (hashCode == 1851334558 && str.equals("could_not_find_any_playable_file")) {
                                cz4Var2 = LocalPlayController.this.g;
                                cz4Var2.p(Boolean.TRUE);
                            }
                        } else if (str.equals("first_frame_rendered")) {
                            hc7Var = LocalPlayController.this.f;
                            hc7Var.p(Boolean.TRUE);
                        }
                    } else if (str.equals("update_playlist_queue")) {
                        cz4Var = LocalPlayController.this.e;
                        cz4Var.p(Boolean.TRUE);
                    }
                }
            }
        };
    }

    @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
    public void a(MediaControllerCompat mediaControllerCompat) {
        MediaSessionCompat.Token sessionToken;
        if (mediaControllerCompat != null && (sessionToken = mediaControllerCompat.getSessionToken()) != null) {
            ProductionEnv.d(this.b, "LocalPlayerController onConnectToPlayerService ");
            o(sessionToken);
        }
    }

    @Override // o.yb3
    public LiveData b() {
        return this.f;
    }

    @Override // o.yb3
    public void c(Uri uri) {
        cr3.f(uri, "uri");
        MediaControllerCompat.TransportControls p = p();
        if (p != null) {
            p.playFromUri(uri, new Bundle());
        }
    }

    @Override // o.yb3
    public void d(String str, Bundle bundle) {
        cr3.f(str, "mediaId");
        MediaControllerCompat.TransportControls p = p();
        if (p != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            p.playFromMediaId(str, bundle);
        }
    }

    @Override // o.yb3
    public void e(PlaySpeed playSpeed) {
        MediaControllerCompat.TransportControls transportControls;
        cr3.f(playSpeed, "playSpeed");
        MediaControllerCompat mediaController = getMediaController();
        if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
            transportControls.setPlaybackSpeed(playSpeed.getSpeed());
        }
    }

    @Override // o.yb3
    public LiveData f() {
        return this.e;
    }

    @Override // o.yb3
    public void g() {
        PlaybackStateCompat playbackStateCompat;
        MediaControllerCompat.TransportControls p = p();
        if (p == null) {
            return;
        }
        MediaControllerCompat mediaController = getMediaController();
        if (mediaController != null) {
            playbackStateCompat = mediaController.getPlaybackState();
        } else {
            playbackStateCompat = null;
        }
        if (playbackStateCompat == null) {
            return;
        }
        int state = playbackStateCompat.getState();
        if (state != 0 && state != 1 && state != 2) {
            if (state != 3 && state != 6) {
                String str = this.b;
                int state2 = playbackStateCompat.getState();
                ProductionEnv.d(str, "onClick with state " + state2);
                return;
            }
            p.pause();
            return;
        }
        p.play();
    }

    @Override // o.yb3
    public MediaControllerCompat getMediaController() {
        return MediaControllerCompat.getMediaController(this.a);
    }

    @Override // o.yb3
    public LiveData getMetadata() {
        return this.d;
    }

    @Override // o.yb3
    public LiveData getPlaybackState() {
        return this.c;
    }

    @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
    public void h() {
        MediaControllerCompat mediaController = getMediaController();
        if (mediaController != null) {
            mediaController.unregisterCallback(this.h);
        }
    }

    @Override // o.yb3
    public LiveData i() {
        return this.g;
    }

    public final void o(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat;
        try {
            mediaControllerCompat = new MediaControllerCompat(this.a, token);
        } catch (RemoteException e) {
            e.printStackTrace();
            mediaControllerCompat = null;
        }
        if (mediaControllerCompat == null) {
            return;
        }
        MediaControllerCompat.setMediaController(this.a, mediaControllerCompat);
        mediaControllerCompat.registerCallback(this.h);
        this.d.m(mediaControllerCompat.getMetadata());
        this.c.m(mediaControllerCompat.getPlaybackState());
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        PlayerService.b bVar;
        PlayerService a;
        MediaSessionCompat.Token n;
        if (iBinder instanceof PlayerService.b) {
            bVar = (PlayerService.b) iBinder;
        } else {
            bVar = null;
        }
        if (bVar != null && (a = bVar.a()) != null && (n = a.n(PlayerType.LOCAL)) != null) {
            o(n);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        MediaControllerCompat mediaController = getMediaController();
        if (mediaController != null) {
            mediaController.unregisterCallback(this.h);
        }
    }

    public final MediaControllerCompat.TransportControls p() {
        MediaControllerCompat mediaController = getMediaController();
        if (mediaController != null) {
            return mediaController.getTransportControls();
        }
        return null;
    }

    @Override // o.yb3
    public void pause() {
        MediaControllerCompat.TransportControls p = p();
        if (p != null) {
            p.pause();
        }
    }

    @Override // o.yb3
    public void play() {
        MediaControllerCompat.TransportControls p = p();
        if (p != null) {
            p.play();
        }
    }

    @Override // o.yb3
    public void seekTo(long j) {
        MediaControllerCompat.TransportControls p = p();
        if (p != null) {
            p.seekTo(j);
        }
    }
}
