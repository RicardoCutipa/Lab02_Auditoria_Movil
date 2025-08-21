package com.snaptube.mixed_list.player.overlay;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.mixed_list.player.overlay.VideoPlaybackNextTimerView;
import com.snaptube.mixed_list.player.overlay.a;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.jk1;
import o.pu2;
import o.pu6;
import o.qd5;
import o.qr7;
import o.vu2;
import o.yh;
import rx.c;
/* loaded from: classes3.dex */
public final class VideoPlaybackNextTimerView extends com.snaptube.mixed_list.player.overlay.a {
    public final ViewStub h;
    public int i;
    public ImageView j;
    public qr7 k;
    public String l;
    public String m;

    /* loaded from: classes3.dex */
    public static final class a implements qd5 {
        public a() {
        }

        @Override // o.qd5
        /* renamed from: a */
        public void onNext(Long l) {
            String str;
            Context context;
            Button a = VideoPlaybackNextTimerView.this.a();
            Long l2 = null;
            if (a != null && (context = a.getContext()) != null) {
                str = context.getString(R$string.play_now);
            } else {
                str = null;
            }
            cr3.d(str, "null cannot be cast to non-null type kotlin.String");
            if (l != null) {
                l2 = Long.valueOf(l.longValue() - 1);
            }
            String str2 = l2 + "s";
            Button a2 = VideoPlaybackNextTimerView.this.a();
            if (a2 != null) {
                a2.setText(str + "(" + str2 + ")");
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            VideoPlaybackNextTimerView.this.D();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlaybackNextTimerView(ViewStub viewStub) {
        super(viewStub);
        cr3.f(viewStub, "playEndStub");
        this.h = viewStub;
    }

    public static final void A(VideoPlaybackNextTimerView videoPlaybackNextTimerView, View view) {
        cr3.f(videoPlaybackNextTimerView, "this$0");
        VideoTracker.j();
        videoPlaybackNextTimerView.C();
    }

    public static final Long J(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Long) vu2Var.invoke(obj);
    }

    public static final void x(VideoPlaybackNextTimerView videoPlaybackNextTimerView, View view) {
        cr3.f(videoPlaybackNextTimerView, "this$0");
        a.InterfaceC0380a d = videoPlaybackNextTimerView.d();
        if (d != null) {
            d.c();
        }
    }

    public static final void y(VideoPlaybackNextTimerView videoPlaybackNextTimerView, View view) {
        cr3.f(videoPlaybackNextTimerView, "this$0");
        VideoTracker.m();
        videoPlaybackNextTimerView.E();
    }

    public static final void z(VideoPlaybackNextTimerView videoPlaybackNextTimerView, View view) {
        cr3.f(videoPlaybackNextTimerView, "this$0");
        VideoTracker.k();
        videoPlaybackNextTimerView.D();
    }

    public void B() {
        u();
        w();
        String str = this.l;
        if (str != null) {
            H(this.j, str);
        }
    }

    public void C() {
        ViewGroup e = e();
        if (e != null) {
            e.setVisibility(8);
        }
        a.InterfaceC0380a d = d();
        if (d != null) {
            d.onCanceled();
        }
        L();
    }

    public final void D() {
        a.InterfaceC0380a d = d();
        if (d != null) {
            d.a();
        }
        G();
    }

    public final void E() {
        a.InterfaceC0380a d = d();
        if (d != null) {
            d.b();
        }
        G();
    }

    public final void F(boolean z) {
        ViewGroup e = e();
        if (e != null && e.getVisibility() == 0 && e() != null) {
            ViewGroup e2 = e();
            cr3.c(e2);
            e2.removeAllViews();
            ViewGroup e3 = e();
            cr3.c(e3);
            LayoutInflater from = LayoutInflater.from(e3.getContext());
            if (from != null) {
                from.inflate(R$layout.video_player_end_timer, e());
            }
            w();
            String str = this.l;
            if (str != null) {
                H(this.j, str);
            }
        }
    }

    public void G() {
        l(null);
        ViewGroup e = e();
        if (e != null) {
            e.setVisibility(8);
        }
    }

    public final void H(ImageView imageView, String str) {
        Context context;
        if (imageView != null && !TextUtils.isEmpty(str)) {
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            imageView.setScaleType(scaleType);
            ImageLoaderWrapper c = ImageLoaderWrapper.c();
            ImageView c2 = c();
            Context context2 = null;
            if (c2 != null) {
                context = c2.getContext();
            } else {
                context = null;
            }
            ImageLoaderWrapper.a m = c.b(context).o(str).m(scaleType);
            ImageView c3 = c();
            if (c3 != null) {
                context2 = c3.getContext();
            }
            m.k(jk1.b(context2, 4)).g(imageView);
        }
    }

    public final void I() {
        c A0 = c.M(0L, 1L, TimeUnit.SECONDS).A0(4);
        final VideoPlaybackNextTimerView$startCountDown$1 videoPlaybackNextTimerView$startCountDown$1 = new vu2() { // from class: com.snaptube.mixed_list.player.overlay.VideoPlaybackNextTimerView$startCountDown$1
            @Override // o.vu2
            public final Long invoke(Long l) {
                cr3.e(l, "it");
                return Long.valueOf(4 - l.longValue());
            }
        };
        this.k = A0.S(new pu2() { // from class: o.aq8
            @Override // o.pu2
            public final Object call(Object obj) {
                Long J;
                J = VideoPlaybackNextTimerView.J(vu2.this, obj);
                return J;
            }
        }).x0(pu6.d()).W(yh.c()).u0(new a());
    }

    public void K(String str, String str2, a.InterfaceC0380a interfaceC0380a) {
        if (str2 == null) {
            return;
        }
        this.l = str;
        this.m = str2;
        B();
        ViewGroup e = e();
        if (e != null) {
            e.setVisibility(0);
        }
        ImageView c = c();
        if (c != null) {
            c.setVisibility(0);
        }
        l(interfaceC0380a);
        if (this.i == 1) {
            TextView g = g();
            if (g != null) {
                g.setVisibility(8);
            }
            ImageView c2 = c();
            if (c2 != null) {
                c2.setVisibility(8);
            }
            Button b = b();
            if (b != null) {
                b.setVisibility(8);
            }
            TextView f = f();
            if (f != null) {
                f.setVisibility(8);
            }
        }
        I();
        VideoTracker.l();
    }

    public final void L() {
        qr7 qr7Var;
        qr7 qr7Var2 = this.k;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed() && (qr7Var = this.k) != null) {
            qr7Var.unsubscribe();
        }
        this.k = null;
    }

