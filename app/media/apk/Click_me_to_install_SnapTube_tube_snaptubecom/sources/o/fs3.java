package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public final class fs3 implements es8 {
    public final ConstraintLayout a;
    public final CheckBox b;
    public final ShapeableImageView c;

    public fs3(ConstraintLayout constraintLayout, CheckBox checkBox, ShapeableImageView shapeableImageView) {
        this.a = constraintLayout;
        this.b = checkBox;
        this.c = shapeableImageView;
    }

    public static fs3 a(View view) {
        int i = R$id.cb_bottom;
        CheckBox checkBox = (CheckBox) fs8.a(view, i);
        if (checkBox != null) {
            i = R$id.iv_photo_bottom;
            ShapeableImageView shapeableImageView = (ShapeableImageView) fs8.a(view, i);
            if (shapeableImageView != null) {
                return new fs3((ConstraintLayout) view, checkBox, shapeableImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static fs3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.item_photo_similar_bottom, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
