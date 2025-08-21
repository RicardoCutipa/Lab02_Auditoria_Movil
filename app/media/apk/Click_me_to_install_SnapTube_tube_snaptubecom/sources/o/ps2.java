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
public final class ps2 implements es8 {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public ps2(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.g = constraintLayout2;
        this.h = textView;
        this.i = textView2;
        this.j = textView3;
    }

    public static ps2 a(View view) {
        int i = R.id.fl_guide1;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fl_guide1);
        if (frameLayout != null) {
            i = R.id.fl_guide2;
            FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.fl_guide2);
            if (frameLayout2 != null) {
                i = R.id.iv_guide1;
                ImageView imageView = (ImageView) fs8.a(view, R.id.iv_guide1);
                if (imageView != null) {
                    i = R.id.iv_guide2;
                    ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_guide2);
                    if (imageView2 != null) {
                        i = R.id.iv_icon;
                        ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_icon);
                        if (imageView3 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R.id.tv_title;
                            TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                            if (textView != null) {
                                i = R.id.tv_title1;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_title1);
                                if (textView2 != null) {
                                    i = R.id.tv_title2;
                                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_title2);
                                    if (textView3 != null) {
                                        return new ps2(constraintLayout, frameLayout, frameLayout2, imageView, imageView2, imageView3, constraintLayout, textView, textView2, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ps2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ps2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_social_guide_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
