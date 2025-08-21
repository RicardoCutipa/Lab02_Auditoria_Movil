package o;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
/* loaded from: classes4.dex */
public class l89 extends YouTubeVideoCardViewHolder {
    public boolean R;

    public l89(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.R = false;
        this.N = (ImageView) view.findViewById(R.id.background_playback);
        this.O = (ImageView) view.findViewById(R.id.cover);
        dh5.b(this.N, false);
        this.N.setOnClickListener(new View.OnClickListener() { // from class: o.j89
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                l89.this.Z1(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        R1();
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder
    public int E1() {
        return super.E1();
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder
    public int G1() {
        return super.G1();
    }

    public final /* synthetic */ dd8 a2(f70 f70Var) {
        f70Var.c((j24) this.d.get());
        return null;
    }

    public void b2(boolean z) {
        this.R = z;
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        if (!this.R) {
            super.o(activity, imageView, view, str, bitmap, f70Var);
        } else {
            ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: o.k89
                @Override // o.tu2
                public final Object invoke() {
                    dd8 a2;
                    a2 = l89.this.a2(f70Var);
                    return a2;
                }
            });
        }
    }

    @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder, o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        boolean z;
        super.s(i, view);
        View findViewById = view.findViewById(R.id.action_text1);
        if (findViewById != null) {
            if (i != 1204) {
                z = true;
            } else {
                z = false;
            }
            findViewById.setClickable(z);
        }
    }
}
