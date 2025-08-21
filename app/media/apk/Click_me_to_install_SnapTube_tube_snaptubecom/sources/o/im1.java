package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class im1 implements es8 {
    public final ConstraintLayout a;
    public final TextView b;
    public final ConstraintLayout c;
    public final ImageView d;

    public im1(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ImageView imageView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = constraintLayout2;
        this.d = imageView;
    }

    public static im1 a(View view) {
        int i = R.id.et_input_message;
        TextView textView = (TextView) fs8.a(view, R.id.et_input_message);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            ImageView imageView = (ImageView) fs8.a(view, R.id.source_icon);
            if (imageView != null) {
                return new im1(constraintLayout, textView, constraintLayout, imageView);
            }
            i = R.id.source_icon;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
