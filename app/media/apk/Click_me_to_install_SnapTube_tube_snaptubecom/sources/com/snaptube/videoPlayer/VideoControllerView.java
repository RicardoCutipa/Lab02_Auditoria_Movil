package com.snaptube.videoPlayer;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.exoplayer.impl.AspectRatio;
import com.snaptube.exoplayer.view.BrightnessVolumeProgressView;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.util.ProductionEnv;
import com.snaptube.videoPlayer.VideoControllerView;
import com.snaptube.videoPlayer.a;
import java.lang.ref.WeakReference;
import java.util.Objects;
import o.a0;
import o.do7;
import o.e08;
import o.jk1;
import o.pu6;
import o.rh2;
import o.va7;
import o.vc0;
import o.vv7;
import o.w3;
import o.wv6;
import o.yh;
import o.yl4;
/* loaded from: classes4.dex */
public class VideoControllerView extends RelativeLayout implements View.OnClickListener, a.InterfaceC0467a {
    public static final int[] N = {R.id.back, R.id.tv_header_title, R.id.adjust_aspect_ratio, R.id.play_as_music, R.id.play_control, R.id.iv_play_previous, R.id.iv_play_pause, R.id.iv_play_next, R.id.ib_replay_finish, R.id.bottom_bar};
    public static final AspectRatio[] O = {AspectRatio.AR_ASPECT_FILL_PARENT, AspectRatio.AR_ASPECT_FILL_PARENT_WIDTH, AspectRatio.AR_ASPECT_FILL_PARENT_HEIGHT, AspectRatio.AR_ASPECT_WRAP_CONTENT};
    public static final int[] P = {R.string.video_player_fill_parent, R.string.video_player_fill_parent_width, R.string.video_player_fill_parent_height, R.string.video_player_wrap_content};
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public Animation E;
    public float F;
    public boolean G;
    public f H;
    public final BroadcastReceiver I;
    public final SeekBar.OnSeekBarChangeListener J;
    public GestureModifyType K;
    public final View.OnTouchListener L;
    public final MediaControllerCompat.Callback M;
    public int a;
    public float b;
    public float c;
    public boolean d;
    public ViewType e;
    public Handler f;
    public com.snaptube.videoPlayer.a g;
    public PlaybackStateCompat h;
    public MediaMetadataCompat i;
    public long j;
    public long k;
    public ImageView l;
    public SeekBar m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f496o;
    public TextView p;
    public View q;
    public View r;
    public View s;
    public BrightnessVolumeProgressView t;
    public ViewGroup u;
    public AppCompatActivity v;
    public Window w;
    public AudioManager x;
    public GestureDetector y;
    public boolean z;

    /* loaded from: classes4.dex */
    public enum GestureModifyType {
        NONE,
        PROGRESS,
        VOLUME,
        BRIGHTNESS
    }

    /* loaded from: classes4.dex */
    public enum ViewType {
        NONE,
        PLAYBACK,
        TIME_CONTROL,
        VOLUME_CONTROL,
        BRIGHTNESS_CONTROL,
        PLAY_COMPLETED_CONTROL
    }

    /* loaded from: classes4.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                VideoControllerView.this.j0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends va7 {
        public b() {
        }

        @Override // o.va7, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            VideoControllerView.this.s.setVisibility(8);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements SeekBar.OnSeekBarChangeListener {
        public boolean a = false;

        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            long j = (VideoControllerView.this.j * i) / 1000;
            VideoControllerView.this.n.setText(e08.D(j));
            if (VideoControllerView.this.A && z) {
                VideoControllerView.this.d0(ViewType.TIME_CONTROL);
                MediaControllerCompat.TransportControls transportControls = VideoControllerView.this.getTransportControls();
                if (transportControls != null) {
                    transportControls.seekTo(j);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoControllerView.this.A = true;
            VideoControllerView.this.f.removeMessages(1);
            this.a = VideoControllerView.this.V();
            MediaControllerCompat.TransportControls transportControls = VideoControllerView.this.getTransportControls();
            if (transportControls != null) {
                transportControls.pause();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoControllerView.this.A = false;
            MediaControllerCompat.TransportControls transportControls = VideoControllerView.this.getTransportControls();
            if (transportControls != null && this.a) {
                transportControls.play();
            }
            VideoControllerView.this.d0(ViewType.TIME_CONTROL);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            VideoControllerView.this.a0();
            if (VideoControllerView.this.e == ViewType.PLAY_COMPLETED_CONTROL) {
                return false;
            }
            if (VideoControllerView.this.y.onTouchEvent(motionEvent)) {
                return true;
            }
            if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && VideoControllerView.this.C) {
                VideoControllerView.this.C = false;
                VideoControllerView.this.R();
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class e extends MediaControllerCompat.Callback {
        public e() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            VideoControllerView.this.setMetadata(mediaMetadataCompat);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            VideoControllerView.this.setPlaybackState(playbackStateCompat);
        }
    }

    /* loaded from: classes4.dex */
    public interface f {
        void a();

