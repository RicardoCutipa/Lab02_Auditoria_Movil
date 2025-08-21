package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class hr2 implements es8 {
    public final FrameLayout a;
    public final ImageView b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    public hr2(FrameLayout frameLayout, ImageView imageView, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = view;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
    }

    public static hr2 a(View view) {
        int i = R.id.iv_image;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_image);
        if (imageView != null) {
            i = R.id.top_drag_bar;
            View a = fs8.a(view, R.id.top_drag_bar);
            if (a != null) {
                i = R.id.tv_content;
                TextView textView = (TextView) fs8.a(view, R.id.tv_content);
                if (textView != null) {
                    i = R.id.tv_negative;
                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_negative);
                    if (textView2 != null) {
                        i = R.id.tv_positive;
                        TextView textView3 = (TextView) fs8.a(view, R.id.tv_positive);
                        if (textView3 != null) {
                            i = R.id.tv_title;
                            TextView textView4 = (TextView) fs8.a(view, R.id.tv_title);
                            if (textView4 != null) {
                                return new hr2((FrameLayout) view, imageView, a, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static hr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static hr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_launch_social_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
