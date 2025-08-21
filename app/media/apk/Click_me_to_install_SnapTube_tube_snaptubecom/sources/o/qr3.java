package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class qr3 implements es8 {
    public final View a;
    public final AppCompatImageView b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;

    public qr3(View view, AppCompatImageView appCompatImageView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.a = view;
        this.b = appCompatImageView;
        this.c = imageView;
        this.d = constraintLayout;
        this.e = textView;
        this.f = textView2;
    }

    public static qr3 a(View view) {
        int i = R.id.iv_search;
        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.iv_search);
        if (appCompatImageView != null) {
            i = R.id.iv_tips_img;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_tips_img);
            if (imageView != null) {
                i = R.id.ll_download_empty_search;
                ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.ll_download_empty_search);
                if (constraintLayout != null) {
                    i = R.id.tips;
                    TextView textView = (TextView) fs8.a(view, R.id.tips);
                    if (textView != null) {
                        i = R.id.tv_search;
                        TextView textView2 = (TextView) fs8.a(view, R.id.tv_search);
                        if (textView2 != null) {
                            return new qr3(view, appCompatImageView, imageView, constraintLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static qr3 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.item_empty_view, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
