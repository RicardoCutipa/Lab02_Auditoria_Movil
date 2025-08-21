package o;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YtbVideoAnimViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class gc9 extends YtbVideoAnimViewHolder {
    public final ImageView R;

    public gc9(@Nullable RxFragment rxFragment, @Nullable View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        ImageView imageView;
        if (view != null) {
            imageView = (ImageView) view.findViewById(R.id.action_btn);
        } else {
            imageView = null;
        }
        this.R = imageView;
    }

    public static final void Z1(gc9 gc9Var, Card card, View view) {
        cr3.f(gc9Var, "this$0");
        gc9Var.S(gc9Var.V(), gc9Var, card, ri0.d(card, 30006));
    }

    @Override // o.wu4
    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        Intent b;
        if (str == null || str.length() == 0 || (b = dq3.b(str)) == null) {
            return false;
        }
        if (cr3.a("snaptube.intent.action.DOWNLOAD_ALL", b.getAction())) {
            b.putExtra("from", Z());
        }
        return R(context, wu4Var, card, b);
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(final Card card) {
        int i;
        super.m(card);
        ImageView imageView = this.R;
        if (imageView != null) {
            if (hb9.p(V())) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        ImageView imageView2 = this.R;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.fc9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gc9.Z1(gc9.this, card, view);
                }
            });
        }
    }
}
