package o;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.ui.SubscribeView;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class ak0 extends bw0 implements LifecycleImageView.a {
    public qr7 A;
    public LifecycleImageView B;
    @Inject
    ih3 C;
    public Card D;
    public SubscribeView y;
    public View z;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ Card a;

        public a(Card card) {
            this.a = card;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vc3 U = ak0.this.U();
            if (U != null) {
                U.g0(view.getContext(), this.a, new Intent("phoenix.intent.action.SUBSCRIBE"));
            }
        }
    }

    /* loaded from: classes3.dex */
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
                    if ((i == 1069 || i == 1070) && ri0.J((Card) obj, ak0.this.D)) {
                        Object obj2 = dVar.e;
                        if (obj2 instanceof Card) {
                            ak0.this.m((Card) obj2);
                        }
                    }
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void t(ak0 ak0Var);
    }

    public ak0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        ((d) fb1.a(rxFragment.getContext())).t(this);
    }

    public final void a1() {
        b1();
        this.A = RxBus.d().c(1069, 1070).g(RxBus.f).s0(new b(), new c());
    }

    public final void b1() {
        qr7 qr7Var = this.A;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.A.unsubscribe();
        }
    }

    public final void d1() {
        boolean z;
        CardAnnotation c2 = ri0.c(this.D, 20040);
        boolean z2 = true;
        int i = 0;
        if (c2 != null && c2.intValue.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (c2 != null) {
            CardAnnotation c3 = ri0.c(this.D, 20055);
            z2 = (c3 == null || TextUtils.isEmpty(c3.stringValue)) ? false : false;
            SubscribeView subscribeView = this.y;
            if (!z2) {
                i = 8;
            }
            subscribeView.setVisibility(i);
            if (this.y.getVisibility() == 0) {
                this.y.e(z);
                return;
            }
            return;
        }
        this.y.setVisibility(8);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        this.D = card;
        d1();
        this.y.setOnClickListener(new a(card));
        CardAnnotation c2 = ri0.c(card, 20008);
        if (c2 == null || TextUtils.isEmpty(c2.stringValue)) {
            this.z.setVisibility(8);
        }
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
        a1();
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        b1();
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.y = (SubscribeView) view.findViewById(R$id.subscribe_text);
        this.z = view.findViewById(R$id.sub_title);
        LifecycleImageView lifecycleImageView = (LifecycleImageView) view.findViewById(R$id.round_icon);
        this.B = lifecycleImageView;
        if (lifecycleImageView != null) {
            lifecycleImageView.setObserver(this);
        }
    }
}
