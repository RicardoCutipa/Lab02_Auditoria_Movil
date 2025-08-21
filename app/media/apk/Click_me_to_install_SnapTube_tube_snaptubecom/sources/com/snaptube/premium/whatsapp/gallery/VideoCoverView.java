package com.snaptube.premium.whatsapp.gallery;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.whatsapp.gallery.VideoCoverView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0004¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0004¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\nR\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\"\u0010*\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010-\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R$\u00104\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R?\u0010>\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\b\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/snaptube/premium/whatsapp/gallery/VideoCoverView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "onAttachedToWindow", "()V", "g", f.c, c.a, "", "selected", "e", "(Z)V", h.a, "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "j", "d", "i", "a", "Z", "isMaskShow", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "animHandler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "animShowRunable", "Landroid/view/View;", "Landroid/view/View;", "getBottomMask", "()Landroid/view/View;", "setBottomMask", "(Landroid/view/View;)V", "bottomMask", "getTopMask", "setTopMask", "topMask", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimatorSet", "()Landroid/animation/AnimatorSet;", "setAnimatorSet", "(Landroid/animation/AnimatorSet;)V", "animatorSet", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isShow", "Lo/vu2;", "getStatusChangeListener", "()Lo/vu2;", "setStatusChangeListener", "(Lo/vu2;)V", "statusChangeListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoCoverView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCoverView.kt\ncom/snaptube/premium/whatsapp/gallery/VideoCoverView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,136:1\n283#2,2:137\n283#2,2:139\n*S KotlinDebug\n*F\n+ 1 VideoCoverView.kt\ncom/snaptube/premium/whatsapp/gallery/VideoCoverView\n*L\n112#1:137,2\n114#1:139,2\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoCoverView extends FrameLayout {
    public boolean a;
    public final Handler b;
    public final Runnable c;
    public View d;
    public View e;
    public AnimatorSet f;
    public vu2 g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoCoverView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void b(VideoCoverView videoCoverView) {
        cr3.f(videoCoverView, "this$0");
        videoCoverView.j();
    }

    public final void c() {
        this.b.removeCallbacks(this.c);
    }

    public final void d() {
        View view = this.d;
        if (view != null && this.e != null) {
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = this.e.getMeasuredHeight();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.d, "translationY", 0.0f, measuredHeight);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, "translationY", 0.0f, -measuredHeight2);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f = animatorSet;
            animatorSet.setDuration(200L);
            AnimatorSet animatorSet2 = this.f;
            if (animatorSet2 != null) {
                animatorSet2.playTogether(ofFloat, ofFloat2);
            }
            AnimatorSet animatorSet3 = this.f;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
            this.a = false;
            vu2 vu2Var = this.g;
            if (vu2Var != null) {
                vu2Var.invoke(Boolean.FALSE);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2) {
                    this.b.removeCallbacks(this.c);
                }
            } else if (this.a) {
                f();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(boolean z) {
        this.b.removeCallbacks(this.c);
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            h();
        }
    }

    public final void f() {
        this.b.removeCallbacks(this.c);
        this.b.postDelayed(this.c, 3000L);
    }

    public final void g() {
        this.b.removeCallbacks(this.c);
        this.b.postDelayed(this.c, 200L);
    }

    @Nullable
    public final AnimatorSet getAnimatorSet() {
        return this.f;
    }

    @NotNull
    public final View getBottomMask() {
        return this.d;
    }

    @Nullable
    public final vu2 getStatusChangeListener() {
        return this.g;
    }

    @NotNull
    public final View getTopMask() {
        return this.e;
    }

    public final void h() {
        this.a = true;
        this.e.setVisibility(0);
        this.e.setTranslationY(0.0f);
        this.d.setVisibility(0);
        this.d.setTranslationY(0.0f);
        f();
    }

    public final void i() {
        View view = this.d;
        if (view != null && this.e != null) {
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = this.e.getMeasuredHeight();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.d, "translationY", measuredHeight, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, "translationY", -measuredHeight2, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f = animatorSet;
            animatorSet.setDuration(200L);
            AnimatorSet animatorSet2 = this.f;
            if (animatorSet2 != null) {
                animatorSet2.playTogether(ofFloat, ofFloat2);
            }
            AnimatorSet animatorSet3 = this.f;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
            this.b.postDelayed(this.c, 3000L);
            this.a = true;
            vu2 vu2Var = this.g;
            if (vu2Var != null) {
                vu2Var.invoke(Boolean.TRUE);
            }
        }
    }

    public final void j() {
        if (this.a) {
            d();
        } else {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    public final void setAnimatorSet(@Nullable AnimatorSet animatorSet) {
        this.f = animatorSet;
    }

    public final void setBottomMask(@NotNull View view) {
        cr3.f(view, "<set-?>");
        this.d = view;
    }

    public final void setStatusChangeListener(@Nullable vu2 vu2Var) {
        this.g = vu2Var;
    }

    public final void setTopMask(@NotNull View view) {
        cr3.f(view, "<set-?>");
        this.e = view;
    }

    public /* synthetic */ VideoCoverView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoCoverView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = true;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new Runnable() { // from class: o.mm8
            @Override // java.lang.Runnable
            public final void run() {
                VideoCoverView.b(VideoCoverView.this);
            }
        };
        View.inflate(getContext(), R.layout.wa_video_cover_layout, this);
        View findViewById = findViewById(R.id.bottom_mask);
        cr3.e(findViewById, "findViewById(R.id.bottom_mask)");
        this.d = findViewById;
        View findViewById2 = findViewById(R.id.top_mask);
        cr3.e(findViewById2, "findViewById(R.id.top_mask)");
        this.e = findViewById2;
    }
}
