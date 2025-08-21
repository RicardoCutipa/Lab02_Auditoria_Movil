package com.snaptube.playerv2.manager;

import android.os.SystemClock;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.playerv2.OnlinePlayerProvider;
import com.snaptube.playerv2.exception.ExtractFailedException;
import com.snaptube.playerv2.exception.MediaSourceException;
import com.snaptube.playerv2.exception.MediaSourceNotFoundException;
import com.snaptube.playerv2.exception.NetworkDisconnectedException;
import com.snaptube.playerv2.exception.PlayerInitializationException;
import com.snaptube.playerv2.exception.VideoIncompatibleWithH5Exception;
import com.snaptube.playerv2.exception.VideoIncompatibleWithIFrameException;
import com.snaptube.playerv2.log.PlaybackEventLogger;
import com.snaptube.playerv2.manager.PlayerManagerImpl;
import com.snaptube.playerv2.player.ExoPlayerImpl;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.premium.dialog.custom.FeedVideoGuide;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.security.InvalidParameterException;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import o.ap8;
import o.bq8;
import o.cr3;
import o.d82;
import o.dd8;
import o.dq8;
import o.gn6;
import o.ha4;
import o.ie3;
import o.je3;
import o.ke3;
import o.le3;
import o.me3;
import o.nf1;
import o.oh3;
import o.pu6;
import o.qo8;
import o.qr7;
import o.qu5;
import o.r56;
import o.vu2;
import o.w3;
import o.z26;
import o.z35;
import rx.e;
/* loaded from: classes3.dex */
public final class PlayerManagerImpl implements le3, ha4 {
    public final boolean a;
    public final String b;
    public float c;
    public IPlayer d;
    public com.snaptube.playerv2.views.b e;
    public VideoPlayInfo f;
    public oh3 g;
    public Set h;
    public ReceiverMonitor.c i;
    public r56 j;
    public qr7 k;
    public bq8 l;
    public Integer m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public long f387o;
    public boolean p;
    public boolean q;
    public long r;
    public final b s;
    public final a t;

    /* loaded from: classes3.dex */
    public static final class a implements r56.c {
        public a() {
        }

