package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.snaptube.exoplayer.R$id;
import com.snaptube.exoplayer.R$layout;
/* loaded from: classes3.dex */
public final class yd2 implements es8 {
    public final View a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;
    public final AppCompatImageView d;
    public final LinearLayout e;
    public final TextView f;

    public yd2(View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LinearLayout linearLayout, TextView textView) {
        this.a = view;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
        this.d = appCompatImageView3;
        this.e = linearLayout;
        this.f = textView;
    }

    public static yd2 a(View view) {
        int i = R$id.icon_1;
        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
        if (appCompatImageView != null) {
            i = R$id.icon_2;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) fs8.a(view, i);
            if (appCompatImageView2 != null) {
                i = R$id.icon_3;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) fs8.a(view, i);
                if (appCompatImageView3 != null) {
                    i = R$id.triangle_container;
                    LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                    if (linearLayout != null) {
                        i = R$id.tv_seconds;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null) {
                            return new yd2(view, appCompatImageView, appCompatImageView2, appCompatImageView3, linearLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static yd2 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R$layout.fast_seek_animation_view, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
