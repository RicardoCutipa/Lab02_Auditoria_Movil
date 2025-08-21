package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class wl1 implements es8 {
    public final LinearLayout a;
    public final Button b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public wl1(LinearLayout linearLayout, Button button, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.a = linearLayout;
        this.b = button;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    public static wl1 a(View view) {
        int i = R.id.continue_select;
        Button button = (Button) fs8.a(view, R.id.continue_select);
        if (button != null) {
            i = R.id.head_banner;
            ImageView imageView = (ImageView) fs8.a(view, R.id.head_banner);
            if (imageView != null) {
                i = R.id.not_now_btn;
                TextView textView = (TextView) fs8.a(view, R.id.not_now_btn);
                if (textView != null) {
                    i = R.id.subtitle;
                    TextView textView2 = (TextView) fs8.a(view, R.id.subtitle);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) fs8.a(view, R.id.title);
                        if (textView3 != null) {
                            return new wl1((LinearLayout) view, button, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static wl1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static wl1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.dialog_ensure_not_select_interests, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