        @Override // o.r56.c
        public void a(long j, int i) {
            long j2;
            PlayerManagerImpl playerManagerImpl = PlayerManagerImpl.this;
            IPlayer iPlayer = playerManagerImpl.d;
            if (iPlayer != null) {
                j2 = iPlayer.getDuration();
            } else {
                j2 = 0;
            }
            playerManagerImpl.U(j, j2);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements ke3 {
        public b() {
        }

        @Override // o.ke3
        public void a(int i, int i2) {
            PlayerManagerImpl.this.a0(i, i2);
        }

        @Override // o.ke3
        public void b() {
            PlayerManagerImpl.this.M();
        }

        @Override // o.ke3
        public void c(Exception exc) {
            cr3.f(exc, "error");
            PlayerManagerImpl.this.T(exc);
        }

        @Override // o.ke3
        public void d(VideoInfo videoInfo) {
            PlayerManagerImpl.this.Z(videoInfo);
        }

        @Override // o.ke3
        public void f(ie3 ie3Var, ie3 ie3Var2) {
            cr3.f(ie3Var2, "newQuality");
            PlayerManagerImpl.this.V(ie3Var, ie3Var2);
        }

        @Override // o.ke3
        public void g(boolean z, int i) {
            PlayerManagerImpl.this.Y(z, i);
        }

        @Override // o.ke3
        public void h() {
            Long l;
            Long l2;
            String str;
            Long l3;
            if (!PlayerManagerImpl.this.a) {
                PlayerManagerImpl playerManagerImpl = PlayerManagerImpl.this;
                playerManagerImpl.S(false, playerManagerImpl.n);
            }
            PlayerManagerImpl.this.n = "others";
            String str2 = PlayerManagerImpl.this.b;
            IPlayer iPlayer = PlayerManagerImpl.this.d;
            Long l4 = null;
            if (iPlayer != null) {
                l = Long.valueOf(iPlayer.getCurrentPosition());
            } else {
                l = null;
            }
            IPlayer iPlayer2 = PlayerManagerImpl.this.d;
            if (iPlayer2 != null) {
                l2 = Long.valueOf(iPlayer2.getDuration());
            } else {
                l2 = null;
            }
            ProductionEnv.debugLog(str2, "Cache position: " + l + ", duration: " + l2);
            VideoPlayInfo videoPlayInfo = PlayerManagerImpl.this.f;
            if (videoPlayInfo != null) {
                str = videoPlayInfo.videoUrl;
            } else {
                str = null;
            }
            IPlayer iPlayer3 = PlayerManagerImpl.this.d;
            if (iPlayer3 != null) {
                l3 = Long.valueOf(iPlayer3.getCurrentPosition());
            } else {
                l3 = null;
            }
            IPlayer iPlayer4 = PlayerManagerImpl.this.d;
            if (iPlayer4 != null) {
                l4 = Long.valueOf(iPlayer4.getDuration());
            }
            dq8 dq8Var = dq8.a;
            if (str != null && l3 != null && l4 != null) {
                dq8Var.c(str, l3.longValue(), l4.longValue());
            }
        }
    }

    public PlayerManagerImpl() {
        this(false, 1, null);
    }

    public static final Boolean I() {
        boolean z;
        gn6.g("check_1");
        if (com.phoenix.download.b.c() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final void J(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void K(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    public final void F() {
        ReceiverMonitor.d().i(this.i);
    }

    public final void G(com.snaptube.playerv2.views.b bVar, VideoPlayInfo videoPlayInfo, boolean z) {
        long j;
        VideoDetailInfo videoDetailInfo;
        IPlayer iPlayer = this.d;
        if (iPlayer == null) {
            return;
        }
        iPlayer.t();
        com.snaptube.playerv2.views.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.o();
            k(bVar2);
        }
        iPlayer.u(bVar.getContainerView());
        bVar.C();
        bVar.t(iPlayer);
        if (this.a && z) {
            bVar.W(!iPlayer.getPlayWhenReady());
        }
        if (this.e != null) {
            b0(bVar, iPlayer);
        } else {
            if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
                j = videoDetailInfo.a();
            } else {
                j = 0;
            }
            bVar.h(0L, j);
        }
        this.e = bVar;
        i(bVar);
    }

    public final void H() {
        f0();
        e g = e.b(new Callable() { // from class: o.nu5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean I;
                I = PlayerManagerImpl.I();
                return I;
            }
        }).g(pu6.d());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.playerv2.manager.PlayerManagerImpl$checkIsDownloadingWhenPlayStart$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                VideoPlayInfo videoPlayInfo;
                if (cr3.a(bool, Boolean.TRUE) && (videoPlayInfo = PlayerManagerImpl.this.f) != null) {
                    videoPlayInfo.isDownloadingWhenStart = true;
                }
            }
        };
        this.k = g.d(new w3() { // from class: o.ou5
            @Override // o.w3
            public final void call(Object obj) {
                PlayerManagerImpl.J(vu2.this, obj);
            }
        }, new w3() { // from class: o.pu5
            @Override // o.w3
            public final void call(Object obj) {
                PlayerManagerImpl.K((Throwable) obj);
            }
        });
    }

