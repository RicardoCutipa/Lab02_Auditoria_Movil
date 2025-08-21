package o;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class cr4 implements es8 {
    public final View a;
    public final CheckBox b;
    public final ImageView c;
    public final TextView d;

    public cr4(View view, CheckBox checkBox, ImageView imageView, TextView textView) {
        this.a = view;
        this.b = checkBox;
        this.c = imageView;
        this.d = textView;
    }

    public static cr4 a(View view) {
        int i = R.id.cb_selected;
        CheckBox checkBox = (CheckBox) fs8.a(view, R.id.cb_selected);
        if (checkBox != null) {
            i = R.id.iv_icon;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_icon);
            if (imageView != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                if (textView != null) {
                    return new cr4(view, checkBox, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
