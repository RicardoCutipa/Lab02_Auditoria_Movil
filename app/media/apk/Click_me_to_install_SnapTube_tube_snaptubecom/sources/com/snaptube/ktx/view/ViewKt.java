package com.snaptube.ktx.view;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ktx.view.ViewKt;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Ref$LongRef;
import o.be1;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jh0;
import o.kh0;
import o.kn6;
import o.nc0;
import o.qg5;
import o.qr7;
import o.vu2;
import o.w3;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes3.dex */
public abstract class ViewKt {

    /* loaded from: classes3.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ jh0 b;
        public final /* synthetic */ View c;

        public a(View view, jh0 jh0Var, View view2) {
            this.a = view;
            this.b = jh0Var;
            this.c = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            jh0 jh0Var = this.b;
            Result.a aVar = Result.Companion;
            jh0Var.resumeWith(Result.m508constructorimpl(new Pair(Integer.valueOf(this.c.getWidth()), Integer.valueOf(this.c.getHeight()))));
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements View.OnAttachStateChangeListener {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            this.a = vu2Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
            this.a.invoke(view);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public static final ViewPropertyAnimator d(final View view) {
        cr3.f(view, "<this>");
        g(view, new vu2() { // from class: com.snaptube.ktx.view.ViewKt$animateWithLifecycle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view2) {
                cr3.f(view2, "it");
                view.clearAnimation();
            }
        });
        ViewPropertyAnimator animate = view.animate();
        cr3.e(animate, "this.animate()");
        return animate;
    }

    public static final Object e(View view, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        if (view.isLaidOut()) {
            Result.a aVar = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(new Pair(nc0.c(view.getWidth()), nc0.c(view.getHeight()))));
        } else {
            cr3.e(qg5.a(view, new a(view, kh0Var, view)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public static final dd8 f(View view) {
        ViewParent parent;
        if (view == null || (parent = view.getParent()) == null) {
            return null;
        }
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeAllViews();
        return dd8.a;
    }

    public static final void g(View view, vu2 vu2Var) {
        cr3.f(view, "<this>");
        cr3.f(vu2Var, "block");
        view.addOnAttachStateChangeListener(new b(vu2Var));
    }

    public static final boolean h(View view) {
        cr3.f(view, "<this>");
        if (ViewCompat.getLayoutDirection(view) == 1) {
            return true;
        }
        return false;
    }

    public static final void i(View view) {
        SurfaceTexture surfaceTexture;
        Surface surface;
        if (view instanceof SurfaceView) {
            SurfaceHolder holder = ((SurfaceView) view).getHolder();
            if (holder != null && (surface = holder.getSurface()) != null) {
                surface.release();
            }
        } else if ((view instanceof TextureView) && (surfaceTexture = ((TextureView) view).getSurfaceTexture()) != null) {
            surfaceTexture.release();
        }
    }

    public static final void j(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cr3.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final void k(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cr3.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final void l(View view, int i) {
        cr3.f(view, "<this>");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i, view.getPaddingBottom());
    }

    public static final void m(View view, int i) {
        cr3.f(view, "<this>");
        view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
    }

    public static final qr7 n(final View view, final vu2 vu2Var) {
        cr3.f(view, "<this>");
        cr3.f(vu2Var, "onClick");
        c E0 = kn6.a(view).E0(500L, TimeUnit.MILLISECONDS);
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.ktx.view.ViewKt$throttleClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Void) obj);
                return dd8.a;
            }

            public final void invoke(Void r2) {
                vu2.this.invoke(view);
            }
        };
        qr7 s0 = E0.s0(new w3() { // from class: o.bt8
            @Override // o.w3
            public final void call(Object obj) {
                ViewKt.p(vu2.this, obj);
            }
        }, new w3() { // from class: o.ct8
            @Override // o.w3
            public final void call(Object obj) {
                ViewKt.q((Throwable) obj);
            }
        });
        cr3.e(s0, "View.throttleClick(onCli…}, {\n      //no-op\n    })");
        return s0;
    }

    public static final void o(final View view, final long j, final vu2 vu2Var) {
        cr3.f(view, "<this>");
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        view.setOnClickListener(new View.OnClickListener() { // from class: o.dt8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewKt.r(Ref$LongRef.this, j, vu2Var, view, view2);
            }
        });
    }

    public static final void p(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void q(Throwable th) {
    }

    public static final void r(Ref$LongRef ref$LongRef, long j, vu2 vu2Var, View view, View view2) {
        cr3.f(ref$LongRef, "$lastClickTime");
        cr3.f(vu2Var, "$listener");
        cr3.f(view, "$this_throttleClick");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ref$LongRef.element > j) {
            ref$LongRef.element = currentTimeMillis;
            vu2Var.invoke(view);
        }
    }
}
