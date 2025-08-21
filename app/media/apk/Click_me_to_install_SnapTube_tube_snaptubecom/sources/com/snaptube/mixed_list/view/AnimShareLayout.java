package com.snaptube.mixed_list.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ik3;
import o.jk1;
import o.rd1;
/* loaded from: classes3.dex */
public class AnimShareLayout extends RelativeLayout {

    /* renamed from: o  reason: collision with root package name */
    public static int f381o = -1;
    public TextView a;
    public ImageView b;
    public float c;
    public int d;
    public int e;
    public RectF f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Handler l;
    public ViewGroup.LayoutParams m;
    public AnimShareView n;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface ShowType {
        public static final int SHOW_ALREADY = 2;
        public static final int SHOW_INIT = -1;
        public static final int SHOW_NO = 0;
        public static final int SHOW_YES = 1;
    }

    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: com.snaptube.mixed_list.view.AnimShareLayout$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class RunnableC0381a implements Runnable {
            public RunnableC0381a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnimShareLayout.this.m();
            }
        }

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AnimShareLayout.this.k = false;
            AnimShareLayout.this.i = true;
            AnimShareLayout.this.l.postDelayed(new RunnableC0381a(), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AnimShareLayout.this.c = 0.0f;
            AnimShareLayout.this.a.setVisibility(0);
            ik3.b(AnimShareLayout.this.b, R$drawable.ic_share, R$color.bg);
        }
    }

    /* loaded from: classes3.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AnimShareLayout.this.q();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;
        public final /* synthetic */ ViewGroup.LayoutParams b;

        public c(float f, ViewGroup.LayoutParams layoutParams) {
            this.a = f;
            this.b = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = this.a * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (floatValue <= AnimShareLayout.this.h) {
                AnimShareLayout animShareLayout = AnimShareLayout.this;
                animShareLayout.c = animShareLayout.h;
            } else {
                AnimShareLayout animShareLayout2 = AnimShareLayout.this;
                animShareLayout2.c = animShareLayout2.h;
                this.b.width = (int) ((AnimShareLayout.this.d + floatValue) - AnimShareLayout.this.c);
                AnimShareLayout.this.setLayoutParams(this.b);
            }
            AnimShareLayout.this.l(true);
        }
    }

    public AnimShareLayout(Context context) {
        super(context);
        this.l = new Handler();
        n(context);
    }

    public ViewGroup.LayoutParams getParams() {
        if (this.m == null) {
            this.m = getLayoutParams();
        }
        return this.m;
    }

    public final boolean k() {
        long shareAnimLastShowTime = GlobalConfig.getShareAnimLastShowTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (shareAnimLastShowTime != 0 && rd1.h(currentTimeMillis, shareAnimLastShowTime)) {
            return false;
        }
        GlobalConfig.setShareAnimLastShowTime(currentTimeMillis);
        return true;
    }

    public final void l(boolean z) {
        ViewGroup.LayoutParams params = getParams();
        this.m = params;
        this.f.set(0.0f, 0.0f, params.width, this.e);
        this.n.b(z, this.h, this.f, this.c);
    }

    public void m() {
        if (this.i && !this.k) {
            this.k = true;
            this.i = false;
            r(new b(), 100.0f, 0.0f);
        }
    }

    public final void n(Context context) {
        View.inflate(context, R$layout.view_anim_share, this);
        this.a = (TextView) findViewById(R$id.tv_share);
        this.b = (ImageView) findViewById(R$id.iv_share);
        this.n = (AnimShareView) findViewById(R$id.share_view);
        this.a.setVisibility(4);
        this.e = jk1.b(context, 32);
        this.d = jk1.b(context, 32);
        float measureText = this.a.getPaint().measureText(this.a.getText().toString());
        int i = this.d;
        int i2 = this.e;
        this.g = measureText - (i - i2);
        this.h = i2 / 2.0f;
        this.f = new RectF();
    }

    public final boolean o() {
        int i = f381o;
        if (i == 2) {
            return false;
        }
        if (i == -1) {
            if (k()) {
                f381o = 1;
            } else {
                f381o = 0;
            }
        }
        if (f381o != 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    public void p(long j, long j2) {
        if (j2 - j < 10000 && o()) {
            f381o = 2;
            s();
        }
    }

    public void q() {
        this.a.setVisibility(8);
        this.l.removeCallbacksAndMessages(null);
        this.i = false;
        this.j = true;
        this.k = false;
        ViewGroup.LayoutParams params = getParams();
        params.width = this.d;
        setLayoutParams(params);
        l(false);
        ik3.b(this.b, R$drawable.ic_share, R$color.content_main);
    }

    public final void r(Animator.AnimatorListener animatorListener, float... fArr) {
        ViewGroup.LayoutParams params = getParams();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.addListener(animatorListener);
        ofFloat.addUpdateListener(new c(((this.d + this.g) * 1.0f) / 100.0f, params));
        ofFloat.setDuration(200L);
        ofFloat.start();
    }

    public final void s() {
        if (!this.i && !this.k) {
            this.k = true;
            this.j = false;
            r(new a(), 0.0f, 100.0f);
        }
    }

    public AnimShareLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Handler();
        n(context);
    }

    public AnimShareLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new Handler();
        n(context);
    }
}