    public final void L(IPlayer iPlayer, VideoPlayInfo videoPlayInfo) {
        String str;
        if (iPlayer instanceof ExoPlayerImpl) {
            z26 a2 = com.snaptube.videoPlayer.preload.a.r().a(videoPlayInfo.videoDetailInfo);
            videoPlayInfo.hasBufferedTargetSize = a2.f();
            videoPlayInfo.hasPreresolvedUrl = a2.g();
            long j = 1024;
            videoPlayInfo.prebufferedSize = a2.a() / j;
            videoPlayInfo.preloadQuality = a2.c();
            if (ProductionEnv.isLoggable()) {
                VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
                if (videoDetailInfo != null) {
                    str = videoDetailInfo.l;
                } else {
                    str = null;
                }
                String str2 = "Video preload state:\n    title: " + str + "\n    url: " + videoPlayInfo.videoUrl + "\n    isUrlParsed: " + videoPlayInfo.hasPreresolvedUrl + "\n    prebufferedSize: " + videoPlayInfo.prebufferedSize + " KB\n    targetBufferedSize: " + (a2.d() / j) + " KB\n    hasBufferedTargetSize: " + videoPlayInfo.hasBufferedTargetSize + "\n    video length: " + (a2.e() / j) + " KB\n    video duration: " + a2.b() + "s\n    preloadQuality: " + videoPlayInfo.preloadQuality;
                if (a2.g() && a2.f()) {
                    ProductionEnv.d("preload", str2);
                } else {
                    ProductionEnv.errorLog("preload", str2);
                }
            }
        }
    }

    public final void M() {
        F();
        f0();
        r56 r56Var = this.j;
        if (r56Var != null) {
            r56Var.i();
        }
        this.j = null;
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            iPlayer.j(this.s);
        }
        IPlayer iPlayer2 = this.d;
        if (iPlayer2 != null) {
            iPlayer2.t();
        }
        this.d = null;
        if (!this.a) {
            this.f = null;
        }
        X();
        com.snaptube.playerv2.views.b bVar = this.e;
        if (bVar != null) {
            k(bVar);
        }
        this.e = null;
    }

