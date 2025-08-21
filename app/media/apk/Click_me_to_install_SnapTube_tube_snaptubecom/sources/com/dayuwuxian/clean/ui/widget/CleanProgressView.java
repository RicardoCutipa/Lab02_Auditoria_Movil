package com.dayuwuxian.clean.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.widget.CleanProgressView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u001d2B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010(\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/CleanProgressView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", IntentUtil.DURATION, "Lkotlin/Function0;", "Lo/dd8;", "animListener", f.c, "(JLo/tu2;)V", "", "text", TtmlNode.ATTR_TTS_COLOR, "setText", "(Ljava/lang/String;I)V", "Landroid/graphics/drawable/Drawable;", "d", "(I)Landroid/graphics/drawable/Drawable;", "dp", "e", "(I)I", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "tvText", "Landroid/widget/ProgressBar;", "b", "Landroid/widget/ProgressBar;", "pbProgress", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", com.snaptube.player_guide.c.a, "Landroid/animation/ValueAnimator;", "animator", "I", "startTextColor", "Lcom/dayuwuxian/clean/ui/widget/CleanProgressView$State;", "Lcom/dayuwuxian/clean/ui/widget/CleanProgressView$State;", "getMState", "()Lcom/dayuwuxian/clean/ui/widget/CleanProgressView$State;", "setMState", "(Lcom/dayuwuxian/clean/ui/widget/CleanProgressView$State;)V", "mState", "State", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class CleanProgressView extends FrameLayout {
    public static final a f = new a(null);
    public TextView a;
    public ProgressBar b;
    public final ValueAnimator c;
    public final int d;
    public State e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/CleanProgressView$State;", "", "(Ljava/lang/String;I)V", "Start", "Progress", "End", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public enum State {
        Start,
        Progress,
        End
    }

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CleanProgressView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            CleanProgressView cleanProgressView = CleanProgressView.this;
            cleanProgressView.setBackground(cleanProgressView.d(this.b));
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends AnimatorListenerAdapter {
        public final /* synthetic */ tu2 b;

        public c(tu2 tu2Var) {
            this.b = tu2Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            ProgressBar progressBar = CleanProgressView.this.b;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
            this.b.invoke();
            CleanProgressView.this.setMState(State.End);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            super.onAnimationStart(animator);
            CleanProgressView.this.setMState(State.Progress);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CleanProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void g(CleanProgressView cleanProgressView, ValueAnimator valueAnimator) {
        cr3.f(cleanProgressView, "this$0");
        cr3.f(valueAnimator, "it");
        ProgressBar progressBar = cleanProgressView.b;
        if (progressBar != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            progressBar.setProgress(((Integer) animatedValue).intValue());
        }
    }

    public static /* synthetic */ void setText$default(CleanProgressView cleanProgressView, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = cleanProgressView.d;
        }
        cleanProgressView.setText(str, i);
    }

    public final Drawable d(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(e(1), i);
        gradientDrawable.setCornerRadius(getHeight() / 2);
        return gradientDrawable;
    }

    public final int e(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    public final void f(long j, tu2 tu2Var) {
        cr3.f(tu2Var, "animListener");
        if (this.e != State.Start) {
            return;
        }
        setEnabled(false);
        this.c.setDuration(j);
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.er0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CleanProgressView.g(CleanProgressView.this, valueAnimator);
            }
        });
        this.c.addListener(new c(tu2Var));
        this.c.start();
    }

    @NotNull
    public final State getMState() {
        return this.e;
    }

    public final void setMState(@NotNull State state) {
        cr3.f(state, "<set-?>");
        this.e = state;
    }

    public final void setText(@NotNull String str, int i) {
        cr3.f(str, "text");
        TextView textView = this.a;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (getHeight() != 0) {
            setBackground(d(i));
        } else {
            getViewTreeObserver().addOnPreDrawListener(new b(i));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CleanProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ CleanProgressView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CleanProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.c = ValueAnimator.ofInt(0, 100);
        this.d = Color.parseColor("#3E8BFF");
        this.e = State.Start;
        View.inflate(context, R$layout.item_clean_progress, this);
        this.a = (TextView) findViewById(R$id.tv_text);
        this.b = (ProgressBar) findViewById(R$id.pb_progress);
    }
}
