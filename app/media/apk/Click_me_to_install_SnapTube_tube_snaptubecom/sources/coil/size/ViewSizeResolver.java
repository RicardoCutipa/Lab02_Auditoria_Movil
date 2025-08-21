package coil.size;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import coil.size.ViewSizeResolver;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import o.be1;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jh0;
import o.kh0;
import o.td7;
import o.vu2;
import o.yc6;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public interface ViewSizeResolver extends td7 {
    public static final a a = a.a;

    /* loaded from: classes.dex */
    public static final class DefaultImpls {

        /* loaded from: classes.dex */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {
            public boolean a;
            public final /* synthetic */ ViewSizeResolver b;
            public final /* synthetic */ ViewTreeObserver c;
            public final /* synthetic */ jh0 d;

            public a(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, jh0 jh0Var) {
                this.b = viewSizeResolver;
                this.c = viewTreeObserver;
                this.d = jh0Var;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                PixelSize e = DefaultImpls.e(this.b);
                if (e != null) {
                    ViewSizeResolver viewSizeResolver = this.b;
                    ViewTreeObserver viewTreeObserver = this.c;
                    cr3.e(viewTreeObserver, "viewTreeObserver");
                    DefaultImpls.g(viewSizeResolver, viewTreeObserver, this);
                    if (!this.a) {
                        this.a = true;
                        this.d.resumeWith(Result.m508constructorimpl(e));
                    }
                }
                return true;
            }
        }

        public static int c(ViewSizeResolver viewSizeResolver, int i, int i2, int i3, boolean z) {
            int i4 = i - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i2 - i3;
            if (i5 > 0) {
                return i5;
            }
            if (i == -2) {
                DisplayMetrics displayMetrics = viewSizeResolver.getView().getContext().getResources().getDisplayMetrics();
                if (z) {
                    return displayMetrics.widthPixels;
                }
                return displayMetrics.heightPixels;
            }
            return -1;
        }

        public static int d(ViewSizeResolver viewSizeResolver) {
            int i;
            int i2;
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            if (layoutParams == null) {
                i = -1;
            } else {
                i = layoutParams.height;
            }
            int height = viewSizeResolver.getView().getHeight();
            if (viewSizeResolver.a()) {
                i2 = viewSizeResolver.getView().getPaddingTop() + viewSizeResolver.getView().getPaddingBottom();
            } else {
                i2 = 0;
            }
            return c(viewSizeResolver, i, height, i2, false);
        }

        public static PixelSize e(ViewSizeResolver viewSizeResolver) {
            int d;
            int f = f(viewSizeResolver);
            if (f <= 0 || (d = d(viewSizeResolver)) <= 0) {
                return null;
            }
            return new PixelSize(f, d);
        }

        public static int f(ViewSizeResolver viewSizeResolver) {
            int i;
            int i2;
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            if (layoutParams == null) {
                i = -1;
            } else {
                i = layoutParams.width;
            }
            int width = viewSizeResolver.getView().getWidth();
            if (viewSizeResolver.a()) {
                i2 = viewSizeResolver.getView().getPaddingLeft() + viewSizeResolver.getView().getPaddingRight();
            } else {
                i2 = 0;
            }
            return c(viewSizeResolver, i, width, i2, true);
        }

        public static void g(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            } else {
                viewSizeResolver.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
        }

        public static Object h(final ViewSizeResolver viewSizeResolver, Continuation continuation) {
            PixelSize e = e(viewSizeResolver);
            if (e == null) {
                kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
                kh0Var.y();
                final ViewTreeObserver viewTreeObserver = viewSizeResolver.getView().getViewTreeObserver();
                final a aVar = new a(viewSizeResolver, viewTreeObserver, kh0Var);
                viewTreeObserver.addOnPreDrawListener(aVar);
                kh0Var.A(new vu2() { // from class: coil.size.ViewSizeResolver$size$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return dd8.a;
                    }

                    public final void invoke(@Nullable Throwable th) {
                        ViewSizeResolver viewSizeResolver2 = ViewSizeResolver.this;
                        ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                        cr3.e(viewTreeObserver2, "viewTreeObserver");
                        ViewSizeResolver.DefaultImpls.g(viewSizeResolver2, viewTreeObserver2, aVar);
                    }
                });
                Object u = kh0Var.u();
                if (u == dr3.f()) {
                    be1.c(continuation);
                }
                return u;
            }
            return e;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        public static /* synthetic */ ViewSizeResolver b(a aVar, View view, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return aVar.a(view, z);
        }

        public final ViewSizeResolver a(View view, boolean z) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            return new yc6(view, z);
        }
    }

    boolean a();

    View getView();
}
