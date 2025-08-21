package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$layout;
/* loaded from: classes4.dex */
public final class h29 implements es8 {
    public final LinearLayout a;
    public final AppCompatImageView b;
    public final TextView c;
    public final LinearLayout d;

    public h29(LinearLayout linearLayout, AppCompatImageView appCompatImageView, TextView textView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = appCompatImageView;
        this.c = textView;
        this.d = linearLayout2;
    }

    public static h29 a(View view) {
        int i = R$id.action_btn;
        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
        if (appCompatImageView != null) {
            i = R$id.action_text;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new h29(linearLayout, appCompatImageView, textView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h29 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.widget_select_all_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
