package o;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class jm8 extends YouTubeVideoCardViewHolder {
    public View R;
    public ImageView S;
    public final CardView T;
    public ma9 U;

    public jm8(RxFragment rxFragment, View view, vc3 vc3Var, ma9 ma9Var) {
        super(rxFragment, view, vc3Var);
        this.R = this.itemView.findViewById(R.id.playingDot);
        this.S = (ImageView) this.itemView.findViewById(R.id.ic_playing);
        this.T = (CardView) this.itemView.findViewById(R.id.cover_container);
        this.U = ma9Var;
        this.K = null;
        ImageView imageView = (ImageView) view.findViewById(R.id.background_playback);
        this.N = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o.im8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                jm8.this.Z1(view2);
            }
        });
        this.O = (ImageView) view.findViewById(R.id.cover);
        dh5.b(this.N, false);
    }

    public void Z1(View view) {
        R1();
    }

    public final void a2(boolean z) {
        int i;
        int i2;
        View view = this.itemView;
        if (z) {
            i = R.color.play_list_bg;
        } else {
            i = R.drawable.selector_card_background;
        }
        view.setBackgroundResource(i);
        View view2 = this.R;
        int i3 = 8;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view2.setVisibility(i2);
        ImageView imageView = this.S;
        if (z) {
            i3 = 0;
        }
        imageView.setVisibility(i3);
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        boolean z;
        super.m(card);
        String h = ri0.h(card, 20050);
        if (h != null && h.equals(this.U.g())) {
            z = true;
        } else {
            z = false;
        }
        a2(z);
        if (hc9.a(ri0.r(card, "music_video_type"))) {
            this.O.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.T.setCardBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        this.O.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.T.setCardBackgroundColor(0);
    }

    @Override // o.bw0
    public boolean r0() {
        return false;
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.kq4, o.bw0, o.xc3
    public void s(int i, final View view) {
        super.s(i, view);
        view.findViewById(R.id.action_text1).setOnClickListener(new View.OnClickListener() { // from class: o.hm8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                view.callOnClick();
            }
        });
    }
}
