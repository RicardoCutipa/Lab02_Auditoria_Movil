package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class gt2 implements es8 {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;

    public gt2(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = textView5;
    }

    public static gt2 a(View view) {
        int i = R.id.head_title;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.head_title);
        if (linearLayout != null) {
            i = R.id.iv_close;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_close);
            if (imageView != null) {
                i = R.id.iv_guide_1;
                ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_guide_1);
                if (imageView2 != null) {
                    i = R.id.iv_guide_2;
                    ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_guide_2);
                    if (imageView3 != null) {
                        i = R.id.iv_guide_3;
                        ImageView imageView4 = (ImageView) fs8.a(view, R.id.iv_guide_3);
                        if (imageView4 != null) {
                            i = R.id.open_whatsapp;
                            TextView textView = (TextView) fs8.a(view, R.id.open_whatsapp);
                            if (textView != null) {
                                i = R.id.tv_guid_1;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_guid_1);
                                if (textView2 != null) {
                                    i = R.id.tv_guide_2;
                                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_guide_2);
                                    if (textView3 != null) {
                                        i = R.id.tv_guide_3;
                                        TextView textView4 = (TextView) fs8.a(view, R.id.tv_guide_3);
                                        if (textView4 != null) {
                                            i = R.id.tv_title;
                                            TextView textView5 = (TextView) fs8.a(view, R.id.tv_title);
                                            if (textView5 != null) {
                                                return new gt2((ConstraintLayout) view, linearLayout, imageView, imageView2, imageView3, imageView4, textView, textView2, textView3, textView4, textView5);
                                            }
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

    public static gt2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static gt2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_whatsapp_status_how_to_use, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
