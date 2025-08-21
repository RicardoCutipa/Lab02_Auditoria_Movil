package com.snaptube.premium.playback;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.musicPlayer.MediaNotificationManager;
import com.snaptube.player_guide.f;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.receiver.OnlineVideoMediaButtonReceiver;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import o.d88;
import o.de3;
import o.ee3;
import o.ho4;
import o.i14;
import o.j24;
import o.jn4;
import o.k65;
import o.ln4;
import o.mn4;
import o.nf1;
import o.pc3;
import o.qf7;
import o.tu2;
import o.yn5;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001U\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001>B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010$\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010\u0013J\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b1\u0010\u0013J!\u00105\u001a\u00020\u000f2\u0006\u00103\u001a\u0002022\b\b\u0002\u00104\u001a\u00020\u001cH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u001c2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010\u0013J\u0019\u0010;\u001a\u00020\u000f2\b\b\u0002\u0010:\u001a\u00020\u001cH\u0002¢\u0006\u0004\b;\u0010\u001fJ\u000f\u0010<\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010\u0013J\u000f\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u0004\u0018\u00010Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010`\u001a\u0004\u0018\u00010]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter;", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "Lo/pc3;", "", "Landroidx/lifecycle/g;", "Lcom/snaptube/premium/service/PlayerService;", NotificationCompat.CATEGORY_SERVICE, "Lo/k65;", "bitmapCache", "Lcom/snaptube/premium/service/playback/PlayerType;", "playerType", "<init>", "(Lcom/snaptube/premium/service/PlayerService;Lo/k65;Lcom/snaptube/premium/service/playback/PlayerType;)V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "K", "(Landroid/content/Intent;)V", "onPlay", "()V", "onPause", "onSkipToNext", "onSkipToPrevious", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "N", "()Landroid/support/v4/media/session/MediaSessionCompat$Token;", "onStop", "U", "", "position", "onSeekTo", "(J)V", "", "action", "Landroid/os/Bundle;", "extras", "onCustomAction", "(Ljava/lang/String;Landroid/os/Bundle;)V", "O", "Lo/j24;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "Lo/ho4;", "mediaSessionMediator", o.a, "(Lo/ho4;)V", "S", "", RemoteConfigConstants$ResponseFieldKey.STATE, NotificationCompat.CATEGORY_PROGRESS, "X", "(IJ)V", "t", "(I)J", "T", IntentUtil.DURATION, "W", CampaignEx.JSON_KEY_AD_R, "V", "a", "Lcom/snaptube/premium/service/PlayerService;", "b", "Lo/k65;", com.snaptube.player_guide.c.a, "Lcom/snaptube/premium/service/playback/PlayerType;", "Landroid/support/v4/media/session/MediaSessionCompat;", "d", "Landroid/support/v4/media/session/MediaSessionCompat;", "mediaSession", "e", "Lo/ho4;", "sessionMediator", "", f.c, "Z", "notificationClosedByUser", "Lcom/snaptube/musicPlayer/MediaNotificationManager;", "g", "Lo/i14;", "s", "()Lcom/snaptube/musicPlayer/MediaNotificationManager;", "notificationManager", "com/snaptube/premium/playback/OnlineVideoPlaybackAdapter$b", h.a, "Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter$b;", "playbackCallback", "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "C", "()Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "playingVideoPlayInfo", "Lo/qf7;", SnapAdConstants.KEY_Y, "()Lo/qf7;", "playerManager", "i", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class OnlineVideoPlaybackAdapter extends MediaSessionCompat.Callback implements pc3, g {
    public static final a i = new a(null);
    public final PlayerService a;
    public final k65 b;
    public final PlayerType c;
    public MediaSessionCompat d;
    public ho4 e;
    public boolean f;
    public final i14 g;
    public final b h;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ee3 {
        public b() {
        }

        @Override // o.ee3
        public void a(int i, int i2) {
        }

        @Override // o.ee3
        public void b() {
            OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 2, 0L, 2, null);
        }

        @Override // o.ee3
        public void e(ExoPlaybackException exoPlaybackException) {
            OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 7, 0L, 2, null);
        }

        @Override // o.ee3
        public void i(boolean z, int i) {
            String name = OnlineVideoPlaybackAdapter.this.c.name();
            ProductionEnv.d(name, "onPlayStateChanged: " + z + ", " + i);
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 10001) {
                            OnlineVideoPlaybackAdapter.this.V();
                            return;
                        }
                        return;
                    }
                    OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 2, 0L, 2, null);
                    return;
                } else if (z) {
                    OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 3, 0L, 2, null);
                    OnlineVideoPlaybackAdapter.this.V();
                    return;
                } else {
                    OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 2, 0L, 2, null);
                    return;
                }
            }
            if (z) {
                OnlineVideoPlaybackAdapter.Z(OnlineVideoPlaybackAdapter.this, 6, 0L, 2, null);
            }
            OnlineVideoPlaybackAdapter.this.T();
        }

        @Override // o.ee3
        public void j(int i, long j) {
            qf7 y = OnlineVideoPlaybackAdapter.this.y();
            if (y != null && y.p()) {
                OnlineVideoPlaybackAdapter.this.X(3, j);
            }
        }

        @Override // o.ee3
        public /* synthetic */ void onRenderedFirstFrame() {
            de3.b(this);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends mn4 {
        public final /* synthetic */ String e;
        public final /* synthetic */ OnlineVideoPlaybackAdapter f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, OnlineVideoPlaybackAdapter onlineVideoPlaybackAdapter) {
            super(str);
            this.e = str;
            this.f = onlineVideoPlaybackAdapter;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Bitmap bitmap, d88 d88Var) {
            cr3.f(bitmap, "resource");
            try {
                this.f.b.a(this.e, bitmap);
            } catch (Exception e) {
                ProductionEnv.logException("LruCacheException", e);
            }
        }
    }

    public OnlineVideoPlaybackAdapter(PlayerService playerService, k65 k65Var, PlayerType playerType) {
        cr3.f(playerService, NotificationCompat.CATEGORY_SERVICE);
        cr3.f(k65Var, "bitmapCache");
        cr3.f(playerType, "playerType");
        this.a = playerService;
        this.b = k65Var;
        this.c = playerType;
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.OnlineVideoPlaybackAdapter$notificationManager$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final MediaNotificationManager invoke() {
                PlayerService playerService2;
                playerService2 = OnlineVideoPlaybackAdapter.this.a;
                return new MediaNotificationManager(playerService2, OnlineVideoPlaybackAdapter.this.c, OnlineVideoPlaybackAdapter.this.b);
            }
        });
        playerService.getLifecycle().a(this);
        S();
        this.h = new b();
    }

    public static /* synthetic */ void Z(OnlineVideoPlaybackAdapter onlineVideoPlaybackAdapter, int i2, long j, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j = -1;
        }
        onlineVideoPlaybackAdapter.X(i2, j);
    }

    private final void r() {
        qf7 y = y();
        if (y != null) {
            y.U(true);
        }
        Z(this, 0, 0L, 2, null);
        qf7 y2 = y();
        if (y2 != null) {
            y2.I(this.h);
        }
        s().K();
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setActive(false);
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat2 = null;
        }
        mediaSessionCompat2.release();
        this.e = null;
    }

    public final VideoPlayInfo C() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            return ho4Var.q();
        }
        return null;
    }

    @Override // o.pc3
    public void K(Intent intent) {
        cr3.f(intent, "intent");
    }

    public MediaSessionCompat.Token N() {
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mediaSession");
            mediaSessionCompat = null;
        }
        return mediaSessionCompat.getSessionToken();
    }

    @Override // o.pc3
    public void O() {
        s().K();
    }

    public final void S() {
        MediaSessionCompat mediaSessionCompat = null;
        MediaSessionCompat mediaSessionCompat2 = new MediaSessionCompat(this.a, this.c.name(), new ComponentName(this.a, OnlineVideoMediaButtonReceiver.class), null);
        this.d = mediaSessionCompat2;
        mediaSessionCompat2.setCallback(this);
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat3 = null;
        }
        mediaSessionCompat3.setFlags(3);
        Intent intent = new Intent(this.a, ExploreActivity.class);
        intent.setPackage(PhoenixApplication.y().getPackageName());
        if (ExploreActivity.G) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(268435456);
        }
        PendingIntent d = yn5.d(this.a, 99, intent, 268435456);
        MediaSessionCompat mediaSessionCompat4 = this.d;
        if (mediaSessionCompat4 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat4 = null;
        }
        mediaSessionCompat4.setSessionActivity(d);
        MediaSessionCompat mediaSessionCompat5 = this.d;
        if (mediaSessionCompat5 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat5 = null;
        }
        mediaSessionCompat5.setExtras(new Bundle());
        MediaSessionCompat mediaSessionCompat6 = this.d;
        if (mediaSessionCompat6 == null) {
            cr3.w("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat6;
        }
        mediaSessionCompat.setActive(true);
    }

    public final void T() {
        String str;
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo C = C();
        if (C != null && (videoDetailInfo = C.videoDetailInfo) != null) {
            str = videoDetailInfo.q;
        } else {
            str = null;
        }
        if (str == null || this.b.b(str) != null) {
            return;
        }
        ln4.a.c(this.a, str, new c(str, this));
    }

    @Override // o.pc3
    public void U() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.U();
        }
    }

    public final void V() {
        Long l;
        String str;
        String str2;
        Long l2;
        long j;
        String str3;
        VideoDetailInfo videoDetailInfo;
        VideoDetailInfo videoDetailInfo2;
        MediaMetadataCompat metadata;
        MediaMetadataCompat metadata2;
        MediaMetadataCompat metadata3;
        MediaSessionCompat mediaSessionCompat = this.d;
        String str4 = null;
        if (mediaSessionCompat == null) {
            cr3.w("mediaSession");
            mediaSessionCompat = null;
        }
        MediaControllerCompat controller = mediaSessionCompat.getController();
        if (controller != null && (metadata3 = controller.getMetadata()) != null) {
            l = Long.valueOf(metadata3.getLong(MediaMetadataCompat.METADATA_KEY_DURATION));
        } else {
            l = null;
        }
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat2 = null;
        }
        MediaControllerCompat controller2 = mediaSessionCompat2.getController();
        if (controller2 != null && (metadata2 = controller2.getMetadata()) != null) {
            str = metadata2.getString(MediaMetadataCompat.METADATA_KEY_TITLE);
        } else {
            str = null;
        }
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat3 = null;
        }
        MediaControllerCompat controller3 = mediaSessionCompat3.getController();
        if (controller3 != null && (metadata = controller3.getMetadata()) != null) {
            str2 = metadata.getString(MediaMetadataCompat.METADATA_KEY_ARTIST);
        } else {
            str2 = null;
        }
        qf7 y = y();
        if (y != null) {
            l2 = Long.valueOf(y.m());
        } else {
            l2 = null;
        }
        if (cr3.a(l, l2)) {
            VideoPlayInfo C = C();
            if (C != null && (videoDetailInfo2 = C.videoDetailInfo) != null) {
                str3 = videoDetailInfo2.k;
            } else {
                str3 = null;
            }
            if (cr3.a(str2, str3)) {
                VideoPlayInfo C2 = C();
                if (C2 != null && (videoDetailInfo = C2.videoDetailInfo) != null) {
                    str4 = videoDetailInfo.l;
                }
                if (cr3.a(str, str4)) {
                    return;
                }
            }
        }
        qf7 y2 = y();
        if (y2 != null) {
            j = y2.m();
        } else {
            j = -1;
        }
        W(j);
        T();
    }

    public final void W(long j) {
        VideoDetailInfo videoDetailInfo;
        MediaMetadataCompat metadata;
        VideoPlayInfo C = C();
        if (C != null && (videoDetailInfo = C.videoDetailInfo) != null) {
            MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
            builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, videoDetailInfo.l);
            builder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, jn4.f(videoDetailInfo.k));
            builder.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, videoDetailInfo.q);
            builder.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, videoDetailInfo.n);
            if (j <= 0) {
                j = 0;
            }
            ProductionEnv.d(this.c.name(), "updateMetadata: duration: " + j);
            MediaSessionCompat mediaSessionCompat = null;
            if (j > 0) {
                builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j);
            } else {
                MediaSessionCompat mediaSessionCompat2 = this.d;
                if (mediaSessionCompat2 == null) {
                    cr3.w("mediaSession");
                    mediaSessionCompat2 = null;
                }
                MediaControllerCompat controller = mediaSessionCompat2.getController();
                if (controller != null && (metadata = controller.getMetadata()) != null) {
                    cr3.e(metadata, TtmlNode.TAG_METADATA);
                    builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, metadata.getLong(MediaMetadataCompat.METADATA_KEY_DURATION));
                }
            }
            MediaSessionCompat mediaSessionCompat3 = this.d;
            if (mediaSessionCompat3 == null) {
                cr3.w("mediaSession");
                mediaSessionCompat3 = null;
            }
            mediaSessionCompat3.setMetadata(builder.build());
            MediaSessionCompat mediaSessionCompat4 = this.d;
            if (mediaSessionCompat4 == null) {
                cr3.w("mediaSession");
                mediaSessionCompat4 = null;
            }
            if (!mediaSessionCompat4.isActive()) {
                MediaSessionCompat mediaSessionCompat5 = this.d;
                if (mediaSessionCompat5 == null) {
                    cr3.w("mediaSession");
                } else {
                    mediaSessionCompat = mediaSessionCompat5;
                }
                mediaSessionCompat.setActive(true);
            }
        }
    }

    public final void X(int i2, long j) {
        String str;
        VideoDetailInfo videoDetailInfo;
        if (C() == null) {
            return;
        }
        if (this.f && i2 == 2) {
            return;
        }
        this.f = false;
        if (i2 != 0) {
            if (i2 == 2 || i2 == 3) {
                s().G();
            }
        } else {
            s().K();
        }
        if (j <= 0) {
            qf7 y = y();
            if (y != null) {
                j = y.l();
            } else {
                j = 0;
            }
        }
        PlaybackStateCompat.Builder builder = new PlaybackStateCompat.Builder();
        builder.setState(i2, j, 1.0f);
        builder.setActions(t(i2));
        Bundle bundle = new Bundle();
        VideoPlayInfo C = C();
        MediaSessionCompat mediaSessionCompat = null;
        if (C != null && (videoDetailInfo = C.videoDetailInfo) != null) {
            str = videoDetailInfo.n;
        } else {
            str = null;
        }
        bundle.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, str);
        bundle.putBoolean("is_online_play", true);
        builder.setExtras(bundle);
        PlaybackStateCompat build = builder.build();
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat2;
        }
        mediaSessionCompat.setPlaybackState(build);
    }

    public final void o(ho4 ho4Var) {
        cr3.f(ho4Var, "mediaSessionMediator");
        ho4 ho4Var2 = this.e;
        if (ho4Var2 != null) {
            if (ho4Var2 != null) {
                ho4Var2.onStop();
            }
            qf7 y = y();
            if (y != null) {
                y.U(true);
            }
            qf7 y2 = y();
            if (y2 != null) {
                y2.I(this.h);
            }
            s().K();
        }
        this.e = ho4Var;
        qf7 y3 = y();
        if (y3 != null) {
            y3.i(this.h);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onCustomAction(String str, Bundle bundle) {
        if (cr3.a(str, "action_close")) {
            this.f = true;
            O();
            qf7 y = y();
            if (y != null) {
                y.F();
            }
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPause() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.onPause();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPlay() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.onPlay();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSeekTo(long j) {
        qf7 y = y();
        if (y != null) {
            y.L(j);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToNext() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.onSkipToNext();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToPrevious() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.onSkipToPrevious();
        }
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY) {
            r();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onStop() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            ho4Var.onStop();
        }
        qf7 y = y();
        if (y != null) {
            y.I(this.h);
        }
        s().K();
    }

    public final MediaNotificationManager s() {
        return (MediaNotificationManager) this.g.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
        if (r1.length() != 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long t(int r7) {
        /*
            r6 = this;
            o.qf7 r0 = r6.y()
            r1 = 0
            if (r0 == 0) goto Lc
            o.pe3 r0 = r0.q()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r2 = 4
            if (r0 != 0) goto L12
            return r2
        L12:
            r0 = 3
            if (r7 != r0) goto L17
            r2 = 6
        L17:
            o.ho4 r7 = r6.e
            r0 = 1
            if (r7 == 0) goto L23
            boolean r7 = r7.Q()
            if (r7 != r0) goto L23
            goto L35
        L23:
            com.snaptube.exoplayer.impl.VideoPlayInfo r7 = r6.C()
            if (r7 == 0) goto L2d
            java.lang.String r1 = r7.getHistoryId()
        L2d:
            if (r1 == 0) goto L35
            int r7 = r1.length()
            if (r7 != 0) goto L38
        L35:
            r4 = 16
            long r2 = r2 | r4
        L38:
            o.ho4 r7 = r6.e
            if (r7 == 0) goto L45
            boolean r7 = r7.A()
            if (r7 != r0) goto L45
            r4 = 32
            long r2 = r2 | r4
        L45:
            o.qf7 r7 = r6.y()
            if (r7 == 0) goto L5a
            o.pe3 r7 = r7.q()
            if (r7 == 0) goto L5a
            boolean r7 = r7.isCurrentWindowSeekable()
            if (r7 != r0) goto L5a
            r0 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r0
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.OnlineVideoPlaybackAdapter.t(int):long");
    }

    public final qf7 y() {
        ho4 ho4Var = this.e;
        if (ho4Var != null) {
            return ho4Var.z();
        }
        return null;
    }
}
