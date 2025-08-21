package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class v6 implements es8 {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final TextView d;

    public v6(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = textView;
    }

    public static v6 a(View view) {
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fragment_container);
        if (frameLayout != null) {
            i = R.id.iv_st;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_st);
            if (imageView != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                if (textView != null) {
                    return new v6((ConstraintLayout) view, frameLayout, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static v6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static v6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_social_guide_ad, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
