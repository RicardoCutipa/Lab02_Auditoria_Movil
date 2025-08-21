package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class gr2 implements es8 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final FragmentContainerView c;
    public final ImageView d;
    public final ImageView e;

    public gr2(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FragmentContainerView fragmentContainerView, ImageView imageView, ImageView imageView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = fragmentContainerView;
        this.d = imageView;
        this.e = imageView2;
    }

    public static gr2 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.fragment_inner;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) fs8.a(view, R.id.fragment_inner);
        if (fragmentContainerView != null) {
            i = R.id.iv_pic;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_pic);
            if (imageView != null) {
                i = R.id.iv_top_shadow;
                ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_top_shadow);
                if (imageView2 != null) {
                    return new gr2(constraintLayout, constraintLayout, fragmentContainerView, imageView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static gr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static gr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_launch_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
