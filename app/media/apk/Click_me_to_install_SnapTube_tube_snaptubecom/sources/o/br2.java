package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class br2 implements es8 {
    public final LinearLayout a;
    public final CardView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final TextView j;

    public br2(LinearLayout linearLayout, CardView cardView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, TextView textView) {
        this.a = linearLayout;
        this.b = cardView;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = imageView5;
        this.h = imageView6;
        this.i = imageView7;
        this.j = textView;
    }

    public static br2 a(View view) {
        int i = R.id.cv_cover;
        CardView cardView = (CardView) fs8.a(view, R.id.cv_cover);
        if (cardView != null) {
            i = R.id.iv_check1;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_check1);
            if (imageView != null) {
                i = R.id.iv_check2;
                ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_check2);
                if (imageView2 != null) {
                    i = R.id.iv_check3;
                    ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_check3);
                    if (imageView3 != null) {
                        i = R.id.iv_music;
                        ImageView imageView4 = (ImageView) fs8.a(view, R.id.iv_music);
                        if (imageView4 != null) {
                            i = R.id.iv_photo;
                            ImageView imageView5 = (ImageView) fs8.a(view, R.id.iv_photo);
                            if (imageView5 != null) {
                                i = R.id.iv_pic;
                                ImageView imageView6 = (ImageView) fs8.a(view, R.id.iv_pic);
                                if (imageView6 != null) {
                                    i = R.id.iv_video;
                                    ImageView imageView7 = (ImageView) fs8.a(view, R.id.iv_video);
                                    if (imageView7 != null) {
                                        i = R.id.tv_title;
                                        TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                                        if (textView != null) {
                                            return new br2((LinearLayout) view, cardView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, textView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static br2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static br2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_guide_inner2, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
