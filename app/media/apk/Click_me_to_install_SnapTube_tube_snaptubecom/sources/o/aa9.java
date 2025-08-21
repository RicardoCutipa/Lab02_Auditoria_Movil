package o;

import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class aa9 extends YouTubeVideoCardViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa9(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ImageView imageView = (ImageView) view.findViewById(R.id.background_playback);
        this.N = imageView;
        cr3.c(imageView);
        dh5.c(imageView, false, 2, null);
        this.O = (ImageView) view.findViewById(R.id.cover);
        ImageView imageView2 = this.N;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.z99
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    aa9.X1(aa9.this, view2);
                }
            });
        }
    }

    public static final void X1(aa9 aa9Var, View view) {
        cr3.f(aa9Var, "this$0");
        aa9Var.R1();
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        cr3.f(card, "card");
        super.m(card);
        xb9.a.a(card);
    }
}
