package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.snaptube.exoplayer.R$id;
import com.snaptube.exoplayer.R$layout;
/* loaded from: classes3.dex */
public final class gs8 implements es8 {
    public final View a;
    public final ImageView b;
    public final ProgressBar c;

    public gs8(View view, ImageView imageView, ProgressBar progressBar) {
        this.a = view;
        this.b = imageView;
        this.c = progressBar;
    }

    public static gs8 a(View view) {
        int i = R$id.iv_icon;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R$id.pb_progress;
            ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
            if (progressBar != null) {
                return new gs8(view, imageView, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static gs8 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R$layout.view_brightness_volume_progress, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
