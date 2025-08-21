package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.view.SpectrumView;
/* loaded from: classes4.dex */
public final class tr3 implements es8 {
    public final ConstraintLayout a;
    public final ShapeableImageView b;
    public final View c;
    public final SpectrumView d;
    public final TextView e;

    public tr3(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, View view, SpectrumView spectrumView, TextView textView) {
        this.a = constraintLayout;
        this.b = shapeableImageView;
        this.c = view;
        this.d = spectrumView;
        this.e = textView;
    }

    public static tr3 a(View view) {
        int i = R.id.iv_cover;
        ShapeableImageView shapeableImageView = (ShapeableImageView) fs8.a(view, R.id.iv_cover);
        if (shapeableImageView != null) {
            i = R.id.mask;
            View a = fs8.a(view, R.id.mask);
            if (a != null) {
                i = R.id.spectrum_view;
                SpectrumView spectrumView = (SpectrumView) fs8.a(view, R.id.spectrum_view);
                if (spectrumView != null) {
                    i = R.id.tv_title;
                    TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                    if (textView != null) {
                        return new tr3((ConstraintLayout) view, shapeableImageView, a, spectrumView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static tr3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_local_play_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
