package com.snaptube.premium.minibar;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.minibar.OnlineMusicPlaybackController;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import o.as5;
import o.cr3;
import o.dd8;
import o.pu2;
import o.q18;
import o.rb7;
import o.sh5;
import o.vu2;
import o.w3;
import o.yh;
import o.z35;
/* loaded from: classes4.dex */
public final class OnlineMusicPlaybackController {
    public static boolean b;
    public static PlaybackStateCompat c;
    public static MediaMetadataCompat d;
    public static boolean e;
    public static boolean f;
    public static MediaControllerCompat g;
    public static long h;
    public static float i;
    public static final OnlineMusicPlaybackController a = new OnlineMusicPlaybackController();
    public static final List j = new ArrayList();
    public static final Handler k = new Handler(Looper.getMainLooper(), new a());
    public static final ServiceConnection l = new b();
    public static MediaControllerCompat.Callback m = new MediaControllerCompat.Callback() { // from class: com.snaptube.premium.minibar.OnlineMusicPlaybackController$mediaControllerCallback$1
        public final void a(int i2) {
            if (!z35.B(GlobalConfig.getAppContext()) && i2 == 7) {
                b(1);
                b(2);
            }
        }

        public final void b(int i2) {
            Handler handler;
            Handler handler2;
            long j2;
            handler = OnlineMusicPlaybackController.k;
            handler.removeMessages(i2);
            Message obtain = Message.obtain();
            obtain.what = i2;
            handler2 = OnlineMusicPlaybackController.k;
            if (i2 == 1) {
                j2 = 500;
            } else {
                j2 = 2500;
            }
            handler2.sendMessageDelayed(obtain, j2);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            if (mediaMetadataCompat != null) {
                OnlineMusicPlaybackController.d = mediaMetadataCompat;
                OnlineMusicPlaybackController.h = mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION);
                c.a.q(mediaMetadataCompat);
                OnlineMusicPlaybackController.i = 0.0f;
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            List<as5> list;
            long j2;
            long j3;
            if (playbackStateCompat != null) {
                float f2 = 0.0f;
                if (playbackStateCompat.getState() == 0 || playbackStateCompat.getState() == 1) {
                    OnlineMusicPlaybackController.i = 0.0f;
                }
                int state = playbackStateCompat.getState();
                if (state != 0 && state != 1 && state != 2) {
                    if (state == 3) {
                        j2 = OnlineMusicPlaybackController.h;
                        if (j2 > 0) {
                            j3 = OnlineMusicPlaybackController.h;
                            f2 = ((float) playbackStateCompat.getPosition()) / ((float) j3);
                        }
                        if (f2 < 0.01d) {
                            f2 = 0.01f;
                        }
                        OnlineMusicPlaybackController.i = f2 * 100;
                        c.a.s(OnlineMusicPlaybackController.a.u());
                        OnlineMusicPlaybackController.b = true;
                    } else if (state != 6) {
                        OnlineMusicPlaybackController.b = false;
                        c.a.r();
                        a(playbackStateCompat.getState());
                    } else {
                        c.a.o();
                        OnlineMusicPlaybackController.b = false;
                    }
                } else {
                    c.a.r();
                    OnlineMusicPlaybackController.b = false;
                }
                if (!cr3.a(OnlineMusicPlaybackController.a.t(), playbackStateCompat)) {
                    list = OnlineMusicPlaybackController.j;
                    for (as5 as5Var : list) {
                        as5Var.G1(playbackStateCompat.getState());
                    }
                }
                OnlineMusicPlaybackController.c = playbackStateCompat;
            }
        }
    };

