package com.snaptube.playerv2.player;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.playerv2.player.ProxyExoPlayerImpl;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import o.a78;
import o.b52;
import o.cr3;
import o.cw;
import o.d82;
import o.dd8;
import o.fo8;
import o.g72;
import o.ga4;
import o.i14;
import o.it5;
import o.jh6;
import o.ms4;
import o.nf1;
import o.og0;
import o.pm8;
import o.sn8;
import o.tt5;
import o.tu2;
import o.uu5;
import o.zz7;
import rx.exceptions.CompositeException;
/* loaded from: classes3.dex */
public final class ProxyExoPlayerImpl implements Player, Player.a, Player.e, Player.d {
    public static final b y = new b(null);
    public final boolean a;
    public final Handler b;
    public final j c;
    public final Handler d;
    public boolean e;
    public int f;
    public boolean g;
    public it5 h;
    public long i;
    public final c j;
    public final CopyOnWriteArraySet k;
    public final CopyOnWriteArraySet l;
    public final CopyOnWriteArraySet m;
    public final CopyOnWriteArraySet n;

    /* renamed from: o  reason: collision with root package name */
    public final CopyOnWriteArraySet f389o;
    public og0 p;
    public sn8 q;
    public volatile long r;
    public final i14 s;
    public final Runnable t;
    public b52 u;
    public float v;
    public Integer w;
    public Exception x;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/snaptube/playerv2/player/ProxyExoPlayerImpl$ProxyTextureView;", "Landroid/view/TextureView;", "Landroid/content/Context;", "context", "Landroid/os/Handler;", "mHandler", "", "multiPlayer", "<init>", "(Landroid/content/Context;Landroid/os/Handler;Z)V", "handler", "Lo/dd8;", "b", "(Landroid/os/Handler;)V", "Landroid/view/TextureView$SurfaceTextureListener;", "getSurfaceTextureListener", "()Landroid/view/TextureView$SurfaceTextureListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSurfaceTextureListener", "(Landroid/view/TextureView$SurfaceTextureListener;)V", "", "visibility", "onWindowVisibilityChanged", "(I)V", "a", "Landroid/os/Handler;", "Z", com.snaptube.player_guide.c.a, "Landroid/view/TextureView$SurfaceTextureListener;", "mListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class ProxyTextureView extends TextureView {
        public Handler a;
        public final boolean b;
        public TextureView.SurfaceTextureListener c;

        /* loaded from: classes3.dex */
        public static final class a implements TextureView.SurfaceTextureListener {
            public final /* synthetic */ TextureView.SurfaceTextureListener b;

            public a(TextureView.SurfaceTextureListener surfaceTextureListener) {
                this.b = surfaceTextureListener;
            }

            public static final void e(TextureView.SurfaceTextureListener surfaceTextureListener, SurfaceTexture surfaceTexture, int i, int i2) {
                cr3.f(surfaceTexture, "$surface");
                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
            }

            public static final void f(TextureView.SurfaceTextureListener surfaceTextureListener, SurfaceTexture surfaceTexture) {
                cr3.f(surfaceTexture, "$surface");
                surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
            }

            public static final void g(TextureView.SurfaceTextureListener surfaceTextureListener, SurfaceTexture surfaceTexture, int i, int i2) {
                cr3.f(surfaceTexture, "$surface");
                surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            }

            public static final void h(TextureView.SurfaceTextureListener surfaceTextureListener, SurfaceTexture surfaceTexture) {
                cr3.f(surfaceTexture, "$surface");
                surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, final int i, final int i2) {
                cr3.f(surfaceTexture, "surface");
                Handler handler = ProxyTextureView.this.a;
                final TextureView.SurfaceTextureListener surfaceTextureListener = this.b;
                handler.post(new Runnable() { // from class: o.c86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.ProxyTextureView.a.e(surfaceTextureListener, surfaceTexture, i, i2);
                    }
                });
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
                cr3.f(surfaceTexture, "surface");
                Handler handler = ProxyTextureView.this.a;
                final TextureView.SurfaceTextureListener surfaceTextureListener = this.b;
                handler.post(new Runnable() { // from class: o.a86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.ProxyTextureView.a.f(surfaceTextureListener, surfaceTexture);
                    }
                });
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, final int i, final int i2) {
                cr3.f(surfaceTexture, "surface");
                Handler handler = ProxyTextureView.this.a;
                final TextureView.SurfaceTextureListener surfaceTextureListener = this.b;
                handler.post(new Runnable() { // from class: o.b86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.ProxyTextureView.a.g(surfaceTextureListener, surfaceTexture, i, i2);
                    }
                });
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(final SurfaceTexture surfaceTexture) {
                cr3.f(surfaceTexture, "surface");
                Handler handler = ProxyTextureView.this.a;
                final TextureView.SurfaceTextureListener surfaceTextureListener = this.b;
                handler.post(new Runnable() { // from class: o.z76
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.ProxyTextureView.a.h(surfaceTextureListener, surfaceTexture);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProxyTextureView(Context context, Handler handler, boolean z) {
            super(context);
            cr3.f(context, "context");
            cr3.f(handler, "mHandler");
            this.a = handler;
            this.b = z;
        }

        public final void b(Handler handler) {
            cr3.f(handler, "handler");
            this.a = handler;
        }

        @Override // android.view.TextureView
        public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
            return this.c;
        }

        @Override // android.view.View
        public void onWindowVisibilityChanged(int i) {
            super.onWindowVisibilityChanged(i);
            if (i != 0 && !this.b) {
                Handler handler = this.a;
                handler.sendMessage(Message.obtain(handler, 1));
            }
        }

        @Override // android.view.TextureView
        public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
            this.c = surfaceTextureListener;
            if (surfaceTextureListener == null) {
                super.setSurfaceTextureListener(null);
            } else {
                super.setSurfaceTextureListener(new a(surfaceTextureListener));
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            ProxyExoPlayerImpl.this.W0(message);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public final class c implements Player.c, fo8, cw, og0, sn8, zz7, ms4 {
        public c() {
        }

        public static final void J(ProxyExoPlayerImpl proxyExoPlayerImpl, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.m.iterator();
            while (it2.hasNext()) {
                ((cw) it2.next()).onAudioSessionId(i);
            }
        }

        public static final void K(og0 og0Var, long j, float[] fArr) {
            cr3.f(og0Var, "$it");
            cr3.f(fArr, "$rotation");
            og0Var.d(j, fArr);
        }

        public static final void L(og0 og0Var) {
            cr3.f(og0Var, "$it");
            og0Var.h();
        }

        public static final void M(ProxyExoPlayerImpl proxyExoPlayerImpl, List list) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(list, "$cues");
            Iterator it2 = proxyExoPlayerImpl.n.iterator();
            while (it2.hasNext()) {
                ((zz7) it2.next()).onCues(list);
            }
        }

        public static final void N(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).y(z);
            }
        }

        public static final void O(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onLoadingChanged(z);
            }
        }

