package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class wr3 implements es8 {
    public final CardView a;
    public final CardView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;

    public wr3(CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        this.a = cardView;
        this.b = cardView2;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = textView;
        this.g = textView2;
    }

    public static wr3 a(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.iv_download;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_download);
        if (imageView != null) {
            i = R.id.iv_drawable;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_drawable);
            if (imageView2 != null) {
                i = R.id.iv_mask;
                ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_mask);
                if (imageView3 != null) {
                    i = R.id.tv_subtitle;
                    TextView textView = (TextView) fs8.a(view, R.id.tv_subtitle);
                    if (textView != null) {
                        i = R.id.tv_title;
                        TextView textView2 = (TextView) fs8.a(view, R.id.tv_title);
                        if (textView2 != null) {
                            return new wr3(cardView, cardView, imageView, imageView2, imageView3, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static wr3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_more_social_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public CardView b() {
        return this.a;
    }
}
