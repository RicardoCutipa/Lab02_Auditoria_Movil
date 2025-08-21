package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public final class gs3 implements es8 {
    public final ConstraintLayout a;
    public final CheckBox b;
    public final ShapeableImageView c;
    public final LinearLayout d;
    public final TextView e;

    public gs3(ConstraintLayout constraintLayout, CheckBox checkBox, ShapeableImageView shapeableImageView, LinearLayout linearLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = checkBox;
        this.c = shapeableImageView;
        this.d = linearLayout;
        this.e = textView;
    }

    public static gs3 a(View view) {
        int i = R$id.checkbox;
        CheckBox checkBox = (CheckBox) fs8.a(view, i);
        if (checkBox != null) {
            i = R$id.iv_photo;
            ShapeableImageView shapeableImageView = (ShapeableImageView) fs8.a(view, i);
            if (shapeableImageView != null) {
                i = R$id.layout_best;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                if (linearLayout != null) {
                    i = R$id.tv_best;
                    TextView textView = (TextView) fs8.a(view, i);
                    if (textView != null) {
                        return new gs3((ConstraintLayout) view, checkBox, shapeableImageView, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static gs3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.item_photo_similar_top, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
