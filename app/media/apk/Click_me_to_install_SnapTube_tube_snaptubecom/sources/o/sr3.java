package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class sr3 implements es8 {
    public final LinearLayout a;
    public final ImageView b;
    public final TextView c;

    public sr3(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static sr3 a(View view) {
        int i = R.id.iv_cover;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_cover);
        if (imageView != null) {
            i = R.id.tv_title;
            TextView textView = (TextView) fs8.a(view, R.id.tv_title);
            if (textView != null) {
                return new sr3((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static sr3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_guide3, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