    public long N() {
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            return iPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public final long O() {
        String str;
        VideoPlayInfo videoPlayInfo = this.f;
        if (videoPlayInfo == null) {
            return 0L;
        }
        VideoDetailInfo videoDetailInfo = null;
        if (videoPlayInfo != null) {
            str = videoPlayInfo.videoUrl;
        } else {
            str = null;
        }
        if (str == null) {
            return 0L;
        }
        if (videoPlayInfo != null) {
            videoDetailInfo = videoPlayInfo.videoDetailInfo;
        }
        if (videoDetailInfo == null) {
            return 0L;
        }
        long a2 = dq8.a.a(str);
        long j = videoPlayInfo.position;
        long j2 = videoDetailInfo.M;
        if (j <= j2) {
            j = this.r;
            if (j <= j2) {
                if (a2 <= 0) {
                    a2 = 0;
                }
                videoPlayInfo.position = j2;
                this.r = 0L;
                return a2;
            }
        }
        a2 = j - j2;
        videoPlayInfo.position = j2;
        this.r = 0L;
        return a2;
    }

    public final void P() {
        long j;
        bq8 bq8Var = this.l;
        if (bq8Var != null) {
            bq8Var.i(bq8Var.c() + 1);
            long d = bq8Var.d();
            VideoPlayInfo videoPlayInfo = this.f;
            if (videoPlayInfo != null) {
                j = videoPlayInfo.hasPlayedTime;
            } else {
                j = 0;
            }
            bq8Var.j(d + j);
        }
    }

    public final void Q() {
        IPlayer iPlayer = this.d;
        VideoPlayInfo videoPlayInfo = this.f;
        if (iPlayer != null && videoPlayInfo != null) {
            L(iPlayer, videoPlayInfo);
        }
        oh3 oh3Var = this.g;
        if (oh3Var != null) {
            oh3Var.c();
        }
        if (this.p) {
            R();
        }
    }

    public final void R() {
        VideoPlayInfo videoPlayInfo;
        oh3 oh3Var = this.g;
        if (oh3Var != null && oh3Var.h()) {
            if (this.a && (videoPlayInfo = this.f) != null && videoPlayInfo.startPlayTime == 0 && videoPlayInfo != null) {
                videoPlayInfo.startPlayTime = SystemClock.elapsedRealtime();
            }
            oh3 oh3Var2 = this.g;
            if (oh3Var2 != null) {
                oh3Var2.g();
            }
            oh3 oh3Var3 = this.g;
            if (oh3Var3 != null) {
                oh3Var3.a(this.l);
                return;
            }
            return;
        }
        this.p = true;
    }

    public final void S(boolean z, String str) {
        oh3 oh3Var;
        this.p = false;
        P();
        oh3 oh3Var2 = this.g;
        if (oh3Var2 != null) {
            oh3Var2.f(str);
        }
        if (this.a) {
            if (!z && (oh3Var = this.g) != null) {
                oh3Var.e(this.l, str);
            }
            VideoPlayInfo videoPlayInfo = this.f;
            if (videoPlayInfo != null) {
                videoPlayInfo.reset();
            }
            VideoPlayInfo videoPlayInfo2 = this.f;
            if (videoPlayInfo2 != null) {
                videoPlayInfo2.startPlayTime = 0L;
            }
        }
    }

    public final void T(Exception exc) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Long l;
        Integer num;
        Long l2;
        String str = this.b;
        String simpleName = exc.getClass().getSimpleName();
        String message = exc.getMessage();
        Long l3 = null;
        if (message == null) {
            Throwable cause = exc.getCause();
            if (cause != null) {
                message = cause.getMessage();
            } else {
                message = null;
            }
        }
        ProductionEnv.errorLog(str, "On playback occur error. error: " + simpleName + ", message: " + message);
        ProductionEnv.printStacktrace(exc);
        boolean z5 = true;
        if (exc instanceof NetworkDisconnectedException) {
            VideoPlayInfo videoPlayInfo = this.f;
            if (videoPlayInfo != null) {
                IPlayer iPlayer = this.d;
                if (iPlayer != null) {
                    l2 = Long.valueOf(iPlayer.getCurrentPosition());
                } else {
                    l2 = null;
                }
                videoPlayInfo.position = l2.longValue();
            }
        } else {
            if (exc instanceof PlayerInitializationException) {
                z = true;
            } else {
                z = exc instanceof VideoIncompatibleWithH5Exception;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = exc instanceof VideoIncompatibleWithIFrameException;
            }
            if (!z2) {
                if (exc instanceof InvalidParameterException) {
                    z3 = true;
                } else {
                    z3 = exc instanceof ExtractFailedException;
                }
                if (z3) {
                    z4 = true;
                } else {
                    z4 = exc instanceof MediaSourceNotFoundException;
                }
                if (z4) {
                    VideoPlayInfo videoPlayInfo2 = this.f;
                    if (videoPlayInfo2 != null) {
                        if (videoPlayInfo2 != null) {
                            num = Integer.valueOf(videoPlayInfo2.retryTime + 1);
                        } else {
                            num = null;
                        }
                        videoPlayInfo2.retryTime = num.intValue();
                    }
                } else if (exc instanceof MediaSourceException) {
                    if (!z35.B(GlobalConfig.getAppContext())) {
                        VideoPlayInfo videoPlayInfo3 = this.f;
                        if (videoPlayInfo3 != null) {
                            IPlayer iPlayer2 = this.d;
                            if (iPlayer2 != null) {
                                l = Long.valueOf(iPlayer2.getCurrentPosition());
                            } else {
                                l = null;
                            }
                            videoPlayInfo3.position = l.longValue();
                        }
                    } else {
                        ProductionEnv.throwExceptForDebugging(exc);
                    }
                } else {
                    ProductionEnv.throwExceptForDebugging(exc);
                }
            }
            z5 = false;
        }
        VideoPlayInfo videoPlayInfo4 = this.f;
        if (videoPlayInfo4 != null) {
            IPlayer iPlayer3 = this.d;
            if (iPlayer3 != null) {
                l3 = Long.valueOf(iPlayer3.getCurrentPosition());
            }
            videoPlayInfo4.playPosition = l3.longValue();
        }
        if (!z5) {
            oh3 oh3Var = this.g;
            if (oh3Var != null) {
                oh3Var.b(exc);
            }
            for (me3 me3Var : this.h) {
                me3Var.c(exc);
            }
        }
    }

