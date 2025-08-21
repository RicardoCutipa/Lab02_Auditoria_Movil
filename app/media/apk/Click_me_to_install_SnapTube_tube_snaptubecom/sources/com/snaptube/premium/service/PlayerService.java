package com.snaptube.premium.service;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.lifecycle.LifecycleService;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.f;
import com.snaptube.premium.app.a;
import com.snaptube.premium.localplay.LocalPlayerController;
import com.snaptube.premium.onlineaudio.OnlineAudioPlayerController;
import com.snaptube.premium.playback.OnlineVideoPlaybackAdapter;
import com.snaptube.premium.playback.window.PlayerWindowController;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import o.cr3;
import o.fb1;
import o.ho4;
import o.i14;
import o.k65;
import o.lc3;
import o.nf1;
import o.pc3;
import o.ps5;
import o.tu2;
import o.z41;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0002I\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J)\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R#\u0010>\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010@\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\b?\u00104R\u001b\u0010D\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010;\u001a\u0004\bB\u0010CR\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/snaptube/premium/service/PlayerService;", "Landroidx/lifecycle/LifecycleService;", "<init>", "()V", "Landroid/content/Intent;", "startIntent", "Lo/dd8;", TtmlNode.TAG_P, "(Landroid/content/Intent;)V", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onCreate", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Lcom/snaptube/premium/service/playback/PlayerType;", "type", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "n", "(Lcom/snaptube/premium/service/playback/PlayerType;)Landroid/support/v4/media/session/MediaSessionCompat$Token;", "playerType", "Lo/pc3;", "j", "(Lcom/snaptube/premium/service/playback/PlayerType;)Lo/pc3;", "onDestroy", "b", "Landroid/os/IBinder;", "mBinder", "Lo/lc3;", com.snaptube.player_guide.c.a, "Lo/lc3;", "mediaDB", "Lcom/snaptube/premium/localplay/LocalPlayerController;", "d", "Lcom/snaptube/premium/localplay/LocalPlayerController;", "i", "()Lcom/snaptube/premium/localplay/LocalPlayerController;", "v", "(Lcom/snaptube/premium/localplay/LocalPlayerController;)V", "localPlayerController", "Lcom/snaptube/premium/onlineaudio/OnlineAudioPlayerController;", "e", "Lcom/snaptube/premium/onlineaudio/OnlineAudioPlayerController;", "onlineAudioPlayerController", "Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter;", f.c, "Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter;", CampaignEx.JSON_KEY_AD_K, "()Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter;", "w", "(Lcom/snaptube/premium/playback/OnlineVideoPlaybackAdapter;)V", "onlineVideoPlaybackAdapter", "Lo/k65;", "kotlin.jvm.PlatformType", "g", "Lo/i14;", h.a, "()Lo/k65;", "bitmapCache", o.a, "windowPlaybackAdapter", "Lcom/snaptube/premium/playback/window/PlayerWindowController;", "m", "()Lcom/snaptube/premium/playback/window/PlayerWindowController;", "playerWindowController", "Lo/ps5;", "l", "()Lo/ps5;", "playback", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PlayerService extends LifecycleService {
    public static final a j = new a(null);
    public static final String k = PlayerService.class.getSimpleName();
    public static boolean l;
    public lc3 c;
    public LocalPlayerController d;
    public OnlineAudioPlayerController e;
    public OnlineVideoPlaybackAdapter f;
    public final IBinder b = new b();
    public final i14 g = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.service.PlayerService$bitmapCache$2
        {
            super(0);
        }

        @Override // o.tu2
        public final k65 invoke() {
            return ((a) fb1.a(PlayerService.this.getApplicationContext())).O0();
        }
    });
    public final i14 h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.service.PlayerService$windowPlaybackAdapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final OnlineVideoPlaybackAdapter invoke() {
            k65 h;
            PlayerService playerService = PlayerService.this;
            h = playerService.h();
            cr3.e(h, "bitmapCache");
            return new OnlineVideoPlaybackAdapter(playerService, h, PlayerType.ONLINE_WINDOW);
        }
    });
    public final i14 i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.service.PlayerService$playerWindowController$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final PlayerWindowController invoke() {
            return new PlayerWindowController(PlayerService.this.getApplicationContext());
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void j(a aVar, Context context, String str, long j, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                j = -1;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str2 = null;
            }
            aVar.i(context, str, j2, str2);
        }

        public final void a(Context context) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", "CMD_CLOSE_WINDOW");
            intent.putExtra("extra_play_type", "ONLINE_WINDOW");
            z41.a(context, intent);
        }

        public final boolean b() {
            return PlayerService.l;
        }

        public final void c(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_PAUSE", playerType);
        }

        public final void d(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_PLAY", playerType);
        }

        public final void e(Context context, Intent intent) {
            cr3.f(context, "context");
            cr3.f(intent, "intent");
            intent.setClass(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", "CMD_PLAY_IN_WINDOW");
            intent.putExtra("extra_play_type", "ONLINE_WINDOW");
            z41.a(context, intent);
        }

        public final void f(Context context, String str, Bundle bundle) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", "CMD_PLAY_MUSIC");
            intent.putExtra("EXTRA_PLAYLIST_ITEM_ID", str);
            intent.putExtra("extra_play_type", "LOCAL");
            intent.putExtra("report_params", bundle);
            z41.a(context, intent);
        }

        public final void g(Context context, Uri uri, Bundle bundle) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", "CMD_PLAY_MUSIC");
            if (uri != null) {
                intent.putExtra("EXTRA_AUDIO_FILE_URI", uri.toString());
            }
            intent.putExtra("extra_play_type", "LOCAL");
            intent.putExtra("report_params", bundle);
            z41.a(context, intent);
        }

        public final void h(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_NEXT", playerType);
        }

        public final void i(Context context, String str, long j, String str2) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", "CMD_PLAY_MUSIC");
            intent.putExtra("media_url", str);
            intent.putExtra("is_online_audio", true);
            intent.putExtra("play_start_position", j);
            intent.putExtra("query_from", str2);
            intent.putExtra("extra_play_type", "ONLINE_AUDIO");
            z41.a(context, intent);
        }

        public final void k(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_PREVIOUS", playerType);
        }

        public final void l(Context context, String str, PlayerType playerType) {
            Intent intent = new Intent(context, PlayerService.class);
            intent.setAction("com.snaptube.premium.musicPlayer.ACTION_CMD");
            intent.putExtra("CMD_NAME", str);
            intent.putExtra("extra_play_type", playerType.name());
            z41.a(context, intent);
        }

        public final void m(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_STOP", playerType);
        }

        public final void n(Context context, PlayerType playerType) {
            cr3.f(context, "context");
            cr3.f(playerType, "playerType");
            l(context, "CMD_TOGGLE_PLAYBACK", playerType);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends Binder {
        public b() {
        }

        public final PlayerService a() {
            return PlayerService.this;
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlayerType.values().length];
            try {
                iArr[PlayerType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerType.ONLINE_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerType.ONLINE_WINDOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final void g(Context context) {
        j.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.snaptube.premium.onlineaudio.OnlineAudioPlayerController] */
    private final void p(Intent intent) {
        String str;
        OnlineVideoPlaybackAdapter onlineVideoPlaybackAdapter;
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("CMD_NAME");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            str = extras.getString("extra_play_type");
        } else {
            str = null;
        }
        ProductionEnv.d(k, "handleIntent: " + action + ", " + str + ", " + stringExtra);
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 72607563) {
                if (hashCode != 424896202) {
                    if (hashCode == 905932636 && str.equals("ONLINE_WINDOW")) {
                        onlineVideoPlaybackAdapter = o();
                    }
                } else if (str.equals("ONLINE_AUDIO")) {
                    ?? r5 = this.e;
                    onlineVideoPlaybackAdapter = r5;
                    if (r5 == 0) {
                        cr3.w("onlineAudioPlayerController");
                        onlineVideoPlaybackAdapter = null;
                    }
                }
            } else if (str.equals("LOCAL")) {
                onlineVideoPlaybackAdapter = i();
            }
            boolean a2 = cr3.a(str, "ONLINE_AUDIO");
            if (!cr3.a("com.snaptube.premium.musicPlayer.ACTION_CMD", action) && stringExtra != null) {
                switch (stringExtra.hashCode()) {
                    case -1835575560:
                        if (stringExtra.equals("CMD_NEXT")) {
                            if (a2) {
                                onlineVideoPlaybackAdapter.onSkipToNext();
                                return;
                            } else {
                                onlineVideoPlaybackAdapter.onCustomAction("play_next", null);
                                return;
                            }
                        }
                        return;
                    case -1835509959:
                        if (stringExtra.equals("CMD_PLAY")) {
                            onlineVideoPlaybackAdapter.onPlay();
                            return;
                        }
                        return;
                    case -1835412473:
                        if (stringExtra.equals("CMD_STOP")) {
                            RxBus.d().f(1276);
                            onlineVideoPlaybackAdapter.onStop();
                            return;
                        }
                        return;
                    case -1746340740:
                        if (stringExtra.equals("CMD_PREVIOUS")) {
                            if (a2) {
                                onlineVideoPlaybackAdapter.onSkipToPrevious();
                                return;
                            } else {
                                onlineVideoPlaybackAdapter.onCustomAction("play_previous", null);
                                return;
                            }
                        }
                        return;
                    case -1066542479:
                        if (stringExtra.equals("CMD_PAUSE")) {
                            onlineVideoPlaybackAdapter.onPause();
                            return;
                        }
                        return;
                    case -474841404:
                        if (stringExtra.equals("CMD_PLAY_IN_WINDOW")) {
                            OnlineVideoPlaybackAdapter o2 = o();
                            ho4 e0 = m().e0();
                            cr3.e(e0, "playerWindowController.mediaSessionMediator");
                            o2.o(e0);
                            m().E0(intent);
                            return;
                        }
                        return;
                    case -327179905:
                        if (stringExtra.equals("CMD_PLAY_MUSIC")) {
                            onlineVideoPlaybackAdapter.K(intent);
                            return;
                        }
                        return;
                    case 1031941505:
                        if (stringExtra.equals("CMD_TOGGLE_PLAYBACK")) {
                            onlineVideoPlaybackAdapter.U();
                            return;
                        }
                        return;
                    case 2008163132:
                        if (stringExtra.equals("CMD_CLOSE_WINDOW")) {
                            onlineVideoPlaybackAdapter.onStop();
                            stopSelf();
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
        onlineVideoPlaybackAdapter = k();
        boolean a22 = cr3.a(str, "ONLINE_AUDIO");
        if (!cr3.a("com.snaptube.premium.musicPlayer.ACTION_CMD", action)) {
        }
    }

    public static final void q(Context context, PlayerType playerType) {
        j.c(context, playerType);
    }

    public static final void r(Context context, PlayerType playerType) {
        j.d(context, playerType);
    }

    public static final void s(Context context, Intent intent) {
        j.e(context, intent);
    }

    public static final void t(Context context, PlayerType playerType) {
        j.h(context, playerType);
    }

    public static final void u(Context context, PlayerType playerType) {
        j.k(context, playerType);
    }

    public static final void x(Context context, PlayerType playerType) {
        j.m(context, playerType);
    }

    public static final void y(Context context, PlayerType playerType) {
        j.n(context, playerType);
    }

    public final k65 h() {
        return (k65) this.g.getValue();
    }

    public final LocalPlayerController i() {
        LocalPlayerController localPlayerController = this.d;
        if (localPlayerController != null) {
            return localPlayerController;
        }
        cr3.w("localPlayerController");
        return null;
    }

    public final pc3 j(PlayerType playerType) {
        cr3.f(playerType, "playerType");
        int i = c.a[playerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return k();
                }
                return o();
            }
            OnlineAudioPlayerController onlineAudioPlayerController = this.e;
            if (onlineAudioPlayerController == null) {
                cr3.w("onlineAudioPlayerController");
                return null;
            }
            return onlineAudioPlayerController;
        }
        return i();
    }

    public final OnlineVideoPlaybackAdapter k() {
        OnlineVideoPlaybackAdapter onlineVideoPlaybackAdapter = this.f;
        if (onlineVideoPlaybackAdapter != null) {
            return onlineVideoPlaybackAdapter;
        }
        cr3.w("onlineVideoPlaybackAdapter");
        return null;
    }

    public final ps5 l() {
        return i().I0();
    }

    public final PlayerWindowController m() {
        return (PlayerWindowController) this.i.getValue();
    }

    public final MediaSessionCompat.Token n(PlayerType playerType) {
        cr3.f(playerType, "type");
        int i = c.a[playerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return k().N();
                }
                return o().N();
            }
            OnlineAudioPlayerController onlineAudioPlayerController = this.e;
            if (onlineAudioPlayerController == null) {
                cr3.w("onlineAudioPlayerController");
                onlineAudioPlayerController = null;
            }
            return onlineAudioPlayerController.k0();
        }
        return i().M0();
    }

    public final OnlineVideoPlaybackAdapter o() {
        return (OnlineVideoPlaybackAdapter) this.h.getValue();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public IBinder onBind(Intent intent) {
        cr3.f(intent, "intent");
        super.onBind(intent);
        return this.b;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        ProductionEnv.d(k, "onCreate");
        l = true;
        this.c = ((com.snaptube.premium.app.a) fb1.a(getApplicationContext())).j();
        lc3 lc3Var = this.c;
        cr3.c(lc3Var);
        k65 h = h();
        cr3.e(h, "bitmapCache");
        v(new LocalPlayerController(this, lc3Var, h));
        k65 h2 = h();
        cr3.e(h2, "bitmapCache");
        this.e = new OnlineAudioPlayerController(this, h2);
        k65 h3 = h();
        cr3.e(h3, "bitmapCache");
        w(new OnlineVideoPlaybackAdapter(this, h3, PlayerType.ONLINE_VIDEO));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        ProductionEnv.d(k, "onDestroy");
        l = false;
        m().onDestroy();
        super.onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (intent != null) {
            p(intent);
            return 1;
        }
        return 1;
    }

    public final void v(LocalPlayerController localPlayerController) {
        cr3.f(localPlayerController, "<set-?>");
        this.d = localPlayerController;
    }

    public final void w(OnlineVideoPlaybackAdapter onlineVideoPlaybackAdapter) {
        cr3.f(onlineVideoPlaybackAdapter, "<set-?>");
        this.f = onlineVideoPlaybackAdapter;
    }
}
