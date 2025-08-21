package com.snaptube.playerv2.log;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.playerv2.log.PlaybackEventLogger;
import com.snaptube.playerv2.player.ExoPlayerImpl;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.playerv2.player.WebViewPlayerImpl;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.b;
import o.at5;
import o.bq8;
import o.cr3;
import o.dd8;
import o.fb1;
import o.fk5;
import o.gb9;
import o.i14;
import o.ie3;
import o.nf1;
import o.nf3;
import o.oh3;
import o.pu2;
import o.qr5;
import o.tr5;
import o.tu2;
import o.um1;
import o.uu5;
import o.vu2;
import o.w3;
import o.x18;
import o.zf3;
import o.zo8;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes3.dex */
public final class PlaybackEventLogger implements oh3 {
    public static final a i = new a(null);
    public static final String j = PlaybackEventLogger.class.getSimpleName();
    public static final ExecutorService k = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: o.ss5
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread R;
            R = PlaybackEventLogger.R(runnable);
            return R;
        }
    });
    public final IPlayer a;
    public final VideoPlayInfo b;
    public int c;
    public int d;
    public zf3 e;
    public final Context f;
    public final qr5 g;
    public final i14 h;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public PlaybackEventLogger(IPlayer iPlayer, VideoPlayInfo videoPlayInfo) {
        cr3.f(iPlayer, "mPlayer");
        cr3.f(videoPlayInfo, "mPlayInfo");
        this.a = iPlayer;
        this.b = videoPlayInfo;
        Context y = PhoenixApplication.y();
        this.f = y;
        this.g = qr5.v(y);
        this.h = b.b(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$hasWindowPlayPermission$2
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(WindowPlayUtils.hasWindowPlayPermission());
            }
        });
        zf3 K0 = ((com.snaptube.premium.app.a) fb1.b(y)).K0();
        cr3.e(K0, "getAppComponent<AppCompo…Context).sensorsTracker()");
        this.e = K0;
    }

    public static final void H(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void I(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    public static final c K(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final c M(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final void N(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void O(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    public static final void Q(tu2 tu2Var) {
        cr3.f(tu2Var, "$body");
        tu2Var.invoke();
    }

    public static final Thread R(Runnable runnable) {
        return new Thread(runnable);
    }

    public final zf3 A() {
        return this.e;
    }

    public final long B() {
        return this.a.getDuration();
    }

    public final nf3 C(String str) {
        String str2;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("VideoPlay");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("player_info", this.a.getName());
        ie3 f = this.a.f();
        if (f != null) {
            str2 = f.getAlias();
        } else {
            str2 = null;
        }
        reportPropertyBuilder.setProperty(Format.Fields.QUALITY, str2);
        reportPropertyBuilder.setProperty("position_source", this.b.videoDetailInfo.g);
        VideoDetailInfo videoDetailInfo = this.b.videoDetailInfo;
        cr3.e(videoDetailInfo, "mPlayInfo.videoDetailInfo");
        reportPropertyBuilder.setProperty("ytb_content_type", F(videoDetailInfo));
        return reportPropertyBuilder;
    }

    public final String D() {
        return GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0).getString("key.signature_script_url", null);
    }

    public final long E(VideoPlayInfo videoPlayInfo) {
        long B;
        VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
        if (videoDetailInfo != null) {
            B = videoDetailInfo.a();
        } else {
            B = B();
        }
        return Math.min(B, videoPlayInfo.playPosition);
    }

    public final String F(VideoDetailInfo videoDetailInfo) {
        if (gb9.i(videoDetailInfo.n)) {
            return "shorts_video";
        }
        return "non_shorts_video";
    }

    public final void G(VideoPlayInfo videoPlayInfo) {
        c x = this.g.x(videoPlayInfo);
        final PlaybackEventLogger$insertLogToDb$1 playbackEventLogger$insertLogToDb$1 = new vu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$insertLogToDb$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return dd8.a;
            }

            public final void invoke(Long l) {
                String str;
                str = PlaybackEventLogger.j;
                ProductionEnv.debugLog(str, "insertLogToDb result: " + l);
            }
        };
        x.s0(new w3() { // from class: o.ts5
            @Override // o.w3
            public final void call(Object obj) {
                PlaybackEventLogger.H(vu2.this, obj);
            }
        }, new w3() { // from class: o.us5
            @Override // o.w3
            public final void call(Object obj) {
                PlaybackEventLogger.I((Throwable) obj);
            }
        });
    }

    public final c J() {
        c U = this.g.U();
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logUnTrackInfo$1
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends Integer> invoke(List<VideoPlayInfo> list) {
                qr5 qr5Var;
                cr3.e(list, "videoPlayInfos");
                PlaybackEventLogger playbackEventLogger = PlaybackEventLogger.this;
                for (VideoPlayInfo videoPlayInfo : list) {
                    cr3.e(videoPlayInfo, "item");
                    playbackEventLogger.S(videoPlayInfo);
                }
                qr5Var = PlaybackEventLogger.this.g;
                return qr5Var.o();
            }
        };
        c F = U.F(new pu2() { // from class: o.vs5
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c K;
                K = PlaybackEventLogger.K(vu2.this, obj);
                return K;
            }
        });
        cr3.e(F, "private fun logUnTrackIn…er.clearAsync()\n    }\n  }");
        return F;
    }

    public final void L(String str, boolean z) {
        if (!this.a.g()) {
            return;
        }
        c Y = this.g.Y(this.b);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$recordEndTimes$1
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends Integer> invoke(Boolean bool) {
                String str2;
                c<? extends Integer> J;
                str2 = PlaybackEventLogger.j;
                ProductionEnv.debugLog(str2, "removeAsync " + bool);
                J = PlaybackEventLogger.this.J();
                return J;
            }
        };
        c F = Y.F(new pu2() { // from class: o.ws5
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c M;
                M = PlaybackEventLogger.M(vu2.this, obj);
                return M;
            }
        });
        final PlaybackEventLogger$recordEndTimes$2 playbackEventLogger$recordEndTimes$2 = new vu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$recordEndTimes$2
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                String str2;
                str2 = PlaybackEventLogger.j;
                ProductionEnv.debugLog(str2, "logUnTrackInfo " + num);
            }
        };
        F.s0(new w3() { // from class: o.xs5
            @Override // o.w3
            public final void call(Object obj) {
                PlaybackEventLogger.N(vu2.this, obj);
            }
        }, new w3() { // from class: o.ys5
            @Override // o.w3
            public final void call(Object obj) {
                PlaybackEventLogger.O((Throwable) obj);
            }
        });
        int i2 = this.d + 1;
        this.d = i2;
        int i3 = this.c;
        if (i2 != i3) {
            String str2 = "hasError: " + z + ", errorStr: " + str + ", logPlayTimes: " + i3 + ", logEndTimes: " + i2 + ", mPlayInfo: " + this.b;
            ProductionEnv.debugLog(j, str2);
            if (!NonFatalConsts.f(str2)) {
                ProductionEnv.throwExceptForDebugging("PlayBackEventException", new IllegalArgumentException(str2));
            }
            this.c = 0;
            this.d = 0;
        }
    }

    public final void P(final tu2 tu2Var) {
        k.execute(new Runnable() { // from class: o.zs5
            @Override // java.lang.Runnable
            public final void run() {
                PlaybackEventLogger.Q(tu2.this);
            }
        });
    }

    public final void S(VideoPlayInfo videoPlayInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Map b;
        if (!videoPlayInfo.hasLogStop && !videoPlayInfo.hasLogError) {
            videoPlayInfo.hasLogStop = true;
            nf3 property = new ReportPropertyBuilder().setEventName("VideoPlay").setAction("online_playback.play_stop").setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.hasWindowPlayPermission())).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch())).setProperty("float_windows_play_duration", 0).setProperty("player_style", String.valueOf(videoPlayInfo.screenMode)).setProperty("player_info", videoPlayInfo.playerName).setProperty("content_url", videoPlayInfo.videoUrl);
            zo8 zo8Var = zo8.a;
            nf3 property2 = property.setProperty("position_source", zo8Var.b(videoPlayInfo.pos)).setProperty("play_position", -2);
            cr3.e(property2, "ReportPropertyBuilder()\n…ITION, POSITION_UN_TRACK)");
            VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
            String str7 = null;
            if (videoDetailInfo != null) {
                str = videoDetailInfo.O;
            } else {
                str = null;
            }
            nf3 d = at5.d(property2, "refer_url", str);
            VideoDetailInfo videoDetailInfo2 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo2 != null) {
                str2 = videoDetailInfo2.P;
            } else {
                str2 = null;
            }
            nf3 d2 = at5.d(d, "query", str2);
            VideoDetailInfo videoDetailInfo3 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo3 != null) {
                str3 = videoDetailInfo3.Q;
            } else {
                str3 = null;
            }
            nf3 d3 = at5.d(d2, "query_from", str3);
            VideoDetailInfo videoDetailInfo4 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo4 != null) {
                str4 = videoDetailInfo4.T;
            } else {
                str4 = null;
            }
            nf3 property3 = at5.d(d3, "card_pos", str4).setProperty("position", 4);
            VideoDetailInfo videoDetailInfo5 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo5 != null) {
                str5 = videoDetailInfo5.R;
            } else {
                str5 = null;
            }
            nf3 property4 = property3.setProperty("video_collection_style", zo8Var.f(str5));
            cr3.e(property4, "ReportPropertyBuilder()\n…ideoDetailInfo?.listUrl))");
            VideoDetailInfo videoDetailInfo6 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo6 != null) {
                str6 = videoDetailInfo6.S;
            } else {
                str6 = null;
            }
            nf3 d4 = at5.d(property4, BaseYoutubeDataAdapter.YTB_PLAYLIST, str6);
            VideoDetailInfo videoDetailInfo7 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo7 != null) {
                str7 = videoDetailInfo7.R;
            }
            nf3 property5 = at5.d(d4, BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(str7)).setProperty("seek_times", Integer.valueOf(this.b.seekTimes)).setProperty("progress_bar_drag_backward_duration", Long.valueOf(this.b.seekBarTotalDragBackwardDuration)).setProperty("progress_bar_drag_forward_duration", Long.valueOf(this.b.seekBarTotalDragForwardDuration));
            VideoDetailInfo videoDetailInfo8 = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo8 != null && (b = videoDetailInfo8.b()) != null) {
                for (Map.Entry entry : b.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        property5.setProperty((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            this.e.g(property5);
            ProductionEnv.debugLog("VideoPlayLogger", "event=online_playback.play_stop, pos_source=" + zo8.a.b(videoPlayInfo.pos));
        }
    }

    @Override // o.oh3
    public void a(bq8 bq8Var) {
        final tr5 e;
        if (bq8Var == null || bq8Var.a()) {
            return;
        }
        ProductionEnv.debugLog(j, "session started");
        bq8Var.k(SystemClock.elapsedRealtime());
        bq8Var.g(true);
        bq8Var.h(false);
        e = at5.e(this.b);
        final nf3 C = C("online_playback.play_merge_start");
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logPlaybackSessionStarted$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m105invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m105invoke() {
                boolean z;
                nf3 nf3Var = nf3.this;
                tr5 tr5Var = e;
                PlaybackEventLogger playbackEventLogger = this;
                at5.b(nf3Var, tr5Var);
                z = playbackEventLogger.z();
                nf3Var.setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(z));
                nf3Var.setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch()));
                nf3Var.setProperty("event_url", tr5Var.w());
                nf3Var.setProperty("buffer_duration_num", Long.valueOf(tr5Var.a()));
                nf3Var.setProperty("is_downloading", Boolean.valueOf(tr5Var.x()));
                nf3Var.setProperty("is_preload_quality_used", Boolean.valueOf(TextUtils.equals(tr5Var.q(), tr5Var.p())));
                at5.c(nf3Var, tr5Var.v());
                VideoDetailInfo v = tr5Var.v();
                if (v != null && v.B0 > 0 && !v.F0) {
                    nf3Var.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - v.B0));
                    v.F0 = true;
                }
                playbackEventLogger.A().g(nf3Var);
            }
        });
    }

    @Override // o.oh3
    public void b(final Exception exc) {
        final tr5 e;
        cr3.f(exc, "error");
        ProductionEnv.debugLog(j, "playback error");
        VideoPlayInfo videoPlayInfo = this.b;
        if (videoPlayInfo.hasLogStop) {
            return;
        }
        videoPlayInfo.hasLogError = true;
        L(exc.getMessage(), true);
        VideoPlayInfo videoPlayInfo2 = this.b;
        videoPlayInfo2.hasPlayedTime += videoPlayInfo2.playPosition - videoPlayInfo2.lastSoughtPosition;
        final long B = B() / 1000;
        final int playbackState = this.a.getPlaybackState();
        VideoPlayInfo videoPlayInfo3 = this.b;
        final long j2 = videoPlayInfo3.hasPlayedTime / 1000;
        final long E = E(videoPlayInfo3) / 1000;
        e = at5.e(this.b);
        final nf3 C = C("online_playback.error");
        this.b.updateReportInfoForEnd(C);
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logPlaybackError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m104invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m104invoke() {
                String D;
                nf3 nf3Var = nf3.this;
                tr5 tr5Var = e;
                Exception exc2 = exc;
                long j3 = B;
                int i2 = playbackState;
                long j4 = j2;
                long j5 = E;
                PlaybackEventLogger playbackEventLogger = this;
                at5.b(nf3Var, tr5Var);
                Throwable a2 = x18.a(exc2);
                nf3Var.setProperty("event_url", tr5Var.w());
                nf3Var.setProperty("error", exc2.getMessage());
                nf3Var.setProperty("error_name", exc2.getClass().getSimpleName());
                nf3Var.setProperty("cause", Log.getStackTraceString(a2));
                nf3Var.setProperty("video_duration", Long.valueOf(j3));
                nf3Var.setProperty("playback_state", Integer.valueOf(i2));
                nf3Var.setProperty("played_time", Long.valueOf(j4));
                nf3Var.setProperty("play_position", Long.valueOf(j5));
                at5.d(nf3Var, SiteExtractLog.INFO_EXCEPTION_STACK, tr5Var.d());
                D = playbackEventLogger.D();
                at5.d(nf3Var, "script_url", D);
                at5.c(nf3Var, tr5Var.v());
                this.A().g(nf3.this);
            }
        });
    }

    @Override // o.oh3
    public void c() {
        final tr5 e;
        ProductionEnv.debugLog(j, "video played");
        if (this.a.g()) {
            this.c++;
            this.b.playerName = this.a.getName();
            this.b.resetStartPlayTime();
            G(this.b);
        }
        e = at5.e(this.b);
        final nf3 C = C("online_playback.play_video");
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logVideoPlay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m109invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m109invoke() {
                boolean z;
                nf3 property = at5.b(nf3.this, e).setProperty("event_url", e.w());
                z = this.z();
                nf3 property2 = property.setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(z)).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch()));
                cr3.e(property2, "builder.addPlayInfoPrope…layUtils.getUserSwitch())");
                nf3 c = at5.c(at5.d(property2, "position_source", e.n()), e.v());
                VideoDetailInfo v = e.v();
                if (v != null && v.B0 > 0 && !v.G0) {
                    c.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - v.B0));
                    v.G0 = true;
                }
                this.A().g(nf3.this);
            }
        });
    }

    @Override // o.oh3
    public void d() {
        final tr5 e;
        if (this.b.hasLogExtractFinished) {
            return;
        }
        ProductionEnv.debugLog(j, "extract finished");
        this.b.hasLogExtractFinished = true;
        final String w = w();
        e = at5.e(this.b);
        final nf3 C = C("online_playback.finish_extract");
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logExtractFinished$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m103invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m103invoke() {
                nf3 property = at5.b(nf3.this, e).setProperty("duration_str", w);
                cr3.e(property, "builder.addPlayInfoPrope…STR, propertyDurationStr)");
                at5.c(property, e.v());
                this.A().g(nf3.this);
            }
        });
    }

    @Override // o.oh3
    public void e(bq8 bq8Var, final String str) {
        final tr5 e;
        cr3.f(str, "triggerTag");
        if (bq8Var == null || bq8Var.b()) {
            return;
        }
        ProductionEnv.debugLog(j, "session stopped");
        bq8Var.g(false);
        bq8Var.h(true);
        final long elapsedRealtime = (SystemClock.elapsedRealtime() - bq8Var.f()) / 1000;
        final long B = B() / 1000;
        final long d = bq8Var.d() / 1000;
        final int c = bq8Var.c();
        final long E = E(this.b) / 1000;
        e = at5.e(this.b);
        bq8Var.j(0L);
        bq8Var.i(0);
        final nf3 C = C("online_playback.play_merge_stop");
        this.b.updateReportInfoForEnd(C);
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logPlaybackSessionStopped$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m106invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m106invoke() {
                boolean z;
                nf3 nf3Var = nf3.this;
                tr5 tr5Var = e;
                PlaybackEventLogger playbackEventLogger = this;
                long j2 = B;
                long j3 = d;
                int i2 = c;
                long j4 = elapsedRealtime;
                long j5 = E;
                String str2 = str;
                at5.b(nf3Var, tr5Var);
                z = playbackEventLogger.z();
                nf3Var.setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(z));
                nf3Var.setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch()));
                nf3Var.setProperty("float_windows_play_duration", 0);
                nf3Var.setProperty("event_url", tr5Var.w());
                nf3Var.setProperty("video_duration", Long.valueOf(j2));
                nf3Var.setProperty("seek_times", Integer.valueOf(tr5Var.u()));
                nf3Var.setProperty("played_time", Long.valueOf(j3));
                nf3Var.setProperty("played_count", Integer.valueOf(i2));
                nf3Var.setProperty("buffer_duration_num", Long.valueOf(tr5Var.a()));
                nf3Var.setProperty("stay_duration_num", Long.valueOf(j4));
                nf3Var.setProperty("has_start_video", Boolean.valueOf(tr5Var.g()));
                nf3Var.setProperty("play_position", Long.valueOf(j5));
                nf3Var.setProperty("position", 3);
                nf3Var.setProperty("progress_bar_drag_backward_duration", Long.valueOf(tr5Var.s()));
                nf3Var.setProperty("progress_bar_drag_forward_duration", Long.valueOf(tr5Var.t()));
                nf3Var.setProperty("trigger_tag", str2);
                at5.d(nf3Var, SiteExtractLog.INFO_EXCEPTION_STACK, tr5Var.d());
                at5.c(nf3Var, tr5Var.v());
                playbackEventLogger.A().g(nf3Var);
            }
        });
    }

    @Override // o.oh3
    public void f(final String str) {
        final tr5 e;
        cr3.f(str, "triggerTag");
        VideoPlayInfo videoPlayInfo = this.b;
        if (!videoPlayInfo.hasLogStop && !videoPlayInfo.hasLogError) {
            ProductionEnv.debugLog(j, "playback stopped");
            this.b.hasLogStop = true;
            L(null, false);
            final long B = B() / 1000;
            final long y = y();
            VideoPlayInfo videoPlayInfo2 = this.b;
            final boolean z = videoPlayInfo2.hasLogStart;
            final long E = E(videoPlayInfo2) / 1000;
            e = at5.e(this.b);
            final nf3 C = C("online_playback.play_stop");
            this.b.updateReportInfoForEnd(C);
            P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logPlaybackStopped$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m108invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m108invoke() {
                    boolean z2;
                    nf3 nf3Var = nf3.this;
                    tr5 tr5Var = e;
                    PlaybackEventLogger playbackEventLogger = this;
                    long j2 = B;
                    long j3 = y;
                    boolean z3 = z;
                    long j4 = E;
                    String str2 = str;
                    at5.b(nf3Var, tr5Var);
                    z2 = playbackEventLogger.z();
                    nf3Var.setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(z2));
                    nf3Var.setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch()));
                    nf3Var.setProperty("float_windows_play_duration", 0);
                    nf3Var.setProperty("event_url", tr5Var.w());
                    nf3Var.setProperty("video_duration", Long.valueOf(j2));
                    nf3Var.setProperty("seek_times", Integer.valueOf(tr5Var.u()));
                    nf3Var.setProperty("played_time", Long.valueOf(tr5Var.h() / 1000));
                    nf3Var.setProperty("buffer_duration_num", Long.valueOf(tr5Var.a()));
                    nf3Var.setProperty("stay_duration_num", Long.valueOf(j3));
                    nf3Var.setProperty("has_start_video", Boolean.valueOf(z3));
                    nf3Var.setProperty("play_position", Long.valueOf(j4));
                    nf3Var.setProperty("position", 3);
                    nf3Var.setProperty("progress_bar_drag_backward_duration", Long.valueOf(tr5Var.s()));
                    nf3Var.setProperty("progress_bar_drag_forward_duration", Long.valueOf(tr5Var.t()));
                    nf3Var.setProperty("trigger_tag", str2);
                    at5.d(nf3Var, SiteExtractLog.INFO_EXCEPTION_STACK, tr5Var.d());
                    at5.c(nf3Var, tr5Var.v());
                    this.A().g(nf3.this);
                }
            });
        }
    }

    @Override // o.oh3
    public void g() {
        final tr5 e;
        if (this.b.hasLogStart) {
            return;
        }
        ProductionEnv.debugLog(j, "playback started");
        this.b.hasLogStart = true;
        IPlayer iPlayer = this.a;
        if (iPlayer instanceof WebViewPlayerImpl) {
            uu5.D(this.f);
        } else if (iPlayer instanceof ExoPlayerImpl) {
            uu5.y(this.f);
        }
        this.b.bufferDuration = x();
        e = at5.e(this.b);
        VideoPlayInfo videoPlayInfo = this.b;
        videoPlayInfo.durationFromPrepareTilReady = -1L;
        String str = videoPlayInfo.videoUrl;
        String str2 = videoPlayInfo.quality;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b.startPlayTime;
        ProductionEnv.debugLog("Preload", "start video: " + str + " \n quality: [" + str2 + "] cost: " + elapsedRealtime + "ms");
        final nf3 C = C("online_playback.video_start");
        P(new tu2() { // from class: com.snaptube.playerv2.log.PlaybackEventLogger$logPlaybackStarted$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m107invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m107invoke() {
                boolean z;
                nf3 nf3Var = nf3.this;
                tr5 tr5Var = e;
                PlaybackEventLogger playbackEventLogger = this;
                at5.b(nf3Var, tr5Var);
                z = playbackEventLogger.z();
                nf3Var.setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(z));
                nf3Var.setProperty("is_app_float_windows_play_auth", Boolean.valueOf(WindowPlayUtils.getUserSwitch()));
                nf3Var.setProperty("event_url", tr5Var.w());
                nf3Var.setProperty("buffer_duration_num", Long.valueOf(tr5Var.a()));
                nf3Var.setProperty("is_downloading", Boolean.valueOf(tr5Var.x()));
                nf3Var.setProperty("is_preload_quality_used", Boolean.valueOf(TextUtils.equals(tr5Var.q(), tr5Var.p())));
                nf3Var.setProperty("elapsed", Long.valueOf(tr5Var.c()));
                nf3Var.setProperty("speed", Integer.valueOf(tr5Var.j()));
                at5.c(nf3Var, tr5Var.v());
                this.A().g(nf3.this);
            }
        });
    }

    @Override // o.oh3
    public boolean h() {
        if (this.c > this.d) {
            return true;
        }
        return false;
    }

    public final String w() {
        return String.valueOf(um1.a(SystemClock.elapsedRealtime() - this.b.startPlayTime));
    }

    public final long x() {
        return SystemClock.elapsedRealtime() - this.b.startPlayTime;
    }

    public final long y() {
        return (SystemClock.elapsedRealtime() - this.b.startPlayTime) / 1000;
    }

    public final boolean z() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }
}
