package com.snaptube.premium.views.viewanimator;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Callable;
import o.cr3;
import o.dd8;
import o.g6;
import o.pu6;
import o.qr7;
import o.tu2;
import o.uo2;
import o.vu2;
import o.w3;
import o.yh;
import o.zr7;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class VideoFrameFlyInAnimator {
    public final Activity a;
    public final Fragment b;
    public qr7 c;
    public qr7 d;

    /* loaded from: classes4.dex */
    public interface a {
        Bitmap get();
    }

    public VideoFrameFlyInAnimator(Activity activity, Fragment fragment) {
        cr3.f(activity, "activity");
        cr3.f(fragment, "fragment");
        this.a = activity;
        this.b = fragment;
    }

    public static final Bitmap j(a aVar) {
        cr3.f(aVar, "$frameProvider");
        return aVar.get();
    }

    public static final void k(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void l(Throwable th) {
        ProductionEnv.throwExceptForDebugging("HistoryException", th);
    }

    public final void e() {
        zr7.a(this.c);
        zr7.a(this.d);
    }

    public final Activity f() {
        return this.a;
    }

    public final View g() {
        for (Activity activity : g6.b()) {
            if (activity instanceof uo2) {
                return ((uo2) activity).e1(DestinationType.DOWNLOAD);
            }
        }
        return null;
    }

    public final Fragment h() {
        return this.b;
    }

    public final qr7 i(final a aVar, final vu2 vu2Var) {
        c W = c.K(new Callable() { // from class: o.pn8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Bitmap j;
                j = VideoFrameFlyInAnimator.j(VideoFrameFlyInAnimator.a.this);
                return j;
            }
        }).x0(pu6.d()).W(yh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator$getFrameObservable$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Bitmap bitmap) {
                vu2.this.invoke(bitmap);
            }
        };
        qr7 s0 = W.s0(new w3() { // from class: o.qn8
            @Override // o.w3
            public final void call(Object obj) {
                VideoFrameFlyInAnimator.k(vu2.this, obj);
            }
        }, new w3() { // from class: o.rn8
            @Override // o.w3
            public final void call(Object obj) {
                VideoFrameFlyInAnimator.l((Throwable) obj);
            }
        });
        cr3.e(s0, "mainAction: (bitmap: Bit…ORY_EXCEPTION, e)\n      }");
        return s0;
    }

    public final void m(final View view, final String str, a aVar, final StartDownloadEvent startDownloadEvent) {
        cr3.f(aVar, "frameProvider");
        cr3.f(startDownloadEvent, "startDownloadEvent");
        if (view == null) {
            return;
        }
        zr7.a(this.d);
        this.d = i(aVar, new vu2() { // from class: com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Bitmap bitmap) {
                View g;
                g = VideoFrameFlyInAnimator.this.g();
                if (g != null) {
                    final VideoFrameFlyInAnimator videoFrameFlyInAnimator = VideoFrameFlyInAnimator.this;
                    View view2 = view;
                    String str2 = str;
                    final StartDownloadEvent startDownloadEvent2 = startDownloadEvent;
                    ViewAnimatorHelper.s(videoFrameFlyInAnimator.f(), view2, g, str2, bitmap, new tu2() { // from class: com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator$startDownloadAnim$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m206invoke();
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m206invoke() {
                            StartDownloadEvent.this.c(videoFrameFlyInAnimator.h());
                        }
                    });
                }
            }
        });
    }

    public final void n(final View view, final String str, a aVar) {
        final View f;
        cr3.f(aVar, "frameProvider");
        if (view == null || (f = com.snaptube.premium.minibar.c.a.f(this.a)) == null) {
            return;
        }
        zr7.a(this.c);
        this.d = i(aVar, new vu2() { // from class: com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator$startMinBarAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Bitmap bitmap) {
                Config.y5(true);
                ViewAnimatorHelper.H(VideoFrameFlyInAnimator.this.f(), view, f, str, bitmap);
            }
        });
    }
}
