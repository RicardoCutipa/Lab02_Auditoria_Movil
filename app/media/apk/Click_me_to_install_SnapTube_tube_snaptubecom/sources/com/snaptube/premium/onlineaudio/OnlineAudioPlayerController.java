package com.snaptube.premium.onlineaudio;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.musicPlayer.AudioNoisyHelper;
import com.snaptube.musicPlayer.MediaNotificationManager;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.onlineaudio.OnlineAudioPlayerController;
import com.snaptube.premium.receiver.OnlineMediaButtonReceiver;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.as7;
import o.av0;
import o.co1;
import o.cr3;
import o.d88;
import o.dd8;
import o.de3;
import o.ee3;
import o.eh5;
import o.hb9;
import o.i14;
import o.i24;
import o.jd5;
import o.jn4;
import o.k65;
import o.l31;
import o.ln4;
import o.ma8;
import o.mn4;
import o.nf1;
import o.ou6;
import o.pc3;
import o.pe3;
import o.pu2;
import o.pu6;
import o.q48;
import o.qf7;
import o.qr7;
import o.rb7;
import o.sh5;
import o.tu2;
import o.vc5;
import o.vu0;
import o.vu2;
import o.w87;
import o.wc5;
import o.wu0;
import o.xh;
import o.yh;
import o.yn5;
import o.z35;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002dhB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0010J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b$\u0010%J!\u0010)\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b0\u0010*J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0014H\u0016¢\u0006\u0004\b2\u0010%J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u0010\u0010J\u000f\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u0010\u0010J\u0017\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010\u0010J\u000f\u0010:\u001a\u00020\u000eH\u0002¢\u0006\u0004\b:\u0010\u0010J3\u0010?\u001a&\u0012\f\u0012\n\u0012\u0004\u0012\u00020=\u0018\u00010< >*\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020=\u0018\u00010<\u0018\u00010;0;H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u000e2\b\b\u0002\u0010C\u001a\u00020\u0014H\u0002¢\u0006\u0004\bD\u0010%J\u0017\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u000eH\u0002¢\u0006\u0004\bI\u0010\u0010J\u001f\u0010J\u001a\u00020\u00142\u0006\u0010F\u001a\u00020E2\u0006\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u000eH\u0002¢\u0006\u0004\bL\u0010\u0010J\u000f\u0010M\u001a\u00020\u000eH\u0002¢\u0006\u0004\bM\u0010\u0010J#\u0010Q\u001a\u00020\u000e2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010P\u001a\u00020NH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020NH\u0002¢\u0006\u0004\bS\u0010TJ\u0011\u0010U\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020N2\u0006\u0010W\u001a\u00020EH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020EH\u0002¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020=2\b\b\u0002\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020=H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u000eH\u0002¢\u0006\u0004\ba\u0010\u0010J\u0011\u0010b\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bb\u0010VJ\u000f\u0010c\u001a\u00020\u000eH\u0002¢\u0006\u0004\bc\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020=0n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010~\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u0019\u0010\u0082\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u00070\u0089\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0097\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0099\u0001"}, d2 = {"Lcom/snaptube/premium/onlineaudio/OnlineAudioPlayerController;", "Lo/pc3;", "Lo/i24;", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "", "Lcom/snaptube/premium/service/PlayerService;", NotificationCompat.CATEGORY_SERVICE, "Lo/k65;", "bitmapCache", "<init>", "(Lcom/snaptube/premium/service/PlayerService;Lo/k65;)V", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "k0", "()Landroid/support/v4/media/session/MediaSessionCompat$Token;", "Lo/dd8;", "onServiceCreated", "()V", "onServiceDestroy", "", "mediaUrl", "", "playPosition", "queryFrom", "A0", "(Ljava/lang/String;JLjava/lang/String;)V", "Landroid/content/Intent;", "intent", "K", "(Landroid/content/Intent;)V", "onPlay", "onPause", "onSkipToNext", "onSkipToPrevious", "onStop", "U", "position", "onSeekTo", "(J)V", "mediaId", "Landroid/os/Bundle;", "extras", "onPlayFromMediaId", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Landroid/net/Uri;", "uri", "onPlayFromUri", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "query", "onPlayFromSearch", "queueId", "onSkipToQueueItem", "O", "m0", "Lcom/wandoujia/base/utils/RxBus$d;", "t", "l0", "(Lcom/wandoujia/base/utils/RxBus$d;)V", "C0", "G0", "Lrx/c;", "", "Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;", "kotlin.jvm.PlatformType", "h0", "()Lrx/c;", "z0", "(Ljava/lang/String;)V", IntentUtil.DURATION, "E0", "", RemoteConfigConstants$ResponseFieldKey.STATE, "F0", "(I)V", "y0", "f0", "(IJ)J", "B0", "o0", "", "playWhenReady", "stopNotificationWhenNoPlayItem", "p0", "(ZZ)V", "x0", "(Z)V", "e0", "()Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;", "index", "n0", "(I)Z", "Z", "()I", "queueItem", "u0", "(Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;Z)V", "b0", "(Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;)J", "w0", "g0", "D0", "a", "Lcom/snaptube/premium/service/PlayerService;", "j0", "()Lcom/snaptube/premium/service/PlayerService;", "b", "Lo/k65;", "Lo/qf7;", com.snaptube.player_guide.c.a, "Lo/qf7;", "playerManager", "", "d", "Ljava/util/List;", "playingQueue", "e", "Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;", "playingItem", "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", com.snaptube.player_guide.f.c, "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "playingVideoPlayInfo", "Lo/qr7;", "g", "Lo/qr7;", "eventSubscription", h.a, "progressUpdateSubscription", "Landroid/support/v4/media/session/MediaSessionCompat;", "i", "Landroid/support/v4/media/session/MediaSessionCompat;", "mediaSession", "Lcom/snaptube/musicPlayer/MediaNotificationManager;", "j", "Lo/i14;", "d0", "()Lcom/snaptube/musicPlayer/MediaNotificationManager;", "mMediaNotificationManager", "Lcom/snaptube/premium/onlineaudio/OnlineAudioPlayerController$b;", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/premium/onlineaudio/OnlineAudioPlayerController$b;", "callback", "Lcom/snaptube/musicPlayer/AudioNoisyHelper;", "l", "Lcom/snaptube/musicPlayer/AudioNoisyHelper;", "audioNoisyHelper", "Lo/co1;", "m", "Lo/co1;", "playNextDisposable", "n", "I", "noNetWorkPlayNextCount", o.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nOnlineAudioPlayerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineAudioPlayerController.kt\ncom/snaptube/premium/onlineaudio/OnlineAudioPlayerController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,673:1\n1#2:674\n1855#3,2:675\n350#3,7:677\n350#3,7:684\n*S KotlinDebug\n*F\n+ 1 OnlineAudioPlayerController.kt\ncom/snaptube/premium/onlineaudio/OnlineAudioPlayerController\n*L\n369#1:675,2\n468#1:677,7\n549#1:684,7\n*E\n"})
/* loaded from: classes4.dex */
public final class OnlineAudioPlayerController extends MediaSessionCompat.Callback implements pc3, i24 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f449o = new a(null);
    public final PlayerService a;
    public final k65 b;
    public final qf7 c;
    public List d;
    public MediaSessionCompat.QueueItem e;
    public VideoPlayInfo f;
    public qr7 g;
    public qr7 h;
    public MediaSessionCompat i;
    public final i14 j;
    public final b k;
    public final AudioNoisyHelper l;
    public co1 m;
    public int n;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements ee3 {
        public b() {
        }

        @Override // o.ee3
        public void a(int i, int i2) {
        }

        @Override // o.ee3
        public void b() {
            OnlineAudioPlayerController.this.F0(1);
        }

        @Override // o.ee3
        public void e(ExoPlaybackException exoPlaybackException) {
            cr3.f(exoPlaybackException, "exception");
            if (!z35.B(OnlineAudioPlayerController.this.j0())) {
                q48.l(PhoenixApplication.y(), R.string.no_network_tips2);
            } else {
                q48.l(PhoenixApplication.y(), R.string.music_play_failed_toast);
            }
            OnlineAudioPlayerController.this.F0(7);
        }

        @Override // o.ee3
        public void i(boolean z, int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 10001) {
                                return;
                            }
                        } else {
                            Config.f5(0L, 0L);
                            OnlineAudioPlayerController.q0(OnlineAudioPlayerController.this, false, false, 3, null);
                            return;
                        }
                    } else if (z) {
                        OnlineAudioPlayerController.this.l.c();
                        OnlineAudioPlayerController.this.F0(3);
                        OnlineAudioPlayerController.this.D0();
                        return;
                    } else {
                        OnlineAudioPlayerController.this.l.b();
                        OnlineAudioPlayerController.this.F0(2);
                        return;
                    }
                }
                if (z) {
                    OnlineAudioPlayerController.this.F0(6);
                    return;
                }
                return;
            }
            OnlineAudioPlayerController.this.l.d();
        }

        @Override // o.ee3
        public void j(int i, long j) {
            if (OnlineAudioPlayerController.this.c.p()) {
                OnlineAudioPlayerController.this.F0(3);
            }
        }

        @Override // o.ee3
        public /* synthetic */ void onRenderedFirstFrame() {
            de3.b(this);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends rb7 {
        public c() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            if (dVar != null) {
                OnlineAudioPlayerController.this.l0(dVar);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends mn4 {
        public final /* synthetic */ String e;
        public final /* synthetic */ OnlineAudioPlayerController f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, OnlineAudioPlayerController onlineAudioPlayerController) {
            super(str);
            this.e = str;
            this.f = onlineAudioPlayerController;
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

    /* loaded from: classes4.dex */
    public static final class e extends rb7 {
        public final /* synthetic */ String b;

        public e(String str) {
            this.b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        @Override // o.rb7
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void c(java.util.List r8) {
            /*
                r7 = this;
                if (r8 == 0) goto L12
                com.snaptube.premium.onlineaudio.OnlineAudioPlayerController r0 = com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.this
                java.util.List r1 = com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.s(r0)
                r1.clear()
                java.util.List r0 = com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.s(r0)
                r0.addAll(r8)
            L12:
                r0 = 2
                r1 = 0
                r2 = 0
                if (r8 == 0) goto L46
                java.lang.String r3 = r7.b
                java.util.Iterator r4 = r8.iterator()
            L1d:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L39
                java.lang.Object r5 = r4.next()
                r6 = r5
                android.support.v4.media.session.MediaSessionCompat$QueueItem r6 = (android.support.v4.media.session.MediaSessionCompat.QueueItem) r6
                android.support.v4.media.MediaDescriptionCompat r6 = r6.getDescription()
                java.lang.String r6 = r6.getMediaId()
                boolean r6 = android.text.TextUtils.equals(r3, r6)
                if (r6 == 0) goto L1d
                goto L3a
            L39:
                r5 = r2
            L3a:
                android.support.v4.media.session.MediaSessionCompat$QueueItem r5 = (android.support.v4.media.session.MediaSessionCompat.QueueItem) r5
                if (r5 == 0) goto L46
                com.snaptube.premium.onlineaudio.OnlineAudioPlayerController r3 = com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.this
                com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.v0(r3, r5, r1, r0, r2)
                o.dd8 r3 = o.dd8.a
                goto L47
            L46:
                r3 = r2
            L47:
                if (r3 != 0) goto L5d
                com.snaptube.premium.onlineaudio.OnlineAudioPlayerController r3 = com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.this
                if (r8 == 0) goto L5d
                boolean r4 = r8.isEmpty()
                if (r4 == 0) goto L54
                goto L5d
            L54:
                java.lang.Object r8 = r8.get(r1)
                android.support.v4.media.session.MediaSessionCompat$QueueItem r8 = (android.support.v4.media.session.MediaSessionCompat.QueueItem) r8
                com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.v0(r3, r8, r1, r0, r2)
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.e.c(java.util.List):void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends rb7 {
        public final /* synthetic */ String b;
        public final /* synthetic */ long c;
        public final /* synthetic */ String d;

        public f(String str, long j, String str2) {
            this.b = str;
            this.c = j;
            this.d = str2;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(List list) {
            Object obj;
            String str;
            if (list != null) {
                OnlineAudioPlayerController onlineAudioPlayerController = OnlineAudioPlayerController.this;
                onlineAudioPlayerController.d.clear();
                onlineAudioPlayerController.d.addAll(list);
            }
            if (list != null) {
                String str2 = this.b;
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        String H = hb9.H(str2);
                        Uri mediaUri = ((MediaSessionCompat.QueueItem) obj).getDescription().getMediaUri();
                        if (mediaUri != null) {
                            str = mediaUri.toString();
                        } else {
                            str = null;
                        }
                        if (TextUtils.equals(H, hb9.H(str))) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                MediaSessionCompat.QueueItem queueItem = (MediaSessionCompat.QueueItem) obj;
                if (queueItem != null) {
                    long j = this.c;
                    String str3 = this.d;
                    OnlineAudioPlayerController onlineAudioPlayerController2 = OnlineAudioPlayerController.this;
                    Bundle extras = queueItem.getDescription().getExtras();
                    if (extras != null) {
                        extras.putLong("play_start_position", j);
                    }
                    Bundle extras2 = queueItem.getDescription().getExtras();
                    if (extras2 != null) {
                        extras2.putString("query_from", str3);
                    }
                    OnlineAudioPlayerController.v0(onlineAudioPlayerController2, queueItem, false, 2, null);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class g extends rb7 {
        public g() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(List list) {
            Object obj;
            if (list != null) {
                OnlineAudioPlayerController onlineAudioPlayerController = OnlineAudioPlayerController.this;
                onlineAudioPlayerController.d.clear();
                onlineAudioPlayerController.d.addAll(list);
            }
            MediaSessionCompat.QueueItem queueItem = OnlineAudioPlayerController.this.e;
            if (queueItem != null) {
                OnlineAudioPlayerController onlineAudioPlayerController2 = OnlineAudioPlayerController.this;
                Iterator it2 = onlineAudioPlayerController2.d.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (cr3.a(((MediaSessionCompat.QueueItem) obj).getDescription().getMediaId(), queueItem.getDescription().getMediaId())) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                if (((MediaSessionCompat.QueueItem) obj) == null) {
                    onlineAudioPlayerController2.c.U(true);
                    onlineAudioPlayerController2.e = null;
                    onlineAudioPlayerController2.f = null;
                    Config.T5("");
                }
            }
        }
    }

    public OnlineAudioPlayerController(PlayerService playerService, k65 k65Var) {
        cr3.f(playerService, NotificationCompat.CATEGORY_SERVICE);
        cr3.f(k65Var, "bitmapCache");
        this.a = playerService;
        this.b = k65Var;
        qf7 qf7Var = new qf7(playerService);
        this.c = qf7Var;
        this.d = new ArrayList(0);
        this.j = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController$mMediaNotificationManager$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final MediaNotificationManager invoke() {
                return new MediaNotificationManager(OnlineAudioPlayerController.this.j0(), PlayerType.ONLINE_AUDIO, OnlineAudioPlayerController.this.b);
            }
        });
        b bVar = new b();
        this.k = bVar;
        m0();
        qf7Var.i(bVar);
        playerService.getLifecycle().a(this);
        this.l = new AudioNoisyHelper(playerService, new tu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController.1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m162invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m162invoke() {
                OnlineAudioPlayerController.this.onPause();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0() {
        Long l;
        String str;
        String str2;
        long j;
        String str3;
        VideoDetailInfo videoDetailInfo;
        VideoDetailInfo videoDetailInfo2;
        MediaMetadataCompat metadata;
        MediaMetadataCompat metadata2;
        MediaMetadataCompat metadata3;
        MediaSessionCompat mediaSessionCompat = this.i;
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
        MediaSessionCompat mediaSessionCompat2 = this.i;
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
        MediaSessionCompat mediaSessionCompat3 = this.i;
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
        long m = this.c.m();
        if (l != null && l.longValue() == m) {
            VideoPlayInfo videoPlayInfo = this.f;
            if (videoPlayInfo != null && (videoDetailInfo2 = videoPlayInfo.videoDetailInfo) != null) {
                str3 = videoDetailInfo2.k;
            } else {
                str3 = null;
            }
            if (cr3.a(str2, str3)) {
                VideoPlayInfo videoPlayInfo2 = this.f;
                if (videoPlayInfo2 != null && (videoDetailInfo = videoPlayInfo2.videoDetailInfo) != null) {
                    str4 = videoDetailInfo.l;
                }
                if (cr3.a(str, str4)) {
                    return;
                }
            }
        }
        pe3 q = this.c.q();
        if (q != null) {
            j = q.getDuration();
        } else {
            j = -1;
        }
        E0(j);
    }

    private final void E0(long j) {
        VideoDetailInfo videoDetailInfo;
        String str;
        MediaMetadataCompat metadata;
        MediaDescriptionCompat description;
        Bundle extras;
        MediaDescriptionCompat description2;
        Uri iconUri;
        VideoPlayInfo videoPlayInfo = this.f;
        if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
            MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
            builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, videoDetailInfo.l);
            builder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, jn4.f(videoDetailInfo.k));
            MediaSessionCompat.QueueItem queueItem = this.e;
            MediaSessionCompat mediaSessionCompat = null;
            if (queueItem != null && (description2 = queueItem.getDescription()) != null && (iconUri = description2.getIconUri()) != null) {
                str = iconUri.toString();
            } else {
                str = null;
            }
            builder.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, str);
            builder.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, videoDetailInfo.n);
            if (j <= 0) {
                MediaSessionCompat.QueueItem queueItem2 = this.e;
                if (queueItem2 != null && (description = queueItem2.getDescription()) != null && (extras = description.getExtras()) != null) {
                    j = extras.getLong(MediaMetadataCompat.METADATA_KEY_DURATION);
                } else {
                    j = 0;
                }
            }
            ProductionEnv.d("OnlineAudioPlayerContro", "updateMetadata: duration: " + j);
            if (j > 0) {
                builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j);
            } else {
                MediaSessionCompat mediaSessionCompat2 = this.i;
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
            MediaSessionCompat mediaSessionCompat3 = this.i;
            if (mediaSessionCompat3 == null) {
                cr3.w("mediaSession");
                mediaSessionCompat3 = null;
            }
            mediaSessionCompat3.setMetadata(builder.build());
            MediaSessionCompat mediaSessionCompat4 = this.i;
            if (mediaSessionCompat4 == null) {
                cr3.w("mediaSession");
                mediaSessionCompat4 = null;
            }
            if (!mediaSessionCompat4.isActive()) {
                MediaSessionCompat mediaSessionCompat5 = this.i;
                if (mediaSessionCompat5 == null) {
                    cr3.w("mediaSession");
                } else {
                    mediaSessionCompat = mediaSessionCompat5;
                }
                mediaSessionCompat.setActive(true);
            }
        }
    }

    private final MediaNotificationManager d0() {
        return (MediaNotificationManager) this.j.getValue();
    }

    public static final List i0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    private final void m0() {
        MediaSessionCompat mediaSessionCompat = null;
        MediaSessionCompat mediaSessionCompat2 = new MediaSessionCompat(this.a, "OnlineAudio", new ComponentName(this.a, OnlineMediaButtonReceiver.class), null);
        this.i = mediaSessionCompat2;
        mediaSessionCompat2.setCallback(this);
        MediaSessionCompat mediaSessionCompat3 = this.i;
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
        PendingIntent d2 = yn5.d(this.a, 99, intent, 268435456);
        MediaSessionCompat mediaSessionCompat4 = this.i;
        if (mediaSessionCompat4 == null) {
            cr3.w("mediaSession");
            mediaSessionCompat4 = null;
        }
        mediaSessionCompat4.setSessionActivity(d2);
        MediaSessionCompat mediaSessionCompat5 = this.i;
        if (mediaSessionCompat5 == null) {
            cr3.w("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat5;
        }
        mediaSessionCompat.setExtras(new Bundle());
    }

    public static /* synthetic */ void q0(OnlineAudioPlayerController onlineAudioPlayerController, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        onlineAudioPlayerController.p0(z, z2);
    }

    public static final void r0(MediaSessionCompat.QueueItem queueItem, wc5 wc5Var) {
        long j;
        String str;
        cr3.f(queueItem, "$it");
        cr3.f(wc5Var, "emitter");
        if (!wc5Var.isDisposed()) {
            Bundle extras = queueItem.getDescription().getExtras();
            if (extras != null) {
                j = extras.getLong("online_media_size");
            } else {
                j = 0;
            }
            Bundle extras2 = queueItem.getDescription().getExtras();
            if (extras2 != null) {
                str = extras2.getString("online_media_cache_key");
            } else {
                str = null;
            }
            wc5Var.onNext(Boolean.valueOf(OnlineMediaQueueManager.a.I(j, str, String.valueOf(queueItem.getDescription().getMediaUri()))));
            wc5Var.onComplete();
        }
    }

    public static final void s0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void t0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static /* synthetic */ void v0(OnlineAudioPlayerController onlineAudioPlayerController, MediaSessionCompat.QueueItem queueItem, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        onlineAudioPlayerController.u0(queueItem, z);
    }

    public final void A0(String str, long j, String str2) {
        cr3.f(str, "mediaUrl");
        h0().v0(new f(str, j, str2));
    }

    public final void B0() {
        w87.a.a();
        ArrayList<pe3> h = this.c.a.h();
        cr3.e(h, "existPlayers");
        for (pe3 pe3Var : h) {
            pe3Var.setPlayWhenReady(false);
        }
    }

    public final void C0() {
        onStop();
        F0(0);
        d0().K();
        this.e = null;
        this.f = null;
    }

    public final void F0(int i) {
        String str;
        MediaDescriptionCompat description;
        Uri mediaUri;
        if (this.e == null) {
            return;
        }
        if (i != 0) {
            if (i == 2 || i == 3) {
                d0().G();
            }
        } else {
            d0().K();
        }
        if (i == 3) {
            y0();
        }
        long l = this.c.l();
        if (i == 1 || i == 6 || i == 7) {
            l = Config.X0();
        }
        PlaybackStateCompat.Builder builder = new PlaybackStateCompat.Builder();
        builder.setState(i, l, 1.0f);
        builder.setActions(f0(i, l));
        Bundle bundle = new Bundle();
        MediaSessionCompat.QueueItem queueItem = this.e;
        MediaSessionCompat mediaSessionCompat = null;
        if (queueItem != null && (description = queueItem.getDescription()) != null && (mediaUri = description.getMediaUri()) != null) {
            str = mediaUri.toString();
        } else {
            str = null;
        }
        bundle.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, str);
        bundle.putBoolean("is_online_play", true);
        builder.setExtras(bundle);
        PlaybackStateCompat build = builder.build();
        MediaSessionCompat mediaSessionCompat2 = this.i;
        if (mediaSessionCompat2 == null) {
            cr3.w("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat2;
        }
        mediaSessionCompat.setPlaybackState(build);
    }

    public final void G0() {
        h0().v0(new g());
    }

    @Override // o.pc3
    public void K(Intent intent) {
        String string;
        cr3.f(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null && (string = extras.getString("media_url")) != null) {
            Bundle extras2 = intent.getExtras();
            cr3.c(extras2);
            long j = extras2.getLong("play_start_position", -1L);
            Bundle extras3 = intent.getExtras();
            cr3.c(extras3);
            A0(string, j, extras3.getString("query_from"));
        }
    }

    @Override // o.pc3
    public void O() {
        d0().K();
    }

    @Override // o.pc3
    public void U() {
        pe3 q = this.c.q();
        if (q != null && q.b()) {
            onPause();
        } else {
            onPlay();
        }
    }

    public final int Z() {
        String str;
        MediaDescriptionCompat description;
        int i = -1;
        if (this.d.size() < 1) {
            return -1;
        }
        if (this.e == null) {
            return 0;
        }
        Iterator it2 = this.d.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            MediaSessionCompat.QueueItem queueItem = (MediaSessionCompat.QueueItem) it2.next();
            MediaSessionCompat.QueueItem queueItem2 = this.e;
            if (queueItem2 != null && (description = queueItem2.getDescription()) != null) {
                str = description.getMediaId();
            } else {
                str = null;
            }
            if (cr3.a(str, queueItem.getDescription().getMediaId())) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", new RuntimeException("playing item not in queue"));
            i = this.d.size() - 1;
        }
        if (i == this.d.size() - 1) {
            return 0;
        }
        return i + 1;
    }

    public final long b0(MediaSessionCompat.QueueItem queueItem) {
        long j;
        Bundle extras = queueItem.getDescription().getExtras();
        if (extras != null) {
            j = extras.getLong("play_start_position", -1L);
        } else {
            j = -1;
        }
        if (j == -1) {
            return Config.X0();
        }
        return j;
    }

    public final MediaSessionCompat.QueueItem e0() {
        int Z = Z();
        if (!n0(Z)) {
            return null;
        }
        return (MediaSessionCompat.QueueItem) this.d.get(Z);
    }

    public final long f0(int i, long j) {
        long j2 = 4;
        if (this.d.isEmpty() || this.c.q() == null) {
            return 4L;
        }
        if (i == 3) {
            j2 = 6;
        }
        long j3 = 48 | j2;
        pe3 q = this.c.q();
        if (q != null && q.isCurrentWindowSeekable()) {
            return 304 | j2;
        }
        return j3;
    }

    public final MediaSessionCompat.QueueItem g0() {
        String str;
        MediaDescriptionCompat description;
        if (this.d.size() < 1) {
            return null;
        }
        int i = 0;
        if (this.e == null) {
            return (MediaSessionCompat.QueueItem) this.d.get(0);
        }
        Iterator it2 = this.d.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                MediaSessionCompat.QueueItem queueItem = (MediaSessionCompat.QueueItem) it2.next();
                MediaSessionCompat.QueueItem queueItem2 = this.e;
                if (queueItem2 != null && (description = queueItem2.getDescription()) != null) {
                    str = description.getMediaId();
                } else {
                    str = null;
                }
                if (cr3.a(str, queueItem.getDescription().getMediaId())) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 < 0) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", new RuntimeException("playing item not in queue"));
        } else {
            i = i2;
        }
        if (i == 0) {
            List list = this.d;
            return (MediaSessionCompat.QueueItem) list.get(list.size() - 1);
        }
        return (MediaSessionCompat.QueueItem) this.d.get(i - 1);
    }

    public final rx.c h0() {
        rx.c x = OnlineMediaQueueManager.a.x();
        final OnlineAudioPlayerController$getQueueItems$1 onlineAudioPlayerController$getQueueItems$1 = new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController$getQueueItems$1
            @Override // o.vu2
            @Nullable
            public final List<MediaSessionCompat.QueueItem> invoke(@Nullable List<sh5> list) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            vu0.s();
                        }
                        arrayList.add(eh5.a((sh5) obj, i));
                        i = i2;
                    }
                    return arrayList;
                }
                return null;
            }
        };
        return x.S(new pu2() { // from class: o.yg5
            @Override // o.pu2
            public final Object call(Object obj) {
                List i0;
                i0 = OnlineAudioPlayerController.i0(vu2.this, obj);
                return i0;
            }
        }).x0(pu6.d()).W(yh.c());
    }

    public final PlayerService j0() {
        return this.a;
    }

    public MediaSessionCompat.Token k0() {
        MediaSessionCompat mediaSessionCompat = this.i;
        if (mediaSessionCompat == null) {
            cr3.w("mediaSession");
            mediaSessionCompat = null;
        }
        MediaSessionCompat.Token sessionToken = mediaSessionCompat.getSessionToken();
        cr3.e(sessionToken, "mediaSession.sessionToken");
        return sessionToken;
    }

    public final void l0(RxBus.d dVar) {
        final String str;
        MediaDescriptionCompat description;
        int i = dVar.a;
        if (i != 1234) {
            if (i != 1236) {
                switch (i) {
                    case 1223:
                        Object obj = dVar.d;
                        String str2 = null;
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            MediaSessionCompat.QueueItem queueItem = this.e;
                            if (queueItem != null && (description = queueItem.getDescription()) != null) {
                                str2 = description.getMediaId();
                            }
                            if (cr3.a(str2, str)) {
                                o0();
                            } else {
                                av0.E(this.d, new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController$handleEvent$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // o.vu2
                                    @NotNull
                                    public final Boolean invoke(@NotNull MediaSessionCompat.QueueItem queueItem2) {
                                        cr3.f(queueItem2, "it");
                                        return Boolean.valueOf(cr3.a(queueItem2.getDescription().getMediaId(), str));
                                    }
                                });
                            }
                            G0();
                            return;
                        }
                        return;
                    case 1224:
                        this.d.clear();
                        C0();
                        return;
                    case 1225:
                        G0();
                        return;
                    default:
                        return;
                }
            }
            C0();
            return;
        }
        F0(7);
    }

    public final boolean n0(int i) {
        if (i >= 0 && i < this.d.size()) {
            return true;
        }
        return false;
    }

    public final void o0() {
        boolean z;
        Config.f5(0L, 0L);
        if (this.d.size() <= 1) {
            this.d.clear();
            this.c.U(true);
            d0().K();
            return;
        }
        MediaSessionCompat.QueueItem queueItem = this.e;
        pe3 q = this.c.q();
        if (q != null) {
            z = q.getPlayWhenReady();
        } else {
            z = true;
        }
        p0(z, true);
        ma8.a(this.d).remove(queueItem);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPause() {
        F0(2);
        pe3 q = this.c.q();
        if (q != null && !q.getPlayWhenReady()) {
            return;
        }
        this.c.F();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPlay() {
        String mediaId;
        if (this.e == null) {
            String E0 = Config.E0();
            if (!TextUtils.isEmpty(E0)) {
                cr3.e(E0, "it");
                z0(E0);
                return;
            } else if (this.d.size() > 0 && (mediaId = ((MediaSessionCompat.QueueItem) this.d.get(0)).getDescription().getMediaId()) != null) {
                cr3.e(mediaId, "mediaId");
                z0(mediaId);
                return;
            } else {
                return;
            }
        }
        pe3 q = this.c.q();
        if (q != null && q.b()) {
            F0(3);
            return;
        }
        pe3 q2 = this.c.q();
        if (q2 != null && q2.getPlaybackState() == 3) {
            B0();
            this.c.G();
            return;
        }
        MediaSessionCompat.QueueItem queueItem = this.e;
        if (queueItem != null) {
            u0(queueItem, true);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromMediaId(String str, Bundle bundle) {
        cr3.f(str, "mediaId");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromSearch(String str, Bundle bundle) {
        cr3.f(str, "query");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromUri(Uri uri, Bundle bundle) {
        cr3.f(uri, "uri");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSeekTo(long j) {
        this.c.L(j);
        y0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onServiceCreated() {
        this.g = RxBus.d().c(1223, 1224, 1225, 1234, 1236).W(yh.c()).v0(new c());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onServiceDestroy() {
        this.c.U(true);
        F0(0);
        this.c.I(this.k);
        zr7.a(this.h);
        zr7.a(this.g);
        as7.a(this.m);
        d0().K();
        MediaSessionCompat mediaSessionCompat = this.i;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            cr3.w("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setActive(false);
        MediaSessionCompat mediaSessionCompat3 = this.i;
        if (mediaSessionCompat3 == null) {
            cr3.w("mediaSession");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        mediaSessionCompat2.release();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToNext() {
        Config.f5(0L, 0L);
        q0(this, true, false, 2, null);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToPrevious() {
        Config.f5(0L, 0L);
        MediaSessionCompat.QueueItem g0 = g0();
        if (g0 != null) {
            v0(this, g0, false, 2, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToQueueItem(long j) {
        Object obj;
        Iterator it2 = this.d.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((MediaSessionCompat.QueueItem) obj).getQueueId() == j) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        MediaSessionCompat.QueueItem queueItem = (MediaSessionCompat.QueueItem) obj;
        if (queueItem != null) {
            v0(this, queueItem, false, 2, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onStop() {
        this.c.U(true);
        O();
    }

    public final void p0(final boolean z, final boolean z2) {
        final MediaSessionCompat.QueueItem e0 = e0();
        if (e0 != null) {
            as7.a(this.m);
            jd5 jd5Var = new jd5() { // from class: o.vg5
                @Override // o.jd5
                public final void a(wc5 wc5Var) {
                    OnlineAudioPlayerController.r0(MediaSessionCompat.QueueItem.this, wc5Var);
                }
            };
            cr3.d(jd5Var, "null cannot be cast to non-null type io.reactivex.ObservableOnSubscribe<kotlin.Boolean>");
            vc5 s = vc5.f(jd5Var).B(ou6.c()).s(xh.c());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController$playNext$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return dd8.a;
                }

                public final void invoke(boolean z3) {
                    int i;
                    int i2;
                    MediaDescriptionCompat description;
                    OnlineAudioPlayerController.this.e = e0;
                    i = OnlineAudioPlayerController.this.n;
                    if (i >= OnlineAudioPlayerController.this.d.size() - 1 && !z3) {
                        RxBus.d().i(new RxBus.d(1237));
                        OnlineAudioPlayerController.this.n = 0;
                        OnlineAudioPlayerController.this.onPause();
                        MediaSessionCompat.QueueItem queueItem = OnlineAudioPlayerController.this.e;
                        Config.T5((queueItem == null || (description = queueItem.getDescription()) == null) ? null : description.getMediaId());
                        OnlineAudioPlayerController.this.x0(z2);
                    } else if (z3) {
                        OnlineAudioPlayerController.this.n = 0;
                        OnlineAudioPlayerController.this.u0(e0, z);
                    } else {
                        OnlineAudioPlayerController onlineAudioPlayerController = OnlineAudioPlayerController.this;
                        i2 = onlineAudioPlayerController.n;
                        onlineAudioPlayerController.n = i2 + 1;
                        OnlineAudioPlayerController.this.p0(z, z2);
                    }
                }
            };
            l31 l31Var = new l31() { // from class: o.wg5
                @Override // o.l31
                public final void accept(Object obj) {
                    OnlineAudioPlayerController.s0(vu2.this, obj);
                }
            };
            final OnlineAudioPlayerController$playNext$1$3 onlineAudioPlayerController$playNext$1$3 = new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioPlayerController$playNext$1$3
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    cr3.f(th, "throwable");
                    ProductionEnv.errorLog("OnlineAudioPlayerController-playNext", th);
                }
            };
            this.m = s.x(l31Var, new l31() { // from class: o.xg5
                @Override // o.l31
                public final void accept(Object obj) {
                    OnlineAudioPlayerController.t0(vu2.this, obj);
                }
            });
        }
    }

    public final void u0(MediaSessionCompat.QueueItem queueItem, boolean z) {
        MediaDescriptionCompat description;
        RxBus.d().i(new RxBus.d(1237));
        MediaSessionCompat.QueueItem queueItem2 = this.e;
        if (queueItem2 != null && (description = queueItem2.getDescription()) != null && description.getMediaId() != null) {
            w87.a.a();
            this.c.U(true);
        }
        Config.T5(queueItem.getDescription().getMediaId());
        this.e = queueItem;
        VideoPlayInfo b2 = eh5.b(queueItem);
        b2.playWhenReady = z;
        b2.position = b0(queueItem);
        b2.pos = "music_background_playlist";
        this.f = b2;
        D0();
        VideoPlayInfo videoPlayInfo = this.f;
        if (videoPlayInfo != null) {
            videoPlayInfo.setLocalFileEnable(true);
        }
        this.c.T(this.f);
        w0();
    }

    public final void w0() {
        int Z = Z();
        if (!n0(Z)) {
            return;
        }
        String valueOf = String.valueOf(((MediaSessionCompat.QueueItem) this.d.get(Z)).getDescription().getIconUri());
        if (this.b.b(valueOf) != null) {
            return;
        }
        ln4.a.c(this.a, valueOf, new d(valueOf, this));
    }

    public final void x0(boolean z) {
        if (z) {
            this.e = null;
            d0().K();
        }
    }

    public final void y0() {
        long j;
        MediaDescriptionCompat description;
        pe3 q = this.c.q();
        if (q != null) {
            j = q.getDuration();
        } else {
            j = 0;
        }
        MediaSessionCompat.QueueItem queueItem = this.e;
        if (queueItem != null && (description = queueItem.getDescription()) != null && description.getMediaId() != null) {
            Config.f5(this.c.l(), j);
        }
    }

    public final void z0(String str) {
        h0().v0(new e(str));
    }
}
