package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class y04 implements es8 {
    public final View a;
    public final CheckBox b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public y04(View view, CheckBox checkBox, ImageView imageView, TextView textView, TextView textView2) {
        this.a = view;
        this.b = checkBox;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    public static y04 a(View view) {
        int i = R.id.cb_select;
        CheckBox checkBox = (CheckBox) fs8.a(view, R.id.cb_select);
        if (checkBox != null) {
            i = R.id.iv_icon;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_icon);
            if (imageView != null) {
                i = R.id.tv_content;
                TextView textView = (TextView) fs8.a(view, R.id.tv_content);
                if (textView != null) {
                    i = R.id.tv_title;
                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_title);
                    if (textView2 != null) {
                        return new y04(view, checkBox, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static y04 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.layout_format_item, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
