package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class vl1 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final Button c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public vl1(ConstraintLayout constraintLayout, ImageView imageView, Button button, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = button;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    public static vl1 a(View view) {
        int i = R.id.banner_bg;
        ImageView imageView = (ImageView) fs8.a(view, R.id.banner_bg);
        if (imageView != null) {
            i = R.id.btn_allow;
            Button button = (Button) fs8.a(view, R.id.btn_allow);
            if (button != null) {
                i = R.id.message;
                TextView textView = (TextView) fs8.a(view, R.id.message);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) fs8.a(view, R.id.title);
                    if (textView2 != null) {
                        i = R.id.tv_close;
                        TextView textView3 = (TextView) fs8.a(view, R.id.tv_close);
                        if (textView3 != null) {
                            return new vl1((ConstraintLayout) view, imageView, button, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static vl1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static vl1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.dialog_enable_general_push_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
