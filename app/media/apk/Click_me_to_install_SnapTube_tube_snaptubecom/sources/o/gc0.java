package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class gc0 implements es8 {
    public final LinearLayout a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public gc0(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
    }

    public static gc0 a(View view) {
        int i = R.id.iv_select_indicator;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_select_indicator);
        if (imageView != null) {
            i = R.id.tv_option_item_divider;
            TextView textView = (TextView) fs8.a(view, R.id.tv_option_item_divider);
            if (textView != null) {
                i = R.id.tv_option_item_info;
                TextView textView2 = (TextView) fs8.a(view, R.id.tv_option_item_info);
                if (textView2 != null) {
                    i = R.id.tv_option_item_name;
                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_option_item_name);
                    if (textView3 != null) {
                        return new gc0((LinearLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
