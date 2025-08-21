package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.views.CircleView;
/* loaded from: classes4.dex */
public final class xr3 implements es8 {
    public final ConstraintLayout a;
    public final CircleView b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public xr3(ConstraintLayout constraintLayout, CircleView circleView, TextView textView, ImageView imageView, TextView textView2) {
        this.a = constraintLayout;
        this.b = circleView;
        this.c = textView;
        this.d = imageView;
        this.e = textView2;
    }

    public static xr3 a(View view) {
        int i = R.id.share_bg_view;
        CircleView circleView = (CircleView) fs8.a(view, R.id.share_bg_view);
        if (circleView != null) {
            i = R.id.share_description;
            TextView textView = (TextView) fs8.a(view, R.id.share_description);
            if (textView != null) {
                i = R.id.share_icon_view;
                ImageView imageView = (ImageView) fs8.a(view, R.id.share_icon_view);
                if (imageView != null) {
                    i = R.id.share_title;
                    TextView textView2 = (TextView) fs8.a(view, R.id.share_title);
                    if (textView2 != null) {
                        return new xr3((ConstraintLayout) view, circleView, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static xr3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_myfiles_share, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
