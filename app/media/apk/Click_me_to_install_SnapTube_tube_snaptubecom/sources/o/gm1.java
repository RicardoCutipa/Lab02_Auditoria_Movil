package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
/* loaded from: classes4.dex */
public final class gm1 implements es8 {
    public final FrameLayout a;
    public final LottieAnimationView b;
    public final AppCompatTextView c;

    public gm1(FrameLayout frameLayout, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView) {
        this.a = frameLayout;
        this.b = lottieAnimationView;
        this.c = appCompatTextView;
    }

    public static gm1 a(View view) {
        int i = R$id.lottie_view_sending;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) fs8.a(view, i);
        if (lottieAnimationView != null) {
            i = R$id.tv_sending;
            AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, i);
            if (appCompatTextView != null) {
                return new gm1((FrameLayout) view, lottieAnimationView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static gm1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static gm1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.dialog_uploading, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
