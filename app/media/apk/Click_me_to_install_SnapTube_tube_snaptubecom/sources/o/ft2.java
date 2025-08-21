package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.dayuwuxian.safebox.R$id;
/* loaded from: classes2.dex */
public final class ft2 implements es8 {
    public final RelativeLayout a;
    public final a55 b;
    public final ProgressBar c;
    public final Toolbar d;
    public final FrameLayout e;

    public ft2(RelativeLayout relativeLayout, a55 a55Var, ProgressBar progressBar, Toolbar toolbar, FrameLayout frameLayout) {
        this.a = relativeLayout;
        this.b = a55Var;
        this.c = progressBar;
        this.d = toolbar;
        this.e = frameLayout;
    }

    public static ft2 a(View view) {
        int i = R$id.list_no_network_tips_view;
        View a = fs8.a(view, i);
        if (a != null) {
            a55 a2 = a55.a(a);
            i = R$id.progress;
            ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
            if (progressBar != null) {
                i = R$id.safe_box_tool_bar;
                Toolbar toolbar = (Toolbar) fs8.a(view, i);
                if (toolbar != null) {
                    i = R$id.webview_container;
                    FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                    if (frameLayout != null) {
                        return new ft2((RelativeLayout) view, a2, progressBar, toolbar, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