        public static final void P(ProxyExoPlayerImpl proxyExoPlayerImpl, com.google.android.exoplayer2.metadata.Metadata metadata) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(metadata, "$metadata");
            Iterator it2 = proxyExoPlayerImpl.f389o.iterator();
            while (it2.hasNext()) {
                ((ms4) it2.next()).c(metadata);
            }
        }

        public static final void Q(ProxyExoPlayerImpl proxyExoPlayerImpl, it5 it5Var) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(it5Var, "$playbackParameters");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).a(it5Var);
            }
        }

        public static final void R(ProxyExoPlayerImpl proxyExoPlayerImpl, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).f(i);
            }
        }

        public static final void S(ProxyExoPlayerImpl proxyExoPlayerImpl, ExoPlaybackException exoPlaybackException) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(exoPlaybackException, "$error");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).e(exoPlaybackException);
            }
        }

        public static final void T(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onPlayerStateChanged(z, i);
            }
        }

        public static final void U(ProxyExoPlayerImpl proxyExoPlayerImpl, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onPositionDiscontinuity(i);
            }
        }

        public static final void V(ProxyExoPlayerImpl proxyExoPlayerImpl) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.l.iterator();
            while (it2.hasNext()) {
                ((fo8) it2.next()).onRenderedFirstFrame();
            }
        }

        public static final void W(ProxyExoPlayerImpl proxyExoPlayerImpl, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onRepeatModeChanged(i);
            }
        }

        public static final void X(ProxyExoPlayerImpl proxyExoPlayerImpl) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onSeekProcessed();
            }
        }

        public static final void Y(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).onShuffleModeEnabledChanged(z);
            }
        }

        public static final void Z(ProxyExoPlayerImpl proxyExoPlayerImpl, int i, int i2) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.l.iterator();
            while (it2.hasNext()) {
                ((fo8) it2.next()).n(i, i2);
            }
        }

        public static final void a0(ProxyExoPlayerImpl proxyExoPlayerImpl, k kVar, int i) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(kVar, "$timeline");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).g(kVar, i);
            }
        }

        public static final void b0(ProxyExoPlayerImpl proxyExoPlayerImpl, TrackGroupArray trackGroupArray, a78 a78Var) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            cr3.f(trackGroupArray, "$trackGroups");
            cr3.f(a78Var, "$trackSelections");
            Iterator it2 = proxyExoPlayerImpl.k.iterator();
            while (it2.hasNext()) {
                ((Player.c) it2.next()).s(trackGroupArray, a78Var);
            }
        }

        public static final void c0(sn8 sn8Var, long j, long j2, Format format, MediaFormat mediaFormat) {
            cr3.f(sn8Var, "$it");
            cr3.f(format, "$format");
            sn8Var.b(j, j2, format, mediaFormat);
        }

        public static final void d0(ProxyExoPlayerImpl proxyExoPlayerImpl, int i, int i2, int i3, float f) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.l.iterator();
            while (it2.hasNext()) {
                ((fo8) it2.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        public static final void e0(ProxyExoPlayerImpl proxyExoPlayerImpl, float f) {
            cr3.f(proxyExoPlayerImpl, "this$0");
            Iterator it2 = proxyExoPlayerImpl.m.iterator();
            while (it2.hasNext()) {
                ((cw) it2.next()).p(f);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void a(final it5 it5Var) {
            cr3.f(it5Var, "playbackParameters");
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.j86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.Q(ProxyExoPlayerImpl.this, it5Var);
                }
            });
        }

        @Override // o.sn8
        public void b(final long j, final long j2, final Format format, final MediaFormat mediaFormat) {
            cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
            final sn8 sn8Var = ProxyExoPlayerImpl.this.q;
            if (sn8Var != null) {
                ProxyExoPlayerImpl.this.d.post(new Runnable() { // from class: o.g86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.c.c0(sn8.this, j, j2, format, mediaFormat);
                    }
                });
            }
        }

        @Override // o.ms4
        public void c(final com.google.android.exoplayer2.metadata.Metadata metadata) {
            cr3.f(metadata, TtmlNode.TAG_METADATA);
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.y86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.P(ProxyExoPlayerImpl.this, metadata);
                }
            });
        }

        @Override // o.og0
        public void d(final long j, final float[] fArr) {
            cr3.f(fArr, "rotation");
            final og0 og0Var = ProxyExoPlayerImpl.this.p;
            if (og0Var != null) {
                ProxyExoPlayerImpl.this.d.post(new Runnable() { // from class: o.h86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.c.K(og0.this, j, fArr);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void e(final ExoPlaybackException exoPlaybackException) {
            cr3.f(exoPlaybackException, "error");
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.o86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.S(ProxyExoPlayerImpl.this, exoPlaybackException);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void f(final int i) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.l86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.R(ProxyExoPlayerImpl.this, i);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void g(final k kVar, final int i) {
            cr3.f(kVar, "timeline");
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.t86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.a0(ProxyExoPlayerImpl.this, kVar, i);
                }
            });
        }

        @Override // o.og0
        public void h() {
            final og0 og0Var = ProxyExoPlayerImpl.this.p;
            if (og0Var != null) {
                ProxyExoPlayerImpl.this.d.post(new Runnable() { // from class: o.v86
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProxyExoPlayerImpl.c.L(og0.this);
                    }
                });
            }
        }

        @Override // o.fo8
        public void n(final int i, final int i2) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.s86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.Z(ProxyExoPlayerImpl.this, i, i2);
                }
            });
        }

        @Override // o.cw
        public void onAudioSessionId(final int i) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.n86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.J(ProxyExoPlayerImpl.this, i);
                }
            });
        }

        @Override // o.zz7
        public void onCues(final List list) {
            cr3.f(list, "cues");
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.w86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.M(ProxyExoPlayerImpl.this, list);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(final boolean z) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.d86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.O(ProxyExoPlayerImpl.this, z);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(final boolean z, final int i) {
            dd8 dd8Var;
            if (i == 3 && ProxyExoPlayerImpl.this.i == -1) {
                ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
                proxyExoPlayerImpl.i = proxyExoPlayerImpl.c.getDuration();
            }
            Integer num = ProxyExoPlayerImpl.this.w;
            if (num != null && num.intValue() == i && i == 4) {
                Exception exc = ProxyExoPlayerImpl.this.x;
                if (exc != null) {
                    ProductionEnv.logException("HistoryException", new CompositeException(exc, new IllegalStateException("second. playWhenReady: " + z + ", playbackState: " + i)));
                    dd8Var = dd8.a;
                } else {
                    dd8Var = null;
                }
                if (dd8Var == null) {
                    ProductionEnv.logException("HistoryException", new IllegalStateException("second. playWhenReady: " + z + ", playbackState: " + i));
                }
            }
            if (i == 4) {
                ProxyExoPlayerImpl proxyExoPlayerImpl2 = ProxyExoPlayerImpl.this;
                proxyExoPlayerImpl2.x = new IllegalStateException("first. playWhenReady: " + z + ", playbackState: " + i);
            }
            ProxyExoPlayerImpl.this.w = Integer.valueOf(i);
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl3 = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.e86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.T(ProxyExoPlayerImpl.this, z, i);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(final int i) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.i86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.U(ProxyExoPlayerImpl.this, i);
                }
            });
        }

        @Override // o.fo8
        public void onRenderedFirstFrame() {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.p86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.V(ProxyExoPlayerImpl.this);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onRepeatModeChanged(final int i) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.x86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.W(ProxyExoPlayerImpl.this, i);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onSeekProcessed() {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.m86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.X(ProxyExoPlayerImpl.this);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onShuffleModeEnabledChanged(final boolean z) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.u86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.Y(ProxyExoPlayerImpl.this, z);
                }
            });
        }

        @Override // o.fo8
        public void onVideoSizeChanged(final int i, final int i2, final int i3, final float f) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.q86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.d0(ProxyExoPlayerImpl.this, i, i2, i3, f);
                }
            });
        }

        @Override // o.cw
        public void p(final float f) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.k86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.e0(ProxyExoPlayerImpl.this, f);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void s(final TrackGroupArray trackGroupArray, final a78 a78Var) {
            cr3.f(trackGroupArray, "trackGroups");
            cr3.f(a78Var, "trackSelections");
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.f86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.b0(ProxyExoPlayerImpl.this, trackGroupArray, a78Var);
                }
            });
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void v(k kVar, Object obj, int i) {
            tt5.l(this, kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void y(final boolean z) {
            Handler handler = ProxyExoPlayerImpl.this.d;
            final ProxyExoPlayerImpl proxyExoPlayerImpl = ProxyExoPlayerImpl.this;
            handler.post(new Runnable() { // from class: o.r86
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyExoPlayerImpl.c.N(ProxyExoPlayerImpl.this, z);
                }
            });
        }
    }

    public ProxyExoPlayerImpl(Context context, jh6 jh6Var, DefaultTrackSelector defaultTrackSelector, boolean z) {
        cr3.f(context, "context");
        cr3.f(jh6Var, "renderersFactory");
        cr3.f(defaultTrackSelector, "trackSelector");
        this.a = z;
        this.i = -1L;
        this.k = new CopyOnWriteArraySet();
        this.l = new CopyOnWriteArraySet();
        this.m = new CopyOnWriteArraySet();
        this.n = new CopyOnWriteArraySet();
        this.f389o = new CopyOnWriteArraySet();
        this.r = -1L;
        this.s = kotlin.b.b(new tu2() { // from class: com.snaptube.playerv2.player.ProxyExoPlayerImpl$playerLooper$2
            @Override // o.tu2
            public final Looper invoke() {
                return d82.a.e().getLooper();
            }
        });
        this.b = new a(V0());
        this.d = new Handler(Looper.getMainLooper());
        j c2 = g72.c(context, jh6Var, defaultTrackSelector, uu5.e(), null, V0());
        cr3.e(c2, "newSimpleInstance(\n     …ll,\n        playerLooper)");
        this.c = c2;
        c cVar = new c();
        this.j = cVar;
        c2.J(cVar);
        c2.a(cVar);
        c2.A0(cVar);
        if (ProductionEnv.isLoggable()) {
            ga4.h(0);
        } else {
            ga4.h(Integer.MAX_VALUE);
        }
        this.t = new Runnable() { // from class: o.n76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.U0(ProxyExoPlayerImpl.this);
            }
        };
    }

    public static final void N0(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.A(proxyExoPlayerImpl.j);
    }

    public static final void P0(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.K(proxyExoPlayerImpl.j);
    }

    public static final void Q0(ProxyExoPlayerImpl proxyExoPlayerImpl, Surface surface) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.clearVideoSurface(surface);
    }

    public static final void R0(ProxyExoPlayerImpl proxyExoPlayerImpl, SurfaceView surfaceView) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.clearVideoSurfaceView(surfaceView);
    }

    public static final void S0(ProxyExoPlayerImpl proxyExoPlayerImpl, TextureView textureView) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.clearVideoTextureView(textureView);
    }

    public static final void U0(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.r = proxyExoPlayerImpl.c.getCurrentPosition();
        proxyExoPlayerImpl.o1();
    }

    public static final void Z0(ProxyExoPlayerImpl proxyExoPlayerImpl, g gVar, boolean z, boolean z2) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        cr3.f(gVar, "$p0");
        proxyExoPlayerImpl.r = -1L;
        proxyExoPlayerImpl.c.I0(gVar, z, z2);
    }

    public static final void a1(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setVideoTextureView(null);
        proxyExoPlayerImpl.c.release();
    }

    public static final void b1(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.N(proxyExoPlayerImpl.j);
    }

    public static final void c1(ProxyExoPlayerImpl proxyExoPlayerImpl, long j) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.seekTo(j);
    }

    public static final void d1(ProxyExoPlayerImpl proxyExoPlayerImpl, int i, long j) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.seekTo(i, j);
    }

    public static final void e1(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.M(proxyExoPlayerImpl.j);
    }

    public static final void f1(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setPlayWhenReady(z);
    }

    public static final void g1(ProxyExoPlayerImpl proxyExoPlayerImpl, int i) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setRepeatMode(i);
    }

    public static final void h1(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setShuffleModeEnabled(z);
    }

    public static final void i1(ProxyExoPlayerImpl proxyExoPlayerImpl, pm8 pm8Var) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.Z(pm8Var);
    }

    public static final void j1(ProxyExoPlayerImpl proxyExoPlayerImpl) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.u(proxyExoPlayerImpl.j);
    }

    public static final void k1(ProxyExoPlayerImpl proxyExoPlayerImpl, Surface surface) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setVideoSurface(surface);
    }

    public static final void l1(ProxyExoPlayerImpl proxyExoPlayerImpl, SurfaceView surfaceView) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setVideoSurfaceView(surfaceView);
    }

    public static final void m1(ProxyExoPlayerImpl proxyExoPlayerImpl, TextureView textureView) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setVideoTextureView(textureView);
    }

    public static final void n1(ProxyExoPlayerImpl proxyExoPlayerImpl, float f) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.setVolume(f);
    }

    public static final void p1(ProxyExoPlayerImpl proxyExoPlayerImpl, boolean z) {
        cr3.f(proxyExoPlayerImpl, "this$0");
        proxyExoPlayerImpl.c.stop(z);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void A(zz7 zz7Var) {
        cr3.f(zz7Var, "output");
        this.n.add(zz7Var);
        this.b.post(new Runnable() { // from class: o.v76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.N0(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public Looper E() {
        Looper looper = this.d.getLooper();
        cr3.e(looper, "mEventHandler.looper");
        return looper;
    }

    @Override // com.google.android.exoplayer2.Player
    public void J(Player.c cVar) {
        cr3.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.k.add(cVar);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void K(og0 og0Var) {
        cr3.f(og0Var, "p0");
        this.p = null;
        this.b.post(new Runnable() { // from class: o.w76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.P0(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void M(og0 og0Var) {
        cr3.f(og0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.p = og0Var;
        this.b.post(new Runnable() { // from class: o.m76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.e1(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void N(zz7 zz7Var) {
        cr3.f(zz7Var, "output");
        this.n.remove(zz7Var);
        this.b.post(new Runnable() { // from class: o.j76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.b1(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.a O() {
        return this;
    }

    public final void O0(TextureView textureView) {
        cr3.f(textureView, "textureView");
        if (!(textureView instanceof ProxyTextureView)) {
            return;
        }
        ((ProxyTextureView) textureView).b(this.b);
    }

    public final TextureView T0(Context context) {
        cr3.f(context, "context");
        return new ProxyTextureView(context, this.b, this.a);
    }

    public final Looper V0() {
        Object value = this.s.getValue();
        cr3.e(value, "<get-playerLooper>(...)");
        return (Looper) value;
    }

    public final void W0(Message message) {
        if (message.what == 1 && !getPlayWhenReady()) {
            if (getPlaybackState() == 2 || getPlaybackState() == 3) {
                seekTo(this.r + 1);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public long X() {
        return this.c.X();
    }

    public void X0(g gVar) {
        cr3.f(gVar, "p0");
        Y0(gVar, true, true);
    }

    public void Y0(final g gVar, final boolean z, final boolean z2) {
        cr3.f(gVar, "p0");
        b52 b52Var = this.u;
        if (b52Var != null) {
            this.c.J0(b52Var);
        }
        b52 b52Var2 = new b52(null, "EventLogger");
        this.c.z0(b52Var2);
        this.u = b52Var2;
        this.i = -1L;
        this.b.post(new Runnable() { // from class: o.q76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.Z0(ProxyExoPlayerImpl.this, gVar, z, z2);
            }
        });
        o1();
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void Z(final pm8 pm8Var) {
        this.b.post(new Runnable() { // from class: o.g76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.i1(ProxyExoPlayerImpl.this, pm8Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void a(fo8 fo8Var) {
        cr3.f(fo8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.l.add(fo8Var);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void a0(sn8 sn8Var) {
        cr3.f(sn8Var, "p0");
        this.q = null;
        this.c.a0(this.j);
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean b() {
        return this.c.b();
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoSurface(final Surface surface) {
        this.b.post(new Runnable() { // from class: o.p76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.Q0(ProxyExoPlayerImpl.this, surface);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoSurfaceView(final SurfaceView surfaceView) {
        this.b.post(new Runnable() { // from class: o.r76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.R0(ProxyExoPlayerImpl.this, surfaceView);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoTextureView(final TextureView textureView) {
        this.b.post(new Runnable() { // from class: o.t76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.S0(ProxyExoPlayerImpl.this, textureView);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void d(fo8 fo8Var) {
        cr3.f(fo8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.l.remove(fo8Var);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        return this.c.getBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        return this.c.getContentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        return this.c.getCurrentAdGroupIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        return this.c.getCurrentAdIndexInAdGroup();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        return this.c.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.r;
    }

    @Override // com.google.android.exoplayer2.Player
    public k getCurrentTimeline() {
        k currentTimeline = this.c.getCurrentTimeline();
        cr3.e(currentTimeline, "mSimpleExoPlayer.currentTimeline");
        return currentTimeline;
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        TrackGroupArray currentTrackGroups = this.c.getCurrentTrackGroups();
        cr3.e(currentTrackGroups, "mSimpleExoPlayer.currentTrackGroups");
        return currentTrackGroups;
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        a78 currentTrackSelections = this.c.getCurrentTrackSelections();
        cr3.e(currentTrackSelections, "mSimpleExoPlayer.currentTrackSelections");
        return currentTrackSelections;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        return this.c.getCurrentWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        return this.i;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getNextWindowIndex() {
        return this.c.getNextWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.Player
    public ExoPlaybackException getPlaybackError() {
        return this.c.getPlaybackError();
    }

    @Override // com.google.android.exoplayer2.Player
    public it5 getPlaybackParameters() {
        it5 it5Var = this.h;
        if (it5Var == null) {
            it5 it5Var2 = it5.e;
            cr3.e(it5Var2, "DEFAULT");
            return it5Var2;
        }
        return it5Var;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.c.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPreviousWindowIndex() {
        return this.c.getPreviousWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        return this.c.getRendererCount();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i) {
        return this.c.getRendererType(i);
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.d getTextComponent() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.e getVideoComponent() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player.a
    public float getVolume() {
        return this.v;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean hasPrevious() {
        return this.c.hasPrevious();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentWindowSeekable() {
        return this.c.isCurrentWindowSeekable();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        return this.c.isPlayingAd();
    }

    @Override // com.google.android.exoplayer2.Player
    public long l() {
        return this.c.l();
    }

    public final void o1() {
        this.b.postDelayed(this.t, 30L);
    }

    public final void q1() {
        this.b.removeCallbacks(this.t);
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        this.b.post(new Runnable() { // from class: o.h76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.a1(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        cr3.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.k.remove(cVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(final long j) {
        this.b.post(new Runnable() { // from class: o.f76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.c1(ProxyExoPlayerImpl.this, j);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(final boolean z) {
        this.e = z;
        this.b.post(new Runnable() { // from class: o.u76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.f1(ProxyExoPlayerImpl.this, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(final int i) {
        this.f = i;
        this.b.post(new Runnable() { // from class: o.y76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.g1(ProxyExoPlayerImpl.this, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(final boolean z) {
        this.g = z;
        this.b.post(new Runnable() { // from class: o.d76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.h1(ProxyExoPlayerImpl.this, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoSurface(final Surface surface) {
        this.b.post(new Runnable() { // from class: o.i76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.k1(ProxyExoPlayerImpl.this, surface);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoSurfaceView(final SurfaceView surfaceView) {
        this.b.post(new Runnable() { // from class: o.x76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.l1(ProxyExoPlayerImpl.this, surfaceView);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoTextureView(final TextureView textureView) {
        this.b.post(new Runnable() { // from class: o.l76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.m1(ProxyExoPlayerImpl.this, textureView);
            }
        });
    }

    public void setVolume(final float f) {
        this.v = f;
        this.b.post(new Runnable() { // from class: o.o76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.n1(ProxyExoPlayerImpl.this, f);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(final boolean z) {
        this.d.removeCallbacksAndMessages(null);
        this.b.post(new Runnable() { // from class: o.k76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.p1(ProxyExoPlayerImpl.this, z);
            }
        });
        q1();
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void u(sn8 sn8Var) {
        cr3.f(sn8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.q = sn8Var;
        this.b.post(new Runnable() { // from class: o.s76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.j1(ProxyExoPlayerImpl.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(final int i, final long j) {
        this.b.post(new Runnable() { // from class: o.e76
            @Override // java.lang.Runnable
            public final void run() {
                ProxyExoPlayerImpl.d1(ProxyExoPlayerImpl.this, i, j);
            }
        });
    }
}
