package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class h14 implements es8 {
    public final FrameLayout a;
    public final View b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public h14(FrameLayout frameLayout, View view, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = frameLayout;
        this.b = view;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = linearLayout3;
        this.f = linearLayout4;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
    }

    public static h14 a(View view) {
        int i = R.id.divider_pic;
        View a = fs8.a(view, R.id.divider_pic);
        if (a != null) {
            i = R.id.ll_cancel;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_cancel);
            if (linearLayout != null) {
                i = R.id.ll_music_only;
                LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_music_only);
                if (linearLayout2 != null) {
                    i = R.id.ll_picture_only;
                    LinearLayout linearLayout3 = (LinearLayout) fs8.a(view, R.id.ll_picture_only);
                    if (linearLayout3 != null) {
                        i = R.id.ll_video_only;
                        LinearLayout linearLayout4 = (LinearLayout) fs8.a(view, R.id.ll_video_only);
                        if (linearLayout4 != null) {
                            i = R.id.tv_cancel_filter;
                            TextView textView = (TextView) fs8.a(view, R.id.tv_cancel_filter);
                            if (textView != null) {
                                i = R.id.tv_music_only;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_music_only);
                                if (textView2 != null) {
                                    i = R.id.tv_picture_only;
                                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_picture_only);
                                    if (textView3 != null) {
                                        i = R.id.tv_video_only;
                                        TextView textView4 = (TextView) fs8.a(view, R.id.tv_video_only);
                                        if (textView4 != null) {
                                            return new h14((FrameLayout) view, a, linearLayout, linearLayout2, linearLayout3, linearLayout4, textView, textView2, textView3, textView4);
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

    public static h14 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static h14 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.layout_pop_window_filter, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
