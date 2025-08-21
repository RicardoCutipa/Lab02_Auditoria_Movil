package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ks3 implements es8 {
    public final RelativeLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;

    public ks3(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, TextView textView) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
    }

    public static ks3 a(View view) {
        int i = R.id.iv_icon;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_icon);
        if (imageView != null) {
            i = R.id.iv_right_icon;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_right_icon);
            if (imageView2 != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                if (textView != null) {
                    return new ks3((RelativeLayout) view, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ks3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ks3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_social_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public RelativeLayout b() {
        return this.a;
    }
}
