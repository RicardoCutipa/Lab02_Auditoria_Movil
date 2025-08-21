package com.snaptube.premium.whatsapp.gallery;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.gallery.VideoGalleryView;
import com.wandoujia.em.common.protomodel.Card;
import java.io.File;
import java.io.IOException;
import o.a78;
import o.dd8;
import o.ef1;
import o.eo8;
import o.fo8;
import o.g72;
import o.hi6;
import o.it5;
import o.ne1;
import o.tg;
import o.tt5;
import o.ug;
import o.vu2;
import o.vv7;
import o.wf1;
import o.z19;
/* loaded from: classes4.dex */
public class VideoGalleryView extends BaseGalleryView implements fo8 {
    public PlayerView d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public j h;
    public SeekBar i;
    public String j;
    public Runnable k;
    public boolean l;
    public boolean m;
    public Handler n;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoGalleryView.this.h == null) {
                VideoGalleryView.this.r();
                VideoGalleryView.this.A();
                return;
            }
            if (!VideoGalleryView.this.t()) {
                VideoGalleryView.this.z();
            } else {
                VideoGalleryView.this.x();
            }
            new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "play whatsapp video from gallery").setProperty("card_id", 3002).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements SeekBar.OnSeekBarChangeListener {
        public b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoGalleryView.this.l = true;
            VideoCoverView videoCoverView = VideoGalleryView.this.b;
            if (videoCoverView != null) {
                videoCoverView.c();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoGalleryView.this.l = false;
            if (VideoGalleryView.this.t()) {
                VideoGalleryView.this.h.seekTo((seekBar.getProgress() / 100.0f) * ((float) VideoGalleryView.this.h.getDuration()));
            }
            VideoCoverView videoCoverView = VideoGalleryView.this.b;
            if (videoCoverView != null) {
                videoCoverView.f();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements a.InterfaceC0227a {
        public final /* synthetic */ FileDataSource a;

        public c(FileDataSource fileDataSource) {
            this.a = fileDataSource;
        }

        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
        public com.google.android.exoplayer2.upstream.a createDataSource() {
            return this.a;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements ug {
        public d() {
        }

        @Override // o.ug
        public /* synthetic */ void A(ug.a aVar, int i, long j, long j2) {
            tg.b(this, aVar, i, j, j2);
        }

        @Override // o.ug
        public /* synthetic */ void B(ug.a aVar, int i, ne1 ne1Var) {
            tg.e(this, aVar, i, ne1Var);
        }

        @Override // o.ug
        public /* synthetic */ void C(ug.a aVar, h.b bVar, h.c cVar) {
            tg.l(this, aVar, bVar, cVar);
        }

        @Override // o.ug
        public /* synthetic */ void D(ug.a aVar, int i) {
            tg.C(this, aVar, i);
        }

        @Override // o.ug
        public /* synthetic */ void E(ug.a aVar, int i, long j, long j2) {
            tg.c(this, aVar, i, j, j2);
        }

        @Override // o.ug
        public /* synthetic */ void F(ug.a aVar) {
            tg.p(this, aVar);
        }

        @Override // o.ug
        public /* synthetic */ void G(ug.a aVar, int i) {
            tg.a(this, aVar, i);
        }

        @Override // o.ug
        public /* synthetic */ void H(ug.a aVar, ExoPlaybackException exoPlaybackException) {
            tg.u(this, aVar, exoPlaybackException);
        }

        @Override // o.ug
        public /* synthetic */ void I(ug.a aVar, h.c cVar) {
            tg.E(this, aVar, cVar);
        }

        @Override // o.ug
        public /* synthetic */ void a(ug.a aVar, int i, int i2) {
            tg.B(this, aVar, i, i2);
        }

        @Override // o.ug
        public /* synthetic */ void b(ug.a aVar, int i) {
            tg.t(this, aVar, i);
        }

        @Override // o.ug
        public /* synthetic */ void c(ug.a aVar, boolean z) {
            tg.o(this, aVar, z);
        }

        @Override // o.ug
        public /* synthetic */ void d(ug.a aVar, Surface surface) {
            tg.y(this, aVar, surface);
        }

        @Override // o.ug
        public /* synthetic */ void e(ug.a aVar, TrackGroupArray trackGroupArray, a78 a78Var) {
            tg.D(this, aVar, trackGroupArray, a78Var);
        }

        @Override // o.ug
        public /* synthetic */ void f(ug.a aVar, h.b bVar, h.c cVar) {
            tg.n(this, aVar, bVar, cVar);
        }

        @Override // o.ug
        public /* synthetic */ void g(ug.a aVar, boolean z) {
            tg.A(this, aVar, z);
        }

        @Override // o.ug
        public /* synthetic */ void h(ug.a aVar, Metadata metadata) {
            tg.r(this, aVar, metadata);
        }

        @Override // o.ug
        public /* synthetic */ void i(ug.a aVar, int i) {
            tg.z(this, aVar, i);
        }

        @Override // o.ug
        public /* synthetic */ void j(ug.a aVar) {
            tg.x(this, aVar);
        }

        @Override // o.ug
        public /* synthetic */ void k(ug.a aVar, int i, String str, long j) {
            tg.f(this, aVar, i, str, j);
        }

        @Override // o.ug
        public /* synthetic */ void l(ug.a aVar, int i, Format format) {
            tg.g(this, aVar, i, format);
        }

        @Override // o.ug
        public /* synthetic */ void m(ug.a aVar, boolean z, int i) {
            tg.v(this, aVar, z, i);
        }

        @Override // o.ug
        public void n(ug.a aVar) {
            VideoGalleryView.this.m = false;
        }

        @Override // o.ug
        public /* synthetic */ void o(ug.a aVar) {
            tg.q(this, aVar);
        }

        @Override // o.ug
        public /* synthetic */ void p(ug.a aVar, h.b bVar, h.c cVar) {
            tg.k(this, aVar, bVar, cVar);
        }

        @Override // o.ug
        public /* synthetic */ void q(ug.a aVar, h.b bVar, h.c cVar, IOException iOException, boolean z) {
            tg.m(this, aVar, bVar, cVar, iOException, z);
        }

        @Override // o.ug
        public /* synthetic */ void r(ug.a aVar, int i, long j) {
            tg.i(this, aVar, i, j);
        }

        @Override // o.ug
        public /* synthetic */ void s(ug.a aVar, int i) {
            tg.w(this, aVar, i);
        }

        @Override // o.ug
        public /* synthetic */ void t(ug.a aVar, boolean z) {
            tg.j(this, aVar, z);
        }

        @Override // o.ug
        public /* synthetic */ void u(ug.a aVar, int i, ne1 ne1Var) {
            tg.d(this, aVar, i, ne1Var);
        }

        @Override // o.ug
        public void v(ug.a aVar) {
            VideoGalleryView.this.m = true;
        }

        @Override // o.ug
        public /* synthetic */ void w(ug.a aVar, int i, int i2, int i3, float f) {
            tg.F(this, aVar, i, i2, i3, f);
        }

        @Override // o.ug
        public /* synthetic */ void x(ug.a aVar, h.c cVar) {
            tg.h(this, aVar, cVar);
        }

        @Override // o.ug
        public /* synthetic */ void y(ug.a aVar, float f) {
            tg.G(this, aVar, f);
        }

        @Override // o.ug
        public /* synthetic */ void z(ug.a aVar, it5 it5Var) {
            tg.s(this, aVar, it5Var);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Player.c {
        public e() {
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void a(it5 it5Var) {
            tt5.c(this, it5Var);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void e(ExoPlaybackException exoPlaybackException) {
            tt5.e(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void f(int i) {
            tt5.d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void g(k kVar, int i) {
            tt5.k(this, kVar, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onLoadingChanged(boolean z) {
            tt5.b(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            int i2;
            ImageView imageView = VideoGalleryView.this.e;
            if (VideoGalleryView.this.t()) {
                i2 = R.drawable.ic_pause_filled;
            } else {
                i2 = R.drawable.ic_play_filled;
            }
            imageView.setImageResource(i2);
            if (i == 4) {
                VideoGalleryView.this.q();
                VideoGalleryView.this.i.setProgress(100);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            tt5.g(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onRepeatModeChanged(int i) {
            tt5.h(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onSeekProcessed() {
            tt5.i(this);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            tt5.j(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            tt5.m(this, trackGroupArray, a78Var);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void v(k kVar, Object obj, int i) {
            tt5.l(this, kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void y(boolean z) {
            tt5.a(this, z);
        }
    }

    public VideoGalleryView(@NonNull Context context) {
        super(context);
        this.l = false;
        this.m = false;
        this.n = new Handler(Looper.myLooper());
        c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        j jVar = this.h;
        if (jVar != null && jVar.getPlaybackState() != 4 && this.h.getPlaybackState() != 1 && this.h.getPlayWhenReady()) {
            return true;
        }
        return false;
    }

    private void y() {
        j jVar = this.h;
        if (jVar == null) {
            r();
            A();
        } else if (jVar.F0()) {
            x();
        } else {
            z();
        }
    }

    public void A() {
        if (!this.m && t()) {
            int currentPosition = (int) ((((float) this.h.getCurrentPosition()) / ((float) this.h.getDuration())) * 100.0f);
            if (!this.l) {
                this.i.setProgress(currentPosition);
            }
            this.f.setText(w(Long.valueOf(this.h.getCurrentPosition())));
            this.g.setText(w(Long.valueOf(this.h.getDuration())));
        }
        this.n.postDelayed(this.k, 1000L);
    }

    public void B() {
        this.n.removeCallbacks(this.k);
    }

    @Override // o.fb3
    public void a(Card card, int i) {
        this.j = z19.d(card);
        this.a.setVisibility(0);
        View view = this.c;
        if (view != null) {
            view.setVisibility(4);
        }
        SnapTubeLogger.v("VideoGalleryView", "mVideoUrl=" + this.j);
        ((hi6) com.bumptech.glide.a.v(getContext()).u(Uri.fromFile(new File(this.j))).q()).H0(this.a);
        y();
    }

    @Override // com.snaptube.premium.whatsapp.gallery.BaseGalleryView
    public void c(Context context) {
        View.inflate(context, R.layout.view_whatsapp_gallery_video, this);
        super.c(context);
        this.d = (PlayerView) findViewById(R.id.player_view);
        this.f = (TextView) vv7.i(getContext()).findViewById(R.id.tv_current_time);
        this.g = (TextView) vv7.i(getContext()).findViewById(R.id.tv_total_time);
        this.i = (SeekBar) vv7.i(getContext()).findViewById(R.id.seekbar);
        ImageView imageView = (ImageView) findViewById(R.id.play_image);
        this.e = imageView;
        imageView.setOnClickListener(new a());
        VideoCoverView videoCoverView = this.b;
        if (videoCoverView != null) {
            videoCoverView.setStatusChangeListener(new vu2() { // from class: o.un8
                @Override // o.vu2
                public final Object invoke(Object obj) {
                    dd8 u;
                    u = VideoGalleryView.this.u((Boolean) obj);
                    return u;
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: o.vn8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoGalleryView.this.v(view);
            }
        });
        this.k = new Runnable() { // from class: o.wn8
            @Override // java.lang.Runnable
            public final void run() {
                VideoGalleryView.this.A();
            }
        };
    }

    @Override // com.snaptube.premium.whatsapp.gallery.BaseGalleryView
    public void e(boolean z) {
        super.e(z);
        if (z) {
            s();
            z();
            View view = this.c;
            if (view != null && z) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        this.i.setOnSeekBarChangeListener(null);
        q();
        View view2 = this.c;
        if (view2 != null && z) {
            view2.setVisibility(4);
        }
    }

    @Override // o.fo8
    public /* synthetic */ void n(int i, int i2) {
        eo8.a(this, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // o.fo8
    public void onRenderedFirstFrame() {
        this.a.setVisibility(8);
    }

    @Override // o.fo8
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    public void q() {
        this.e.setVisibility(0);
        j jVar = this.h;
        if (jVar != null) {
            jVar.setPlayWhenReady(false);
            this.h.stop();
            this.h.release();
            this.d.setUseController(false);
            this.h = null;
        }
        B();
    }

    public final void r() {
        this.d.requestFocus();
        if (this.h == null) {
            a.d dVar = new a.d(new ef1());
            this.d.setUseController(false);
            j f = g72.f(getContext().getApplicationContext(), new DefaultTrackSelector(dVar));
            this.h = f;
            f.a(this);
            this.d.setPlayer(this.h);
            this.h.setPlayWhenReady(true);
            wf1 wf1Var = new wf1();
            DataSpec dataSpec = new DataSpec(Uri.fromFile(new File(this.j)));
            FileDataSource fileDataSource = new FileDataSource();
            try {
                fileDataSource.a(dataSpec);
            } catch (FileDataSource.FileDataSourceException e2) {
                e2.printStackTrace();
            }
            this.h.H0(new k.a(new c(fileDataSource), wf1Var).createMediaSource(fileDataSource.getUri()));
            this.h.z0(new d());
            this.h.J(new e());
        }
    }

    public final void s() {
        this.i.setOnSeekBarChangeListener(new b());
    }

    public final /* synthetic */ dd8 u(Boolean bool) {
        int i;
        ImageView imageView = this.e;
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        return null;
    }

    public final /* synthetic */ void v(View view) {
        VideoCoverView videoCoverView = this.b;
        if (videoCoverView != null) {
            videoCoverView.g();
        }
    }

    public String w(Long l) {
        if (l.longValue() < 0) {
            return "00:00";
        }
        long longValue = l.longValue() / 1000;
        StringBuilder sb = new StringBuilder();
        long j = longValue / 3600;
        if (j > 1 && j < 9) {
            sb.append(0);
        }
        if (j > 0) {
            sb.append(j);
            sb.append(":");
        }
        long j2 = longValue % 3600;
        long j3 = j2 / 60;
        if (j3 < 10) {
            sb.append(0);
        }
        sb.append(j3);
        sb.append(":");
        long j4 = j2 % 60;
        if (j4 < 10) {
            sb.append(0);
        }
        sb.append(j4);
        return sb.toString();
    }

    public void x() {
        j jVar = this.h;
        if (jVar != null) {
            jVar.setPlayWhenReady(false);
            B();
        }
    }

    public final void z() {
        j jVar = this.h;
        if (jVar == null) {
            r();
            this.h.getPlaybackState();
            A();
        } else if (jVar != null) {
            float progress = this.i.getProgress() / 100.0f;
            if (progress > 0.0f) {
                j jVar2 = this.h;
                jVar2.seekTo(progress * ((float) jVar2.getDuration()));
            }
            this.h.setPlayWhenReady(true);
            this.h.getPlaybackState();
            A();
        }
    }

    public VideoGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = false;
        this.m = false;
        this.n = new Handler(Looper.myLooper());
        c(context);
    }

    public VideoGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = false;
        this.m = false;
        this.n = new Handler(Looper.myLooper());
        c(context);
    }
}
