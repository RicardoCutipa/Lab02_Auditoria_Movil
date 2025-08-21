package o;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class qx8 extends wu4 implements View.OnClickListener, LifecycleImageView.a {
    public Card m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public LifecycleImageView f643o;
    public boolean p;
    public Long q;
    public Handler r;
    public qr7 s;
    public Runnable t;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!qx8.this.p) {
                pe3 k = qx8.this.j.k();
                if (k != null) {
                    long currentPosition = k.getCurrentPosition();
                    if (qx8.this.q == null) {
                        qx8.this.q = Long.valueOf(currentPosition);
                    }
                }
                qx8.this.l0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar != null && dVar.b != 0) {
                Object obj = dVar.d;
                if (obj instanceof Card) {
                    int i = dVar.a;
                    if ((i == 1069 || i == 1070) && ri0.J((Card) obj, qx8.this.m) && (dVar.e instanceof Card)) {
                        ((MixedListFragment) qx8.this.d.get()).o3().L(qx8.this.getBindingAdapterPosition(), (Card) dVar.e);
                    }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    public qx8(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.p = false;
        this.q = null;
        this.t = new a();
        this.r = new Handler(Looper.getMainLooper());
    }

    private void p0() {
        qr7 qr7Var = this.s;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.s.unsubscribe();
        }
    }

    public final void l0() {
        this.r.removeCallbacks(this.t);
        this.r.postDelayed(this.t, 500L);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        if (card != null && this.m != card) {
            this.m = card;
            String B = ri0.B(card);
            ((hi6) ((hi6) com.bumptech.glide.a.x((Fragment) this.d.get()).y(ri0.h(card, 20023)).f()).e0(R.drawable.svg_icon_default_avatar)).H0(this.f643o);
            this.n.setText(B);
            if (!TextUtils.equals("\u200b", B)) {
                this.n.setText(B);
            }
            l0();
        }
    }

    public String m0() {
        return ri0.h(this.m, 20024);
    }

    public String n0() {
        return ri0.h(this.m, 20041);
    }

    public final void o0() {
        p0();
        this.s = RxBus.d().c(1069, 1070).g(RxBus.f).s0(new b(), new c());
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
        o0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.creator_avatar) {
            if (id == R.id.video_title) {
                Fragment parentFragment = ((RxFragment) this.d.get()).getParentFragment();
                if (parentFragment instanceof he3) {
                    ((he3) parentFragment).A0();
                    return;
                }
                return;
            }
            return;
        }
        String h = ri0.h(this.m, 20043);
        Intent b2 = dq3.b(h);
        if (b2 != null) {
            b2.putExtra(IntentUtil.POS, Y(this.m));
            h = b2.toUri(1);
        }
        S(view.getContext(), this, this.m, h);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        p0();
        this.r.removeCallbacksAndMessages(null);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.n = (TextView) view.findViewById(R.id.video_title);
        LifecycleImageView lifecycleImageView = (LifecycleImageView) view.findViewById(R.id.creator_avatar);
        this.f643o = lifecycleImageView;
        lifecycleImageView.setObserver(this);
        this.f643o.setOnClickListener(this);
        this.n.setOnClickListener(this);
        if (((RxFragment) this.d.get()).getParentFragment() instanceof y93) {
            ((y93) ((RxFragment) this.d.get()).getParentFragment()).b2(view);
        }
    }
}