        void b();

        void c();
    }

    /* loaded from: classes4.dex */
    public static class g extends Handler {
        public final WeakReference a;

        public g(VideoControllerView videoControllerView) {
            super(Looper.myLooper());
            this.a = new WeakReference(videoControllerView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1 && this.a.get() != null) {
                ((VideoControllerView) this.a.get()).S(false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h extends GestureDetector.SimpleOnGestureListener {
        public float a;
        public float b;

        public h() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            VideoControllerView.this.P();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            float y = motionEvent.getY();
            int b = do7.b(VideoControllerView.this.getContext());
            if (y > b && y < wv6.d(VideoControllerView.this.getContext()) + b) {
                return true;
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            boolean z = true;
            VideoControllerView.this.C = true;
            if (VideoControllerView.this.K == GestureModifyType.NONE) {
                if (Math.abs(f) >= Math.abs(f2)) {
                    VideoControllerView.this.K = GestureModifyType.PROGRESS;
                    VideoControllerView.this.e = ViewType.TIME_CONTROL;
                    VideoControllerView videoControllerView = VideoControllerView.this;
                    videoControllerView.d = videoControllerView.V();
                } else if (motionEvent.getX() > VideoControllerView.this.getWidth() / 2.0f) {
                    VideoControllerView.this.K = GestureModifyType.VOLUME;
                    VideoControllerView.this.e = ViewType.VOLUME_CONTROL;
                } else {
                    VideoControllerView.this.K = GestureModifyType.BRIGHTNESS;
                    VideoControllerView.this.e = ViewType.BRIGHTNESS_CONTROL;
                }
            }
            float f3 = this.a + f2;
            float f4 = this.b + f;
            int d = jk1.d(VideoControllerView.this.getContext(), f3);
            int d2 = jk1.d(VideoControllerView.this.getContext(), f4);
            if (VideoControllerView.this.K == GestureModifyType.VOLUME) {
                z = VideoControllerView.this.O(d);
            } else if (VideoControllerView.this.K == GestureModifyType.BRIGHTNESS) {
                z = VideoControllerView.this.M(d);
            } else if (VideoControllerView.this.K == GestureModifyType.PROGRESS) {
                z = VideoControllerView.this.N(-d2);
            }
            this.a = (z || this.a * f2 < 0.0f) ? 0.0f : 0.0f;
            this.b = (z || this.b * f < 0.0f) ? 0.0f : 0.0f;
            VideoControllerView videoControllerView2 = VideoControllerView.this;
            videoControllerView2.d0(videoControllerView2.e);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (VideoControllerView.this.z) {
                VideoControllerView.this.S(false);
                return true;
            }
            VideoControllerView.this.d0(ViewType.PLAYBACK);
            return true;
        }
    }

    public VideoControllerView(Context context) {
        super(context);
        this.d = false;
        this.e = ViewType.NONE;
        this.F = 0.0f;
        this.I = new a();
        this.J = new c();
        this.K = GestureModifyType.NONE;
        this.L = new d();
        this.M = new e();
        T(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaControllerCompat.TransportControls getTransportControls() {
        MediaControllerCompat mediaController = MediaControllerCompat.getMediaController(getActivity());
        if (mediaController != null) {
            return mediaController.getTransportControls();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        this.i = mediaMetadataCompat;
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackState(PlaybackStateCompat playbackStateCompat) {
        this.h = playbackStateCompat;
        Y();
    }

    private void setVolume(float f2) {
        if (this.a <= 0) {
            return;
        }
        float f3 = this.b + f2;
        this.b = f3;
        float min = Math.min(Math.max(f3, 0.01f), this.a);
        this.b = min;
        int i = (int) min;
        this.x.setStreamVolume(3, i, 0);
        this.t.setProgress((i * 100) / this.a);
    }

    public final boolean M(int i) {
        float f2 = i * 0.006f;
        if (Math.abs(f2) < 0.01f) {
            return false;
        }
        float f3 = this.c + (f2 * 1.0f);
        this.c = f3;
        this.c = Math.min(Math.max(f3, 0.0f), 1.0f);
        WindowManager.LayoutParams attributes = this.w.getAttributes();
        attributes.screenBrightness = this.c;
        this.w.setAttributes(attributes);
        this.t.setProgress((int) (this.c * 100.0f));
        return true;
    }

    public final boolean N(int i) {
        float f2;
        if (Math.abs(i * 100.0f) < 1000.0f) {
            return false;
        }
        this.B = true;
        long max = Math.max(Math.min(((float) this.k) + f2, this.j), 0L);
        this.F += (float) (max - this.k);
        this.k = max;
        SeekBar seekBar = this.m;
        if (seekBar != null) {
            long j = this.j;
            if (j > 0) {
                seekBar.setProgress((int) ((1000 * max) / j));
                MediaControllerCompat.TransportControls transportControls = getTransportControls();
                if (transportControls != null) {
                    if (V()) {
                        transportControls.pause();
                    }
                    transportControls.seekTo(max);
                }
            }
        }
        return true;
    }

    public final boolean O(int i) {
        float f2 = i * 0.006f;
        if (Math.abs(f2) < 0.01f) {
            return false;
        }
        setVolume(f2 * this.a);
        return true;
    }

    public final void P() {
        MediaControllerCompat.TransportControls transportControls = getTransportControls();
        if (transportControls != null) {
            if (V()) {
                transportControls.pause();
            } else {
                transportControls.play();
            }
        }
    }

    public final void Q() {
        Activity i = vv7.i(getContext());
        if (i != null) {
            S(true);
            i.finish();
        }
    }

    public final void R() {
        if (this.K == GestureModifyType.PROGRESS) {
            this.B = false;
            this.F = 0.0f;
            MediaControllerCompat.TransportControls transportControls = getTransportControls();
            if (transportControls != null && this.d) {
                transportControls.play();
            }
        }
        this.K = GestureModifyType.NONE;
    }

    public final void S(boolean z) {
        setToastText(null);
        if ((z || this.e != ViewType.PLAY_COMPLETED_CONTROL) && this.z) {
            this.z = false;
            this.s.startAnimation(this.E);
            a0();
        }
    }

    public void T(Context context) {
        if (context instanceof AppCompatActivity) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            this.v = appCompatActivity;
            this.w = appCompatActivity.getWindow();
            Intent intent = this.v.getIntent();
            if (intent != null && "android.intent.action.VIEW".equals(intent.getAction())) {
                this.G = true;
            }
            this.f = new g(this);
            this.D = Config.G2(true);
            this.x = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.g = new com.snaptube.videoPlayer.a(context, this);
            GestureDetector gestureDetector = new GestureDetector(context, new h());
            this.y = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.E = alphaAnimation;
            alphaAnimation.setDuration(300L);
            this.E.setAnimationListener(new b());
            return;
        }
        throw new IllegalArgumentException("context is not a AppCompatActivity ");
    }

    public final void U() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        setOnTouchListener(this.L);
        int[] iArr = {R.id.iv_play_pause, R.id.iv_play_next, R.id.iv_play_previous, R.id.play_as_music, R.id.ib_replay_finish, R.id.back, R.id.adjust_aspect_ratio, R.id.iv_fullscreen};
        for (int i = 0; i < 8; i++) {
            View findViewById = findViewById(iArr[i]);
            if (findViewById != null) {
                findViewById.setOnClickListener(this);
            }
        }
        this.l = (ImageView) findViewById(R.id.iv_play_pause);
        this.f496o = (TextView) findViewById(R.id.tv_total_time);
        this.n = (TextView) findViewById(R.id.tv_current_time);
        this.q = findViewById(R.id.iv_play_next);
        this.r = findViewById(R.id.iv_play_previous);
        this.t = (BrightnessVolumeProgressView) findViewById(R.id.brightness_volume_progress_view);
        this.p = (TextView) findViewById(R.id.msg);
        this.s = findViewById(R.id.media_controller_container);
        SeekBar seekBar = (SeekBar) findViewById(R.id.play_process);
        this.m = seekBar;
        seekBar.setOnSeekBarChangeListener(this.J);
        this.m.setMax(1000);
        this.u = (ViewGroup) findViewById(R.id.play_control);
    }

    public final boolean V() {
        PlaybackStateCompat playbackStateCompat = this.h;
        if (playbackStateCompat == null) {
            return false;
        }
        int state = playbackStateCompat.getState();
        if (state != 6 && state != 3) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void W(MediaDescriptionCompat mediaDescriptionCompat, Integer num) {
        if (DefaultPlaylist.ALL_VAULT_AUDIOS.getId() != num.intValue() && DefaultPlaylist.ALL_VAULT_VIDEOS.getId() != num.intValue()) {
            new com.snaptube.premium.action.f(mediaDescriptionCompat.getMediaId()).execute();
        } else {
            String h2 = yl4.h(this.i);
            Context y = PhoenixApplication.y();
            if (h2 == null) {
                h2 = "";
            }
            new com.snaptube.premium.action.g(y, h2).execute();
        }
        Q();
    }

    public final void X() {
        long j = 0;
        if (this.i == null) {
            this.j = 0L;
            return;
        }
        i0();
        MediaMetadataCompat mediaMetadataCompat = this.i;
        if (mediaMetadataCompat != null) {
            j = yl4.f(mediaMetadataCompat);
        }
        this.j = j;
        f0();
    }

    public final void Y() {
        boolean z;
        ViewType viewType;
        ViewType viewType2;
        if (this.h == null) {
            d0(ViewType.NONE);
            return;
        }
        MediaControllerCompat mediaController = MediaControllerCompat.getMediaController(getActivity());
        if (mediaController == null) {
            return;
        }
        Bundle extras = mediaController.getExtras();
        if (extras != null) {
            z = extras.getBoolean("IS_PLAYBACK_COMPLETED");
        } else {
            z = false;
        }
        int state = this.h.getState();
        if (!z && ((viewType = this.e) == (viewType2 = ViewType.PLAY_COMPLETED_CONTROL) || (state != 0 && state != 1))) {
            if ((viewType == ViewType.NONE || viewType == viewType2) && (state == 6 || state == 3 || state == 2)) {
                d0(ViewType.PLAYBACK);
            }
        } else {
            d0(ViewType.PLAY_COMPLETED_CONTROL);
        }
        f0();
        e0();
        g0();
    }

    public final void Z() {
        AspectRatio k = this.g.k();
        int i = 0;
        AspectRatio aspectRatio = O[0];
        while (true) {
            AspectRatio[] aspectRatioArr = O;
            if (i >= aspectRatioArr.length) {
                break;
            } else if (k == aspectRatioArr[i]) {
                int length = (i + 1) % aspectRatioArr.length;
                aspectRatio = aspectRatioArr[length];
                setToastText(getContext().getResources().getString(P[length]));
                h0();
                break;
            } else {
                i++;
            }
        }
        this.g.n(aspectRatio);
    }

    @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
    public void a(MediaControllerCompat mediaControllerCompat) {
        MediaControllerCompat.setMediaController(getActivity(), mediaControllerCompat);
        if (mediaControllerCompat != null) {
            setPlaybackState(mediaControllerCompat.getPlaybackState());
            setMetadata(mediaControllerCompat.getMetadata());
            mediaControllerCompat.registerCallback(this.M);
        }
    }

    public final void a0() {
        this.D = true;
        Config.E5(true, true);
    }

    public final void b0() {
        int i;
        if (this.D) {
            i = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        } else {
            i = 10000;
        }
        c0(i);
    }

    public final void c0(int i) {
        this.s.clearAnimation();
        if (!this.z) {
            this.z = true;
            this.s.setVisibility(0);
            f0();
            j0();
        }
        h0();
        this.f.removeMessages(1);
        Handler handler = this.f;
        handler.sendMessageDelayed(handler.obtainMessage(1), i);
    }

    public final void d0(ViewType viewType) {
        boolean z;
        boolean z2;
        int i;
        this.e = viewType;
        this.t.setVisibility(4);
        if (viewType != ViewType.BRIGHTNESS_CONTROL) {
            z = true;
        } else {
            z = false;
        }
        if (viewType != ViewType.VOLUME_CONTROL) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = z & z2;
        View view = this.s;
        Context context = getContext();
        if (z3) {
            i = R.color.mask_player_control_view;
        } else {
            i = R.color.transparent;
        }
        view.setBackgroundColor(ContextCompat.getColor(context, i));
        if (viewType == ViewType.PLAYBACK) {
            for (int i2 : N) {
                findViewById(i2).setVisibility(0);
            }
            findViewById(R.id.ib_replay_finish).setVisibility(4);
            if (this.G) {
                findViewById(R.id.play_as_music).setVisibility(8);
            }
        } else {
            for (int i3 : N) {
                findViewById(i3).setVisibility(4);
            }
            if (viewType == ViewType.BRIGHTNESS_CONTROL) {
                this.t.setVisibility(0);
                this.t.setIcon(R.drawable.ic_theme_light);
            } else if (viewType == ViewType.VOLUME_CONTROL) {
                this.t.setVisibility(0);
                this.t.setIcon(R.drawable.ic_volume);
            } else if (viewType == ViewType.TIME_CONTROL) {
                findViewById(R.id.bottom_bar).setVisibility(0);
            } else if (viewType == ViewType.PLAY_COMPLETED_CONTROL) {
                this.u.setVisibility(0);
                findViewById(R.id.ib_replay_finish).setVisibility(0);
                findViewById(R.id.iv_play_previous).setVisibility(0);
                findViewById(R.id.iv_play_next).setVisibility(0);
                findViewById(R.id.back).setVisibility(0);
                findViewById(R.id.tv_header_title).setVisibility(0);
            }
        }
        if (viewType == ViewType.NONE) {
            S(true);
        } else if (viewType != ViewType.VOLUME_CONTROL && viewType != ViewType.BRIGHTNESS_CONTROL && viewType != ViewType.TIME_CONTROL) {
            b0();
        } else {
            c0(1500);
        }
    }

    public final void e0() {
        if (V()) {
            this.l.setImageResource(R.drawable.ic_pause_filled);
        } else {
            this.l.setImageResource(R.drawable.ic_play_filled);
        }
    }

    public final void f0() {
        int position;
        if (!this.B && !this.A) {
            PlaybackStateCompat playbackStateCompat = this.h;
            int i = 0;
            if (playbackStateCompat == null) {
                position = 0;
            } else {
                position = (int) playbackStateCompat.getPosition();
            }
            if (position >= 0) {
                i = position;
            }
            long j = i;
            this.k = j;
            SeekBar seekBar = this.m;
            if (seekBar != null) {
                long j2 = this.j;
                if (j2 > 0) {
                    seekBar.setProgress((int) ((j * 1000) / j2));
                }
            }
            this.f496o.setText(e08.D(this.j));
            this.n.setText(e08.D(this.k));
        }
    }

    public final void g0() {
        int i;
        PlaybackStateCompat playbackStateCompat = this.h;
        int i2 = 4;
        if (playbackStateCompat != null && (playbackStateCompat.getActions() & 32) != 0) {
            i = 0;
        } else {
            i = 4;
        }
        PlaybackStateCompat playbackStateCompat2 = this.h;
        if (playbackStateCompat2 != null && (playbackStateCompat2.getActions() & 16) != 0) {
            i2 = 0;
        }
        this.q.setVisibility(i);
        this.r.setVisibility(i2);
    }

    public AppCompatActivity getActivity() {
        return this.v;
    }

    @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
    public void h() {
        MediaControllerCompat mediaController = MediaControllerCompat.getMediaController(getActivity());
        if (mediaController != null) {
            mediaController.unregisterCallback(this.M);
        }
    }

    public final void h0() {
        int i;
        TextView textView = this.p;
        if (TextUtils.isEmpty(textView.getText())) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public final void i0() {
        String h2;
        MediaMetadataCompat mediaMetadataCompat = this.i;
        CharSequence charSequence = null;
        if (mediaMetadataCompat == null) {
            h2 = null;
        } else {
            h2 = yl4.h(mediaMetadataCompat);
        }
        if (TextUtils.isEmpty(h2)) {
            MediaDescriptionCompat t = yl4.t(this.i);
            if (this.i != null && t != null) {
                charSequence = t.getTitle();
            }
        } else {
            LockManager lockManager = LockManager.a;
            charSequence = h2.startsWith(lockManager.H()) ? rh2.j(lockManager.F(h2)) : rh2.b(h2);
        }
        ((TextView) findViewById(R.id.tv_header_title)).setText(charSequence);
    }

    public final void j0() {
        try {
            this.a = this.x.getStreamMaxVolume(3);
            int streamVolume = this.x.getStreamVolume(3);
            if (this.a > 0) {
                float f2 = this.b;
                if (f2 < 0.01f || Math.abs(f2 - streamVolume) >= 1.0f) {
                    float f3 = streamVolume;
                    this.b = f3;
                    this.t.setProgress((int) ((f3 * 100.0f) / this.a));
                }
            }
        } catch (Exception e2) {
            if (!ProductionEnv.isLoggable()) {
                return;
            }
            throw e2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.h(getContext());
        vc0.a(getContext(), this.I, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"), 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.iv_play_pause) {
            P();
        } else if (id == R.id.ib_replay_finish) {
            d0(ViewType.PLAYBACK);
            MediaControllerCompat.TransportControls transportControls = getTransportControls();
            if (transportControls != null) {
                transportControls.seekTo(0L);
                transportControls.play();
            }
        } else if (id == R.id.back) {
            f fVar = this.H;
            if (fVar != null) {
                fVar.c();
                return;
            }
            return;
        } else if (id == R.id.play_as_music) {
            final MediaDescriptionCompat t = yl4.t(this.i);
            if (t != null) {
                try {
                    String mediaId = t.getMediaId();
                    Objects.requireNonNull(mediaId);
                    PhoenixApplication.D().o().f(Long.parseLong(mediaId)).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.lm8
                        @Override // o.w3
                        public final void call(Object obj) {
                            VideoControllerView.this.W(t, (Integer) obj);
                        }
                    }, new a0());
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        } else if (id == R.id.iv_play_next) {
            f fVar2 = this.H;
            if (fVar2 != null) {
                fVar2.a();
            } else {
                MediaControllerCompat.TransportControls transportControls2 = getTransportControls();
                if (transportControls2 != null) {
                    transportControls2.sendCustomAction("play_next", (Bundle) null);
                }
            }
        } else if (id == R.id.iv_play_previous) {
            f fVar3 = this.H;
            if (fVar3 != null) {
                fVar3.b();
            } else {
                MediaControllerCompat.TransportControls transportControls3 = getTransportControls();
                if (transportControls3 != null) {
                    transportControls3.sendCustomAction("play_previous", (Bundle) null);
                }
            }
        } else if (id == R.id.adjust_aspect_ratio) {
            Z();
        } else if (id == R.id.iv_fullscreen) {
            f fVar4 = this.H;
            if (fVar4 != null) {
                fVar4.c();
            }
        } else {
            return;
        }
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getContext().unregisterReceiver(this.I);
        this.g.j(getContext());
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        U();
        d0(this.e);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            keyEvent.startTracking();
            return true;
        } else if (i == 25) {
            setVolume(-1.0f);
            d0(ViewType.VOLUME_CONTROL);
            return true;
        } else if (i == 24) {
            setVolume(1.0f);
            d0(ViewType.VOLUME_CONTROL);
            return true;
        } else {
            return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.isTracking() && !keyEvent.isCanceled()) {
            Q();
            return true;
        } else if (i == 25 || i == 24) {
            return true;
        } else {
            return super.onKeyUp(i, keyEvent);
        }
    }

    public void setCallback(f fVar) {
        this.H = fVar;
    }

    public void setToastText(String str) {
        TextView textView = this.p;
        if (textView != null) {
            textView.setText(str);
            h0();
        }
    }

    public VideoControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.e = ViewType.NONE;
        this.F = 0.0f;
        this.I = new a();
        this.J = new c();
        this.K = GestureModifyType.NONE;
        this.L = new d();
        this.M = new e();
        T(context);
    }

    public VideoControllerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = false;
        this.e = ViewType.NONE;
        this.F = 0.0f;
        this.I = new a();
        this.J = new c();
        this.K = GestureModifyType.NONE;
        this.L = new d();
        this.M = new e();
        T(context);
    }
}