    public final void U(long j, long j2) {
        ProductionEnv.debugLog("PlaybackProgress", "position: " + j + ", duration: " + j2);
        for (me3 me3Var : this.h) {
            me3Var.h(j, j2);
        }
    }

    public final void V(ie3 ie3Var, ie3 ie3Var2) {
        for (me3 me3Var : this.h) {
            me3Var.f(ie3Var, ie3Var2);
        }
    }

    public final void W() {
        String str;
        String str2 = this.b;
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            str = iPlayer.getName();
        } else {
            str = null;
        }
        ProductionEnv.debugLog(str2, "On player attached. player: " + str);
        for (me3 me3Var : this.h) {
            me3Var.C();
        }
    }

    public final void X() {
        ProductionEnv.debugLog(this.b, "On player detached");
        for (me3 me3Var : this.h) {
            me3Var.o();
        }
    }

    public final void Y(boolean z, int i) {
        String str;
        String str2;
        VideoDetailInfo videoDetailInfo;
        ThirdPartyVideo thirdPartyVideo;
        oh3 oh3Var;
        Integer num;
        Integer num2 = this.m;
        if (num2 != null && num2.intValue() == 4 && (num = this.m) != null && num.intValue() == i) {
            return;
        }
        if (z && i == 3) {
            r56 r56Var = this.j;
            if (r56Var != null) {
                r56Var.g();
            }
        } else {
            r56 r56Var2 = this.j;
            if (r56Var2 != null) {
                r56Var2.i();
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 10001) {
                            if (i == 10003) {
                                ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: PREPARING");
                                if ((this.d instanceof ExoPlayerImpl) && (oh3Var = this.g) != null) {
                                    oh3Var.d();
                                }
                                FeedVideoGuide.h.c(this.f);
                            }
                        } else {
                            ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: EXTRACTING");
                        }
                    } else {
                        ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: ENDED");
                    }
                } else {
                    ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: READY");
                    qo8 a2 = qo8.c.a();
                    VideoPlayInfo videoPlayInfo = this.f;
                    if (videoPlayInfo != null) {
                        str = videoPlayInfo.videoUrl;
                    } else {
                        str = null;
                    }
                    if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null && (thirdPartyVideo = videoDetailInfo.X) != null) {
                        str2 = thirdPartyVideo.getPackageName();
                    } else {
                        str2 = null;
                    }
                    qo8.f(a2, str, str2, false, 4, null);
                    if (!this.a) {
                        R();
                    } else {
                        VideoPlayInfo videoPlayInfo2 = this.f;
                        if (videoPlayInfo2 != null && videoPlayInfo2.durationFromPrepareTilReady == 0 && videoPlayInfo2 != null) {
                            videoPlayInfo2.durationFromPrepareTilReady = SystemClock.elapsedRealtime() - this.f387o;
                        }
                    }
                }
            } else {
                ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: BUFFERING");
            }
        } else {
            ProductionEnv.debugLog(this.b, "playWhenReady: " + z + ", state: IDLE");
        }
        this.m = Integer.valueOf(i);
        for (me3 me3Var : this.h) {
            me3Var.g(z, i);
        }
    }

    public final void Z(VideoInfo videoInfo) {
        ProductionEnv.debugLog(this.b, "onRenderedFirstFrame");
        if (this.a) {
            VideoPlayInfo videoPlayInfo = this.f;
            if (videoPlayInfo != null && videoPlayInfo.durationFromPrepareTilReady == 0 && videoPlayInfo != null) {
                videoPlayInfo.durationFromPrepareTilReady = SystemClock.elapsedRealtime() - this.f387o;
            }
            R();
        }
        for (me3 me3Var : this.h) {
            me3Var.d(videoInfo);
        }
    }

    @Override // o.le3
    public Integer a() {
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            return Integer.valueOf(iPlayer.getPlaybackState());
        }
        return null;
    }

    public final void a0(int i, int i2) {
        String str = this.b;
        ProductionEnv.debugLog(str, "Video size changed. width: " + i + ", height: " + i2);
        for (me3 me3Var : this.h) {
            me3Var.a(i, i2);
        }
    }

    @Override // o.le3
    public boolean b() {
        IPlayer iPlayer;
        IPlayer iPlayer2 = this.d;
        if (iPlayer2 != null && iPlayer2.getPlayWhenReady() && (iPlayer = this.d) != null && iPlayer.getPlaybackState() == 3) {
            return true;
        }
        return false;
    }

    public final void b0(me3 me3Var, IPlayer iPlayer) {
        Exception playbackError = iPlayer.getPlaybackError();
        if (playbackError != null) {
            me3Var.c(playbackError);
            return;
        }
        if (me3Var instanceof com.snaptube.playerv2.views.b) {
            ((com.snaptube.playerv2.views.b) me3Var).b0(iPlayer.getCurrentPosition(), iPlayer.getDuration(), false);
        } else {
            me3Var.h(iPlayer.getCurrentPosition(), iPlayer.getDuration());
        }
        me3Var.g(iPlayer.getPlayWhenReady(), iPlayer.getPlaybackState());
        ie3 f = iPlayer.f();
        if (f != null) {
            me3Var.f(null, f);
        }
    }

    @Override // o.le3
    public void c(long j, boolean z) {
        IPlayer iPlayer = this.d;
        if (iPlayer == null) {
            return;
        }
        iPlayer.c(j, z);
    }

    public final void c0(float f) {
        this.c = f;
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            iPlayer.setVolume(f);
        }
    }

    @Override // o.le3
    public void d(com.snaptube.playerv2.views.b bVar, VideoPlayInfo videoPlayInfo, me3 me3Var) {
        boolean b2;
        boolean z;
        String str;
        VideoPlayInfo videoPlayInfo2;
        cr3.f(bVar, "component");
        cr3.f(videoPlayInfo, "playInfo");
        OnlinePlayerProvider onlinePlayerProvider = OnlinePlayerProvider.a;
        IPlayer b3 = onlinePlayerProvider.b();
        b2 = qu5.b(videoPlayInfo, b3);
        if (b2 && !this.a) {
            z = true;
        } else {
            z = false;
        }
        if (this.a) {
            if (this.d == null) {
                this.d = d82.a.d();
            }
        } else if (z) {
            this.d = b3;
        } else {
            if (b3 != null) {
                b3.stop();
            }
            this.d = onlinePlayerProvider.e(videoPlayInfo, false);
        }
        IPlayer iPlayer = this.d;
        if (iPlayer == null) {
            return;
        }
        String str2 = this.b;
        String name = iPlayer.getName();
        if (b3 != null) {
            str = b3.getName();
        } else {
            str = null;
        }
        ProductionEnv.debugLog(str2, "Use player: " + name + ", last player: " + str);
        G(bVar, videoPlayInfo, false);
        if (me3Var != null) {
            i(me3Var);
        }
        W();
        this.f = videoPlayInfo;
        this.g = new PlaybackEventLogger(iPlayer, videoPlayInfo);
        this.j = new r56(iPlayer, this.t);
        iPlayer.s(this.s);
        c0(this.c);
        if (z) {
            if (me3Var != null) {
                b0(me3Var, iPlayer);
            }
            e0();
            return;
        }
        if (!this.a && (videoPlayInfo2 = this.f) != null) {
            videoPlayInfo2.reset();
        }
        this.f387o = SystemClock.elapsedRealtime();
        H();
        d0(videoPlayInfo);
        int a2 = bq8.g.a(bVar, videoPlayInfo);
        bq8 bq8Var = this.l;
        if (bq8Var == null) {
            bq8Var = new bq8(a2, 0L, 0L, 0, false, false, 62, null);
        }
        if (bq8Var.e() != a2 || videoPlayInfo.playMode != 3) {
            bq8Var = new bq8(a2, 0L, 0L, 0, false, false, 62, null);
        }
        this.l = bq8Var;
        if (!this.a) {
            Q();
        }
        long O = O();
        bVar.b0(O, videoPlayInfo.videoDetailInfo.a(), false);
        iPlayer.q(videoPlayInfo, O);
    }

    public final void d0(VideoPlayInfo videoPlayInfo) {
        this.i = new ap8(videoPlayInfo);
        ReceiverMonitor.d().c(this.i);
    }

    @Override // o.ha4
    public void e(boolean z, String str) {
        cr3.f(str, "triggerTag");
        S(z, str);
    }

    public final void e0() {
        VideoPlayInfo videoPlayInfo;
        r56 r56Var;
        IPlayer iPlayer = this.d;
        if (iPlayer == null || (videoPlayInfo = this.f) == null) {
            return;
        }
        videoPlayInfo.resetPlayer = true;
        if (iPlayer.getPlaybackError() == null && iPlayer.getPlaybackState() != 10001 && iPlayer.getPlaybackState() != 10003) {
            iPlayer.l(videoPlayInfo);
            iPlayer.setPlayWhenReady(videoPlayInfo.playWhenReady);
        } else {
            iPlayer.q(videoPlayInfo, O());
        }
        if (iPlayer.getPlayWhenReady() && iPlayer.getPlaybackState() == 3 && (r56Var = this.j) != null) {
            r56Var.g();
        }
    }

    @Override // o.le3
    public void f() {
        r56 r56Var = this.j;
        if (r56Var != null) {
            r56Var.i();
        }
    }

    public final void f0() {
        qr7 qr7Var = this.k;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }

    @Override // o.le3
    public void g(boolean z, boolean z2, String str, boolean z3) {
        oh3 oh3Var;
        IPlayer iPlayer = this.d;
        if (iPlayer == null) {
            return;
        }
        if (!z) {
            M();
        } else if (je3.a(iPlayer)) {
        } else {
            if (str == null) {
                str = "others";
            }
            this.n = str;
            if (!z2 && !this.a && (oh3Var = this.g) != null) {
                oh3Var.e(this.l, str);
            }
            if (z3) {
                this.r = N();
            }
            iPlayer.stop();
            if (this.a) {
                d82.a.f(iPlayer);
            }
        }
    }

    @Override // o.ha4
    public void h() {
        Q();
    }

    @Override // o.le3
    public void i(me3 me3Var) {
        cr3.f(me3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.h.add(me3Var);
    }

    @Override // o.le3
    public void j(boolean z) {
        this.q = z;
        if (z) {
            c0(0.0f);
        }
    }

    @Override // o.le3
    public void k(me3 me3Var) {
        cr3.f(me3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.h.remove(me3Var);
    }

    @Override // o.le3
    public boolean l() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // o.le3
    public void m(com.snaptube.playerv2.views.b bVar) {
        cr3.f(bVar, "component");
        G(bVar, null, true);
    }

    @Override // o.le3
    public void n(boolean z) {
        r56 r56Var = this.j;
        if (r56Var != null) {
            r56Var.d(z);
        }
    }

    @Override // o.le3
    public void pause() {
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            iPlayer.setPlayWhenReady(false);
        }
    }

    @Override // o.le3
    public void play() {
        IPlayer iPlayer = this.d;
        if (iPlayer != null) {
            iPlayer.setPlayWhenReady(true);
        }
    }

    @Override // o.le3
    public void setVolume(float f) {
        if (this.q || this.c == f) {
            return;
        }
        c0(f);
    }

    public PlayerManagerImpl(boolean z) {
        this.a = z;
        this.b = PlayerManagerImpl.class.getSimpleName();
        this.c = 1.0f;
        this.h = new CopyOnWriteArraySet();
        this.n = "others";
        this.s = new b();
        this.t = new a();
    }

    public /* synthetic */ PlayerManagerImpl(boolean z, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z);
    }
}
