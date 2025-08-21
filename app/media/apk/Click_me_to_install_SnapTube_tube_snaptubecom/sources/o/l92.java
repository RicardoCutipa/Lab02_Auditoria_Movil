package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class l92 implements es8 {
    public final FrameLayout a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final TextView e;
    public final ViewStub f;

    public l92(FrameLayout frameLayout, LinearLayout linearLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, TextView textView, ViewStub viewStub) {
        this.a = frameLayout;
        this.b = linearLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = textView;
        this.f = viewStub;
    }

    public static l92 a(View view) {
        int i = R.id.bottom_btn_container;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.bottom_btn_container);
        if (linearLayout != null) {
            i = R.id.fl_container;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fl_container);
            if (frameLayout != null) {
                i = R.id.multi_tab_fragment;
                FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.multi_tab_fragment);
                if (frameLayout2 != null) {
                    i = R.id.tv_action;
                    TextView textView = (TextView) fs8.a(view, R.id.tv_action);
                    if (textView != null) {
                        i = R.id.view_stub_outside_home;
                        ViewStub viewStub = (ViewStub) fs8.a(view, R.id.view_stub_outside_home);
                        if (viewStub != null) {
                            return new l92((FrameLayout) view, linearLayout, frameLayout, frameLayout2, textView, viewStub);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static l92 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static l92 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.explore_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
