package com.snaptube.exoplayer.fastseek;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.exoplayer.fastseek.FastSeekAnimationView;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.jk1;
import o.tu2;
import o.vu2;
import o.yd2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eR*\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010(\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00105\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0014\u00106\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/¨\u00067"}, d2 = {"Lcom/snaptube/exoplayer/fastseek/FastSeekAnimationView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isForward", "Lo/dd8;", "setForwarding", "(Z)V", "onDetachedFromWindow", "()V", "j", CampaignEx.JSON_KEY_AD_K, "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "i", h.a, "g", "", "value", "a", "J", "getCycleDuration", "()J", "setCycleDuration", "(J)V", "cycleDuration", "", "b", "I", "getSeekTime", "()I", "setSeekTime", "(I)V", "seekTime", "Lo/yd2;", c.a, "Lo/yd2;", "binding", "Landroid/animation/ValueAnimator;", "d", "Landroid/animation/ValueAnimator;", "firstAnimator", "e", "secondAnimator", f.c, "thirdAnimator", "fourthAnimator", "fifthAnimator", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class FastSeekAnimationView extends LinearLayout {
    public long a;
    public int b;
    public final yd2 c;
    public final ValueAnimator d;
    public final ValueAnimator e;
    public final ValueAnimator f;
    public final ValueAnimator g;
    public final ValueAnimator h;

    /* loaded from: classes3.dex */
    public final class a extends ValueAnimator {
        public final /* synthetic */ FastSeekAnimationView a;

        /* renamed from: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0378a implements Animator.AnimatorListener {
            public final /* synthetic */ tu2 a;
            public final /* synthetic */ FastSeekAnimationView b;
            public final /* synthetic */ tu2 c;

            public C0378a(tu2 tu2Var, FastSeekAnimationView fastSeekAnimationView, tu2 tu2Var2) {
                this.a = tu2Var;
                this.b = fastSeekAnimationView;
                this.c = tu2Var2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                cr3.f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                cr3.f(animator, "animator");
                this.a.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                cr3.f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                cr3.f(animator, "animator");
                ViewParent parent = this.b.getParent();
                cr3.d(parent, "null cannot be cast to non-null type android.view.View");
                if (((View) parent).getAlpha() > 0.0f) {
                    this.c.invoke();
                }
            }
        }

        public a(FastSeekAnimationView fastSeekAnimationView, tu2 tu2Var, final vu2 vu2Var, tu2 tu2Var2) {
            cr3.f(tu2Var, "start");
            cr3.f(vu2Var, "update");
            cr3.f(tu2Var2, TtmlNode.END);
            this.a = fastSeekAnimationView;
            setDuration(fastSeekAnimationView.getCycleDuration() / 5);
            setFloatValues(0.0f, 1.0f);
            addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.xd2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FastSeekAnimationView.a.b(vu2.this, valueAnimator);
                }
            });
            addListener(new C0378a(tu2Var2, fastSeekAnimationView, tu2Var));
        }

        public static final void b(vu2 vu2Var, ValueAnimator valueAnimator) {
            cr3.f(vu2Var, "$update");
            cr3.f(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            vu2Var.invoke((Float) animatedValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastSeekAnimationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = 900L;
        yd2 b = yd2.b(LayoutInflater.from(context), this);
        cr3.e(b, "inflate(LayoutInflater.from(context), this)");
        this.c = b;
        this.d = new a(this, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$firstAnimator$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m67invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m67invoke() {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(0.0f);
                yd2Var2 = FastSeekAnimationView.this.c;
                yd2Var2.c.setAlpha(0.0f);
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(0.0f);
            }
        }, new vu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$firstAnimator$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                yd2 yd2Var;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(f);
            }
        }, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$firstAnimator$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m68invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m68invoke() {
                ValueAnimator valueAnimator;
                valueAnimator = FastSeekAnimationView.this.e;
                valueAnimator.start();
            }
        });
        this.e = new a(this, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$secondAnimator$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m71invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m71invoke() {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(1.0f);
                yd2Var2 = FastSeekAnimationView.this.c;
                yd2Var2.c.setAlpha(0.0f);
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(0.0f);
            }
        }, new vu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$secondAnimator$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                yd2 yd2Var;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.c.setAlpha(f);
            }
        }, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$secondAnimator$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m72invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m72invoke() {
                ValueAnimator valueAnimator;
                valueAnimator = FastSeekAnimationView.this.f;
                valueAnimator.start();
            }
        });
        this.f = new a(this, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$thirdAnimator$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m73invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m73invoke() {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(1.0f);
                yd2Var2 = FastSeekAnimationView.this.c;
                yd2Var2.c.setAlpha(1.0f);
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(0.0f);
            }
        }, new vu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$thirdAnimator$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                AppCompatImageView appCompatImageView = yd2Var.b;
                yd2Var2 = FastSeekAnimationView.this.c;
                appCompatImageView.setAlpha(1.0f - yd2Var2.d.getAlpha());
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(f);
            }
        }, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$thirdAnimator$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m74invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m74invoke() {
                ValueAnimator valueAnimator;
                valueAnimator = FastSeekAnimationView.this.g;
                valueAnimator.start();
            }
        });
        this.g = new a(this, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fourthAnimator$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m69invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m69invoke() {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(0.0f);
                yd2Var2 = FastSeekAnimationView.this.c;
                yd2Var2.c.setAlpha(1.0f);
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(1.0f);
            }
        }, new vu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fourthAnimator$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                yd2 yd2Var;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.c.setAlpha(1.0f - f);
            }
        }, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fourthAnimator$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m70invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m70invoke() {
                ValueAnimator valueAnimator;
                valueAnimator = FastSeekAnimationView.this.h;
                valueAnimator.start();
            }
        });
        this.h = new a(this, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fifthAnimator$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m65invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m65invoke() {
                yd2 yd2Var;
                yd2 yd2Var2;
                yd2 yd2Var3;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.b.setAlpha(0.0f);
                yd2Var2 = FastSeekAnimationView.this.c;
                yd2Var2.c.setAlpha(0.0f);
                yd2Var3 = FastSeekAnimationView.this.c;
                yd2Var3.d.setAlpha(1.0f);
            }
        }, new vu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fifthAnimator$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                yd2 yd2Var;
                yd2Var = FastSeekAnimationView.this.c;
                yd2Var.d.setAlpha(1.0f - f);
            }
        }, new tu2() { // from class: com.snaptube.exoplayer.fastseek.FastSeekAnimationView$fifthAnimator$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m66invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m66invoke() {
                ValueAnimator valueAnimator;
                valueAnimator = FastSeekAnimationView.this.d;
                valueAnimator.start();
            }
        });
    }

    public final void g() {
        this.c.f.setTextSize(16.0f);
        ViewGroup.LayoutParams layoutParams = this.c.f.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = jk1.a(getContext(), 19.0f);
        ViewGroup.LayoutParams layoutParams2 = this.c.b.getLayoutParams();
        cr3.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.height = jk1.a(getContext(), 15.0f);
        marginLayoutParams.width = jk1.a(getContext(), 11.0f);
        marginLayoutParams.leftMargin = jk1.a(getContext(), 3.0f);
        marginLayoutParams.rightMargin = jk1.a(getContext(), 3.0f);
        ViewGroup.LayoutParams layoutParams3 = this.c.c.getLayoutParams();
        cr3.d(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams2.height = jk1.a(getContext(), 15.0f);
        marginLayoutParams2.width = jk1.a(getContext(), 11.0f);
        marginLayoutParams2.leftMargin = jk1.a(getContext(), 3.0f);
        marginLayoutParams2.rightMargin = jk1.a(getContext(), 3.0f);
        ViewGroup.LayoutParams layoutParams4 = this.c.d.getLayoutParams();
        cr3.d(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams3.height = jk1.a(getContext(), 15.0f);
        marginLayoutParams3.width = jk1.a(getContext(), 11.0f);
        marginLayoutParams3.leftMargin = jk1.a(getContext(), 3.0f);
        marginLayoutParams3.rightMargin = jk1.a(getContext(), 3.0f);
    }

    public final long getCycleDuration() {
        return this.a;
    }

    public final int getSeekTime() {
        return this.b;
    }

    public final void h() {
        this.c.f.setTextSize(14.0f);
        ViewGroup.LayoutParams layoutParams = this.c.f.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = jk1.a(getContext(), 15.0f);
        ViewGroup.LayoutParams layoutParams2 = this.c.b.getLayoutParams();
        cr3.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.height = jk1.a(getContext(), 10.0f);
        marginLayoutParams.width = jk1.a(getContext(), 7.0f);
        marginLayoutParams.leftMargin = jk1.a(getContext(), 2.0f);
        marginLayoutParams.rightMargin = jk1.a(getContext(), 2.0f);
        ViewGroup.LayoutParams layoutParams3 = this.c.c.getLayoutParams();
        cr3.d(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams2.height = jk1.a(getContext(), 10.0f);
        marginLayoutParams2.width = jk1.a(getContext(), 7.0f);
        marginLayoutParams2.leftMargin = jk1.a(getContext(), 2.0f);
        marginLayoutParams2.rightMargin = jk1.a(getContext(), 2.0f);
        ViewGroup.LayoutParams layoutParams4 = this.c.d.getLayoutParams();
        cr3.d(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams3.height = jk1.a(getContext(), 10.0f);
        marginLayoutParams3.width = jk1.a(getContext(), 7.0f);
        marginLayoutParams3.leftMargin = jk1.a(getContext(), 2.0f);
        marginLayoutParams3.rightMargin = jk1.a(getContext(), 2.0f);
    }

    public final void i() {
        this.c.b.setAlpha(0.0f);
        this.c.c.setAlpha(0.0f);
        this.c.d.setAlpha(0.0f);
    }

    public final void j() {
        k();
        this.d.start();
    }

    public final void k() {
        this.d.cancel();
        this.e.cancel();
        this.f.cancel();
        this.g.cancel();
        this.h.cancel();
        i();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            if (configuration.orientation == 1) {
                h();
            } else {
                g();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    public final void setCycleDuration(long j) {
        long j2 = j / 5;
        this.d.setDuration(j2);
        this.e.setDuration(j2);
        this.f.setDuration(j2);
        this.g.setDuration(j2);
        this.h.setDuration(j2);
        this.a = j;
    }

    public final void setForwarding(boolean z) {
        float f;
        LinearLayout linearLayout = this.c.e;
        if (z) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        linearLayout.setRotation(f);
    }

    public final void setSeekTime(int i) {
        this.c.f.setText(getContext().getString(R$string.process_tips, String.valueOf(i)));
        this.b = i;
    }
}
