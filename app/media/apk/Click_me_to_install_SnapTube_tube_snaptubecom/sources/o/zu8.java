package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class zu8 implements es8 {
    public final FrameLayout a;
    public final FrameLayout b;
    public final View c;
    public final ProgressBar d;
    public final TextView e;

    public zu8(FrameLayout frameLayout, FrameLayout frameLayout2, View view, ProgressBar progressBar, TextView textView) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = view;
        this.d = progressBar;
        this.e = textView;
    }

    public static zu8 a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.mask_view;
        View a = fs8.a(view, R.id.mask_view);
        if (a != null) {
            i = R.id.pb_bar;
            ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.pb_bar);
            if (progressBar != null) {
                i = R.id.tv_upgrade;
                TextView textView = (TextView) fs8.a(view, R.id.tv_upgrade);
                if (textView != null) {
                    return new zu8(frameLayout, frameLayout, a, progressBar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
