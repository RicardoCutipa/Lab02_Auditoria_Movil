package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ms2 implements es8 {
    public final LinearLayout a;
    public final FrameLayout b;
    public final Toolbar c;

    public ms2(LinearLayout linearLayout, FrameLayout frameLayout, Toolbar toolbar) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = toolbar;
    }

    public static ms2 a(View view) {
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fragment_container);
        if (frameLayout != null) {
            i = R.id.toolbar;
            Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
            if (toolbar != null) {
                return new ms2((LinearLayout) view, frameLayout, toolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ms2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ms2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_setting_container, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
