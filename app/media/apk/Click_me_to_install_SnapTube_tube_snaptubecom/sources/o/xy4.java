package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.MarqueeTextView;
/* loaded from: classes4.dex */
public final class xy4 implements es8 {
    public final FrameLayout a;
    public final View b;
    public final View c;
    public final ImageView d;
    public final ShapeableImageView e;
    public final ImageView f;
    public final ImageView g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final MarqueeTextView j;

    public xy4(FrameLayout frameLayout, View view, View view2, ImageView imageView, ShapeableImageView shapeableImageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, MarqueeTextView marqueeTextView) {
        this.a = frameLayout;
        this.b = view;
        this.c = view2;
        this.d = imageView;
        this.e = shapeableImageView;
        this.f = imageView2;
        this.g = imageView3;
        this.h = linearLayout;
        this.i = linearLayout2;
        this.j = marqueeTextView;
    }

    public static xy4 a(View view) {
        int i = R.id.bg_blur;
        View a = fs8.a(view, R.id.bg_blur);
        if (a != null) {
            i = R.id.blur_mask;
            View a2 = fs8.a(view, R.id.blur_mask);
            if (a2 != null) {
                i = R.id.iv_close;
                ImageView imageView = (ImageView) fs8.a(view, R.id.iv_close);
                if (imageView != null) {
                    i = R.id.iv_cover;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) fs8.a(view, R.id.iv_cover);
                    if (shapeableImageView != null) {
                        i = R.id.iv_next;
                        ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_next);
                        if (imageView2 != null) {
                            i = R.id.iv_play_pause;
                            ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_play_pause);
                            if (imageView3 != null) {
                                i = R.id.ll_control_container;
                                LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_control_container);
                                if (linearLayout != null) {
                                    i = R.id.ll_tv_title_container;
                                    LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_tv_title_container);
                                    if (linearLayout2 != null) {
                                        i = R.id.tv_title;
                                        MarqueeTextView marqueeTextView = (MarqueeTextView) fs8.a(view, R.id.tv_title);
                                        if (marqueeTextView != null) {
                                            return new xy4((FrameLayout) view, a, a2, imageView, shapeableImageView, imageView2, imageView3, linearLayout, linearLayout2, marqueeTextView);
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

    public static xy4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static xy4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.music_playback_control_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
