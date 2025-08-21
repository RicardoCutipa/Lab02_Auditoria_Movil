package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.snaptube.premium.R;
import com.snaptube.premium.localplay.view.SpeedItemView;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
/* loaded from: classes4.dex */
public final class dt2 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final PlayGuideButton c;
    public final NestedScrollView d;
    public final SpeedItemView e;
    public final SpeedItemView f;
    public final SpeedItemView g;
    public final SpeedItemView h;
    public final TextView i;

    public dt2(ConstraintLayout constraintLayout, ImageView imageView, PlayGuideButton playGuideButton, NestedScrollView nestedScrollView, SpeedItemView speedItemView, SpeedItemView speedItemView2, SpeedItemView speedItemView3, SpeedItemView speedItemView4, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = playGuideButton;
        this.d = nestedScrollView;
        this.e = speedItemView;
        this.f = speedItemView2;
        this.g = speedItemView3;
        this.h = speedItemView4;
        this.i = textView;
    }

    public static dt2 a(View view) {
        int i = R.id.iv_indicator;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_indicator);
        if (imageView != null) {
            i = R.id.play_guide_button;
            PlayGuideButton playGuideButton = (PlayGuideButton) fs8.a(view, R.id.play_guide_button);
            if (playGuideButton != null) {
                i = R.id.scroll_speed;
                NestedScrollView nestedScrollView = (NestedScrollView) fs8.a(view, R.id.scroll_speed);
                if (nestedScrollView != null) {
                    i = R.id.speed_view_percent_100;
                    SpeedItemView speedItemView = (SpeedItemView) fs8.a(view, R.id.speed_view_percent_100);
                    if (speedItemView != null) {
                        i = R.id.speed_view_percent_150;
                        SpeedItemView speedItemView2 = (SpeedItemView) fs8.a(view, R.id.speed_view_percent_150);
                        if (speedItemView2 != null) {
                            i = R.id.speed_view_percent_200;
                            SpeedItemView speedItemView3 = (SpeedItemView) fs8.a(view, R.id.speed_view_percent_200);
                            if (speedItemView3 != null) {
                                i = R.id.speed_view_percent_50;
                                SpeedItemView speedItemView4 = (SpeedItemView) fs8.a(view, R.id.speed_view_percent_50);
                                if (speedItemView4 != null) {
                                    i = R.id.title;
                                    TextView textView = (TextView) fs8.a(view, R.id.title);
                                    if (textView != null) {
                                        return new dt2((ConstraintLayout) view, imageView, playGuideButton, nestedScrollView, speedItemView, speedItemView2, speedItemView3, speedItemView4, textView);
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

    public static dt2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static dt2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_video_speed_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
