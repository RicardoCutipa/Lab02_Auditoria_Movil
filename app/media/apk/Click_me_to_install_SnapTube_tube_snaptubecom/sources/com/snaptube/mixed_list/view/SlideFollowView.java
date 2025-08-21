package com.snaptube.mixed_list.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.mixed_list.R$styleable;
import com.snaptube.mixed_list.view.SlideFollowView;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001q\u0018\u0000 u2\u00020\u0001:\u0002(+B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u001aJ\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u001aR\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102R\u0016\u0010;\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010:R\u0016\u0010=\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u0016\u0010B\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010D\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010:R\u0016\u0010E\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010:R\u0016\u0010F\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010:R\u0016\u0010H\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010:R\u0016\u0010I\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010:R\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00102R\u0016\u0010M\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00102R\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00102R\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00102R\u0016\u0010S\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00102R\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010:R\u001c\u0010^\u001a\n [*\u0004\u0018\u00010Z0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010mR\u0014\u0010t\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006v"}, d2 = {"Lcom/snaptube/mixed_list/view/SlideFollowView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/snaptube/mixed_list/view/SlideFollowView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lo/dd8;", "setAnimationListener", "(Lcom/snaptube/mixed_list/view/SlideFollowView$a;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "j", "(Landroid/util/AttributeSet;)V", "textWidth", "", "height", "m", "(IF)F", "fraction", TtmlNode.TAG_P, "(F)V", h.a, "n", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "mBackgroundPaint", "b", "mTextPaint", "Landroid/graphics/Rect;", com.snaptube.player_guide.c.a, "Landroid/graphics/Rect;", "mTextRect", "d", "I", "mTextHeight", "e", "mTextWidth", f.c, "mTextWidthActive", "g", "mTextWidthInActive", "F", "mWidth", "i", "mHeight", "", "Ljava/lang/String;", "mTextActive", CampaignEx.JSON_KEY_AD_K, "mTextInActive", "l", "mTextPaddingTop", "mTextPaddingBottom", "mTextPaddingLeft", o.a, "mTextPaddingRight", "mTextSize", "q", "mTextColorActive", CampaignEx.JSON_KEY_AD_R, "mTextColorInActive", "s", "mBackgroundColorActive", "t", "mBackgroundColorInActive", "u", "mAnimationState", "", "v", "Z", "isCurrentActive", "w", "mFraction", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", SnapAdConstants.KEY_X, "Landroid/animation/ValueAnimator;", "mAnimator", "Landroid/view/animation/AnticipateInterpolator;", SnapAdConstants.KEY_Y, "Landroid/view/animation/AnticipateInterpolator;", "mHidingInterpolator", "Landroid/view/animation/AccelerateInterpolator;", "z", "Landroid/view/animation/AccelerateInterpolator;", "mShowingInterpolator", "Landroid/os/Handler;", "A", "Landroid/os/Handler;", "mHandler", "Ljava/lang/Runnable;", "B", "Ljava/lang/Runnable;", "mHideRunnable", "C", "mShowRunnable", "com/snaptube/mixed_list/view/SlideFollowView$d", "D", "Lcom/snaptube/mixed_list/view/SlideFollowView$d;", "mAnimatorListener", "E", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSlideFollowView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlideFollowView.kt\ncom/snaptube/mixed_list/view/SlideFollowView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,359:1\n32#2:360\n95#2,14:361\n32#2:375\n95#2,14:376\n*S KotlinDebug\n*F\n+ 1 SlideFollowView.kt\ncom/snaptube/mixed_list/view/SlideFollowView\n*L\n294#1:360\n294#1:361,14\n321#1:375\n321#1:376,14\n*E\n"})
/* loaded from: classes3.dex */
public final class SlideFollowView extends View {
    public static final b E = new b(null);
    public static final int[] F = {16842966, 16842968, 16842967, 16842969};
    public final Handler A;
    public final Runnable B;
    public final Runnable C;
    public final d D;
    public final Paint a;
    public final Paint b;
    public final Rect c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public float i;
    public String j;
    public String k;
    public float l;
    public float m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public float f382o;
    public float p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public float w;
    public final ValueAnimator x;
    public final AnticipateInterpolator y;
    public final AccelerateInterpolator z;

    /* loaded from: classes3.dex */
    public interface a {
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
    public static final class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            SlideFollowView.this.p(0.0f);
            SlideFollowView.this.u = 0;
            SlideFollowView.e(SlideFollowView.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animation");
            SlideFollowView.this.u = 0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            SlideFollowView.this.u = 0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            SlideFollowView.this.p(1.0f);
            SlideFollowView.this.u = 0;
            SlideFollowView.e(SlideFollowView.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideFollowView(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Rect();
        this.j = "+ Follow";
        this.k = " Following";
        this.p = 11.0f;
        this.q = ViewCompat.MEASURED_STATE_MASK;
        this.r = ViewCompat.MEASURED_STATE_MASK;
        this.s = -16776961;
        this.t = -16776961;
        this.v = true;
        this.x = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.y = new AnticipateInterpolator();
        this.z = new AccelerateInterpolator();
        this.A = new Handler();
        this.B = new Runnable() { // from class: o.be7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.k(SlideFollowView.this);
            }
        };
        this.C = new Runnable() { // from class: o.ce7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.l(SlideFollowView.this);
            }
        };
        this.D = new d();
        j(null);
    }

    public static final /* synthetic */ a e(SlideFollowView slideFollowView) {
        slideFollowView.getClass();
        return null;
    }

    public static final void i(SlideFollowView slideFollowView, ValueAnimator valueAnimator) {
        cr3.f(slideFollowView, "this$0");
        cr3.f(valueAnimator, "animation");
        slideFollowView.p(1 - valueAnimator.getAnimatedFraction());
    }

    public static final void k(SlideFollowView slideFollowView) {
        cr3.f(slideFollowView, "this$0");
        slideFollowView.h();
    }

    public static final void l(SlideFollowView slideFollowView) {
        cr3.f(slideFollowView, "this$0");
        slideFollowView.n();
    }

    public static final void o(SlideFollowView slideFollowView, ValueAnimator valueAnimator) {
        cr3.f(slideFollowView, "this$0");
        cr3.f(valueAnimator, "animation");
        slideFollowView.p(valueAnimator.getAnimatedFraction());
    }

    public final void h() {
        if (this.u != 0) {
            return;
        }
        this.u = 2;
        this.a.setColor(this.t);
        this.b.setColor(this.r);
        this.x.cancel();
        this.x.removeAllUpdateListeners();
        this.x.removeAllListeners();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ee7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlideFollowView.i(SlideFollowView.this, valueAnimator);
            }
        });
        ValueAnimator valueAnimator = this.x;
        cr3.e(valueAnimator, "mAnimator");
        valueAnimator.addListener(new c());
        this.x.setDuration(250L);
        this.x.setInterpolator(this.y);
        this.x.start();
    }

    public final void j(AttributeSet attributeSet) {
        this.a.setAntiAlias(true);
        this.a.setStrokeCap(Paint.Cap.ROUND);
        Paint paint = this.a;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.a.setColor(this.s);
        this.a.setDither(true);
        this.b.setAntiAlias(true);
        this.b.setStyle(style);
        this.b.setColor(this.r);
        this.b.setDither(true);
        this.x.addListener(this.D);
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SlideFollowView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…tyleable.SlideFollowView)");
        this.p = obtainStyledAttributes.getDimension(R$styleable.SlideFollowView_slv_text_size, 11.0f);
        String string = obtainStyledAttributes.getString(R$styleable.SlideFollowView_slv_text_active);
        if (string == null) {
            string = "+ Follow";
        }
        this.j = string;
        String string2 = obtainStyledAttributes.getString(R$styleable.SlideFollowView_slv_text_in_active);
        if (string2 == null) {
            string2 = " Following";
        }
        this.k = string2;
        this.q = obtainStyledAttributes.getColor(R$styleable.SlideFollowView_slv_text_color_active, ViewCompat.MEASURED_STATE_MASK);
        this.r = obtainStyledAttributes.getColor(R$styleable.SlideFollowView_slv_text_color_in_active, ViewCompat.MEASURED_STATE_MASK);
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, F);
        cr3.e(obtainStyledAttributes2, "context.obtainStyledAttr…utes(attrs, PADDING_ATTR)");
        this.n = obtainStyledAttributes2.getDimension(0, 0.0f);
        this.f382o = obtainStyledAttributes2.getDimension(1, 0.0f);
        this.l = obtainStyledAttributes2.getDimension(2, 0.0f);
        this.m = obtainStyledAttributes2.getDimension(3, 0.0f);
        this.s = obtainStyledAttributes.getColor(R$styleable.SlideFollowView_slv_background_color_active, -16776961);
        this.t = obtainStyledAttributes.getColor(R$styleable.SlideFollowView_slv_background_color_in_active, -16776961);
        obtainStyledAttributes.recycle();
        obtainStyledAttributes2.recycle();
        this.b.setTextSize(this.p);
    }

    public final float m(int i, float f) {
        return i + this.n + this.f382o + f;
    }

    public final void n() {
        if (this.u != 0) {
            return;
        }
        this.u = 1;
        this.a.setColor(this.s);
        this.b.setColor(this.q);
        this.x.cancel();
        this.x.removeAllUpdateListeners();
        this.x.removeAllListeners();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.de7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlideFollowView.o(SlideFollowView.this, valueAnimator);
            }
        });
        ValueAnimator valueAnimator = this.x;
        cr3.e(valueAnimator, "mAnimator");
        valueAnimator.addListener(new e());
        this.x.setDuration(200L);
        this.x.setInterpolator(this.z);
        this.x.start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x.cancel();
        this.x.removeAllUpdateListeners();
        this.x.removeAllListeners();
        this.A.removeCallbacks(this.B);
        this.A.removeCallbacks(this.C);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        String str;
        cr3.f(canvas, "canvas");
        if (this.v) {
            this.a.setColor(this.s);
            this.b.setColor(this.q);
        } else {
            this.a.setColor(this.t);
            this.b.setColor(this.r);
        }
        if (this.v) {
            i = this.f;
        } else {
            i = this.g;
        }
        float m = m(i, this.i);
        float f = this.i;
        float f2 = (m - f) * this.w;
        float f3 = f / 2.0f;
        canvas.drawLine(0.0f, f3, f2, f3, this.a);
        if (this.w > 0.0f) {
            float f4 = this.i;
            float f5 = 2;
            canvas.drawCircle(f2, f4 / f5, f4 / f5, this.a);
        }
        if (this.w == 1.0f) {
            if (this.v) {
                str = this.j;
            } else {
                str = this.k;
            }
            canvas.drawText(str, this.n, (this.i + ((this.d * 3) / 4.0f)) / 2.0f, this.b);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        Paint paint = this.b;
        String str = this.j;
        paint.getTextBounds(str, 0, str.length(), this.c);
        this.f = this.c.width();
        Paint paint2 = this.b;
        String str2 = this.k;
        paint2.getTextBounds(str2, 0, str2.length(), this.c);
        int width = this.c.width();
        this.g = width;
        int i3 = this.f;
        if (width <= i3) {
            width = i3;
        }
        this.e = width;
        this.d = this.c.height();
        float size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    this.i = size;
                }
            } else {
                this.i = this.d + this.l + this.m;
            }
        } else {
            float f = this.d + this.l + this.m;
            this.i = f;
            if (f <= size) {
                size = f;
            }
            this.i = size;
        }
        float m = m(this.e, this.i);
        this.h = m;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) m, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) this.i, 1073741824);
        this.a.setStrokeWidth(this.i);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec2);
    }

    public final void p(float f) {
        this.w = f;
        invalidate();
    }

    public final void setAnimationListener(@Nullable a aVar) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideFollowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Rect();
        this.j = "+ Follow";
        this.k = " Following";
        this.p = 11.0f;
        this.q = ViewCompat.MEASURED_STATE_MASK;
        this.r = ViewCompat.MEASURED_STATE_MASK;
        this.s = -16776961;
        this.t = -16776961;
        this.v = true;
        this.x = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.y = new AnticipateInterpolator();
        this.z = new AccelerateInterpolator();
        this.A = new Handler();
        this.B = new Runnable() { // from class: o.be7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.k(SlideFollowView.this);
            }
        };
        this.C = new Runnable() { // from class: o.ce7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.l(SlideFollowView.this);
            }
        };
        this.D = new d();
        j(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideFollowView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Rect();
        this.j = "+ Follow";
        this.k = " Following";
        this.p = 11.0f;
        this.q = ViewCompat.MEASURED_STATE_MASK;
        this.r = ViewCompat.MEASURED_STATE_MASK;
        this.s = -16776961;
        this.t = -16776961;
        this.v = true;
        this.x = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.y = new AnticipateInterpolator();
        this.z = new AccelerateInterpolator();
        this.A = new Handler();
        this.B = new Runnable() { // from class: o.be7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.k(SlideFollowView.this);
            }
        };
        this.C = new Runnable() { // from class: o.ce7
            @Override // java.lang.Runnable
            public final void run() {
                SlideFollowView.l(SlideFollowView.this);
            }
        };
        this.D = new d();
        j(attributeSet);
    }
}
