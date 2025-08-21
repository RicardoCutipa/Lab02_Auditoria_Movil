package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class g14 implements es8 {
    public final ConstraintLayout a;
    public final TextView b;
    public final AppCompatImageView c;
    public final ImageView d;
    public final ProgressBar e;

    public g14(ConstraintLayout constraintLayout, TextView textView, AppCompatImageView appCompatImageView, ImageView imageView, ProgressBar progressBar) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = appCompatImageView;
        this.d = imageView;
        this.e = progressBar;
    }

    public static g14 a(View view) {
        int i = R.id.cta;
        TextView textView = (TextView) fs8.a(view, R.id.cta);
        if (textView != null) {
            i = R.id.ic_ad_sign;
            AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.ic_ad_sign);
            if (appCompatImageView != null) {
                i = R.id.icon;
                ImageView imageView = (ImageView) fs8.a(view, R.id.icon);
                if (imageView != null) {
                    i = R.id.progress;
                    ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.progress);
                    if (progressBar != null) {
                        return new g14((ConstraintLayout) view, textView, appCompatImageView, imageView, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g14 b(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.layout_play_guid_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
