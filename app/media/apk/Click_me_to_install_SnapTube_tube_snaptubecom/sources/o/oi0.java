package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class oi0 implements es8 {
    public final CardView a;
    public final ImageView b;
    public final CardView c;

    public oi0(CardView cardView, ImageView imageView, CardView cardView2) {
        this.a = cardView;
        this.b = imageView;
        this.c = cardView2;
    }

    public static oi0 a(View view) {
        ImageView imageView = (ImageView) fs8.a(view, R.id.cover);
        if (imageView != null) {
            CardView cardView = (CardView) view;
            return new oi0(cardView, imageView, cardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.cover)));
    }

    public static oi0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static oi0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.card_search_facebook_post_cover_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public CardView b() {
        return this.a;
    }
}
