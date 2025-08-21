package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.recyclerview.CardRecyclerView;
/* loaded from: classes4.dex */
public final class ns8 implements es8 {
    public final View a;
    public final View b;
    public final CardRecyclerView c;
    public final ProgressBar d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;

    public ns8(View view, View view2, CardRecyclerView cardRecyclerView, ProgressBar progressBar, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4) {
        this.a = view;
        this.b = view2;
        this.c = cardRecyclerView;
        this.d = progressBar;
        this.e = textView;
        this.f = textView2;
        this.g = imageView;
        this.h = textView3;
        this.i = textView4;
    }

    public static ns8 a(View view) {
        int i = R.id.click_view;
        View a = fs8.a(view, R.id.click_view);
        if (a != null) {
            i = R.id.cover_container;
            CardRecyclerView cardRecyclerView = (CardRecyclerView) fs8.a(view, R.id.cover_container);
            if (cardRecyclerView != null) {
                i = R.id.download_progress;
                ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.download_progress);
                if (progressBar != null) {
                    i = R.id.download_size;
                    TextView textView = (TextView) fs8.a(view, R.id.download_size);
                    if (textView != null) {
                        i = R.id.download_speed;
                        TextView textView2 = (TextView) fs8.a(view, R.id.download_speed);
                        if (textView2 != null) {
                            i = R.id.right_arrow;
                            ImageView imageView = (ImageView) fs8.a(view, R.id.right_arrow);
                            if (imageView != null) {
                                i = R.id.title;
                                TextView textView3 = (TextView) fs8.a(view, R.id.title);
                                if (textView3 != null) {
                                    i = R.id.title_bar;
                                    TextView textView4 = (TextView) fs8.a(view, R.id.title_bar);
                                    if (textView4 != null) {
                                        return new ns8(view, a, cardRecyclerView, progressBar, textView, textView2, imageView, textView3, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ns8 c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.view_downloading_header, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }

    public View b() {
        return this.a;
    }
}
