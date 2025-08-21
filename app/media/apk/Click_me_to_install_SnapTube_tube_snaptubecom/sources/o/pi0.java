package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class pi0 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final CardView c;
    public final TextView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;

    public pi0(ConstraintLayout constraintLayout, ImageView imageView, CardView cardView, TextView textView, ImageView imageView2, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = cardView;
        this.d = textView;
        this.e = imageView2;
        this.f = textView2;
        this.g = textView3;
    }

    public static pi0 a(View view) {
        int i = R.id.cover;
        ImageView imageView = (ImageView) fs8.a(view, R.id.cover);
        if (imageView != null) {
            i = R.id.cover_container;
            CardView cardView = (CardView) fs8.a(view, R.id.cover_container);
            if (cardView != null) {
                i = R.id.description;
                TextView textView = (TextView) fs8.a(view, R.id.description);
                if (textView != null) {
                    i = R.id.iv_select;
                    ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_select);
                    if (imageView2 != null) {
                        i = R.id.sub_title;
                        TextView textView2 = (TextView) fs8.a(view, R.id.sub_title);
                        if (textView2 != null) {
                            i = R.id.title;
                            TextView textView3 = (TextView) fs8.a(view, R.id.title);
                            if (textView3 != null) {
                                return new pi0((ConstraintLayout) view, imageView, cardView, textView, imageView2, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
