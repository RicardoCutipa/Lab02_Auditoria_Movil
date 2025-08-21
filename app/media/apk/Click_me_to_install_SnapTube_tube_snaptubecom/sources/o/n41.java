package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import java.util.List;
/* loaded from: classes4.dex */
public final class n41 implements View.OnAttachStateChangeListener, Runnable {
    public static final Interpolator m = new LinearInterpolator();
    public final String a;
    public final Context b;
    public final ViewGroup c;
    public final MixedListFragment d;
    public ViewGroup e;
    public ValueAnimator f;
    public ValueAnimator g;
    public int h;
    public long i;
    public boolean j;
    public int k;
    public final RecyclerView.p l;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n41.this.n();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            n41.this.e.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes4.dex */
    public class c extends AnimatorListenerAdapter {
        public boolean a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.a) {
                n41.this.g();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d extends RecyclerView.v {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v, androidx.recyclerview.widget.RecyclerView.p
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                n41.this.m();
            }
            return super.c(recyclerView, motionEvent);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            n41.this.e.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes4.dex */
    public class f extends AnimatorListenerAdapter {
        public boolean a = false;

        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup;
            super.onAnimationEnd(animator);
            if (!this.a && (viewGroup = (ViewGroup) n41.this.e.getParent()) != null) {
                viewGroup.removeView(n41.this.e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class g {
        public final String a;
        public final MixedListFragment b;
        public long c;
        public int d;
        public FrameLayout e;
        public boolean f;
        public int g;

        public g e(FrameLayout frameLayout) {
            this.e = frameLayout;
            return this;
        }

        public n41 f() {
            n41 n41Var = new n41(this.b, this.e, this.a);
            n41Var.f(this);
            return n41Var;
        }

        public g(MixedListFragment mixedListFragment, String str) {
            this.f = true;
            this.g = 0;
            this.b = mixedListFragment;
            this.a = str;
        }
    }

    public static boolean k(MixedListFragment mixedListFragment, int i, int i2) {
        String string;
        if (i2 != 0) {
            return false;
        }
        View view = mixedListFragment.getView();
        if (!(view instanceof FrameLayout)) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("Only show in FrameLayout"));
            return false;
        }
        if (i > 0) {
            string = mixedListFragment.getResources().getQuantityString(R.plurals.top_feed_flash, i, Integer.valueOf(i));
        } else {
            string = mixedListFragment.getString(R.string.not_updates_yet);
        }
        new g(mixedListFragment, string).e((FrameLayout) view).f().j();
        return true;
    }

    public static boolean l(MixedListFragment mixedListFragment, List list, int i) {
        if (list != null && !list.isEmpty()) {
            return k(mixedListFragment, list.size(), i);
        }
        return false;
    }

    public final void f(g gVar) {
        if (gVar.d > 0) {
            this.h = gVar.d;
        }
        if (gVar.c > 0) {
            this.i = gVar.c;
        }
        this.j = gVar.f;
        this.k = gVar.g;
    }

    public final void g() {
        this.e.postDelayed(this, this.i);
    }

    public final void h() {
        RecyclerView w3 = this.d.w3();
        if (w3 == null) {
            return;
        }
        w3.removeOnItemTouchListener(this.l);
    }

    public final void i() {
        RecyclerView w3 = this.d.w3();
        if (w3 == null) {
            return;
        }
        w3.addOnItemTouchListener(this.l);
    }

    public void j() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.b).inflate(this.h, this.c, false);
        this.e = viewGroup;
        ((TextView) viewGroup.findViewById(R.id.message)).setText(this.a);
        this.e.addOnAttachStateChangeListener(this);
        this.e.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.k;
        this.c.addView(this.e, layoutParams);
    }

    public final void m() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), 0.0f);
        this.g = ofFloat;
        ofFloat.setInterpolator(m);
        this.g.setDuration(150L);
        this.g.addUpdateListener(new e());
        this.g.addListener(new f());
        this.g.start();
    }

    public final void n() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        int i = -this.e.getMeasuredHeight();
        this.e.setTranslationY(i);
        this.e.setVisibility(0);
        ValueAnimator ofInt = ValueAnimator.ofInt(i, 0);
        this.f = ofInt;
        ofInt.setInterpolator(m);
        this.f.setDuration(150L);
        this.f.addUpdateListener(new b());
        this.f.addListener(new c());
        this.f.start();
        if (this.j) {
            i();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.e.post(new a());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f.cancel();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.g.cancel();
        }
        h();
        this.e.removeCallbacks(this);
        this.e.removeOnAttachStateChangeListener(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m();
    }

    public n41(MixedListFragment mixedListFragment, FrameLayout frameLayout, String str) {
        this.h = R.layout.view_content_update_tips;
        this.i = 1000L;
        this.l = new d();
        this.a = str;
        this.c = frameLayout;
        this.d = mixedListFragment;
        this.b = mixedListFragment.getContext();
    }
}
