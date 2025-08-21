package o;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
/* loaded from: classes4.dex */
public class b89 extends YouTubeVideoCardViewHolder {
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public b89(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.N = (ImageView) view.findViewById(R.id.background_playback);
        this.O = (ImageView) view.findViewById(R.id.cover);
        this.N.setOnClickListener(new View.OnClickListener() { // from class: o.a89
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b89.this.X1(view2);
            }
        });
        dh5.b(this.N, false);
    }

    @Override // o.bw0
    public boolean E0() {
        return true;
    }

    public final /* synthetic */ void X1(View view) {
        R1();
    }
}
