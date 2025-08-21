package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.CircleView;
/* loaded from: classes4.dex */
public final class hs3 implements es8 {
    public final View a;
    public final CircleView b;
    public final ImageView c;
    public final TextView d;

    public hs3(View view, CircleView circleView, ImageView imageView, TextView textView) {
        this.a = view;
        this.b = circleView;
        this.c = imageView;
        this.d = textView;
    }

    public static hs3 a(View view) {
        int i = R.id.share_bg_view;
        CircleView circleView = (CircleView) fs8.a(view, R.id.share_bg_view);
        if (circleView != null) {
            i = R.id.share_icon_view;
            ImageView imageView = (ImageView) fs8.a(view, R.id.share_icon_view);
            if (imageView != null) {
                i = R.id.share_name_tv;
                TextView textView = (TextView) fs8.a(view, R.id.share_name_tv);
                if (textView != null) {
                    return new hs3(view, circleView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static hs3 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.item_share_snaptube_view, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