    public final void u() {
        View view;
        if (e() == null) {
            ViewStub viewStub = this.h;
            if (viewStub != null) {
                view = viewStub.inflate();
            } else {
                view = null;
            }
            m((ViewGroup) view);
            return;
        }
        ViewGroup e = e();
        cr3.c(e);
        e.removeAllViews();
        ViewGroup e2 = e();
        cr3.c(e2);
        LayoutInflater.from(e2.getContext()).inflate(R$layout.video_player_end_timer, e());
    }

    public void v() {
        ViewGroup e = e();
        if (e != null) {
            e.setVisibility(8);
        }
        L();
    }

    public final void w() {
        ViewGroup e = e();
        if (e != null) {
            e.setOnClickListener(new View.OnClickListener() { // from class: o.wp8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlaybackNextTimerView.x(VideoPlaybackNextTimerView.this, view);
                }
            });
            this.j = (ImageView) e.findViewById(R$id.iv_next_cover);
            n((TextView) e.findViewById(R$id.tv_video_title));
            TextView f = f();
            if (f != null) {
                f.setText(this.m);
            }
            o((TextView) e.findViewById(R$id.tv_title));
            j((Button) e.findViewById(R$id.btn_replay));
            Button b = b();
            if (b != null) {
                b.setOnClickListener(new View.OnClickListener() { // from class: o.xp8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlaybackNextTimerView.y(VideoPlaybackNextTimerView.this, view);
                    }
                });
            }
            i((Button) e.findViewById(R$id.btn_play_now));
            Button a2 = a();
            if (a2 != null) {
                a2.setOnClickListener(new View.OnClickListener() { // from class: o.yp8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlaybackNextTimerView.z(VideoPlaybackNextTimerView.this, view);
                    }
                });
            }
            k((ImageView) e.findViewById(R$id.iv_cancel));
            ImageView c = c();
            if (c != null) {
                c.setOnClickListener(new View.OnClickListener() { // from class: o.zp8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlaybackNextTimerView.A(VideoPlaybackNextTimerView.this, view);
                    }
                });
            }
        }
    }
}
