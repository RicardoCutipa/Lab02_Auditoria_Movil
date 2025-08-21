package com.snaptube.premium.helper;

import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.n;
import com.snaptube.premium.helper.LocalAudioPlayHelper;
import com.snaptube.videoPlayer.a;
import o.cr3;
import o.dw;
import o.en7;
import o.gt8;
import o.hz4;
import o.io2;
import o.mo2;
import o.nf1;
import o.yl4;
/* loaded from: classes4.dex */
public final class LocalAudioPlayHelper {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class PlayViewModel extends gt8 implements dw {
        public MediaControllerCompat c;
        public final hz4 a = en7.a(null);
        public final hz4 b = en7.a(null);
        public final LocalAudioPlayHelper$PlayViewModel$callback$1 d = new MediaControllerCompat.Callback() { // from class: com.snaptube.premium.helper.LocalAudioPlayHelper$PlayViewModel$callback$1
            @Override // android.support.v4.media.session.MediaControllerCompat.Callback
            public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
                hz4 hz4Var;
                String str;
                hz4Var = LocalAudioPlayHelper.PlayViewModel.this.a;
                if (mediaMetadataCompat != null) {
                    str = yl4.d(mediaMetadataCompat);
                } else {
                    str = null;
                }
                hz4Var.setValue(str);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback
            public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
                hz4 hz4Var;
                Integer num;
                hz4Var = LocalAudioPlayHelper.PlayViewModel.this.b;
                if (playbackStateCompat != null) {
                    num = Integer.valueOf(playbackStateCompat.getState());
                } else {
                    num = null;
                }
                hz4Var.setValue(num);
            }
        };

        public final MediaControllerCompat C() {
            return this.c;
        }

        public final void N(MediaControllerCompat mediaControllerCompat) {
            String str;
            hz4 hz4Var = this.a;
            MediaMetadataCompat metadata = mediaControllerCompat.getMetadata();
            Integer num = null;
            if (metadata != null) {
                str = yl4.d(metadata);
            } else {
                str = null;
            }
            hz4Var.setValue(str);
            hz4 hz4Var2 = this.b;
            PlaybackStateCompat playbackState = mediaControllerCompat.getPlaybackState();
            if (playbackState != null) {
                num = Integer.valueOf(playbackState.getState());
            }
            hz4Var2.setValue(num);
            mediaControllerCompat.registerCallback(this.d);
        }

        @Override // o.dw
        public io2 a() {
            return mo2.u(mo2.b(this.b));
        }

        @Override // o.dw
        public io2 g() {
            return mo2.u(mo2.b(this.a));
        }

        @Override // o.gt8
        public void onCleared() {
            super.onCleared();
            MediaControllerCompat mediaControllerCompat = this.c;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.unregisterCallback(this.d);
            }
        }

        public final void y(MediaControllerCompat mediaControllerCompat) {
            cr3.f(mediaControllerCompat, "controller");
            this.c = mediaControllerCompat;
            N(mediaControllerCompat);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: com.snaptube.premium.helper.LocalAudioPlayHelper$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0411a implements a.InterfaceC0467a {
            public final /* synthetic */ PlayViewModel a;

            public C0411a(PlayViewModel playViewModel) {
                this.a = playViewModel;
            }

            @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
            public void a(MediaControllerCompat mediaControllerCompat) {
                if (mediaControllerCompat != null) {
                    this.a.y(mediaControllerCompat);
                }
            }

            @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
            public void h() {
            }
        }

        public a() {
        }

        public final dw a(ComponentActivity componentActivity) {
            cr3.f(componentActivity, "activity");
            PlayViewModel playViewModel = (PlayViewModel) new n(componentActivity).a(PlayViewModel.class);
            if (playViewModel.C() == null) {
                MediaControllerCompat mediaController = MediaControllerCompat.getMediaController(componentActivity);
                if (mediaController != null) {
                    playViewModel.y(mediaController);
                } else {
                    new com.snaptube.videoPlayer.a(componentActivity, new C0411a(playViewModel)).h(componentActivity);
                }
            }
            return playViewModel;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
