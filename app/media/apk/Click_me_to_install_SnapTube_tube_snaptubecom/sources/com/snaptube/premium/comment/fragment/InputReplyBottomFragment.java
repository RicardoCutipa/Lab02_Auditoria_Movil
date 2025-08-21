package com.snaptube.premium.comment.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.model.ActionResult;
import com.snaptube.dataadapter.model.Comment;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.youtube.a;
import com.snaptube.ui.anim.ViewAnimator;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import o.d79;
import o.ij;
import o.q18;
/* loaded from: classes4.dex */
public class InputReplyBottomFragment extends BaseFragment {
    public Card g;
    public int h;
    public boolean i;
    public View j;
    public View k;
    public View l;
    public com.snaptube.premium.fragment.youtube.a n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f425o;
    public boolean f = false;
    public boolean m = true;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputReplyBottomFragment.this.W2();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InputReplyBottomFragment.this.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ViewTreeObserver.OnPreDrawListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            InputReplyBottomFragment.this.j.getViewTreeObserver().removeOnPreDrawListener(this);
            InputReplyBottomFragment.this.d3();
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements a.f {
        public d() {
        }

        @Override // com.snaptube.premium.fragment.youtube.a.f
        public void a(ActionResult actionResult) {
            Card f0;
            if (InputReplyBottomFragment.this.h == 1) {
                f0 = d79.s0((Comment) actionResult.getContent());
            } else {
                f0 = d79.f0((Comment) actionResult.getContent(), true);
            }
            RxBus.d().i(new RxBus.d(1074, InputReplyBottomFragment.this.h, -1, f0));
            if (InputReplyBottomFragment.this.n != null) {
                InputReplyBottomFragment.this.n.l();
            }
            InputReplyBottomFragment.this.W2();
        }

        @Override // com.snaptube.premium.fragment.youtube.a.f
        public void b() {
            if (InputReplyBottomFragment.this.n != null) {
                InputReplyBottomFragment.this.n.l();
            }
            InputReplyBottomFragment.this.W2();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            InputReplyBottomFragment.this.n.y(20L);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            InputReplyBottomFragment.this.n.l();
            InputReplyBottomFragment.this.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;

        public g(int i) {
            this.a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            InputReplyBottomFragment.this.k.setTranslationY(this.a * (1.0f - floatValue));
            InputReplyBottomFragment.this.l.setAlpha(floatValue);
        }
    }

    /* loaded from: classes4.dex */
    public class h extends AnimatorListenerAdapter {
        public h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            InputReplyBottomFragment.this.f425o = false;
            InputReplyBottomFragment.this.n.w();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (InputReplyBottomFragment.this.m) {
                InputReplyBottomFragment.this.m = false;
                if (InputReplyBottomFragment.this.n != null) {
                    InputReplyBottomFragment.this.n.y(-1L);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class i implements ij {
        public i() {
        }

        @Override // o.ij
        public void onStop() {
            InputReplyBottomFragment.this.f425o = false;
            InputReplyBottomFragment.this.V2(true);
        }
    }

    private void X2() {
        this.l.setAlpha(0.0f);
        this.l.setOnClickListener(new b());
        this.j.getViewTreeObserver().addOnPreDrawListener(new c());
        this.n = new com.snaptube.premium.fragment.youtube.a(getContext(), this.g, new d(), this.h, this.i);
    }

    public void V2(boolean z) {
        if (this.f) {
            return;
        }
        this.f = true;
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        beginTransaction.remove(this);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public final void W2() {
        if (this.f425o) {
            return;
        }
        this.f425o = true;
        ViewAnimator.i(this.k).w(this.k.getHeight()).c(this.l).b(0.0f).m(new i()).f(200L).r();
    }

    public void Y2(Card card) {
        this.g = card;
    }

    public void Z2(boolean z) {
        this.i = z;
    }

    public void a3(int i2) {
        this.h = i2;
    }

    public void b3(int i2, FragmentManager fragmentManager, String str, Card card, int i3, boolean z) {
        this.f = false;
        Y2(card);
        a3(i3);
        Z2(z);
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        beginTransaction.add(i2, this, str);
        beginTransaction.commitNowAllowingStateLoss();
    }

    public final boolean c3() {
        com.snaptube.premium.fragment.youtube.a aVar = this.n;
        if (aVar == null || !aVar.o()) {
            return false;
        }
        new c.e(getContext()).m(R.string.tip_reply_discard_title).c(false).k(R.string.tip_reply_discard_comfirm, new f()).h(R.string.tip_reply_discard_cancel, new e()).p();
        return true;
    }

    public final void d3() {
        if (this.f425o) {
            return;
        }
        this.f425o = true;
        int height = this.k.getHeight();
        this.k.setTranslationY(height);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g(height));
        ofFloat.addListener(new h());
        ofFloat.setDuration(200L);
        ofFloat.start();
    }

    public void dismiss() {
        com.snaptube.premium.fragment.youtube.a aVar = this.n;
        if (aVar != null) {
            aVar.k();
        }
        if (c3()) {
            return;
        }
        q18.a.postDelayed(new a(), 100L);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = false;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ytb_replies_input, viewGroup, false);
        this.j = inflate;
        this.l = inflate.findViewById(R.id.touch_outside);
        this.k = this.j.findViewById(R.id.rl_outside_view);
        X2();
        return this.j;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.n.q(this.j);
    }
}
