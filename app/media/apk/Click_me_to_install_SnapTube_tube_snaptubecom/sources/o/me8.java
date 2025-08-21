package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class me8 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ScrollView d;
    public final Toolbar e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final zu8 j;

    public me8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ScrollView scrollView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, zu8 zu8Var) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = scrollView;
        this.e = toolbar;
        this.f = textView;
        this.g = textView2;
        this.h = textView3;
        this.i = textView4;
        this.j = zu8Var;
    }

    public static me8 a(View view) {
        int i = R.id.iv_bg;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_bg);
        if (imageView != null) {
            i = R.id.iv_normal_feedback;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_normal_feedback);
            if (imageView2 != null) {
                i = R.id.scroll_view;
                ScrollView scrollView = (ScrollView) fs8.a(view, R.id.scroll_view);
                if (scrollView != null) {
                    i = R.id.toolbar;
                    Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                    if (toolbar != null) {
                        i = R.id.tv_change_log;
                        TextView textView = (TextView) fs8.a(view, R.id.tv_change_log);
                        if (textView != null) {
                            i = R.id.tv_ignore;
                            TextView textView2 = (TextView) fs8.a(view, R.id.tv_ignore);
                            if (textView2 != null) {
                                i = R.id.tv_security_tips;
                                TextView textView3 = (TextView) fs8.a(view, R.id.tv_security_tips);
                                if (textView3 != null) {
                                    i = R.id.tv_title;
                                    TextView textView4 = (TextView) fs8.a(view, R.id.tv_title);
                                    if (textView4 != null) {
                                        i = R.id.upgrade_progress_layout;
                                        View a = fs8.a(view, R.id.upgrade_progress_layout);
                                        if (a != null) {
                                            return new me8((ConstraintLayout) view, imageView, imageView2, scrollView, toolbar, textView, textView2, textView3, textView4, zu8.a(a));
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

    public static me8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static me8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.upgrade_normal_dialog_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
