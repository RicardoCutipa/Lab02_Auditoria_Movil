package com.snaptube.premium.minibar;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.minibar.MinibarViewController;
import o.cr3;
import o.pu2;
import o.q18;
import o.qt4;
import o.rb7;
import o.sh5;
import o.un5;
import o.vu2;
import o.vv7;
import o.yh;
import o.yl4;
import o.zr5;
/* loaded from: classes4.dex */
public final class MinibarViewController implements zr5 {
    public FloatBarView a;
    public final MiniBarControlView b;
    public final boolean c;
    public un5 d;

    /* loaded from: classes4.dex */
    public static final class a extends un5 {
        public a() {
        }

        @Override // o.un5
        public void a(int i) {
            super.a(i);
            MiniBarControlView miniBarControlView = MinibarViewController.this.b;
            if (miniBarControlView != null) {
                miniBarControlView.n(i);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends rb7 {
        public b() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(sh5 sh5Var) {
            cr3.f(sh5Var, "info");
            MiniBarControlView miniBarControlView = MinibarViewController.this.b;
            if (miniBarControlView != null) {
                miniBarControlView.setTile(sh5Var.n());
            }
            FloatBarView floatBarView = MinibarViewController.this.a;
            if (floatBarView != null) {
                floatBarView.setCover(sh5Var.f());
            }
        }
    }

    public MinibarViewController(FloatBarView floatBarView, MiniBarControlView miniBarControlView, boolean z) {
        this.a = floatBarView;
        this.b = miniBarControlView;
        this.c = z;
        c.a.t(this);
        i();
        this.d = new a();
    }

    public static final Boolean j(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    @Override // o.zr5
    public void a() {
        MiniBarControlView miniBarControlView = this.b;
        if (miniBarControlView != null) {
            miniBarControlView.setIndeterminateMode(true);
        }
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            floatBarView.setIndeterminateMode(true);
        }
    }

    @Override // o.zr5
    public void b(boolean z) {
        if (!this.c) {
            l();
        } else {
            com.snaptube.premium.minibar.a.b.i();
        }
    }

    @Override // o.zr5
    public void c(float f) {
        MiniBarControlView miniBarControlView = this.b;
        if (miniBarControlView != null) {
            miniBarControlView.m();
        }
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            floatBarView.h();
        }
        MiniBarControlView miniBarControlView2 = this.b;
        if (miniBarControlView2 != null) {
            miniBarControlView2.setProgress(f);
        }
        FloatBarView floatBarView2 = this.a;
        if (floatBarView2 != null) {
            floatBarView2.setProgress(f);
        }
    }

    @Override // o.zr5
    public void d(sh5 sh5Var) {
        cr3.f(sh5Var, "nextMedia");
        MiniBarControlView miniBarControlView = this.b;
        if (miniBarControlView != null) {
            miniBarControlView.setTile(sh5Var.n());
        }
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            floatBarView.setCover(sh5Var.f());
        }
    }

    public final void h() {
        this.d.b();
    }

    public final void i() {
        String E0 = Config.E0();
        cr3.e(E0, "getLastOnlineAudioMediaId()");
        rx.c E = OnlineMediaQueueManager.a.E(E0);
        final MinibarViewController$initLastMusicData$1 minibarViewController$initLastMusicData$1 = new vu2() { // from class: com.snaptube.premium.minibar.MinibarViewController$initLastMusicData$1
            @Override // o.vu2
            public final Boolean invoke(sh5 sh5Var) {
                return Boolean.valueOf(sh5Var != null);
            }
        };
        E.C(new pu2() { // from class: o.rt4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean j;
                j = MinibarViewController.j(vu2.this, obj);
                return j;
            }
        }).x0(q18.b).W(yh.c()).v0(new b());
    }

    public final void k() {
        ShapeableImageView shapeableImageView;
        c.a.B(this);
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            shapeableImageView = floatBarView.getIvCover();
        } else {
            shapeableImageView = null;
        }
        qt4.h(shapeableImageView);
        this.a = null;
    }

    public final void l() {
        Context context;
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            context = floatBarView.getContext();
        } else {
            context = null;
        }
        Activity i = vv7.i(context);
        if (i != null) {
            com.snaptube.premium.minibar.b.j.a(i).i();
        }
    }

    @Override // o.zr5
    public void onConnected() {
        i();
    }

    @Override // o.zr5
    public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
        Uri iconUri;
        FloatBarView floatBarView;
        MiniBarControlView miniBarControlView;
        cr3.f(mediaMetadataCompat, TtmlNode.TAG_METADATA);
        MiniBarControlView miniBarControlView2 = this.b;
        if (miniBarControlView2 != null) {
            miniBarControlView2.setProgress(0.0f);
        }
        FloatBarView floatBarView2 = this.a;
        if (floatBarView2 != null) {
            floatBarView2.setProgress(0.0f);
        }
        FloatBarView floatBarView3 = this.a;
        if (floatBarView3 != null) {
            floatBarView3.setIndeterminateMode(true);
        }
        MiniBarControlView miniBarControlView3 = this.b;
        if (miniBarControlView3 != null) {
            miniBarControlView3.setIndeterminateMode(true);
        }
        String s = yl4.s(mediaMetadataCompat);
        if (s != null && (miniBarControlView = this.b) != null) {
            miniBarControlView.setTile(s);
        }
        MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
        if (t != null && (iconUri = t.getIconUri()) != null && (floatBarView = this.a) != null) {
            floatBarView.setCover(iconUri.toString());
        }
    }

    @Override // o.zr5
    public void onPause() {
        MiniBarControlView miniBarControlView = this.b;
        if (miniBarControlView != null) {
            miniBarControlView.l();
        }
        FloatBarView floatBarView = this.a;
        if (floatBarView != null) {
            floatBarView.g();
        }
    }
}
