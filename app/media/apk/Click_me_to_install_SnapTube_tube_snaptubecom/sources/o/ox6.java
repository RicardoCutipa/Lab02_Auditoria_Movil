package o;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.ui.SubscribeView;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewLifecycleGlide;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes4.dex */
public final class ox6 extends bw0 implements LifecycleImageView.a {
    public qr7 A;
    public SubscribeButton B;
    public LifecycleImageView C;
    public final gu4 y;
    public SubscribeView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox6(gu4 gu4Var, RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(gu4Var, PubnativeInsightCrashModel.ERROR_ADAPTER);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.y = gu4Var;
    }

    public static final void h1(ox6 ox6Var, RxBus.d dVar) {
        boolean z;
        cr3.f(ox6Var, "this$0");
        if (dVar != null) {
            Object obj = dVar.d;
            if (obj instanceof Card) {
                cr3.d(obj, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                if (ri0.J((Card) obj, ox6Var.r)) {
                    switch (dVar.a) {
                        case 1069:
                        case 1070:
                            Object obj2 = dVar.e;
                            if (obj2 instanceof Card) {
                                ox6Var.B = null;
                                cr3.d(obj2, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                                Card card = (Card) obj2;
                                if (dVar.b != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ox6Var.e1(card, z);
                                return;
                            }
                            return;
                        case 1071:
                            Object obj3 = dVar.e;
                            if (obj3 instanceof SubscribeButton) {
                                cr3.d(obj3, "null cannot be cast to non-null type com.snaptube.dataadapter.model.SubscribeButton");
                                ox6Var.B = (SubscribeButton) obj3;
                                Object obj4 = dVar.d;
                                cr3.d(obj4, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                                ox6Var.n1((Card) obj4, ox6Var.B);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            }
        }
    }

    public static final void i1(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    private final void l1() {
        qr7 qr7Var;
        qr7 qr7Var2 = this.A;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed() && (qr7Var = this.A) != null) {
            qr7Var.unsubscribe();
        }
    }

    public final boolean b1(String str) {
        ih3 r = PhoenixApplication.B().b().r();
        if (r != null && r.d()) {
            return false;
        }
        NavigationManager.h1(V(), str);
        return true;
    }

    public final void d1(Card card) {
        lr7.d(V(), new Intent("phoenix.intent.action.SUBSCRIBE"), card);
    }

    public final void e1(Card card, boolean z) {
        Card build;
        if (card.cardId.intValue() == this.r.cardId.intValue()) {
            build = card;
        } else {
            SubscribeButton subscribeButton = (SubscribeButton) ri0.t(this.r, 20055, SubscribeButton.class);
            SubscribeButton subscribeButton2 = (SubscribeButton) ri0.t(card, 20055, SubscribeButton.class);
            if (subscribeButton != null && subscribeButton2 != null) {
                subscribeButton.setSubscribed(subscribeButton2.isSubscribed());
            }
            Card.Builder newBuilder = this.r.newBuilder();
            newBuilder.annotation.remove(ri0.c(this.r, 20055));
            newBuilder.annotation.remove(ri0.c(this.r, 20040));
            newBuilder.annotation.add(ei0.s(20055, d79.T1(subscribeButton)));
            newBuilder.annotation.add(ei0.o(20040, ri0.f(card, 20040)));
            build = newBuilder.build();
        }
        this.r = build;
        if (z) {
            m1();
            if (card.cardId.intValue() == this.r.cardId.intValue() && ri0.J(card, this.r)) {
                f1();
                return;
            }
            return;
        }
        m(build);
    }

    public final void f1() {
        Intent intent = new Intent("remove_search_cache");
        intent.putExtra("query", ri0.h(this.r, 20051));
        q54.b(V()).d(intent);
    }

    public final void g1() {
        if (ri0.t(this.r, 20055, SubscribeButton.class) == null) {
            return;
        }
        l1();
        this.A = RxBus.d().c(1071, 1069, 1070).g(RxBus.f).s0(new w3() { // from class: o.mx6
            @Override // o.w3
            public final void call(Object obj) {
                ox6.h1(ox6.this, (RxBus.d) obj);
            }
        }, new w3() { // from class: o.nx6
            @Override // o.w3
            public final void call(Object obj) {
                ox6.i1((Throwable) obj);
            }
        });
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        LifecycleImageView lifecycleImageView;
        super.m(card);
        SubscribeButton subscribeButton = this.B;
        if (subscribeButton == null) {
            subscribeButton = (SubscribeButton) ri0.t(card, 20055, SubscribeButton.class);
        }
        cr3.c(card);
        n1(card, subscribeButton);
        String h = ri0.h(card, 20026);
        if ((h == null || h.length() == 0) && (lifecycleImageView = this.C) != null) {
            lifecycleImageView.setVisibility(0);
            RxFragment rxFragment = (RxFragment) this.d.get();
            if (rxFragment != null) {
                ViewLifecycleGlide.a aVar = ViewLifecycleGlide.a;
                cr3.e(rxFragment, "it1");
                ((hi6) aVar.a(rxFragment).w(Integer.valueOf((int) R.drawable.svg_icon_default_avatar)).f()).H0(lifecycleImageView);
            }
        }
    }

    public final void m1() {
        List t = this.y.t();
        int adapterPosition = getAdapterPosition();
        if (adapterPosition != -1) {
            t.set(adapterPosition, this.r);
        }
        int size = t.size();
        for (int i = 0; i < size; i++) {
            Card card = (Card) t.get(i);
            if (card != this.r && ri0.t(card, 20055, SubscribeButton.class) != null && ri0.J(card, this.r)) {
                Card.Builder newBuilder = card.newBuilder();
                newBuilder.annotation.remove(ri0.c(card, 20055));
                newBuilder.annotation.remove(ri0.c(card, 20040));
                newBuilder.annotation.add(ei0.s(20055, ri0.h(this.r, 20055)));
                newBuilder.annotation.add(ei0.o(20040, ri0.f(this.r, 20040)));
                t.set(i, newBuilder.build());
            }
        }
    }

    public final void n1(Card card, SubscribeButton subscribeButton) {
        ih3 ih3Var;
        if (subscribeButton == null) {
            com.snaptube.premium.app.d b = PhoenixApplication.B().b();
            if (b != null) {
                ih3Var = b.r();
            } else {
                ih3Var = null;
            }
            if (ih3Var != null && ih3Var.d()) {
                SubscribeView subscribeView = this.z;
                if (subscribeView != null) {
                    subscribeView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (subscribeButton != null && !subscribeButton.isEnabled()) {
            SubscribeView subscribeView2 = this.z;
            if (subscribeView2 != null) {
                subscribeView2.setVisibility(8);
            }
        } else {
            SubscribeView subscribeView3 = this.z;
            if (subscribeView3 != null) {
                subscribeView3.setVisibility(0);
            }
        }
        if (subscribeButton != null && subscribeButton.isSubscribed()) {
            SubscribeView subscribeView4 = this.z;
            if (subscribeView4 != null) {
                subscribeView4.e(true);
                return;
            }
            return;
        }
        SubscribeView subscribeView5 = this.z;
        if (subscribeView5 != null) {
            subscribeView5.e(false);
        }
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
        g1();
    }

    @Override // o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null && view.getId() == R.id.subscribe_layout) {
            if (!b1("search_all_subscribe")) {
                Card card = this.r;
                cr3.e(card, "card");
                d1(card);
                return;
            }
            return;
        }
        super.onClick(view);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        l1();
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        SubscribeView subscribeView;
        super.s(i, view);
        if (view != null) {
            subscribeView = (SubscribeView) view.findViewById(R.id.subscribe_layout);
        } else {
            subscribeView = null;
        }
        this.z = subscribeView;
        if (subscribeView != null) {
            subscribeView.setOnClickListener(this);
        }
        cr3.c(view);
        LifecycleImageView lifecycleImageView = (LifecycleImageView) view.findViewById(R.id.round_icon);
        this.C = lifecycleImageView;
        if (lifecycleImageView != null) {
            lifecycleImageView.setObserver(this);
        }
    }
}
