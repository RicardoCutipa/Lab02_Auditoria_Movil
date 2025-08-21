package com.snaptube.premium.playback.detail;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.snaptube.exoplayer.exception.STPlaybackException;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.mixed_list.player.OverlayStatusData;
import com.snaptube.mixed_list.player.mediacontrol.MediaControlView;
import com.snaptube.mixed_list.player.overlay.VideoPlaybackNextTimerView;
import com.snaptube.mixed_list.player.overlay.a;
import com.snaptube.mixed_list.util.VideoSource;
import com.snaptube.player.log.PlayTrace;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.DeviceOrientationHelper;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.a;
import com.snaptube.premium.playback.detail.c;
import com.snaptube.premium.playback.detail.caption.State;
import com.snaptube.premium.playback.detail.options.caption.CaptionsSelectDialog;
import com.snaptube.premium.playback.detail.options.quality.PlaybackQualitySelectDialog;
import com.snaptube.premium.playback.detail.options.speed.PlaySpeedSelectDialog;
import com.snaptube.premium.playback.detail.options.ui.PlaybackOptionsDialog;
import com.snaptube.premium.playback.history.VideoHistoryStackManager;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.premium.view.SpectrumView;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import javax.inject.Inject;
import o.c60;
import o.dl1;
import o.dt5;
import o.e08;
import o.e45;
import o.f36;
import o.fb1;
import o.fe3;
import o.gb2;
import o.ge3;
import o.hb9;
import o.hc9;
import o.he3;
import o.hi6;
import o.ie3;
import o.j24;
import o.jc3;
import o.jk1;
import o.ju2;
import o.kb7;
import o.kf3;
import o.nf3;
import o.nh3;
import o.or5;
import o.pe3;
import o.pv;
import o.q48;
import o.qf7;
import o.qr7;
import o.ri0;
import o.ru0;
import o.sr5;
import o.ta0;
import o.tf6;
import o.th0;
import o.ud3;
import o.vd3;
import o.ve3;
import o.ve7;
import o.vh0;
import o.wc3;
import o.wh0;
import o.wk5;
import o.y22;
import o.yh;
import o.z35;
import o.zf3;
import o.zn8;
import o.zr7;
import o.zt5;
/* loaded from: classes4.dex */
public class VideoPlaybackController implements DeviceOrientationHelper.a, kf3, or5.e, e45.b, nh3, ReceiverMonitor.c, a.InterfaceC0423a, jc3, BasePlayerView.h, BasePlayerView.g, vh0.a, pv.e {
    @Inject
    zf3 A;
    public qr7 B;
    public Dialog D;
    public Dialog E;
    public Dialog F;
    public Dialog G;
    public BasePlayerView I;
    public MediaControlView J;
    public View K;
    public SpectrumView L;
    public View M;
    public qf7 N;
    public VideoPlaybackNextTimerView O;
    public or5 P;
    public e45 Q;
    public com.snaptube.premium.playback.detail.a R;
    public tf6 S;
    public wk5 U;
    public BackPlayMode W;
    public ImageView a;
    public FragmentActivity b;
    public he3 c;
    public View d;
    public TextView e;
    public View f;
    public String g;
    public String h;
    public String i;
    public DeviceOrientationHelper j;
    public VideoPlayInfo k;
    public String l;
    public VideoDetailInfo m;
    public OverlayStatusData n;

