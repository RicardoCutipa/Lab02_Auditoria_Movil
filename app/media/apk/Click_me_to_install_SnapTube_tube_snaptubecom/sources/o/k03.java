package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class k03 implements es8 {
    public final FrameLayout a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;

    public k03(FrameLayout frameLayout, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, ImageView imageView3) {
        this.a = frameLayout;
        this.b = textView;
        this.c = imageView;
        this.d = textView2;
        this.e = imageView2;
        this.f = textView3;
        this.g = textView4;
        this.h = imageView3;
    }

    public static k03 a(View view) {
        int i = R.id.call_to_action;
        TextView textView = (TextView) fs8.a(view, R.id.call_to_action);
        if (textView != null) {
            i = R.id.close;
            ImageView imageView = (ImageView) fs8.a(view, R.id.close);
            if (imageView != null) {
                i = R.id.count_down;
                TextView textView2 = (TextView) fs8.a(view, R.id.count_down);
                if (textView2 != null) {
                    i = R.id.icon;
                    ImageView imageView2 = (ImageView) fs8.a(view, R.id.icon);
                    if (imageView2 != null) {
                        i = R.id.message;
                        TextView textView3 = (TextView) fs8.a(view, R.id.message);
                        if (textView3 != null) {
                            i = R.id.title;
                            TextView textView4 = (TextView) fs8.a(view, R.id.title);
                            if (textView4 != null) {
                                i = R.id.top_background;
                                ImageView imageView3 = (ImageView) fs8.a(view, R.id.top_background);
                                if (imageView3 != null) {
                                    return new k03((FrameLayout) view, textView, imageView, textView2, imageView2, textView3, textView4, imageView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k03 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static k03 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.guide_downloader_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