    /* loaded from: classes4.dex */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            cr3.f(message, "msg");
            int i = message.what;
            if (i == 1) {
                OnlineMusicPlaybackController.a.D(true);
            } else if (i == 2) {
                OnlineMusicPlaybackController.a.D(false);
                PlayerService.a aVar = PlayerService.j;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                aVar.h(appContext, PlayerType.ONLINE_AUDIO);
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            cr3.f(componentName, "name");
            cr3.f(iBinder, "binder");
            if (iBinder instanceof PlayerService.b) {
                OnlineMusicPlaybackController.e = true;
                OnlineMusicPlaybackController.f = false;
                OnlineMusicPlaybackController.a.s(((PlayerService.b) iBinder).a().n(PlayerType.ONLINE_AUDIO));
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            cr3.f(componentName, "name");
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends rb7 {
        @Override // o.rb7
        /* renamed from: d */
        public void c(sh5 sh5Var) {
            cr3.f(sh5Var, "info");
            PlayerService.a aVar = PlayerService.j;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            PlayerService.a.j(aVar, appContext, sh5Var.l(), 0L, null, 12, null);
        }
    }

    public static final Boolean A(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final void r(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void B() {
        Handler handler = k;
        handler.removeMessages(1);
        handler.removeMessages(2);
    }

    public final void C(as5 as5Var) {
        cr3.f(as5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        j.remove(as5Var);
    }

    public final void D(boolean z) {
        int i2;
        com.snaptube.premium.minibar.c cVar = com.snaptube.premium.minibar.c.a;
        if (z) {
            cVar.o();
        } else {
            cVar.r();
        }
        for (as5 as5Var : j) {
            if (z) {
                i2 = 6;
            } else {
                i2 = 7;
            }
            as5Var.G1(i2);
        }
    }

    public final void E() {
        if (b) {
            w();
        } else {
            x();
        }
    }

    public final void F() {
        if (e) {
            PhoenixApplication.y().unbindService(l);
            e = false;
        }
        B();
    }

    public final void p(as5 as5Var) {
        cr3.f(as5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        j.add(as5Var);
    }

    public final void q() {
        if (!e) {
            PhoenixApplication.y().bindService(new Intent(PhoenixApplication.y(), PlayerService.class), l, 1);
            f = true;
        }
        rx.c c2 = RxBus.d().c(1237);
        final OnlineMusicPlaybackController$bindService$1 onlineMusicPlaybackController$bindService$1 = new vu2() { // from class: com.snaptube.premium.minibar.OnlineMusicPlaybackController$bindService$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                OnlineMusicPlaybackController.a.B();
            }
        };
        c2.r0(new w3() { // from class: o.nh5
            @Override // o.w3
            public final void call(Object obj) {
                OnlineMusicPlaybackController.r(vu2.this, obj);
            }
        });
    }

    public final void s(MediaSessionCompat.Token token) {
        PlaybackStateCompat playbackStateCompat;
        if (token == null) {
            return;
        }
        try {
            g = new MediaControllerCompat(PhoenixApplication.y(), token);
        } catch (RemoteException unused) {
        }
        MediaControllerCompat mediaControllerCompat = g;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.registerCallback(m);
        }
        MediaControllerCompat mediaControllerCompat2 = g;
        if (mediaControllerCompat2 != null) {
            playbackStateCompat = mediaControllerCompat2.getPlaybackState();
        } else {
            playbackStateCompat = null;
        }
        c = playbackStateCompat;
        com.snaptube.premium.minibar.c.a.p();
    }

    public final PlaybackStateCompat t() {
        return c;
    }

    public final float u() {
        return i;
    }

    public final boolean v() {
        return b;
    }

    public final void w() {
        MediaControllerCompat.TransportControls transportControls;
        MediaControllerCompat mediaControllerCompat = g;
        if (mediaControllerCompat != null && (transportControls = mediaControllerCompat.getTransportControls()) != null) {
            transportControls.pause();
        }
    }

    public final void x() {
        MediaControllerCompat.TransportControls transportControls;
        PlaybackStateCompat playbackStateCompat = c;
        if (playbackStateCompat != null && playbackStateCompat.getState() == 0) {
            y();
            return;
        }
        MediaControllerCompat mediaControllerCompat = g;
        if (mediaControllerCompat != null && (transportControls = mediaControllerCompat.getTransportControls()) != null) {
            transportControls.play();
        }
    }

    public final void y() {
        String E0 = Config.E0();
        cr3.e(E0, "getLastOnlineAudioMediaId()");
        z(E0);
    }

    public final void z(String str) {
        cr3.f(str, "musicId");
        rx.c E = OnlineMediaQueueManager.a.E(str);
        final OnlineMusicPlaybackController$playMusicWithId$1 onlineMusicPlaybackController$playMusicWithId$1 = new vu2() { // from class: com.snaptube.premium.minibar.OnlineMusicPlaybackController$playMusicWithId$1
            @Override // o.vu2
            public final Boolean invoke(sh5 sh5Var) {
                return Boolean.valueOf(sh5Var != null);
            }
        };
        E.C(new pu2() { // from class: o.mh5
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean A;
                A = OnlineMusicPlaybackController.A(vu2.this, obj);
                return A;
            }
        }).x0(q18.b).W(yh.c()).v0(new c());
    }
}
