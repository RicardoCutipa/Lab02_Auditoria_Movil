package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class sz6 implements es8 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final AppCompatImageView c;
    public final AppCompatTextView d;
    public final AppCompatTextView e;

    public sz6(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = appCompatImageView;
        this.d = appCompatTextView;
        this.e = appCompatTextView2;
    }

    public static sz6 a(View view) {
        int i = R.id.cl_login;
        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.cl_login);
        if (constraintLayout != null) {
            i = R.id.iv_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.iv_icon);
            if (appCompatImageView != null) {
                i = R.id.tv_login_text;
                AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, R.id.tv_login_text);
                if (appCompatTextView != null) {
                    i = R.id.tv_tips;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) fs8.a(view, R.id.tv_tips);
                    if (appCompatTextView2 != null) {
                        return new sz6((ConstraintLayout) view, constraintLayout, appCompatImageView, appCompatTextView, appCompatTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static sz6 b(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.search_site_login_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
