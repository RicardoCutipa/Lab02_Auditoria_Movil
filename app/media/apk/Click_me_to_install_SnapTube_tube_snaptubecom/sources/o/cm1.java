package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
/* loaded from: classes2.dex */
public final class cm1 implements es8 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final TextView d;
    public final DrawableCompatTextView e;
    public final TextView f;
    public final TextView g;

    public cm1(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, DrawableCompatTextView drawableCompatTextView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = textView;
        this.e = drawableCompatTextView;
        this.f = textView2;
        this.g = textView3;
    }

    public static cm1 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.iv_icon;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R$id.tv_allow;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R$id.tv_faq_link;
                DrawableCompatTextView drawableCompatTextView = (DrawableCompatTextView) fs8.a(view, i);
                if (drawableCompatTextView != null) {
                    i = R$id.tv_subtitle;
                    TextView textView2 = (TextView) fs8.a(view, i);
                    if (textView2 != null) {
                        i = R$id.tv_title;
                        TextView textView3 = (TextView) fs8.a(view, i);
                        if (textView3 != null) {
                            return new cm1(constraintLayout, constraintLayout, imageView, textView, drawableCompatTextView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static cm1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static cm1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.dialog_multiple_permission, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
