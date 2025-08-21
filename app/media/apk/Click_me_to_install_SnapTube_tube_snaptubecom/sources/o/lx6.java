package o;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class lx6 extends bw0 {
    public ImageView A;
    public ImageView y;
    public ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public static final void a1(lx6 lx6Var, View view, View view2) {
        String str;
        cr3.f(lx6Var, "this$0");
        Card card = lx6Var.r;
        if (card != null) {
            str = card.action;
        } else {
            str = null;
        }
        if (str != null && !wq7.A(str)) {
            Context context = view.getContext();
            Card card2 = lx6Var.r;
            lx6Var.S(context, lx6Var, card2, card2.action);
            mi0.g(lx6Var.r, lx6Var.h, 0L, lx6Var.getAdapterPosition(), lx6Var.Y(lx6Var.r));
        }
    }

    public final void b1(ImageView imageView, String str, int i) {
        ImageLoaderWrapper.c().d(W()).o(str).a(true).j(i).g(imageView);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        int k = ri0.k(getLayoutPosition());
        if (this.y != null) {
            String h = ri0.h(card, 20098);
            ImageView imageView = this.y;
            cr3.c(imageView);
            b1(imageView, h, k);
        }
        if (this.z != null) {
            String h2 = ri0.h(card, 20099);
            ImageView imageView2 = this.z;
            cr3.c(imageView2);
            b1(imageView2, h2, k);
        }
        if (this.A != null) {
            String h3 = ri0.h(card, 20100);
            ImageView imageView3 = this.A;
            cr3.c(imageView3);
            b1(imageView3, h3, k);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, final View view) {
        ImageView imageView;
        ImageView imageView2;
        super.s(i, view);
        ImageView imageView3 = null;
        if (view != null) {
            imageView = (ImageView) view.findViewById(R$id.iv_left);
        } else {
            imageView = null;
        }
        this.y = imageView;
        if (view != null) {
            imageView2 = (ImageView) view.findViewById(R$id.iv_right_top);
        } else {
            imageView2 = null;
        }
        this.z = imageView2;
        if (view != null) {
            imageView3 = (ImageView) view.findViewById(R$id.iv_right_bottom);
        }
        this.A = imageView3;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.kx6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    lx6.a1(lx6.this, view, view2);
                }
            });
        }
    }
}