    /* renamed from: o  reason: collision with root package name */
    public String f450o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public com.snaptube.premium.playback.detail.c x;
    @Inject
    wc3 y;
    @Inject
    dl1 z;
    public ge3 C = new e0();
    public int H = -2;
    public boolean T = false;
    public th0 V = new th0();
    public final Handler X = new Handler(Looper.getMainLooper());
    public final Runnable Y = new Runnable() { // from class: o.fp8
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlaybackController.this.n2();
        }
    };
    public final Runnable Z = new k();
    public pe3.a f0 = new u();
    public MediaControlView.e v0 = new v();
    public View.OnClickListener w0 = new w();
    public final View.OnClickListener x0 = new View.OnClickListener() { // from class: o.gp8
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoPlaybackController.this.n1(view);
        }
    };
    public MediaControlView.f y0 = new x();
    public boolean z0 = false;

    /* loaded from: classes4.dex */
    public enum BackPlayMode {
        AUDIO_PLAY(false, true),
        IN_WINDOW(true, true),
        PREPARE(false, false);
        
        boolean playWhenReady;
        boolean useWindow;

        BackPlayMode(boolean z, boolean z2) {
            this.useWindow = z;
            this.playWhenReady = z2;
        }
    }

    /* loaded from: classes4.dex */
    public class a implements c.d {
        public a() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            boolean isInPictureInPictureMode;
            if (VideoPlaybackController.this.J == null) {
                return;
            }
            VideoPlaybackController.this.J.setNextButtonVisible(VideoPlaybackController.this.d1());
            VideoPlaybackController.this.J.setPreviousButtonVisible(VideoPlaybackController.this.k1());
            if (VideoPlaybackController.this.U != null) {
                isInPictureInPictureMode = VideoPlaybackController.this.b.isInPictureInPictureMode();
                if (isInPictureInPictureMode) {
                    VideoPlaybackController.this.U.s();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class a0 implements c.d {
        public final /* synthetic */ pe3 a;

        public a0(pe3 pe3Var) {
            this.a = pe3Var;
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if ((VideoPlaybackController.this.J instanceof ud3) && this.a != null) {
                ((ud3) VideoPlaybackController.this.J).f(this.a.f());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements a.InterfaceC0380a {
        public final /* synthetic */ Card a;

        public b(Card card) {
            this.a = card;
        }

        @Override // com.snaptube.mixed_list.player.overlay.a.InterfaceC0380a
        public void a() {
            VideoPlaybackController.this.F1(true);
            VideoPlaybackController.this.Y1("play_next_click", ri0.E(this.a));
        }

        @Override // com.snaptube.mixed_list.player.overlay.a.InterfaceC0380a
        public void b() {
            VideoPlaybackController.this.O1();
        }

        @Override // com.snaptube.mixed_list.player.overlay.a.InterfaceC0380a
        public void c() {
        }

        @Override // com.snaptube.mixed_list.player.overlay.a.InterfaceC0380a
        public void onCanceled() {
            VideoPlaybackController.this.p2();
        }
    }

    /* loaded from: classes4.dex */
    public class b0 implements c.d {
        public final /* synthetic */ pe3 a;

        public b0(pe3 pe3Var) {
            this.a = pe3Var;
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if ((VideoPlaybackController.this.J instanceof vd3) && this.a != null) {
                ((vd3) VideoPlaybackController.this.J).c(PlaySpeed.from(this.a.c()));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements c.d {
        public c() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.X(true);
                VideoTracker.n();
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c0 {
        void p(VideoPlaybackController videoPlaybackController);
    }

    /* loaded from: classes4.dex */
    public class d implements c.d {
        public final /* synthetic */ Card a;
        public final /* synthetic */ a.InterfaceC0380a b;

        public d(Card card, a.InterfaceC0380a interfaceC0380a) {
            this.a = card;
            this.b = interfaceC0380a;
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.b();
            }
            if (VideoPlaybackController.this.O != null && !VideoPlaybackController.this.O.h()) {
                VideoPlaybackController.this.O.K(ri0.n(this.a), ri0.B(this.a), this.b);
            }
            VideoPlaybackController.this.R0();
        }
    }

    /* loaded from: classes4.dex */
    public class d0 extends kb7 {
        @Override // o.kb7, o.ee3
        public void b() {
            super.b();
            VideoPlaybackController.this.S.m();
        }

        @Override // o.kb7, o.ee3
        public void e(ExoPlaybackException exoPlaybackException) {
            super.e(exoPlaybackException);
            Throwable cause = exoPlaybackException.getCause();
            if (!(cause instanceof STPlaybackException)) {
                VideoPlaybackController.this.H = -1;
                return;
            }
            VideoPlaybackController.this.H = ((STPlaybackException) cause).getType();
        }

        @Override // o.kb7, o.ee3
        public void i(boolean z, int i) {
            VideoPlaybackController.this.X1(i);
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController videoPlaybackController = VideoPlaybackController.this;
                videoPlaybackController.N0(videoPlaybackController.J.isVisible());
            }
        }

        public d0() {
        }
    }

    /* loaded from: classes4.dex */
    public class e implements c.d {
        public e() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            boolean isInPictureInPictureMode;
            if (VideoPlaybackController.this.J == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                isInPictureInPictureMode = VideoPlaybackController.this.b.isInPictureInPictureMode();
                if (isInPictureInPictureMode) {
                    VideoPlaybackController.this.J.b();
                    return;
                }
            }
            VideoPlaybackController.this.J.X(false);
        }
    }

    /* loaded from: classes4.dex */
    public class e0 implements ge3 {
        @Override // o.ge3
        public void B0() {
            String string;
            boolean z = !Config.H();
            Config.s5(z);
            if (z) {
                string = VideoPlaybackController.this.b.getString(R.string.on);
            } else {
                string = VideoPlaybackController.this.b.getString(R.string.off);
            }
            q48.m(VideoPlaybackController.this.b, VideoPlaybackController.this.b.getString(R.string.autoplay_toast, string));
            VideoTracker.c(z);
        }

        @Override // o.fe3
        public void I() {
            if (VideoPlaybackController.this.b != null) {
                ((fe3) VideoPlaybackController.this.b).I();
            }
        }

        @Override // o.ge3
        public void Q(String str) {
            pe3 q = VideoPlaybackController.this.N.q();
            if (q != null && !ru0.c(q.x())) {
                VideoPlaybackController.this.j2(str);
            } else {
                q48.l(VideoPlaybackController.this.b, R.string.no_captions_prompt);
            }
        }

        @Override // o.ge3
        public void Q1(String str) {
            pe3 q = VideoPlaybackController.this.N.q();
            if (q != null && !ru0.c(q.i())) {
                VideoPlaybackController.this.o2(str);
            } else {
                q48.l(VideoPlaybackController.this.b, R.string.resolution_fail);
            }
        }

        @Override // o.ge3
        public void Z0() {
            pe3 q = VideoPlaybackController.this.N.q();
            if (q != null) {
                boolean z = !q.k();
                VideoPlaybackController.this.b2(z);
                q.m(z);
                if (z) {
                    VideoTracker.u();
                    q48.m(VideoPlaybackController.this.b, VideoPlaybackController.this.b.getString(R.string.loop_video_on_toast, VideoPlaybackController.this.b.getString(R.string.on)));
                    return;
                }
                VideoTracker.t();
                q48.m(VideoPlaybackController.this.b, VideoPlaybackController.this.b.getString(R.string.loop_video_off_toast, VideoPlaybackController.this.b.getString(R.string.off)));
            }
        }

        @Override // o.ge3
        public void n0(String str) {
            if (VideoPlaybackController.this.N.q() != null) {
                VideoPlaybackController.this.l2(str);
            }
        }

        @Override // o.fe3
        public void p2() {
            if (VideoPlaybackController.this.b != null) {
                ((fe3) VideoPlaybackController.this.b).p2();
            }
        }

        @Override // o.fe3
        public void q0() {
            if (VideoPlaybackController.this.b != null) {
                ((fe3) VideoPlaybackController.this.b).q0();
            }
        }

        public e0() {
        }
    }

    /* loaded from: classes4.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RxBus.d().f(1023);
        }
    }

    /* loaded from: classes4.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RxBus.d().f(1022);
        }
    }

    /* loaded from: classes4.dex */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RxBus.d().f(1024);
        }
    }

    /* loaded from: classes4.dex */
    public class i implements c.InterfaceC0425c {
        public i() {
        }

        @Override // com.snaptube.premium.playback.detail.c.InterfaceC0425c
        public void a(View view) {
            VideoPlaybackController videoPlaybackController = VideoPlaybackController.this;
            videoPlaybackController.J = (MediaControlView) videoPlaybackController.I.findViewById(R.id.media_control);
            VideoPlaybackController.this.J.setOuterProgressBar((ProgressBar) VideoPlaybackController.this.I.findViewById(R.id.play_process_bottom));
            VideoPlaybackController videoPlaybackController2 = VideoPlaybackController.this;
            videoPlaybackController2.V0(videoPlaybackController2.J);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements c.d {
        public j() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            int i;
            int i2;
            int i3;
            if (!VideoPlaybackController.this.b1()) {
                VideoPlaybackController.this.J.Y();
            } else {
                VideoPlaybackController.this.J.G();
            }
            View findViewById = VideoPlaybackController.this.J.findViewById(R.id.iv_play_speed);
            int i4 = 8;
            if (VideoPlaybackController.this.b1()) {
                i = 0;
            } else {
                i = 8;
            }
            findViewById.setVisibility(i);
            View findViewById2 = VideoPlaybackController.this.J.findViewById(R.id.tv_play_quality);
            if (VideoPlaybackController.this.b1()) {
                i4 = 0;
            }
            findViewById2.setVisibility(i4);
            ImageView imageView = (ImageView) VideoPlaybackController.this.J.findViewById(R.id.iv_fullscreen);
            if (VideoPlaybackController.this.b1()) {
                i2 = R.drawable.ic_fullscreen_exit;
            } else {
                i2 = R.drawable.ic_fullscreen;
            }
            imageView.setImageResource(i2);
            VideoPlaybackController.this.A0();
            VideoPlaybackController.this.J.B(VideoPlaybackController.this);
            MediaControlView mediaControlView = VideoPlaybackController.this.J;
            final VideoPlaybackController videoPlaybackController = VideoPlaybackController.this;
            mediaControlView.setVisibilityListener(new PlayerControlView.d() { // from class: o.ip8
                @Override // com.google.android.exoplayer2.ui.PlayerControlView.d
                public final void b(int i5) {
                    VideoPlaybackController.this.r1(i5);
                }
            });
            ProgressBar outerProgressBar = VideoPlaybackController.this.J.getOuterProgressBar();
            if (outerProgressBar != null) {
                if (VideoPlaybackController.this.U != null && VideoPlaybackController.this.U.j()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                WindowPlayUtils.p(outerProgressBar, jk1.b(outerProgressBar.getContext(), i3));
                outerProgressBar.requestLayout();
            }
            if (VideoPlaybackController.this.b1()) {
                VideoPlaybackController.this.J.G();
            }
            VideoPlaybackController.this.J.setPortraitMode(false);
            VideoPlaybackController.this.J.setTitle(VideoPlaybackController.this.h);
            VideoPlaybackController.this.J.f0(VideoSource.parseSource(VideoPlaybackController.this.g).getWhiteIcon());
            if (!VideoPlaybackController.this.J.N()) {
                VideoPlaybackController.this.J.setFullscreenListener(VideoPlaybackController.this.v0);
            }
            VideoPlaybackController.this.J.setOnCloseListener(VideoPlaybackController.this.w0);
            VideoPlaybackController.this.J.setOnUserActionListener(VideoPlaybackController.this.y0);
            VideoPlaybackController.this.N.M(VideoPlaybackController.this.J);
            VideoPlaybackController.this.O.F(VideoPlaybackController.this.c1());
            VideoPlaybackController.this.x2();
            VideoPlaybackController.this.X();
            VideoPlaybackController.this.E2();
            VideoPlaybackController.this.B2();
            if (VideoPlaybackController.this.I != null) {
                VideoPlaybackController.this.I.setPlayerMode(VideoPlaybackController.this.c1());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlaybackController.this.R.c();
        }
    }

    /* loaded from: classes4.dex */
    public class l implements c.d {
        public l() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            VideoPlaybackController.this.J.setTitle(VideoPlaybackController.this.h);
        }
    }

    /* loaded from: classes4.dex */
    public class m implements c.d {
        public m() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.setOuterProgressBarToEnd();
            }
            VideoPlaybackController.this.p2();
        }
    }

    /* loaded from: classes4.dex */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlaybackController.this.O0(false, true);
        }
    }

    /* loaded from: classes4.dex */
    public class o implements c.d {
        public o() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.b();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class p implements c.d {
        public p() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J.isVisible()) {
                VideoPlaybackController.this.J.b();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class q implements c.d {
        public q() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.b();
            }
            VideoPlaybackController videoPlaybackController = VideoPlaybackController.this;
            videoPlaybackController.m2(videoPlaybackController.b);
        }
    }

    /* loaded from: classes4.dex */
    public class r implements c.d {
        public r() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.setTitleBarVisible(false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class s implements c.d {
        public s() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.O != null && VideoPlaybackController.this.O.h()) {
                VideoPlaybackController.this.J.setTitleBarVisible(false);
            } else {
                VideoPlaybackController.this.J.setTitleBarVisible(true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class t implements c.d {
        public t() {
        }

        @Override // com.snaptube.premium.playback.detail.c.d
        public void onInit() {
            if (VideoPlaybackController.this.J != null) {
                VideoPlaybackController.this.J.X(false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class u implements pe3.a {
        public u() {
        }
    }

    /* loaded from: classes4.dex */
    public class v implements MediaControlView.e {
        public v() {
        }

        @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView.e
        public void a() {
            if (VideoPlaybackController.this.b1()) {
                VideoPlaybackController.this.g2(false);
                VideoPlaybackController.this.a2(false);
                VideoPlaybackController.this.Q1("exit_full_screen", null);
            } else {
                VideoPlaybackController.this.Q1("click_full_screen", null);
                if (VideoPlaybackController.this.z0) {
                    VideoPlaybackController.this.g2(true);
                } else {
                    VideoPlaybackController.this.a2(true);
                }
            }
            VideoPlaybackController.this.c.C0(true);
        }
    }

    /* loaded from: classes4.dex */
    public class w implements View.OnClickListener {
        public w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoPlaybackController.this.b1()) {
                VideoPlaybackController.this.Q1("exit_full_screen", null);
                VideoPlaybackController.this.g2(false);
                VideoPlaybackController.this.a2(false);
                VideoPlaybackController.this.c.C0(true);
                return;
            }
            VideoPlaybackController.this.b.onBackPressed();
        }
    }

    /* loaded from: classes4.dex */
    public class x implements MediaControlView.f {
        public x() {
        }

        @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView.f
        public void a() {
            if (VideoPlaybackController.this.k != null) {
                VideoPlaybackController.this.T = true;
                VideoPlaybackController.this.r = true;
                VideoPlaybackController.this.w1(true);
            }
        }

        @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView.f
        public void b() {
            VideoPlaybackController.this.J1();
        }

        @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView.f
        public void c() {
            VideoPlaybackController.this.F1(false);
        }

        @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView.f
        public void d(boolean z) {
            VideoPlaybackController.this.q = !z;
        }
    }

    /* loaded from: classes4.dex */
    public class y implements View.OnClickListener {
        public y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoPlaybackController.this.w1(true);
        }
    }

    /* loaded from: classes4.dex */
    public class z extends y22 {
        public z() {
        }

        @Override // o.y22, o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            int i = dVar.a;
            if (i == 1216) {
                VideoPlaybackController.this.y1();
            } else if (i == 1217) {
                VideoPlaybackController.this.x1();
            } else if (i == 1218) {
                VideoPlaybackController.this.z1();
            } else if (i == 1050 && VideoPlaybackController.this.v) {
                VideoPlaybackController videoPlaybackController = VideoPlaybackController.this;
                videoPlaybackController.L1(videoPlaybackController.k);
                VideoPlaybackController.this.v = false;
            }
        }
    }

    public VideoPlaybackController(he3 he3Var, View view, wk5 wk5Var, j24 j24Var) {
        this.w = -1;
        this.b = he3Var.getActivity();
        this.c = he3Var;
        this.j = new DeviceOrientationHelper(this.b, this);
        qf7 qf7Var = new qf7(this.b);
        this.N = qf7Var;
        qf7Var.O(this.f0);
        this.N.i(new YoutubePlaybackTracker(j24Var, new dt5() { // from class: o.hp8
            @Override // o.dt5
            public final String S() {
                String o1;
                o1 = VideoPlaybackController.this.o1();
                return o1;
            }
        }));
        this.U = wk5Var;
        if (wk5Var != null) {
            this.N.i(wk5Var.h());
        }
        this.N.i(new d0());
        this.S = new tf6(this);
        BasePlayerView basePlayerView = (BasePlayerView) view.findViewById(R.id.player_view);
        this.I = basePlayerView;
        basePlayerView.setOnBrightnessVolumeChangedListener(this);
        this.d = view.findViewById(R.id.controller_top_container);
        this.e = (TextView) view.findViewById(R.id.video_title);
        View findViewById = view.findViewById(R.id.back_btn);
        this.f = findViewById;
        findViewById.setOnClickListener(this.w0);
        this.O = new VideoPlaybackNextTimerView((ViewStub) view.findViewById(R.id.play_end_stub));
        this.P = new or5((ViewStub) view.findViewById(R.id.play_error_stub));
        e45 e45Var = new e45((ViewStub) view.findViewById(R.id.play_network_stub));
        this.Q = e45Var;
        e45Var.g(this);
        this.R = new com.snaptube.premium.playback.detail.a((ViewStub) view.findViewById(R.id.stub_network_poor), this);
        this.N.Q(this.I);
        this.L = (SpectrumView) view.findViewById(R.id.spectrum_view);
        this.M = view.findViewById(R.id.fl_music_play);
        Z0(view);
        ((c0) fb1.a(this.b)).p(this);
        this.w = this.b.getResources().getConfiguration().orientation;
        this.x = new com.snaptube.premium.playback.detail.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O1() {
        if (this.k == null) {
            return;
        }
        this.T = true;
        this.r = true;
        w1(false);
    }

    private void Y0() {
        this.B = RxBus.d().c(1216, 1217, 1218, 1050).W(yh.c()).v0(new z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(View view) {
        this.c.k2();
    }

    private void r2(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            return;
        }
        this.H = -2;
        W1(videoPlayInfo);
        D2();
        if (!videoPlayInfo.playWhenReady) {
            this.T = true;
            PlayerService.g(this.b);
        } else if (this.Q.i()) {
            this.Q.j();
        } else {
            this.T = false;
            this.S.l(this.N.q());
            this.P.j();
            this.P.r(this.N.q());
            this.P.m(this);
            this.Q.d();
            if (this.z.a()) {
                this.z.d();
            }
        }
    }

    public final void A0() {
        Dialog dialog = this.D;
        if (dialog != null) {
            dialog.dismiss();
        }
        Dialog dialog2 = this.E;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        Dialog dialog3 = this.F;
        if (dialog3 != null) {
            dialog3.dismiss();
        }
        Dialog dialog4 = this.G;
        if (dialog4 != null) {
            dialog4.dismiss();
        }
    }

    public void A1() {
        pe3 q2;
        long j2;
        qf7 qf7Var = this.N;
        if (qf7Var == null || (q2 = qf7Var.q()) == null) {
            return;
        }
        if (q2.getPlaybackState() == 4) {
            VideoPlaybackNextTimerView videoPlaybackNextTimerView = this.O;
            if (videoPlaybackNextTimerView != null && videoPlaybackNextTimerView.h()) {
                this.O.C();
                return;
            }
            return;
        }
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.playWhenReady = false;
            VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo != null) {
                j2 = videoDetailInfo.M;
            } else {
                j2 = 0;
            }
            videoPlayInfo.position = this.N.l() + j2;
        }
        this.N.F();
        S1(false);
    }

    public void A2(View view) {
        if (b1()) {
            R0();
            return;
        }
        View findViewById = view.findViewById(R.id.inner_button_bar);
        this.K = findViewById;
        findViewById.findViewById(R.id.inner_share).setOnClickListener(new f());
        this.K.findViewById(R.id.inner_love).setOnClickListener(new g());
        this.K.findViewById(R.id.inner_download).setOnClickListener(new h());
    }

    public final void B0(VideoDetailInfo videoDetailInfo) {
        VideoDetailInfo videoDetailInfo2;
        if (videoDetailInfo == null || (videoDetailInfo2 = this.m) == null || !TextUtils.equals(videoDetailInfo.n, videoDetailInfo2.n)) {
            return;
        }
        VideoDetailInfo videoDetailInfo3 = this.m;
        if (videoDetailInfo3.z0 == null) {
            videoDetailInfo3.z0 = videoDetailInfo.z0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r6 == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B1(com.wandoujia.em.common.protomodel.Card r5, boolean r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L6f
            java.lang.String r1 = r5.action
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto Lc
            goto L6f
        Lc:
            r4.R1()
            com.snaptube.exoplayer.impl.VideoPlayInfo r1 = r4.k
            if (r1 == 0) goto L1c
            com.snaptube.premium.playback.history.VideoHistoryStackManager r2 = com.snaptube.premium.playback.history.VideoHistoryStackManager.a
            java.lang.String r1 = r1.getHistoryId()
            r2.f(r1)
        L1c:
            r1 = 1
            android.content.Intent r2 = o.ri0.K(r5)     // Catch: java.net.URISyntaxException -> L42
            java.lang.String r3 = "is_auto_play"
            r2.putExtra(r3, r6)     // Catch: java.net.URISyntaxException -> L42
            androidx.fragment.app.FragmentActivity r6 = r4.b     // Catch: java.net.URISyntaxException -> L42
            java.lang.String r3 = "isPlaylist"
            if (r6 == 0) goto L44
            o.he3 r6 = r4.c     // Catch: java.net.URISyntaxException -> L42
            android.content.Intent r6 = r6.getIntent()     // Catch: java.net.URISyntaxException -> L42
            if (r6 == 0) goto L44
            o.he3 r6 = r4.c     // Catch: java.net.URISyntaxException -> L42
            android.content.Intent r6 = r6.getIntent()     // Catch: java.net.URISyntaxException -> L42
            boolean r6 = r6.getBooleanExtra(r3, r0)     // Catch: java.net.URISyntaxException -> L42
            if (r6 == 0) goto L44
            r0 = 1
            goto L44
        L42:
            r5 = move-exception
            goto L6b
        L44:
            r2.putExtra(r3, r0)     // Catch: java.net.URISyntaxException -> L42
            boolean r6 = com.snaptube.premium.utils.WindowPlayUtils.h()     // Catch: java.net.URISyntaxException -> L42
            if (r6 == 0) goto L55
            androidx.fragment.app.FragmentActivity r6 = r4.b     // Catch: java.net.URISyntaxException -> L42
            boolean r6 = o.ep8.a(r6)     // Catch: java.net.URISyntaxException -> L42
            if (r6 != 0) goto L5d
        L55:
            o.he3 r6 = r4.c     // Catch: java.net.URISyntaxException -> L42
            boolean r6 = r6.g1()     // Catch: java.net.URISyntaxException -> L42
            if (r6 == 0) goto L63
        L5d:
            o.he3 r5 = r4.c     // Catch: java.net.URISyntaxException -> L42
            r5.D(r2)     // Catch: java.net.URISyntaxException -> L42
            return r1
        L63:
            o.wc3 r6 = r4.y     // Catch: java.net.URISyntaxException -> L42
            androidx.fragment.app.FragmentActivity r0 = r4.b     // Catch: java.net.URISyntaxException -> L42
            r6.g0(r0, r5, r2)     // Catch: java.net.URISyntaxException -> L42
            goto L6e
        L6b:
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r5)
        L6e:
            return r1
        L6f:
            r4.p2()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.detail.VideoPlaybackController.B1(com.wandoujia.em.common.protomodel.Card, boolean):boolean");
    }

    public final void B2() {
        pe3 q2 = this.N.q();
        if (q2 == null) {
            return;
        }
        this.V.setVisible(q2.y());
        this.V.a(q2.z(), q2.T());
    }

    public BackPlayMode C0() {
        BackPlayMode backPlayMode = this.W;
        if (backPlayMode == null) {
            return BackPlayMode.PREPARE;
        }
        return backPlayMode;
    }

    public void C1() {
        S0();
        if (this.k != null) {
            BackPlayMode C0 = C0();
            Intent intent = new Intent(this.c.getIntent());
            intent.setClass(this.b, PlayerService.class);
            VideoPlayInfo videoPlayInfo = this.k;
            boolean z2 = false;
            videoPlayInfo.resetPlayer = false;
            intent.putExtra("video_play_info", videoPlayInfo);
            intent.putExtra("play_in_window", C0.useWindow);
            if (C0 == BackPlayMode.PREPARE) {
                z2 = true;
            }
            intent.putExtra("prepare_play", z2);
            PlayerService.s(this.b, intent);
        }
    }

    public final void C2() {
        pe3 q2 = this.N.q();
        if (q2 != null && q2.t() != null && q2.t().videoDetailInfo != null) {
            this.i = q2.t().videoDetailInfo.q;
        }
    }

    public long D0() {
        BasePlayerView basePlayerView = this.I;
        if (basePlayerView == null) {
            return 0L;
        }
        return basePlayerView.getContinuePlayPosition();
    }

    public void D1() {
        Card r2 = this.c.r();
        if (r2 != null && !TextUtils.isEmpty(r2.action)) {
            Y1("show_play_next_prompt", null);
            d2(r2, new b(r2));
            return;
        }
        p2();
    }

    public void D2() {
        if (this.J == null) {
            this.x.e(this.b, this.I, R.layout.media_controller_ytb, new i());
        }
        this.x.d(new j());
    }

    public String E0() {
        if (this.i == null) {
            C2();
        }
        return this.i;
    }

    public void E1() {
        F1(false);
    }

    public final void E2() {
        BasePlayerView basePlayerView;
        wk5 wk5Var;
        if (this.b != null && (basePlayerView = this.I) != null && basePlayerView.getSubtitleView() != null) {
            SubtitleView subtitleView = this.I.getSubtitleView();
            int i2 = Build.VERSION.SDK_INT;
            subtitleView.setBottomPaddingFraction(0.0f);
            boolean z2 = false;
            subtitleView.setPadding(0, 0, 0, jk1.b(this.b, 16));
            float b2 = sr5.b(this.b);
            if (i2 >= 26 && (wk5Var = this.U) != null && wk5Var.j()) {
                subtitleView.setFractionalTextSize((((b2 - 1.0f) / 5.0f) + 1.0f) * 0.0533f);
            } else {
                subtitleView.setFixedTextSize(0, b2 * this.b.getResources().getDimensionPixelSize(R.dimen.text_size_subtitle));
            }
            CaptionStyleCompat a2 = sr5.a(this.b);
            if (a2 == CaptionStyleCompat.g) {
                z2 = true;
            }
            subtitleView.setApplyEmbeddedStyles(z2);
            subtitleView.setStyle(a2);
        }
    }

    public Bitmap F0() {
        BasePlayerView basePlayerView = this.I;
        Bitmap bitmap = null;
        if (basePlayerView == null) {
            return null;
        }
        long continuePlayPosition = basePlayerView.getContinuePlayPosition();
        if (continuePlayPosition <= 1000) {
            bitmap = ta0.c(this.I.getPlayerCover().getDrawable());
        }
        if (bitmap == null) {
            return this.I.I(continuePlayPosition);
        }
        return bitmap;
    }

    public final void F1(boolean z2) {
        B1(this.c.r(), z2);
    }

    public void F2(VideoDetailInfo videoDetailInfo, String str) {
        if (videoDetailInfo != null) {
            this.g = videoDetailInfo.n;
            String str2 = videoDetailInfo.l;
            this.h = str2;
            this.i = videoDetailInfo.q;
            this.l = videoDetailInfo.g;
            this.f450o = videoDetailInfo.E0;
            this.m = videoDetailInfo;
            this.e.setText(str2);
            this.I.getPlayerViewUIHelper().p(!q1());
        }
    }

    public String G0() {
        qf7 qf7Var = this.N;
        if (qf7Var != null && qf7Var.m() > 0) {
            return e08.q(this.N.m());
        }
        return "";
    }

    public void G1() {
        if (d1()) {
            E1();
        }
    }

    public void G2(String str) {
        this.h = str;
        this.x.d(new l());
    }

    public int H0() {
        return this.H;
    }

    public void H1() {
        VideoPlayInfo videoPlayInfo;
        if (this.N.q() == null && (videoPlayInfo = this.k) != null) {
            W1(videoPlayInfo);
            return;
        }
        pe3 q2 = this.N.q();
        if (q2 != null && q2.getPlaybackState() == 4) {
            O1();
        } else if (this.N.p()) {
            this.N.F();
            this.q = true;
        } else {
            if (q2 != null) {
                q2.setPlayWhenReady(true);
            }
            V1();
        }
    }

    public final void H2(boolean z2) {
        qf7 qf7Var = this.N;
        if (qf7Var != null && qf7Var.q() != null && this.N.q().t() != null) {
            if (z2) {
                this.N.q().t().enterWindowPlay();
            } else {
                this.N.q().t().exitWindowPlay();
            }
        }
    }

    public float I0() {
        qf7 qf7Var = this.N;
        if (qf7Var == null) {
            return 0.0f;
        }
        float l2 = (float) qf7Var.l();
        float m2 = (float) this.N.m();
        if (m2 == 0.0f) {
            return 0.0f;
        }
        return Math.round((l2 / m2) * 100.0f) / 100.0f;
    }

    public void I1() {
        J1();
    }

    public void I2() {
        if (this.Q.f()) {
            if (!y2()) {
                this.Q.c();
            }
        } else if (this.P.l()) {
            if (!y2()) {
                this.P.i();
            }
        } else {
            H1();
        }
    }

    public BasePlayerView J0() {
        return this.I;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r1 == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J1() {
        /*
            r2 = this;
            com.snaptube.exoplayer.impl.VideoPlayInfo r0 = r2.k
            if (r0 == 0) goto Lf
            com.snaptube.premium.playback.history.VideoHistoryStackManager r1 = com.snaptube.premium.playback.history.VideoHistoryStackManager.a
            java.lang.String r0 = r0.getHistoryId()
            android.content.Intent r0 = r1.e(r0)
            goto L10
        Lf:
            r0 = 0
        L10:
            boolean r1 = r2.m1(r0)
            if (r1 != 0) goto L1e
            r0 = 1
            r2.t2(r0)
            r2.p2()
            return
        L1e:
            r2.R1()
            boolean r1 = com.snaptube.premium.utils.WindowPlayUtils.h()
            if (r1 == 0) goto L2f
            androidx.fragment.app.FragmentActivity r1 = r2.b
            boolean r1 = o.ep8.a(r1)
            if (r1 != 0) goto L37
        L2f:
            o.he3 r1 = r2.c
            boolean r1 = r1.g1()
            if (r1 == 0) goto L3d
        L37:
            o.he3 r1 = r2.c
            r1.D(r0)
            return
        L3d:
            o.he3 r1 = r2.c
            r1.D(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.detail.VideoPlaybackController.J1():void");
    }

    public qf7 K0() {
        return this.N;
    }

    public final void K1() {
        T1();
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.resetPlayer = true;
        }
        this.T = true;
        NavigationManager.n1(this.b, this.g, "", false, this.l, "", true);
    }

    public String L0() {
        return this.h;
    }

    public final void L1(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            return;
        }
        r2(videoPlayInfo);
        if (this.i == null) {
            C2();
        }
        f2(this.i);
        this.I.setVisibility(0);
        if (!videoPlayInfo.playWhenReady) {
            k2();
        } else {
            Q0();
        }
    }

    public VideoPlayInfo M0() {
        return this.k;
    }

    public final void M1() {
        this.S.m();
        this.P.t();
        this.P.j();
        this.Q.d();
        DeviceOrientationHelper deviceOrientationHelper = this.j;
        if (deviceOrientationHelper != null) {
            deviceOrientationHelper.e();
        }
        this.O.v();
        this.X.removeCallbacksAndMessages(null);
        pe3 q2 = this.N.q();
        if (q2 != null && q2.q() != null) {
            q2.q().t(null);
        }
    }

    @Override // o.nh3
    public boolean N() {
        qf7 qf7Var = this.N;
        if (qf7Var == null || qf7Var.q() == null) {
            return false;
        }
        pe3 q2 = this.N.q();
        int playbackState = q2.getPlaybackState();
        if (playbackState != 2 && playbackState != 10003 && playbackState != 10001 && (!q2.getPlayWhenReady() || playbackState != 3)) {
            return false;
        }
        return true;
    }

    public final void N0(boolean z2) {
        if (q1() && !z2 && l1()) {
            this.M.setVisibility(0);
            this.L.setSelected(h1());
            return;
        }
        this.M.setVisibility(8);
        this.L.setSelected(false);
    }

    public void N1() {
        ReceiverMonitor.d().i(this);
    }

    public final boolean O0(boolean z2, boolean z3) {
        return P0(z2, z3, null);
    }

    public final boolean P0(boolean z2, boolean z3, Throwable th) {
        if (this.k != null && this.N != null) {
            if (!z35.B(this.b)) {
                this.k.playWhenReady = false;
                ve7.b(this.b, R.string.no_connection, -1).f();
                Q0();
                return false;
            } else if (z3 && !this.N.j()) {
                this.P.p(!z35.B(this.b));
                return false;
            } else {
                boolean b2 = gb2.b(th);
                VideoPlayInfo videoPlayInfo = this.k;
                int i2 = videoPlayInfo.retryTime;
                if (i2 > 0 && !b2) {
                    K1();
                    return false;
                }
                if (z2) {
                    videoPlayInfo.retryTime = i2 + 1;
                    if (!b2) {
                        videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
                    }
                }
                videoPlayInfo.playWhenReady = true;
                if (z3) {
                    videoPlayInfo.hasAutoRetry = z3;
                }
                L1(videoPlayInfo);
            }
        }
        return true;
    }

    public final void P1() {
        String str;
        if (i1()) {
            str = "vertical";
        } else {
            str = "horizontal";
        }
        Q1("full_screen_rotation", str);
    }

    public void Q0() {
        this.d.setVisibility(8);
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        BasePlayerView basePlayerView = this.I;
        if (basePlayerView != null) {
            basePlayerView.setIsOverlayShown(false);
        }
    }

    public void Q1(String str, String str2) {
        if (this.m == null) {
            if (!ProductionEnv.isLoggable()) {
                return;
            }
            throw new IllegalStateException("VideoDetailInfo is NULL");
        }
        nf3 action = new ReportPropertyBuilder().setEventName("Click").setAction(str);
        VideoDetailInfo videoDetailInfo = this.m;
        if (videoDetailInfo != null) {
            nf3 property = action.setProperty("width", Integer.valueOf(videoDetailInfo.w)).setProperty("height", Integer.valueOf(this.m.x));
            VideoDetailInfo videoDetailInfo2 = this.m;
            property.setProperty("video_standard", zt5.q(videoDetailInfo2.w, videoDetailInfo2.x));
        }
        if (!TextUtils.isEmpty(str2)) {
            action.setProperty("action_status", str2);
        }
        action.reportEvent();
    }

    public void R0() {
        View view = this.K;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void R1() {
        this.p = false;
        pe3 q2 = this.N.q();
        if (q2 != null) {
            q2.m(false);
        }
    }

    public final void S0() {
        VideoPlaybackNextTimerView videoPlaybackNextTimerView = this.O;
        if (videoPlaybackNextTimerView != null && videoPlaybackNextTimerView.h()) {
            this.O.v();
        }
    }

    public final void S1(boolean z2) {
        pe3 q2 = this.N.q();
        if (q2 == null) {
            return;
        }
        if (!z2 && q2.p()) {
            Q0();
        } else {
            k2();
        }
    }

    @Override // o.nh3
    public boolean T() {
        if (WindowPlayUtils.h()) {
            if (!WindowPlayUtils.g()) {
                return false;
            }
        } else if (!WindowPlayUtils.i()) {
            return false;
        }
        qf7 qf7Var = this.N;
        if (qf7Var == null || qf7Var.q() == null || !this.N.p() || this.N.q().getPlaybackState() == 1) {
            return false;
        }
        return true;
    }

    public final void T0() {
        this.X.removeCallbacks(this.Z);
        this.R.c();
    }

    public void T1() {
        k2();
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
        }
    }

    public String U0() {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            return videoPlayInfo.getHistoryId();
        }
        return null;
    }

    public void U1() {
        pe3 q2;
        qf7 qf7Var = this.N;
        if (qf7Var == null || (q2 = qf7Var.q()) == null) {
            return;
        }
        if (this.k != null) {
            VideoPlayInfo t2 = q2.t();
            VideoPlayInfo videoPlayInfo = this.k;
            if (t2 != videoPlayInfo) {
                videoPlayInfo.resetPlayer = true;
                this.T = true;
                S1(true);
                x2();
            }
        }
        z2();
        x2();
    }

    public final void V0(MediaControlView mediaControlView) {
        ((ImageView) mediaControlView.findViewById(R.id.iv_menu_window_play)).setOnClickListener(this.x0);
        this.V.b(new vh0((ImageView) mediaControlView.findViewById(R.id.iv_menu_caption), this, this));
        mediaControlView.setMediaControlListener(this);
    }

    public final void V1() {
        this.N.G();
    }

    public final void W0() {
        OverlayStatusData overlayStatusData = this.n;
        if (overlayStatusData == null) {
            if (!z35.B(this.b)) {
                Q0();
                this.P.m(this);
                this.P.p(true);
                return;
            }
            return;
        }
        int i2 = overlayStatusData.a;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    p2();
                    return;
                }
                return;
            }
            Q0();
            m();
            return;
        }
        Q0();
        this.P.m(this);
        this.P.p(true ^ z35.B(this.b));
    }

    public final void W1(VideoPlayInfo videoPlayInfo) {
        this.N.T(videoPlayInfo);
        pe3 q2 = this.N.q();
        if (q2 != null && q2.q() != null) {
            q2.q().t(this);
        }
    }

    @Override // o.nh3
    public void X() {
        this.x.d(new a());
    }

    public void X0() {
        boolean z2;
        boolean isInPictureInPictureMode;
        boolean z3 = false;
        int intExtra = this.c.getIntent().getIntExtra("seek_pos", 0);
        VideoPlayInfo videoPlayInfo = (VideoPlayInfo) this.c.getIntent().getParcelableExtra("video_play_info");
        this.c.getIntent().removeExtra("video_play_info");
        Parcelable parcelableExtra = this.c.getIntent().getParcelableExtra("EXTRA_OVERLAY_DATA");
        if (parcelableExtra != null && (parcelableExtra instanceof OverlayStatusData)) {
            this.n = (OverlayStatusData) parcelableExtra;
        } else {
            this.n = null;
        }
        VideoPlayInfo videoPlayInfo2 = this.k;
        if (videoPlayInfo == null) {
            this.k = new VideoPlayInfo(this.g);
        } else {
            this.k = videoPlayInfo;
        }
        if (intExtra > 0) {
            this.k.position = intExtra;
        }
        this.k.setMode(b1(), 2);
        c2(WindowPlayUtils.f(this.b));
        this.k.exitAudioPlay();
        VideoPlayInfo videoPlayInfo3 = this.k;
        videoPlayInfo3.pos = this.l;
        B0(videoPlayInfo3.videoDetailInfo);
        VideoPlayInfo videoPlayInfo4 = this.k;
        videoPlayInfo4.videoDetailInfo = this.m;
        if (videoPlayInfo4.playWhenReady && this.c.getPlayWhenReady()) {
            z2 = true;
        } else {
            z2 = false;
        }
        videoPlayInfo4.playWhenReady = z2;
        boolean booleanExtra = this.c.getIntent().getBooleanExtra("is_auto_play", false);
        VideoPlayInfo videoPlayInfo5 = this.k;
        videoPlayInfo5.playMode = !booleanExtra;
        if (videoPlayInfo5.resetPlayer && !z35.B(this.b)) {
            this.k.playWhenReady = false;
        }
        if (this.k.playWhenReady) {
            WindowPlayUtils.a();
        }
        qf7 qf7Var = this.N;
        if (qf7Var != null) {
            qf7Var.U(true);
        }
        VideoPlaybackNextTimerView videoPlaybackNextTimerView = this.O;
        if (videoPlaybackNextTimerView != null && videoPlaybackNextTimerView.h()) {
            this.O.v();
        }
        zn8.a(videoPlayInfo2, this.k);
        L1(this.k);
        W0();
        X();
        B2();
        if (WindowPlayUtils.h()) {
            isInPictureInPictureMode = this.b.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                z3 = true;
            }
        }
        H2(z3);
    }

    public final void X1(int i2) {
        if (this.R.b()) {
            return;
        }
        if (i2 == 2) {
            s2();
            q2();
            return;
        }
        s2();
    }

    public final void Y1(String str, String str2) {
    }

    @Override // o.nh3
    public void Z() {
        this.x.d(new o());
    }

    public final void Z0(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.play_btn);
        this.a = imageView;
        imageView.setOnClickListener(new y());
        A2(view);
        Y0();
        E2();
    }

    public void Z1(BackPlayMode backPlayMode) {
        this.W = backPlayMode;
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
    public void a() {
        VideoTracker.v();
        if (b1()) {
            return;
        }
        this.x.d(new s());
    }

    public boolean a1() {
        return this.z0;
    }

    public void a2(boolean z2) {
        if (z2) {
            this.t = false;
        }
        this.s = z2;
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.setMode(z2, 2);
            c2(WindowPlayUtils.f(this.b));
        }
        this.N.N(z2);
    }

    @Override // o.jc3
    public void b() {
        this.x.d(new q());
    }

    public boolean b1() {
        if (!this.s && !this.t) {
            return false;
        }
        return true;
    }

    public void b2(boolean z2) {
        this.p = z2;
    }

    @Override // o.or5.e
    public boolean c(Throwable th) {
        if (this.k != null && this.N.a.k() != null) {
            PlayTrace.reportPlayLog(this.k.videoUrl + this.N.a.k().Q());
        }
        return P0(true, false, th);
    }

    public boolean c1() {
        return this.s;
    }

    public void c2(boolean z2) {
        this.k.setPlayInWindow(z2);
    }

    @Override // o.jc3
    public void d(String str) {
        l2(str);
    }

    public boolean d1() {
        if (this.z.a()) {
            Card r2 = this.z.r();
            if (r2 != null && !TextUtils.isEmpty(r2.action)) {
                return true;
            }
            return false;
        }
        return !this.z.m();
    }

    public final void d2(Card card, a.InterfaceC0380a interfaceC0380a) {
        this.x.d(new d(card, interfaceC0380a));
    }

    @Override // o.nh3
    public VideoTracker.PlayerStatus e() {
        pe3 q2 = this.N.q();
        if (q2 != null) {
            return q2.e();
        }
        return VideoTracker.PlayerStatus.STOP;
    }

    public boolean e1(int i2) {
        if (i2 != this.w) {
            return true;
        }
        return false;
    }

    public void e2(int i2, int i3) {
        VideoDetailInfo videoDetailInfo = this.m;
        if (videoDetailInfo != null) {
            videoDetailInfo.w = i2;
            videoDetailInfo.x = i3;
        }
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.g
    public void f(int i2) {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null && !videoPlayInfo.isBrightnessReported()) {
            this.k.setBrightnessReported(true);
            VideoTracker.s();
        }
    }

    public boolean f1() {
        e45 e45Var = this.Q;
        if (e45Var == null || this.P == null) {
            return false;
        }
        if (!e45Var.f() && !this.P.l()) {
            return false;
        }
        return true;
    }

    public void f2(String str) {
        ImageView playerCover = this.I.getPlayerCover();
        if (playerCover == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (!i1() && !q1()) {
                playerCover.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                playerCover.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.y(this.b).y(str).l(DownsampleStrategy.d)).k()).o0(true)).H0(playerCover);
            return;
        }
        playerCover.setImageResource(0);
    }

    @Override // o.or5.e
    public boolean g() {
        this.I.post(new n());
        return true;
    }

    public boolean g1() {
        qf7 qf7Var = this.N;
        if (qf7Var == null || qf7Var.q() == null || this.N.q().getPlaybackState() != 4) {
            return false;
        }
        return true;
    }

    public void g2(boolean z2) {
        if (z2) {
            this.s = false;
        }
        this.t = z2;
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.setMode(z2, 2);
            c2(WindowPlayUtils.f(this.b));
        }
        this.N.N(z2);
    }

    @Override // o.vh0.a
    public void h(State state, boolean z2) {
        pe3 q2 = this.N.q();
        if (q2 != null && z2) {
            ProductionEnv.d("VideoPlaybackController", "onCaptionStateChanged: " + state);
            State state2 = State.ON;
            if (state == state2) {
                q2.P(true);
            } else if (state == State.OFF) {
                q2.P(false);
            }
            if (state == State.OFF) {
                wh0.i(this.b, false, null);
            } else if (state == state2) {
                wh0.i(this.b, true, wh0.a(q2.x(), q2.U()));
            }
        }
    }

    public boolean h1() {
        qf7 qf7Var = this.N;
        if (qf7Var == null || qf7Var.q() == null) {
            return false;
        }
        pe3 q2 = this.N.q();
        if (!q2.getPlayWhenReady() || q2.getPlaybackState() != 3) {
            return false;
        }
        return true;
    }

    public void h2(int i2, int i3) {
        boolean z2;
        if (i2 / i3 < 1.77f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z0 = z2;
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
    public /* synthetic */ void i() {
        c60.b(this);
    }

    public boolean i1() {
        return this.t;
    }

    public void i2(boolean z2) {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo == null) {
            return;
        }
        videoPlayInfo.playWhenReady = z2;
    }

    @Override // o.or5.e
    public boolean j() {
        this.v = true;
        NavigationManager.k1(this.b, "from_watch_detail");
        if (YtbLoginStatusHelper.l()) {
            v2();
        }
        return true;
    }

    public boolean j1() {
        return k1();
    }

    public final void j2(String str) {
        Dialog dialog = this.G;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        if (this.N.q() == null) {
            w2();
            return;
        }
        this.G = CaptionsSelectDialog.h(this.b, this.N.q(), str);
        Z();
    }

    @Override // o.jc3
    public void k(String str) {
        ge3 ge3Var = this.C;
        if (ge3Var != null) {
            ge3Var.Q1(str);
        }
    }

    public boolean k1() {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo == null) {
            return false;
        }
        return m1(VideoHistoryStackManager.a.d(videoPlayInfo.getHistoryId()));
    }

    public void k2() {
        this.x.d(new e());
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
    public /* synthetic */ void l() {
        c60.a(this);
    }

    public boolean l1() {
        qf7 qf7Var = this.N;
        if (qf7Var == null || qf7Var.q() == null || this.N.q().getPlaybackState() != 3) {
            return false;
        }
        return true;
    }

    public final void l2(String str) {
        Dialog dialog = this.F;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        pe3 q2 = this.N.q();
        if (q2 == null) {
            w2();
            return;
        }
        this.F = PlaySpeedSelectDialog.o(this.b, q2, str);
        Z();
    }

    @Override // o.kf3
    public void m() {
        pe3 q2 = this.N.q();
        if (q2 != null) {
            q2.j().D();
        }
        if (this.p) {
            O1();
        } else if (Config.H()) {
            wk5 wk5Var = this.U;
            if (wk5Var != null && wk5Var.j()) {
                E1();
            } else {
                D1();
            }
        } else {
            this.x.d(new m());
        }
    }

    public final boolean m1(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return false;
        }
        return !TextUtils.isEmpty(intent.getData().getQueryParameter("url"));
    }

    public void m2(FragmentActivity fragmentActivity) {
        Dialog dialog = this.D;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        pe3 q2 = this.N.q();
        if (q2 == null) {
            w2();
            return;
        }
        VideoTracker.g(q2.e());
        this.D = PlaybackOptionsDialog.t(fragmentActivity, q2, this.C);
        Z();
    }

    @Override // o.nh3
    public void n(boolean z2) {
        this.u = z2;
    }

    public final void n2() {
        if (z0()) {
            this.R.d();
            this.X.postDelayed(this.Z, Config.g1());
        }
    }

    @Override // o.kf3
    public boolean o() {
        return f36.g(this.N.r(), this.c.f0().r());
    }

    public final /* synthetic */ String o1() {
        return this.k.videoUrl;
    }

    public final void o2(String str) {
        Dialog dialog = this.E;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        pe3 q2 = this.N.q();
        if (q2 == null) {
            w2();
            return;
        }
        this.E = PlaybackQualitySelectDialog.s(q2, this.b, str);
        Z();
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.g
    public void onVolumeChanged(int i2) {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null && !videoPlayInfo.isVolumeReported()) {
            this.k.setVolumeReported(true);
            VideoTracker.w();
        }
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
    public void p(long j2) {
        if (b1()) {
            return;
        }
        this.x.d(new r());
    }

    public void p1() {
        DeviceOrientationHelper deviceOrientationHelper = this.j;
        if (deviceOrientationHelper != null) {
            deviceOrientationHelper.g();
        }
    }

    public final void p2() {
        boolean isInPictureInPictureMode;
        if (WindowPlayUtils.h()) {
            isInPictureInPictureMode = this.b.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                return;
            }
        }
        this.T = true;
        this.r = true;
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo != null) {
            videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
        }
        this.x.d(new c());
    }

    @Override // o.or5.e
    public boolean q() {
        return O0(false, false);
    }

    public boolean q1() {
        if ("youtube_music_home".equals(this.l) && !TextUtils.isEmpty(this.f450o) && hc9.a(this.f450o)) {
            return true;
        }
        return false;
    }

    public final void q2() {
        this.X.postDelayed(this.Y, Config.m2());
    }

    @Override // o.e45.b
    public void r() {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo == null) {
            return;
        }
        videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
        videoPlayInfo.playWhenReady = true;
        L1(videoPlayInfo);
    }

    public final void r1(int i2) {
        boolean z2;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        N0(z2);
    }

    @Override // com.snaptube.premium.playback.detail.DeviceOrientationHelper.a
    public void s(DeviceOrientationHelper.DeviceOrientation deviceOrientation) {
        if (this.j == null) {
            return;
        }
        this.c.x2();
        this.j.e();
    }

    public void s1(boolean z2) {
        this.I.setOnBrightnessVolumeChangedListener(null);
        zr7.a(this.B);
        this.M = null;
        this.K = null;
        this.L = null;
        this.a = null;
        if (z2) {
            this.N.E();
        }
        this.x.g();
    }

    public final void s2() {
        this.X.removeCallbacks(this.Y);
    }

    @Override // o.or5.e
    public boolean t() {
        if (z35.B(this.b)) {
            K1();
            return true;
        }
        return false;
    }

    public void t1(boolean z2) {
        ProductionEnv.d("VideoPlaybackController", "onHiddenChanged: " + z2);
        if (this.k != null && !z2 && this.N.w() && this.k != null && z35.B(this.b)) {
            r2(this.k);
        }
    }

    public void t2(boolean z2) {
        u2(z2, false);
    }

    @Override // o.kf3
    public void u(int i2) {
        ve3 r2 = this.N.r();
        if (r2 != null) {
            r2.d(f36.d(this.c.f0(), i2));
        }
    }

    public void u1(Configuration configuration) {
        boolean b1 = b1();
        int i2 = configuration.orientation;
        this.w = i2;
        if (i2 == 2) {
            a2(true);
        } else if (this.z0) {
            g2(true);
        } else {
            g2(false);
            a2(false);
        }
        if (b1) {
            if (a1()) {
                P1();
            }
            if (!b1()) {
                Q1("auto_adjust_exit_full_screen", null);
            }
        } else if (c1()) {
            Q1("auto_adjust_full_screen", null);
        }
    }

    public void u2(boolean z2, boolean z3) {
        if (z3) {
            this.N.K();
        }
        qf7 qf7Var = this.N;
        if (qf7Var != null) {
            qf7Var.U(z2);
        }
        M1();
    }

    @Override // o.pv.e
    public void v() {
        boolean isInPictureInPictureMode;
        pe3 q2 = this.N.q();
        if (q2 != null && q2.b()) {
            if (WindowPlayUtils.h()) {
                isInPictureInPictureMode = this.b.isInPictureInPictureMode();
                if (isInPictureInPictureMode) {
                    return;
                }
            }
            this.x.d(new t());
        }
    }

    public void v1(boolean z2) {
        Z();
        D2();
        H2(z2);
        if (z2) {
            s2();
            T0();
            S0();
            this.x.d(new p());
        }
    }

    public final void v2() {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_401expired_page_sign_in").reportEvent();
    }

    @Override // com.snaptube.premium.playback.detail.a.InterfaceC0423a
    public void w() {
        T0();
        o2("video_poor_network_switch_quality_popup");
    }

    public final void w1(boolean z2) {
        VideoPlayInfo videoPlayInfo = this.k;
        if (videoPlayInfo == null) {
            return;
        }
        if (videoPlayInfo.retryTime > 0 && z2) {
            K1();
        } else if (!z35.B(this.b)) {
            ve7.b(this.b, R.string.no_connection, -1).f();
            this.P.p(true);
        } else {
            this.q = false;
            Q0();
            if (this.r) {
                this.r = false;
                VideoPlayInfo videoPlayInfo2 = this.k;
                videoPlayInfo2.position = videoPlayInfo2.videoDetailInfo.M;
                this.N.L(0L);
                V1();
                if (this.Q.i()) {
                    this.N.F();
                }
            }
            if (this.T) {
                this.T = false;
                L1(this.k);
                return;
            }
            V1();
        }
    }

    public final void w2() {
        ProductionEnv.throwExceptForDebugging("PlayerNullException", new NullPointerException("player should not be null"));
    }

    @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
    public void x(NetworkInfo networkInfo) {
        or5 or5Var = this.P;
        qf7 qf7Var = this.N;
        if (or5Var != null && or5Var.l() && qf7Var.o() == 1) {
            VideoPlayInfo videoPlayInfo = this.k;
            if (videoPlayInfo != null) {
                videoPlayInfo.retryTime = 0;
            }
            or5Var.i();
            N1();
        }
    }

    public final void x1() {
        this.x.d(new a0(this.N.q()));
    }

    public final void x2() {
        ju2.a.a(this.b, b1());
    }

    @Override // o.nh3
    public long y(String str) {
        String H;
        if (this.I == null || (H = hb9.H(str)) == null || !H.equals(hb9.H(this.g))) {
            return 0L;
        }
        return this.I.getContinuePlayPosition();
    }

    public final void y1() {
        this.x.d(new b0(this.N.q()));
    }

    public final boolean y2() {
        if (this.U.j()) {
            RxBus.d().g(1276, 17);
            return true;
        }
        return false;
    }

    public final boolean z0() {
        pe3 q2;
        ie3 f2;
        wk5 wk5Var = this.U;
        if ((wk5Var != null && wk5Var.j()) || (q2 = this.N.q()) == null || !q2.C()) {
            return false;
        }
        List<ie3> i2 = q2.i();
        if (ru0.c(i2) || (f2 = q2.f()) == null) {
            return false;
        }
        int i3 = Integer.MAX_VALUE;
        for (ie3 ie3Var : i2) {
            if (ie3Var.getQualityId() < i3) {
                i3 = ie3Var.getQualityId();
            }
        }
        if (i3 == f2.getQualityId()) {
            return false;
        }
        return true;
    }

    public final void z1() {
        B2();
    }

    public void z2() {
        qf7 qf7Var;
        pe3 q2;
        if (this.q || (qf7Var = this.N) == null || (q2 = qf7Var.q()) == null || q2.getPlaybackState() == 4) {
            return;
        }
        if (q2.getCurrentPosition() == 0) {
            R1();
        }
        w1(false);
        if (this.u) {
            Z();
        }
    }
}
