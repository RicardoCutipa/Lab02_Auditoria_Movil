package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class rr3 implements es8 {
    public final ConstraintLayout a;
    public final ProgressBar b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public rr3(ConstraintLayout constraintLayout, ProgressBar progressBar, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = progressBar;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    public static rr3 a(View view) {
        int i = R.id.download_progress;
        ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.download_progress);
        if (progressBar != null) {
            i = R.id.iv_cover;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_cover);
            if (imageView != null) {
                i = R.id.tv_percent;
                TextView textView = (TextView) fs8.a(view, R.id.tv_percent);
                if (textView != null) {
                    i = R.id.tv_speed;
                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_speed);
                    if (textView2 != null) {
                        i = R.id.tv_title;
                        TextView textView3 = (TextView) fs8.a(view, R.id.tv_title);
                        if (textView3 != null) {
                            return new rr3((ConstraintLayout) view, progressBar, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static rr3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_guide1, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
